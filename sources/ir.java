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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ir extends bc9 {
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
        y77 y77Var;
        if (yc2Var != null) {
            fd2 fd2Var = yc2Var.vb;
            a87 messageObject = yc2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    yc2Var.V2(true);
                    zp9 zp9Var = messageObject.y2;
                    ArrayList arrayList2 = zp9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) zp9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((orb) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                return ((orb) arrayList2.get(size)).getY() + yc2Var.u0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.c1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (y77Var = yc2Var.m3) == null) {
                        yc2Var.V2(true);
                        int i2 = yc2Var.u0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        v = yc2Var.v1 ? mm9.v(10.0f, yc2Var.W1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        v = (int) yc2Var.t3;
                        charSequence = messageObject.z;
                        arrayList = y77Var.e;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            x77 x77Var = (x77) arrayList.get(i3);
                            StaticLayout staticLayout = x77Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = x77Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = v + ((int) (x77Var.r(arrayList, fd2Var) + x77Var.f + x77Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - x77Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + x77Var.r(arrayList, fd2Var) + v + x77Var.f;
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

    @Override // bc9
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
                c87 c87Var = ((w87) obj).r;
                if (c87Var == null) {
                    return 0;
                }
                return c87Var.f.size();
            default:
                return ((p88) obj).f.size();
        }
    }

    @Override // bc9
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

    @Override // bc9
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
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean[], wtb, ysb] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, java.lang.Object, org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r4v13 */
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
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
                mr mrVar = (mr) yc9Var.a;
                j56 j56Var = (j56) ((nr) obj).f3.get(i);
                int i5 = mr.h;
                lr lrVar = mrVar.c;
                int i6 = j56Var.b;
                int i7 = j56Var.d;
                lrVar.setImageResource(i6);
                TextView textView = mrVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!j56Var.e || bgc.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(ve6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(ve6.M0(i7, null)));
                    zn2 zn2Var = new zn2(R.drawable.msg_mini_premiumlock, 0);
                    zn2Var.n = 1;
                    zn2Var.c(gl.M(13.0f));
                    spannableString.setSpan(zn2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = gl.M(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                mrVar.b(txe.a(j56Var), false);
                int M = gl.M(18.0f);
                int i8 = ctb.i6;
                aub.R(lrVar, ctb.i0(M, M, M, M, 0, ctb.w0(r12, i8, false), -16777216), r12, aub.M(i8), r12);
                lrVar.setForeground(j56Var.c);
                break;
            case 1:
                ub0 ub0Var = (ub0) obj;
                yb0 yb0Var = ub0Var.k3;
                ArrayList arrayList = ub0Var.f3;
                vb0 vb0Var = (vb0) yc9Var.a;
                if (yc9Var.f != 0) {
                    vb0Var.d = true;
                    i2 = ((e) yb0Var).currentAccount;
                    boolean z3 = !bgc.h(i2).p();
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
                        if (!bgc.h(i3).p()) {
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
                u81 u81Var = (u81) yc9Var.a;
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
                            a87 a87Var = ((v81) sparseArray2.get(keyAt)).a;
                            if (a87Var != null) {
                                boolean t2 = a87Var.t2();
                                if (a87.K4(a87Var.k)) {
                                    TLRPC.Document F0 = a87Var.F0();
                                    TLRPC.PhotoSize x = vd4.x(F0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    TLRPC.PhotoSize x2 = vd4.x(F0.thumbs, nr7.q5, false, r4, false);
                                    if (x == x2) {
                                        x2 = r4;
                                    }
                                    if (x != null) {
                                        if (a87Var.I1 != null) {
                                            imageReceiver.d0(jq5.c(x2, F0), t2 ? "5_5_b" : "44_44", a87Var.I1, null, a87Var, 0);
                                        } else {
                                            imageReceiver.b0(jq5.c(x2, F0), t2 ? "5_5_b" : "44_44", jq5.c(x, F0), "b", null, a87Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    TLRPC.MessageMedia messageMedia = a87Var.k.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !a87Var.p0.isEmpty()) {
                                        TLRPC.PhotoSize x3 = vd4.x(a87Var.p0, 50, false, r4, false);
                                        TLRPC.PhotoSize x4 = vd4.x(a87Var.p0, nr7.q5, false, x3, false);
                                        if (!a87Var.z0) {
                                            i4 = ((e) x81Var2).currentAccount;
                                            if (!tr3.q(i4).d(a87Var)) {
                                                BitmapDrawable bitmapDrawable2 = a87Var.I1;
                                                if (bitmapDrawable2 != null) {
                                                    imageReceiver.d0(null, null, bitmapDrawable2, null, a87Var, 0);
                                                } else {
                                                    imageReceiver.b0(null, null, jq5.f(x3, a87Var.n0), "b", null, a87Var, 0);
                                                }
                                            }
                                        }
                                        if (x4 == x3) {
                                            x3 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable3 = a87Var.I1;
                                        TLObject tLObject = a87Var.n0;
                                        if (bitmapDrawable3 != null) {
                                            jq5 f = jq5.f(x4, tLObject);
                                            String str = t2 ? "5_5_b" : "44_44";
                                            BitmapDrawable bitmapDrawable4 = a87Var.I1;
                                            if (x4 != null) {
                                                bitmapDrawable = bitmapDrawable4;
                                                r19 = x4.size;
                                            } else {
                                                bitmapDrawable = bitmapDrawable4;
                                            }
                                            imageReceiver.Z(f, str, null, null, bitmapDrawable, r19, null, a87Var, a87.Q5(a87Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.Z(jq5.f(x4, tLObject), t2 ? "5_5_b" : "44_44", jq5.f(x3, a87Var.n0), "b", null, x4 != null ? x4.size : 0L, null, a87Var, a87.Q5(a87Var.k) ? 2 : 1);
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
                u81Var.a.l(ve6.e0(calendar.getTimeInMillis() / 1000, true), false);
                x81Var2.A0(u81Var, false);
                u81Var.c(x81Var.Q, x81Var.R);
                u81Var.b(1.0f);
                x81Var.A0(u81Var, false);
                break;
            case 3:
            case 4:
                break;
            case 5:
                w87 w87Var = (w87) obj;
                eu euVar = w87Var.f;
                int i16 = w87Var.a;
                c87 c87Var = w87Var.r;
                if (c87Var != null && yc9Var.f == 0) {
                    yc2 yc2Var = (yc2) yc9Var.a;
                    yc2Var.setInvalidateSpoilersParent(c87Var.i);
                    yc2Var.B3(euVar.getMeasuredWidth(), euVar.getMeasuredHeight());
                    int e1 = yc2Var.getMessageObject() != null ? yc2Var.getMessageObject().e1() : 0;
                    if (i16 == 2) {
                        w87Var.d0.d.b((a87) w87Var.r.f.get(i));
                    }
                    a87 a87Var2 = (a87) w87Var.r.f.get(i);
                    c87 c87Var2 = w87Var.r;
                    yc2Var.z3(a87Var2, (v77) c87Var2.d.get(((a87) c87Var2.f.get(i)).c1()), true, true, false, false);
                    if (i16 == 1) {
                        yc2Var.setDelegate(new tk2((byte) 22));
                    }
                    if (w87Var.r.f.size() > 1) {
                        yc2Var.m3(i16 == 1, false);
                        boolean z5 = e1 == ((a87) w87Var.r.f.get(i)).e1();
                        c87 c87Var3 = w87Var.r;
                        boolean z6 = c87Var3.g.get(((a87) c87Var3.f.get(i)).e1(), false);
                        yc2Var.o3(z6, z6, z5);
                        break;
                    }
                }
                break;
            default:
                TextView textView2 = (TextView) yc9Var.a;
                p88 p88Var = (p88) obj;
                textView2.setText((CharSequence) p88Var.f.get(i));
                textView2.setTextColor(i == p88Var.d ? p88Var.F : p88Var.E);
                break;
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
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
                mrVar.addView(lrVar, uxe.r(58, 58, 1));
                TextView textView = new TextView(context);
                mrVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(ctb.w0(null, ctb.G6, false));
                mrVar.addView(textView, uxe.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, gl.M(0.5f)));
                paint2.setColor(-1);
                return new db9(mrVar);
            case 1:
                ub0 ub0Var = (ub0) obj;
                return new db9(new vb0(ub0Var.k3, ub0Var.getContext()));
            case 2:
                return new db9(new u81((x81) obj, viewGroup.getContext()));
            case 3:
                return new db9(((c72) obj).M);
            case 4:
                return new db9(new sb((byte) 7, ((x82) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                w87 w87Var = (w87) obj;
                c97 c97Var = w87Var.d0;
                u87 u87Var = new u87(this, context2, c97Var.x, w87Var.K, c97Var.G);
                u87Var.setClipChildren(false);
                u87Var.setClipToPadding(false);
                u87Var.setDelegate(new v87(this));
                return new db9(u87Var);
            default:
                t96 t96Var = new t96(viewGroup.getContext(), null);
                t96Var.setGravity(17);
                t96Var.setTypeface(gl.o());
                t96Var.setTextSize(1, 14.0f);
                t96Var.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
                t96Var.setEllipsize(TextUtils.TruncateAt.END);
                t96Var.setSingleLine();
                t96Var.setMaxLines(1);
                t96Var.setLayoutParams(new kc9(-2, gl.M(28.0f)));
                f4f.b(t96Var, 0.075f, 1.4f);
                return new db9(t96Var);
        }
    }

    @Override // bc9
    public final void y(yc9 yc9Var) {
        int i;
        int i2;
        switch (this.c) {
            case 5:
                w87 w87Var = (w87) this.d;
                q87 q87Var = w87Var.e;
                c97 c97Var = w87Var.d0;
                if (w87Var.r != null && (i = w87Var.a) != 1) {
                    View view = yc9Var.a;
                    if (view instanceof yc2) {
                        yc2 yc2Var = (yc2) view;
                        if (i != 0) {
                            yc2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            v77 c = w87Var.c(yc2Var.getMessageObject());
                            yc2Var.setDrawSelectionBackground(c == null);
                            yc2Var.o3(true, c == null, false);
                            e87 e87Var = c97Var.d;
                            if (!e87Var.i && e87Var.d != null && w87Var.d(yc2Var)) {
                                a87 messageObject = yc2Var.getMessageObject();
                                e87 e87Var2 = c97Var.d;
                                dv1 dv1Var = e87Var2.d;
                                if (dv1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = e87Var2.e) < 0 || e87Var2.f <= i2)) {
                                    String str = dv1Var.i;
                                    int[] f = str == null ? null : dq9.f(messageObject, str, dv1Var.o);
                                    e87 e87Var3 = c97Var.d;
                                    if (f != null) {
                                        e87Var3.e = f[0];
                                        e87Var3.f = f[1];
                                    } else {
                                        e87Var3.e = 0;
                                        e87Var3.f = Math.min(fg7.s1(c97Var.x).l4.W1.f(), dv1.d(messageObject));
                                    }
                                }
                            }
                            e87 e87Var4 = c97Var.d;
                            if (!e87Var4.i && e87Var4.d != null && e87Var4.e >= 0 && w87Var.d(yc2Var) && !q87Var.w()) {
                                e87 e87Var5 = c97Var.d;
                                q87Var.Z(yc2Var, e87Var5.e, e87Var5.f);
                                if (w87Var.c0) {
                                    w87Var.M = D(yc2Var, c97Var.d.e, false);
                                    w87Var.N = D(yc2Var, c97Var.d.f, true);
                                    w87Var.O = true;
                                    w87Var.c0 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void E(yc9 yc9Var, int i) {
    }

    private final void F(yc9 yc9Var, int i) {
    }
}
