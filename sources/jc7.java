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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class jc7 {
    public hc7 a;
    public hc7 b;
    public hc7 c;
    public ov1 d;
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
    public kt1 x;

    public jc7(boolean z, boolean z2, boolean z3) {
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

    public final void b(fc7 fc7Var) {
        TLRPC.WebPage webPage;
        this.w = null;
        if (fc7Var != null) {
            CharSequence charSequence = fc7Var.v;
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
        hc7 hc7Var = this.b;
        if (hc7Var != null && (arrayList3 = hc7Var.e) != null && !arrayList3.isEmpty()) {
            return false;
        }
        hc7 hc7Var2 = this.a;
        if (hc7Var2 != null && (arrayList2 = hc7Var2.e) != null && !arrayList2.isEmpty()) {
            return false;
        }
        hc7 hc7Var3 = this.c;
        return hc7Var3 == null || (arrayList = hc7Var3.e) == null || arrayList.isEmpty();
    }

    public final void d(ArrayList arrayList, long j) {
        long j2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.g = false;
        this.h = false;
        this.i = qi3.B(j);
        this.j = false;
        if (arrayList == null) {
            this.b = null;
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            fc7 fc7Var = (fc7) arrayList.get(i);
            if (!TextUtils.isEmpty(fc7Var.z)) {
                this.g = true;
            }
            if (!this.i && (messageFwdHeader = fc7Var.k.fwd_from) != null && messageFwdHeader.from_id == null && !arrayList2.contains(messageFwdHeader.from_name)) {
                arrayList2.add(messageFwdHeader.from_name);
            }
        }
        Boolean bool = Boolean.TRUE;
        hc7 hc7Var = this.b;
        hc7 hc7Var2 = new hc7(this, bool, 0, arrayList, j, hc7Var != null ? hc7Var.g : null);
        this.b = hc7Var2;
        if (hc7Var2.e.isEmpty()) {
            this.b = null;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            fc7 fc7Var2 = (fc7) arrayList.get(i2);
            if (fc7Var2.z3()) {
                j2 = fc7Var2.k.from_id.user_id;
            } else {
                TLRPC.Chat M0 = pk7.u1(fc7Var2.K1).M0(Long.valueOf(fc7Var2.k.peer_id.channel_id));
                j2 = -((bf2.T(M0) && M0.megagroup && fc7Var2.u3()) ? fc7Var2.k.fwd_from.from_id.channel_id : fc7Var2.k.peer_id.channel_id);
            }
            if (!arrayList3.contains(Long.valueOf(j2))) {
                arrayList3.add(Long.valueOf(j2));
            }
        }
        if (arrayList2.size() + arrayList3.size() > 1) {
            this.j = true;
        }
    }

    public final void e(int i, TLRPC.WebPage webPage, CharSequence charSequence, fc7 fc7Var, ov1 ov1Var, fc7 fc7Var2) {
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
            hc7 hc7Var = this.c;
            boolean z2 = hc7Var == null || z;
            if (hc7Var == null && fc7Var2 != null && (message2 = fc7Var2.k) != null) {
                this.r = message2.invert_media;
                TLRPC.MessageMedia messageMedia3 = message2.media;
                if (messageMedia3 != null && messageMedia3.force_small_media) {
                    this.q = true;
                }
            }
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            CharSequence[] charSequenceArr = {new SpannableStringBuilder(bm.q1(charSequence2))};
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.peer_id = tL_peerUser;
            tL_peerUser.user_id = znc.h(i).e();
            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser2;
            tL_peerUser2.user_id = znc.h(i).e();
            tL_message.entities = uz6.e0(i).Z(charSequenceArr, true, true);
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
                this.p = fc7.U4(webPage.document);
            } else {
                this.o = false;
            }
            tL_message.out = true;
            tL_message.unread = false;
            if (fc7Var != null) {
                tL_message.replyMessage = fc7Var.k;
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                tL_message.reply_to = tL_messageReplyHeader;
                if (ov1Var != null) {
                    tL_messageReplyHeader.quote_text = ov1Var.i;
                    int i2 = tL_messageReplyHeader.flags;
                    tL_messageReplyHeader.flags = i2 | 64;
                    ArrayList<TLRPC.MessageEntity> arrayList = ov1Var.j;
                    tL_messageReplyHeader.quote_entities = arrayList;
                    if (arrayList != null) {
                        tL_messageReplyHeader.flags = i2 | xw7.V2;
                    }
                }
            }
            Boolean bool = Boolean.TRUE;
            fc7 fc7Var3 = new fc7(i, tL_message, true, false);
            hc7 hc7Var2 = new hc7(this, bool, 2, ho4.t(fc7Var3), fc7.E0(fc7Var3.k), null);
            this.c = hc7Var2;
            if (hc7Var2.e.isEmpty()) {
                this.c = null;
            } else {
                fc7 fc7Var4 = (fc7) this.c.e.get(0);
                CharSequence charSequence3 = fc7Var4.v;
                if (!(charSequence3 instanceof Spanned) || TextUtils.isEmpty(charSequence3)) {
                    CharSequence charSequence4 = fc7Var4.z;
                    if ((charSequence4 instanceof Spanned) && !TextUtils.isEmpty(charSequence4)) {
                        URLSpan[] uRLSpanArr = (URLSpan[]) ((Spanned) fc7Var4.v).getSpans(0, fc7Var4.z.length(), URLSpan.class);
                        this.n = uRLSpanArr == null || uRLSpanArr.length <= 1;
                    }
                } else {
                    CharSequence charSequence5 = fc7Var4.v;
                    URLSpan[] uRLSpanArr2 = (URLSpan[]) ((Spanned) charSequence5).getSpans(0, charSequence5.length(), URLSpan.class);
                    this.n = uRLSpanArr2 == null || uRLSpanArr2.length <= 1;
                }
                boolean z4 = !fc7Var4.G0 && !fc7Var4.O2 && (fc7.r1(fc7Var4.k) instanceof TLRPC.TL_messageMediaWebPage) && (fc7.r1(fc7Var4.k).webpage instanceof TLRPC.TL_webPage);
                TLRPC.WebPage webPage2 = z4 ? fc7.r1(fc7Var4.k).webpage : null;
                String str = webPage2 != null ? webPage2.type : null;
                this.o = z4 && !fc7Var4.F3() && webPage2 != null && (webPage2.photo != null || fc7.U4(webPage2.document)) && !((TextUtils.isEmpty(webPage2.description) && TextUtils.isEmpty(webPage2.title)) || fc7Var4.A4() || "telegram_megagroup".equals(str) || "telegram_background".equals(str) || "telegram_voicechat".equals(str) || "telegram_videochat".equals(str) || "telegram_livestream".equals(str) || "telegram_user".equals(str) || "telegram_story".equals(str) || "telegram_channel_boost".equals(str) || "telegram_group_boost".equals(str) || "telegram_chat".equals(str));
                if (z2 && fc7Var2 != null && (message = fc7Var2.k) != null && (messageMedia2 = message.media) != null) {
                    this.q = messageMedia2.force_small_media || (fc7Var4.K3() && !fc7Var2.k.media.force_large_media);
                } else if (z2) {
                    this.q = fc7Var4.K3();
                }
                TLRPC.Message message3 = fc7Var4.k;
                if (message3 != null && (messageMedia = message3.media) != null) {
                    boolean z5 = this.q;
                    messageMedia.force_large_media = !z5;
                    messageMedia.force_small_media = z5;
                }
            }
        }
        kt1 kt1Var = this.x;
        if (kt1Var == null) {
            return;
        }
        jc7 jc7Var = kt1Var.d;
        int i3 = 0;
        while (true) {
            View[] viewArr = kt1Var.f.e;
            if (i3 >= viewArr.length) {
                return;
            }
            View view = viewArr[i3];
            if (view != null) {
                bd7 bd7Var = (bd7) view;
                FrameLayout frameLayout = bd7Var.G;
                if (bd7Var.a == 2) {
                    gd7 gd7Var = bd7Var.I;
                    gd7 gd7Var2 = bd7Var.H;
                    frameLayout.setVisibility((!jc7Var.n || jc7Var.o) ? 0 : 8);
                    gd7Var2.setVisibility(jc7Var.p ? 4 : 0);
                    gd7Var.setVisibility(jc7Var.p ? 0 : 4);
                    frameLayout.animate().alpha(jc7Var.o ? 1.0f : 0.5f).start();
                    gd7Var2.a(jc7Var.q, true);
                    gd7Var.a(jc7Var.q, true);
                    bd7Var.F.a(!jc7Var.r, true);
                    bd7Var.i();
                }
            }
            i3++;
        }
    }

    public final void f(fc7 fc7Var, ac7 ac7Var, long j, ov1 ov1Var) {
        fc7 fc7Var2;
        ov1 ov1Var2;
        hc7 hc7Var;
        int i;
        if (this.i || fc7Var == null || (i = fc7Var.D) == 10 || i == 11 || i == 22 || i == 21 || i == 18 || i == 25 || i == 16) {
            fc7Var2 = null;
            ov1Var2 = null;
        } else {
            fc7Var2 = fc7Var;
            ov1Var2 = ov1Var;
        }
        this.u = fc7Var2 != null && (fc7Var2.c5() || fc7Var2.p4() || fc7Var2.D == 30);
        if (fc7Var2 == null && ov1Var2 == null) {
            this.a = null;
            this.d = null;
            return;
        }
        if (ac7Var != null) {
            hc7Var = new hc7(this, null, 1, ac7Var.d, j, null);
            this.a = hc7Var;
        } else {
            fc7 fc7Var3 = fc7Var2;
            if (fc7Var3 == null) {
                fc7Var3 = ov1Var2.a;
            }
            hc7Var = new hc7(this, null, 1, ho4.t(fc7Var3), j, null);
            this.a = hc7Var;
        }
        if (hc7Var.e.isEmpty()) {
            this.a = null;
            return;
        }
        this.d = ov1Var2;
        if (ov1Var2 != null) {
            this.e = ov1Var2.b;
            this.f = ov1Var2.c;
        }
    }
}
