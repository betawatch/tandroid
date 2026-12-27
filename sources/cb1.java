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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cb1 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ Context a;
    public final /* synthetic */ eb1 b;

    public cb1(eb1 eb1Var, Context context) {
        this.b = eb1Var;
        this.a = context;
    }

    public final fb1 a(float f, float f2) {
        fb1 fb1Var;
        eb1 eb1Var = this.b;
        if (eb1Var.n != null) {
            int i = eb1Var.e;
            float measuredWidth = eb1Var.getMeasuredWidth() / 7.0f;
            float M = an.M(52.0f);
            int M2 = an.M(44.0f) / 2;
            int i2 = 0;
            for (int i3 = 0; i3 < eb1Var.d; i3++) {
                float f3 = (measuredWidth / 2.0f) + (i * measuredWidth);
                float M3 = (M / 2.0f) + (i2 * M) + an.M(44.0f);
                float f4 = M2;
                if (f >= f3 - f4 && f <= f3 + f4 && f2 >= M3 - f4 && f2 <= M3 + f4 && (fb1Var = (fb1) eb1Var.n.get(i3, null)) != null) {
                    return fb1Var;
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
        final fb1 a;
        ww5 ww5Var;
        super.onLongPress(motionEvent);
        eb1 eb1Var = this.b;
        hb1 hb1Var = eb1Var.y;
        if (hb1Var.i0 != 0 || an.S1() || (a = a(motionEvent.getX(), motionEvent.getY())) == null) {
            return;
        }
        final byte b = 0;
        try {
            eb1Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        Bundle bundle = new Bundle();
        long j = hb1Var.y;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("start_from_date", a.h);
        bundle.putBoolean("need_remove_previous_same_chat_activity", false);
        qx1 qx1Var = new qx1(bundle);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 0, hb1Var.getResourceProvider(), hb1Var.getParentActivity());
        hrd.h(fqd.A8, hb1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        final byte b2 = 1;
        c8 c8Var = new c8(hb1Var.getParentActivity(), true, false);
        c8Var.k(oo6.M0(2131748707, null), R.drawable.msg_message, null);
        c8Var.setMinimumWidth(q28.p2);
        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: ab1
            public final /* synthetic */ cb1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ww5 ww5Var2;
                ww5 ww5Var3;
                ww5 ww5Var4;
                ww5 ww5Var5;
                byte b3 = b;
                fb1 fb1Var = a;
                cb1 cb1Var = this.b;
                switch (b3) {
                    case 0:
                        hb1 hb1Var2 = cb1Var.b.y;
                        ww5Var2 = ((e) hb1Var2).parentLayout;
                        if (ww5Var2 != null) {
                            ww5Var3 = ((e) hb1Var2).parentLayout;
                            if (ww5Var3.getFragmentStack().size() >= 3) {
                                ww5Var4 = ((e) hb1Var2).parentLayout;
                                List fragmentStack = ww5Var4.getFragmentStack();
                                ww5Var5 = ((e) hb1Var2).parentLayout;
                                e eVar = (e) fragmentStack.get(ww5Var5.getFragmentStack().size() - 3);
                                if (eVar instanceof qx1) {
                                    an.i3(new fy0(cb1Var, (qx1) eVar, fb1Var, (byte) 11), 300L);
                                }
                            }
                        }
                        hb1Var2.finishPreviewFragment();
                        break;
                    default:
                        hb1 hb1Var3 = cb1Var.b.y;
                        int i = fb1Var.h;
                        hb1Var3.U = i;
                        hb1Var3.T = i;
                        hb1Var3.K = true;
                        hb1Var3.K0();
                        hb1Var3.B0();
                        hb1Var3.finishPreviewFragment();
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        if (hb1Var.h0) {
            c8 c8Var2 = new c8(hb1Var.getParentActivity(), false, false);
            c8Var2.k(oo6.M0(2131745206, null), R.drawable.msg_select, null);
            c8Var2.setMinimumWidth(q28.p2);
            c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ab1
                public final /* synthetic */ cb1 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ww5 ww5Var2;
                    ww5 ww5Var3;
                    ww5 ww5Var4;
                    ww5 ww5Var5;
                    byte b3 = b2;
                    fb1 fb1Var = a;
                    cb1 cb1Var = this.b;
                    switch (b3) {
                        case 0:
                            hb1 hb1Var2 = cb1Var.b.y;
                            ww5Var2 = ((e) hb1Var2).parentLayout;
                            if (ww5Var2 != null) {
                                ww5Var3 = ((e) hb1Var2).parentLayout;
                                if (ww5Var3.getFragmentStack().size() >= 3) {
                                    ww5Var4 = ((e) hb1Var2).parentLayout;
                                    List fragmentStack = ww5Var4.getFragmentStack();
                                    ww5Var5 = ((e) hb1Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(ww5Var5.getFragmentStack().size() - 3);
                                    if (eVar instanceof qx1) {
                                        an.i3(new fy0(cb1Var, (qx1) eVar, fb1Var, (byte) 11), 300L);
                                    }
                                }
                            }
                            hb1Var2.finishPreviewFragment();
                            break;
                        default:
                            hb1 hb1Var3 = cb1Var.b.y;
                            int i = fb1Var.h;
                            hb1Var3.U = i;
                            hb1Var3.T = i;
                            hb1Var3.K = true;
                            hb1Var3.K0();
                            hb1Var3.B0();
                            hb1Var3.finishPreviewFragment();
                            break;
                    }
                }
            });
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
            c8 c8Var3 = new c8(hb1Var.getParentActivity(), false, true);
            c8Var3.k(oo6.M0(2131752012, null), R.drawable.msg_delete, null);
            c8Var3.setMinimumWidth(q28.p2);
            c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: bb1
                public final /* synthetic */ cb1 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ww5 ww5Var2;
                    ww5 ww5Var3;
                    ww5 ww5Var4;
                    byte b3 = b;
                    cb1 cb1Var = this.b;
                    switch (b3) {
                        case 0:
                            hb1 hb1Var2 = cb1Var.b.y;
                            ww5Var2 = ((e) hb1Var2).parentLayout;
                            if (ww5Var2.getFragmentStack().size() >= 3) {
                                ww5Var3 = ((e) hb1Var2).parentLayout;
                                List fragmentStack = ww5Var3.getFragmentStack();
                                ww5Var4 = ((e) hb1Var2).parentLayout;
                                e eVar = (e) fragmentStack.get(ww5Var4.getFragmentStack().size() - 3);
                                if (eVar instanceof qx1) {
                                    dl.q(hb1Var2, 1, hb1Var2.getMessagesController().b2(Long.valueOf(hb1Var2.y)), null, false, new rl2(cb1Var, (qx1) eVar, (byte) 12), null);
                                }
                            }
                            hb1Var2.finishPreviewFragment();
                            break;
                        default:
                            cb1Var.b.y.finishPreviewFragment();
                            break;
                    }
                }
            });
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        hb1Var.w = new wb((byte) 4, this.a, this);
        hb1Var.w.setOnClickListener(new View.OnClickListener(this) { // from class: bb1
            public final /* synthetic */ cb1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ww5 ww5Var2;
                ww5 ww5Var3;
                ww5 ww5Var4;
                byte b3 = b2;
                cb1 cb1Var = this.b;
                switch (b3) {
                    case 0:
                        hb1 hb1Var2 = cb1Var.b.y;
                        ww5Var2 = ((e) hb1Var2).parentLayout;
                        if (ww5Var2.getFragmentStack().size() >= 3) {
                            ww5Var3 = ((e) hb1Var2).parentLayout;
                            List fragmentStack = ww5Var3.getFragmentStack();
                            ww5Var4 = ((e) hb1Var2).parentLayout;
                            e eVar = (e) fragmentStack.get(ww5Var4.getFragmentStack().size() - 3);
                            if (eVar instanceof qx1) {
                                dl.q(hb1Var2, 1, hb1Var2.getMessagesController().b2(Long.valueOf(hb1Var2.y)), null, false, new rl2(cb1Var, (qx1) eVar, (byte) 12), null);
                            }
                        }
                        hb1Var2.finishPreviewFragment();
                        break;
                    default:
                        cb1Var.b.y.finishPreviewFragment();
                        break;
                }
            }
        });
        hb1Var.w.setVisibility(8);
        hb1Var.w.setFitsSystemWindows(true);
        ww5Var = ((e) hb1Var).parentLayout;
        ww5Var.getOverlayContainerView().addView(hb1Var.w, hyg.c(-1.0f, -1));
        hb1Var.G0();
        hb1Var.presentFragmentAsPreviewWithMenu(qx1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ww5 ww5Var;
        ww5 ww5Var2;
        ww5 ww5Var3;
        ww5 ww5Var4;
        ww5 ww5Var5;
        fb1 a;
        hh7 hh7Var;
        zk8 zk8Var;
        eb1 eb1Var = this.b;
        hb1 hb1Var = eb1Var.y;
        ww5Var = ((e) hb1Var).parentLayout;
        if (ww5Var != null) {
            if (((hb1Var.i0 == 1 && eb1Var.n != null) || hb1Var.j0 != null) && (a = a(motionEvent.getX(), motionEvent.getY())) != null && (hh7Var = a.a) != null && (zk8Var = hb1Var.Q) != null) {
                if (hb1Var.j0 != null) {
                    gvb orCreateStoryViewer = hb1Var.getOrCreateStoryViewer();
                    Context context = eb1Var.getContext();
                    hh7 hh7Var2 = a.a;
                    TL_stories.StoryItem storyItem = hh7Var2.l;
                    int i1 = hh7Var2.i1();
                    gob gobVar = hb1Var.j0;
                    xef xefVar = hb1Var.k0;
                    orCreateStoryViewer.h = aee.w0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(gobVar.d));
                    orCreateStoryViewer.S0 = i1;
                    orCreateStoryViewer.K(context, storyItem, arrayList, 0, gobVar, null, xefVar, true);
                } else {
                    int i12 = hh7Var.i1();
                    int i = a.c;
                    t0b t0bVar = (t0b) zk8Var.b;
                    i0b[] i0bVarArr = t0bVar.i1;
                    int i2 = -1;
                    for (int i3 = 0; i3 < i0bVarArr[0].a.size(); i3++) {
                        if (((hh7) i0bVarArr[0].a.get(i3)).i1() == i12) {
                            i2 = i3;
                        }
                    }
                    pza Q = t0bVar.Q(0);
                    if (i2 < 0 || Q == null) {
                        t0bVar.B0(0, i12, i, true);
                    } else {
                        t0bVar.w();
                        Q.s.g1(i2, 0);
                    }
                    if (Q != null) {
                        Q.K = i12;
                        Q.L = false;
                    }
                    hb1Var.finishFragment();
                }
            }
            if (eb1Var.n != null) {
                if (hb1Var.K) {
                    fb1 a2 = a(motionEvent.getX(), motionEvent.getY());
                    if (a2 != null) {
                        ValueAnimator valueAnimator = hb1Var.V;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            hb1Var.V = null;
                        }
                        int i4 = hb1Var.T;
                        if (i4 == 0 && hb1Var.U == 0) {
                            int i5 = a2.h;
                            hb1Var.U = i5;
                            hb1Var.T = i5;
                        } else {
                            int i6 = a2.h;
                            int i7 = hb1Var.U;
                            if (i4 == i6) {
                                if (i7 == i6) {
                                    hb1Var.U = 0;
                                    hb1Var.T = 0;
                                } else {
                                    hb1Var.T = i7;
                                }
                            } else if (i7 == i6) {
                                hb1Var.U = i4;
                            } else if (i4 != i7) {
                                hb1Var.U = i6;
                                hb1Var.T = i6;
                            } else if (i6 > i7) {
                                hb1Var.U = i6;
                            } else {
                                hb1Var.T = i6;
                            }
                        }
                        hb1Var.K0();
                        hb1Var.B0();
                        return false;
                    }
                } else {
                    fb1 a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != null) {
                        ww5Var2 = ((e) hb1Var).parentLayout;
                        if (ww5Var2 != null) {
                            ww5Var3 = ((e) hb1Var).parentLayout;
                            if (ww5Var3.getFragmentStack().size() >= 2) {
                                ww5Var4 = ((e) hb1Var).parentLayout;
                                List fragmentStack = ww5Var4.getFragmentStack();
                                ww5Var5 = ((e) hb1Var).parentLayout;
                                e eVar = (e) fragmentStack.get(ww5Var5.getFragmentStack().size() - 2);
                                if (eVar instanceof qx1) {
                                    hb1Var.finishFragment();
                                    ((qx1) eVar).w8(a3.h);
                                    return false;
                                }
                            }
                        }
                    }
                    if (a3 != null && hb1Var.R != null) {
                        hb1Var.finishFragment();
                        hb1Var.R.w8(a3.h);
                    }
                }
            }
        }
        return false;
    }
}
