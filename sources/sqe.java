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
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sqe extends LinearLayout {
    public final int a;
    public final long b;
    public final ot0 c;
    public final nd0 d;
    public final wf0 e;
    public final in8 f;
    public final xo h;
    public z77 n;
    public boolean r;
    public boolean s;
    public yjf w;
    public boolean x;
    public float y;

    public sqe(int i, long j, wue wueVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        ca1 ca1Var = new ca1((byte) 9, context, this);
        ca1Var.O(ur8.d(null, i, j, ave.I.o()));
        ot0 ot0Var = new ot0(context, i, (byte) 2);
        this.c = ot0Var;
        ca1Var.addView(ot0Var, g2i.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new nd0((wue) null);
        wf0 wf0Var = new wf0(context);
        this.e = wf0Var;
        wf0Var.setRoundRadius(pm.M(21.0f));
        ca1Var.addView(wf0Var, g2i.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(ca1Var, g2i.r(-1, -2, 7));
        in8 in8Var = new in8(context, 0, null, wueVar);
        this.f = in8Var;
        EditTextBoldCursor textView = in8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        in8Var.setTextRight(ws7.y1);
        ImageView m = of4.m(context, R.drawable.menu_delete_old);
        bwe.s(m, ave.s6, wueVar, PorterDuff.Mode.SRC_IN);
        in8Var.addView(m, g2i.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        u8i.a(m);
        m.setOnClickListener(new j(textView, (byte) 3));
        xo xoVar = new xo(context, false, true, false);
        this.h = xoVar;
        xoVar.n = false;
        xoVar.setTypeface(pm.o());
        bwe.U(xoVar, ave.k7, wueVar);
        xoVar.setTextSize(pm.M(14.0f));
        xoVar.setGravity(17);
        xoVar.setAllowCancel(true);
        xoVar.setScaleProperty(0.6f);
        in8Var.addView(xoVar, g2i.d(56, 50.0f, ws7.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new yhb(this, (byte) 1));
        addView(in8Var, g2i.r(-1, -2, 7));
        ot0Var.setDelegate(new k49(this, textView, false, (byte) 14));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0286 A[EDGE_INSN: B:49:0x0286->B:50:0x0286 BREAK  A[LOOP:0: B:27:0x017b->B:43:0x0255], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final s8d s8dVar, final String str, final boolean z, final boolean z2, boolean z3, final wue wueVar) {
        String str2;
        int i2;
        sy0 sy0Var;
        int i3;
        int i4;
        boolean z4;
        sy0 sy0Var2;
        int i5;
        int i6 = i;
        boolean z5 = z2;
        iqb O0 = gg7.w1(i6).O0(Long.valueOf(-j));
        if (O0 == null) {
            return;
        }
        sy0 g = dd8.g(1, wueVar, context, true);
        LinearLayout j2 = dd8.j(context, 1);
        g.Q = j2;
        int i7 = z5 ? -6988581 : z ? -12539616 : -6905171;
        wf0 wf0Var = new wf0(context);
        wf0Var.setImageResource(R.drawable.large_user_tag);
        wf0Var.setBackground(ave.I(pm.M(80.0f), i7));
        j2.addView(wf0Var, g2i.t(80, 80, 49, 0, 18, 0, 0));
        int i8 = ave.A6;
        TextView b = nci.b(context, 20.0f, i8, true, null);
        b.setGravity(17);
        b.setText(rf6.M0(z5 ? 2131743690 : z ? 2131743698 : 2131743692, null));
        j2.addView(b, g2i.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = nci.b(context, 14.0f, i8, false, null);
        b2.setGravity(17);
        b2.setLineSpacing(pm.M(3.0f), 1.0f);
        if (str == null) {
            if (z5) {
                i5 = 2131752130;
            } else if (z) {
                i5 = 2131752131;
            } else {
                str2 = "";
            }
            str2 = rf6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                sy0Var = g;
                spannableStringBuilder.setSpan(new nq4(ave.Yd, null), 0, spannableStringBuilder.length(), 33);
                i3 = 2;
                b2.setText(pm.L2(pm.X2(rf6.a0(null, null, !z5 ? 2131743691 : z ? 2131743699 : 2131743693, iif.k(s8dVar, true), O0.title)), spannableStringBuilder, "un1"));
                j2.addView(b2, g2i.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                j2.addView(linearLayout, g2i.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                while (true) {
                    byte b3 = 3;
                    if (i4 < i3) {
                        break;
                    }
                    ot0 ot0Var = new ot0(context, i6, b3);
                    ot0Var.setDelegate(new rqe(i4 == 1, z5));
                    l05 l05Var = new l05(context, ot0Var);
                    l05Var.O(ur8.d(null, i6, j, ave.I.o()));
                    l05Var.addView(ot0Var, g2i.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(l05Var, g2i.q(0, -1, 1.0f, ws7.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    l05Var.setClipToOutline(true);
                    l05Var.setOutlineProvider(new jk((byte) 20));
                    thc thcVar = new thc();
                    thcVar.from_id = gg7.w1(i6).C1(s8dVar.id);
                    thcVar.peer_id = gg7.w1(i6).C1(j);
                    thcVar.message = "";
                    thcVar.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    thcVar.out = false;
                    z77 z77Var = new z77(i6, thcVar, true, false);
                    z77Var.m2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new s98(pm.M(200.0f)), 0, 1, 33);
                    spannableStringBuilder2.setSpan(new s98(pm.M(160.0f)), 2, 3, 33);
                    z77Var.v = spannableStringBuilder2;
                    ot0Var.l6 = true;
                    ot0Var.q6 = gd2.T(O0) && O0.megagroup;
                    oia.y();
                    z77Var.o0(null);
                    oia.x();
                    ot0Var.O3(z77Var, null, false, false, false);
                    ot0Var.setTranslationX(-pm.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                    i3 = 2;
                }
                k61 i9 = loa.i(24, wueVar, context, true);
                z4 = (!gd2.w(25, O0) && (!z || ((!z2 && z3) || iif.D(s8dVar)))) || (gd2.h(O0) && iif.D(s8dVar));
                if (!z4 && !gd2.w(25, O0) && !O0.creator && O0.admin_rights == null && !z2) {
                    TextView b4 = nci.b(context, 12.0f, ave.s6, false, null);
                    dd8.o(b4, 1, null, 2131752506);
                    j2.addView(b4, g2i.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                j2.addView(i9, g2i.t(-1, 48, 7, 16, 16, 16, 16));
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    i9.setText(zxa.l2(rf6.M0(2131743301, null)));
                    sy0 sy0Var3 = sy0Var;
                    i9.setOnClickListener(new kpe(sy0Var3, zArr, (byte) 2));
                    sy0Var2 = sy0Var3;
                } else {
                    final sy0 sy0Var4 = sy0Var;
                    i9.setText(rf6.M0(iif.D(s8dVar) ? TextUtils.isEmpty(str) ? 2131743697 : 2131743695 : TextUtils.isEmpty(str) ? 2131743696 : 2131743694, null));
                    sy0Var2 = sy0Var4;
                    i9.setOnClickListener(new View.OnClickListener() { // from class: oqe
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            sy0.this.dismiss();
                            sqe.c(context, i, j, s8dVar, str, z, z2, wueVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            gg7.g1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                sy0Var2.R0 = true;
                sy0Var2.p0(ave.X5);
                sy0Var2.n(new an1(zArr, (byte) 8));
                if (gg7.g1().getInt("showchattagsinfo", 3) <= 0 || !z4) {
                    sy0Var2.show();
                } else {
                    c(context, i, j, s8dVar, str, z, z2, wueVar);
                    return;
                }
            }
            i2 = -12539616;
        }
        sy0Var = g;
        Paint paint = new Paint(1);
        paint.setColor(ave.q1(0.1f, i2));
        spannableStringBuilder.setSpan(new qqe(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        i3 = 2;
        b2.setText(pm.L2(pm.X2(rf6.a0(null, null, !z5 ? 2131743691 : z ? 2131743699 : 2131743693, iif.k(s8dVar, true), O0.title)), spannableStringBuilder, "un1"));
        j2.addView(b2, g2i.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        j2.addView(linearLayout2, g2i.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (true) {
            byte b32 = 3;
            if (i4 < i3) {
            }
            ot0Var.q6 = gd2.T(O0) && O0.megagroup;
            oia.y();
            z77Var.o0(null);
            oia.x();
            ot0Var.O3(z77Var, null, false, false, false);
            ot0Var.setTranslationX(-pm.M(140.0f));
            i4++;
            i6 = i;
            z5 = z2;
            i3 = 2;
        }
        k61 i92 = loa.i(24, wueVar, context, true);
        if (gd2.w(25, O0)) {
        }
        if (!z4) {
            TextView b42 = nci.b(context, 12.0f, ave.s6, false, null);
            dd8.o(b42, 1, null, 2131752506);
            j2.addView(b42, g2i.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        j2.addView(i92, g2i.t(-1, 48, 7, 16, 16, 16, 16));
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        sy0Var2.R0 = true;
        sy0Var2.p0(ave.X5);
        sy0Var2.n(new an1(zArr2, (byte) 8));
        if (gg7.g1().getInt("showchattagsinfo", 3) <= 0) {
        }
        sy0Var2.show();
    }

    public static void c(Context context, int i, long j, s8d s8dVar, String str, final boolean z, boolean z2, wue wueVar) {
        gg7 w1 = gg7.w1(i);
        w1.O0(Long.valueOf(-j));
        sy0 g = dd8.g(1, wueVar, context, true);
        LinearLayout j2 = dd8.j(context, 1);
        g.Q = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i2 = ave.A6;
        TextView b = nci.b(context, 20.0f, i2, true, null);
        b.setText(rf6.M0(2131748233, null));
        linearLayout.addView(b, g2i.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        bwe.s(imageView, i2, wueVar, PorterDuff.Mode.SRC_IN);
        int i3 = ave.c6;
        rq9 d0 = ave.d0(ave.u0(i3, wueVar), 1, pm.M(18.0f));
        xve M = bwe.M(i3);
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, M, wueVar);
        linearLayout.addView(imageView, g2i.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, g2i.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final k61 i4 = loa.i(24, wueVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        i4.setText(rf6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748238 : z3 ? 2131748239 : 2131748240, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        sqe sqeVar = new sqe(i, j, wueVar, context);
        sqeVar.setClipToOutline(true);
        sqeVar.setOutlineProvider(new jk((byte) 21));
        bwe.h(ave.X5, wueVar, sqeVar);
        sqeVar.a(s8dVar, str, z, z2, new yjf() { // from class: nqe
            @Override // yjf
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                i4.i(rf6.M0((isEmpty && !z && z5) ? 2131748238 : z5 ? 2131748239 : 2131748240, null), true, true);
            }
        });
        j2.addView(sqeVar, g2i.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        hse hseVar = new hse(22, wueVar, context);
        hseVar.setText(iif.D(s8dVar) ? rf6.M0(2131748235, null) : rf6.a0(null, null, 2131748234, iif.r(s8dVar)));
        j2.addView(hseVar, g2i.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(i4, g2i.t(-1, 48, 7, 14, 19, 14, 12));
        g.R0 = true;
        g.p0(ave.U6);
        i4.setOnClickListener(new eh1(i4, sqeVar, w1, j, s8dVar, strArr, i, g, (!TextUtils.isEmpty(str) || z || z2) ? false : true, wueVar));
        imageView.setOnClickListener(new mi(g, (byte) 5));
        g.show();
        EditTextBoldCursor textView = sqeVar.f.getTextView();
        textView.post(new k(textView, (byte) 8));
    }

    public final void a(s8d s8dVar, String str, boolean z, boolean z2, yjf yjfVar) {
        thc thcVar = new thc();
        int i = this.a;
        thcVar.from_id = gg7.w1(i).C1(s8dVar.id);
        gg7 w1 = gg7.w1(i);
        long j = this.b;
        thcVar.peer_id = w1.C1(j);
        thcVar.message = "";
        thcVar.date = ConnectionsManager.getInstance(i).getCurrentTime();
        thcVar.out = false;
        this.r = z;
        this.s = z2;
        z77 z77Var = new z77(i, thcVar, true, false);
        this.n = z77Var;
        z77Var.m2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = pm.q;
        spannableStringBuilder.setSpan(new s98((int) Math.min(point.x * 0.5f, pm.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new s98((int) Math.min(point.x * 0.44f, pm.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
        boolean z3 = O0 != null;
        ot0 ot0Var = this.c;
        ot0Var.l6 = z3;
        ot0Var.q6 = gd2.T(O0) && O0.megagroup;
        oia.y();
        this.n.o0(null);
        oia.x();
        ot0Var.O3(this.n, null, false, false, false);
        nd0 nd0Var = this.d;
        nd0Var.p(s8dVar);
        this.e.g(s8dVar, nd0Var);
        this.w = yjfVar;
        this.x = true;
        this.f.o(str, rf6.M0((!TextUtils.isEmpty(str) || z) ? 2131748236 : 2131748237, null), false);
        this.x = false;
    }
}
