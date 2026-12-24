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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class b4c extends LinearLayout {
    public final int a;
    public final long b;
    public final i1b c;
    public final le0 d;
    public final yg0 e;
    public final az8 f;
    public final kp h;
    public fi7 n;
    public boolean r;
    public boolean s;
    public kyc w;
    public boolean x;
    public float y;

    public b4c(int i, long j, h8c h8cVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        ac1 ac1Var = new ac1((byte) 9, context, this);
        ac1Var.O(s39.d(null, i, j, l8c.I.o()));
        i1b i1bVar = new i1b(context, i);
        this.c = i1bVar;
        ac1Var.addView(i1bVar, mgf.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new le0((h8c) null);
        yg0 yg0Var = new yg0(context);
        this.e = yg0Var;
        yg0Var.setRoundRadius(cn.M(21.0f));
        ac1Var.addView(yg0Var, mgf.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(ac1Var, mgf.r(-1, -2, 7));
        az8 az8Var = new az8(context, 0, null, h8cVar);
        this.f = az8Var;
        EditTextBoldCursor textView = az8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        az8Var.setTextRight(j38.y1);
        ImageView l = rl4.l(context, R.drawable.menu_delete_old);
        n9c.s(l, l8c.s6, h8cVar, PorterDuff.Mode.SRC_IN);
        az8Var.addView(l, mgf.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        anf.a(l);
        l.setOnClickListener(new j(textView, (byte) 3));
        kp kpVar = new kp(context, false, true, false);
        this.h = kpVar;
        kpVar.n = false;
        kpVar.setTypeface(cn.o());
        n9c.U(kpVar, l8c.k7, h8cVar);
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setGravity(17);
        kpVar.setAllowCancel(true);
        kpVar.setScaleProperty(0.6f);
        az8Var.addView(kpVar, mgf.d(56, 50.0f, j38.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new os6(this, (byte) 20));
        addView(az8Var, mgf.r(-1, -2, 7));
        i1bVar.setDelegate(new e6b(this, textView, false, (byte) 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final TLRPC.User user, final String str, final boolean z, final boolean z2, boolean z3, final h8c h8cVar) {
        String str2;
        int i2;
        i01 i01Var;
        int i3;
        int i4;
        boolean z4;
        i01 i01Var2;
        int i5;
        int i6 = i;
        boolean z5 = z2;
        TLRPC.Chat N0 = pq7.v1(i6).N0(Long.valueOf(-j));
        if (N0 == null) {
            return;
        }
        i01 h = dg9.h(1, h8cVar, context, true);
        LinearLayout j2 = dg9.j(context, 1);
        h.Q = j2;
        int i7 = z5 ? -6988581 : z ? -12539616 : -6905171;
        yg0 yg0Var = new yg0(context);
        yg0Var.setImageResource(R.drawable.large_user_tag);
        yg0Var.setBackground(l8c.I(cn.M(80.0f), i7));
        j2.addView(yg0Var, mgf.t(80, 80, 49, 0, 18, 0, 0));
        int i8 = l8c.A6;
        TextView b = lpf.b(context, 20.0f, i8, true, null);
        b.setGravity(17);
        b.setText(xo6.M0(z5 ? 2131743723 : z ? 2131743731 : 2131743725, null));
        j2.addView(b, mgf.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = lpf.b(context, 14.0f, i8, false, null);
        b2.setGravity(17);
        b2.setLineSpacing(cn.M(3.0f), 1.0f);
        if (str == null) {
            if (z5) {
                i5 = 2131752130;
            } else if (z) {
                i5 = 2131752131;
            } else {
                str2 = "";
            }
            str2 = xo6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                i01Var = h;
                spannableStringBuilder.setSpan(new fx4(l8c.Yd, null), 0, spannableStringBuilder.length(), 33);
                i3 = 2;
                b2.setText(cn.K2(cn.W2(xo6.a0(null, null, !z5 ? 2131743724 : z ? 2131743732 : 2131743726, uwc.k(user, true), N0.title)), spannableStringBuilder, "un1"));
                j2.addView(b2, mgf.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                j2.addView(linearLayout, mgf.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                while (i4 < i3) {
                    y3c y3cVar = new y3c(context, i6);
                    y3cVar.setDelegate(new z3c(i4 == 1, z5));
                    a4c a4cVar = new a4c(context, y3cVar);
                    a4cVar.O(s39.d(null, i6, j, l8c.I.o()));
                    a4cVar.addView(y3cVar, mgf.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(a4cVar, mgf.q(0, -1, 1.0f, j38.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    a4cVar.setClipToOutline(true);
                    a4cVar.setOutlineProvider(new v3c());
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.from_id = pq7.v1(i6).B1(user.id);
                    tL_message.peer_id = pq7.v1(i6).B1(j);
                    tL_message.message = "";
                    tL_message.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    tL_message.out = false;
                    fi7 fi7Var = new fi7(i6, tL_message, true, false);
                    fi7Var.m2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new al8(cn.M(200.0f)), 0, 1, 33);
                    i3 = 2;
                    spannableStringBuilder2.setSpan(new al8(cn.M(160.0f)), 2, 3, 33);
                    fi7Var.v = spannableStringBuilder2;
                    y3cVar.l6 = true;
                    y3cVar.q6 = hh2.T(N0) && N0.megagroup;
                    yxa.y();
                    fi7Var.o0(null);
                    yxa.x();
                    y3cVar.L3(fi7Var, null, false, false, false);
                    y3cVar.setTranslationX(-cn.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                }
                f81 g = xyb.g(24, h8cVar, context, true);
                z4 = (!hh2.w(25, N0) && (!z || ((!z2 && z3) || uwc.D(user)))) || (hh2.h(N0) && uwc.D(user));
                if (!z4 && !hh2.w(25, N0) && !N0.creator && N0.admin_rights == null && !z2) {
                    TextView b3 = lpf.b(context, 12.0f, l8c.s6, false, null);
                    dg9.q(b3, 1, null, 2131752506);
                    j2.addView(b3, mgf.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                j2.addView(g, mgf.t(-1, 48, 7, 16, 16, 16, 16));
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    g.setText(meb.k2(xo6.M0(2131743334, null)));
                    i01 i01Var3 = i01Var;
                    g.setOnClickListener(new o2c(i01Var3, zArr, (byte) 3));
                    i01Var2 = i01Var3;
                } else {
                    final i01 i01Var4 = i01Var;
                    g.setText(xo6.M0(uwc.D(user) ? TextUtils.isEmpty(str) ? 2131743730 : 2131743728 : TextUtils.isEmpty(str) ? 2131743729 : 2131743727, null));
                    i01Var2 = i01Var4;
                    g.setOnClickListener(new View.OnClickListener() { // from class: t3c
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            i01.this.dismiss();
                            b4c.c(context, i, j, user, str, z, z2, h8cVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            pq7.f1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                i01Var2.R0 = true;
                i01Var2.p0(l8c.X5);
                i01Var2.m(new pp1(zArr, (byte) 8));
                if (pq7.f1().getInt("showchattagsinfo", 3) <= 0 || !z4) {
                    i01Var2.show();
                } else {
                    c(context, i, j, user, str, z, z2, h8cVar);
                    return;
                }
            }
            i2 = -12539616;
        }
        i01Var = h;
        Paint paint = new Paint(1);
        paint.setColor(l8c.q1(0.1f, i2));
        spannableStringBuilder.setSpan(new x3c(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        i3 = 2;
        b2.setText(cn.K2(cn.W2(xo6.a0(null, null, !z5 ? 2131743724 : z ? 2131743732 : 2131743726, uwc.k(user, true), N0.title)), spannableStringBuilder, "un1"));
        j2.addView(b2, mgf.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        j2.addView(linearLayout2, mgf.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (i4 < i3) {
        }
        f81 g2 = xyb.g(24, h8cVar, context, true);
        if (hh2.w(25, N0)) {
        }
        if (!z4) {
            TextView b32 = lpf.b(context, 12.0f, l8c.s6, false, null);
            dg9.q(b32, 1, null, 2131752506);
            j2.addView(b32, mgf.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        j2.addView(g2, mgf.t(-1, 48, 7, 16, 16, 16, 16));
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        i01Var2.R0 = true;
        i01Var2.p0(l8c.X5);
        i01Var2.m(new pp1(zArr2, (byte) 8));
        if (pq7.f1().getInt("showchattagsinfo", 3) <= 0) {
        }
        i01Var2.show();
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, h8c h8cVar) {
        pq7 v1 = pq7.v1(i);
        v1.N0(Long.valueOf(-j));
        i01 h = dg9.h(1, h8cVar, context, true);
        LinearLayout j2 = dg9.j(context, 1);
        h.Q = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i2 = l8c.A6;
        TextView b = lpf.b(context, 20.0f, i2, true, null);
        b.setText(xo6.M0(2131748263, null));
        linearLayout.addView(b, mgf.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        n9c.s(imageView, i2, h8cVar, PorterDuff.Mode.SRC_IN);
        int i3 = l8c.c6;
        l4a d0 = l8c.d0(l8c.u0(i3, h8cVar), 1, cn.M(18.0f));
        j9c M = n9c.M(i3);
        imageView.setBackground(d0);
        n9c.j(imageView, d0, null, M, h8cVar);
        linearLayout.addView(imageView, mgf.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, mgf.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final f81 g = xyb.g(24, h8cVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        g.setText(xo6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748268 : z3 ? 2131748269 : 2131748270, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        b4c b4cVar = new b4c(i, j, h8cVar, context);
        b4cVar.setClipToOutline(true);
        b4cVar.setOutlineProvider(new w3c());
        n9c.h(l8c.X5, h8cVar, b4cVar);
        b4cVar.a(user, str, z, z2, new kyc() { // from class: s3c
            @Override // kyc
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                g.i(xo6.M0((isEmpty && !z && z5) ? 2131748268 : z5 ? 2131748269 : 2131748270, null), true, true);
            }
        });
        j2.addView(b4cVar, mgf.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        s5c s5cVar = new s5c(22, h8cVar, context);
        s5cVar.setText(uwc.D(user) ? xo6.M0(2131748265, null) : xo6.a0(null, null, 2131748264, uwc.r(user)));
        j2.addView(s5cVar, mgf.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(g, mgf.t(-1, 48, 7, 14, 19, 14, 12));
        h.R0 = true;
        h.p0(l8c.U6);
        g.setOnClickListener(new dj1(g, b4cVar, v1, j, user, strArr, i, h, (!TextUtils.isEmpty(str) || z || z2) ? false : true, h8cVar));
        imageView.setOnClickListener(new mi(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = b4cVar.f.getTextView();
        textView.post(new k(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, kyc kycVar) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.a;
        tL_message.from_id = pq7.v1(i).B1(user.id);
        pq7 v1 = pq7.v1(i);
        long j = this.b;
        tL_message.peer_id = v1.B1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        fi7 fi7Var = new fi7(i, tL_message, true, false);
        this.n = fi7Var;
        fi7Var.m2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = cn.q;
        spannableStringBuilder.setSpan(new al8((int) Math.min(point.x * 0.5f, cn.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new al8((int) Math.min(point.x * 0.44f, cn.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-j));
        boolean z3 = N0 != null;
        i1b i1bVar = this.c;
        i1bVar.l6 = z3;
        i1bVar.q6 = hh2.T(N0) && N0.megagroup;
        yxa.y();
        this.n.o0(null);
        yxa.x();
        i1bVar.L3(this.n, null, false, false, false);
        le0 le0Var = this.d;
        le0Var.q(user);
        this.e.g(user, le0Var);
        this.w = kycVar;
        this.x = true;
        this.f.o(str, xo6.M0((!TextUtils.isEmpty(str) || z) ? 2131748266 : 2131748267, null), false);
        this.x = false;
    }
}
