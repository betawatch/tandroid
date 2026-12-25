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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lt extends zn9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lt(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(dg2 dg2Var, int i, boolean z) {
        int v;
        ArrayList arrayList;
        CharSequence charSequence;
        float lineBottom;
        oh7 oh7Var;
        if (dg2Var != null) {
            kg2 kg2Var = dg2Var.Hb;
            qh7 messageObject = dg2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.z2 != null) {
                    dg2Var.g3(true);
                    s1a s1aVar = messageObject.z2;
                    ArrayList arrayList2 = s1aVar.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) s1aVar.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((p5c) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                return ((p5c) arrayList2.get(size)).getY() + dg2Var.x0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.g1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (oh7Var = dg2Var.s3) == null) {
                        dg2Var.g3(true);
                        int i2 = dg2Var.x0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.C2;
                        v = dg2Var.y1 ? hd9.v(10.0f, dg2Var.Z1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        v = (int) dg2Var.z3;
                        charSequence = messageObject.z;
                        arrayList = oh7Var.f;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            nh7 nh7Var = (nh7) arrayList.get(i3);
                            StaticLayout staticLayout = nh7Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = nh7Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = v + ((int) (nh7Var.r(arrayList, kg2Var) + nh7Var.f + nh7Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - nh7Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + nh7Var.r(arrayList, kg2Var) + v + nh7Var.f;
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

    @Override // zn9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((qt) obj).i3.size();
            case 1:
                return ((ee0) obj).i3.size() + 1;
            case 2:
                return ((mb1) obj).O;
            case 3:
            case 4:
                return 1;
            case 5:
                sh7 sh7Var = ((mi7) obj).r;
                if (sh7Var == null) {
                    return 0;
                }
                return sh7Var.f.size();
            default:
                return ((bk8) obj).f.size();
        }
    }

    @Override // zn9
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
                mb1 mb1Var = (mb1) obj;
                return ((mb1Var.M - (i / 12)) * 100) + (mb1Var.N - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override // zn9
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
    /* JADX WARN: Type inference failed for: r12v1, types: [b8c, boolean[], z6c] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, java.lang.Object, org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r4v13 */
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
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
                pt ptVar = (pt) vo9Var.a;
                if6 if6Var = (if6) ((qt) obj).i3.get(i);
                int i5 = pt.h;
                ot otVar = ptVar.c;
                int i6 = if6Var.b;
                int i7 = if6Var.d;
                otVar.setImageResource(i6);
                TextView textView = ptVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!if6Var.e || yuc.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(uo6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(uo6.M0(i7, null)));
                    nr2 nr2Var = new nr2(R.drawable.msg_mini_premiumlock, 0);
                    nr2Var.n = 1;
                    nr2Var.c(cn.M(13.0f));
                    spannableString.setSpan(nr2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = cn.M(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                ptVar.b(dff.a(if6Var), false);
                int M = cn.M(18.0f);
                int i8 = d7c.c6;
                f8c.R(otVar, d7c.h0(M, M, M, M, 0, d7c.v0(r12, i8, false), -16777216), r12, f8c.M(i8), r12);
                otVar.setForeground(if6Var.c);
                break;
            case 1:
                ee0 ee0Var = (ee0) obj;
                ie0 ie0Var = ee0Var.n3;
                ArrayList arrayList = ee0Var.i3;
                fe0 fe0Var = (fe0) vo9Var.a;
                if (vo9Var.f != 0) {
                    fe0Var.d = true;
                    i2 = ((e) ie0Var).currentAccount;
                    boolean z3 = !yuc.h(i2).p();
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
                        if (!yuc.h(i3).p()) {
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
                jb1 jb1Var = (jb1) vo9Var.a;
                mb1 mb1Var = (mb1) obj;
                int i9 = mb1Var.M - (i / 12);
                int i10 = mb1Var.N - (i % 12);
                if (i10 < 0) {
                    i10 += 12;
                    i9--;
                }
                int i11 = jb1Var.b;
                SparseArray sparseArray2 = (SparseArray) mb1Var.W.get((i9 * 100) + i10);
                mb1 mb1Var2 = jb1Var.y;
                boolean z4 = (i9 == jb1Var.b && i10 == jb1Var.c) ? false : true;
                jb1Var.b = i9;
                jb1Var.c = i10;
                jb1Var.n = sparseArray2;
                if (z4 && jb1Var.r != null) {
                    for (int i12 = 0; i12 < jb1Var.r.size(); i12++) {
                        ((ImageReceiver) jb1Var.r.valueAt(i12)).J();
                        ((ImageReceiver) jb1Var.r.valueAt(i12)).o0(null);
                    }
                    jb1Var.r = null;
                }
                if (sparseArray2 != null) {
                    if (jb1Var.r == null) {
                        jb1Var.r = new SparseArray();
                    }
                    int i13 = 0;
                    while (i13 < sparseArray2.size()) {
                        int keyAt = sparseArray2.keyAt(i13);
                        if (jb1Var.r.get(keyAt, r4) == null && ((kb1) sparseArray2.get(keyAt)).g) {
                            ImageReceiver imageReceiver = new ImageReceiver(r4);
                            imageReceiver.o0(jb1Var);
                            qh7 qh7Var = ((kb1) sparseArray2.get(keyAt)).a;
                            if (qh7Var != null) {
                                boolean C2 = qh7Var.C2();
                                if (qh7.X4(qh7Var.k)) {
                                    TLRPC.Document I0 = qh7Var.I0();
                                    TLRPC.PhotoSize y = mk4.y(I0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    TLRPC.PhotoSize y2 = mk4.y(I0.thumbs, v28.q5, false, r4, false);
                                    if (y == y2) {
                                        y2 = r4;
                                    }
                                    if (y != null) {
                                        if (qh7Var.I1 != null) {
                                            imageReceiver.c0(tz5.c(y2, I0), C2 ? "5_5_b" : "44_44", qh7Var.I1, null, qh7Var, 0);
                                        } else {
                                            imageReceiver.a0(tz5.c(y2, I0), C2 ? "5_5_b" : "44_44", tz5.c(y, I0), "b", null, qh7Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    TLRPC.MessageMedia messageMedia = qh7Var.k.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !qh7Var.p0.isEmpty()) {
                                        TLRPC.PhotoSize y3 = mk4.y(qh7Var.p0, 50, false, r4, false);
                                        TLRPC.PhotoSize y4 = mk4.y(qh7Var.p0, v28.q5, false, y3, false);
                                        if (!qh7Var.z0) {
                                            i4 = ((e) mb1Var2).currentAccount;
                                            if (!gx3.q(i4).d(qh7Var)) {
                                                BitmapDrawable bitmapDrawable2 = qh7Var.I1;
                                                if (bitmapDrawable2 != null) {
                                                    imageReceiver.c0(null, null, bitmapDrawable2, null, qh7Var, 0);
                                                } else {
                                                    imageReceiver.a0(null, null, tz5.f(y3, qh7Var.n0), "b", null, qh7Var, 0);
                                                }
                                            }
                                        }
                                        if (y4 == y3) {
                                            y3 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable3 = qh7Var.I1;
                                        TLObject tLObject = qh7Var.n0;
                                        if (bitmapDrawable3 != null) {
                                            tz5 f = tz5.f(y4, tLObject);
                                            String str = C2 ? "5_5_b" : "44_44";
                                            BitmapDrawable bitmapDrawable4 = qh7Var.I1;
                                            if (y4 != null) {
                                                bitmapDrawable = bitmapDrawable4;
                                                r19 = y4.size;
                                            } else {
                                                bitmapDrawable = bitmapDrawable4;
                                            }
                                            imageReceiver.Y(f, str, null, null, bitmapDrawable, r19, null, qh7Var, qh7.f6(qh7Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.Y(tz5.f(y4, tLObject), C2 ? "5_5_b" : "44_44", tz5.f(y3, qh7Var.n0), "b", null, y4 != null ? y4.size : 0L, null, qh7Var, qh7.f6(qh7Var.k) ? 2 : 1);
                                        }
                                    }
                                }
                                imageReceiver.p0(cn.M(22.0f));
                                jb1Var.r.put(keyAt, imageReceiver);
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
                jb1Var.d = YearMonth.of(i9, i14).lengthOfMonth();
                Calendar calendar = Calendar.getInstance();
                calendar.set(i9, i10, 0);
                jb1Var.e = (calendar.get(7) + 6) % 7;
                jb1Var.h = (int) (calendar.getTimeInMillis() / 1000);
                int i15 = jb1Var.d + jb1Var.e;
                jb1Var.f = ((int) (i15 / 7.0f)) + (i15 % 7 == 0 ? 0 : 1);
                calendar.set(i9, i14, 0);
                jb1Var.a.l(uo6.e0(calendar.getTimeInMillis() / 1000, true), false);
                mb1Var2.J0(jb1Var, false);
                jb1Var.c(mb1Var.T, mb1Var.U);
                jb1Var.b(1.0f);
                mb1Var.J0(jb1Var, false);
                break;
            case 3:
            case 4:
                break;
            case 5:
                mi7 mi7Var = (mi7) obj;
                ew ewVar = mi7Var.f;
                int i16 = mi7Var.a;
                sh7 sh7Var = mi7Var.r;
                if (sh7Var != null && vo9Var.f == 0) {
                    dg2 dg2Var = (dg2) vo9Var.a;
                    dg2Var.setInvalidateSpoilersParent(sh7Var.i);
                    dg2Var.O3(ewVar.getMeasuredWidth(), ewVar.getMeasuredHeight());
                    int i1 = dg2Var.getMessageObject() != null ? dg2Var.getMessageObject().i1() : 0;
                    if (i16 == 2) {
                        mi7Var.g0.d.b((qh7) mi7Var.r.f.get(i));
                    }
                    qh7 qh7Var2 = (qh7) mi7Var.r.f.get(i);
                    sh7 sh7Var2 = mi7Var.r;
                    dg2Var.L3(qh7Var2, (lh7) sh7Var2.d.get(((qh7) sh7Var2.f.get(i)).g1()), true, true, false);
                    if (i16 == 1) {
                        dg2Var.setDelegate(new f6g((byte) 22));
                    }
                    if (mi7Var.r.f.size() > 1) {
                        dg2Var.y3(i16 == 1, false);
                        boolean z5 = i1 == ((qh7) mi7Var.r.f.get(i)).i1();
                        sh7 sh7Var3 = mi7Var.r;
                        boolean z6 = sh7Var3.g.get(((qh7) sh7Var3.f.get(i)).i1(), false);
                        dg2Var.A3(z6, z6, z5);
                        break;
                    }
                }
                break;
            default:
                TextView textView2 = (TextView) vo9Var.a;
                bk8 bk8Var = (bk8) obj;
                textView2.setText((CharSequence) bk8Var.f.get(i));
                textView2.setTextColor(i == bk8Var.d ? bk8Var.I : bk8Var.H);
                break;
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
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
                ptVar.addView(otVar, eff.r(58, 58, 1));
                TextView textView = new TextView(context);
                ptVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(d7c.v0(null, d7c.A6, false));
                ptVar.addView(textView, eff.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, cn.M(0.5f)));
                paint2.setColor(-1);
                return new en9(ptVar);
            case 1:
                ee0 ee0Var = (ee0) obj;
                return new en9(new fe0(ee0Var.n3, ee0Var.getContext()));
            case 2:
                return new en9(new jb1((mb1) obj, viewGroup.getContext()));
            case 3:
                return new en9(((t92) obj).P);
            case 4:
                return new en9(new wb((byte) 7, ((pb2) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                mi7 mi7Var = (mi7) obj;
                si7 si7Var = mi7Var.g0;
                ki7 ki7Var = new ki7(this, context2, si7Var.x, mi7Var.N, si7Var.J);
                ki7Var.setClipChildren(false);
                ki7Var.setClipToPadding(false);
                ki7Var.setDelegate(new li7(this));
                return new en9(ki7Var);
            default:
                tj6 tj6Var = new tj6(viewGroup.getContext(), null);
                tj6Var.setGravity(17);
                tj6Var.setTypeface(cn.o());
                tj6Var.setTextSize(1, 14.0f);
                tj6Var.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
                tj6Var.setEllipsize(TextUtils.TruncateAt.END);
                tj6Var.setSingleLine();
                tj6Var.setMaxLines(1);
                tj6Var.setLayoutParams(new ho9(-2, cn.M(28.0f)));
                slf.b(tj6Var, 0.075f, 1.4f);
                return new en9(tj6Var);
        }
    }

    @Override // zn9
    public final void y(vo9 vo9Var) {
        int i;
        int i2;
        switch (this.c) {
            case 5:
                mi7 mi7Var = (mi7) this.d;
                gi7 gi7Var = mi7Var.e;
                si7 si7Var = mi7Var.g0;
                if (mi7Var.r != null && (i = mi7Var.a) != 1) {
                    View view = vo9Var.a;
                    if (view instanceof dg2) {
                        dg2 dg2Var = (dg2) view;
                        if (i != 0) {
                            dg2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            lh7 c = mi7Var.c(dg2Var.getMessageObject());
                            dg2Var.setDrawSelectionBackground(c == null);
                            dg2Var.A3(true, c == null, false);
                            uh7 uh7Var = si7Var.d;
                            if (!uh7Var.i && uh7Var.d != null && mi7Var.d(dg2Var)) {
                                qh7 messageObject = dg2Var.getMessageObject();
                                uh7 uh7Var2 = si7Var.d;
                                lx1 lx1Var = uh7Var2.d;
                                if (lx1Var.m && messageObject != null && messageObject.z2 != null && ((i2 = uh7Var2.e) < 0 || uh7Var2.f <= i2)) {
                                    String str = lx1Var.i;
                                    int[] f = str == null ? null : w1a.f(messageObject, str, lx1Var.o);
                                    uh7 uh7Var3 = si7Var.d;
                                    if (f != null) {
                                        uh7Var3.e = f[0];
                                        uh7Var3.f = f[1];
                                    } else {
                                        uh7Var3.e = 0;
                                        uh7Var3.f = Math.min(cq7.w1(si7Var.x).r4.c2.f(), lx1.d(messageObject));
                                    }
                                }
                            }
                            uh7 uh7Var4 = si7Var.d;
                            if (!uh7Var4.i && uh7Var4.d != null && uh7Var4.e >= 0 && mi7Var.d(dg2Var) && !gi7Var.w()) {
                                uh7 uh7Var5 = si7Var.d;
                                gi7Var.Z(dg2Var, uh7Var5.e, uh7Var5.f);
                                if (mi7Var.f0) {
                                    mi7Var.P = D(dg2Var, si7Var.d.e, false);
                                    mi7Var.Q = D(dg2Var, si7Var.d.f, true);
                                    mi7Var.R = true;
                                    mi7Var.f0 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void E(vo9 vo9Var, int i) {
    }

    private final void F(vo9 vo9Var, int i) {
    }
}
