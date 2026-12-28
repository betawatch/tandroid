// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mq9 b;

    public /* synthetic */ b92(mq9 mq9Var, byte b) {
        this.a = b;
        this.b = mq9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (hu9.k(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        mq9 mq9Var = this.b;
        switch (b) {
            case 0:
                mq9Var.H2();
                break;
            case 1:
                mq9Var.y3();
                break;
            case 2:
                if (mq9Var.I3 != null && !mq9Var.y3.w()) {
                    if (mq9Var.f5(mq9Var.I3, mq9Var.G3, mq9Var.H3)) {
                        mq9Var.L3 = true;
                        break;
                    } else {
                        int left = (int) ((mq9Var.G3 - mq9Var.I3.getLeft()) - mq9Var.getLeft());
                        int top = (int) ((mq9Var.H3 - mq9Var.I3.getTop()) - mq9Var.getTop());
                        View view = mq9Var.I3;
                        if (view instanceof gn9) {
                            gn9 gn9Var = (gn9) view;
                            gn9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!gn9.g(gn9Var.x, f, f2) && !gn9.g(gn9Var.y, f, f2)) {
                                ArrayList arrayList = gn9Var.H;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (gn9.g((dn9) obj, f, f2)) {
                                    }
                                }
                            }
                            mq9Var.L3 = true;
                            break;
                        }
                        View view2 = mq9Var.I3;
                        if (view2 instanceof ut9) {
                            ut9 ut9Var = (ut9) view2;
                            if (mq9Var.o3(ut9Var, left, top)) {
                                try {
                                    ut9Var.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                mq9Var.L3 = true;
                                break;
                            } else {
                                qhc o = ut9Var.o(left, top);
                                if (o != null) {
                                    g16 g16Var = mq9Var.u4;
                                    if (g16Var != null) {
                                        mq9Var.u4 = null;
                                        g16Var.v();
                                    }
                                    mq9Var.k2(ut9Var);
                                    mq9Var.I0();
                                    mq9Var.requestDisallowInterceptTouchEvent(true);
                                    mq9Var.M3 = true;
                                    mq9Var.O3 = o;
                                    mq9Var.P3 = o;
                                    ut9Var.y(o, o);
                                    try {
                                        ut9Var.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    mq9Var.L3 = true;
                                    break;
                                } else {
                                    mq9Var.V4(mq9Var.I3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof hu9) {
                            hu9 hu9Var = (hu9) view2;
                            do9 do9Var = hu9Var.h;
                            do9 do9Var2 = hu9Var.f;
                            LinearLayout linearLayout = hu9Var.b;
                            if (!hu9.k(do9Var2, do9Var2.getLeft() + linearLayout.getLeft(), do9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (do9Var.getVisibility() == 0) {
                                    break;
                                }
                                mq9Var.V4(mq9Var.I3);
                                break;
                            }
                            mq9Var.L3 = true;
                            break;
                        } else {
                            if (view2 instanceof rn9) {
                                do9 do9Var3 = ((rn9) view2).d;
                                if (do9Var3.length() == 0 && left >= do9Var3.getLeft()) {
                                    if (left <= do9Var3.getWidth() + do9Var3.getLeft() && top >= do9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            mq9Var.V4(mq9Var.I3);
                        }
                    }
                }
                break;
            case 3:
                aq9 aq9Var = mq9Var.y3;
                if (aq9Var != null && aq9Var.w()) {
                    for (int i2 = 0; i2 < mq9Var.getChildCount(); i2++) {
                        View childAt = mq9Var.getChildAt(i2);
                        if ((childAt instanceof hu9) || (childAt instanceof ut9) || (childAt instanceof kn9) || (childAt instanceof rn9)) {
                            childAt.invalidate();
                        }
                    }
                    aq9Var.v();
                    break;
                }
                break;
            case 4:
                mq9Var.t3(true);
                break;
            default:
                mq9Var.f3();
                break;
        }
    }
}
