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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class a2c extends LinearLayout {
    public final int a;
    public final long b;
    public final uza c;
    public final ld0 d;
    public final xf0 e;
    public final nx8 f;
    public final ko h;
    public ug7 n;
    public boolean r;
    public boolean s;
    public yvc w;
    public boolean x;
    public float y;

    public a2c(int i, long j, f6c f6cVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        bb1 bb1Var = new bb1((byte) 9, context, this);
        bb1Var.O(f29.d(null, i, j, j6c.I.o()));
        uza uzaVar = new uza(context, i);
        this.c = uzaVar;
        bb1Var.addView(uzaVar, zdf.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new ld0((f6c) null);
        xf0 xf0Var = new xf0(context);
        this.e = xf0Var;
        xf0Var.setRoundRadius(cm.M(21.0f));
        bb1Var.addView(xf0Var, zdf.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(bb1Var, zdf.r(-1, -2, 7));
        nx8 nx8Var = new nx8(context, 0, null, f6cVar);
        this.f = nx8Var;
        EditTextBoldCursor textView = nx8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        nx8Var.setTextRight(v18.y1);
        ImageView l = nk4.l(context, R.drawable.menu_delete_old);
        m7c.s(l, j6c.s6, f6cVar, PorterDuff.Mode.SRC_IN);
        nx8Var.addView(l, zdf.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        nkf.a(l);
        l.setOnClickListener(new j(textView, (byte) 3));
        ko koVar = new ko(context, false, true, false);
        this.h = koVar;
        koVar.n = false;
        koVar.setTypeface(cm.o());
        m7c.U(koVar, j6c.k7, f6cVar);
        koVar.setTextSize(cm.M(14.0f));
        koVar.setGravity(17);
        koVar.setAllowCancel(true);
        koVar.setScaleProperty(0.6f);
        nx8Var.addView(koVar, zdf.d(56, 50.0f, v18.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new xr6(this, (byte) 19));
        addView(nx8Var, zdf.r(-1, -2, 7));
        uzaVar.setDelegate(new hsa(this, textView, false, (byte) 5));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final TLRPC.User user, final String str, final boolean z, final boolean z2, boolean z3, final f6c f6cVar) {
        String str2;
        int i2;
        jz0 jz0Var;
        int i3;
        int i4;
        boolean z4;
        jz0 jz0Var2;
        int i5;
        int i6 = i;
        boolean z5 = z2;
        TLRPC.Chat M0 = ep7.s1(i6).M0(Long.valueOf(-j));
        if (M0 == null) {
            return;
        }
        jz0 i7 = le9.i(1, f6cVar, context, true);
        LinearLayout k = le9.k(context, 1);
        i7.Q = k;
        int i8 = z5 ? -6988581 : z ? -12539616 : -6905171;
        xf0 xf0Var = new xf0(context);
        xf0Var.setImageResource(R.drawable.large_user_tag);
        xf0Var.setBackground(j6c.H(cm.M(80.0f), i8));
        k.addView(xf0Var, zdf.t(80, 80, 49, 0, 18, 0, 0));
        int i9 = j6c.A6;
        TextView b = ymf.b(context, 20.0f, i9, true, null);
        b.setGravity(17);
        b.setText(on6.M0(z5 ? 2131743797 : z ? 2131743805 : 2131743799, null));
        k.addView(b, zdf.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = ymf.b(context, 14.0f, i9, false, null);
        b2.setGravity(17);
        b2.setLineSpacing(cm.M(3.0f), 1.0f);
        if (str == null) {
            if (z5) {
                i5 = 2131752166;
            } else if (z) {
                i5 = 2131752167;
            } else {
                str2 = "";
            }
            str2 = on6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                jz0Var = i7;
                spannableStringBuilder.setSpan(new bw4(j6c.Yd, null), 0, spannableStringBuilder.length(), 33);
                i3 = 2;
                b2.setText(cm.J2(cm.V2(on6.a0(null, null, !z5 ? 2131743798 : z ? 2131743806 : 2131743800, muc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
                k.addView(b2, zdf.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                k.addView(linearLayout, zdf.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                while (i4 < i3) {
                    x1c x1cVar = new x1c(context, i6);
                    x1cVar.setDelegate(new y1c(i4 == 1, z5));
                    z1c z1cVar = new z1c(context, x1cVar);
                    z1cVar.O(f29.d(null, i6, j, j6c.I.o()));
                    z1cVar.addView(x1cVar, zdf.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(z1cVar, zdf.q(0, -1, 1.0f, v18.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    z1cVar.setClipToOutline(true);
                    z1cVar.setOutlineProvider(new u1c());
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.from_id = ep7.s1(i6).y1(user.id);
                    tL_message.peer_id = ep7.s1(i6).y1(j);
                    tL_message.message = "";
                    tL_message.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    tL_message.out = false;
                    ug7 ug7Var = new ug7(i6, tL_message, true, false);
                    ug7Var.l2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new nj8(cm.M(200.0f)), 0, 1, 33);
                    i3 = 2;
                    spannableStringBuilder2.setSpan(new nj8(cm.M(160.0f)), 2, 3, 33);
                    ug7Var.v = spannableStringBuilder2;
                    x1cVar.l6 = true;
                    x1cVar.q6 = dg2.T(M0) && M0.megagroup;
                    ug7Var.n0(null);
                    x1cVar.D3(ug7Var, null, false, false, false, false);
                    x1cVar.setTranslationX(-cm.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                }
                f71 f = cyb.f(24, f6cVar, context, true);
                z4 = (!dg2.w(25, M0) && (!z || ((!z2 && z3) || muc.D(user)))) || (dg2.h(M0) && muc.D(user));
                if (!z4 && !dg2.w(25, M0) && !M0.creator && M0.admin_rights == null && !z2) {
                    TextView b3 = ymf.b(context, 12.0f, j6c.s6, false, null);
                    le9.q(b3, 1, null, 2131752538);
                    k.addView(b3, zdf.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                k.addView(f, zdf.t(-1, 48, 7, 16, 16, 16, 16));
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    f.setText(pcb.h2(on6.M0(2131743410, null)));
                    jz0 jz0Var3 = jz0Var;
                    f.setOnClickListener(new n0c(jz0Var3, zArr, (byte) 3));
                    jz0Var2 = jz0Var3;
                } else {
                    final jz0 jz0Var4 = jz0Var;
                    f.setText(on6.M0(muc.D(user) ? TextUtils.isEmpty(str) ? 2131743804 : 2131743802 : TextUtils.isEmpty(str) ? 2131743803 : 2131743801, null));
                    jz0Var2 = jz0Var4;
                    f.setOnClickListener(new View.OnClickListener() { // from class: s1c
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            jz0.this.dismiss();
                            a2c.c(context, i, j, user, str, z, z2, f6cVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            ep7.e1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                jz0Var2.R0 = true;
                jz0Var2.o0(j6c.X5);
                jz0Var2.m(new ro1(zArr, (byte) 8));
                if (ep7.e1().getInt("showchattagsinfo", 3) <= 0 || !z4) {
                    jz0Var2.show();
                } else {
                    c(context, i, j, user, str, z, z2, f6cVar);
                    return;
                }
            }
            i2 = -12539616;
        }
        jz0Var = i7;
        Paint paint = new Paint(1);
        paint.setColor(j6c.p1(0.1f, i2));
        spannableStringBuilder.setSpan(new w1c(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        i3 = 2;
        b2.setText(cm.J2(cm.V2(on6.a0(null, null, !z5 ? 2131743798 : z ? 2131743806 : 2131743800, muc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
        k.addView(b2, zdf.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        k.addView(linearLayout2, zdf.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (i4 < i3) {
        }
        f71 f2 = cyb.f(24, f6cVar, context, true);
        if (dg2.w(25, M0)) {
        }
        if (!z4) {
            TextView b32 = ymf.b(context, 12.0f, j6c.s6, false, null);
            le9.q(b32, 1, null, 2131752538);
            k.addView(b32, zdf.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        k.addView(f2, zdf.t(-1, 48, 7, 16, 16, 16, 16));
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        jz0Var2.R0 = true;
        jz0Var2.o0(j6c.X5);
        jz0Var2.m(new ro1(zArr2, (byte) 8));
        if (ep7.e1().getInt("showchattagsinfo", 3) <= 0) {
        }
        jz0Var2.show();
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, f6c f6cVar) {
        ep7 s1 = ep7.s1(i);
        s1.M0(Long.valueOf(-j));
        jz0 i2 = le9.i(1, f6cVar, context, true);
        LinearLayout k = le9.k(context, 1);
        i2.Q = k;
        LinearLayout linearLayout = new LinearLayout(context);
        int i3 = j6c.A6;
        TextView b = ymf.b(context, 20.0f, i3, true, null);
        b.setText(on6.M0(2131748309, null));
        linearLayout.addView(b, zdf.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        m7c.s(imageView, i3, f6cVar, PorterDuff.Mode.SRC_IN);
        int i4 = j6c.c6;
        w2a c0 = j6c.c0(j6c.u0(i4, f6cVar), 1, cm.M(18.0f));
        i7c M = m7c.M(i4);
        imageView.setBackground(c0);
        m7c.j(imageView, c0, null, M, f6cVar);
        linearLayout.addView(imageView, zdf.t(32, 32, 21, 0, 0, 10, 0));
        k.addView(linearLayout, zdf.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final f71 f = cyb.f(24, f6cVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        f.setText(on6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748314 : z3 ? 2131748315 : 2131748316, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        a2c a2cVar = new a2c(i, j, f6cVar, context);
        a2cVar.setClipToOutline(true);
        a2cVar.setOutlineProvider(new v1c());
        m7c.h(j6c.X5, f6cVar, a2cVar);
        a2cVar.a(user, str, z, z2, new yvc() { // from class: r1c
            @Override // yvc
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                f.i(on6.M0((isEmpty && !z && z5) ? 2131748314 : z5 ? 2131748315 : 2131748316, null), true, true);
            }
        });
        k.addView(a2cVar, zdf.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        r3c r3cVar = new r3c(22, f6cVar, context);
        r3cVar.setText(muc.D(user) ? on6.M0(2131748311, null) : on6.a0(null, null, 2131748310, muc.r(user)));
        k.addView(r3cVar, zdf.t(-1, -2, 7, 0, 0, 0, 0));
        k.addView(f, zdf.t(-1, 48, 7, 14, 19, 14, 12));
        i2.R0 = true;
        i2.o0(j6c.U6);
        f.setOnClickListener(new fi1(f, a2cVar, s1, j, user, strArr, i, i2, (!TextUtils.isEmpty(str) || z || z2) ? false : true, f6cVar));
        imageView.setOnClickListener(new mh(i2, (byte) 6));
        i2.show();
        EditTextBoldCursor textView = a2cVar.f.getTextView();
        textView.post(new k(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, yvc yvcVar) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.a;
        tL_message.from_id = ep7.s1(i).y1(user.id);
        ep7 s1 = ep7.s1(i);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        ug7 ug7Var = new ug7(i, tL_message, true, false);
        this.n = ug7Var;
        ug7Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = cm.q;
        spannableStringBuilder.setSpan(new nj8((int) Math.min(point.x * 0.5f, cm.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new nj8((int) Math.min(point.x * 0.44f, cm.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-j));
        boolean z3 = M0 != null;
        uza uzaVar = this.c;
        uzaVar.l6 = z3;
        uzaVar.q6 = dg2.T(M0) && M0.megagroup;
        this.n.n0(null);
        uzaVar.D3(this.n, null, false, false, false, false);
        ld0 ld0Var = this.d;
        ld0Var.q(user);
        this.e.g(user, ld0Var);
        this.w = yvcVar;
        this.x = true;
        this.f.o(str, on6.M0((!TextUtils.isEmpty(str) || z) ? 2131748312 : 2131748313, null), false);
        this.x = false;
    }
}
