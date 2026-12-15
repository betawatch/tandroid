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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bb7 {
    public za7 a;
    public za7 b;
    public za7 c;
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
    public rt1 x;

    public bb7(boolean z, boolean z2, boolean z3) {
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

    public final void b(xa7 xa7Var) {
        TLRPC.WebPage webPage;
        this.w = null;
        if (xa7Var != null) {
            CharSequence charSequence = xa7Var.v;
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
        za7 za7Var = this.b;
        if (za7Var != null && (arrayList3 = za7Var.e) != null && !arrayList3.isEmpty()) {
            return false;
        }
        za7 za7Var2 = this.a;
        if (za7Var2 != null && (arrayList2 = za7Var2.e) != null && !arrayList2.isEmpty()) {
            return false;
        }
        za7 za7Var3 = this.c;
        return za7Var3 == null || (arrayList = za7Var3.e) == null || arrayList.isEmpty();
    }

    public final void d(ArrayList arrayList, long j) {
        long j2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.g = false;
        this.h = false;
        this.i = ri3.B(j);
        this.j = false;
        if (arrayList == null) {
            this.b = null;
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            xa7 xa7Var = (xa7) arrayList.get(i);
            if (!TextUtils.isEmpty(xa7Var.z)) {
                this.g = true;
            }
            if (!this.i && (messageFwdHeader = xa7Var.k.fwd_from) != null && messageFwdHeader.from_id == null && !arrayList2.contains(messageFwdHeader.from_name)) {
                arrayList2.add(messageFwdHeader.from_name);
            }
        }
        Boolean bool = Boolean.TRUE;
        za7 za7Var = this.b;
        za7 za7Var2 = new za7(this, bool, 0, arrayList, j, za7Var != null ? za7Var.g : null);
        this.b = za7Var2;
        if (za7Var2.e.isEmpty()) {
            this.b = null;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            xa7 xa7Var2 = (xa7) arrayList.get(i2);
            if (xa7Var2.r3()) {
                j2 = xa7Var2.k.from_id.user_id;
            } else {
                TLRPC.Chat M0 = ij7.s1(xa7Var2.K1).M0(Long.valueOf(xa7Var2.k.peer_id.channel_id));
                j2 = -((bf2.T(M0) && M0.megagroup && xa7Var2.m3()) ? xa7Var2.k.fwd_from.from_id.channel_id : xa7Var2.k.peer_id.channel_id);
            }
            if (!arrayList3.contains(Long.valueOf(j2))) {
                arrayList3.add(Long.valueOf(j2));
            }
        }
        if (arrayList2.size() + arrayList3.size() > 1) {
            this.j = true;
        }
    }

    public final void e(int i, TLRPC.WebPage webPage, CharSequence charSequence, xa7 xa7Var, vv1 vv1Var, xa7 xa7Var2) {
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
            za7 za7Var = this.c;
            boolean z2 = za7Var == null || z;
            if (za7Var == null && xa7Var2 != null && (message2 = xa7Var2.k) != null) {
                this.r = message2.invert_media;
                TLRPC.MessageMedia messageMedia3 = message2.media;
                if (messageMedia3 != null && messageMedia3.force_small_media) {
                    this.q = true;
                }
            }
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            CharSequence[] charSequenceArr = {new SpannableStringBuilder(bm.p1(charSequence2))};
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.peer_id = tL_peerUser;
            tL_peerUser.user_id = wkc.h(i).e();
            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser2;
            tL_peerUser2.user_id = wkc.h(i).e();
            tL_message.entities = my6.d0(i).Y(charSequenceArr, true, true);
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
                this.p = xa7.M4(webPage.document);
            } else {
                this.o = false;
            }
            tL_message.out = true;
            tL_message.unread = false;
            if (xa7Var != null) {
                tL_message.replyMessage = xa7Var.k;
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                tL_message.reply_to = tL_messageReplyHeader;
                if (vv1Var != null) {
                    tL_messageReplyHeader.quote_text = vv1Var.i;
                    int i2 = tL_messageReplyHeader.flags;
                    tL_messageReplyHeader.flags = i2 | 64;
                    ArrayList<TLRPC.MessageEntity> arrayList = vv1Var.j;
                    tL_messageReplyHeader.quote_entities = arrayList;
                    if (arrayList != null) {
                        tL_messageReplyHeader.flags = i2 | ov7.V2;
                    }
                }
            }
            Boolean bool = Boolean.TRUE;
            xa7 xa7Var3 = new xa7(i, tL_message, true, false);
            za7 za7Var2 = new za7(this, bool, 2, go4.t(xa7Var3), xa7.B0(xa7Var3.k), null);
            this.c = za7Var2;
            if (za7Var2.e.isEmpty()) {
                this.c = null;
            } else {
                xa7 xa7Var4 = (xa7) this.c.e.get(0);
                CharSequence charSequence3 = xa7Var4.v;
                if (!(charSequence3 instanceof Spanned) || TextUtils.isEmpty(charSequence3)) {
                    CharSequence charSequence4 = xa7Var4.z;
                    if ((charSequence4 instanceof Spanned) && !TextUtils.isEmpty(charSequence4)) {
                        URLSpan[] uRLSpanArr = (URLSpan[]) ((Spanned) xa7Var4.v).getSpans(0, xa7Var4.z.length(), URLSpan.class);
                        this.n = uRLSpanArr == null || uRLSpanArr.length <= 1;
                    }
                } else {
                    CharSequence charSequence5 = xa7Var4.v;
                    URLSpan[] uRLSpanArr2 = (URLSpan[]) ((Spanned) charSequence5).getSpans(0, charSequence5.length(), URLSpan.class);
                    this.n = uRLSpanArr2 == null || uRLSpanArr2.length <= 1;
                }
                boolean z4 = !xa7Var4.G0 && !xa7Var4.N2 && (xa7.o1(xa7Var4.k) instanceof TLRPC.TL_messageMediaWebPage) && (xa7.o1(xa7Var4.k).webpage instanceof TLRPC.TL_webPage);
                TLRPC.WebPage webPage2 = z4 ? xa7.o1(xa7Var4.k).webpage : null;
                String str = webPage2 != null ? webPage2.type : null;
                this.o = z4 && !xa7Var4.x3() && webPage2 != null && (webPage2.photo != null || xa7.M4(webPage2.document)) && !((TextUtils.isEmpty(webPage2.description) && TextUtils.isEmpty(webPage2.title)) || xa7Var4.s4() || "telegram_megagroup".equals(str) || "telegram_background".equals(str) || "telegram_voicechat".equals(str) || "telegram_videochat".equals(str) || "telegram_livestream".equals(str) || "telegram_user".equals(str) || "telegram_story".equals(str) || "telegram_channel_boost".equals(str) || "telegram_group_boost".equals(str) || "telegram_chat".equals(str));
                if (z2 && xa7Var2 != null && (message = xa7Var2.k) != null && (messageMedia2 = message.media) != null) {
                    this.q = messageMedia2.force_small_media || (xa7Var4.C3() && !xa7Var2.k.media.force_large_media);
                } else if (z2) {
                    this.q = xa7Var4.C3();
                }
                TLRPC.Message message3 = xa7Var4.k;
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
        bb7 bb7Var = rt1Var.d;
        int i3 = 0;
        while (true) {
            View[] viewArr = rt1Var.f.e;
            if (i3 >= viewArr.length) {
                return;
            }
            View view = viewArr[i3];
            if (view != null) {
                sb7 sb7Var = (sb7) view;
                FrameLayout frameLayout = sb7Var.G;
                if (sb7Var.a == 2) {
                    xb7 xb7Var = sb7Var.I;
                    xb7 xb7Var2 = sb7Var.H;
                    frameLayout.setVisibility((!bb7Var.n || bb7Var.o) ? 0 : 8);
                    xb7Var2.setVisibility(bb7Var.p ? 4 : 0);
                    xb7Var.setVisibility(bb7Var.p ? 0 : 4);
                    frameLayout.animate().alpha(bb7Var.o ? 1.0f : 0.5f).start();
                    xb7Var2.a(bb7Var.q, true);
                    xb7Var.a(bb7Var.q, true);
                    sb7Var.F.a(!bb7Var.r, true);
                    sb7Var.i();
                }
            }
            i3++;
        }
    }

    public final void f(xa7 xa7Var, sa7 sa7Var, long j, vv1 vv1Var) {
        xa7 xa7Var2;
        vv1 vv1Var2;
        za7 za7Var;
        int i;
        if (this.i || xa7Var == null || (i = xa7Var.D) == 10 || i == 11 || i == 22 || i == 21 || i == 18 || i == 25 || i == 16) {
            xa7Var2 = null;
            vv1Var2 = null;
        } else {
            xa7Var2 = xa7Var;
            vv1Var2 = vv1Var;
        }
        this.u = xa7Var2 != null && (xa7Var2.U4() || xa7Var2.h4() || xa7Var2.D == 30);
        if (xa7Var2 == null && vv1Var2 == null) {
            this.a = null;
            this.d = null;
            return;
        }
        if (sa7Var != null) {
            za7Var = new za7(this, null, 1, sa7Var.d, j, null);
            this.a = za7Var;
        } else {
            xa7 xa7Var3 = xa7Var2;
            if (xa7Var3 == null) {
                xa7Var3 = vv1Var2.a;
            }
            za7Var = new za7(this, null, 1, go4.t(xa7Var3), j, null);
            this.a = za7Var;
        }
        if (za7Var.e.isEmpty()) {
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
