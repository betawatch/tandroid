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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lt extends zo9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lt(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(eg2 eg2Var, int i, boolean z) {
        int w;
        ArrayList arrayList;
        CharSequence charSequence;
        float lineBottom;
        di7 di7Var;
        if (eg2Var != null) {
            lg2 lg2Var = eg2Var.Hb;
            fi7 messageObject = eg2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.z2 != null) {
                    eg2Var.g3(true);
                    t2a t2aVar = messageObject.z2;
                    ArrayList arrayList2 = t2aVar.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) t2aVar.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((w6c) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                return ((w6c) arrayList2.get(size)).getY() + eg2Var.x0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.g1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (di7Var = eg2Var.s3) == null) {
                        eg2Var.g3(true);
                        int i2 = eg2Var.x0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.C2;
                        w = eg2Var.y1 ? dg9.w(10.0f, eg2Var.Z1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        w = (int) eg2Var.z3;
                        charSequence = messageObject.z;
                        arrayList = di7Var.f;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            ci7 ci7Var = (ci7) arrayList.get(i3);
                            StaticLayout staticLayout = ci7Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = ci7Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = w + ((int) (ci7Var.r(arrayList, lg2Var) + ci7Var.f + ci7Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - ci7Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + ci7Var.r(arrayList, lg2Var) + w + ci7Var.f;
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

    @Override // zo9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((qt) obj).i3.size();
            case 1:
                return ((ee0) obj).i3.size() + 1;
            case 2:
                return ((ob1) obj).O;
            case 3:
            case 4:
                return 1;
            case 5:
                hi7 hi7Var = ((aj7) obj).r;
                if (hi7Var == null) {
                    return 0;
                }
                return hi7Var.f.size();
            default:
                return ((cl8) obj).f.size();
        }
    }

    @Override // zo9
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                if (i >= ((ee0) obj).i3.size()) {
                    return 1L;
                }
                return ((de0) r3.get(i)).a;
            case 2:
                ob1 ob1Var = (ob1) obj;
                return ((ob1Var.M - (i / 12)) * 100) + (ob1Var.N - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override // zo9
    public final int d(int i) {
        switch (this.c) {
            case 1:
                return i >= ((ee0) this.d).i3.size() ? 1 : 0;
            case 5:
                return 0;
            default:
                return super.d(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0376  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean[], h8c, j9c] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, java.lang.Object, org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r4v13 */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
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
                pt ptVar = (pt) vp9Var.a;
                lf6 lf6Var = (lf6) ((qt) obj).i3.get(i);
                int i5 = pt.h;
                ot otVar = ptVar.c;
                int i6 = lf6Var.b;
                int i7 = lf6Var.d;
                otVar.setImageResource(i6);
                TextView textView = ptVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!lf6Var.e || hwc.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(xo6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(xo6.M0(i7, null)));
                    pr2 pr2Var = new pr2(R.drawable.msg_mini_premiumlock, 0);
                    pr2Var.n = 1;
                    pr2Var.c(cn.M(13.0f));
                    spannableString.setSpan(pr2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = cn.M(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                ptVar.b(lgf.a(lf6Var), false);
                int M = cn.M(18.0f);
                int i8 = l8c.c6;
                n9c.R(otVar, l8c.h0(M, M, M, M, 0, l8c.v0(r12, i8, false), -16777216), r12, n9c.M(i8), r12);
                otVar.setForeground(lf6Var.c);
                break;
            case 1:
                ee0 ee0Var = (ee0) obj;
                ie0 ie0Var = ee0Var.n3;
                ArrayList arrayList = ee0Var.i3;
                fe0 fe0Var = (fe0) vp9Var.a;
                if (vp9Var.f != 0) {
                    fe0Var.d = true;
                    i2 = ((e) ie0Var).currentAccount;
                    boolean z3 = !hwc.h(i2).p();
                    if (fe0Var.w != z3) {
                        fe0Var.w = z3;
                        fe0Var.invalidate();
                    }
                    fe0Var.a = ee0Var.m3;
                    z = ee0Var.k3 == 1;
                    if (fe0Var.c != z) {
                        fe0Var.c = z;
                        fe0Var.invalidate();
                        break;
                    }
                } else {
                    fe0Var.d = false;
                    de0 de0Var = (de0) arrayList.get(i);
                    if (de0Var.b) {
                        i3 = ((e) ie0Var).currentAccount;
                        if (!hwc.h(i3).p()) {
                            z2 = true;
                            if (fe0Var.w != z2) {
                                fe0Var.w = z2;
                                fe0Var.invalidate();
                            }
                            fe0Var.a = de0Var;
                            z = ee0Var.k3 == ((de0) arrayList.get(i)).a;
                            if (fe0Var.c == z) {
                                fe0Var.c = z;
                                fe0Var.invalidate();
                                break;
                            }
                        }
                    }
                    z2 = false;
                    if (fe0Var.w != z2) {
                    }
                    fe0Var.a = de0Var;
                    if (ee0Var.k3 == ((de0) arrayList.get(i)).a) {
                    }
                    if (fe0Var.c == z) {
                    }
                }
                break;
            case 2:
                lb1 lb1Var = (lb1) vp9Var.a;
                ob1 ob1Var = (ob1) obj;
                int i9 = ob1Var.M - (i / 12);
                int i10 = ob1Var.N - (i % 12);
                if (i10 < 0) {
                    i10 += 12;
                    i9--;
                }
                int i11 = lb1Var.b;
                SparseArray sparseArray2 = (SparseArray) ob1Var.W.get((i9 * 100) + i10);
                ob1 ob1Var2 = lb1Var.y;
                boolean z4 = (i9 == lb1Var.b && i10 == lb1Var.c) ? false : true;
                lb1Var.b = i9;
                lb1Var.c = i10;
                lb1Var.n = sparseArray2;
                if (z4 && lb1Var.r != null) {
                    for (int i12 = 0; i12 < lb1Var.r.size(); i12++) {
                        ((ImageReceiver) lb1Var.r.valueAt(i12)).J();
                        ((ImageReceiver) lb1Var.r.valueAt(i12)).o0(null);
                    }
                    lb1Var.r = null;
                }
                if (sparseArray2 != null) {
                    if (lb1Var.r == null) {
                        lb1Var.r = new SparseArray();
                    }
                    int i13 = 0;
                    while (i13 < sparseArray2.size()) {
                        int keyAt = sparseArray2.keyAt(i13);
                        if (lb1Var.r.get(keyAt, r4) == null && ((mb1) sparseArray2.get(keyAt)).g) {
                            ImageReceiver imageReceiver = new ImageReceiver(r4);
                            imageReceiver.o0(lb1Var);
                            fi7 fi7Var = ((mb1) sparseArray2.get(keyAt)).a;
                            if (fi7Var != null) {
                                boolean C2 = fi7Var.C2();
                                if (fi7.X4(fi7Var.k)) {
                                    TLRPC.Document I0 = fi7Var.I0();
                                    TLRPC.PhotoSize y = ok4.y(I0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    TLRPC.PhotoSize y2 = ok4.y(I0.thumbs, j38.q5, false, r4, false);
                                    if (y == y2) {
                                        y2 = r4;
                                    }
                                    if (y != null) {
                                        if (fi7Var.I1 != null) {
                                            imageReceiver.c0(xz5.c(y2, I0), C2 ? "5_5_b" : "44_44", fi7Var.I1, null, fi7Var, 0);
                                        } else {
                                            imageReceiver.a0(xz5.c(y2, I0), C2 ? "5_5_b" : "44_44", xz5.c(y, I0), "b", null, fi7Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    TLRPC.MessageMedia messageMedia = fi7Var.k.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !fi7Var.p0.isEmpty()) {
                                        TLRPC.PhotoSize y3 = ok4.y(fi7Var.p0, 50, false, r4, false);
                                        TLRPC.PhotoSize y4 = ok4.y(fi7Var.p0, j38.q5, false, y3, false);
                                        if (!fi7Var.z0) {
                                            i4 = ((e) ob1Var2).currentAccount;
                                            if (!ix3.q(i4).d(fi7Var)) {
                                                BitmapDrawable bitmapDrawable2 = fi7Var.I1;
                                                if (bitmapDrawable2 != null) {
                                                    imageReceiver.c0(null, null, bitmapDrawable2, null, fi7Var, 0);
                                                } else {
                                                    imageReceiver.a0(null, null, xz5.f(y3, fi7Var.n0), "b", null, fi7Var, 0);
                                                }
                                            }
                                        }
                                        if (y4 == y3) {
                                            y3 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable3 = fi7Var.I1;
                                        TLObject tLObject = fi7Var.n0;
                                        if (bitmapDrawable3 != null) {
                                            xz5 f = xz5.f(y4, tLObject);
                                            String str = C2 ? "5_5_b" : "44_44";
                                            BitmapDrawable bitmapDrawable4 = fi7Var.I1;
                                            if (y4 != null) {
                                                bitmapDrawable = bitmapDrawable4;
                                                r19 = y4.size;
                                            } else {
                                                bitmapDrawable = bitmapDrawable4;
                                            }
                                            imageReceiver.Y(f, str, null, null, bitmapDrawable, r19, null, fi7Var, fi7.f6(fi7Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.Y(xz5.f(y4, tLObject), C2 ? "5_5_b" : "44_44", xz5.f(y3, fi7Var.n0), "b", null, y4 != null ? y4.size : 0L, null, fi7Var, fi7.f6(fi7Var.k) ? 2 : 1);
                                        }
                                    }
                                }
                                imageReceiver.p0(cn.M(22.0f));
                                lb1Var.r.put(keyAt, imageReceiver);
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
                lb1Var.d = YearMonth.of(i9, i14).lengthOfMonth();
                Calendar calendar = Calendar.getInstance();
                calendar.set(i9, i10, 0);
                lb1Var.e = (calendar.get(7) + 6) % 7;
                lb1Var.h = (int) (calendar.getTimeInMillis() / 1000);
                int i15 = lb1Var.d + lb1Var.e;
                lb1Var.f = ((int) (i15 / 7.0f)) + (i15 % 7 == 0 ? 0 : 1);
                calendar.set(i9, i14, 0);
                lb1Var.a.l(xo6.e0(calendar.getTimeInMillis() / 1000, true), false);
                ob1Var2.J0(lb1Var, false);
                lb1Var.c(ob1Var.T, ob1Var.U);
                lb1Var.b(1.0f);
                ob1Var.J0(lb1Var, false);
                break;
            case 3:
            case 4:
                break;
            case 5:
                aj7 aj7Var = (aj7) obj;
                ew ewVar = aj7Var.f;
                int i16 = aj7Var.a;
                hi7 hi7Var = aj7Var.r;
                if (hi7Var != null && vp9Var.f == 0) {
                    eg2 eg2Var = (eg2) vp9Var.a;
                    eg2Var.setInvalidateSpoilersParent(hi7Var.i);
                    eg2Var.O3(ewVar.getMeasuredWidth(), ewVar.getMeasuredHeight());
                    int i1 = eg2Var.getMessageObject() != null ? eg2Var.getMessageObject().i1() : 0;
                    if (i16 == 2) {
                        aj7Var.g0.d.b((fi7) aj7Var.r.f.get(i));
                    }
                    fi7 fi7Var2 = (fi7) aj7Var.r.f.get(i);
                    hi7 hi7Var2 = aj7Var.r;
                    eg2Var.L3(fi7Var2, (ai7) hi7Var2.d.get(((fi7) hi7Var2.f.get(i)).g1()), true, true, false);
                    if (i16 == 1) {
                        eg2Var.setDelegate(new o7g((byte) 22));
                    }
                    if (aj7Var.r.f.size() > 1) {
                        eg2Var.y3(i16 == 1, false);
                        boolean z5 = i1 == ((fi7) aj7Var.r.f.get(i)).i1();
                        hi7 hi7Var3 = aj7Var.r;
                        boolean z6 = hi7Var3.g.get(((fi7) hi7Var3.f.get(i)).i1(), false);
                        eg2Var.A3(z6, z6, z5);
                        break;
                    }
                }
                break;
            default:
                TextView textView2 = (TextView) vp9Var.a;
                cl8 cl8Var = (cl8) obj;
                textView2.setText((CharSequence) cl8Var.f.get(i));
                textView2.setTextColor(i == cl8Var.d ? cl8Var.I : cl8Var.H);
                break;
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                pt ptVar = new pt(context);
                Paint paint = new Paint(1);
                ptVar.a = paint;
                Paint paint2 = new Paint(1);
                ptVar.b = paint2;
                ptVar.setOrientation(1);
                ptVar.setWillNotDraw(false);
                ot otVar = new ot(context);
                ptVar.c = otVar;
                otVar.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
                ptVar.addView(otVar, mgf.r(58, 58, 1));
                TextView textView = new TextView(context);
                ptVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(l8c.v0(null, l8c.A6, false));
                ptVar.addView(textView, mgf.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, cn.M(0.5f)));
                paint2.setColor(-1);
                return new eo9(ptVar);
            case 1:
                ee0 ee0Var = (ee0) obj;
                return new eo9(new fe0(ee0Var.n3, ee0Var.getContext()));
            case 2:
                return new eo9(new lb1((ob1) obj, viewGroup.getContext()));
            case 3:
                return new eo9(((v92) obj).P);
            case 4:
                return new eo9(new wb((byte) 7, ((rb2) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                aj7 aj7Var = (aj7) obj;
                gj7 gj7Var = aj7Var.g0;
                yi7 yi7Var = new yi7(this, context2, gj7Var.x, aj7Var.N, gj7Var.J);
                yi7Var.setClipChildren(false);
                yi7Var.setClipToPadding(false);
                yi7Var.setDelegate(new zi7(this));
                return new eo9(yi7Var);
            default:
                vj6 vj6Var = new vj6(viewGroup.getContext(), null);
                vj6Var.setGravity(17);
                vj6Var.setTypeface(cn.o());
                vj6Var.setTextSize(1, 14.0f);
                vj6Var.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
                vj6Var.setEllipsize(TextUtils.TruncateAt.END);
                vj6Var.setSingleLine();
                vj6Var.setMaxLines(1);
                vj6Var.setLayoutParams(new hp9(-2, cn.M(28.0f)));
                anf.b(vj6Var, 0.075f, 1.4f);
                return new eo9(vj6Var);
        }
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        int i;
        int i2;
        switch (this.c) {
            case 5:
                aj7 aj7Var = (aj7) this.d;
                ui7 ui7Var = aj7Var.e;
                gj7 gj7Var = aj7Var.g0;
                if (aj7Var.r != null && (i = aj7Var.a) != 1) {
                    View view = vp9Var.a;
                    if (view instanceof eg2) {
                        eg2 eg2Var = (eg2) view;
                        if (i != 0) {
                            eg2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            ai7 c = aj7Var.c(eg2Var.getMessageObject());
                            eg2Var.setDrawSelectionBackground(c == null);
                            eg2Var.A3(true, c == null, false);
                            ji7 ji7Var = gj7Var.d;
                            if (!ji7Var.i && ji7Var.d != null && aj7Var.d(eg2Var)) {
                                fi7 messageObject = eg2Var.getMessageObject();
                                ji7 ji7Var2 = gj7Var.d;
                                nx1 nx1Var = ji7Var2.d;
                                if (nx1Var.m && messageObject != null && messageObject.z2 != null && ((i2 = ji7Var2.e) < 0 || ji7Var2.f <= i2)) {
                                    String str = nx1Var.i;
                                    int[] f = str == null ? null : x2a.f(messageObject, str, nx1Var.o);
                                    ji7 ji7Var3 = gj7Var.d;
                                    if (f != null) {
                                        ji7Var3.e = f[0];
                                        ji7Var3.f = f[1];
                                    } else {
                                        ji7Var3.e = 0;
                                        ji7Var3.f = Math.min(pq7.v1(gj7Var.x).r4.c2.f(), nx1.d(messageObject));
                                    }
                                }
                            }
                            ji7 ji7Var4 = gj7Var.d;
                            if (!ji7Var4.i && ji7Var4.d != null && ji7Var4.e >= 0 && aj7Var.d(eg2Var) && !ui7Var.w()) {
                                ji7 ji7Var5 = gj7Var.d;
                                ui7Var.Z(eg2Var, ji7Var5.e, ji7Var5.f);
                                if (aj7Var.f0) {
                                    aj7Var.P = D(eg2Var, gj7Var.d.e, false);
                                    aj7Var.Q = D(eg2Var, gj7Var.d.f, true);
                                    aj7Var.R = true;
                                    aj7Var.f0 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void E(vp9 vp9Var, int i) {
    }

    private final void F(vp9 vp9Var, int i) {
    }
}
