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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class mtb extends LinearLayout {
    public final int a;
    public final long b;
    public final vra c;
    public final ad0 d;
    public final mf0 e;
    public final qq8 f;
    public final jo h;
    public xa7 n;
    public boolean r;
    public boolean s;
    public qmc w;
    public boolean x;
    public float y;

    public mtb(int i, long j, rxb rxbVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        ka1 ka1Var = new ka1((byte) 9, context, this);
        ka1Var.P(gv8.d(null, i, j, vxb.I.o()));
        vra vraVar = new vra(context, i);
        this.c = vraVar;
        ka1Var.addView(vraVar, x2f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new ad0((rxb) null);
        mf0 mf0Var = new mf0(context);
        this.e = mf0Var;
        mf0Var.setRoundRadius(bm.M(21.0f));
        ka1Var.addView(mf0Var, x2f.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(ka1Var, x2f.r(-1, -2, 7));
        qq8 qq8Var = new qq8(context, 0, null, rxbVar);
        this.f = qq8Var;
        EditTextBoldCursor textView = qq8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        qq8Var.setTextRight(ov7.y1);
        ImageView k = go4.k(context, R.drawable.menu_delete_old);
        xyb.s(k, vxb.s6, rxbVar, PorterDuff.Mode.SRC_IN);
        qq8Var.addView(k, x2f.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        h9f.a(k);
        byte b = 3;
        k.setOnClickListener(new k(textView, b));
        jo joVar = new jo(context, false, true, false);
        this.h = joVar;
        joVar.n = false;
        joVar.setTypeface(bm.o());
        xyb.U(joVar, vxb.k7, rxbVar);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setGravity(17);
        joVar.setAllowCancel(true);
        joVar.setScaleProperty(0.6f);
        qq8Var.addView(joVar, x2f.d(56, 50.0f, ov7.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new nm6(this, (byte) 19));
        addView(qq8Var, x2f.r(-1, -2, 7));
        vraVar.setDelegate(new bza(this, textView, false, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final TLRPC.User user, final String str, final boolean z, final boolean z2, boolean z3, final rxb rxbVar) {
        String str2;
        int i2;
        vy0 vy0Var;
        int i3;
        int i4;
        boolean z4;
        vy0 vy0Var2;
        int i5;
        int i6 = i;
        boolean z5 = z2;
        TLRPC.Chat M0 = ij7.s1(i6).M0(Long.valueOf(-j));
        if (M0 == null) {
            return;
        }
        vy0 g = ms9.g(1, rxbVar, context, true);
        LinearLayout i7 = ms9.i(context, 1);
        g.N = i7;
        int i8 = z5 ? -6988581 : z ? -12539616 : -6905171;
        mf0 mf0Var = new mf0(context);
        mf0Var.setImageResource(R.drawable.large_user_tag);
        mf0Var.setBackground(vxb.H(bm.M(80.0f), i8));
        i7.addView(mf0Var, x2f.t(80, 80, 49, 0, 18, 0, 0));
        int i9 = vxb.A6;
        TextView b = abf.b(context, 20.0f, i9, true, null);
        b.setGravity(17);
        b.setText(fi6.M0(z5 ? 2131743833 : z ? 2131743841 : 2131743835, null));
        i7.addView(b, x2f.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = abf.b(context, 14.0f, i9, false, null);
        b2.setGravity(17);
        b2.setLineSpacing(bm.M(3.0f), 1.0f);
        if (str == null) {
            if (z5) {
                i5 = 2131752166;
            } else if (z) {
                i5 = 2131752167;
            } else {
                str2 = "";
            }
            str2 = fi6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                vy0Var = g;
                spannableStringBuilder.setSpan(new cs4(vxb.Yd, null), 0, spannableStringBuilder.length(), 33);
                i3 = 2;
                b2.setText(bm.J2(bm.V2(fi6.a0(null, null, !z5 ? 2131743834 : z ? 2131743842 : 2131743836, klc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
                i7.addView(b2, x2f.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                i7.addView(linearLayout, x2f.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                while (i4 < i3) {
                    jtb jtbVar = new jtb(context, i6);
                    jtbVar.setDelegate(new ktb(i4 == 1, z5));
                    ltb ltbVar = new ltb(context, jtbVar);
                    ltbVar.P(gv8.d(null, i6, j, vxb.I.o()));
                    ltbVar.addView(jtbVar, x2f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(ltbVar, x2f.q(0, -1, 1.0f, ov7.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    ltbVar.setClipToOutline(true);
                    ltbVar.setOutlineProvider(new gtb());
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.from_id = ij7.s1(i6).y1(user.id);
                    tL_message.peer_id = ij7.s1(i6).y1(j);
                    tL_message.message = "";
                    tL_message.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    tL_message.out = false;
                    xa7 xa7Var = new xa7(i6, tL_message, true, false);
                    xa7Var.l2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new rc8(bm.M(200.0f)), 0, 1, 33);
                    i3 = 2;
                    spannableStringBuilder2.setSpan(new rc8(bm.M(160.0f)), 2, 3, 33);
                    xa7Var.v = spannableStringBuilder2;
                    jtbVar.i6 = true;
                    jtbVar.n6 = bf2.T(M0) && M0.megagroup;
                    xa7Var.n0(null);
                    jtbVar.A3(xa7Var, null, false, false, false, false);
                    jtbVar.setTranslationX(-bm.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                }
                o61 i10 = c4c.i(24, rxbVar, context, true);
                z4 = (!bf2.w(25, M0) && (!z || ((!z2 && z3) || klc.D(user)))) || (bf2.h(M0) && klc.D(user));
                if (!z4 && !bf2.w(25, M0) && !M0.creator && M0.admin_rights == null && !z2) {
                    TextView b3 = abf.b(context, 12.0f, vxb.s6, false, null);
                    ms9.p(b3, 1, null, 2131752538);
                    i7.addView(b3, x2f.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                i7.addView(i10, x2f.t(-1, 48, 7, 16, 16, 16, 16));
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    i10.setText(p4b.g2(fi6.M0(2131743446, null)));
                    vy0 vy0Var3 = vy0Var;
                    i10.setOnClickListener(new yrb(vy0Var3, zArr, (byte) 3));
                    vy0Var2 = vy0Var3;
                } else {
                    final vy0 vy0Var4 = vy0Var;
                    i10.setText(fi6.M0(klc.D(user) ? TextUtils.isEmpty(str) ? 2131743840 : 2131743838 : TextUtils.isEmpty(str) ? 2131743839 : 2131743837, null));
                    vy0Var2 = vy0Var4;
                    i10.setOnClickListener(new View.OnClickListener() { // from class: etb
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            vy0.this.dismiss();
                            mtb.c(context, i, j, user, str, z, z2, rxbVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            ij7.e1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                vy0Var2.O0 = true;
                vy0Var2.p0(vxb.X5);
                vy0Var2.n(new wn1(zArr, (byte) 8));
                if (ij7.e1().getInt("showchattagsinfo", 3) <= 0 || !z4) {
                    vy0Var2.show();
                } else {
                    c(context, i, j, user, str, z, z2, rxbVar);
                    return;
                }
            }
            i2 = -12539616;
        }
        vy0Var = g;
        Paint paint = new Paint(1);
        paint.setColor(vxb.p1(0.1f, i2));
        spannableStringBuilder.setSpan(new itb(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        i3 = 2;
        b2.setText(bm.J2(bm.V2(fi6.a0(null, null, !z5 ? 2131743834 : z ? 2131743842 : 2131743836, klc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
        i7.addView(b2, x2f.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        i7.addView(linearLayout2, x2f.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (i4 < i3) {
        }
        o61 i102 = c4c.i(24, rxbVar, context, true);
        if (bf2.w(25, M0)) {
        }
        if (!z4) {
            TextView b32 = abf.b(context, 12.0f, vxb.s6, false, null);
            ms9.p(b32, 1, null, 2131752538);
            i7.addView(b32, x2f.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        i7.addView(i102, x2f.t(-1, 48, 7, 16, 16, 16, 16));
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        vy0Var2.O0 = true;
        vy0Var2.p0(vxb.X5);
        vy0Var2.n(new wn1(zArr2, (byte) 8));
        if (ij7.e1().getInt("showchattagsinfo", 3) <= 0) {
        }
        vy0Var2.show();
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, rxb rxbVar) {
        ij7 s1 = ij7.s1(i);
        s1.M0(Long.valueOf(-j));
        vy0 g = ms9.g(1, rxbVar, context, true);
        LinearLayout i2 = ms9.i(context, 1);
        g.N = i2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i3 = vxb.A6;
        TextView b = abf.b(context, 20.0f, i3, true, null);
        b.setText(fi6.M0(2131748345, null));
        linearLayout.addView(b, x2f.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        xyb.s(imageView, i3, rxbVar, PorterDuff.Mode.SRC_IN);
        int i4 = vxb.c6;
        tv9 c0 = vxb.c0(vxb.u0(i4, rxbVar), 1, bm.M(18.0f));
        tyb M = xyb.M(i4);
        imageView.setBackground(c0);
        xyb.j(imageView, c0, null, M, rxbVar);
        linearLayout.addView(imageView, x2f.t(32, 32, 21, 0, 0, 10, 0));
        i2.addView(linearLayout, x2f.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final o61 i5 = c4c.i(24, rxbVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        i5.setText(fi6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748350 : z3 ? 2131748351 : 2131748352, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        mtb mtbVar = new mtb(i, j, rxbVar, context);
        mtbVar.setClipToOutline(true);
        mtbVar.setOutlineProvider(new htb());
        xyb.h(vxb.X5, rxbVar, mtbVar);
        mtbVar.a(user, str, z, z2, new qmc() { // from class: dtb
            @Override // qmc
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                i5.i(fi6.M0((isEmpty && !z && z5) ? 2131748350 : z5 ? 2131748351 : 2131748352, null), true, true);
            }
        });
        i2.addView(mtbVar, x2f.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        fvb fvbVar = new fvb(22, rxbVar, context);
        fvbVar.setText(klc.D(user) ? fi6.M0(2131748347, null) : fi6.a0(null, null, 2131748346, klc.r(user)));
        i2.addView(fvbVar, x2f.t(-1, -2, 7, 0, 0, 0, 0));
        i2.addView(i5, x2f.t(-1, 48, 7, 14, 19, 14, 12));
        g.O0 = true;
        g.p0(vxb.U6);
        i5.setOnClickListener(new lh1(i5, mtbVar, s1, j, user, strArr, i, g, (!TextUtils.isEmpty(str) || z || z2) ? false : true, rxbVar));
        imageView.setOnClickListener(new lh(g, (byte) 6));
        g.show();
        EditTextBoldCursor textView = mtbVar.f.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, qmc qmcVar) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.a;
        tL_message.from_id = ij7.s1(i).y1(user.id);
        ij7 s1 = ij7.s1(i);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        xa7 xa7Var = new xa7(i, tL_message, true, false);
        this.n = xa7Var;
        xa7Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = bm.q;
        spannableStringBuilder.setSpan(new rc8((int) Math.min(point.x * 0.5f, bm.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new rc8((int) Math.min(point.x * 0.44f, bm.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        TLRPC.Chat M0 = ij7.s1(i).M0(Long.valueOf(-j));
        boolean z3 = M0 != null;
        vra vraVar = this.c;
        vraVar.i6 = z3;
        vraVar.n6 = bf2.T(M0) && M0.megagroup;
        this.n.n0(null);
        vraVar.A3(this.n, null, false, false, false, false);
        ad0 ad0Var = this.d;
        ad0Var.q(user);
        this.e.g(user, ad0Var);
        this.w = qmcVar;
        this.x = true;
        this.f.o(str, fi6.M0((!TextUtils.isEmpty(str) || z) ? 2131748348 : 2131748349, null), false);
        this.x = false;
    }
}
