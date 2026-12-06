// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mz0 extends kua {
    public final /* synthetic */ byte T;
    public boolean U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz0(rz0 rz0Var, Context context, boolean z, boolean z2) {
        super(context, null);
        this.T = (byte) 0;
        this.V = rz0Var;
        this.U = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.T) {
            case 0:
                rz0 rz0Var = (rz0) this.V;
                rz0Var.M0(canvas, this);
                super.dispatchDraw(canvas);
                rz0Var.L0(canvas, this);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.T) {
            case 0:
                rz0 rz0Var = (rz0) this.V;
                if (motionEvent.getAction() == 0 && motionEvent.getY() < rz0Var.q0.getBounds().top) {
                    rz0Var.dismiss();
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.T) {
            case 0:
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0154  */
    @Override // kua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int measuredHeight;
        int measuredHeight2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        tw3 tw3Var;
        int measuredHeight3;
        int measuredHeight4;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        tw3 tw3Var2;
        int measuredHeight5;
        int measuredHeight6;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        tw3 tw3Var3;
        int measuredHeight7;
        int measuredHeight8;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        w44 w44Var;
        int measuredHeight9;
        int measuredHeight10;
        byte b = this.T;
        int i32 = 16;
        int i33 = 5;
        int i34 = -1;
        int i35 = 8;
        Object obj = this.V;
        int i36 = 0;
        int i37 = 1;
        switch (b) {
            case 0:
                rz0 rz0Var = (rz0) obj;
                if (rz0Var.G1 != null) {
                    int childCount = getChildCount();
                    int J = J();
                    int paddingBottom = getPaddingBottom();
                    if (!rz0Var.d && rz0Var.G1 != null && J <= ul.M(20.0f) && !ul.E && !ul.Q1()) {
                        paddingBottom += rz0Var.G1.getEmojiPadding();
                    }
                    setBottomClip(paddingBottom);
                    while (i36 < childCount) {
                        View childAt = getChildAt(i36);
                        if (childAt.getVisibility() != 8) {
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                            int measuredWidth = childAt.getMeasuredWidth();
                            int measuredHeight11 = childAt.getMeasuredHeight();
                            int i38 = layoutParams.gravity;
                            if (i38 == -1) {
                                i38 = 51;
                            }
                            int i39 = i38 & yt7.w1;
                            int i40 = i38 & 7;
                            if (i40 == 1) {
                                i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                                i6 = layoutParams.rightMargin;
                            } else if (i40 != 5) {
                                i7 = getPaddingLeft() + layoutParams.leftMargin;
                                int f = i39 == i32 ? i39 != 48 ? i39 != 80 ? layoutParams.topMargin : xg4.f(i4, paddingBottom, i2, measuredHeight11) - layoutParams.bottomMargin : layoutParams.topMargin + getPaddingTop() : (((((i4 - paddingBottom) - i2) - measuredHeight11) / 2) + layoutParams.topMargin) - layoutParams.bottomMargin;
                                if (childAt instanceof w44) {
                                    if (ul.Q1()) {
                                        measuredHeight = getMeasuredHeight();
                                        measuredHeight2 = childAt.getMeasuredHeight();
                                    } else {
                                        measuredHeight = getMeasuredHeight() + J;
                                        measuredHeight2 = childAt.getMeasuredHeight();
                                    }
                                    f = measuredHeight - measuredHeight2;
                                }
                                childAt.layout(i7, f, measuredWidth + i7, measuredHeight11 + f);
                            } else {
                                i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                                i6 = rz0Var.s0;
                            }
                            i7 = i5 - i6;
                            if (i39 == i32) {
                            }
                            if (childAt instanceof w44) {
                            }
                            childAt.layout(i7, f, measuredWidth + i7, measuredHeight11 + f);
                        }
                        i36++;
                        i32 = 16;
                    }
                    K();
                    break;
                } else {
                    super.onLayout(z, i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                nj1 nj1Var = (nj1) obj;
                int childCount2 = getChildCount();
                int J2 = J();
                int emojiPadding = (J2 > ul.M(20.0f) || ul.E || ul.Q1()) ? 0 : nj1Var.d.getEmojiPadding();
                setBottomClip(emojiPadding);
                while (i36 < childCount2) {
                    View childAt2 = getChildAt(i36);
                    if (childAt2.getVisibility() != 8) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) childAt2.getLayoutParams();
                        int measuredWidth2 = childAt2.getMeasuredWidth();
                        int measuredHeight12 = childAt2.getMeasuredHeight();
                        int i41 = layoutParams2.gravity;
                        if (i41 == -1) {
                            i41 = 51;
                        }
                        int i42 = i41 & yt7.w1;
                        int i43 = i41 & 7;
                        if (i43 == 1) {
                            i8 = (((i3 - i) - measuredWidth2) / 2) + layoutParams2.leftMargin;
                            i9 = layoutParams2.rightMargin;
                        } else if (i43 != 5) {
                            i10 = layoutParams2.leftMargin;
                            if (i42 == 16) {
                                if (i42 == 48) {
                                    i13 = layoutParams2.topMargin + getPaddingTop();
                                } else if (i42 != 80) {
                                    i13 = layoutParams2.topMargin;
                                } else {
                                    i11 = xg4.f(i4, emojiPadding, i2, measuredHeight12);
                                    i12 = layoutParams2.bottomMargin;
                                }
                                tw3Var = nj1Var.d;
                                if (tw3Var != null && tw3Var.n(childAt2)) {
                                    if (ul.Q1()) {
                                        measuredHeight3 = getMeasuredHeight() + J2;
                                        measuredHeight4 = childAt2.getMeasuredHeight();
                                    } else {
                                        measuredHeight3 = getMeasuredHeight();
                                        measuredHeight4 = childAt2.getMeasuredHeight();
                                    }
                                    i13 = measuredHeight3 - measuredHeight4;
                                }
                                childAt2.layout(i10, i13, measuredWidth2 + i10, measuredHeight12 + i13);
                            } else {
                                i11 = ((((i4 - emojiPadding) - i2) - measuredHeight12) / 2) + layoutParams2.topMargin;
                                i12 = layoutParams2.bottomMargin;
                            }
                            i13 = i11 - i12;
                            tw3Var = nj1Var.d;
                            if (tw3Var != null) {
                                if (ul.Q1()) {
                                }
                                i13 = measuredHeight3 - measuredHeight4;
                            }
                            childAt2.layout(i10, i13, measuredWidth2 + i10, measuredHeight12 + i13);
                        } else {
                            i8 = i3 - measuredWidth2;
                            i9 = layoutParams2.rightMargin;
                        }
                        i10 = i8 - i9;
                        if (i42 == 16) {
                        }
                        i13 = i11 - i12;
                        tw3Var = nj1Var.d;
                        if (tw3Var != null) {
                        }
                        childAt2.layout(i10, i13, measuredWidth2 + i10, measuredHeight12 + i13);
                    }
                    i36++;
                }
                K();
                break;
            case 2:
                za2 za2Var = (za2) obj;
                int childCount3 = getChildCount();
                int J3 = J();
                int emojiPadding2 = (J3 > ul.M(20.0f) || ul.E || ul.Q1()) ? 0 : za2Var.w.getEmojiPadding();
                setBottomClip(emojiPadding2);
                while (i36 < childCount3) {
                    View childAt3 = getChildAt(i36);
                    if (childAt3.getVisibility() != 8) {
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) childAt3.getLayoutParams();
                        int measuredWidth3 = childAt3.getMeasuredWidth();
                        int measuredHeight13 = childAt3.getMeasuredHeight();
                        int i44 = layoutParams3.gravity;
                        if (i44 == -1) {
                            i44 = 51;
                        }
                        int i45 = i44 & yt7.w1;
                        int i46 = i44 & 7;
                        if (i46 == 1) {
                            i14 = (((i3 - i) - measuredWidth3) / 2) + layoutParams3.leftMargin;
                            i15 = layoutParams3.rightMargin;
                        } else if (i46 != 5) {
                            i16 = layoutParams3.leftMargin;
                            if (i45 == 16) {
                                if (i45 == 48) {
                                    i19 = layoutParams3.topMargin + getPaddingTop();
                                } else if (i45 != 80) {
                                    i19 = layoutParams3.topMargin;
                                } else {
                                    i17 = xg4.f(i4, emojiPadding2, i2, measuredHeight13);
                                    i18 = layoutParams3.bottomMargin;
                                }
                                tw3Var2 = za2Var.w;
                                if (tw3Var2 != null && tw3Var2.n(childAt3)) {
                                    if (ul.Q1()) {
                                        measuredHeight5 = getMeasuredHeight() + J3;
                                        measuredHeight6 = childAt3.getMeasuredHeight();
                                    } else {
                                        measuredHeight5 = getMeasuredHeight();
                                        measuredHeight6 = childAt3.getMeasuredHeight();
                                    }
                                    i19 = measuredHeight5 - measuredHeight6;
                                }
                                childAt3.layout(i16, i19, measuredWidth3 + i16, measuredHeight13 + i19);
                            } else {
                                i17 = ((((i4 - emojiPadding2) - i2) - measuredHeight13) / 2) + layoutParams3.topMargin;
                                i18 = layoutParams3.bottomMargin;
                            }
                            i19 = i17 - i18;
                            tw3Var2 = za2Var.w;
                            if (tw3Var2 != null) {
                                if (ul.Q1()) {
                                }
                                i19 = measuredHeight5 - measuredHeight6;
                            }
                            childAt3.layout(i16, i19, measuredWidth3 + i16, measuredHeight13 + i19);
                        } else {
                            i14 = i3 - measuredWidth3;
                            i15 = layoutParams3.rightMargin;
                        }
                        i16 = i14 - i15;
                        if (i45 == 16) {
                        }
                        i19 = i17 - i18;
                        tw3Var2 = za2Var.w;
                        if (tw3Var2 != null) {
                        }
                        childAt3.layout(i16, i19, measuredWidth3 + i16, measuredHeight13 + i19);
                    }
                    i36++;
                }
                K();
                break;
            case 3:
                gh5 gh5Var = (gh5) obj;
                int childCount4 = getChildCount();
                int J4 = J();
                int emojiPadding3 = (J4 > ul.M(20.0f) || ul.E || ul.Q1()) ? 0 : gh5Var.c.getEmojiPadding();
                setBottomClip(emojiPadding3);
                while (i36 < childCount4) {
                    View childAt4 = getChildAt(i36);
                    if (childAt4.getVisibility() != 8) {
                        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) childAt4.getLayoutParams();
                        int measuredWidth4 = childAt4.getMeasuredWidth();
                        int measuredHeight14 = childAt4.getMeasuredHeight();
                        int i47 = layoutParams4.gravity;
                        if (i47 == -1) {
                            i47 = 51;
                        }
                        int i48 = i47 & yt7.w1;
                        int i49 = i47 & 7;
                        if (i49 == i37) {
                            i20 = (((i3 - i) - measuredWidth4) / 2) + layoutParams4.leftMargin;
                            i21 = layoutParams4.rightMargin;
                        } else if (i49 != 5) {
                            i22 = layoutParams4.leftMargin;
                            if (i48 == 16) {
                                if (i48 == 48) {
                                    i25 = layoutParams4.topMargin + getPaddingTop();
                                } else if (i48 != 80) {
                                    i25 = layoutParams4.topMargin;
                                } else {
                                    i23 = xg4.f(i4, emojiPadding3, i2, measuredHeight14);
                                    i24 = layoutParams4.bottomMargin;
                                }
                                tw3Var3 = gh5Var.c;
                                if (tw3Var3 != null && tw3Var3.n(childAt4)) {
                                    if (ul.Q1()) {
                                        measuredHeight7 = getMeasuredHeight() + J4;
                                        measuredHeight8 = childAt4.getMeasuredHeight();
                                    } else {
                                        measuredHeight7 = getMeasuredHeight();
                                        measuredHeight8 = childAt4.getMeasuredHeight();
                                    }
                                    i25 = measuredHeight7 - measuredHeight8;
                                }
                                childAt4.layout(i22, i25, measuredWidth4 + i22, measuredHeight14 + i25);
                            } else {
                                i23 = ((((i4 - emojiPadding3) - i2) - measuredHeight14) / 2) + layoutParams4.topMargin;
                                i24 = layoutParams4.bottomMargin;
                            }
                            i25 = i23 - i24;
                            tw3Var3 = gh5Var.c;
                            if (tw3Var3 != null) {
                                if (ul.Q1()) {
                                }
                                i25 = measuredHeight7 - measuredHeight8;
                            }
                            childAt4.layout(i22, i25, measuredWidth4 + i22, measuredHeight14 + i25);
                        } else {
                            i20 = i3 - measuredWidth4;
                            i21 = layoutParams4.rightMargin;
                        }
                        i22 = i20 - i21;
                        if (i48 == 16) {
                        }
                        i25 = i23 - i24;
                        tw3Var3 = gh5Var.c;
                        if (tw3Var3 != null) {
                        }
                        childAt4.layout(i22, i25, measuredWidth4 + i22, measuredHeight14 + i25);
                    }
                    i36++;
                    i37 = 1;
                }
                K();
                break;
            default:
                qo8 qo8Var = (qo8) obj;
                int childCount5 = getChildCount();
                int J5 = J();
                int i50 = (J5 > ul.M(20.0f) || ul.E || ul.Q1()) ? 0 : qo8Var.W;
                setBottomClip(i50);
                while (i36 < childCount5) {
                    View childAt5 = getChildAt(i36);
                    if (childAt5.getVisibility() != i35) {
                        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) childAt5.getLayoutParams();
                        int measuredWidth5 = childAt5.getMeasuredWidth();
                        int measuredHeight15 = childAt5.getMeasuredHeight();
                        int i51 = layoutParams5.gravity;
                        if (i51 == i34) {
                            i51 = 51;
                        }
                        int i52 = i51 & yt7.w1;
                        int i53 = i51 & 7;
                        if (i53 == 1) {
                            i26 = (((i3 - i) - measuredWidth5) / 2) + layoutParams5.leftMargin;
                            i27 = layoutParams5.rightMargin;
                        } else if (i53 != i33) {
                            i28 = layoutParams5.leftMargin;
                            if (i52 == 16) {
                                if (i52 == 48) {
                                    i31 = layoutParams5.topMargin + getPaddingTop();
                                } else if (i52 != 80) {
                                    i31 = layoutParams5.topMargin;
                                } else {
                                    i29 = xg4.f(i4, i50, i2, measuredHeight15);
                                    i30 = layoutParams5.bottomMargin;
                                }
                                w44Var = qo8Var.S;
                                if (w44Var != null && w44Var == childAt5) {
                                    if (ul.Q1()) {
                                        measuredHeight9 = getMeasuredHeight() + J5;
                                        measuredHeight10 = childAt5.getMeasuredHeight();
                                    } else {
                                        measuredHeight9 = getMeasuredHeight();
                                        measuredHeight10 = childAt5.getMeasuredHeight();
                                    }
                                    i31 = measuredHeight9 - measuredHeight10;
                                }
                                childAt5.layout(i28, i31, i28 + measuredWidth5, measuredHeight15 + i31);
                            } else {
                                i29 = ((((i4 - i50) - i2) - measuredHeight15) / 2) + layoutParams5.topMargin;
                                i30 = layoutParams5.bottomMargin;
                            }
                            i31 = i29 - i30;
                            w44Var = qo8Var.S;
                            if (w44Var != null) {
                                if (ul.Q1()) {
                                }
                                i31 = measuredHeight9 - measuredHeight10;
                            }
                            childAt5.layout(i28, i31, i28 + measuredWidth5, measuredHeight15 + i31);
                        } else {
                            i26 = i3 - measuredWidth5;
                            i27 = layoutParams5.rightMargin;
                        }
                        i28 = i26 - i27;
                        if (i52 == 16) {
                        }
                        i31 = i29 - i30;
                        w44Var = qo8Var.S;
                        if (w44Var != null) {
                        }
                        childAt5.layout(i28, i31, i28 + measuredWidth5, measuredHeight15 + i31);
                    }
                    i36++;
                    i33 = 5;
                    i34 = -1;
                    i35 = 8;
                }
                K();
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        tv3 tv3Var;
        a aVar;
        a aVar2;
        ata ataVar;
        ata ataVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        byte b = this.T;
        Object obj = this.V;
        int i3 = 0;
        switch (b) {
            case 0:
                rz0 rz0Var = (rz0) obj;
                rz0Var.m1 = View.MeasureSpec.getSize(i2);
                rz0Var.I0(i, i2);
                int makeMeasureSpec = this.U ? View.MeasureSpec.makeMeasureSpec(rz0Var.m1, TLObject.FLAG_30) : i2;
                if (rz0Var.G1 == null) {
                    super.onMeasure(i, makeMeasureSpec);
                    break;
                } else {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(makeMeasureSpec);
                    setMeasuredDimension(size, size2);
                    tv3 tv3Var2 = rz0Var.G1;
                    if (tv3Var2 != null && !tv3Var2.N && ul.M(20.0f) >= 0) {
                        tv3 tv3Var3 = rz0Var.G1;
                        if (!tv3Var3.e && !tv3Var3.O) {
                            tv3Var3.k();
                        }
                    }
                    if (ul.M(20.0f) >= 0) {
                        int emojiPadding = (rz0Var.d || (tv3Var = rz0Var.G1) == null) ? 0 : tv3Var.getEmojiPadding();
                        if (!ul.E) {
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
                            tv3 tv3Var4 = rz0Var.G1;
                            if (tv3Var4 == null || !tv3Var4.n(childAt)) {
                                measureChildWithMargins(childAt, i, 0, i4, 0);
                            } else if (!ul.E && !ul.Q1()) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (ul.Q1()) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(ul.M(ul.Q1() ? 200.0f : 320.0f), getPaddingTop() + (i5 - ul.m)), TLObject.FLAG_30));
                            } else {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i5 - ul.m), TLObject.FLAG_30));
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
                nj1 nj1Var = (nj1) obj;
                aVar = ((e) nj1Var).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                if (J() > ul.M(20.0f)) {
                    this.U = true;
                    nj1Var.d.k();
                    this.U = false;
                }
                int childCount2 = getChildCount();
                while (i3 < childCount2) {
                    View childAt2 = getChildAt(i3);
                    if (childAt2 != null && childAt2.getVisibility() != 8) {
                        aVar2 = ((e) nj1Var).actionBar;
                        if (childAt2 != aVar2) {
                            tw3 tw3Var = nj1Var.d;
                            if (tw3Var == null || !tw3Var.n(childAt2)) {
                                measureChildWithMargins(childAt2, i, 0, i2, 0);
                            } else if (!ul.E && !ul.Q1()) {
                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (ul.Q1()) {
                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(ul.M(ul.Q1() ? 200.0f : 320.0f), getPaddingTop() + (paddingTop - ul.m)), TLObject.FLAG_30));
                            } else {
                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop - ul.m), TLObject.FLAG_30));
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
                za2 za2Var = (za2) obj;
                ataVar = ((e) za2Var).simpleActionBar;
                measureChildWithMargins(ataVar, i, 0, i2, 0);
                if (J() > ul.M(20.0f)) {
                    this.U = true;
                    za2Var.w.k();
                    this.U = false;
                }
                int childCount3 = getChildCount();
                while (i3 < childCount3) {
                    View childAt3 = getChildAt(i3);
                    if (childAt3 != null && childAt3.getVisibility() != 8) {
                        ataVar2 = ((e) za2Var).simpleActionBar;
                        if (childAt3 != ataVar2) {
                            tw3 tw3Var2 = za2Var.w;
                            if (tw3Var2 == null || !tw3Var2.n(childAt3)) {
                                measureChildWithMargins(childAt3, i, 0, i2, 0);
                            } else if (!ul.E && !ul.Q1()) {
                                childAt3.measure(View.MeasureSpec.makeMeasureSpec(size5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt3.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (ul.Q1()) {
                                childAt3.measure(View.MeasureSpec.makeMeasureSpec(size5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(ul.M(ul.Q1() ? 200.0f : 320.0f), getPaddingTop() + (paddingTop2 - ul.m)), TLObject.FLAG_30));
                            } else {
                                childAt3.measure(View.MeasureSpec.makeMeasureSpec(size5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop2 - ul.m), TLObject.FLAG_30));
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
                gh5 gh5Var = (gh5) obj;
                aVar3 = ((e) gh5Var).actionBar;
                measureChildWithMargins(aVar3, i, 0, i2, 0);
                if (J() > ul.M(20.0f)) {
                    tw3 tw3Var3 = gh5Var.c;
                    if (!tw3Var3.e) {
                        this.U = true;
                        tw3Var3.k();
                        this.U = false;
                    }
                }
                int childCount4 = getChildCount();
                while (i3 < childCount4) {
                    View childAt4 = getChildAt(i3);
                    if (childAt4 != null && childAt4.getVisibility() != 8) {
                        aVar4 = ((e) gh5Var).actionBar;
                        if (childAt4 != aVar4) {
                            tw3 tw3Var4 = gh5Var.c;
                            if (tw3Var4 == null || !tw3Var4.n(childAt4)) {
                                measureChildWithMargins(childAt4, i, 0, i2, 0);
                            } else if (!ul.E && !ul.Q1()) {
                                childAt4.measure(View.MeasureSpec.makeMeasureSpec(size7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt4.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (ul.Q1()) {
                                childAt4.measure(View.MeasureSpec.makeMeasureSpec(size7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(ul.M(ul.Q1() ? 200.0f : 320.0f), getPaddingTop() + (paddingTop3 - ul.m)), TLObject.FLAG_30));
                            } else {
                                childAt4.measure(View.MeasureSpec.makeMeasureSpec(size7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop3 - ul.m), TLObject.FLAG_30));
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
                qo8 qo8Var = (qo8) obj;
                aVar5 = ((e) qo8Var).actionBar;
                int i6 = i;
                measureChildWithMargins(aVar5, i6, 0, i2, 0);
                int J = J();
                if (J > ul.M(20.0f) && !qo8Var.Q && !qo8Var.C0) {
                    this.U = true;
                    qo8Var.n0();
                    this.U = false;
                }
                int i7 = (J > ul.M(20.0f) || ul.E || ul.Q1()) ? 0 : qo8Var.W;
                if (J > ul.M(20.0f) && qo8Var.C0) {
                    i7 = ul.M(120.0f);
                }
                int i8 = i7;
                int childCount5 = getChildCount();
                while (i3 < childCount5) {
                    View childAt5 = getChildAt(i3);
                    if (childAt5 != null && childAt5.getVisibility() != 8) {
                        aVar6 = ((e) qo8Var).actionBar;
                        if (childAt5 != aVar6) {
                            w44 w44Var = qo8Var.S;
                            if (w44Var == null || w44Var != childAt5) {
                                if (qo8Var.c == childAt5) {
                                    childAt5.measure(i6, View.MeasureSpec.makeMeasureSpec(paddingTop4 - i8, TLObject.FLAG_30));
                                } else {
                                    measureChildWithMargins(childAt5, i6, 0, i2, 0);
                                }
                            } else if (!ul.E && !ul.Q1()) {
                                childAt5.measure(View.MeasureSpec.makeMeasureSpec(size9, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt5.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (ul.Q1()) {
                                childAt5.measure(View.MeasureSpec.makeMeasureSpec(size9, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(ul.M(ul.Q1() ? 200.0f : 320.0f), getPaddingTop() + (paddingTop4 - ul.m)), TLObject.FLAG_30));
                            } else {
                                childAt5.measure(View.MeasureSpec.makeMeasureSpec(size9, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (paddingTop4 - ul.m), TLObject.FLAG_30));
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
        switch (this.T) {
            case 1:
                if (!this.U) {
                    super.requestLayout();
                    break;
                }
                break;
            case 2:
                if (!this.U) {
                    super.requestLayout();
                    break;
                }
                break;
            case 3:
                if (!this.U) {
                    super.requestLayout();
                    break;
                }
                break;
            case 4:
                if (!this.U) {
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
    public /* synthetic */ mz0(e eVar, Context context, byte b) {
        super(context, null);
        this.T = b;
        this.V = eVar;
    }
}
