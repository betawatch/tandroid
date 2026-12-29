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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class phe extends LinearLayout {
    public final int a;
    public final long b;
    public final zt0 c;
    public final sd0 d;
    public final cg0 e;
    public final ds8 f;
    public final vo h;
    public dc7 n;
    public boolean r;
    public boolean s;
    public ubf w;
    public boolean x;
    public float y;

    public phe(int i, long j, ule uleVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        qa1 qa1Var = new qa1((byte) 9, context, this);
        qa1Var.O(tw8.d(null, i, j, yle.I.o()));
        zt0 zt0Var = new zt0(context, i, (byte) 2);
        this.c = zt0Var;
        qa1Var.addView(zt0Var, euh.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new sd0((ule) null);
        cg0 cg0Var = new cg0(context);
        this.e = cg0Var;
        cg0Var.setRoundRadius(nm.M(21.0f));
        qa1Var.addView(cg0Var, euh.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(qa1Var, euh.r(-1, -2, 7));
        ds8 ds8Var = new ds8(context, 0, null, uleVar);
        this.f = ds8Var;
        EditTextBoldCursor textView = ds8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        ds8Var.setTextRight(ex7.y1);
        ImageView l = sh4.l(context, R.drawable.menu_delete_old);
        ane.s(l, yle.s6, uleVar, PorterDuff.Mode.SRC_IN);
        ds8Var.addView(l, euh.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        u0i.a(l);
        l.setOnClickListener(new j(textView, (byte) 3));
        vo voVar = new vo(context, false, true, false);
        this.h = voVar;
        voVar.n = false;
        voVar.setTypeface(nm.o());
        ane.U(voVar, yle.k7, uleVar);
        voVar.setTextSize(nm.M(14.0f));
        voVar.setGravity(17);
        voVar.setAllowCancel(true);
        voVar.setScaleProperty(0.6f);
        ds8Var.addView(voVar, euh.d(56, 50.0f, ex7.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new i25(this, (byte) 26));
        addView(ds8Var, euh.r(-1, -2, 7));
        zt0Var.setDelegate(new uk9(this, textView, (byte) 10));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0285 A[EDGE_INSN: B:49:0x0285->B:50:0x0285 BREAK  A[LOOP:0: B:27:0x017b->B:43:0x0255], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final k2d k2dVar, final String str, final boolean z, final boolean z2, boolean z3, final ule uleVar) {
        String str2;
        int i2;
        dz0 dz0Var;
        int i3;
        int i4;
        boolean z4;
        dz0 dz0Var2;
        int i5;
        int i6 = i;
        boolean z5 = z2;
        bxb O0 = mk7.w1(i6).O0(Long.valueOf(-j));
        if (O0 == null) {
            return;
        }
        dz0 h = y69.h(1, uleVar, context, true);
        LinearLayout j2 = y69.j(context, 1);
        h.Q = j2;
        int i7 = z5 ? -6988581 : z ? -12539616 : -6905171;
        cg0 cg0Var = new cg0(context);
        cg0Var.setImageResource(R.drawable.large_user_tag);
        cg0Var.setBackground(yle.I(nm.M(80.0f), i7));
        j2.addView(cg0Var, euh.t(80, 80, 49, 0, 18, 0, 0));
        int i8 = yle.A6;
        TextView b = s3i.b(context, 20.0f, i8, true, null);
        b.setGravity(17);
        b.setText(fj6.M0(z5 ? 2131743692 : z ? 2131743700 : 2131743694, null));
        j2.addView(b, euh.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = s3i.b(context, 14.0f, i8, false, null);
        b2.setGravity(17);
        b2.setLineSpacing(nm.M(3.0f), 1.0f);
        if (str == null) {
            if (z5) {
                i5 = 2131752130;
            } else if (z) {
                i5 = 2131752131;
            } else {
                str2 = "";
            }
            str2 = fj6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                dz0Var = h;
                spannableStringBuilder.setSpan(new bt4(yle.Yd, null), 0, spannableStringBuilder.length(), 33);
                i3 = 2;
                b2.setText(nm.L2(nm.X2(fj6.a0(null, null, !z5 ? 2131743693 : z ? 2131743701 : 2131743695, faf.k(k2dVar, true), O0.title)), spannableStringBuilder, "un1"));
                j2.addView(b2, euh.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                j2.addView(linearLayout, euh.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                while (true) {
                    byte b3 = 3;
                    if (i4 < i3) {
                        break;
                    }
                    zt0 zt0Var = new zt0(context, i6, b3);
                    zt0Var.setDelegate(new ohe(i4 == 1, z5));
                    b98 b98Var = new b98(context, zt0Var);
                    b98Var.O(tw8.d(null, i6, j, yle.I.o()));
                    b98Var.addView(zt0Var, euh.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(b98Var, euh.q(0, -1, 1.0f, ex7.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    b98Var.setClipToOutline(true);
                    b98Var.setOutlineProvider(new hk((byte) 20));
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.from_id = mk7.w1(i6).C1(k2dVar.id);
                    tL_message.peer_id = mk7.w1(i6).C1(j);
                    tL_message.message = "";
                    tL_message.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    tL_message.out = false;
                    dc7 dc7Var = new dc7(i6, tL_message, true, false);
                    dc7Var.m2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new je8(nm.M(200.0f)), 0, 1, 33);
                    i3 = 2;
                    spannableStringBuilder2.setSpan(new je8(nm.M(160.0f)), 2, 3, 33);
                    dc7Var.v = spannableStringBuilder2;
                    zt0Var.l6 = true;
                    zt0Var.q6 = qe2.T(O0) && O0.megagroup;
                    apa.y();
                    dc7Var.o0(null);
                    apa.x();
                    zt0Var.O3(dc7Var, null, false, false, false);
                    zt0Var.setTranslationX(-nm.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                }
                w61 h2 = mob.h(24, uleVar, context, true);
                z4 = (!qe2.w(25, O0) && (!z || ((!z2 && z3) || faf.D(k2dVar)))) || (qe2.h(O0) && faf.D(k2dVar));
                if (!z4 && !qe2.w(25, O0) && !O0.creator && O0.admin_rights == null && !z2) {
                    TextView b4 = s3i.b(context, 12.0f, yle.s6, false, null);
                    y69.p(b4, 1, null, 2131752506);
                    j2.addView(b4, euh.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                j2.addView(h2, euh.t(-1, 48, 7, 16, 16, 16, 16));
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    h2.setText(v4b.k2(fj6.M0(2131743303, null)));
                    dz0 dz0Var3 = dz0Var;
                    h2.setOnClickListener(new hge(dz0Var3, zArr, (byte) 3));
                    dz0Var2 = dz0Var3;
                } else {
                    final dz0 dz0Var4 = dz0Var;
                    h2.setText(fj6.M0(faf.D(k2dVar) ? TextUtils.isEmpty(str) ? 2131743699 : 2131743697 : TextUtils.isEmpty(str) ? 2131743698 : 2131743696, null));
                    dz0Var2 = dz0Var4;
                    h2.setOnClickListener(new View.OnClickListener() { // from class: lhe
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            dz0.this.dismiss();
                            phe.c(context, i, j, k2dVar, str, z, z2, uleVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            mk7.g1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                dz0Var2.R0 = true;
                dz0Var2.q0(yle.X5);
                dz0Var2.m(new zn1(zArr, (byte) 8));
                if (mk7.g1().getInt("showchattagsinfo", 3) <= 0 || !z4) {
                    dz0Var2.show();
                } else {
                    c(context, i, j, k2dVar, str, z, z2, uleVar);
                    return;
                }
            }
            i2 = -12539616;
        }
        dz0Var = h;
        Paint paint = new Paint(1);
        paint.setColor(yle.q1(0.1f, i2));
        spannableStringBuilder.setSpan(new nhe(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        i3 = 2;
        b2.setText(nm.L2(nm.X2(fj6.a0(null, null, !z5 ? 2131743693 : z ? 2131743701 : 2131743695, faf.k(k2dVar, true), O0.title)), spannableStringBuilder, "un1"));
        j2.addView(b2, euh.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        j2.addView(linearLayout2, euh.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (true) {
            byte b32 = 3;
            if (i4 < i3) {
            }
            zt0Var.q6 = qe2.T(O0) && O0.megagroup;
            apa.y();
            dc7Var.o0(null);
            apa.x();
            zt0Var.O3(dc7Var, null, false, false, false);
            zt0Var.setTranslationX(-nm.M(140.0f));
            i4++;
            i6 = i;
            z5 = z2;
        }
        w61 h22 = mob.h(24, uleVar, context, true);
        if (qe2.w(25, O0)) {
        }
        if (!z4) {
            TextView b42 = s3i.b(context, 12.0f, yle.s6, false, null);
            y69.p(b42, 1, null, 2131752506);
            j2.addView(b42, euh.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        j2.addView(h22, euh.t(-1, 48, 7, 16, 16, 16, 16));
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        dz0Var2.R0 = true;
        dz0Var2.q0(yle.X5);
        dz0Var2.m(new zn1(zArr2, (byte) 8));
        if (mk7.g1().getInt("showchattagsinfo", 3) <= 0) {
        }
        dz0Var2.show();
    }

    public static void c(Context context, int i, long j, k2d k2dVar, String str, final boolean z, boolean z2, ule uleVar) {
        mk7 w1 = mk7.w1(i);
        w1.O0(Long.valueOf(-j));
        dz0 h = y69.h(1, uleVar, context, true);
        LinearLayout j2 = y69.j(context, 1);
        h.Q = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i2 = yle.A6;
        TextView b = s3i.b(context, 20.0f, i2, true, null);
        b.setText(fj6.M0(2131748233, null));
        linearLayout.addView(b, euh.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        ane.s(imageView, i2, uleVar, PorterDuff.Mode.SRC_IN);
        int i3 = yle.c6;
        qw9 d0 = yle.d0(yle.u0(i3, uleVar), 1, nm.M(18.0f));
        wme M = ane.M(i3);
        imageView.setBackground(d0);
        ane.j(imageView, d0, null, M, uleVar);
        linearLayout.addView(imageView, euh.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, euh.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final w61 h2 = mob.h(24, uleVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        h2.setText(fj6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748238 : z3 ? 2131748239 : 2131748240, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        phe pheVar = new phe(i, j, uleVar, context);
        pheVar.setClipToOutline(true);
        pheVar.setOutlineProvider(new hk((byte) 21));
        ane.h(yle.X5, uleVar, pheVar);
        pheVar.a(k2dVar, str, z, z2, new ubf() { // from class: khe
            @Override // ubf
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                h2.i(fj6.M0((isEmpty && !z && z5) ? 2131748238 : z5 ? 2131748239 : 2131748240, null), true, true);
            }
        });
        j2.addView(pheVar, euh.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        fje fjeVar = new fje(22, uleVar, context);
        fjeVar.setText(faf.D(k2dVar) ? fj6.M0(2131748235, null) : fj6.a0(null, null, 2131748234, faf.r(k2dVar)));
        j2.addView(fjeVar, euh.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(h2, euh.t(-1, 48, 7, 14, 19, 14, 12));
        h.R0 = true;
        h.q0(yle.U6);
        h2.setOnClickListener(new th1(h2, pheVar, w1, j, k2dVar, strArr, i, h, (!TextUtils.isEmpty(str) || z || z2) ? false : true, uleVar));
        imageView.setOnClickListener(new ki(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = pheVar.f.getTextView();
        textView.post(new k(textView, (byte) 8));
    }

    public final void a(k2d k2dVar, String str, boolean z, boolean z2, ubf ubfVar) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.a;
        tL_message.from_id = mk7.w1(i).C1(k2dVar.id);
        mk7 w1 = mk7.w1(i);
        long j = this.b;
        tL_message.peer_id = w1.C1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        dc7 dc7Var = new dc7(i, tL_message, true, false);
        this.n = dc7Var;
        dc7Var.m2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = nm.q;
        spannableStringBuilder.setSpan(new je8((int) Math.min(point.x * 0.5f, nm.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new je8((int) Math.min(point.x * 0.44f, nm.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
        boolean z3 = O0 != null;
        zt0 zt0Var = this.c;
        zt0Var.l6 = z3;
        zt0Var.q6 = qe2.T(O0) && O0.megagroup;
        apa.y();
        this.n.o0(null);
        apa.x();
        zt0Var.O3(this.n, null, false, false, false);
        sd0 sd0Var = this.d;
        sd0Var.p(k2dVar);
        this.e.g(k2dVar, sd0Var);
        this.w = ubfVar;
        this.x = true;
        this.f.o(str, fj6.M0((!TextUtils.isEmpty(str) || z) ? 2131748236 : 2131748237, null), false);
        this.x = false;
    }
}
