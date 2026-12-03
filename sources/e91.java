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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class e91 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ Context a;
    public final /* synthetic */ g91 b;

    public e91(g91 g91Var, Context context) {
        this.b = g91Var;
        this.a = context;
    }

    public final h91 a(float f, float f2) {
        h91 h91Var;
        g91 g91Var = this.b;
        if (g91Var.n != null) {
            int i = g91Var.e;
            float measuredWidth = g91Var.getMeasuredWidth() / 7.0f;
            float M = ol.M(52.0f);
            int M2 = ol.M(44.0f) / 2;
            int i2 = 0;
            for (int i3 = 0; i3 < g91Var.d; i3++) {
                float f3 = (measuredWidth / 2.0f) + (i * measuredWidth);
                float M3 = (M / 2.0f) + (i2 * M) + ol.M(44.0f);
                float f4 = M2;
                if (f >= f3 - f4 && f <= f3 + f4 && f2 >= M3 - f4 && f2 <= M3 + f4 && (h91Var = (h91) g91Var.n.get(i3, null)) != null) {
                    return h91Var;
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
        final h91 a;
        qo5 qo5Var;
        super.onLongPress(motionEvent);
        g91 g91Var = this.b;
        j91 j91Var = g91Var.y;
        if (j91Var.f0 != 0 || ol.P1() || (a = a(motionEvent.getX(), motionEvent.getY())) == null) {
            return;
        }
        final byte b = 0;
        try {
            g91Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        Bundle bundle = new Bundle();
        long j = j91Var.y;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("start_from_date", a.h);
        bundle.putBoolean("need_remove_previous_same_chat_activity", false);
        bw1 bw1Var = new bw1(bundle);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 0, j91Var.getResourceProvider(), j91Var.getParentActivity());
        uub.h(wtb.G8, j91Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        final byte b2 = 1;
        a8 a8Var = new a8(j91Var.getParentActivity(), true, false);
        a8Var.j(of6.M0(2131748811, null), R.drawable.msg_message, null);
        a8Var.setMinimumWidth(ds7.p2);
        a8Var.setOnClickListener(new View.OnClickListener(this) { // from class: c91
            public final /* synthetic */ e91 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                qo5 qo5Var2;
                qo5 qo5Var3;
                qo5 qo5Var4;
                qo5 qo5Var5;
                byte b3 = b;
                h91 h91Var = a;
                e91 e91Var = this.b;
                switch (b3) {
                    case 0:
                        j91 j91Var2 = e91Var.b.y;
                        qo5Var2 = ((e) j91Var2).parentLayout;
                        if (qo5Var2 != null) {
                            qo5Var3 = ((e) j91Var2).parentLayout;
                            if (qo5Var3.getFragmentStack().size() >= 3) {
                                qo5Var4 = ((e) j91Var2).parentLayout;
                                List fragmentStack = qo5Var4.getFragmentStack();
                                qo5Var5 = ((e) j91Var2).parentLayout;
                                e eVar = (e) fragmentStack.get(qo5Var5.getFragmentStack().size() - 3);
                                if (eVar instanceof bw1) {
                                    ol.e3(new rv0(e91Var, (bw1) eVar, h91Var, (byte) 12), 300L);
                                }
                            }
                        }
                        j91Var2.finishPreviewFragment();
                        break;
                    default:
                        j91 j91Var3 = e91Var.b.y;
                        int i = h91Var.h;
                        j91Var3.R = i;
                        j91Var3.Q = i;
                        j91Var3.H = true;
                        j91Var3.C0();
                        j91Var3.t0();
                        j91Var3.finishPreviewFragment();
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
        if (j91Var.e0) {
            a8 a8Var2 = new a8(j91Var.getParentActivity(), false, false);
            a8Var2.j(of6.M0(2131745365, null), R.drawable.msg_select, null);
            a8Var2.setMinimumWidth(ds7.p2);
            a8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: c91
                public final /* synthetic */ e91 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    qo5 qo5Var2;
                    qo5 qo5Var3;
                    qo5 qo5Var4;
                    qo5 qo5Var5;
                    byte b3 = b2;
                    h91 h91Var = a;
                    e91 e91Var = this.b;
                    switch (b3) {
                        case 0:
                            j91 j91Var2 = e91Var.b.y;
                            qo5Var2 = ((e) j91Var2).parentLayout;
                            if (qo5Var2 != null) {
                                qo5Var3 = ((e) j91Var2).parentLayout;
                                if (qo5Var3.getFragmentStack().size() >= 3) {
                                    qo5Var4 = ((e) j91Var2).parentLayout;
                                    List fragmentStack = qo5Var4.getFragmentStack();
                                    qo5Var5 = ((e) j91Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(qo5Var5.getFragmentStack().size() - 3);
                                    if (eVar instanceof bw1) {
                                        ol.e3(new rv0(e91Var, (bw1) eVar, h91Var, (byte) 12), 300L);
                                    }
                                }
                            }
                            j91Var2.finishPreviewFragment();
                            break;
                        default:
                            j91 j91Var3 = e91Var.b.y;
                            int i = h91Var.h;
                            j91Var3.R = i;
                            j91Var3.Q = i;
                            j91Var3.H = true;
                            j91Var3.C0();
                            j91Var3.t0();
                            j91Var3.finishPreviewFragment();
                            break;
                    }
                }
            });
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
            a8 a8Var3 = new a8(j91Var.getParentActivity(), false, true);
            a8Var3.j(of6.M0(2131752046, null), R.drawable.msg_delete, null);
            a8Var3.setMinimumWidth(ds7.p2);
            a8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: d91
                public final /* synthetic */ e91 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    qo5 qo5Var2;
                    qo5 qo5Var3;
                    qo5 qo5Var4;
                    byte b3 = b;
                    e91 e91Var = this.b;
                    switch (b3) {
                        case 0:
                            j91 j91Var2 = e91Var.b.y;
                            qo5Var2 = ((e) j91Var2).parentLayout;
                            if (qo5Var2.getFragmentStack().size() >= 3) {
                                qo5Var3 = ((e) j91Var2).parentLayout;
                                List fragmentStack = qo5Var3.getFragmentStack();
                                qo5Var4 = ((e) j91Var2).parentLayout;
                                e eVar = (e) fragmentStack.get(qo5Var4.getFragmentStack().size() - 3);
                                if (eVar instanceof bw1) {
                                    qj.q(j91Var2, 1, j91Var2.getMessagesController().X1(Long.valueOf(j91Var2.y)), null, false, new aj2(e91Var, (bw1) eVar, false, (byte) 13), null);
                                }
                            }
                            j91Var2.finishPreviewFragment();
                            break;
                        default:
                            e91Var.b.y.finishPreviewFragment();
                            break;
                    }
                }
            });
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        j91Var.w = new tb((byte) 4, this.a, this);
        j91Var.w.setOnClickListener(new View.OnClickListener(this) { // from class: d91
            public final /* synthetic */ e91 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                qo5 qo5Var2;
                qo5 qo5Var3;
                qo5 qo5Var4;
                byte b3 = b2;
                e91 e91Var = this.b;
                switch (b3) {
                    case 0:
                        j91 j91Var2 = e91Var.b.y;
                        qo5Var2 = ((e) j91Var2).parentLayout;
                        if (qo5Var2.getFragmentStack().size() >= 3) {
                            qo5Var3 = ((e) j91Var2).parentLayout;
                            List fragmentStack = qo5Var3.getFragmentStack();
                            qo5Var4 = ((e) j91Var2).parentLayout;
                            e eVar = (e) fragmentStack.get(qo5Var4.getFragmentStack().size() - 3);
                            if (eVar instanceof bw1) {
                                qj.q(j91Var2, 1, j91Var2.getMessagesController().X1(Long.valueOf(j91Var2.y)), null, false, new aj2(e91Var, (bw1) eVar, false, (byte) 13), null);
                            }
                        }
                        j91Var2.finishPreviewFragment();
                        break;
                    default:
                        e91Var.b.y.finishPreviewFragment();
                        break;
                }
            }
        });
        j91Var.w.setVisibility(8);
        j91Var.w.setFitsSystemWindows(true);
        qo5Var = ((e) j91Var).parentLayout;
        qo5Var.getOverlayContainerView().addView(j91Var.w, sye.c(-1.0f, -1));
        j91Var.y0();
        j91Var.presentFragmentAsPreviewWithMenu(bw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        qo5 qo5Var;
        qo5 qo5Var2;
        qo5 qo5Var3;
        qo5 qo5Var4;
        qo5 qo5Var5;
        h91 a;
        s87 s87Var;
        u59 u59Var;
        g91 g91Var = this.b;
        j91 j91Var = g91Var.y;
        qo5Var = ((e) j91Var).parentLayout;
        if (qo5Var != null) {
            if (((j91Var.f0 == 1 && g91Var.n != null) || j91Var.g0 != null) && (a = a(motionEvent.getX(), motionEvent.getY())) != null && (s87Var = a.a) != null && (u59Var = j91Var.N) != null) {
                if (j91Var.g0 != null) {
                    gib orCreateStoryViewer = j91Var.getOrCreateStoryViewer();
                    Context context = g91Var.getContext();
                    s87 s87Var2 = a.a;
                    TL_stories.StoryItem storyItem = s87Var2.l;
                    int e1 = s87Var2.e1();
                    pbb pbbVar = j91Var.g0;
                    rfd rfdVar = j91Var.h0;
                    orCreateStoryViewer.h = xgc.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(pbbVar.d));
                    orCreateStoryViewer.P0 = e1;
                    orCreateStoryViewer.K(context, storyItem, arrayList, 0, pbbVar, null, rfdVar, true);
                } else {
                    int e12 = s87Var.e1();
                    int i = a.c;
                    toa toaVar = (toa) u59Var.b;
                    ioa[] ioaVarArr = toaVar.w1;
                    int i2 = -1;
                    for (int i3 = 0; i3 < ioaVarArr[0].a.size(); i3++) {
                        if (((s87) ioaVarArr[0].a.get(i3)).e1() == e12) {
                            i2 = i3;
                        }
                    }
                    nna P = toaVar.P(0);
                    if (i2 < 0 || P == null) {
                        toaVar.v0(0, e12, i, true);
                    } else {
                        P.x.g1(i2, 0);
                    }
                    if (P != null) {
                        P.J = e12;
                        P.K = false;
                    }
                    j91Var.finishFragment();
                }
            }
            if (g91Var.n != null) {
                if (j91Var.H) {
                    h91 a2 = a(motionEvent.getX(), motionEvent.getY());
                    if (a2 != null) {
                        ValueAnimator valueAnimator = j91Var.S;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            j91Var.S = null;
                        }
                        int i4 = j91Var.Q;
                        if (i4 == 0 && j91Var.R == 0) {
                            int i5 = a2.h;
                            j91Var.R = i5;
                            j91Var.Q = i5;
                        } else {
                            int i6 = a2.h;
                            int i7 = j91Var.R;
                            if (i4 == i6) {
                                if (i7 == i6) {
                                    j91Var.R = 0;
                                    j91Var.Q = 0;
                                } else {
                                    j91Var.Q = i7;
                                }
                            } else if (i7 == i6) {
                                j91Var.R = i4;
                            } else if (i4 != i7) {
                                j91Var.R = i6;
                                j91Var.Q = i6;
                            } else if (i6 > i7) {
                                j91Var.R = i6;
                            } else {
                                j91Var.Q = i6;
                            }
                        }
                        j91Var.C0();
                        j91Var.t0();
                        return false;
                    }
                } else {
                    h91 a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != null) {
                        qo5Var2 = ((e) j91Var).parentLayout;
                        if (qo5Var2 != null) {
                            qo5Var3 = ((e) j91Var).parentLayout;
                            if (qo5Var3.getFragmentStack().size() >= 2) {
                                qo5Var4 = ((e) j91Var).parentLayout;
                                List fragmentStack = qo5Var4.getFragmentStack();
                                qo5Var5 = ((e) j91Var).parentLayout;
                                e eVar = (e) fragmentStack.get(qo5Var5.getFragmentStack().size() - 2);
                                if (eVar instanceof bw1) {
                                    j91Var.finishFragment();
                                    ((bw1) eVar).l8(a3.h);
                                    return false;
                                }
                            }
                        }
                    }
                    if (a3 != null && j91Var.O != null) {
                        j91Var.finishFragment();
                        j91Var.O.l8(a3.h);
                    }
                }
            }
        }
        return false;
    }
}
