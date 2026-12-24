// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ib2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b0a b;

    public /* synthetic */ ib2(b0a b0aVar, byte b) {
        this.a = b;
        this.b = b0aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (w3a.k(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        b0a b0aVar = this.b;
        switch (b) {
            case 0:
                b0aVar.G2();
                break;
            case 1:
                b0aVar.x3();
                break;
            case 2:
                if (b0aVar.I3 != null && !b0aVar.y3.w()) {
                    if (b0aVar.e5(b0aVar.I3, b0aVar.G3, b0aVar.H3)) {
                        b0aVar.L3 = true;
                        break;
                    } else {
                        int left = (int) ((b0aVar.G3 - b0aVar.I3.getLeft()) - b0aVar.getLeft());
                        int top = (int) ((b0aVar.H3 - b0aVar.I3.getTop()) - b0aVar.getTop());
                        View view = b0aVar.I3;
                        if (view instanceof sw9) {
                            sw9 sw9Var = (sw9) view;
                            sw9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!sw9.h(sw9Var.x, f, f2) && !sw9.h(sw9Var.y, f, f2)) {
                                ArrayList arrayList = sw9Var.H;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (sw9.h((pw9) obj, f, f2)) {
                                    }
                                }
                            }
                            b0aVar.L3 = true;
                            break;
                        }
                        View view2 = b0aVar.I3;
                        if (view2 instanceof j3a) {
                            j3a j3aVar = (j3a) view2;
                            if (b0aVar.n3(j3aVar, left, top)) {
                                try {
                                    j3aVar.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                b0aVar.L3 = true;
                                break;
                            } else {
                                TL_iv.pageTableCell o = j3aVar.o(left, top);
                                if (o != null) {
                                    g76 g76Var = b0aVar.u4;
                                    if (g76Var != null) {
                                        b0aVar.u4 = null;
                                        g76Var.v();
                                    }
                                    b0aVar.j2(j3aVar);
                                    b0aVar.I0();
                                    b0aVar.requestDisallowInterceptTouchEvent(true);
                                    b0aVar.M3 = true;
                                    b0aVar.O3 = o;
                                    b0aVar.P3 = o;
                                    j3aVar.y(o, o);
                                    try {
                                        j3aVar.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    b0aVar.L3 = true;
                                    break;
                                } else {
                                    b0aVar.U4(b0aVar.I3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof w3a) {
                            w3a w3aVar = (w3a) view2;
                            px9 px9Var = w3aVar.h;
                            px9 px9Var2 = w3aVar.f;
                            LinearLayout linearLayout = w3aVar.b;
                            if (!w3a.k(px9Var2, px9Var2.getLeft() + linearLayout.getLeft(), px9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (px9Var.getVisibility() == 0) {
                                    break;
                                }
                                b0aVar.U4(b0aVar.I3);
                                break;
                            }
                            b0aVar.L3 = true;
                            break;
                        } else {
                            if (view2 instanceof dx9) {
                                px9 px9Var3 = ((dx9) view2).d;
                                if (px9Var3.length() == 0 && left >= px9Var3.getLeft()) {
                                    if (left <= px9Var3.getWidth() + px9Var3.getLeft() && top >= px9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            b0aVar.U4(b0aVar.I3);
                        }
                    }
                }
                break;
            case 3:
                pz9 pz9Var = b0aVar.y3;
                if (pz9Var != null && pz9Var.w()) {
                    for (int i2 = 0; i2 < b0aVar.getChildCount(); i2++) {
                        View childAt = b0aVar.getChildAt(i2);
                        if ((childAt instanceof w3a) || (childAt instanceof j3a) || (childAt instanceof ww9) || (childAt instanceof dx9)) {
                            childAt.invalidate();
                        }
                    }
                    pz9Var.v();
                    break;
                }
                break;
            case 4:
                b0aVar.s3(true);
                break;
            default:
                b0aVar.e3();
                break;
        }
    }
}
