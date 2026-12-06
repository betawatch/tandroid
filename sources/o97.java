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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class o97 {
    public m97 a;
    public m97 b;
    public m97 c;
    public vv1 d;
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
    public qt1 x;

    public o97(boolean z, boolean z2, boolean z3) {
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

    public final void b(k97 k97Var) {
        TLRPC.WebPage webPage;
        this.w = null;
        if (k97Var != null) {
            CharSequence charSequence = k97Var.v;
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
        m97 m97Var = this.b;
        if (m97Var != null && (arrayList3 = m97Var.e) != null && !arrayList3.isEmpty()) {
            return false;
        }
        m97 m97Var2 = this.a;
        if (m97Var2 != null && (arrayList2 = m97Var2.e) != null && !arrayList2.isEmpty()) {
            return false;
        }
        m97 m97Var3 = this.c;
        return m97Var3 == null || (arrayList = m97Var3.e) == null || arrayList.isEmpty();
    }

    public final void d(ArrayList arrayList, long j) {
        long j2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.g = false;
        this.h = false;
        this.i = ai3.B(j);
        this.j = false;
        if (arrayList == null) {
            this.b = null;
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            k97 k97Var = (k97) arrayList.get(i);
            if (!TextUtils.isEmpty(k97Var.z)) {
                this.g = true;
            }
            if (!this.i && (messageFwdHeader = k97Var.k.fwd_from) != null && messageFwdHeader.from_id == null && !arrayList2.contains(messageFwdHeader.from_name)) {
                arrayList2.add(messageFwdHeader.from_name);
            }
        }
        Boolean bool = Boolean.TRUE;
        m97 m97Var = this.b;
        m97 m97Var2 = new m97(this, bool, 0, arrayList, j, m97Var != null ? m97Var.g : null);
        this.b = m97Var2;
        if (m97Var2.e.isEmpty()) {
            this.b = null;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            k97 k97Var2 = (k97) arrayList.get(i2);
            if (k97Var2.q3()) {
                j2 = k97Var2.k.from_id.user_id;
            } else {
                TLRPC.Chat M0 = qh7.s1(k97Var2.K1).M0(Long.valueOf(k97Var2.k.peer_id.channel_id));
                j2 = -((se2.T(M0) && M0.megagroup && k97Var2.l3()) ? k97Var2.k.fwd_from.from_id.channel_id : k97Var2.k.peer_id.channel_id);
            }
            if (!arrayList3.contains(Long.valueOf(j2))) {
                arrayList3.add(Long.valueOf(j2));
            }
        }
        if (arrayList2.size() + arrayList3.size() > 1) {
            this.j = true;
        }
    }

    public final void e(int i, TLRPC.WebPage webPage, CharSequence charSequence, k97 k97Var, vv1 vv1Var, k97 k97Var2) {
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
            m97 m97Var = this.c;
            boolean z2 = m97Var == null || z;
            if (m97Var == null && k97Var2 != null && (message2 = k97Var2.k) != null) {
                this.r = message2.invert_media;
                TLRPC.MessageMedia messageMedia3 = message2.media;
                if (messageMedia3 != null && messageMedia3.force_small_media) {
                    this.q = true;
                }
            }
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            CharSequence[] charSequenceArr = {new SpannableStringBuilder(ul.o1(charSequence2))};
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.peer_id = tL_peerUser;
            tL_peerUser.user_id = uic.h(i).e();
            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser2;
            tL_peerUser2.user_id = uic.h(i).e();
            tL_message.entities = yw6.d0(i).Y(charSequenceArr, true, true);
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
                this.p = k97.K4(webPage.document);
            } else {
                this.o = false;
            }
            tL_message.out = true;
            tL_message.unread = false;
            if (k97Var != null) {
                tL_message.replyMessage = k97Var.k;
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                tL_message.reply_to = tL_messageReplyHeader;
                if (vv1Var != null) {
                    tL_messageReplyHeader.quote_text = vv1Var.i;
                    int i2 = tL_messageReplyHeader.flags;
                    tL_messageReplyHeader.flags = i2 | 64;
                    ArrayList<TLRPC.MessageEntity> arrayList = vv1Var.j;
                    tL_messageReplyHeader.quote_entities = arrayList;
                    if (arrayList != null) {
                        tL_messageReplyHeader.flags = i2 | yt7.V2;
                    }
                }
            }
            Boolean bool = Boolean.TRUE;
            k97 k97Var3 = new k97(i, tL_message, true, false);
            m97 m97Var2 = new m97(this, bool, 2, xg4.t(k97Var3), k97.B0(k97Var3.k), null);
            this.c = m97Var2;
            if (m97Var2.e.isEmpty()) {
                this.c = null;
            } else {
                k97 k97Var4 = (k97) this.c.e.get(0);
                CharSequence charSequence3 = k97Var4.v;
                if (!(charSequence3 instanceof Spanned) || TextUtils.isEmpty(charSequence3)) {
                    CharSequence charSequence4 = k97Var4.z;
                    if ((charSequence4 instanceof Spanned) && !TextUtils.isEmpty(charSequence4)) {
                        URLSpan[] uRLSpanArr = (URLSpan[]) ((Spanned) k97Var4.v).getSpans(0, k97Var4.z.length(), URLSpan.class);
                        this.n = uRLSpanArr == null || uRLSpanArr.length <= 1;
                    }
                } else {
                    CharSequence charSequence5 = k97Var4.v;
                    URLSpan[] uRLSpanArr2 = (URLSpan[]) ((Spanned) charSequence5).getSpans(0, charSequence5.length(), URLSpan.class);
                    this.n = uRLSpanArr2 == null || uRLSpanArr2.length <= 1;
                }
                boolean z4 = !k97Var4.G0 && !k97Var4.N2 && (k97.o1(k97Var4.k) instanceof TLRPC.TL_messageMediaWebPage) && (k97.o1(k97Var4.k).webpage instanceof TLRPC.TL_webPage);
                TLRPC.WebPage webPage2 = z4 ? k97.o1(k97Var4.k).webpage : null;
                String str = webPage2 != null ? webPage2.type : null;
                this.o = z4 && !k97Var4.w3() && webPage2 != null && (webPage2.photo != null || k97.K4(webPage2.document)) && !((TextUtils.isEmpty(webPage2.description) && TextUtils.isEmpty(webPage2.title)) || k97Var4.r4() || "telegram_megagroup".equals(str) || "telegram_background".equals(str) || "telegram_voicechat".equals(str) || "telegram_videochat".equals(str) || "telegram_livestream".equals(str) || "telegram_user".equals(str) || "telegram_story".equals(str) || "telegram_channel_boost".equals(str) || "telegram_group_boost".equals(str) || "telegram_chat".equals(str));
                if (z2 && k97Var2 != null && (message = k97Var2.k) != null && (messageMedia2 = message.media) != null) {
                    this.q = messageMedia2.force_small_media || (k97Var4.B3() && !k97Var2.k.media.force_large_media);
                } else if (z2) {
                    this.q = k97Var4.B3();
                }
                TLRPC.Message message3 = k97Var4.k;
                if (message3 != null && (messageMedia = message3.media) != null) {
                    boolean z5 = this.q;
                    messageMedia.force_large_media = !z5;
                    messageMedia.force_small_media = z5;
                }
            }
        }
        qt1 qt1Var = this.x;
        if (qt1Var == null) {
            return;
        }
        o97 o97Var = qt1Var.d;
        int i3 = 0;
        while (true) {
            View[] viewArr = qt1Var.f.e;
            if (i3 >= viewArr.length) {
                return;
            }
            View view = viewArr[i3];
            if (view != null) {
                ga7 ga7Var = (ga7) view;
                FrameLayout frameLayout = ga7Var.G;
                if (ga7Var.a == 2) {
                    la7 la7Var = ga7Var.I;
                    la7 la7Var2 = ga7Var.H;
                    frameLayout.setVisibility((!o97Var.n || o97Var.o) ? 0 : 8);
                    la7Var2.setVisibility(o97Var.p ? 4 : 0);
                    la7Var.setVisibility(o97Var.p ? 0 : 4);
                    frameLayout.animate().alpha(o97Var.o ? 1.0f : 0.5f).start();
                    la7Var2.a(o97Var.q, true);
                    la7Var.a(o97Var.q, true);
                    ga7Var.F.a(!o97Var.r, true);
                    ga7Var.i();
                }
            }
            i3++;
        }
    }

    public final void f(k97 k97Var, f97 f97Var, long j, vv1 vv1Var) {
        k97 k97Var2;
        vv1 vv1Var2;
        m97 m97Var;
        int i;
        if (this.i || k97Var == null || (i = k97Var.D) == 10 || i == 11 || i == 22 || i == 21 || i == 18 || i == 25 || i == 16) {
            k97Var2 = null;
            vv1Var2 = null;
        } else {
            k97Var2 = k97Var;
            vv1Var2 = vv1Var;
        }
        this.u = k97Var2 != null && (k97Var2.S4() || k97Var2.g4() || k97Var2.D == 30);
        if (k97Var2 == null && vv1Var2 == null) {
            this.a = null;
            this.d = null;
            return;
        }
        if (f97Var != null) {
            m97Var = new m97(this, null, 1, f97Var.d, j, null);
            this.a = m97Var;
        } else {
            k97 k97Var3 = k97Var2;
            if (k97Var3 == null) {
                k97Var3 = vv1Var2.a;
            }
            m97Var = new m97(this, null, 1, xg4.t(k97Var3), j, null);
            this.a = m97Var;
        }
        if (m97Var.e.isEmpty()) {
            this.a = null;
            return;
        }
        this.d = vv1Var2;
        if (vv1Var2 != null) {
            this.e = vv1Var2.b;
            this.f = vv1Var2.c;
        }
    }
}
