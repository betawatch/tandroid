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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ppb extends LinearLayout {
    public float E;
    public final int a;
    public final long b;
    public final stb c;
    public final boa d;
    public final oc0 e;
    public final af0 f;
    public final fn8 h;
    public final un n;
    public t87 r;
    public boolean s;
    public boolean w;
    public qic x;
    public boolean y;

    public ppb(int i, long j, stb stbVar, Context context) {
        super(context);
        this.E = -6.0f;
        this.a = i;
        this.b = j;
        this.c = stbVar;
        setOrientation(1);
        w91 w91Var = new w91((byte) 9, context, this);
        w91Var.W(tr8.d(null, i, j, xtb.I.o()));
        boa boaVar = new boa(context, i);
        this.d = boaVar;
        w91Var.addView(boaVar, tye.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.e = new oc0((stb) null);
        af0 af0Var = new af0(context);
        this.f = af0Var;
        af0Var.setRoundRadius(ol.M(21.0f));
        w91Var.addView(af0Var, tye.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(w91Var, tye.r(-1, -2, 7));
        fn8 fn8Var = new fn8(context, 0, null, stbVar);
        this.h = fn8Var;
        EditTextBoldCursor textView = fn8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        fn8Var.setTextRight(es7.y1);
        ImageView k = jg4.k(context, R.drawable.menu_delete_old);
        vub.s(k, xtb.y6, stbVar, PorterDuff.Mode.SRC_IN);
        fn8Var.addView(k, tye.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        e5f.a(k);
        k.setOnClickListener(new k(textView, (byte) 1));
        un unVar = new un(context, false, true, false);
        this.n = unVar;
        unVar.n = false;
        unVar.setTypeface(ol.o());
        vub.U(unVar, xtb.q7, stbVar);
        unVar.setTextSize(ol.M(14.0f));
        unVar.setGravity(17);
        unVar.setAllowCancel(true);
        unVar.setScaleProperty(0.6f);
        fn8Var.addView(unVar, tye.d(56, 50.0f, es7.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new pl6(this, (byte) 17));
        addView(fn8Var, tye.r(-1, -2, 7));
        boaVar.setDelegate(new jpb(this, textView, (byte) 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final TLRPC.User user, final String str, final boolean z, final boolean z2, boolean z3, final stb stbVar) {
        String str2;
        int i2;
        ky0 ky0Var;
        int i3;
        int i4;
        boolean z4;
        ky0 ky0Var2;
        int i5;
        int i6 = i;
        boolean z5 = z2;
        stb stbVar2 = stbVar;
        TLRPC.Chat M0 = zg7.s1(i6).M0(Long.valueOf(-j));
        if (M0 == null) {
            return;
        }
        ky0 h = dn9.h(1, stbVar2, context, true);
        LinearLayout j2 = dn9.j(context, 1);
        h.N = j2;
        int i7 = z5 ? -6988581 : z ? -12539616 : -6905171;
        af0 af0Var = new af0(context);
        af0Var.setImageResource(R.drawable.large_user_tag);
        af0Var.setBackground(xtb.K(ol.M(80.0f), i7));
        j2.addView(af0Var, tye.t(80, 80, 49, 0, 18, 0, 0));
        int i8 = xtb.G6;
        TextView b = u6f.b(context, 20.0f, i8, true, null);
        b.setGravity(17);
        b.setText(pf6.M0(z5 ? 2131743916 : z ? 2131743924 : 2131743918, null));
        j2.addView(b, tye.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = u6f.b(context, 14.0f, i8, false, null);
        b2.setGravity(17);
        b2.setLineSpacing(ol.M(3.0f), 1.0f);
        if (str == null) {
            if (z5) {
                i5 = 2131752164;
            } else if (z) {
                i5 = 2131752165;
            } else {
                str2 = "";
            }
            str2 = pf6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                ky0Var = h;
                spannableStringBuilder.setSpan(new ar4(xtb.ee, null), 0, spannableStringBuilder.length(), 33);
                b2.setText(ol.H2(ol.T2(pf6.a0(null, null, !z5 ? 2131743917 : z ? 2131743925 : 2131743919, mhc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
                j2.addView(b2, tye.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                j2.addView(linearLayout, tye.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                for (i3 = 2; i4 < i3; i3 = 2) {
                    mpb mpbVar = new mpb(context, i6);
                    mpbVar.setDelegate(new npb(i4 == 1, z5));
                    opb opbVar = new opb(context, stbVar2, mpbVar);
                    opbVar.W(tr8.d(null, i6, j, xtb.I.o()));
                    opbVar.addView(mpbVar, tye.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(opbVar, tye.q(0, -1, 1.0f, es7.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    opbVar.setClipToOutline(true);
                    opbVar.setOutlineProvider(new ipb());
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.from_id = zg7.s1(i6).y1(user.id);
                    tL_message.peer_id = zg7.s1(i6).y1(j);
                    tL_message.message = "";
                    tL_message.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    tL_message.out = false;
                    t87 t87Var = new t87(i6, tL_message, true, false);
                    t87Var.l2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new e98(ol.M(200.0f)), 0, 1, 33);
                    spannableStringBuilder2.setSpan(new e98(ol.M(160.0f)), 2, 3, 33);
                    t87Var.v = spannableStringBuilder2;
                    mpbVar.i6 = true;
                    mpbVar.n6 = ne2.T(M0) && M0.megagroup;
                    t87Var.n0(null);
                    mpbVar.z3(t87Var, null, false, false, false, false);
                    mpbVar.setTranslationX(-ol.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                    stbVar2 = stbVar;
                }
                a61 i9 = utb.i(24, stbVar, context, true);
                z4 = (!ne2.w(25, M0) && (!z || ((!z2 && z3) || mhc.D(user)))) || (ne2.h(M0) && mhc.D(user));
                if (!z4 && !ne2.w(25, M0) && !M0.creator && M0.admin_rights == null && !z2) {
                    TextView b3 = u6f.b(context, 12.0f, xtb.y6, false, null);
                    dn9.q(b3, 1, null, 2131752536);
                    j2.addView(b3, tye.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                j2.addView(i9, tye.t(-1, 48, 7, 16, 16, 16, 16));
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    i9.setText(q0b.f2(pf6.M0(2131743529, null)));
                    ky0 ky0Var3 = ky0Var;
                    i9.setOnClickListener(new aob(ky0Var3, zArr, (byte) 2));
                    ky0Var2 = ky0Var3;
                } else {
                    final ky0 ky0Var4 = ky0Var;
                    i9.setText(pf6.M0(mhc.D(user) ? TextUtils.isEmpty(str) ? 2131743923 : 2131743921 : TextUtils.isEmpty(str) ? 2131743922 : 2131743920, null));
                    ky0Var2 = ky0Var4;
                    i9.setOnClickListener(new View.OnClickListener() { // from class: gpb
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ky0.this.dismiss();
                            ppb.c(context, i, j, user, str, z, z2, stbVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            zg7.e1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                ky0Var2.O0 = true;
                ky0Var2.p0(xtb.d6);
                ky0Var2.n(new pn1(zArr, (byte) 8));
                if (zg7.e1().getInt("showchattagsinfo", 3) > 0 && z4) {
                    c(context, i, j, user, str, z, z2, stbVar);
                    return;
                }
                ky0Var2.show();
            }
            i2 = -12539616;
        }
        ky0Var = h;
        Paint paint = new Paint(1);
        paint.setColor(xtb.p1(0.1f, i2));
        spannableStringBuilder.setSpan(new lpb(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        b2.setText(ol.H2(ol.T2(pf6.a0(null, null, !z5 ? 2131743917 : z ? 2131743925 : 2131743919, mhc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
        j2.addView(b2, tye.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        j2.addView(linearLayout2, tye.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (i4 < i3) {
        }
        a61 i92 = utb.i(24, stbVar, context, true);
        if (ne2.w(25, M0)) {
        }
        if (!z4) {
            TextView b32 = u6f.b(context, 12.0f, xtb.y6, false, null);
            dn9.q(b32, 1, null, 2131752536);
            j2.addView(b32, tye.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        j2.addView(i92, tye.t(-1, 48, 7, 16, 16, 16, 16));
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        ky0Var2.O0 = true;
        ky0Var2.p0(xtb.d6);
        ky0Var2.n(new pn1(zArr2, (byte) 8));
        if (zg7.e1().getInt("showchattagsinfo", 3) > 0) {
        }
        ky0Var2.show();
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, stb stbVar) {
        zg7 s1 = zg7.s1(i);
        s1.M0(Long.valueOf(-j));
        ky0 h = dn9.h(1, stbVar, context, true);
        LinearLayout j2 = dn9.j(context, 1);
        h.N = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i2 = xtb.G6;
        TextView b = u6f.b(context, 20.0f, i2, true, null);
        b.setText(pf6.M0(2131748370, null));
        linearLayout.addView(b, tye.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        vub.s(imageView, i2, stbVar, PorterDuff.Mode.SRC_IN);
        int i3 = xtb.i6;
        eg0 f0 = xtb.f0(xtb.v0(i3, stbVar), 1, ol.M(18.0f));
        rub M = vub.M(i3);
        imageView.setBackground(f0);
        vub.j(imageView, f0, null, M, stbVar);
        linearLayout.addView(imageView, tye.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, tye.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final a61 i4 = utb.i(24, stbVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        i4.setText(pf6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748375 : z3 ? 2131748376 : 2131748377, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        ppb ppbVar = new ppb(i, j, stbVar, context);
        ppbVar.setClipToOutline(true);
        ppbVar.setOutlineProvider(new kpb());
        vub.h(xtb.d6, stbVar, ppbVar);
        ppbVar.a(user, str, z, z2, new qic() { // from class: fpb
            @Override // qic
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                i4.i(pf6.M0((isEmpty && !z && z5) ? 2131748375 : z5 ? 2131748376 : 2131748377, null), true, true);
            }
        });
        j2.addView(ppbVar, tye.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        grb grbVar = new grb(22, stbVar, context);
        grbVar.setText(mhc.D(user) ? pf6.M0(2131748372, null) : pf6.a0(null, null, 2131748371, mhc.r(user)));
        j2.addView(grbVar, tye.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(i4, tye.t(-1, 48, 7, 14, 19, 14, 12));
        h.O0 = true;
        h.p0(xtb.a7);
        i4.setOnClickListener(new ah1(i4, ppbVar, s1, j, user, strArr, i, h, (!TextUtils.isEmpty(str) || z || z2) ? false : true, stbVar));
        imageView.setOnClickListener(new yg(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = ppbVar.h.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, qic qicVar) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.a;
        tL_message.from_id = zg7.s1(i).y1(user.id);
        zg7 s1 = zg7.s1(i);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.out = false;
        this.s = z;
        this.w = z2;
        t87 t87Var = new t87(i, tL_message, true, false);
        this.r = t87Var;
        t87Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = ol.q;
        spannableStringBuilder.setSpan(new e98((int) Math.min(point.x * 0.5f, ol.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new e98((int) Math.min(point.x * 0.44f, ol.M(160.0f))), 2, 3, 33);
        this.r.v = spannableStringBuilder;
        TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-j));
        boolean z3 = M0 != null;
        boa boaVar = this.d;
        boaVar.i6 = z3;
        boaVar.n6 = ne2.T(M0) && M0.megagroup;
        this.r.n0(null);
        boaVar.z3(this.r, null, false, false, false, false);
        oc0 oc0Var = this.e;
        oc0Var.q(user);
        this.f.g(user, oc0Var);
        this.x = qicVar;
        this.y = true;
        this.h.o(str, pf6.M0((!TextUtils.isEmpty(str) || z) ? 2131748373 : 2131748374, null), false);
        this.y = false;
    }
}
