// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jb1 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ Context a;
    public final /* synthetic */ lb1 b;

    public jb1(lb1 lb1Var, Context context) {
        this.b = lb1Var;
        this.a = context;
    }

    public final mb1 a(float f, float f2) {
        mb1 mb1Var;
        lb1 lb1Var = this.b;
        if (lb1Var.n != null) {
            int i = lb1Var.e;
            float measuredWidth = lb1Var.getMeasuredWidth() / 7.0f;
            float M = cn.M(52.0f);
            int M2 = cn.M(44.0f) / 2;
            int i2 = 0;
            for (int i3 = 0; i3 < lb1Var.d; i3++) {
                float f3 = (measuredWidth / 2.0f) + (i * measuredWidth);
                float M3 = (M / 2.0f) + (i2 * M) + cn.M(44.0f);
                float f4 = M2;
                if (f >= f3 - f4 && f <= f3 + f4 && f2 >= M3 - f4 && f2 <= M3 + f4 && (mb1Var = (mb1) lb1Var.n.get(i3, null)) != null) {
                    return mb1Var;
                }
                i++;
                if (i >= 7) {
                    i2++;
                    i = 0;
                }
            }
        }
        return null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        final mb1 a;
        hx5 hx5Var;
        super.onLongPress(motionEvent);
        lb1 lb1Var = this.b;
        ob1 ob1Var = lb1Var.y;
        if (ob1Var.i0 != 0 || cn.S1() || (a = a(motionEvent.getX(), motionEvent.getY())) == null) {
            return;
        }
        final byte b = 0;
        try {
            lb1Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        Bundle bundle = new Bundle();
        long j = ob1Var.y;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("start_from_date", a.h);
        bundle.putBoolean("need_remove_previous_same_chat_activity", false);
        yx1 yx1Var = new yx1(bundle);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 0, ob1Var.getResourceProvider(), ob1Var.getParentActivity());
        n9c.h(l8c.A8, ob1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        final byte b2 = 1;
        c8 c8Var = new c8(ob1Var.getParentActivity(), true, false);
        c8Var.k(xo6.M0(2131748704, null), R.drawable.msg_message, null);
        c8Var.setMinimumWidth(j38.p2);
        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: hb1
            public final /* synthetic */ jb1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                hx5 hx5Var2;
                hx5 hx5Var3;
                hx5 hx5Var4;
                hx5 hx5Var5;
                byte b3 = b;
                mb1 mb1Var = a;
                jb1 jb1Var = this.b;
                switch (b3) {
                    case 0:
                        ob1 ob1Var2 = jb1Var.b.y;
                        hx5Var2 = ((e) ob1Var2).parentLayout;
                        if (hx5Var2 != null) {
                            hx5Var3 = ((e) ob1Var2).parentLayout;
                            if (hx5Var3.getFragmentStack().size() >= 3) {
                                hx5Var4 = ((e) ob1Var2).parentLayout;
                                List fragmentStack = hx5Var4.getFragmentStack();
                                hx5Var5 = ((e) ob1Var2).parentLayout;
                                e eVar = (e) fragmentStack.get(hx5Var5.getFragmentStack().size() - 3);
                                if (eVar instanceof yx1) {
                                    cn.h3(new ky0(jb1Var, (yx1) eVar, mb1Var, (byte) 11), 300L);
                                }
                            }
                        }
                        ob1Var2.finishPreviewFragment();
                        break;
                    default:
                        ob1 ob1Var3 = jb1Var.b.y;
                        int i = mb1Var.h;
                        ob1Var3.U = i;
                        ob1Var3.T = i;
                        ob1Var3.K = true;
                        ob1Var3.K0();
                        ob1Var3.B0();
                        ob1Var3.finishPreviewFragment();
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        if (ob1Var.h0) {
            c8 c8Var2 = new c8(ob1Var.getParentActivity(), false, false);
            c8Var2.k(xo6.M0(2131745203, null), R.drawable.msg_select, null);
            c8Var2.setMinimumWidth(j38.p2);
            c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: hb1
                public final /* synthetic */ jb1 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    hx5 hx5Var2;
                    hx5 hx5Var3;
                    hx5 hx5Var4;
                    hx5 hx5Var5;
                    byte b3 = b2;
                    mb1 mb1Var = a;
                    jb1 jb1Var = this.b;
                    switch (b3) {
                        case 0:
                            ob1 ob1Var2 = jb1Var.b.y;
                            hx5Var2 = ((e) ob1Var2).parentLayout;
                            if (hx5Var2 != null) {
                                hx5Var3 = ((e) ob1Var2).parentLayout;
                                if (hx5Var3.getFragmentStack().size() >= 3) {
                                    hx5Var4 = ((e) ob1Var2).parentLayout;
                                    List fragmentStack = hx5Var4.getFragmentStack();
                                    hx5Var5 = ((e) ob1Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(hx5Var5.getFragmentStack().size() - 3);
                                    if (eVar instanceof yx1) {
                                        cn.h3(new ky0(jb1Var, (yx1) eVar, mb1Var, (byte) 11), 300L);
                                    }
                                }
                            }
                            ob1Var2.finishPreviewFragment();
                            break;
                        default:
                            ob1 ob1Var3 = jb1Var.b.y;
                            int i = mb1Var.h;
                            ob1Var3.U = i;
                            ob1Var3.T = i;
                            ob1Var3.K = true;
                            ob1Var3.K0();
                            ob1Var3.B0();
                            ob1Var3.finishPreviewFragment();
                            break;
                    }
                }
            });
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
            c8 c8Var3 = new c8(ob1Var.getParentActivity(), false, true);
            c8Var3.k(xo6.M0(2131752012, null), R.drawable.msg_delete, null);
            c8Var3.setMinimumWidth(j38.p2);
            c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: ib1
                public final /* synthetic */ jb1 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    hx5 hx5Var2;
                    hx5 hx5Var3;
                    hx5 hx5Var4;
                    byte b3 = b;
                    jb1 jb1Var = this.b;
                    switch (b3) {
                        case 0:
                            ob1 ob1Var2 = jb1Var.b.y;
                            hx5Var2 = ((e) ob1Var2).parentLayout;
                            if (hx5Var2.getFragmentStack().size() >= 3) {
                                hx5Var3 = ((e) ob1Var2).parentLayout;
                                List fragmentStack = hx5Var3.getFragmentStack();
                                hx5Var4 = ((e) ob1Var2).parentLayout;
                                e eVar = (e) fragmentStack.get(hx5Var4.getFragmentStack().size() - 3);
                                if (eVar instanceof yx1) {
                                    el.q(ob1Var2, 1, ob1Var2.getMessagesController().a2(Long.valueOf(ob1Var2.y)), null, false, new bm2(jb1Var, (yx1) eVar, (byte) 12), null);
                                }
                            }
                            ob1Var2.finishPreviewFragment();
                            break;
                        default:
                            jb1Var.b.y.finishPreviewFragment();
                            break;
                    }
                }
            });
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        ob1Var.w = new wb((byte) 4, this.a, this);
        ob1Var.w.setOnClickListener(new View.OnClickListener(this) { // from class: ib1
            public final /* synthetic */ jb1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                hx5 hx5Var2;
                hx5 hx5Var3;
                hx5 hx5Var4;
                byte b3 = b2;
                jb1 jb1Var = this.b;
                switch (b3) {
                    case 0:
                        ob1 ob1Var2 = jb1Var.b.y;
                        hx5Var2 = ((e) ob1Var2).parentLayout;
                        if (hx5Var2.getFragmentStack().size() >= 3) {
                            hx5Var3 = ((e) ob1Var2).parentLayout;
                            List fragmentStack = hx5Var3.getFragmentStack();
                            hx5Var4 = ((e) ob1Var2).parentLayout;
                            e eVar = (e) fragmentStack.get(hx5Var4.getFragmentStack().size() - 3);
                            if (eVar instanceof yx1) {
                                el.q(ob1Var2, 1, ob1Var2.getMessagesController().a2(Long.valueOf(ob1Var2.y)), null, false, new bm2(jb1Var, (yx1) eVar, (byte) 12), null);
                            }
                        }
                        ob1Var2.finishPreviewFragment();
                        break;
                    default:
                        jb1Var.b.y.finishPreviewFragment();
                        break;
                }
            }
        });
        ob1Var.w.setVisibility(8);
        ob1Var.w.setFitsSystemWindows(true);
        hx5Var = ((e) ob1Var).parentLayout;
        hx5Var.getOverlayContainerView().addView(ob1Var.w, mgf.c(-1.0f, -1));
        ob1Var.G0();
        ob1Var.presentFragmentAsPreviewWithMenu(yx1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        hx5 hx5Var;
        hx5 hx5Var2;
        hx5 hx5Var3;
        hx5 hx5Var4;
        hx5 hx5Var5;
        mb1 a;
        fi7 fi7Var;
        r39 r39Var;
        lb1 lb1Var = this.b;
        ob1 ob1Var = lb1Var.y;
        hx5Var = ((e) ob1Var).parentLayout;
        if (hx5Var != null) {
            if (((ob1Var.i0 == 1 && lb1Var.n != null) || ob1Var.j0 != null) && (a = a(motionEvent.getX(), motionEvent.getY())) != null && (fi7Var = a.a) != null && (r39Var = ob1Var.Q) != null) {
                if (ob1Var.j0 != null) {
                    lwb orCreateStoryViewer = ob1Var.getOrCreateStoryViewer();
                    Context context = lb1Var.getContext();
                    fi7 fi7Var2 = a.a;
                    TL_stories.StoryItem storyItem = fi7Var2.l;
                    int i1 = fi7Var2.i1();
                    mpb mpbVar = ob1Var.j0;
                    fxd fxdVar = ob1Var.k0;
                    orCreateStoryViewer.h = hwc.w0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(mpbVar.d));
                    orCreateStoryViewer.S0 = i1;
                    orCreateStoryViewer.K(context, storyItem, arrayList, 0, mpbVar, null, fxdVar, true);
                } else {
                    int i12 = fi7Var.i1();
                    int i = a.c;
                    a2b a2bVar = (a2b) r39Var.b;
                    p1b[] p1bVarArr = a2bVar.i1;
                    int i2 = -1;
                    for (int i3 = 0; i3 < p1bVarArr[0].a.size(); i3++) {
                        if (((fi7) p1bVarArr[0].a.get(i3)).i1() == i12) {
                            i2 = i3;
                        }
                    }
                    w0b Q = a2bVar.Q(0);
                    if (i2 < 0 || Q == null) {
                        a2bVar.B0(0, i12, i, true);
                    } else {
                        a2bVar.w();
                        Q.s.g1(i2, 0);
                    }
                    if (Q != null) {
                        Q.K = i12;
                        Q.L = false;
                    }
                    ob1Var.finishFragment();
                }
            }
            if (lb1Var.n != null) {
                if (ob1Var.K) {
                    mb1 a2 = a(motionEvent.getX(), motionEvent.getY());
                    if (a2 != null) {
                        ValueAnimator valueAnimator = ob1Var.V;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            ob1Var.V = null;
                        }
                        int i4 = ob1Var.T;
                        if (i4 == 0 && ob1Var.U == 0) {
                            int i5 = a2.h;
                            ob1Var.U = i5;
                            ob1Var.T = i5;
                        } else {
                            int i6 = a2.h;
                            int i7 = ob1Var.U;
                            if (i4 == i6) {
                                if (i7 == i6) {
                                    ob1Var.U = 0;
                                    ob1Var.T = 0;
                                } else {
                                    ob1Var.T = i7;
                                }
                            } else if (i7 == i6) {
                                ob1Var.U = i4;
                            } else if (i4 != i7) {
                                ob1Var.U = i6;
                                ob1Var.T = i6;
                            } else if (i6 > i7) {
                                ob1Var.U = i6;
                            } else {
                                ob1Var.T = i6;
                            }
                        }
                        ob1Var.K0();
                        ob1Var.B0();
                        return false;
                    }
                } else {
                    mb1 a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != null) {
                        hx5Var2 = ((e) ob1Var).parentLayout;
                        if (hx5Var2 != null) {
                            hx5Var3 = ((e) ob1Var).parentLayout;
                            if (hx5Var3.getFragmentStack().size() >= 2) {
                                hx5Var4 = ((e) ob1Var).parentLayout;
                                List fragmentStack = hx5Var4.getFragmentStack();
                                hx5Var5 = ((e) ob1Var).parentLayout;
                                e eVar = (e) fragmentStack.get(hx5Var5.getFragmentStack().size() - 2);
                                if (eVar instanceof yx1) {
                                    ob1Var.finishFragment();
                                    ((yx1) eVar).s8(a3.h);
                                    return false;
                                }
                            }
                        }
                    }
                    if (a3 != null && ob1Var.R != null) {
                        ob1Var.finishFragment();
                        ob1Var.R.s8(a3.h);
                    }
                }
            }
        }
        return false;
    }
}
