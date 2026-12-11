// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import j$.time.YearMonth;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class is extends df9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ is(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(td2 td2Var, int i, boolean z) {
        int w;
        ArrayList arrayList;
        CharSequence charSequence;
        float lineBottom;
        aa7 aa7Var;
        if (td2Var != null) {
            ae2 ae2Var = td2Var.xb;
            ca7 messageObject = td2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    td2Var.X2(true);
                    us9 us9Var = messageObject.y2;
                    ArrayList arrayList2 = us9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) us9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((vub) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                return ((vub) arrayList2.get(size)).getY() + td2Var.t0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.d1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (aa7Var = td2Var.o3) == null) {
                        td2Var.X2(true);
                        int i2 = td2Var.t0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        w = td2Var.u1 ? gp9.w(10.0f, td2Var.V1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        w = (int) td2Var.v3;
                        charSequence = messageObject.z;
                        arrayList = aa7Var.f;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            z97 z97Var = (z97) arrayList.get(i3);
                            StaticLayout staticLayout = z97Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = z97Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = w + ((int) (z97Var.r(arrayList, ae2Var) + z97Var.f + z97Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - z97Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + z97Var.r(arrayList, ae2Var) + w + z97Var.f;
                                }
                                return (int) lineBottom;
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // df9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((ns) obj).g3.size();
            case 1:
                return ((sc0) obj).g3.size() + 1;
            case 2:
                return ((v91) obj).L;
            case 3:
            case 4:
                return 1;
            case 5:
                ea7 ea7Var = ((ya7) obj).r;
                if (ea7Var == null) {
                    return 0;
                }
                return ea7Var.f.size();
            default:
                return ((rb8) obj).f.size();
        }
    }

    @Override // df9
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                if (i >= ((sc0) obj).g3.size()) {
                    return 1L;
                }
                return ((rc0) r3.get(i)).a;
            case 2:
                v91 v91Var = (v91) obj;
                return ((v91Var.J - (i / 12)) * 100) + (v91Var.K - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override // df9
    public final int d(int i) {
        switch (this.c) {
            case 1:
                return i >= ((sc0) this.d).g3.size() ? 1 : 0;
            case 5:
                return 0;
            default:
                return super.d(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0377  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean[], dxb, ewb] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, java.lang.Object, org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r4v13 */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        ?? r12;
        int i2;
        boolean z;
        boolean z2;
        int i3;
        SparseArray sparseArray;
        BitmapDrawable bitmapDrawable;
        int i4;
        byte b = this.c;
        ?? r4 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                ms msVar = (ms) zf9Var.a;
                x76 x76Var = (x76) ((ns) obj).g3.get(i);
                int i5 = ms.h;
                ls lsVar = msVar.c;
                int i6 = x76Var.b;
                int i7 = x76Var.d;
                lsVar.setImageResource(i6);
                TextView textView = msVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!x76Var.e || djc.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(jh6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(jh6.M0(i7, null)));
                    wo2 wo2Var = new wo2(R.drawable.msg_mini_premiumlock, 0);
                    wo2Var.n = 1;
                    wo2Var.c(am.M(13.0f));
                    spannableString.setSpan(wo2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = am.M(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                msVar.b(y0f.a(x76Var), false);
                int M = am.M(18.0f);
                int i8 = jwb.i6;
                hxb.R(lsVar, jwb.i0(M, M, M, M, 0, jwb.x0(r12, i8, false), -16777216), r12, hxb.M(i8), r12);
                lsVar.setForeground(x76Var.c);
                break;
            case 1:
                sc0 sc0Var = (sc0) obj;
                wc0 wc0Var = sc0Var.l3;
                ArrayList arrayList = sc0Var.g3;
                tc0 tc0Var = (tc0) zf9Var.a;
                if (zf9Var.f != 0) {
                    tc0Var.d = true;
                    i2 = ((e) wc0Var).currentAccount;
                    boolean z3 = !djc.h(i2).p();
                    if (tc0Var.w != z3) {
                        tc0Var.w = z3;
                        tc0Var.invalidate();
                    }
                    tc0Var.a = sc0Var.k3;
                    z = sc0Var.i3 == 1;
                    if (tc0Var.c != z) {
                        tc0Var.c = z;
                        tc0Var.invalidate();
                        break;
                    }
                } else {
                    tc0Var.d = false;
                    rc0 rc0Var = (rc0) arrayList.get(i);
                    if (rc0Var.b) {
                        i3 = ((e) wc0Var).currentAccount;
                        if (!djc.h(i3).p()) {
                            z2 = true;
                            if (tc0Var.w != z2) {
                                tc0Var.w = z2;
                                tc0Var.invalidate();
                            }
                            tc0Var.a = rc0Var;
                            z = sc0Var.i3 == ((rc0) arrayList.get(i)).a;
                            if (tc0Var.c == z) {
                                tc0Var.c = z;
                                tc0Var.invalidate();
                                break;
                            }
                        }
                    }
                    z2 = false;
                    if (tc0Var.w != z2) {
                    }
                    tc0Var.a = rc0Var;
                    if (sc0Var.i3 == ((rc0) arrayList.get(i)).a) {
                    }
                    if (tc0Var.c == z) {
                    }
                }
                break;
            case 2:
                s91 s91Var = (s91) zf9Var.a;
                v91 v91Var = (v91) obj;
                int i9 = v91Var.J - (i / 12);
                int i10 = v91Var.K - (i % 12);
                if (i10 < 0) {
                    i10 += 12;
                    i9--;
                }
                int i11 = s91Var.b;
                SparseArray sparseArray2 = (SparseArray) v91Var.T.get((i9 * 100) + i10);
                v91 v91Var2 = s91Var.y;
                boolean z4 = (i9 == s91Var.b && i10 == s91Var.c) ? false : true;
                s91Var.b = i9;
                s91Var.c = i10;
                s91Var.n = sparseArray2;
                if (z4 && s91Var.r != null) {
                    for (int i12 = 0; i12 < s91Var.r.size(); i12++) {
                        ((ImageReceiver) s91Var.r.valueAt(i12)).K();
                        ((ImageReceiver) s91Var.r.valueAt(i12)).p0(null);
                    }
                    s91Var.r = null;
                }
                if (sparseArray2 != null) {
                    if (s91Var.r == null) {
                        s91Var.r = new SparseArray();
                    }
                    int i13 = 0;
                    while (i13 < sparseArray2.size()) {
                        int keyAt = sparseArray2.keyAt(i13);
                        if (s91Var.r.get(keyAt, r4) == null && ((t91) sparseArray2.get(keyAt)).g) {
                            ImageReceiver imageReceiver = new ImageReceiver(r4);
                            imageReceiver.p0(s91Var);
                            ca7 ca7Var = ((t91) sparseArray2.get(keyAt)).a;
                            if (ca7Var != null) {
                                boolean u2 = ca7Var.u2();
                                if (ca7.L4(ca7Var.k)) {
                                    TLRPC.Document F0 = ca7Var.F0();
                                    TLRPC.PhotoSize x = gf4.x(F0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    TLRPC.PhotoSize x2 = gf4.x(F0.thumbs, ru7.q5, false, r4, false);
                                    if (x == x2) {
                                        x2 = r4;
                                    }
                                    if (x != null) {
                                        if (ca7Var.I1 != null) {
                                            imageReceiver.d0(vs5.c(x2, F0), u2 ? "5_5_b" : "44_44", ca7Var.I1, null, ca7Var, 0);
                                        } else {
                                            imageReceiver.b0(vs5.c(x2, F0), u2 ? "5_5_b" : "44_44", vs5.c(x, F0), "b", null, ca7Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    TLRPC.MessageMedia messageMedia = ca7Var.k.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !ca7Var.p0.isEmpty()) {
                                        TLRPC.PhotoSize x3 = gf4.x(ca7Var.p0, 50, false, r4, false);
                                        TLRPC.PhotoSize x4 = gf4.x(ca7Var.p0, ru7.q5, false, x3, false);
                                        if (!ca7Var.z0) {
                                            i4 = ((e) v91Var2).currentAccount;
                                            if (!us3.q(i4).d(ca7Var)) {
                                                BitmapDrawable bitmapDrawable2 = ca7Var.I1;
                                                if (bitmapDrawable2 != null) {
                                                    imageReceiver.d0(null, null, bitmapDrawable2, null, ca7Var, 0);
                                                } else {
                                                    imageReceiver.b0(null, null, vs5.f(x3, ca7Var.n0), "b", null, ca7Var, 0);
                                                }
                                            }
                                        }
                                        if (x4 == x3) {
                                            x3 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable3 = ca7Var.I1;
                                        TLObject tLObject = ca7Var.n0;
                                        if (bitmapDrawable3 != null) {
                                            vs5 f = vs5.f(x4, tLObject);
                                            String str = u2 ? "5_5_b" : "44_44";
                                            BitmapDrawable bitmapDrawable4 = ca7Var.I1;
                                            if (x4 != null) {
                                                bitmapDrawable = bitmapDrawable4;
                                                r19 = x4.size;
                                            } else {
                                                bitmapDrawable = bitmapDrawable4;
                                            }
                                            imageReceiver.Z(f, str, null, null, bitmapDrawable, r19, null, ca7Var, ca7.T5(ca7Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.Z(vs5.f(x4, tLObject), u2 ? "5_5_b" : "44_44", vs5.f(x3, ca7Var.n0), "b", null, x4 != null ? x4.size : 0L, null, ca7Var, ca7.T5(ca7Var.k) ? 2 : 1);
                                        }
                                    }
                                }
                                imageReceiver.q0(am.M(22.0f));
                                s91Var.r.put(keyAt, imageReceiver);
                                i13++;
                                sparseArray2 = sparseArray;
                                r4 = 0;
                            }
                        }
                        sparseArray = sparseArray2;
                        i13++;
                        sparseArray2 = sparseArray;
                        r4 = 0;
                    }
                }
                int i14 = i10 + 1;
                s91Var.d = YearMonth.of(i9, i14).lengthOfMonth();
                Calendar calendar = Calendar.getInstance();
                calendar.set(i9, i10, 0);
                s91Var.e = (calendar.get(7) + 6) % 7;
                s91Var.h = (int) (calendar.getTimeInMillis() / 1000);
                int i15 = s91Var.d + s91Var.e;
                s91Var.f = ((int) (i15 / 7.0f)) + (i15 % 7 == 0 ? 0 : 1);
                calendar.set(i9, i14, 0);
                s91Var.a.l(jh6.e0(calendar.getTimeInMillis() / 1000, true), false);
                v91Var2.C0(s91Var, false);
                s91Var.c(v91Var.Q, v91Var.R);
                s91Var.b(1.0f);
                v91Var.C0(s91Var, false);
                break;
            case 3:
            case 4:
                break;
            case 5:
                ya7 ya7Var = (ya7) obj;
                bv bvVar = ya7Var.f;
                int i16 = ya7Var.a;
                ea7 ea7Var = ya7Var.r;
                if (ea7Var != null && zf9Var.f == 0) {
                    td2 td2Var = (td2) zf9Var.a;
                    td2Var.setInvalidateSpoilersParent(ea7Var.i);
                    td2Var.C3(bvVar.getMeasuredWidth(), bvVar.getMeasuredHeight());
                    int f1 = td2Var.getMessageObject() != null ? td2Var.getMessageObject().f1() : 0;
                    if (i16 == 2) {
                        ya7Var.d0.d.b((ca7) ya7Var.r.f.get(i));
                    }
                    ca7 ca7Var2 = (ca7) ya7Var.r.f.get(i);
                    ea7 ea7Var2 = ya7Var.r;
                    td2Var.A3(ca7Var2, (x97) ea7Var2.d.get(((ca7) ea7Var2.f.get(i)).d1()), true, true, false, false);
                    if (i16 == 1) {
                        td2Var.setDelegate(new pl2((byte) 22));
                    }
                    if (ya7Var.r.f.size() > 1) {
                        td2Var.n3(i16 == 1, false);
                        boolean z5 = f1 == ((ca7) ya7Var.r.f.get(i)).f1();
                        ea7 ea7Var3 = ya7Var.r;
                        boolean z6 = ea7Var3.g.get(((ca7) ea7Var3.f.get(i)).f1(), false);
                        td2Var.p3(z6, z6, z5);
                        break;
                    }
                }
                break;
            default:
                TextView textView2 = (TextView) zf9Var.a;
                rb8 rb8Var = (rb8) obj;
                textView2.setText((CharSequence) rb8Var.f.get(i));
                textView2.setTextColor(i == rb8Var.d ? rb8Var.F : rb8Var.E);
                break;
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                ms msVar = new ms(context);
                Paint paint = new Paint(1);
                msVar.a = paint;
                Paint paint2 = new Paint(1);
                msVar.b = paint2;
                msVar.setOrientation(1);
                msVar.setWillNotDraw(false);
                ls lsVar = new ls(context);
                msVar.c = lsVar;
                lsVar.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
                msVar.addView(lsVar, b1f.r(58, 58, 1));
                TextView textView = new TextView(context);
                msVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(jwb.x0(null, jwb.G6, false));
                msVar.addView(textView, b1f.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, am.M(0.5f)));
                paint2.setColor(-1);
                return new ie9(msVar);
            case 1:
                sc0 sc0Var = (sc0) obj;
                return new ie9(new tc0(sc0Var.l3, sc0Var.getContext()));
            case 2:
                return new ie9(new s91((v91) obj, viewGroup.getContext()));
            case 3:
                return new ie9(((v72) obj).M);
            case 4:
                return new ie9(new vb((byte) 7, ((r92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                ya7 ya7Var = (ya7) obj;
                eb7 eb7Var = ya7Var.d0;
                wa7 wa7Var = new wa7(this, context2, eb7Var.x, ya7Var.K, eb7Var.G);
                wa7Var.setClipChildren(false);
                wa7Var.setClipToPadding(false);
                wa7Var.setDelegate(new xa7(this));
                return new ie9(wa7Var);
            default:
                hc6 hc6Var = new hc6(viewGroup.getContext(), null);
                hc6Var.setGravity(17);
                hc6Var.setTypeface(am.o());
                hc6Var.setTextSize(1, 14.0f);
                hc6Var.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
                hc6Var.setEllipsize(TextUtils.TruncateAt.END);
                hc6Var.setSingleLine();
                hc6Var.setMaxLines(1);
                hc6Var.setLayoutParams(new lf9(-2, am.M(28.0f)));
                n7f.b(hc6Var, 0.075f, 1.4f);
                return new ie9(hc6Var);
        }
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
        int i;
        int i2;
        switch (this.c) {
            case 5:
                ya7 ya7Var = (ya7) this.d;
                sa7 sa7Var = ya7Var.e;
                eb7 eb7Var = ya7Var.d0;
                if (ya7Var.r != null && (i = ya7Var.a) != 1) {
                    View view = zf9Var.a;
                    if (view instanceof td2) {
                        td2 td2Var = (td2) view;
                        if (i != 0) {
                            td2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            x97 c = ya7Var.c(td2Var.getMessageObject());
                            td2Var.setDrawSelectionBackground(c == null);
                            td2Var.p3(true, c == null, false);
                            ga7 ga7Var = eb7Var.d;
                            if (!ga7Var.i && ga7Var.d != null && ya7Var.d(td2Var)) {
                                ca7 messageObject = td2Var.getMessageObject();
                                ga7 ga7Var2 = eb7Var.d;
                                wv1 wv1Var = ga7Var2.d;
                                if (wv1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = ga7Var2.e) < 0 || ga7Var2.f <= i2)) {
                                    String str = wv1Var.i;
                                    int[] f = str == null ? null : ys9.f(messageObject, str, wv1Var.o);
                                    ga7 ga7Var3 = eb7Var.d;
                                    if (f != null) {
                                        ga7Var3.e = f[0];
                                        ga7Var3.f = f[1];
                                    } else {
                                        ga7Var3.e = 0;
                                        ga7Var3.f = Math.min(li7.s1(eb7Var.x).n4.X1.f(), wv1.d(messageObject));
                                    }
                                }
                            }
                            ga7 ga7Var4 = eb7Var.d;
                            if (!ga7Var4.i && ga7Var4.d != null && ga7Var4.e >= 0 && ya7Var.d(td2Var) && !sa7Var.w()) {
                                ga7 ga7Var5 = eb7Var.d;
                                sa7Var.Z(td2Var, ga7Var5.e, ga7Var5.f);
                                if (ya7Var.c0) {
                                    ya7Var.M = D(td2Var, eb7Var.d.e, false);
                                    ya7Var.N = D(td2Var, eb7Var.d.f, true);
                                    ya7Var.O = true;
                                    ya7Var.c0 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void E(zf9 zf9Var, int i) {
    }

    private final void F(zf9 zf9Var, int i) {
    }
}
