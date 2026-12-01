// default package

import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class e87 {
    public c87 a;
    public c87 b;
    public c87 c;
    public dv1 d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final boolean s;
    public final boolean t;
    public boolean u;
    public TLRPC.WebPage v;
    public URLSpan w;
    public ys1 x;

    public e87(boolean z, boolean z2, boolean z3) {
        this.i = z;
        this.s = z || z2;
        this.t = z3;
    }

    public static boolean a(String str, String str2) {
        if (str == null) {
            return true;
        }
        if (str2 == null) {
            return false;
        }
        Uri parse = Uri.parse(str);
        Uri parse2 = Uri.parse(str2);
        if (parse == parse2) {
            return true;
        }
        if (parse == null || parse2 == null || parse.getHost() == null || !parse.getHost().equalsIgnoreCase(parse2.getHost()) || parse.getPort() != parse2.getPort()) {
            return false;
        }
        String path = parse.getPath();
        if (path == null) {
            path = "";
        } else if (!path.endsWith("/")) {
            path = path.concat("/");
        }
        String path2 = parse2.getPath();
        if (path.equals(path2 != null ? path2.endsWith("/") ? path2 : path2.concat("/") : "")) {
            return parse.getQuery() == null ? parse2.getQuery() == null : parse.getQuery().equals(parse2.getQuery());
        }
        return false;
    }

    public final void b(a87 a87Var) {
        TLRPC.WebPage webPage;
        this.w = null;
        if (a87Var != null) {
            CharSequence charSequence = a87Var.v;
            if (!(charSequence instanceof Spanned) || (webPage = this.v) == null || webPage.url == null) {
                return;
            }
            Spanned spanned = (Spanned) charSequence;
            URLSpan[] uRLSpanArr = (URLSpan[]) spanned.getSpans(0, spanned.length(), URLSpan.class);
            for (int i = 0; i < uRLSpanArr.length; i++) {
                if (a(uRLSpanArr[i].getURL(), this.v.url)) {
                    this.w = uRLSpanArr[i];
                    return;
                }
            }
        }
    }

    public final boolean c() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        c87 c87Var = this.b;
        if (c87Var != null && (arrayList3 = c87Var.e) != null && !arrayList3.isEmpty()) {
            return false;
        }
        c87 c87Var2 = this.a;
        if (c87Var2 != null && (arrayList2 = c87Var2.e) != null && !arrayList2.isEmpty()) {
            return false;
        }
        c87 c87Var3 = this.c;
        return c87Var3 == null || (arrayList = c87Var3.e) == null || arrayList.isEmpty();
    }

    public final void d(ArrayList arrayList, long j) {
        long j2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.g = false;
        this.h = false;
        this.i = bh3.B(j);
        this.j = false;
        if (arrayList == null) {
            this.b = null;
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            a87 a87Var = (a87) arrayList.get(i);
            if (!TextUtils.isEmpty(a87Var.z)) {
                this.g = true;
            }
            if (!this.i && (messageFwdHeader = a87Var.k.fwd_from) != null && messageFwdHeader.from_id == null && !arrayList2.contains(messageFwdHeader.from_name)) {
                arrayList2.add(messageFwdHeader.from_name);
            }
        }
        Boolean bool = Boolean.TRUE;
        c87 c87Var = this.b;
        c87 c87Var2 = new c87(this, bool, 0, arrayList, j, c87Var != null ? c87Var.g : null);
        this.b = c87Var2;
        if (c87Var2.e.isEmpty()) {
            this.b = null;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            a87 a87Var2 = (a87) arrayList.get(i2);
            if (a87Var2.p3()) {
                j2 = a87Var2.k.from_id.user_id;
            } else {
                TLRPC.Chat M0 = fg7.s1(a87Var2.K1).M0(Long.valueOf(a87Var2.k.peer_id.channel_id));
                j2 = -((ae2.T(M0) && M0.megagroup && a87Var2.k3()) ? a87Var2.k.fwd_from.from_id.channel_id : a87Var2.k.peer_id.channel_id);
            }
            if (!arrayList3.contains(Long.valueOf(j2))) {
                arrayList3.add(Long.valueOf(j2));
            }
        }
        if (arrayList2.size() + arrayList3.size() > 1) {
            this.j = true;
        }
    }

    public final void e(int i, TLRPC.WebPage webPage, CharSequence charSequence, a87 a87Var, dv1 dv1Var, a87 a87Var2) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.Message message2;
        this.o = false;
        this.p = false;
        this.n = true;
        boolean z = this.v != webPage;
        this.v = webPage;
        if (TextUtils.isEmpty(charSequence) && this.v == null) {
            this.c = null;
        } else {
            CharSequence charSequence2 = charSequence == null ? "" : charSequence;
            c87 c87Var = this.c;
            boolean z2 = c87Var == null || z;
            if (c87Var == null && a87Var2 != null && (message2 = a87Var2.k) != null) {
                this.r = message2.invert_media;
                TLRPC.MessageMedia messageMedia3 = message2.media;
                if (messageMedia3 != null && messageMedia3.force_small_media) {
                    this.q = true;
                }
            }
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            CharSequence[] charSequenceArr = {new SpannableStringBuilder(gl.n1(charSequence2))};
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.peer_id = tL_peerUser;
            tL_peerUser.user_id = bgc.h(i).e();
            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser2;
            tL_peerUser2.user_id = bgc.h(i).e();
            tL_message.entities = ov6.d0(i).Y(charSequenceArr, true, true);
            tL_message.message = charSequenceArr[0].toString();
            tL_message.invert_media = this.r;
            if (webPage != null) {
                tL_message.flags |= 512;
                TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                tL_message.media = tL_messageMediaWebPage;
                tL_messageMediaWebPage.webpage = webPage;
                boolean z3 = this.q;
                tL_messageMediaWebPage.force_large_media = !z3;
                tL_messageMediaWebPage.force_small_media = z3;
                this.o = webPage.photo != null;
                this.p = a87.J4(webPage.document);
            } else {
                this.o = false;
            }
            tL_message.out = true;
            tL_message.unread = false;
            if (a87Var != null) {
                tL_message.replyMessage = a87Var.k;
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                tL_message.reply_to = tL_messageReplyHeader;
                if (dv1Var != null) {
                    tL_messageReplyHeader.quote_text = dv1Var.i;
                    int i2 = tL_messageReplyHeader.flags;
                    tL_messageReplyHeader.flags = i2 | 64;
                    ArrayList<TLRPC.MessageEntity> arrayList = dv1Var.j;
                    tL_messageReplyHeader.quote_entities = arrayList;
                    if (arrayList != null) {
                        tL_messageReplyHeader.flags = i2 | nr7.V2;
                    }
                }
            }
            Boolean bool = Boolean.TRUE;
            a87 a87Var3 = new a87(i, tL_message, true, false);
            c87 c87Var2 = new c87(this, bool, 2, of4.u(a87Var3), a87.B0(a87Var3.k), null);
            this.c = c87Var2;
            if (c87Var2.e.isEmpty()) {
                this.c = null;
            } else {
                a87 a87Var4 = (a87) this.c.e.get(0);
                CharSequence charSequence3 = a87Var4.v;
                if (!(charSequence3 instanceof Spanned) || TextUtils.isEmpty(charSequence3)) {
                    CharSequence charSequence4 = a87Var4.z;
                    if ((charSequence4 instanceof Spanned) && !TextUtils.isEmpty(charSequence4)) {
                        URLSpan[] uRLSpanArr = (URLSpan[]) ((Spanned) a87Var4.v).getSpans(0, a87Var4.z.length(), URLSpan.class);
                        this.n = uRLSpanArr == null || uRLSpanArr.length <= 1;
                    }
                } else {
                    CharSequence charSequence5 = a87Var4.v;
                    URLSpan[] uRLSpanArr2 = (URLSpan[]) ((Spanned) charSequence5).getSpans(0, charSequence5.length(), URLSpan.class);
                    this.n = uRLSpanArr2 == null || uRLSpanArr2.length <= 1;
                }
                boolean z4 = !a87Var4.G0 && !a87Var4.N2 && (a87.n1(a87Var4.k) instanceof TLRPC.TL_messageMediaWebPage) && (a87.n1(a87Var4.k).webpage instanceof TLRPC.TL_webPage);
                TLRPC.WebPage webPage2 = z4 ? a87.n1(a87Var4.k).webpage : null;
                String str = webPage2 != null ? webPage2.type : null;
                this.o = z4 && !a87Var4.v3() && webPage2 != null && (webPage2.photo != null || a87.J4(webPage2.document)) && !((TextUtils.isEmpty(webPage2.description) && TextUtils.isEmpty(webPage2.title)) || a87Var4.q4() || "telegram_megagroup".equals(str) || "telegram_background".equals(str) || "telegram_voicechat".equals(str) || "telegram_videochat".equals(str) || "telegram_livestream".equals(str) || "telegram_user".equals(str) || "telegram_story".equals(str) || "telegram_channel_boost".equals(str) || "telegram_group_boost".equals(str) || "telegram_chat".equals(str));
                if (z2 && a87Var2 != null && (message = a87Var2.k) != null && (messageMedia2 = message.media) != null) {
                    this.q = messageMedia2.force_small_media || (a87Var4.A3() && !a87Var2.k.media.force_large_media);
                } else if (z2) {
                    this.q = a87Var4.A3();
                }
                TLRPC.Message message3 = a87Var4.k;
                if (message3 != null && (messageMedia = message3.media) != null) {
                    boolean z5 = this.q;
                    messageMedia.force_large_media = !z5;
                    messageMedia.force_small_media = z5;
                }
            }
        }
        ys1 ys1Var = this.x;
        if (ys1Var == null) {
            return;
        }
        e87 e87Var = ys1Var.d;
        int i3 = 0;
        while (true) {
            View[] viewArr = ys1Var.f.e;
            if (i3 >= viewArr.length) {
                return;
            }
            View view = viewArr[i3];
            if (view != null) {
                w87 w87Var = (w87) view;
                FrameLayout frameLayout = w87Var.G;
                if (w87Var.a == 2) {
                    b97 b97Var = w87Var.I;
                    b97 b97Var2 = w87Var.H;
                    frameLayout.setVisibility((!e87Var.n || e87Var.o) ? 0 : 8);
                    b97Var2.setVisibility(e87Var.p ? 4 : 0);
                    b97Var.setVisibility(e87Var.p ? 0 : 4);
                    frameLayout.animate().alpha(e87Var.o ? 1.0f : 0.5f).start();
                    b97Var2.a(e87Var.q, true);
                    b97Var.a(e87Var.q, true);
                    w87Var.F.a(!e87Var.r, true);
                    w87Var.i();
                }
            }
            i3++;
        }
    }

    public final void f(a87 a87Var, v77 v77Var, long j, dv1 dv1Var) {
        a87 a87Var2;
        dv1 dv1Var2;
        c87 c87Var;
        int i;
        if (this.i || a87Var == null || (i = a87Var.D) == 10 || i == 11 || i == 22 || i == 21 || i == 18 || i == 25 || i == 16) {
            a87Var2 = null;
            dv1Var2 = null;
        } else {
            a87Var2 = a87Var;
            dv1Var2 = dv1Var;
        }
        this.u = a87Var2 != null && (a87Var2.R4() || a87Var2.f4() || a87Var2.D == 30);
        if (a87Var2 == null && dv1Var2 == null) {
            this.a = null;
            this.d = null;
            return;
        }
        if (v77Var != null) {
            c87Var = new c87(this, null, 1, v77Var.d, j, null);
            this.a = c87Var;
        } else {
            a87 a87Var3 = a87Var2;
            if (a87Var3 == null) {
                a87Var3 = dv1Var2.a;
            }
            c87Var = new c87(this, null, 1, of4.u(a87Var3), j, null);
            this.a = c87Var;
        }
        if (c87Var.e.isEmpty()) {
            this.a = null;
            return;
        }
        this.d = dv1Var2;
        if (dv1Var2 != null) {
            this.e = dv1Var2.b;
            this.f = dv1Var2.c;
        }
    }
}
