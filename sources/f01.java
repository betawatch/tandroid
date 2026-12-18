// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class f01 extends l4b {
    public final /* synthetic */ byte a0;
    public boolean b0;
    public final /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f01(k01 k01Var, Context context, boolean z, boolean z2) {
        super(context, null);
        this.a0 = (byte) 0;
        this.c0 = k01Var;
        this.b0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a0) {
            case 0:
                k01 k01Var = (k01) this.c0;
                k01Var.M0(canvas, this);
                super.dispatchDraw(canvas);
                k01Var.L0(canvas, this);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a0) {
            case 0:
                k01 k01Var = (k01) this.c0;
                if (motionEvent.getAction() == 0 && motionEvent.getY() < k01Var.t0.getBounds().top) {
                    k01Var.dismiss();
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a0) {
            case 0:
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x014d  */
    @Override // l4b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int measuredHeight;
        int measuredHeight2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        kk1 kk1Var;
        int measuredHeight3;
        int measuredHeight4;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        yz3 yz3Var;
        int measuredHeight5;
        int measuredHeight6;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        kk1 kk1Var2;
        int measuredHeight7;
        int measuredHeight8;
        int i29;
        int i30;
        int i31;
        i84 i84Var;
        int measuredHeight9;
        int measuredHeight10;
        byte b = this.a0;
        int i32 = 5;
        int i33 = -1;
        int i34 = 8;
        Object obj = this.c0;
        int i35 = 0;
        int i36 = 1;
        switch (b) {
            case 0:
                k01 k01Var = (k01) obj;
                if (k01Var.J1 != null) {
                    int childCount = getChildCount();
                    int J = J();
                    int paddingBottom = getPaddingBottom();
                    if (!k01Var.d && k01Var.J1 != null && J <= cm.M(20.0f) && !cm.E && !cm.R1()) {
                        paddingBottom += k01Var.J1.getEmojiPadding();
                    }
                    setBottomClip(paddingBottom);
                    while (i35 < childCount) {
                        View childAt = getChildAt(i35);
                        if (childAt.getVisibility() != 8) {
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                            int measuredWidth = childAt.getMeasuredWidth();
                            int measuredHeight11 = childAt.getMeasuredHeight();
                            int i37 = layoutParams.gravity;
                            if (i37 == -1) {
                                i37 = 51;
                            }
                            int i38 = i37 & v18.w1;
                            int i39 = i37 & 7;
                            if (i39 == 1) {
                                i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                                i6 = layoutParams.rightMargin;
                            } else if (i39 != 5) {
                                i7 = getPaddingLeft() + layoutParams.leftMargin;
                                if (i38 == 16) {
                                    if (i38 == 48) {
                                        i10 = layoutParams.topMargin + getPaddingTop();
                                    } else if (i38 != 80) {
                                        i10 = layoutParams.topMargin;
                                    } else {
                                        i8 = ((i4 - paddingBottom) - i2) - measuredHeight11;
                                        i9 = layoutParams.bottomMargin;
                                    }
                                    if (childAt instanceof i84) {
                                        if (cm.R1()) {
                                            measuredHeight = getMeasuredHeight();
                                            measuredHeight2 = childAt.getMeasuredHeight();
                                        } else {
                                            measuredHeight = getMeasuredHeight() + J;
                                            measuredHeight2 = childAt.getMeasuredHeight();
                                        }
                                        i10 = measuredHeight - measuredHeight2;
                                    }
                                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight11 + i10);
                                } else {
                                    i8 = ((((i4 - paddingBottom) - i2) - measuredHeight11) / 2) + layoutParams.topMargin;
                                    i9 = layoutParams.bottomMargin;
                                }
                                i10 = i8 - i9;
                                if (childAt instanceof i84) {
                                }
                                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight11 + i10);
                            } else {
                                i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                                i6 = k01Var.v0;
                            }
                            i7 = i5 - i6;
                            if (i38 == 16) {
                            }
                            i10 = i8 - i9;
                            if (childAt instanceof i84) {
                            }
                            childAt.layout(i7, i10, measuredWidth + i7, measuredHeight11 + i10);
                        }
                        i35++;
                    }
                    K();
                    break;
                } else {
                    super.onLayout(z, i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                mk1 mk1Var = (mk1) obj;
                int childCount2 = getChildCount();
                int J2 = J();
                int emojiPadding = (J2 > cm.M(20.0f) || cm.E || cm.R1()) ? 0 : mk1Var.c.getEmojiPadding();
                setBottomClip(emojiPadding);
                while (i35 < childCount2) {
                    View childAt2 = getChildAt(i35);
                    if (childAt2.getVisibility() != 8) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) childAt2.getLayoutParams();
                        int measuredWidth2 = childAt2.getMeasuredWidth();
                        int measuredHeight12 = childAt2.getMeasuredHeight();
                        int i40 = layoutParams2.gravity;
                        if (i40 == -1) {
                            i40 = 51;
                        }
                        int i41 = i40 & v18.w1;
                        int i42 = i40 & 7;
                        if (i42 == 1) {
                            i11 = (((i3 - i) - measuredWidth2) / 2) + layoutParams2.leftMargin;
                            i12 = layoutParams2.rightMargin;
                        } else if (i42 != 5) {
                            i13 = layoutParams2.leftMargin;
                            if (i41 == 16) {
                                if (i41 == 48) {
                                    i16 = layoutParams2.topMargin + getPaddingTop();
                                } else if (i41 != 80) {
                                    i16 = layoutParams2.topMargin;
                                } else {
                                    i14 = ((i4 - emojiPadding) - i2) - measuredHeight12;
                                    i15 = layoutParams2.bottomMargin;
                                }
                                kk1Var = mk1Var.c;
                                if (kk1Var != null && kk1Var.n(childAt2)) {
                                    if (cm.R1()) {
                                        measuredHeight3 = getMeasuredHeight() + J2;
                                        measuredHeight4 = childAt2.getMeasuredHeight();
                                    } else {
                                        measuredHeight3 = getMeasuredHeight();
                                        measuredHeight4 = childAt2.getMeasuredHeight();
                                    }
                                    i16 = measuredHeight3 - measuredHeight4;
                                }
                                childAt2.layout(i13, i16, measuredWidth2 + i13, measuredHeight12 + i16);
                            } else {
                                i14 = ((((i4 - emojiPadding) - i2) - measuredHeight12) / 2) + layoutParams2.topMargin;
                                i15 = layoutParams2.bottomMargin;
                            }
                            i16 = i14 - i15;
                            kk1Var = mk1Var.c;
                            if (kk1Var != null) {
                                if (cm.R1()) {
                                }
                                i16 = measuredHeight3 - measuredHeight4;
                            }
                            childAt2.layout(i13, i16, measuredWidth2 + i13, measuredHeight12 + i16);
                        } else {
                            i11 = i3 - measuredWidth2;
                            i12 = layoutParams2.rightMargin;
                        }
                        i13 = i11 - i12;
                        if (i41 == 16) {
                        }
                        i16 = i14 - i15;
                        kk1Var = mk1Var.c;
                        if (kk1Var != null) {
                        }
                        childAt2.layout(i13, i16, measuredWidth2 + i13, measuredHeight12 + i16);
                    }
                    i35++;
                }
                K();
                break;
            case 2:
                ic2 ic2Var = (ic2) obj;
                int childCount3 = getChildCount();
                int J3 = J();
                int emojiPadding2 = (J3 > cm.M(20.0f) || cm.E || cm.R1()) ? 0 : ic2Var.w.getEmojiPadding();
                setBottomClip(emojiPadding2);
                while (i35 < childCount3) {
                    View childAt3 = getChildAt(i35);
                    if (childAt3.getVisibility() != 8) {
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) childAt3.getLayoutParams();
                        int measuredWidth3 = childAt3.getMeasuredWidth();
                        int measuredHeight13 = childAt3.getMeasuredHeight();
                        int i43 = layoutParams3.gravity;
                        if (i43 == -1) {
                            i43 = 51;
                        }
                        int i44 = i43 & v18.w1;
                        int i45 = i43 & 7;
                        if (i45 == 1) {
                            i17 = (((i3 - i) - measuredWidth3) / 2) + layoutParams3.leftMargin;
                            i18 = layoutParams3.rightMargin;
                        } else if (i45 != 5) {
                            i19 = layoutParams3.leftMargin;
                            if (i44 == 16) {
                                if (i44 == 48) {
                                    i22 = layoutParams3.topMargin + getPaddingTop();
                                } else if (i44 != 80) {
                                    i22 = layoutParams3.topMargin;
                                } else {
                                    i20 = ((i4 - emojiPadding2) - i2) - measuredHeight13;
                                    i21 = layoutParams3.bottomMargin;
                                }
                                yz3Var = ic2Var.w;
                                if (yz3Var != null && yz3Var.n(childAt3)) {
                                    if (cm.R1()) {
                                        measuredHeight5 = getMeasuredHeight() + J3;
                                        measuredHeight6 = childAt3.getMeasuredHeight();
                                    } else {
                                        measuredHeight5 = getMeasuredHeight();
                                        measuredHeight6 = childAt3.getMeasuredHeight();
                                    }
                                    i22 = measuredHeight5 - measuredHeight6;
                                }
                                childAt3.layout(i19, i22, measuredWidth3 + i19, measuredHeight13 + i22);
                            } else {
                                i20 = ((((i4 - emojiPadding2) - i2) - measuredHeight13) / 2) + layoutParams3.topMargin;
                                i21 = layoutParams3.bottomMargin;
                            }
                            i22 = i20 - i21;
                            yz3Var = ic2Var.w;
                            if (yz3Var != null) {
                                if (cm.R1()) {
                                }
                                i22 = measuredHeight5 - measuredHeight6;
                            }
                            childAt3.layout(i19, i22, measuredWidth3 + i19, measuredHeight13 + i22);
                        } else {
                            i17 = i3 - measuredWidth3;
                            i18 = layoutParams3.rightMargin;
                        }
                        i19 = i17 - i18;
                        if (i44 == 16) {
                        }
                        i22 = i20 - i21;
                        yz3Var = ic2Var.w;
                        if (yz3Var != null) {
                        }
                        childAt3.layout(i19, i22, measuredWidth3 + i19, measuredHeight13 + i22);
                    }
                    i35++;
                }
                K();
                break;
            case 3:
                co5 co5Var = (co5) obj;
                int childCount4 = getChildCount();
                int J4 = J();
                int emojiPadding3 = (J4 > cm.M(20.0f) || cm.E || cm.R1()) ? 0 : co5Var.c.getEmojiPadding();
                setBottomClip(emojiPadding3);
                while (i35 < childCount4) {
                    View childAt4 = getChildAt(i35);
                    if (childAt4.getVisibility() != i34) {
                        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) childAt4.getLayoutParams();
                        int measuredWidth4 = childAt4.getMeasuredWidth();
                        int measuredHeight14 = childAt4.getMeasuredHeight();
                        int i46 = layoutParams4.gravity;
                        if (i46 == -1) {
                            i46 = 51;
                        }
                        int i47 = i46 & v18.w1;
                        int i48 = i46 & 7;
                        if (i48 == i36) {
                            i23 = (((i3 - i) - measuredWidth4) / 2) + layoutParams4.leftMargin;
                            i24 = layoutParams4.rightMargin;
                        } else if (i48 != 5) {
                            i25 = layoutParams4.leftMargin;
                            if (i47 == 16) {
                                if (i47 == 48) {
                                    i28 = layoutParams4.topMargin + getPaddingTop();
                                } else if (i47 != 80) {
                                    i28 = layoutParams4.topMargin;
                                } else {
                                    i26 = ((i4 - emojiPadding3) - i2) - measuredHeight14;
                                    i27 = layoutParams4.bottomMargin;
                                }
                                kk1Var2 = co5Var.c;
                                if (kk1Var2 != null && kk1Var2.n(childAt4)) {
                                    if (cm.R1()) {
                                        measuredHeight7 = getMeasuredHeight() + J4;
                                        measuredHeight8 = childAt4.getMeasuredHeight();
                                    } else {
                                        measuredHeight7 = getMeasuredHeight();
                                        measuredHeight8 = childAt4.getMeasuredHeight();
                                    }
                                    i28 = measuredHeight7 - measuredHeight8;
                                }
                                childAt4.layout(i25, i28, measuredWidth4 + i25, measuredHeight14 + i28);
                            } else {
                                i26 = ((((i4 - emojiPadding3) - i2) - measuredHeight14) / 2) + layoutParams4.topMargin;
                                i27 = layoutParams4.bottomMargin;
                            }
                            i28 = i26 - i27;
                            kk1Var2 = co5Var.c;
                            if (kk1Var2 != null) {
                                if (cm.R1()) {
                                }
                                i28 = measuredHeight7 - measuredHeight8;
                            }
                            childAt4.layout(i25, i28, measuredWidth4 + i25, measuredHeight14 + i28);
                        } else {
                            i23 = i3 - measuredWidth4;
                            i24 = layoutParams4.rightMargin;
                        }
                        i25 = i23 - i24;
                        if (i47 == 16) {
                        }
                        i28 = i26 - i27;
                        kk1Var2 = co5Var.c;
                        if (kk1Var2 != null) {
                        }
                        childAt4.layout(i25, i28, measuredWidth4 + i25, measuredHeight14 + i28);
                    }
                    i35++;
                    i34 = 8;
                    i36 = 1;
                }
                K();
                break;
            default:
                kx8 kx8Var = (kx8) obj;
                int childCount5 = getChildCount();
                int J5 = J();
                int i49 = (J5 > cm.M(20.0f) || cm.E || cm.R1()) ? 0 : kx8Var.Z;
                setBottomClip(i49);
                while (i35 < childCount5) {
                    View childAt5 = getChildAt(i35);
                    if (childAt5.getVisibility() != 8) {
                        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) childAt5.getLayoutParams();
                        int measuredWidth5 = childAt5.getMeasuredWidth();
                        int measuredHeight15 = childAt5.getMeasuredHeight();
                        int i50 = layoutParams5.gravity;
                        if (i50 == i33) {
                            i50 = 51;
                        }
                        int i51 = i50 & v18.w1;
                        int i52 = i50 & 7;
                        int i53 = i52 != 1 ? i52 != i32 ? layoutParams5.leftMargin : (i3 - measuredWidth5) - layoutParams5.rightMargin : ((((i3 - i) - measuredWidth5) / 2) + layoutParams5.leftMargin) - layoutParams5.rightMargin;
                        if (i51 != 16) {
                            if (i51 == 48) {
                                i31 = layoutParams5.topMargin + getPaddingTop();
                            } else if (i51 != 80) {
                                i31 = layoutParams5.topMargin;
                            } else {
                                i29 = ((i4 - i49) - i2) - measuredHeight15;
                                i30 = layoutParams5.bottomMargin;
                            }
                            i84Var = kx8Var.V;
                            if (i84Var != null && i84Var == childAt5) {
                                if (cm.R1()) {
                                    measuredHeight9 = getMeasuredHeight() + J5;
                                    measuredHeight10 = childAt5.getMeasuredHeight();
                                } else {
                                    measuredHeight9 = getMeasuredHeight();
                                    measuredHeight10 = childAt5.getMeasuredHeight();
                                }
                                i31 = measuredHeight9 - measuredHeight10;
                            }
                            childAt5.layout(i53, i31, i53 + measuredWidth5, i31 + measuredHeight15);
                        } else {
                            i29 = ((((i4 - i49) - i2) - measuredHeight15) / 2) + layoutParams5.topMargin;
                            i30 = layoutParams5.bottomMargin;
                        }
                        i31 = i29 - i30;
                        i84Var = kx8Var.V;
                        if (i84Var != null) {
                            if (cm.R1()) {
                            }
                            i31 = measuredHeight9 - measuredHeight10;
                        }
                        childAt5.layout(i53, i31, i53 + measuredWidth5, i31 + measuredHeight15);
                    }
                    i35++;
                    i32 = 5;
                    i33 = -1;
                }
                K();
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        zy3 zy3Var;
        z2b z2bVar;
        z2b z2bVar2;
        z2b z2bVar3;
        z2b z2bVar4;
        z2b z2bVar5;
        z2b z2bVar6;
        a aVar;
        a aVar2;
        byte b = this.a0;
        Object obj = this.c0;
        int i3 = 0;
        switch (b) {
            case 0:
                k01 k01Var = (k01) obj;
                k01Var.p1 = View.MeasureSpec.getSize(i2);
                k01Var.I0(i, i2);
                int makeMeasureSpec = this.b0 ? View.MeasureSpec.makeMeasureSpec(k01Var.p1, TLObject.FLAG_30) : i2;
                if (k01Var.J1 == null) {
                    super.onMeasure(i, makeMeasureSpec);
                    break;
                } else {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(makeMeasureSpec);
                    setMeasuredDimension(size, size2);
                    zy3 zy3Var2 = k01Var.J1;
                    if (zy3Var2 != null && !zy3Var2.Q && cm.M(20.0f) >= 0) {
                        zy3 zy3Var3 = k01Var.J1;
                        if (!zy3Var3.e && !zy3Var3.R) {
                            zy3Var3.k();
                        }
                    }
                    if (cm.M(20.0f) >= 0) {
                        int emojiPadding = (k01Var.d || (zy3Var = k01Var.J1) == null) ? 0 : zy3Var.getEmojiPadding();
                        if (!cm.E) {
                            size2 -= emojiPadding;
                            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
                        }
                    }
                    int i4 = makeMeasureSpec;
                    int i5 = size2;
                    int childCount = getChildCount();
                    while (i3 < childCount) {
                        View childAt = getChildAt(i3);
                        if (childAt != null && childAt.getVisibility() != 8) {
                            zy3 zy3Var4 = k01Var.J1;
                            if (zy3Var4 == null || !zy3Var4.n(childAt)) {
                                measureChildWithMargins(childAt, i, 0, i4, 0);
                            } else if (!cm.E && !cm.R1()) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (cm.R1()) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(cm.R1() ? 200.0f : 320.0f), getPaddingTop() + (i5 - cm.m)), TLObject.FLAG_30));
                            } else {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i5 - cm.m), TLObject.FLAG_30));
                            }
                        }
                        i3++;
                    }
                    break;
                }
                break;
            case 1:
                int size3 = View.MeasureSpec.getSize(i);
                int size4 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size3, size4);
                int paddingTop = size4 - getPaddingTop();
                mk1 mk1Var = (mk1) obj;
                z2bVar = ((e) mk1Var).simpleActionBar;
                measureChildWithMargins(z2bVar, i, 0, i2, 0);
                if (J() > cm.M(20.0f)) {
                    this.b0 = true;
                    mk1Var.c.k();
                    this.b0 = false;
                }
                int childCount2 = getChildCount();
                while (i3 < childCount2) {
                    View childAt2 = getChildAt(i3);
                    if (childAt2 != null && childAt2.getVisibility() != 8) {
                        z2bVar2 = ((e) mk1Var).simpleActionBar;
                        if (childAt2 != z2bVar2) {
                            kk1 kk1Var = mk1Var.c;
                            if (kk1Var == null || !kk1Var.n(childAt2)) {
                                measureChildWithMargins(childAt2, i, 0, i2, 0);
                            } else if (!cm.E && !cm.R1()) {
                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (cm.R1()) {
                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(cm.R1() ? 200.0f : 320.0f), getPaddingTop() + (paddingTop - cm.m)), TLObject.FLAG_30));
                            } else {
                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop - cm.m), TLObject.FLAG_30));
                            }
                        }
                    }
                    i3++;
                }
                break;
            case 2:
                int size5 = View.MeasureSpec.getSize(i);
                int size6 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size5, size6);
                int paddingTop2 = size6 - getPaddingTop();
                ic2 ic2Var = (ic2) obj;
                z2bVar3 = ((e) ic2Var).simpleActionBar;
                measureChildWithMargins(z2bVar3, i, 0, i2, 0);
                if (J() > cm.M(20.0f)) {
                    this.b0 = true;
                    ic2Var.w.k();
                    this.b0 = false;
                }
                int childCount3 = getChildCount();
                while (i3 < childCount3) {
                    View childAt3 = getChildAt(i3);
                    if (childAt3 != null && childAt3.getVisibility() != 8) {
                        z2bVar4 = ((e) ic2Var).simpleActionBar;
                        if (childAt3 != z2bVar4) {
                            yz3 yz3Var = ic2Var.w;
                            if (yz3Var == null || !yz3Var.n(childAt3)) {
                                measureChildWithMargins(childAt3, i, 0, i2, 0);
                            } else if (!cm.E && !cm.R1()) {
                                childAt3.measure(View.MeasureSpec.makeMeasureSpec(size5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt3.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (cm.R1()) {
                                childAt3.measure(View.MeasureSpec.makeMeasureSpec(size5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(cm.R1() ? 200.0f : 320.0f), getPaddingTop() + (paddingTop2 - cm.m)), TLObject.FLAG_30));
                            } else {
                                childAt3.measure(View.MeasureSpec.makeMeasureSpec(size5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop2 - cm.m), TLObject.FLAG_30));
                            }
                        }
                    }
                    i3++;
                }
                break;
            case 3:
                int size7 = View.MeasureSpec.getSize(i);
                int size8 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size7, size8);
                int paddingTop3 = size8 - getPaddingTop();
                co5 co5Var = (co5) obj;
                z2bVar5 = ((e) co5Var).simpleActionBar;
                measureChildWithMargins(z2bVar5, i, 0, i2, 0);
                if (J() > cm.M(20.0f)) {
                    kk1 kk1Var2 = co5Var.c;
                    if (!kk1Var2.e) {
                        this.b0 = true;
                        kk1Var2.k();
                        this.b0 = false;
                    }
                }
                int childCount4 = getChildCount();
                while (i3 < childCount4) {
                    View childAt4 = getChildAt(i3);
                    if (childAt4 != null && childAt4.getVisibility() != 8) {
                        z2bVar6 = ((e) co5Var).simpleActionBar;
                        if (childAt4 != z2bVar6) {
                            kk1 kk1Var3 = co5Var.c;
                            if (kk1Var3 == null || !kk1Var3.n(childAt4)) {
                                measureChildWithMargins(childAt4, i, 0, i2, 0);
                            } else if (!cm.E && !cm.R1()) {
                                childAt4.measure(View.MeasureSpec.makeMeasureSpec(size7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt4.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (cm.R1()) {
                                childAt4.measure(View.MeasureSpec.makeMeasureSpec(size7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(cm.R1() ? 200.0f : 320.0f), getPaddingTop() + (paddingTop3 - cm.m)), TLObject.FLAG_30));
                            } else {
                                childAt4.measure(View.MeasureSpec.makeMeasureSpec(size7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop3 - cm.m), TLObject.FLAG_30));
                            }
                        }
                    }
                    i3++;
                }
                break;
            default:
                int size9 = View.MeasureSpec.getSize(i);
                int size10 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size9, size10);
                int paddingTop4 = size10 - getPaddingTop();
                kx8 kx8Var = (kx8) obj;
                aVar = ((e) kx8Var).actionBar;
                int i6 = i;
                measureChildWithMargins(aVar, i6, 0, i2, 0);
                int J = J();
                if (J > cm.M(20.0f) && !kx8Var.T && !kx8Var.F0) {
                    this.b0 = true;
                    kx8Var.u0();
                    this.b0 = false;
                }
                int i7 = (J > cm.M(20.0f) || cm.E || cm.R1()) ? 0 : kx8Var.Z;
                if (J > cm.M(20.0f) && kx8Var.F0) {
                    i7 = cm.M(120.0f);
                }
                int i8 = i7;
                int childCount5 = getChildCount();
                while (i3 < childCount5) {
                    View childAt5 = getChildAt(i3);
                    if (childAt5 != null && childAt5.getVisibility() != 8) {
                        aVar2 = ((e) kx8Var).actionBar;
                        if (childAt5 != aVar2) {
                            i84 i84Var = kx8Var.V;
                            if (i84Var == null || i84Var != childAt5) {
                                if (kx8Var.c == childAt5) {
                                    childAt5.measure(i6, View.MeasureSpec.makeMeasureSpec(paddingTop4 - i8, TLObject.FLAG_30));
                                } else {
                                    measureChildWithMargins(childAt5, i6, 0, i2, 0);
                                }
                            } else if (!cm.E && !cm.R1()) {
                                childAt5.measure(View.MeasureSpec.makeMeasureSpec(size9, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt5.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (cm.R1()) {
                                childAt5.measure(View.MeasureSpec.makeMeasureSpec(size9, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(cm.R1() ? 200.0f : 320.0f), getPaddingTop() + (paddingTop4 - cm.m)), TLObject.FLAG_30));
                            } else {
                                childAt5.measure(View.MeasureSpec.makeMeasureSpec(size9, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop4 - cm.m), TLObject.FLAG_30));
                            }
                        }
                    }
                    i3++;
                    i6 = i;
                }
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.a0) {
            case 1:
                if (!this.b0) {
                    super.requestLayout();
                    break;
                }
                break;
            case 2:
                if (!this.b0) {
                    super.requestLayout();
                    break;
                }
                break;
            case 3:
                if (!this.b0) {
                    super.requestLayout();
                    break;
                }
                break;
            case 4:
                if (!this.b0) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f01(e eVar, Context context, byte b) {
        super(context, null);
        this.a0 = b;
        this.c0 = eVar;
    }
}
