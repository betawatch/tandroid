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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class e77 {
    public c77 a;
    public c77 b;
    public c77 c;
    public ru1 d;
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
    public ms1 x;

    public e77(boolean z, boolean z2, boolean z3) {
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

    public final void b(a77 a77Var) {
        TLRPC.WebPage webPage;
        this.w = null;
        if (a77Var != null) {
            CharSequence charSequence = a77Var.v;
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
        c77 c77Var = this.b;
        if (c77Var != null && (arrayList3 = c77Var.e) != null && !arrayList3.isEmpty()) {
            return false;
        }
        c77 c77Var2 = this.a;
        if (c77Var2 != null && (arrayList2 = c77Var2.e) != null && !arrayList2.isEmpty()) {
            return false;
        }
        c77 c77Var3 = this.c;
        return c77Var3 == null || (arrayList = c77Var3.e) == null || arrayList.isEmpty();
    }

    public final void d(ArrayList arrayList, long j) {
        long j2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.g = false;
        this.h = false;
        this.i = ig3.B(j);
        this.j = false;
        if (arrayList == null) {
            this.b = null;
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            a77 a77Var = (a77) arrayList.get(i);
            if (!TextUtils.isEmpty(a77Var.z)) {
                this.g = true;
            }
            if (!this.i && (messageFwdHeader = a77Var.k.fwd_from) != null && messageFwdHeader.from_id == null && !arrayList2.contains(messageFwdHeader.from_name)) {
                arrayList2.add(messageFwdHeader.from_name);
            }
        }
        Boolean bool = Boolean.TRUE;
        c77 c77Var = this.b;
        c77 c77Var2 = new c77(this, bool, 0, arrayList, j, c77Var != null ? c77Var.g : null);
        this.b = c77Var2;
        if (c77Var2.e.isEmpty()) {
            this.b = null;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            a77 a77Var2 = (a77) arrayList.get(i2);
            if (a77Var2.p3()) {
                j2 = a77Var2.k.from_id.user_id;
            } else {
                TLRPC.Chat M0 = ef7.s1(a77Var2.K1).M0(Long.valueOf(a77Var2.k.peer_id.channel_id));
                j2 = -((gd2.T(M0) && M0.megagroup && a77Var2.k3()) ? a77Var2.k.fwd_from.from_id.channel_id : a77Var2.k.peer_id.channel_id);
            }
            if (!arrayList3.contains(Long.valueOf(j2))) {
                arrayList3.add(Long.valueOf(j2));
            }
        }
        if (arrayList2.size() + arrayList3.size() > 1) {
            this.j = true;
        }
    }

    public final void e(int i, TLRPC.WebPage webPage, CharSequence charSequence, a77 a77Var, ru1 ru1Var, a77 a77Var2) {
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
            c77 c77Var = this.c;
            boolean z2 = c77Var == null || z;
            if (c77Var == null && a77Var2 != null && (message2 = a77Var2.k) != null) {
                this.r = message2.invert_media;
                TLRPC.MessageMedia messageMedia3 = message2.media;
                if (messageMedia3 != null && messageMedia3.force_small_media) {
                    this.q = true;
                }
            }
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            CharSequence[] charSequenceArr = {new SpannableStringBuilder(hl.n1(charSequence2))};
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.peer_id = tL_peerUser;
            tL_peerUser.user_id = wec.h(i).e();
            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser2;
            tL_peerUser2.user_id = wec.h(i).e();
            tL_message.entities = qu6.d0(i).Y(charSequenceArr, true, true);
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
                this.p = a77.J4(webPage.document);
            } else {
                this.o = false;
            }
            tL_message.out = true;
            tL_message.unread = false;
            if (a77Var != null) {
                tL_message.replyMessage = a77Var.k;
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                tL_message.reply_to = tL_messageReplyHeader;
                if (ru1Var != null) {
                    tL_messageReplyHeader.quote_text = ru1Var.i;
                    int i2 = tL_messageReplyHeader.flags;
                    tL_messageReplyHeader.flags = i2 | 64;
                    ArrayList<TLRPC.MessageEntity> arrayList = ru1Var.j;
                    tL_messageReplyHeader.quote_entities = arrayList;
                    if (arrayList != null) {
                        tL_messageReplyHeader.flags = i2 | lq7.V2;
                    }
                }
            }
            Boolean bool = Boolean.TRUE;
            a77 a77Var3 = new a77(i, tL_message, true, false);
            c77 c77Var2 = new c77(this, bool, 2, se4.u(a77Var3), a77.B0(a77Var3.k), null);
            this.c = c77Var2;
            if (c77Var2.e.isEmpty()) {
                this.c = null;
            } else {
                a77 a77Var4 = (a77) this.c.e.get(0);
                CharSequence charSequence3 = a77Var4.v;
                if (!(charSequence3 instanceof Spanned) || TextUtils.isEmpty(charSequence3)) {
                    CharSequence charSequence4 = a77Var4.z;
                    if ((charSequence4 instanceof Spanned) && !TextUtils.isEmpty(charSequence4)) {
                        URLSpan[] uRLSpanArr = (URLSpan[]) ((Spanned) a77Var4.v).getSpans(0, a77Var4.z.length(), URLSpan.class);
                        this.n = uRLSpanArr == null || uRLSpanArr.length <= 1;
                    }
                } else {
                    CharSequence charSequence5 = a77Var4.v;
                    URLSpan[] uRLSpanArr2 = (URLSpan[]) ((Spanned) charSequence5).getSpans(0, charSequence5.length(), URLSpan.class);
                    this.n = uRLSpanArr2 == null || uRLSpanArr2.length <= 1;
                }
                boolean z4 = !a77Var4.G0 && !a77Var4.N2 && (a77.n1(a77Var4.k) instanceof TLRPC.TL_messageMediaWebPage) && (a77.n1(a77Var4.k).webpage instanceof TLRPC.TL_webPage);
                TLRPC.WebPage webPage2 = z4 ? a77.n1(a77Var4.k).webpage : null;
                String str = webPage2 != null ? webPage2.type : null;
                this.o = z4 && !a77Var4.v3() && webPage2 != null && (webPage2.photo != null || a77.J4(webPage2.document)) && !((TextUtils.isEmpty(webPage2.description) && TextUtils.isEmpty(webPage2.title)) || a77Var4.q4() || "telegram_megagroup".equals(str) || "telegram_background".equals(str) || "telegram_voicechat".equals(str) || "telegram_videochat".equals(str) || "telegram_livestream".equals(str) || "telegram_user".equals(str) || "telegram_story".equals(str) || "telegram_channel_boost".equals(str) || "telegram_group_boost".equals(str) || "telegram_chat".equals(str));
                if (z2 && a77Var2 != null && (message = a77Var2.k) != null && (messageMedia2 = message.media) != null) {
                    this.q = messageMedia2.force_small_media || (a77Var4.A3() && !a77Var2.k.media.force_large_media);
                } else if (z2) {
                    this.q = a77Var4.A3();
                }
                TLRPC.Message message3 = a77Var4.k;
                if (message3 != null && (messageMedia = message3.media) != null) {
                    boolean z5 = this.q;
                    messageMedia.force_large_media = !z5;
                    messageMedia.force_small_media = z5;
                }
            }
        }
        ms1 ms1Var = this.x;
        if (ms1Var == null) {
            return;
        }
        e77 e77Var = ms1Var.d;
        int i3 = 0;
        while (true) {
            View[] viewArr = ms1Var.f.e;
            if (i3 >= viewArr.length) {
                return;
            }
            View view = viewArr[i3];
            if (view != null) {
                v77 v77Var = (v77) view;
                FrameLayout frameLayout = v77Var.G;
                if (v77Var.a == 2) {
                    a87 a87Var = v77Var.I;
                    a87 a87Var2 = v77Var.H;
                    frameLayout.setVisibility((!e77Var.n || e77Var.o) ? 0 : 8);
                    a87Var2.setVisibility(e77Var.p ? 4 : 0);
                    a87Var.setVisibility(e77Var.p ? 0 : 4);
                    frameLayout.animate().alpha(e77Var.o ? 1.0f : 0.5f).start();
                    a87Var2.a(e77Var.q, true);
                    a87Var.a(e77Var.q, true);
                    v77Var.F.a(!e77Var.r, true);
                    v77Var.i();
                }
            }
            i3++;
        }
    }

    public final void f(a77 a77Var, v67 v67Var, long j, ru1 ru1Var) {
        a77 a77Var2;
        ru1 ru1Var2;
        c77 c77Var;
        int i;
        if (this.i || a77Var == null || (i = a77Var.D) == 10 || i == 11 || i == 22 || i == 21 || i == 18 || i == 25 || i == 16) {
            a77Var2 = null;
            ru1Var2 = null;
        } else {
            a77Var2 = a77Var;
            ru1Var2 = ru1Var;
        }
        this.u = a77Var2 != null && (a77Var2.R4() || a77Var2.f4() || a77Var2.D == 30);
        if (a77Var2 == null && ru1Var2 == null) {
            this.a = null;
            this.d = null;
            return;
        }
        if (v67Var != null) {
            c77Var = new c77(this, null, 1, v67Var.d, j, null);
            this.a = c77Var;
        } else {
            a77 a77Var3 = a77Var2;
            if (a77Var3 == null) {
                a77Var3 = ru1Var2.a;
            }
            c77Var = new c77(this, null, 1, se4.u(a77Var3), j, null);
            this.a = c77Var;
        }
        if (c77Var.e.isEmpty()) {
            this.a = null;
            return;
        }
        this.d = ru1Var2;
        if (ru1Var2 != null) {
            this.e = ru1Var2.b;
            this.f = ru1Var2.c;
        }
    }
}
