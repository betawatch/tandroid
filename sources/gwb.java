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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class gwb extends LinearLayout {
    public final int a;
    public final long b;
    public final sta c;
    public final ad0 d;
    public final mf0 e;
    public final ms8 f;
    public final jo h;
    public fc7 n;
    public boolean r;
    public boolean s;
    public cqc w;
    public boolean x;
    public float y;

    public gwb(int i, long j, k0c k0cVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        ha1 ha1Var = new ha1((byte) 9, context, this);
        ha1Var.P(cx8.d(null, i, j, p0c.I.o()));
        sta staVar = new sta(context, i);
        this.c = staVar;
        ha1Var.addView(staVar, o6f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new ad0((k0c) null);
        mf0 mf0Var = new mf0(context);
        this.e = mf0Var;
        mf0Var.setRoundRadius(bm.M(21.0f));
        ha1Var.addView(mf0Var, o6f.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(ha1Var, o6f.r(-1, -2, 7));
        ms8 ms8Var = new ms8(context, 0, null, k0cVar);
        this.f = ms8Var;
        EditTextBoldCursor textView = ms8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        ms8Var.setTextRight(xw7.y1);
        ImageView k = ho4.k(context, R.drawable.menu_delete_old);
        r1c.s(k, p0c.s6, k0cVar, PorterDuff.Mode.SRC_IN);
        ms8Var.addView(k, o6f.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        cdf.a(k);
        k.setOnClickListener(new k(textView, (byte) 3));
        jo joVar = new jo(context, false, true, false);
        this.h = joVar;
        joVar.n = false;
        joVar.setTypeface(bm.o());
        r1c.U(joVar, p0c.k7, k0cVar);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setGravity(17);
        joVar.setAllowCancel(true);
        joVar.setScaleProperty(0.6f);
        ms8Var.addView(joVar, o6f.d(56, 50.0f, xw7.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new fn6(this, (byte) 19));
        addView(ms8Var, o6f.r(-1, -2, 7));
        staVar.setDelegate(new awb(this, textView, (byte) 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final TLRPC.User user, final String str, final boolean z, final boolean z2, boolean z3, final k0c k0cVar) {
        String str2;
        int i2;
        ry0 ry0Var;
        int i3;
        int i4;
        boolean z4;
        ry0 ry0Var2;
        int i5;
        int i6 = i;
        boolean z5 = z2;
        TLRPC.Chat M0 = pk7.u1(i6).M0(Long.valueOf(-j));
        if (M0 == null) {
            return;
        }
        ry0 g = nu9.g(1, k0cVar, context, true);
        LinearLayout i7 = nu9.i(context, 1);
        g.N = i7;
        int i8 = z5 ? -6988581 : z ? -12539616 : -6905171;
        mf0 mf0Var = new mf0(context);
        mf0Var.setImageResource(R.drawable.large_user_tag);
        mf0Var.setBackground(p0c.I(bm.M(80.0f), i8));
        i7.addView(mf0Var, o6f.t(80, 80, 49, 0, 18, 0, 0));
        int i9 = p0c.A6;
        TextView b = tef.b(context, 20.0f, i9, true, null);
        b.setGravity(17);
        b.setText(wi6.M0(z5 ? 2131743754 : z ? 2131743762 : 2131743756, null));
        i7.addView(b, o6f.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = tef.b(context, 14.0f, i9, false, null);
        b2.setGravity(17);
        b2.setLineSpacing(bm.M(3.0f), 1.0f);
        if (str == null) {
            if (z5) {
                i5 = 2131752163;
            } else if (z) {
                i5 = 2131752164;
            } else {
                str2 = "";
            }
            str2 = wi6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                ry0Var = g;
                spannableStringBuilder.setSpan(new fs4(p0c.Yd, null), 0, spannableStringBuilder.length(), 33);
                i3 = 2;
                b2.setText(bm.K2(bm.W2(wi6.a0(null, null, !z5 ? 2131743755 : z ? 2131743763 : 2131743757, moc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
                i7.addView(b2, o6f.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                i7.addView(linearLayout, o6f.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                while (i4 < i3) {
                    dwb dwbVar = new dwb(context, i6);
                    dwbVar.setDelegate(new ewb(i4 == 1, z5));
                    fwb fwbVar = new fwb(context, dwbVar);
                    fwbVar.P(cx8.d(null, i6, j, p0c.I.o()));
                    fwbVar.addView(dwbVar, o6f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(fwbVar, o6f.q(0, -1, 1.0f, xw7.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    fwbVar.setClipToOutline(true);
                    fwbVar.setOutlineProvider(new zvb());
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.from_id = pk7.u1(i6).A1(user.id);
                    tL_message.peer_id = pk7.u1(i6).A1(j);
                    tL_message.message = "";
                    tL_message.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    tL_message.out = false;
                    fc7 fc7Var = new fc7(i6, tL_message, true, false);
                    fc7Var.m2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new le8(bm.M(200.0f)), 0, 1, 33);
                    i3 = 2;
                    spannableStringBuilder2.setSpan(new le8(bm.M(160.0f)), 2, 3, 33);
                    fc7Var.v = spannableStringBuilder2;
                    dwbVar.i6 = true;
                    dwbVar.n6 = bf2.T(M0) && M0.megagroup;
                    hqa.y();
                    fc7Var.o0(null);
                    hqa.x();
                    dwbVar.K3(fc7Var, null, false, false, false);
                    dwbVar.setTranslationX(-bm.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                }
                l61 i10 = m0c.i(24, k0cVar, context, true);
                z4 = (!bf2.w(25, M0) && (!z || ((!z2 && z3) || moc.D(user)))) || (bf2.h(M0) && moc.D(user));
                if (!z4 && !bf2.w(25, M0) && !M0.creator && M0.admin_rights == null && !z2) {
                    TextView b3 = tef.b(context, 12.0f, p0c.s6, false, null);
                    nu9.q(b3, 1, null, 2131752538);
                    i7.addView(b3, o6f.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                i7.addView(i10, o6f.t(-1, 48, 7, 16, 16, 16, 16));
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    i10.setText(o6b.k2(wi6.M0(2131743365, null)));
                    ry0 ry0Var3 = ry0Var;
                    i10.setOnClickListener(new sub(ry0Var3, zArr, (byte) 3));
                    ry0Var2 = ry0Var3;
                } else {
                    final ry0 ry0Var4 = ry0Var;
                    i10.setText(wi6.M0(moc.D(user) ? TextUtils.isEmpty(str) ? 2131743761 : 2131743759 : TextUtils.isEmpty(str) ? 2131743760 : 2131743758, null));
                    ry0Var2 = ry0Var4;
                    i10.setOnClickListener(new View.OnClickListener() { // from class: xvb
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ry0.this.dismiss();
                            gwb.c(context, i, j, user, str, z, z2, k0cVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            pk7.e1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                ry0Var2.O0 = true;
                ry0Var2.q0(p0c.X5);
                ry0Var2.n(new sn1(zArr, (byte) 8));
                if (pk7.e1().getInt("showchattagsinfo", 3) <= 0 || !z4) {
                    ry0Var2.show();
                } else {
                    c(context, i, j, user, str, z, z2, k0cVar);
                    return;
                }
            }
            i2 = -12539616;
        }
        ry0Var = g;
        Paint paint = new Paint(1);
        paint.setColor(p0c.p1(0.1f, i2));
        spannableStringBuilder.setSpan(new cwb(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        i3 = 2;
        b2.setText(bm.K2(bm.W2(wi6.a0(null, null, !z5 ? 2131743755 : z ? 2131743763 : 2131743757, moc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
        i7.addView(b2, o6f.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        i7.addView(linearLayout2, o6f.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (i4 < i3) {
        }
        l61 i102 = m0c.i(24, k0cVar, context, true);
        if (bf2.w(25, M0)) {
        }
        if (!z4) {
            TextView b32 = tef.b(context, 12.0f, p0c.s6, false, null);
            nu9.q(b32, 1, null, 2131752538);
            i7.addView(b32, o6f.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        i7.addView(i102, o6f.t(-1, 48, 7, 16, 16, 16, 16));
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        ry0Var2.O0 = true;
        ry0Var2.q0(p0c.X5);
        ry0Var2.n(new sn1(zArr2, (byte) 8));
        if (pk7.e1().getInt("showchattagsinfo", 3) <= 0) {
        }
        ry0Var2.show();
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, k0c k0cVar) {
        pk7 u1 = pk7.u1(i);
        u1.M0(Long.valueOf(-j));
        ry0 g = nu9.g(1, k0cVar, context, true);
        LinearLayout i2 = nu9.i(context, 1);
        g.N = i2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i3 = p0c.A6;
        TextView b = tef.b(context, 20.0f, i3, true, null);
        b.setText(wi6.M0(2131748296, null));
        linearLayout.addView(b, o6f.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        r1c.s(imageView, i3, k0cVar, PorterDuff.Mode.SRC_IN);
        int i4 = p0c.c6;
        tx9 d0 = p0c.d0(p0c.u0(i4, k0cVar), 1, bm.M(18.0f));
        n1c M = r1c.M(i4);
        imageView.setBackground(d0);
        r1c.j(imageView, d0, null, M, k0cVar);
        linearLayout.addView(imageView, o6f.t(32, 32, 21, 0, 0, 10, 0));
        i2.addView(linearLayout, o6f.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final l61 i5 = m0c.i(24, k0cVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        i5.setText(wi6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748301 : z3 ? 2131748302 : 2131748303, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        gwb gwbVar = new gwb(i, j, k0cVar, context);
        gwbVar.setClipToOutline(true);
        gwbVar.setOutlineProvider(new bwb());
        r1c.h(p0c.X5, k0cVar, gwbVar);
        gwbVar.a(user, str, z, z2, new cqc() { // from class: wvb
            @Override // cqc
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                i5.i(wi6.M0((isEmpty && !z && z5) ? 2131748301 : z5 ? 2131748302 : 2131748303, null), true, true);
            }
        });
        i2.addView(gwbVar, o6f.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        wxb wxbVar = new wxb(22, k0cVar, context);
        wxbVar.setText(moc.D(user) ? wi6.M0(2131748298, null) : wi6.a0(null, null, 2131748297, moc.r(user)));
        i2.addView(wxbVar, o6f.t(-1, -2, 7, 0, 0, 0, 0));
        i2.addView(i5, o6f.t(-1, 48, 7, 14, 19, 14, 12));
        g.O0 = true;
        g.q0(p0c.U6);
        i5.setOnClickListener(new ih1(i5, gwbVar, u1, j, user, strArr, i, g, (!TextUtils.isEmpty(str) || z || z2) ? false : true, k0cVar));
        imageView.setOnClickListener(new lh(g, (byte) 6));
        g.show();
        EditTextBoldCursor textView = gwbVar.f.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, cqc cqcVar) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.a;
        tL_message.from_id = pk7.u1(i).A1(user.id);
        pk7 u1 = pk7.u1(i);
        long j = this.b;
        tL_message.peer_id = u1.A1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        fc7 fc7Var = new fc7(i, tL_message, true, false);
        this.n = fc7Var;
        fc7Var.m2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = bm.q;
        spannableStringBuilder.setSpan(new le8((int) Math.min(point.x * 0.5f, bm.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new le8((int) Math.min(point.x * 0.44f, bm.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-j));
        boolean z3 = M0 != null;
        sta staVar = this.c;
        staVar.i6 = z3;
        staVar.n6 = bf2.T(M0) && M0.megagroup;
        hqa.y();
        this.n.o0(null);
        hqa.x();
        staVar.K3(this.n, null, false, false, false);
        ad0 ad0Var = this.d;
        ad0Var.q(user);
        this.e.g(user, ad0Var);
        this.w = cqcVar;
        this.x = true;
        this.f.o(str, wi6.M0((!TextUtils.isEmpty(str) || z) ? 2131748299 : 2131748300, null), false);
        this.x = false;
    }
}
