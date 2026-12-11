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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ga7 {
    public ea7 a;
    public ea7 b;
    public ea7 c;
    public wv1 d;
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
    public rt1 x;

    public ga7(boolean z, boolean z2, boolean z3) {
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

    public final void b(ca7 ca7Var) {
        TLRPC.WebPage webPage;
        this.w = null;
        if (ca7Var != null) {
            CharSequence charSequence = ca7Var.v;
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
        ea7 ea7Var = this.b;
        if (ea7Var != null && (arrayList3 = ea7Var.e) != null && !arrayList3.isEmpty()) {
            return false;
        }
        ea7 ea7Var2 = this.a;
        if (ea7Var2 != null && (arrayList2 = ea7Var2.e) != null && !arrayList2.isEmpty()) {
            return false;
        }
        ea7 ea7Var3 = this.c;
        return ea7Var3 == null || (arrayList = ea7Var3.e) == null || arrayList.isEmpty();
    }

    public final void d(ArrayList arrayList, long j) {
        long j2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.g = false;
        this.h = false;
        this.i = fi3.B(j);
        this.j = false;
        if (arrayList == null) {
            this.b = null;
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            ca7 ca7Var = (ca7) arrayList.get(i);
            if (!TextUtils.isEmpty(ca7Var.z)) {
                this.g = true;
            }
            if (!this.i && (messageFwdHeader = ca7Var.k.fwd_from) != null && messageFwdHeader.from_id == null && !arrayList2.contains(messageFwdHeader.from_name)) {
                arrayList2.add(messageFwdHeader.from_name);
            }
        }
        Boolean bool = Boolean.TRUE;
        ea7 ea7Var = this.b;
        ea7 ea7Var2 = new ea7(this, bool, 0, arrayList, j, ea7Var != null ? ea7Var.g : null);
        this.b = ea7Var2;
        if (ea7Var2.e.isEmpty()) {
            this.b = null;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ca7 ca7Var2 = (ca7) arrayList.get(i2);
            if (ca7Var2.q3()) {
                j2 = ca7Var2.k.from_id.user_id;
            } else {
                TLRPC.Chat M0 = li7.s1(ca7Var2.K1).M0(Long.valueOf(ca7Var2.k.peer_id.channel_id));
                j2 = -((ve2.T(M0) && M0.megagroup && ca7Var2.l3()) ? ca7Var2.k.fwd_from.from_id.channel_id : ca7Var2.k.peer_id.channel_id);
            }
            if (!arrayList3.contains(Long.valueOf(j2))) {
                arrayList3.add(Long.valueOf(j2));
            }
        }
        if (arrayList2.size() + arrayList3.size() > 1) {
            this.j = true;
        }
    }

    public final void e(int i, TLRPC.WebPage webPage, CharSequence charSequence, ca7 ca7Var, wv1 wv1Var, ca7 ca7Var2) {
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
            ea7 ea7Var = this.c;
            boolean z2 = ea7Var == null || z;
            if (ea7Var == null && ca7Var2 != null && (message2 = ca7Var2.k) != null) {
                this.r = message2.invert_media;
                TLRPC.MessageMedia messageMedia3 = message2.media;
                if (messageMedia3 != null && messageMedia3.force_small_media) {
                    this.q = true;
                }
            }
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            CharSequence[] charSequenceArr = {new SpannableStringBuilder(am.p1(charSequence2))};
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.peer_id = tL_peerUser;
            tL_peerUser.user_id = djc.h(i).e();
            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser2;
            tL_peerUser2.user_id = djc.h(i).e();
            tL_message.entities = rx6.d0(i).Y(charSequenceArr, true, true);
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
                this.p = ca7.K4(webPage.document);
            } else {
                this.o = false;
            }
            tL_message.out = true;
            tL_message.unread = false;
            if (ca7Var != null) {
                tL_message.replyMessage = ca7Var.k;
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                tL_message.reply_to = tL_messageReplyHeader;
                if (wv1Var != null) {
                    tL_messageReplyHeader.quote_text = wv1Var.i;
                    int i2 = tL_messageReplyHeader.flags;
                    tL_messageReplyHeader.flags = i2 | 64;
                    ArrayList<TLRPC.MessageEntity> arrayList = wv1Var.j;
                    tL_messageReplyHeader.quote_entities = arrayList;
                    if (arrayList != null) {
                        tL_messageReplyHeader.flags = i2 | ru7.V2;
                    }
                }
            }
            Boolean bool = Boolean.TRUE;
            ca7 ca7Var3 = new ca7(i, tL_message, true, false);
            ea7 ea7Var2 = new ea7(this, bool, 2, ah4.t(ca7Var3), ca7.B0(ca7Var3.k), null);
            this.c = ea7Var2;
            if (ea7Var2.e.isEmpty()) {
                this.c = null;
            } else {
                ca7 ca7Var4 = (ca7) this.c.e.get(0);
                CharSequence charSequence3 = ca7Var4.v;
                if (!(charSequence3 instanceof Spanned) || TextUtils.isEmpty(charSequence3)) {
                    CharSequence charSequence4 = ca7Var4.z;
                    if ((charSequence4 instanceof Spanned) && !TextUtils.isEmpty(charSequence4)) {
                        URLSpan[] uRLSpanArr = (URLSpan[]) ((Spanned) ca7Var4.v).getSpans(0, ca7Var4.z.length(), URLSpan.class);
                        this.n = uRLSpanArr == null || uRLSpanArr.length <= 1;
                    }
                } else {
                    CharSequence charSequence5 = ca7Var4.v;
                    URLSpan[] uRLSpanArr2 = (URLSpan[]) ((Spanned) charSequence5).getSpans(0, charSequence5.length(), URLSpan.class);
                    this.n = uRLSpanArr2 == null || uRLSpanArr2.length <= 1;
                }
                boolean z4 = !ca7Var4.G0 && !ca7Var4.N2 && (ca7.o1(ca7Var4.k) instanceof TLRPC.TL_messageMediaWebPage) && (ca7.o1(ca7Var4.k).webpage instanceof TLRPC.TL_webPage);
                TLRPC.WebPage webPage2 = z4 ? ca7.o1(ca7Var4.k).webpage : null;
                String str = webPage2 != null ? webPage2.type : null;
                this.o = z4 && !ca7Var4.w3() && webPage2 != null && (webPage2.photo != null || ca7.K4(webPage2.document)) && !((TextUtils.isEmpty(webPage2.description) && TextUtils.isEmpty(webPage2.title)) || ca7Var4.r4() || "telegram_megagroup".equals(str) || "telegram_background".equals(str) || "telegram_voicechat".equals(str) || "telegram_videochat".equals(str) || "telegram_livestream".equals(str) || "telegram_user".equals(str) || "telegram_story".equals(str) || "telegram_channel_boost".equals(str) || "telegram_group_boost".equals(str) || "telegram_chat".equals(str));
                if (z2 && ca7Var2 != null && (message = ca7Var2.k) != null && (messageMedia2 = message.media) != null) {
                    this.q = messageMedia2.force_small_media || (ca7Var4.B3() && !ca7Var2.k.media.force_large_media);
                } else if (z2) {
                    this.q = ca7Var4.B3();
                }
                TLRPC.Message message3 = ca7Var4.k;
                if (message3 != null && (messageMedia = message3.media) != null) {
                    boolean z5 = this.q;
                    messageMedia.force_large_media = !z5;
                    messageMedia.force_small_media = z5;
                }
            }
        }
        rt1 rt1Var = this.x;
        if (rt1Var == null) {
            return;
        }
        ga7 ga7Var = rt1Var.d;
        int i3 = 0;
        while (true) {
            View[] viewArr = rt1Var.f.e;
            if (i3 >= viewArr.length) {
                return;
            }
            View view = viewArr[i3];
            if (view != null) {
                ya7 ya7Var = (ya7) view;
                FrameLayout frameLayout = ya7Var.G;
                if (ya7Var.a == 2) {
                    db7 db7Var = ya7Var.I;
                    db7 db7Var2 = ya7Var.H;
                    frameLayout.setVisibility((!ga7Var.n || ga7Var.o) ? 0 : 8);
                    db7Var2.setVisibility(ga7Var.p ? 4 : 0);
                    db7Var.setVisibility(ga7Var.p ? 0 : 4);
                    frameLayout.animate().alpha(ga7Var.o ? 1.0f : 0.5f).start();
                    db7Var2.a(ga7Var.q, true);
                    db7Var.a(ga7Var.q, true);
                    ya7Var.F.a(!ga7Var.r, true);
                    ya7Var.i();
                }
            }
            i3++;
        }
    }

    public final void f(ca7 ca7Var, x97 x97Var, long j, wv1 wv1Var) {
        ca7 ca7Var2;
        wv1 wv1Var2;
        ea7 ea7Var;
        int i;
        if (this.i || ca7Var == null || (i = ca7Var.D) == 10 || i == 11 || i == 22 || i == 21 || i == 18 || i == 25 || i == 16) {
            ca7Var2 = null;
            wv1Var2 = null;
        } else {
            ca7Var2 = ca7Var;
            wv1Var2 = wv1Var;
        }
        this.u = ca7Var2 != null && (ca7Var2.S4() || ca7Var2.g4() || ca7Var2.D == 30);
        if (ca7Var2 == null && wv1Var2 == null) {
            this.a = null;
            this.d = null;
            return;
        }
        if (x97Var != null) {
            ea7Var = new ea7(this, null, 1, x97Var.d, j, null);
            this.a = ea7Var;
        } else {
            ca7 ca7Var3 = ca7Var2;
            if (ca7Var3 == null) {
                ca7Var3 = wv1Var2.a;
            }
            ea7Var = new ea7(this, null, 1, ah4.t(ca7Var3), j, null);
            this.a = ea7Var;
        }
        if (ea7Var.e.isEmpty()) {
            this.a = null;
            return;
        }
        this.d = wv1Var2;
        if (wv1Var2 != null) {
            this.e = wv1Var2.b;
            this.f = wv1Var2.c;
        }
    }
}
