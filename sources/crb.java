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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class crb extends LinearLayout {
    public float E;
    public final int a;
    public final long b;
    public final hvb c;
    public final jpa d;
    public final pc0 e;
    public final bf0 f;
    public final mo8 h;
    public final vn n;
    public e97 r;
    public boolean s;
    public boolean w;
    public fkc x;
    public boolean y;

    public crb(int i, long j, hvb hvbVar, Context context) {
        super(context);
        this.E = -6.0f;
        this.a = i;
        this.b = j;
        this.c = hvbVar;
        setOrientation(1);
        x91 x91Var = new x91((byte) 9, context, this);
        x91Var.W(dt8.d(null, i, j, lvb.I.o()));
        jpa jpaVar = new jpa(context, i);
        this.d = jpaVar;
        x91Var.addView(jpaVar, j0f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.e = new pc0((hvb) null);
        bf0 bf0Var = new bf0(context);
        this.f = bf0Var;
        bf0Var.setRoundRadius(pl.M(21.0f));
        x91Var.addView(bf0Var, j0f.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(x91Var, j0f.r(-1, -2, 7));
        mo8 mo8Var = new mo8(context, 0, null, hvbVar);
        this.h = mo8Var;
        EditTextBoldCursor textView = mo8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        mo8Var.setTextRight(rt7.y1);
        ImageView k = tg4.k(context, R.drawable.menu_delete_old);
        jwb.s(k, lvb.y6, hvbVar, PorterDuff.Mode.SRC_IN);
        mo8Var.addView(k, j0f.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        x6f.a(k);
        k.setOnClickListener(new k(textView, (byte) 2));
        vn vnVar = new vn(context, false, true, false);
        this.n = vnVar;
        vnVar.n = false;
        vnVar.setTypeface(pl.o());
        jwb.U(vnVar, lvb.q7, hvbVar);
        vnVar.setTextSize(pl.M(14.0f));
        vnVar.setGravity(17);
        vnVar.setAllowCancel(true);
        vnVar.setScaleProperty(0.6f);
        mo8Var.addView(vnVar, j0f.d(56, 50.0f, rt7.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new am6(this, (byte) 17));
        addView(mo8Var, j0f.r(-1, -2, 7));
        jpaVar.setDelegate(new wqb(this, textView, (byte) 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final TLRPC.User user, final String str, final boolean z, final boolean z2, boolean z3, final hvb hvbVar) {
        String str2;
        int i2;
        ly0 ly0Var;
        int i3;
        int i4;
        boolean z4;
        ly0 ly0Var2;
        int i5;
        int i6 = i;
        boolean z5 = z2;
        hvb hvbVar2 = hvbVar;
        TLRPC.Chat M0 = kh7.s1(i6).M0(Long.valueOf(-j));
        if (M0 == null) {
            return;
        }
        ly0 h = io9.h(1, hvbVar2, context, true);
        LinearLayout i7 = io9.i(context, 1);
        h.N = i7;
        int i8 = z5 ? -6988581 : z ? -12539616 : -6905171;
        bf0 bf0Var = new bf0(context);
        bf0Var.setImageResource(R.drawable.large_user_tag);
        bf0Var.setBackground(lvb.K(pl.M(80.0f), i8));
        i7.addView(bf0Var, j0f.t(80, 80, 49, 0, 18, 0, 0));
        int i9 = lvb.G6;
        TextView b = n8f.b(context, 20.0f, i9, true, null);
        b.setGravity(17);
        b.setText(ag6.M0(z5 ? 2131743871 : z ? 2131743879 : 2131743873, null));
        i7.addView(b, j0f.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = n8f.b(context, 14.0f, i9, false, null);
        b2.setGravity(17);
        b2.setLineSpacing(pl.M(3.0f), 1.0f);
        if (str == null) {
            if (z5) {
                i5 = 2131752164;
            } else if (z) {
                i5 = 2131752165;
            } else {
                str2 = "";
            }
            str2 = ag6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                ly0Var = h;
                spannableStringBuilder.setSpan(new jr4(lvb.ee, null), 0, spannableStringBuilder.length(), 33);
                i3 = 2;
                b2.setText(pl.I2(pl.U2(ag6.a0(null, null, !z5 ? 2131743872 : z ? 2131743880 : 2131743874, bjc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
                i7.addView(b2, j0f.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                i7.addView(linearLayout, j0f.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                while (i4 < i3) {
                    zqb zqbVar = new zqb(context, i6);
                    zqbVar.setDelegate(new arb(i4 == 1, z5));
                    brb brbVar = new brb(context, hvbVar2, zqbVar);
                    brbVar.W(dt8.d(null, i6, j, lvb.I.o()));
                    brbVar.addView(zqbVar, j0f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(brbVar, j0f.q(0, -1, 1.0f, rt7.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    brbVar.setClipToOutline(true);
                    brbVar.setOutlineProvider(new vqb());
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.from_id = kh7.s1(i6).y1(user.id);
                    tL_message.peer_id = kh7.s1(i6).y1(j);
                    tL_message.message = "";
                    tL_message.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    tL_message.out = false;
                    e97 e97Var = new e97(i6, tL_message, true, false);
                    e97Var.l2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new ma8(pl.M(200.0f)), 0, 1, 33);
                    i3 = 2;
                    spannableStringBuilder2.setSpan(new ma8(pl.M(160.0f)), 2, 3, 33);
                    e97Var.v = spannableStringBuilder2;
                    zqbVar.i6 = true;
                    zqbVar.n6 = ne2.T(M0) && M0.megagroup;
                    e97Var.n0(null);
                    zqbVar.z3(e97Var, null, false, false, false, false);
                    zqbVar.setTranslationX(-pl.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                    hvbVar2 = hvbVar;
                }
                b61 i10 = wub.i(24, hvbVar, context, true);
                z4 = (!ne2.w(25, M0) && (!z || ((!z2 && z3) || bjc.D(user)))) || (ne2.h(M0) && bjc.D(user));
                if (!z4 && !ne2.w(25, M0) && !M0.creator && M0.admin_rights == null && !z2) {
                    TextView b3 = n8f.b(context, 12.0f, lvb.y6, false, null);
                    io9.p(b3, 1, null, 2131752536);
                    i7.addView(b3, j0f.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                i7.addView(i10, j0f.t(-1, 48, 7, 16, 16, 16, 16));
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    i10.setText(d2b.f2(ag6.M0(2131743484, null)));
                    ly0 ly0Var3 = ly0Var;
                    i10.setOnClickListener(new npb(ly0Var3, zArr, (byte) 3));
                    ly0Var2 = ly0Var3;
                } else {
                    final ly0 ly0Var4 = ly0Var;
                    i10.setText(ag6.M0(bjc.D(user) ? TextUtils.isEmpty(str) ? 2131743878 : 2131743876 : TextUtils.isEmpty(str) ? 2131743877 : 2131743875, null));
                    ly0Var2 = ly0Var4;
                    i10.setOnClickListener(new View.OnClickListener() { // from class: tqb
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ly0.this.dismiss();
                            crb.c(context, i, j, user, str, z, z2, hvbVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            kh7.e1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                ly0Var2.O0 = true;
                ly0Var2.p0(lvb.d6);
                ly0Var2.n(new pn1(zArr, (byte) 8));
                if (kh7.e1().getInt("showchattagsinfo", 3) <= 0 || !z4) {
                    ly0Var2.show();
                } else {
                    c(context, i, j, user, str, z, z2, hvbVar);
                    return;
                }
            }
            i2 = -12539616;
        }
        ly0Var = h;
        Paint paint = new Paint(1);
        paint.setColor(lvb.p1(0.1f, i2));
        spannableStringBuilder.setSpan(new yqb(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        i3 = 2;
        b2.setText(pl.I2(pl.U2(ag6.a0(null, null, !z5 ? 2131743872 : z ? 2131743880 : 2131743874, bjc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
        i7.addView(b2, j0f.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        i7.addView(linearLayout2, j0f.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (i4 < i3) {
        }
        b61 i102 = wub.i(24, hvbVar, context, true);
        if (ne2.w(25, M0)) {
        }
        if (!z4) {
            TextView b32 = n8f.b(context, 12.0f, lvb.y6, false, null);
            io9.p(b32, 1, null, 2131752536);
            i7.addView(b32, j0f.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        i7.addView(i102, j0f.t(-1, 48, 7, 16, 16, 16, 16));
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        ly0Var2.O0 = true;
        ly0Var2.p0(lvb.d6);
        ly0Var2.n(new pn1(zArr2, (byte) 8));
        if (kh7.e1().getInt("showchattagsinfo", 3) <= 0) {
        }
        ly0Var2.show();
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, hvb hvbVar) {
        kh7 s1 = kh7.s1(i);
        s1.M0(Long.valueOf(-j));
        ly0 h = io9.h(1, hvbVar, context, true);
        LinearLayout i2 = io9.i(context, 1);
        h.N = i2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i3 = lvb.G6;
        TextView b = n8f.b(context, 20.0f, i3, true, null);
        b.setText(ag6.M0(2131748370, null));
        linearLayout.addView(b, j0f.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        jwb.s(imageView, i3, hvbVar, PorterDuff.Mode.SRC_IN);
        int i4 = lvb.i6;
        fg0 f0 = lvb.f0(lvb.v0(i4, hvbVar), 1, pl.M(18.0f));
        fwb M = jwb.M(i4);
        imageView.setBackground(f0);
        jwb.j(imageView, f0, null, M, hvbVar);
        linearLayout.addView(imageView, j0f.t(32, 32, 21, 0, 0, 10, 0));
        i2.addView(linearLayout, j0f.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final b61 i5 = wub.i(24, hvbVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        i5.setText(ag6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748375 : z3 ? 2131748376 : 2131748377, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        crb crbVar = new crb(i, j, hvbVar, context);
        crbVar.setClipToOutline(true);
        crbVar.setOutlineProvider(new xqb());
        jwb.h(lvb.d6, hvbVar, crbVar);
        crbVar.a(user, str, z, z2, new fkc() { // from class: sqb
            @Override // fkc
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                i5.i(ag6.M0((isEmpty && !z && z5) ? 2131748375 : z5 ? 2131748376 : 2131748377, null), true, true);
            }
        });
        i2.addView(crbVar, j0f.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        tsb tsbVar = new tsb(22, hvbVar, context);
        tsbVar.setText(bjc.D(user) ? ag6.M0(2131748372, null) : ag6.a0(null, null, 2131748371, bjc.r(user)));
        i2.addView(tsbVar, j0f.t(-1, -2, 7, 0, 0, 0, 0));
        i2.addView(i5, j0f.t(-1, 48, 7, 14, 19, 14, 12));
        h.O0 = true;
        h.p0(lvb.a7);
        i5.setOnClickListener(new ah1(i5, crbVar, s1, j, user, strArr, i, h, (!TextUtils.isEmpty(str) || z || z2) ? false : true, hvbVar));
        imageView.setOnClickListener(new zg(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = crbVar.h.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, fkc fkcVar) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.a;
        tL_message.from_id = kh7.s1(i).y1(user.id);
        kh7 s1 = kh7.s1(i);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.out = false;
        this.s = z;
        this.w = z2;
        e97 e97Var = new e97(i, tL_message, true, false);
        this.r = e97Var;
        e97Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = pl.q;
        spannableStringBuilder.setSpan(new ma8((int) Math.min(point.x * 0.5f, pl.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new ma8((int) Math.min(point.x * 0.44f, pl.M(160.0f))), 2, 3, 33);
        this.r.v = spannableStringBuilder;
        TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(-j));
        boolean z3 = M0 != null;
        jpa jpaVar = this.d;
        jpaVar.i6 = z3;
        jpaVar.n6 = ne2.T(M0) && M0.megagroup;
        this.r.n0(null);
        jpaVar.z3(this.r, null, false, false, false, false);
        pc0 pc0Var = this.e;
        pc0Var.q(user);
        this.f.g(user, pc0Var);
        this.x = fkcVar;
        this.y = true;
        this.h.o(str, ag6.M0((!TextUtils.isEmpty(str) || z) ? 2131748373 : 2131748374, null), false);
        this.y = false;
    }
}
