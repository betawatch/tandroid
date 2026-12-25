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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class uh7 {
    public sh7 a;
    public sh7 b;
    public sh7 c;
    public lx1 d;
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
    public fv1 x;

    public uh7(boolean z, boolean z2, boolean z3) {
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

    public final void b(qh7 qh7Var) {
        TLRPC.WebPage webPage;
        this.w = null;
        if (qh7Var != null) {
            CharSequence charSequence = qh7Var.v;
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
        sh7 sh7Var = this.b;
        if (sh7Var != null && (arrayList3 = sh7Var.e) != null && !arrayList3.isEmpty()) {
            return false;
        }
        sh7 sh7Var2 = this.a;
        if (sh7Var2 != null && (arrayList2 = sh7Var2.e) != null && !arrayList2.isEmpty()) {
            return false;
        }
        sh7 sh7Var3 = this.c;
        return sh7Var3 == null || (arrayList = sh7Var3.e) == null || arrayList.isEmpty();
    }

    public final void d(ArrayList arrayList, long j) {
        long j2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.g = false;
        this.h = false;
        this.i = im3.B(j);
        this.j = false;
        if (arrayList == null) {
            this.b = null;
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            qh7 qh7Var = (qh7) arrayList.get(i);
            if (!TextUtils.isEmpty(qh7Var.z)) {
                this.g = true;
            }
            if (!this.i && (messageFwdHeader = qh7Var.k.fwd_from) != null && messageFwdHeader.from_id == null && !arrayList2.contains(messageFwdHeader.from_name)) {
                arrayList2.add(messageFwdHeader.from_name);
            }
        }
        Boolean bool = Boolean.TRUE;
        sh7 sh7Var = this.b;
        sh7 sh7Var2 = new sh7(this, bool, 0, arrayList, j, sh7Var != null ? sh7Var.g : null);
        this.b = sh7Var2;
        if (sh7Var2.e.isEmpty()) {
            this.b = null;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            qh7 qh7Var2 = (qh7) arrayList.get(i2);
            if (qh7Var2.B3()) {
                j2 = qh7Var2.k.from_id.user_id;
            } else {
                TLRPC.Chat O0 = cq7.w1(qh7Var2.K1).O0(Long.valueOf(qh7Var2.k.peer_id.channel_id));
                j2 = -((fh2.T(O0) && O0.megagroup && qh7Var2.w3()) ? qh7Var2.k.fwd_from.from_id.channel_id : qh7Var2.k.peer_id.channel_id);
            }
            if (!arrayList3.contains(Long.valueOf(j2))) {
                arrayList3.add(Long.valueOf(j2));
            }
        }
        if (arrayList2.size() + arrayList3.size() > 1) {
            this.j = true;
        }
    }

    public final void e(int i, TLRPC.WebPage webPage, CharSequence charSequence, qh7 qh7Var, lx1 lx1Var, qh7 qh7Var2) {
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
            sh7 sh7Var = this.c;
            boolean z2 = sh7Var == null || z;
            if (sh7Var == null && qh7Var2 != null && (message2 = qh7Var2.k) != null) {
                this.r = message2.invert_media;
                TLRPC.MessageMedia messageMedia3 = message2.media;
                if (messageMedia3 != null && messageMedia3.force_small_media) {
                    this.q = true;
                }
            }
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            CharSequence[] charSequenceArr = {new SpannableStringBuilder(cn.q1(charSequence2))};
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.peer_id = tL_peerUser;
            tL_peerUser.user_id = yuc.h(i).e();
            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser2;
            tL_peerUser2.user_id = yuc.h(i).e();
            tL_message.entities = i57.e0(i).Z(charSequenceArr, true, true);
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
                this.p = qh7.W4(webPage.document);
            } else {
                this.o = false;
            }
            tL_message.out = true;
            tL_message.unread = false;
            if (qh7Var != null) {
                tL_message.replyMessage = qh7Var.k;
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                tL_message.reply_to = tL_messageReplyHeader;
                if (lx1Var != null) {
                    tL_messageReplyHeader.quote_text = lx1Var.i;
                    int i2 = tL_messageReplyHeader.flags;
                    tL_messageReplyHeader.flags = i2 | 64;
                    ArrayList<TLRPC.MessageEntity> arrayList = lx1Var.j;
                    tL_messageReplyHeader.quote_entities = arrayList;
                    if (arrayList != null) {
                        tL_messageReplyHeader.flags = i2 | v28.V2;
                    }
                }
            }
            Boolean bool = Boolean.TRUE;
            qh7 qh7Var3 = new qh7(i, tL_message, true, false);
            sh7 sh7Var2 = new sh7(this, bool, 2, jz6.s(qh7Var3), qh7.E0(qh7Var3.k), null);
            this.c = sh7Var2;
            if (sh7Var2.e.isEmpty()) {
                this.c = null;
            } else {
                qh7 qh7Var4 = (qh7) this.c.e.get(0);
                CharSequence charSequence3 = qh7Var4.v;
                if (!(charSequence3 instanceof Spanned) || TextUtils.isEmpty(charSequence3)) {
                    CharSequence charSequence4 = qh7Var4.z;
                    if ((charSequence4 instanceof Spanned) && !TextUtils.isEmpty(charSequence4)) {
                        URLSpan[] uRLSpanArr = (URLSpan[]) ((Spanned) qh7Var4.v).getSpans(0, qh7Var4.z.length(), URLSpan.class);
                        this.n = uRLSpanArr == null || uRLSpanArr.length <= 1;
                    }
                } else {
                    CharSequence charSequence5 = qh7Var4.v;
                    URLSpan[] uRLSpanArr2 = (URLSpan[]) ((Spanned) charSequence5).getSpans(0, charSequence5.length(), URLSpan.class);
                    this.n = uRLSpanArr2 == null || uRLSpanArr2.length <= 1;
                }
                boolean z4 = !qh7Var4.G0 && !qh7Var4.O2 && (qh7.r1(qh7Var4.k) instanceof TLRPC.TL_messageMediaWebPage) && (qh7.r1(qh7Var4.k).webpage instanceof TLRPC.TL_webPage);
                TLRPC.WebPage webPage2 = z4 ? qh7.r1(qh7Var4.k).webpage : null;
                String str = webPage2 != null ? webPage2.type : null;
                this.o = z4 && !qh7Var4.H3() && webPage2 != null && (webPage2.photo != null || qh7.W4(webPage2.document)) && !((TextUtils.isEmpty(webPage2.description) && TextUtils.isEmpty(webPage2.title)) || qh7Var4.C4() || "telegram_megagroup".equals(str) || "telegram_background".equals(str) || "telegram_voicechat".equals(str) || "telegram_videochat".equals(str) || "telegram_livestream".equals(str) || "telegram_user".equals(str) || "telegram_story".equals(str) || "telegram_channel_boost".equals(str) || "telegram_group_boost".equals(str) || "telegram_chat".equals(str));
                if (z2 && qh7Var2 != null && (message = qh7Var2.k) != null && (messageMedia2 = message.media) != null) {
                    this.q = messageMedia2.force_small_media || (qh7Var4.M3() && !qh7Var2.k.media.force_large_media);
                } else if (z2) {
                    this.q = qh7Var4.M3();
                }
                TLRPC.Message message3 = qh7Var4.k;
                if (message3 != null && (messageMedia = message3.media) != null) {
                    boolean z5 = this.q;
                    messageMedia.force_large_media = !z5;
                    messageMedia.force_small_media = z5;
                }
            }
        }
        fv1 fv1Var = this.x;
        if (fv1Var == null) {
            return;
        }
        uh7 uh7Var = fv1Var.d;
        int i3 = 0;
        while (true) {
            View[] viewArr = fv1Var.f.e;
            if (i3 >= viewArr.length) {
                return;
            }
            View view = viewArr[i3];
            if (view != null) {
                mi7 mi7Var = (mi7) view;
                FrameLayout frameLayout = mi7Var.J;
                if (mi7Var.a == 2) {
                    ri7 ri7Var = mi7Var.L;
                    ri7 ri7Var2 = mi7Var.K;
                    frameLayout.setVisibility((!uh7Var.n || uh7Var.o) ? 0 : 8);
                    ri7Var2.setVisibility(uh7Var.p ? 4 : 0);
                    ri7Var.setVisibility(uh7Var.p ? 0 : 4);
                    frameLayout.animate().alpha(uh7Var.o ? 1.0f : 0.5f).start();
                    ri7Var2.a(uh7Var.q, true);
                    ri7Var.a(uh7Var.q, true);
                    mi7Var.I.a(!uh7Var.r, true);
                    mi7Var.i();
                }
            }
            i3++;
        }
    }

    public final void f(qh7 qh7Var, lh7 lh7Var, long j, lx1 lx1Var) {
        qh7 qh7Var2;
        lx1 lx1Var2;
        sh7 sh7Var;
        int i;
        if (this.i || qh7Var == null || (i = qh7Var.D) == 10 || i == 11 || i == 22 || i == 21 || i == 18 || i == 25 || i == 16) {
            qh7Var2 = null;
            lx1Var2 = null;
        } else {
            qh7Var2 = qh7Var;
            lx1Var2 = lx1Var;
        }
        this.u = qh7Var2 != null && (qh7Var2.e5() || qh7Var2.r4() || qh7Var2.D == 30);
        if (qh7Var2 == null && lx1Var2 == null) {
            this.a = null;
            this.d = null;
            return;
        }
        if (lh7Var != null) {
            sh7Var = new sh7(this, null, 1, lh7Var.d, j, null);
            this.a = sh7Var;
        } else {
            qh7 qh7Var3 = qh7Var2;
            if (qh7Var3 == null) {
                qh7Var3 = lx1Var2.a;
            }
            sh7Var = new sh7(this, null, 1, jz6.s(qh7Var3), j, null);
            this.a = sh7Var;
        }
        if (sh7Var.e.isEmpty()) {
            this.a = null;
            return;
        }
        this.d = lx1Var2;
        if (lx1Var2 != null) {
            this.e = lx1Var2.b;
            this.f = lx1Var2.c;
        }
    }
}
