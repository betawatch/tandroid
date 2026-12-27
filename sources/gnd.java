// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gnd extends LinearLayout {
    public final int a;
    public final long b;
    public final a1b c;
    public final je0 d;
    public final vg0 e;
    public final vy8 f;
    public final ip h;
    public vh7 n;
    public boolean r;
    public boolean s;
    public qhe w;
    public boolean x;
    public float y;

    public gnd(int i, long j, krd krdVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        ub1 ub1Var = new ub1((byte) 9, context, this);
        ub1Var.O(n39.d(null, i, j, ord.I.o()));
        a1b a1bVar = new a1b(context, i);
        this.c = a1bVar;
        ub1Var.addView(a1bVar, tzg.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new je0((krd) null);
        vg0 vg0Var = new vg0(context);
        this.e = vg0Var;
        vg0Var.setRoundRadius(an.M(21.0f));
        ub1Var.addView(vg0Var, tzg.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(ub1Var, tzg.r(-1, -2, 7));
        vy8 vy8Var = new vy8(context, 0, null, krdVar);
        this.f = vy8Var;
        EditTextBoldCursor textView = vy8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        vy8Var.setTextRight(e38.y1);
        ImageView l = kl4.l(context, R.drawable.menu_delete_old);
        qsd.s(l, ord.s6, krdVar, PorterDuff.Mode.SRC_IN);
        vy8Var.addView(l, tzg.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        m6h.a(l);
        l.setOnClickListener(new j(textView, (byte) 3));
        ip ipVar = new ip(context, false, true, false);
        this.h = ipVar;
        ipVar.n = false;
        ipVar.setTypeface(an.o());
        qsd.U(ipVar, ord.k7, krdVar);
        ipVar.setTextSize(an.M(14.0f));
        ipVar.setGravity(17);
        ipVar.setAllowCancel(true);
        ipVar.setScaleProperty(0.6f);
        vy8Var.addView(ipVar, tzg.d(56, 50.0f, e38.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new is6(this, (byte) 21));
        addView(vy8Var, tzg.r(-1, -2, 7));
        a1bVar.setDelegate(new x5b(this, textView, false, (byte) 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final TLRPC.User user, final String str, final boolean z, final boolean z2, boolean z3, final krd krdVar) {
        String str2;
        int i2;
        d01 d01Var;
        int i3;
        int i4;
        boolean z4;
        d01 d01Var2;
        int i5;
        int i6 = i;
        boolean z5 = z2;
        TLRPC.Chat O0 = kq7.w1(i6).O0(Long.valueOf(-j));
        if (O0 == null) {
            return;
        }
        d01 h = de9.h(1, krdVar, context, true);
        LinearLayout j2 = de9.j(context, 1);
        h.Q = j2;
        int i7 = z5 ? -6988581 : z ? -12539616 : -6905171;
        vg0 vg0Var = new vg0(context);
        vg0Var.setImageResource(R.drawable.large_user_tag);
        vg0Var.setBackground(ord.I(an.M(80.0f), i7));
        j2.addView(vg0Var, tzg.t(80, 80, 49, 0, 18, 0, 0));
        int i8 = ord.A6;
        TextView b = c9h.b(context, 20.0f, i8, true, null);
        b.setGravity(17);
        b.setText(qo6.M0(z5 ? 2131743726 : z ? 2131743734 : 2131743728, null));
        j2.addView(b, tzg.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = c9h.b(context, 14.0f, i8, false, null);
        b2.setGravity(17);
        b2.setLineSpacing(an.M(3.0f), 1.0f);
        if (str == null) {
            if (z5) {
                i5 = 2131752130;
            } else if (z) {
                i5 = 2131752131;
            } else {
                str2 = "";
            }
            str2 = qo6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                d01Var = h;
                spannableStringBuilder.setSpan(new zw4(ord.Yd, null), 0, spannableStringBuilder.length(), 33);
                i3 = 2;
                b2.setText(an.L2(an.X2(qo6.a0(null, null, !z5 ? 2131743727 : z ? 2131743735 : 2131743729, zfe.k(user, true), O0.title)), spannableStringBuilder, "un1"));
                j2.addView(b2, tzg.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                j2.addView(linearLayout, tzg.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                while (i4 < i3) {
                    dnd dndVar = new dnd(context, i6);
                    dndVar.setDelegate(new end(i4 == 1, z5));
                    fnd fndVar = new fnd(context, dndVar);
                    fndVar.O(n39.d(null, i6, j, ord.I.o()));
                    fndVar.addView(dndVar, tzg.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(fndVar, tzg.q(0, -1, 1.0f, e38.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    fndVar.setClipToOutline(true);
                    fndVar.setOutlineProvider(new and());
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.from_id = kq7.w1(i6).C1(user.id);
                    tL_message.peer_id = kq7.w1(i6).C1(j);
                    tL_message.message = "";
                    tL_message.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    tL_message.out = false;
                    vh7 vh7Var = new vh7(i6, tL_message, true, false);
                    vh7Var.m2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new vk8(an.M(200.0f)), 0, 1, 33);
                    i3 = 2;
                    spannableStringBuilder2.setSpan(new vk8(an.M(160.0f)), 2, 3, 33);
                    vh7Var.v = spannableStringBuilder2;
                    dndVar.l6 = true;
                    dndVar.q6 = yg2.T(O0) && O0.megagroup;
                    pxa.y();
                    vh7Var.o0(null);
                    pxa.x();
                    dndVar.M3(vh7Var, null, false, false, false);
                    dndVar.setTranslationX(-an.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                }
                z71 g = ayb.g(24, krdVar, context, true);
                z4 = (!yg2.w(25, O0) && (!z || ((!z2 && z3) || zfe.D(user)))) || (yg2.h(O0) && zfe.D(user));
                if (!z4 && !yg2.w(25, O0) && !O0.creator && O0.admin_rights == null && !z2) {
                    TextView b3 = c9h.b(context, 12.0f, ord.s6, false, null);
                    de9.p(b3, 1, null, 2131752506);
                    j2.addView(b3, tzg.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                j2.addView(g, tzg.t(-1, 48, 7, 16, 16, 16, 16));
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    g.setText(geb.k2(qo6.M0(2131743337, null)));
                    d01 d01Var3 = d01Var;
                    g.setOnClickListener(new tld(d01Var3, zArr, (byte) 3));
                    d01Var2 = d01Var3;
                } else {
                    final d01 d01Var4 = d01Var;
                    g.setText(qo6.M0(zfe.D(user) ? TextUtils.isEmpty(str) ? 2131743733 : 2131743731 : TextUtils.isEmpty(str) ? 2131743732 : 2131743730, null));
                    d01Var2 = d01Var4;
                    g.setOnClickListener(new View.OnClickListener() { // from class: ymd
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            d01.this.dismiss();
                            gnd.c(context, i, j, user, str, z, z2, krdVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            kq7.g1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                d01Var2.R0 = true;
                d01Var2.q0(ord.X5);
                d01Var2.m(new jp1(zArr, (byte) 8));
                if (kq7.g1().getInt("showchattagsinfo", 3) <= 0 || !z4) {
                    d01Var2.show();
                } else {
                    c(context, i, j, user, str, z, z2, krdVar);
                    return;
                }
            }
            i2 = -12539616;
        }
        d01Var = h;
        Paint paint = new Paint(1);
        paint.setColor(ord.q1(0.1f, i2));
        spannableStringBuilder.setSpan(new cnd(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        i3 = 2;
        b2.setText(an.L2(an.X2(qo6.a0(null, null, !z5 ? 2131743727 : z ? 2131743735 : 2131743729, zfe.k(user, true), O0.title)), spannableStringBuilder, "un1"));
        j2.addView(b2, tzg.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        j2.addView(linearLayout2, tzg.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (i4 < i3) {
        }
        z71 g2 = ayb.g(24, krdVar, context, true);
        if (yg2.w(25, O0)) {
        }
        if (!z4) {
            TextView b32 = c9h.b(context, 12.0f, ord.s6, false, null);
            de9.p(b32, 1, null, 2131752506);
            j2.addView(b32, tzg.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        j2.addView(g2, tzg.t(-1, 48, 7, 16, 16, 16, 16));
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        d01Var2.R0 = true;
        d01Var2.q0(ord.X5);
        d01Var2.m(new jp1(zArr2, (byte) 8));
        if (kq7.g1().getInt("showchattagsinfo", 3) <= 0) {
        }
        d01Var2.show();
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, krd krdVar) {
        kq7 w1 = kq7.w1(i);
        w1.O0(Long.valueOf(-j));
        d01 h = de9.h(1, krdVar, context, true);
        LinearLayout j2 = de9.j(context, 1);
        h.Q = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i2 = ord.A6;
        TextView b = c9h.b(context, 20.0f, i2, true, null);
        b.setText(qo6.M0(2131748266, null));
        linearLayout.addView(b, tzg.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        qsd.s(imageView, i2, krdVar, PorterDuff.Mode.SRC_IN);
        int i3 = ord.c6;
        e4a d0 = ord.d0(ord.u0(i3, krdVar), 1, an.M(18.0f));
        msd M = qsd.M(i3);
        imageView.setBackground(d0);
        qsd.j(imageView, d0, null, M, krdVar);
        linearLayout.addView(imageView, tzg.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, tzg.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final z71 g = ayb.g(24, krdVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        g.setText(qo6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748271 : z3 ? 2131748272 : 2131748273, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        gnd gndVar = new gnd(i, j, krdVar, context);
        gndVar.setClipToOutline(true);
        gndVar.setOutlineProvider(new bnd());
        qsd.h(ord.X5, krdVar, gndVar);
        gndVar.a(user, str, z, z2, new qhe() { // from class: xmd
            @Override // qhe
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                g.i(qo6.M0((isEmpty && !z && z5) ? 2131748271 : z5 ? 2131748272 : 2131748273, null), true, true);
            }
        });
        j2.addView(gndVar, tzg.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        xod xodVar = new xod(22, krdVar, context);
        xodVar.setText(zfe.D(user) ? qo6.M0(2131748268, null) : qo6.a0(null, null, 2131748267, zfe.r(user)));
        j2.addView(xodVar, tzg.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(g, tzg.t(-1, 48, 7, 14, 19, 14, 12));
        h.R0 = true;
        h.q0(ord.U6);
        g.setOnClickListener(new dj1(g, gndVar, w1, j, user, strArr, i, h, (!TextUtils.isEmpty(str) || z || z2) ? false : true, krdVar));
        imageView.setOnClickListener(new li(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = gndVar.f.getTextView();
        textView.post(new k(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, qhe qheVar) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.a;
        tL_message.from_id = kq7.w1(i).C1(user.id);
        kq7 w1 = kq7.w1(i);
        long j = this.b;
        tL_message.peer_id = w1.C1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        vh7 vh7Var = new vh7(i, tL_message, true, false);
        this.n = vh7Var;
        vh7Var.m2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = an.q;
        spannableStringBuilder.setSpan(new vk8((int) Math.min(point.x * 0.5f, an.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new vk8((int) Math.min(point.x * 0.44f, an.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-j));
        boolean z3 = O0 != null;
        a1b a1bVar = this.c;
        a1bVar.l6 = z3;
        a1bVar.q6 = yg2.T(O0) && O0.megagroup;
        pxa.y();
        this.n.o0(null);
        pxa.x();
        a1bVar.M3(this.n, null, false, false, false);
        je0 je0Var = this.d;
        je0Var.q(user);
        this.e.g(user, je0Var);
        this.w = qheVar;
        this.x = true;
        this.f.o(str, qo6.M0((!TextUtils.isEmpty(str) || z) ? 2131748269 : 2131748270, null), false);
        this.x = false;
    }
}
