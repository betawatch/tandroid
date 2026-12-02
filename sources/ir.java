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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ir extends cc9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ir(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(yc2 yc2Var, int i, boolean z) {
        int v;
        ArrayList arrayList;
        CharSequence charSequence;
        float lineBottom;
        x77 x77Var;
        if (yc2Var != null) {
            fd2 fd2Var = yc2Var.vb;
            z77 messageObject = yc2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    yc2Var.V2(true);
                    bq9 bq9Var = messageObject.y2;
                    ArrayList arrayList2 = bq9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) bq9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((qrb) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                return ((qrb) arrayList2.get(size)).getY() + yc2Var.u0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.c1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (x77Var = yc2Var.m3) == null) {
                        yc2Var.V2(true);
                        int i2 = yc2Var.u0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        v = yc2Var.v1 ? nm9.v(10.0f, yc2Var.W1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        v = (int) yc2Var.t3;
                        charSequence = messageObject.z;
                        arrayList = x77Var.e;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            w77 w77Var = (w77) arrayList.get(i3);
                            StaticLayout staticLayout = w77Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = w77Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = v + ((int) (w77Var.r(arrayList, fd2Var) + w77Var.f + w77Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - w77Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + w77Var.r(arrayList, fd2Var) + v + w77Var.f;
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

    @Override // cc9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((nr) obj).f3.size();
            case 1:
                return ((ub0) obj).f3.size() + 1;
            case 2:
                return ((x81) obj).L;
            case 3:
            case 4:
                return 1;
            case 5:
                b87 b87Var = ((v87) obj).r;
                if (b87Var == null) {
                    return 0;
                }
                return b87Var.f.size();
            default:
                return ((q88) obj).f.size();
        }
    }

    @Override // cc9
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                if (i >= ((ub0) obj).f3.size()) {
                    return 1L;
                }
                return ((tb0) r3.get(i)).a;
            case 2:
                x81 x81Var = (x81) obj;
                return ((x81Var.J - (i / 12)) * 100) + (x81Var.K - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override // cc9
    public final int d(int i) {
        switch (this.c) {
            case 1:
                return i >= ((ub0) this.d).f3.size() ? 1 : 0;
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
    /* JADX WARN: Type inference failed for: r12v1, types: [atb, boolean[], ytb] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, java.lang.Object, org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r4v13 */
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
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
                mr mrVar = (mr) zc9Var.a;
                i56 i56Var = (i56) ((nr) obj).f3.get(i);
                int i5 = mr.h;
                lr lrVar = mrVar.c;
                int i6 = i56Var.b;
                int i7 = i56Var.d;
                lrVar.setImageResource(i6);
                TextView textView = mrVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!i56Var.e || dgc.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(ue6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(ue6.M0(i7, null)));
                    zn2 zn2Var = new zn2(R.drawable.msg_mini_premiumlock, 0);
                    zn2Var.n = 1;
                    zn2Var.c(gl.M(13.0f));
                    spannableString.setSpan(zn2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = gl.M(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                mrVar.b(uxe.a(i56Var), false);
                int M = gl.M(18.0f);
                int i8 = etb.i6;
                cub.R(lrVar, etb.i0(M, M, M, M, 0, etb.w0(r12, i8, false), -16777216), r12, cub.M(i8), r12);
                lrVar.setForeground(i56Var.c);
                break;
            case 1:
                ub0 ub0Var = (ub0) obj;
                yb0 yb0Var = ub0Var.k3;
                ArrayList arrayList = ub0Var.f3;
                vb0 vb0Var = (vb0) zc9Var.a;
                if (zc9Var.f != 0) {
                    vb0Var.d = true;
                    i2 = ((e) yb0Var).currentAccount;
                    boolean z3 = !dgc.h(i2).p();
                    if (vb0Var.w != z3) {
                        vb0Var.w = z3;
                        vb0Var.invalidate();
                    }
                    vb0Var.a = ub0Var.j3;
                    z = ub0Var.h3 == 1;
                    if (vb0Var.c != z) {
                        vb0Var.c = z;
                        vb0Var.invalidate();
                        break;
                    }
                } else {
                    vb0Var.d = false;
                    tb0 tb0Var = (tb0) arrayList.get(i);
                    if (tb0Var.b) {
                        i3 = ((e) yb0Var).currentAccount;
                        if (!dgc.h(i3).p()) {
                            z2 = true;
                            if (vb0Var.w != z2) {
                                vb0Var.w = z2;
                                vb0Var.invalidate();
                            }
                            vb0Var.a = tb0Var;
                            z = ub0Var.h3 == ((tb0) arrayList.get(i)).a;
                            if (vb0Var.c == z) {
                                vb0Var.c = z;
                                vb0Var.invalidate();
                                break;
                            }
                        }
                    }
                    z2 = false;
                    if (vb0Var.w != z2) {
                    }
                    vb0Var.a = tb0Var;
                    if (ub0Var.h3 == ((tb0) arrayList.get(i)).a) {
                    }
                    if (vb0Var.c == z) {
                    }
                }
                break;
            case 2:
                u81 u81Var = (u81) zc9Var.a;
                x81 x81Var = (x81) obj;
                int i9 = x81Var.J - (i / 12);
                int i10 = x81Var.K - (i % 12);
                if (i10 < 0) {
                    i10 += 12;
                    i9--;
                }
                int i11 = u81Var.b;
                SparseArray sparseArray2 = (SparseArray) x81Var.T.get((i9 * 100) + i10);
                x81 x81Var2 = u81Var.y;
                boolean z4 = (i9 == u81Var.b && i10 == u81Var.c) ? false : true;
                u81Var.b = i9;
                u81Var.c = i10;
                u81Var.n = sparseArray2;
                if (z4 && u81Var.r != null) {
                    for (int i12 = 0; i12 < u81Var.r.size(); i12++) {
                        ((ImageReceiver) u81Var.r.valueAt(i12)).K();
                        ((ImageReceiver) u81Var.r.valueAt(i12)).p0(null);
                    }
                    u81Var.r = null;
                }
                if (sparseArray2 != null) {
                    if (u81Var.r == null) {
                        u81Var.r = new SparseArray();
                    }
                    int i13 = 0;
                    while (i13 < sparseArray2.size()) {
                        int keyAt = sparseArray2.keyAt(i13);
                        if (u81Var.r.get(keyAt, r4) == null && ((v81) sparseArray2.get(keyAt)).g) {
                            ImageReceiver imageReceiver = new ImageReceiver(r4);
                            imageReceiver.p0(u81Var);
                            z77 z77Var = ((v81) sparseArray2.get(keyAt)).a;
                            if (z77Var != null) {
                                boolean t2 = z77Var.t2();
                                if (z77.K4(z77Var.k)) {
                                    TLRPC.Document F0 = z77Var.F0();
                                    TLRPC.PhotoSize x = ud4.x(F0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    TLRPC.PhotoSize x2 = ud4.x(F0.thumbs, or7.q5, false, r4, false);
                                    if (x == x2) {
                                        x2 = r4;
                                    }
                                    if (x != null) {
                                        if (z77Var.I1 != null) {
                                            imageReceiver.d0(iq5.c(x2, F0), t2 ? "5_5_b" : "44_44", z77Var.I1, null, z77Var, 0);
                                        } else {
                                            imageReceiver.b0(iq5.c(x2, F0), t2 ? "5_5_b" : "44_44", iq5.c(x, F0), "b", null, z77Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    TLRPC.MessageMedia messageMedia = z77Var.k.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !z77Var.p0.isEmpty()) {
                                        TLRPC.PhotoSize x3 = ud4.x(z77Var.p0, 50, false, r4, false);
                                        TLRPC.PhotoSize x4 = ud4.x(z77Var.p0, or7.q5, false, x3, false);
                                        if (!z77Var.z0) {
                                            i4 = ((e) x81Var2).currentAccount;
                                            if (!sr3.q(i4).d(z77Var)) {
                                                BitmapDrawable bitmapDrawable2 = z77Var.I1;
                                                if (bitmapDrawable2 != null) {
                                                    imageReceiver.d0(null, null, bitmapDrawable2, null, z77Var, 0);
                                                } else {
                                                    imageReceiver.b0(null, null, iq5.f(x3, z77Var.n0), "b", null, z77Var, 0);
                                                }
                                            }
                                        }
                                        if (x4 == x3) {
                                            x3 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable3 = z77Var.I1;
                                        TLObject tLObject = z77Var.n0;
                                        if (bitmapDrawable3 != null) {
                                            iq5 f = iq5.f(x4, tLObject);
                                            String str = t2 ? "5_5_b" : "44_44";
                                            BitmapDrawable bitmapDrawable4 = z77Var.I1;
                                            if (x4 != null) {
                                                bitmapDrawable = bitmapDrawable4;
                                                r19 = x4.size;
                                            } else {
                                                bitmapDrawable = bitmapDrawable4;
                                            }
                                            imageReceiver.Z(f, str, null, null, bitmapDrawable, r19, null, z77Var, z77.Q5(z77Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.Z(iq5.f(x4, tLObject), t2 ? "5_5_b" : "44_44", iq5.f(x3, z77Var.n0), "b", null, x4 != null ? x4.size : 0L, null, z77Var, z77.Q5(z77Var.k) ? 2 : 1);
                                        }
                                    }
                                }
                                imageReceiver.q0(gl.M(22.0f));
                                u81Var.r.put(keyAt, imageReceiver);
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
                u81Var.d = YearMonth.of(i9, i14).lengthOfMonth();
                Calendar calendar = Calendar.getInstance();
                calendar.set(i9, i10, 0);
                u81Var.e = (calendar.get(7) + 6) % 7;
                u81Var.h = (int) (calendar.getTimeInMillis() / 1000);
                int i15 = u81Var.d + u81Var.e;
                u81Var.f = ((int) (i15 / 7.0f)) + (i15 % 7 == 0 ? 0 : 1);
                calendar.set(i9, i14, 0);
                u81Var.a.l(ue6.e0(calendar.getTimeInMillis() / 1000, true), false);
                x81Var2.B0(u81Var, false);
                u81Var.c(x81Var.Q, x81Var.R);
                u81Var.b(1.0f);
                x81Var.B0(u81Var, false);
                break;
            case 3:
            case 4:
                break;
            case 5:
                v87 v87Var = (v87) obj;
                eu euVar = v87Var.f;
                int i16 = v87Var.a;
                b87 b87Var = v87Var.r;
                if (b87Var != null && zc9Var.f == 0) {
                    yc2 yc2Var = (yc2) zc9Var.a;
                    yc2Var.setInvalidateSpoilersParent(b87Var.i);
                    yc2Var.B3(euVar.getMeasuredWidth(), euVar.getMeasuredHeight());
                    int e1 = yc2Var.getMessageObject() != null ? yc2Var.getMessageObject().e1() : 0;
                    if (i16 == 2) {
                        v87Var.d0.d.b((z77) v87Var.r.f.get(i));
                    }
                    z77 z77Var2 = (z77) v87Var.r.f.get(i);
                    b87 b87Var2 = v87Var.r;
                    yc2Var.z3(z77Var2, (u77) b87Var2.d.get(((z77) b87Var2.f.get(i)).c1()), true, true, false, false);
                    if (i16 == 1) {
                        yc2Var.setDelegate(new tk2((byte) 22));
                    }
                    if (v87Var.r.f.size() > 1) {
                        yc2Var.m3(i16 == 1, false);
                        boolean z5 = e1 == ((z77) v87Var.r.f.get(i)).e1();
                        b87 b87Var3 = v87Var.r;
                        boolean z6 = b87Var3.g.get(((z77) b87Var3.f.get(i)).e1(), false);
                        yc2Var.o3(z6, z6, z5);
                        break;
                    }
                }
                break;
            default:
                TextView textView2 = (TextView) zc9Var.a;
                q88 q88Var = (q88) obj;
                textView2.setText((CharSequence) q88Var.f.get(i));
                textView2.setTextColor(i == q88Var.d ? q88Var.F : q88Var.E);
                break;
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                mr mrVar = new mr(context);
                Paint paint = new Paint(1);
                mrVar.a = paint;
                Paint paint2 = new Paint(1);
                mrVar.b = paint2;
                mrVar.setOrientation(1);
                mrVar.setWillNotDraw(false);
                lr lrVar = new lr(context);
                mrVar.c = lrVar;
                lrVar.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
                mrVar.addView(lrVar, vxe.r(58, 58, 1));
                TextView textView = new TextView(context);
                mrVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(etb.w0(null, etb.G6, false));
                mrVar.addView(textView, vxe.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, gl.M(0.5f)));
                paint2.setColor(-1);
                return new eb9(mrVar);
            case 1:
                ub0 ub0Var = (ub0) obj;
                return new eb9(new vb0(ub0Var.k3, ub0Var.getContext()));
            case 2:
                return new eb9(new u81((x81) obj, viewGroup.getContext()));
            case 3:
                return new eb9(((c72) obj).M);
            case 4:
                return new eb9(new sb((byte) 7, ((x82) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                v87 v87Var = (v87) obj;
                b97 b97Var = v87Var.d0;
                t87 t87Var = new t87(this, context2, b97Var.x, v87Var.K, b97Var.G);
                t87Var.setClipChildren(false);
                t87Var.setClipToPadding(false);
                t87Var.setDelegate(new u87(this));
                return new eb9(t87Var);
            default:
                t96 t96Var = new t96(viewGroup.getContext(), null);
                t96Var.setGravity(17);
                t96Var.setTypeface(gl.o());
                t96Var.setTextSize(1, 14.0f);
                t96Var.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
                t96Var.setEllipsize(TextUtils.TruncateAt.END);
                t96Var.setSingleLine();
                t96Var.setMaxLines(1);
                t96Var.setLayoutParams(new lc9(-2, gl.M(28.0f)));
                g4f.b(t96Var, 0.075f, 1.4f);
                return new eb9(t96Var);
        }
    }

    @Override // cc9
    public final void y(zc9 zc9Var) {
        int i;
        int i2;
        switch (this.c) {
            case 5:
                v87 v87Var = (v87) this.d;
                p87 p87Var = v87Var.e;
                b97 b97Var = v87Var.d0;
                if (v87Var.r != null && (i = v87Var.a) != 1) {
                    View view = zc9Var.a;
                    if (view instanceof yc2) {
                        yc2 yc2Var = (yc2) view;
                        if (i != 0) {
                            yc2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            u77 c = v87Var.c(yc2Var.getMessageObject());
                            yc2Var.setDrawSelectionBackground(c == null);
                            yc2Var.o3(true, c == null, false);
                            d87 d87Var = b97Var.d;
                            if (!d87Var.i && d87Var.d != null && v87Var.d(yc2Var)) {
                                z77 messageObject = yc2Var.getMessageObject();
                                d87 d87Var2 = b97Var.d;
                                dv1 dv1Var = d87Var2.d;
                                if (dv1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = d87Var2.e) < 0 || d87Var2.f <= i2)) {
                                    String str = dv1Var.i;
                                    int[] f = str == null ? null : fq9.f(messageObject, str, dv1Var.o);
                                    d87 d87Var3 = b97Var.d;
                                    if (f != null) {
                                        d87Var3.e = f[0];
                                        d87Var3.f = f[1];
                                    } else {
                                        d87Var3.e = 0;
                                        d87Var3.f = Math.min(fg7.s1(b97Var.x).l4.W1.f(), dv1.d(messageObject));
                                    }
                                }
                            }
                            d87 d87Var4 = b97Var.d;
                            if (!d87Var4.i && d87Var4.d != null && d87Var4.e >= 0 && v87Var.d(yc2Var) && !p87Var.w()) {
                                d87 d87Var5 = b97Var.d;
                                p87Var.Z(yc2Var, d87Var5.e, d87Var5.f);
                                if (v87Var.c0) {
                                    v87Var.M = D(yc2Var, b97Var.d.e, false);
                                    v87Var.N = D(yc2Var, b97Var.d.f, true);
                                    v87Var.O = true;
                                    v87Var.c0 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void E(zc9 zc9Var, int i) {
    }

    private final void F(zc9 zc9Var, int i) {
    }
}
