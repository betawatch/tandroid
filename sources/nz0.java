// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class nz0 extends oya {
    public final /* synthetic */ byte U;
    public boolean V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz0(sz0 sz0Var, Context context, boolean z, boolean z2) {
        super(context, null);
        this.U = (byte) 0;
        this.W = sz0Var;
        this.V = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.U) {
            case 0:
                sz0 sz0Var = (sz0) this.W;
                sz0Var.N0(canvas, this);
                super.dispatchDraw(canvas);
                sz0Var.M0(canvas, this);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.U) {
            case 0:
                sz0 sz0Var = (sz0) this.W;
                if (motionEvent.getAction() == 0 && motionEvent.getY() < sz0Var.q0.getBounds().top) {
                    sz0Var.dismiss();
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.U) {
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
    @Override // oya, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        nj1 nj1Var;
        int measuredHeight3;
        int measuredHeight4;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        nx3 nx3Var;
        int measuredHeight5;
        int measuredHeight6;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        nj1 nj1Var2;
        int measuredHeight7;
        int measuredHeight8;
        int i29;
        int i30;
        int i31;
        n54 n54Var;
        int measuredHeight9;
        int measuredHeight10;
        byte b = this.U;
        int i32 = 5;
        int i33 = -1;
        int i34 = 8;
        Object obj = this.W;
        int i35 = 0;
        int i36 = 1;
        switch (b) {
            case 0:
                sz0 sz0Var = (sz0) obj;
                if (sz0Var.G1 != null) {
                    int childCount = getChildCount();
                    int J = J();
                    int paddingBottom = getPaddingBottom();
                    if (!sz0Var.d && sz0Var.G1 != null && J <= bm.M(20.0f) && !bm.E && !bm.S1()) {
                        paddingBottom += sz0Var.G1.getEmojiPadding();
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
                            int i38 = i37 & xw7.w1;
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
                                    if (childAt instanceof n54) {
                                        if (bm.S1()) {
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
                                if (childAt instanceof n54) {
                                }
                                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight11 + i10);
                            } else {
                                i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                                i6 = sz0Var.s0;
                            }
                            i7 = i5 - i6;
                            if (i38 == 16) {
                            }
                            i10 = i8 - i9;
                            if (childAt instanceof n54) {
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
                pj1 pj1Var = (pj1) obj;
                int childCount2 = getChildCount();
                int J2 = J();
                int emojiPadding = (J2 > bm.M(20.0f) || bm.E || bm.S1()) ? 0 : pj1Var.c.getEmojiPadding();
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
                        int i41 = i40 & xw7.w1;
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
                                nj1Var = pj1Var.c;
                                if (nj1Var != null && nj1Var.n(childAt2)) {
                                    if (bm.S1()) {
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
                            nj1Var = pj1Var.c;
                            if (nj1Var != null) {
                                if (bm.S1()) {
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
                        nj1Var = pj1Var.c;
                        if (nj1Var != null) {
                        }
                        childAt2.layout(i13, i16, measuredWidth2 + i13, measuredHeight12 + i16);
                    }
                    i35++;
                }
                K();
                break;
            case 2:
                eb2 eb2Var = (eb2) obj;
                int childCount3 = getChildCount();
                int J3 = J();
                int emojiPadding2 = (J3 > bm.M(20.0f) || bm.E || bm.S1()) ? 0 : eb2Var.w.getEmojiPadding();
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
                        int i44 = i43 & xw7.w1;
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
                                nx3Var = eb2Var.w;
                                if (nx3Var != null && nx3Var.n(childAt3)) {
                                    if (bm.S1()) {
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
                            nx3Var = eb2Var.w;
                            if (nx3Var != null) {
                                if (bm.S1()) {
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
                        nx3Var = eb2Var.w;
                        if (nx3Var != null) {
                        }
                        childAt3.layout(i19, i22, measuredWidth3 + i19, measuredHeight13 + i22);
                    }
                    i35++;
                }
                K();
                break;
            case 3:
                uj5 uj5Var = (uj5) obj;
                int childCount4 = getChildCount();
                int J4 = J();
                int emojiPadding3 = (J4 > bm.M(20.0f) || bm.E || bm.S1()) ? 0 : uj5Var.c.getEmojiPadding();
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
                        int i47 = i46 & xw7.w1;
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
                                nj1Var2 = uj5Var.c;
                                if (nj1Var2 != null && nj1Var2.n(childAt4)) {
                                    if (bm.S1()) {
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
                            nj1Var2 = uj5Var.c;
                            if (nj1Var2 != null) {
                                if (bm.S1()) {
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
                        nj1Var2 = uj5Var.c;
                        if (nj1Var2 != null) {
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
                js8 js8Var = (js8) obj;
                int childCount5 = getChildCount();
                int J5 = J();
                int i49 = (J5 > bm.M(20.0f) || bm.E || bm.S1()) ? 0 : js8Var.W;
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
                        int i51 = i50 & xw7.w1;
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
                            n54Var = js8Var.S;
                            if (n54Var != null && n54Var == childAt5) {
                                if (bm.S1()) {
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
                        n54Var = js8Var.S;
                        if (n54Var != null) {
                            if (bm.S1()) {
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
        nw3 nw3Var;
        dxa dxaVar;
        dxa dxaVar2;
        dxa dxaVar3;
        dxa dxaVar4;
        dxa dxaVar5;
        dxa dxaVar6;
        a aVar;
        a aVar2;
        byte b = this.U;
        Object obj = this.W;
        int i3 = 0;
        switch (b) {
            case 0:
                sz0 sz0Var = (sz0) obj;
                sz0Var.m1 = View.MeasureSpec.getSize(i2);
                sz0Var.J0(i, i2);
                int makeMeasureSpec = this.V ? View.MeasureSpec.makeMeasureSpec(sz0Var.m1, TLObject.FLAG_30) : i2;
                if (sz0Var.G1 == null) {
                    super.onMeasure(i, makeMeasureSpec);
                    break;
                } else {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(makeMeasureSpec);
                    setMeasuredDimension(size, size2);
                    nw3 nw3Var2 = sz0Var.G1;
                    if (nw3Var2 != null && !nw3Var2.N && bm.M(20.0f) >= 0) {
                        nw3 nw3Var3 = sz0Var.G1;
                        if (!nw3Var3.e && !nw3Var3.O) {
                            nw3Var3.k();
                        }
                    }
                    if (bm.M(20.0f) >= 0) {
                        int emojiPadding = (sz0Var.d || (nw3Var = sz0Var.G1) == null) ? 0 : nw3Var.getEmojiPadding();
                        if (!bm.E) {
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
                            nw3 nw3Var4 = sz0Var.G1;
                            if (nw3Var4 == null || !nw3Var4.n(childAt)) {
                                measureChildWithMargins(childAt, i, 0, i4, 0);
                            } else if (!bm.E && !bm.S1()) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (bm.S1()) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(bm.S1() ? 200.0f : 320.0f), getPaddingTop() + (i5 - bm.m)), TLObject.FLAG_30));
                            } else {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i5 - bm.m), TLObject.FLAG_30));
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
                pj1 pj1Var = (pj1) obj;
                dxaVar = ((e) pj1Var).simpleActionBar;
                measureChildWithMargins(dxaVar, i, 0, i2, 0);
                if (J() > bm.M(20.0f)) {
                    this.V = true;
                    pj1Var.c.k();
                    this.V = false;
                }
                int childCount2 = getChildCount();
                while (i3 < childCount2) {
                    View childAt2 = getChildAt(i3);
                    if (childAt2 != null && childAt2.getVisibility() != 8) {
                        dxaVar2 = ((e) pj1Var).simpleActionBar;
                        if (childAt2 != dxaVar2) {
                            nj1 nj1Var = pj1Var.c;
                            if (nj1Var == null || !nj1Var.n(childAt2)) {
                                measureChildWithMargins(childAt2, i, 0, i2, 0);
                            } else if (!bm.E && !bm.S1()) {
                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (bm.S1()) {
                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(bm.S1() ? 200.0f : 320.0f), getPaddingTop() + (paddingTop - bm.m)), TLObject.FLAG_30));
                            } else {
                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop - bm.m), TLObject.FLAG_30));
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
                eb2 eb2Var = (eb2) obj;
                dxaVar3 = ((e) eb2Var).simpleActionBar;
                measureChildWithMargins(dxaVar3, i, 0, i2, 0);
                if (J() > bm.M(20.0f)) {
                    this.V = true;
                    eb2Var.w.k();
                    this.V = false;
                }
                int childCount3 = getChildCount();
                while (i3 < childCount3) {
                    View childAt3 = getChildAt(i3);
                    if (childAt3 != null && childAt3.getVisibility() != 8) {
                        dxaVar4 = ((e) eb2Var).simpleActionBar;
                        if (childAt3 != dxaVar4) {
                            nx3 nx3Var = eb2Var.w;
                            if (nx3Var == null || !nx3Var.n(childAt3)) {
                                measureChildWithMargins(childAt3, i, 0, i2, 0);
                            } else if (!bm.E && !bm.S1()) {
                                childAt3.measure(View.MeasureSpec.makeMeasureSpec(size5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt3.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (bm.S1()) {
                                childAt3.measure(View.MeasureSpec.makeMeasureSpec(size5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(bm.S1() ? 200.0f : 320.0f), getPaddingTop() + (paddingTop2 - bm.m)), TLObject.FLAG_30));
                            } else {
                                childAt3.measure(View.MeasureSpec.makeMeasureSpec(size5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop2 - bm.m), TLObject.FLAG_30));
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
                uj5 uj5Var = (uj5) obj;
                dxaVar5 = ((e) uj5Var).simpleActionBar;
                measureChildWithMargins(dxaVar5, i, 0, i2, 0);
                if (J() > bm.M(20.0f)) {
                    nj1 nj1Var2 = uj5Var.c;
                    if (!nj1Var2.e) {
                        this.V = true;
                        nj1Var2.k();
                        this.V = false;
                    }
                }
                int childCount4 = getChildCount();
                while (i3 < childCount4) {
                    View childAt4 = getChildAt(i3);
                    if (childAt4 != null && childAt4.getVisibility() != 8) {
                        dxaVar6 = ((e) uj5Var).simpleActionBar;
                        if (childAt4 != dxaVar6) {
                            nj1 nj1Var3 = uj5Var.c;
                            if (nj1Var3 == null || !nj1Var3.n(childAt4)) {
                                measureChildWithMargins(childAt4, i, 0, i2, 0);
                            } else if (!bm.E && !bm.S1()) {
                                childAt4.measure(View.MeasureSpec.makeMeasureSpec(size7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt4.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (bm.S1()) {
                                childAt4.measure(View.MeasureSpec.makeMeasureSpec(size7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(bm.S1() ? 200.0f : 320.0f), getPaddingTop() + (paddingTop3 - bm.m)), TLObject.FLAG_30));
                            } else {
                                childAt4.measure(View.MeasureSpec.makeMeasureSpec(size7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop3 - bm.m), TLObject.FLAG_30));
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
                js8 js8Var = (js8) obj;
                aVar = ((e) js8Var).actionBar;
                int i6 = i;
                measureChildWithMargins(aVar, i6, 0, i2, 0);
                int J = J();
                if (J > bm.M(20.0f) && !js8Var.Q && !js8Var.C0) {
                    this.V = true;
                    js8Var.n0();
                    this.V = false;
                }
                int i7 = (J > bm.M(20.0f) || bm.E || bm.S1()) ? 0 : js8Var.W;
                if (J > bm.M(20.0f) && js8Var.C0) {
                    i7 = bm.M(120.0f);
                }
                int i8 = i7;
                int childCount5 = getChildCount();
                while (i3 < childCount5) {
                    View childAt5 = getChildAt(i3);
                    if (childAt5 != null && childAt5.getVisibility() != 8) {
                        aVar2 = ((e) js8Var).actionBar;
                        if (childAt5 != aVar2) {
                            n54 n54Var = js8Var.S;
                            if (n54Var == null || n54Var != childAt5) {
                                if (js8Var.c == childAt5) {
                                    childAt5.measure(i6, View.MeasureSpec.makeMeasureSpec(paddingTop4 - i8, TLObject.FLAG_30));
                                } else {
                                    measureChildWithMargins(childAt5, i6, 0, i2, 0);
                                }
                            } else if (!bm.E && !bm.S1()) {
                                childAt5.measure(View.MeasureSpec.makeMeasureSpec(size9, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt5.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (bm.S1()) {
                                childAt5.measure(View.MeasureSpec.makeMeasureSpec(size9, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(bm.S1() ? 200.0f : 320.0f), getPaddingTop() + (paddingTop4 - bm.m)), TLObject.FLAG_30));
                            } else {
                                childAt5.measure(View.MeasureSpec.makeMeasureSpec(size9, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop4 - bm.m), TLObject.FLAG_30));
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
        switch (this.U) {
            case 1:
                if (!this.V) {
                    super.requestLayout();
                    break;
                }
                break;
            case 2:
                if (!this.V) {
                    super.requestLayout();
                    break;
                }
                break;
            case 3:
                if (!this.V) {
                    super.requestLayout();
                    break;
                }
                break;
            case 4:
                if (!this.V) {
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
    public /* synthetic */ nz0(e eVar, Context context, byte b) {
        super(context, null);
        this.U = b;
        this.W = eVar;
    }
}
