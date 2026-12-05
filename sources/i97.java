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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class i97 {
    public g97 a;
    public g97 b;
    public g97 c;
    public qv1 d;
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
    public lt1 x;

    public i97(boolean z, boolean z2, boolean z3) {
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

    public final void b(e97 e97Var) {
        TLRPC.WebPage webPage;
        this.w = null;
        if (e97Var != null) {
            CharSequence charSequence = e97Var.v;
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
        g97 g97Var = this.b;
        if (g97Var != null && (arrayList3 = g97Var.e) != null && !arrayList3.isEmpty()) {
            return false;
        }
        g97 g97Var2 = this.a;
        if (g97Var2 != null && (arrayList2 = g97Var2.e) != null && !arrayList2.isEmpty()) {
            return false;
        }
        g97 g97Var3 = this.c;
        return g97Var3 == null || (arrayList = g97Var3.e) == null || arrayList.isEmpty();
    }

    public final void d(ArrayList arrayList, long j) {
        long j2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.g = false;
        this.h = false;
        this.i = uh3.B(j);
        this.j = false;
        if (arrayList == null) {
            this.b = null;
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            e97 e97Var = (e97) arrayList.get(i);
            if (!TextUtils.isEmpty(e97Var.z)) {
                this.g = true;
            }
            if (!this.i && (messageFwdHeader = e97Var.k.fwd_from) != null && messageFwdHeader.from_id == null && !arrayList2.contains(messageFwdHeader.from_name)) {
                arrayList2.add(messageFwdHeader.from_name);
            }
        }
        Boolean bool = Boolean.TRUE;
        g97 g97Var = this.b;
        g97 g97Var2 = new g97(this, bool, 0, arrayList, j, g97Var != null ? g97Var.g : null);
        this.b = g97Var2;
        if (g97Var2.e.isEmpty()) {
            this.b = null;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            e97 e97Var2 = (e97) arrayList.get(i2);
            if (e97Var2.q3()) {
                j2 = e97Var2.k.from_id.user_id;
            } else {
                TLRPC.Chat M0 = kh7.s1(e97Var2.K1).M0(Long.valueOf(e97Var2.k.peer_id.channel_id));
                j2 = -((ne2.T(M0) && M0.megagroup && e97Var2.l3()) ? e97Var2.k.fwd_from.from_id.channel_id : e97Var2.k.peer_id.channel_id);
            }
            if (!arrayList3.contains(Long.valueOf(j2))) {
                arrayList3.add(Long.valueOf(j2));
            }
        }
        if (arrayList2.size() + arrayList3.size() > 1) {
            this.j = true;
        }
    }

    public final void e(int i, TLRPC.WebPage webPage, CharSequence charSequence, e97 e97Var, qv1 qv1Var, e97 e97Var2) {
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
            g97 g97Var = this.c;
            boolean z2 = g97Var == null || z;
            if (g97Var == null && e97Var2 != null && (message2 = e97Var2.k) != null) {
                this.r = message2.invert_media;
                TLRPC.MessageMedia messageMedia3 = message2.media;
                if (messageMedia3 != null && messageMedia3.force_small_media) {
                    this.q = true;
                }
            }
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            CharSequence[] charSequenceArr = {new SpannableStringBuilder(pl.o1(charSequence2))};
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.peer_id = tL_peerUser;
            tL_peerUser.user_id = nic.h(i).e();
            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser2;
            tL_peerUser2.user_id = nic.h(i).e();
            tL_message.entities = sw6.d0(i).Y(charSequenceArr, true, true);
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
                this.p = e97.K4(webPage.document);
            } else {
                this.o = false;
            }
            tL_message.out = true;
            tL_message.unread = false;
            if (e97Var != null) {
                tL_message.replyMessage = e97Var.k;
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                tL_message.reply_to = tL_messageReplyHeader;
                if (qv1Var != null) {
                    tL_messageReplyHeader.quote_text = qv1Var.i;
                    int i2 = tL_messageReplyHeader.flags;
                    tL_messageReplyHeader.flags = i2 | 64;
                    ArrayList<TLRPC.MessageEntity> arrayList = qv1Var.j;
                    tL_messageReplyHeader.quote_entities = arrayList;
                    if (arrayList != null) {
                        tL_messageReplyHeader.flags = i2 | rt7.V2;
                    }
                }
            }
            Boolean bool = Boolean.TRUE;
            e97 e97Var3 = new e97(i, tL_message, true, false);
            g97 g97Var2 = new g97(this, bool, 2, tg4.u(e97Var3), e97.B0(e97Var3.k), null);
            this.c = g97Var2;
            if (g97Var2.e.isEmpty()) {
                this.c = null;
            } else {
                e97 e97Var4 = (e97) this.c.e.get(0);
                CharSequence charSequence3 = e97Var4.v;
                if (!(charSequence3 instanceof Spanned) || TextUtils.isEmpty(charSequence3)) {
                    CharSequence charSequence4 = e97Var4.z;
                    if ((charSequence4 instanceof Spanned) && !TextUtils.isEmpty(charSequence4)) {
                        URLSpan[] uRLSpanArr = (URLSpan[]) ((Spanned) e97Var4.v).getSpans(0, e97Var4.z.length(), URLSpan.class);
                        this.n = uRLSpanArr == null || uRLSpanArr.length <= 1;
                    }
                } else {
                    CharSequence charSequence5 = e97Var4.v;
                    URLSpan[] uRLSpanArr2 = (URLSpan[]) ((Spanned) charSequence5).getSpans(0, charSequence5.length(), URLSpan.class);
                    this.n = uRLSpanArr2 == null || uRLSpanArr2.length <= 1;
                }
                boolean z4 = !e97Var4.G0 && !e97Var4.N2 && (e97.o1(e97Var4.k) instanceof TLRPC.TL_messageMediaWebPage) && (e97.o1(e97Var4.k).webpage instanceof TLRPC.TL_webPage);
                TLRPC.WebPage webPage2 = z4 ? e97.o1(e97Var4.k).webpage : null;
                String str = webPage2 != null ? webPage2.type : null;
                this.o = z4 && !e97Var4.w3() && webPage2 != null && (webPage2.photo != null || e97.K4(webPage2.document)) && !((TextUtils.isEmpty(webPage2.description) && TextUtils.isEmpty(webPage2.title)) || e97Var4.r4() || "telegram_megagroup".equals(str) || "telegram_background".equals(str) || "telegram_voicechat".equals(str) || "telegram_videochat".equals(str) || "telegram_livestream".equals(str) || "telegram_user".equals(str) || "telegram_story".equals(str) || "telegram_channel_boost".equals(str) || "telegram_group_boost".equals(str) || "telegram_chat".equals(str));
                if (z2 && e97Var2 != null && (message = e97Var2.k) != null && (messageMedia2 = message.media) != null) {
                    this.q = messageMedia2.force_small_media || (e97Var4.B3() && !e97Var2.k.media.force_large_media);
                } else if (z2) {
                    this.q = e97Var4.B3();
                }
                TLRPC.Message message3 = e97Var4.k;
                if (message3 != null && (messageMedia = message3.media) != null) {
                    boolean z5 = this.q;
                    messageMedia.force_large_media = !z5;
                    messageMedia.force_small_media = z5;
                }
            }
        }
        lt1 lt1Var = this.x;
        if (lt1Var == null) {
            return;
        }
        i97 i97Var = lt1Var.d;
        int i3 = 0;
        while (true) {
            View[] viewArr = lt1Var.f.e;
            if (i3 >= viewArr.length) {
                return;
            }
            View view = viewArr[i3];
            if (view != null) {
                aa7 aa7Var = (aa7) view;
                FrameLayout frameLayout = aa7Var.G;
                if (aa7Var.a == 2) {
                    fa7 fa7Var = aa7Var.I;
                    fa7 fa7Var2 = aa7Var.H;
                    frameLayout.setVisibility((!i97Var.n || i97Var.o) ? 0 : 8);
                    fa7Var2.setVisibility(i97Var.p ? 4 : 0);
                    fa7Var.setVisibility(i97Var.p ? 0 : 4);
                    frameLayout.animate().alpha(i97Var.o ? 1.0f : 0.5f).start();
                    fa7Var2.a(i97Var.q, true);
                    fa7Var.a(i97Var.q, true);
                    aa7Var.F.a(!i97Var.r, true);
                    aa7Var.i();
                }
            }
            i3++;
        }
    }

    public final void f(e97 e97Var, z87 z87Var, long j, qv1 qv1Var) {
        e97 e97Var2;
        qv1 qv1Var2;
        g97 g97Var;
        int i;
        if (this.i || e97Var == null || (i = e97Var.D) == 10 || i == 11 || i == 22 || i == 21 || i == 18 || i == 25 || i == 16) {
            e97Var2 = null;
            qv1Var2 = null;
        } else {
            e97Var2 = e97Var;
            qv1Var2 = qv1Var;
        }
        this.u = e97Var2 != null && (e97Var2.S4() || e97Var2.g4() || e97Var2.D == 30);
        if (e97Var2 == null && qv1Var2 == null) {
            this.a = null;
            this.d = null;
            return;
        }
        if (z87Var != null) {
            g97Var = new g97(this, null, 1, z87Var.d, j, null);
            this.a = g97Var;
        } else {
            e97 e97Var3 = e97Var2;
            if (e97Var3 == null) {
                e97Var3 = qv1Var2.a;
            }
            g97Var = new g97(this, null, 1, tg4.u(e97Var3), j, null);
            this.a = g97Var;
        }
        if (g97Var.e.isEmpty()) {
            this.a = null;
            return;
        }
        this.d = qv1Var2;
        if (qv1Var2 != null) {
            this.e = qv1Var2.b;
            this.f = qv1Var2.c;
        }
    }
}
