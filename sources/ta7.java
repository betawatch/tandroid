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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ta7 {
    public ra7 a;
    public ra7 b;
    public ra7 c;
    public zv1 d;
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
    public ut1 x;

    public ta7(boolean z, boolean z2, boolean z3) {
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

    public final void b(pa7 pa7Var) {
        TLRPC.WebPage webPage;
        this.w = null;
        if (pa7Var != null) {
            CharSequence charSequence = pa7Var.v;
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
        ra7 ra7Var = this.b;
        if (ra7Var != null && (arrayList3 = ra7Var.e) != null && !arrayList3.isEmpty()) {
            return false;
        }
        ra7 ra7Var2 = this.a;
        if (ra7Var2 != null && (arrayList2 = ra7Var2.e) != null && !arrayList2.isEmpty()) {
            return false;
        }
        ra7 ra7Var3 = this.c;
        return ra7Var3 == null || (arrayList = ra7Var3.e) == null || arrayList.isEmpty();
    }

    public final void d(ArrayList arrayList, long j) {
        long j2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.g = false;
        this.h = false;
        this.i = gi3.B(j);
        this.j = false;
        if (arrayList == null) {
            this.b = null;
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            pa7 pa7Var = (pa7) arrayList.get(i);
            if (!TextUtils.isEmpty(pa7Var.z)) {
                this.g = true;
            }
            if (!this.i && (messageFwdHeader = pa7Var.k.fwd_from) != null && messageFwdHeader.from_id == null && !arrayList2.contains(messageFwdHeader.from_name)) {
                arrayList2.add(messageFwdHeader.from_name);
            }
        }
        Boolean bool = Boolean.TRUE;
        ra7 ra7Var = this.b;
        ra7 ra7Var2 = new ra7(this, bool, 0, arrayList, j, ra7Var != null ? ra7Var.g : null);
        this.b = ra7Var2;
        if (ra7Var2.e.isEmpty()) {
            this.b = null;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            pa7 pa7Var2 = (pa7) arrayList.get(i2);
            if (pa7Var2.q3()) {
                j2 = pa7Var2.k.from_id.user_id;
            } else {
                TLRPC.Chat M0 = xi7.s1(pa7Var2.K1).M0(Long.valueOf(pa7Var2.k.peer_id.channel_id));
                j2 = -((we2.T(M0) && M0.megagroup && pa7Var2.l3()) ? pa7Var2.k.fwd_from.from_id.channel_id : pa7Var2.k.peer_id.channel_id);
            }
            if (!arrayList3.contains(Long.valueOf(j2))) {
                arrayList3.add(Long.valueOf(j2));
            }
        }
        if (arrayList2.size() + arrayList3.size() > 1) {
            this.j = true;
        }
    }

    public final void e(int i, TLRPC.WebPage webPage, CharSequence charSequence, pa7 pa7Var, zv1 zv1Var, pa7 pa7Var2) {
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
            ra7 ra7Var = this.c;
            boolean z2 = ra7Var == null || z;
            if (ra7Var == null && pa7Var2 != null && (message2 = pa7Var2.k) != null) {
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
            tL_peerUser.user_id = njc.h(i).e();
            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser2;
            tL_peerUser2.user_id = njc.h(i).e();
            tL_message.entities = dy6.d0(i).Y(charSequenceArr, true, true);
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
                this.p = pa7.K4(webPage.document);
            } else {
                this.o = false;
            }
            tL_message.out = true;
            tL_message.unread = false;
            if (pa7Var != null) {
                tL_message.replyMessage = pa7Var.k;
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                tL_message.reply_to = tL_messageReplyHeader;
                if (zv1Var != null) {
                    tL_messageReplyHeader.quote_text = zv1Var.i;
                    int i2 = tL_messageReplyHeader.flags;
                    tL_messageReplyHeader.flags = i2 | 64;
                    ArrayList<TLRPC.MessageEntity> arrayList = zv1Var.j;
                    tL_messageReplyHeader.quote_entities = arrayList;
                    if (arrayList != null) {
                        tL_messageReplyHeader.flags = i2 | dv7.V2;
                    }
                }
            }
            Boolean bool = Boolean.TRUE;
            pa7 pa7Var3 = new pa7(i, tL_message, true, false);
            ra7 ra7Var2 = new ra7(this, bool, 2, bh4.t(pa7Var3), pa7.B0(pa7Var3.k), null);
            this.c = ra7Var2;
            if (ra7Var2.e.isEmpty()) {
                this.c = null;
            } else {
                pa7 pa7Var4 = (pa7) this.c.e.get(0);
                CharSequence charSequence3 = pa7Var4.v;
                if (!(charSequence3 instanceof Spanned) || TextUtils.isEmpty(charSequence3)) {
                    CharSequence charSequence4 = pa7Var4.z;
                    if ((charSequence4 instanceof Spanned) && !TextUtils.isEmpty(charSequence4)) {
                        URLSpan[] uRLSpanArr = (URLSpan[]) ((Spanned) pa7Var4.v).getSpans(0, pa7Var4.z.length(), URLSpan.class);
                        this.n = uRLSpanArr == null || uRLSpanArr.length <= 1;
                    }
                } else {
                    CharSequence charSequence5 = pa7Var4.v;
                    URLSpan[] uRLSpanArr2 = (URLSpan[]) ((Spanned) charSequence5).getSpans(0, charSequence5.length(), URLSpan.class);
                    this.n = uRLSpanArr2 == null || uRLSpanArr2.length <= 1;
                }
                boolean z4 = !pa7Var4.G0 && !pa7Var4.N2 && (pa7.o1(pa7Var4.k) instanceof TLRPC.TL_messageMediaWebPage) && (pa7.o1(pa7Var4.k).webpage instanceof TLRPC.TL_webPage);
                TLRPC.WebPage webPage2 = z4 ? pa7.o1(pa7Var4.k).webpage : null;
                String str = webPage2 != null ? webPage2.type : null;
                this.o = z4 && !pa7Var4.w3() && webPage2 != null && (webPage2.photo != null || pa7.K4(webPage2.document)) && !((TextUtils.isEmpty(webPage2.description) && TextUtils.isEmpty(webPage2.title)) || pa7Var4.r4() || "telegram_megagroup".equals(str) || "telegram_background".equals(str) || "telegram_voicechat".equals(str) || "telegram_videochat".equals(str) || "telegram_livestream".equals(str) || "telegram_user".equals(str) || "telegram_story".equals(str) || "telegram_channel_boost".equals(str) || "telegram_group_boost".equals(str) || "telegram_chat".equals(str));
                if (z2 && pa7Var2 != null && (message = pa7Var2.k) != null && (messageMedia2 = message.media) != null) {
                    this.q = messageMedia2.force_small_media || (pa7Var4.B3() && !pa7Var2.k.media.force_large_media);
                } else if (z2) {
                    this.q = pa7Var4.B3();
                }
                TLRPC.Message message3 = pa7Var4.k;
                if (message3 != null && (messageMedia = message3.media) != null) {
                    boolean z5 = this.q;
                    messageMedia.force_large_media = !z5;
                    messageMedia.force_small_media = z5;
                }
            }
        }
        ut1 ut1Var = this.x;
        if (ut1Var == null) {
            return;
        }
        ta7 ta7Var = ut1Var.d;
        int i3 = 0;
        while (true) {
            View[] viewArr = ut1Var.f.e;
            if (i3 >= viewArr.length) {
                return;
            }
            View view = viewArr[i3];
            if (view != null) {
                lb7 lb7Var = (lb7) view;
                FrameLayout frameLayout = lb7Var.G;
                if (lb7Var.a == 2) {
                    qb7 qb7Var = lb7Var.I;
                    qb7 qb7Var2 = lb7Var.H;
                    frameLayout.setVisibility((!ta7Var.n || ta7Var.o) ? 0 : 8);
                    qb7Var2.setVisibility(ta7Var.p ? 4 : 0);
                    qb7Var.setVisibility(ta7Var.p ? 0 : 4);
                    frameLayout.animate().alpha(ta7Var.o ? 1.0f : 0.5f).start();
                    qb7Var2.a(ta7Var.q, true);
                    qb7Var.a(ta7Var.q, true);
                    lb7Var.F.a(!ta7Var.r, true);
                    lb7Var.i();
                }
            }
            i3++;
        }
    }

    public final void f(pa7 pa7Var, ka7 ka7Var, long j, zv1 zv1Var) {
        pa7 pa7Var2;
        zv1 zv1Var2;
        ra7 ra7Var;
        int i;
        if (this.i || pa7Var == null || (i = pa7Var.D) == 10 || i == 11 || i == 22 || i == 21 || i == 18 || i == 25 || i == 16) {
            pa7Var2 = null;
            zv1Var2 = null;
        } else {
            pa7Var2 = pa7Var;
            zv1Var2 = zv1Var;
        }
        this.u = pa7Var2 != null && (pa7Var2.S4() || pa7Var2.g4() || pa7Var2.D == 30);
        if (pa7Var2 == null && zv1Var2 == null) {
            this.a = null;
            this.d = null;
            return;
        }
        if (ka7Var != null) {
            ra7Var = new ra7(this, null, 1, ka7Var.d, j, null);
            this.a = ra7Var;
        } else {
            pa7 pa7Var3 = pa7Var2;
            if (pa7Var3 == null) {
                pa7Var3 = zv1Var2.a;
            }
            ra7Var = new ra7(this, null, 1, bh4.t(pa7Var3), j, null);
            this.a = ra7Var;
        }
        if (ra7Var.e.isEmpty()) {
            this.a = null;
            return;
        }
        this.d = zv1Var2;
        if (zv1Var2 != null) {
            this.e = zv1Var2.b;
            this.f = zv1Var2.c;
        }
    }
}
