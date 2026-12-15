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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class t91 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ Context a;
    public final /* synthetic */ v91 b;

    public t91(v91 v91Var, Context context) {
        this.b = v91Var;
        this.a = context;
    }

    public final w91 a(float f, float f2) {
        w91 w91Var;
        v91 v91Var = this.b;
        if (v91Var.n != null) {
            int i = v91Var.e;
            float measuredWidth = v91Var.getMeasuredWidth() / 7.0f;
            float M = bm.M(52.0f);
            int M2 = bm.M(44.0f) / 2;
            int i2 = 0;
            for (int i3 = 0; i3 < v91Var.d; i3++) {
                float f3 = (measuredWidth / 2.0f) + (i * measuredWidth);
                float M3 = (M / 2.0f) + (i2 * M) + bm.M(44.0f);
                float f4 = M2;
                if (f >= f3 - f4 && f <= f3 + f4 && f2 >= M3 - f4 && f2 <= M3 + f4 && (w91Var = (w91) v91Var.n.get(i3, null)) != null) {
                    return w91Var;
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
        final w91 a;
        ir5 ir5Var;
        super.onLongPress(motionEvent);
        v91 v91Var = this.b;
        y91 y91Var = v91Var.y;
        if (y91Var.f0 != 0 || bm.R1() || (a = a(motionEvent.getX(), motionEvent.getY())) == null) {
            return;
        }
        final byte b = 0;
        try {
            v91Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        Bundle bundle = new Bundle();
        long j = y91Var.y;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("start_from_date", a.h);
        bundle.putBoolean("need_remove_previous_same_chat_activity", false);
        gw1 gw1Var = new gw1(bundle);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 0, y91Var.getResourceProvider(), y91Var.getParentActivity());
        izb.h(gyb.A8, y91Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        final byte b2 = 1;
        c8 c8Var = new c8(y91Var.getParentActivity(), true, false);
        c8Var.k(ki6.M0(2131748786, null), R.drawable.msg_message, null);
        c8Var.setMinimumWidth(uv7.p2);
        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: r91
            public final /* synthetic */ t91 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ir5 ir5Var2;
                ir5 ir5Var3;
                ir5 ir5Var4;
                ir5 ir5Var5;
                byte b3 = b;
                w91 w91Var = a;
                t91 t91Var = this.b;
                switch (b3) {
                    case 0:
                        y91 y91Var2 = t91Var.b.y;
                        ir5Var2 = ((e) y91Var2).parentLayout;
                        if (ir5Var2 != null) {
                            ir5Var3 = ((e) y91Var2).parentLayout;
                            if (ir5Var3.getFragmentStack().size() >= 3) {
                                ir5Var4 = ((e) y91Var2).parentLayout;
                                List fragmentStack = ir5Var4.getFragmentStack();
                                ir5Var5 = ((e) y91Var2).parentLayout;
                                e eVar = (e) fragmentStack.get(ir5Var5.getFragmentStack().size() - 3);
                                if (eVar instanceof gw1) {
                                    bm.g3(new xw0(t91Var, (gw1) eVar, w91Var, (byte) 11), 300L);
                                }
                            }
                        }
                        y91Var2.finishPreviewFragment();
                        break;
                    default:
                        y91 y91Var3 = t91Var.b.y;
                        int i = w91Var.h;
                        y91Var3.R = i;
                        y91Var3.Q = i;
                        y91Var3.H = true;
                        y91Var3.D0();
                        y91Var3.u0();
                        y91Var3.finishPreviewFragment();
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        if (y91Var.e0) {
            c8 c8Var2 = new c8(y91Var.getParentActivity(), false, false);
            c8Var2.k(ki6.M0(2131745284, null), R.drawable.msg_select, null);
            c8Var2.setMinimumWidth(uv7.p2);
            c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: r91
                public final /* synthetic */ t91 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ir5 ir5Var2;
                    ir5 ir5Var3;
                    ir5 ir5Var4;
                    ir5 ir5Var5;
                    byte b3 = b2;
                    w91 w91Var = a;
                    t91 t91Var = this.b;
                    switch (b3) {
                        case 0:
                            y91 y91Var2 = t91Var.b.y;
                            ir5Var2 = ((e) y91Var2).parentLayout;
                            if (ir5Var2 != null) {
                                ir5Var3 = ((e) y91Var2).parentLayout;
                                if (ir5Var3.getFragmentStack().size() >= 3) {
                                    ir5Var4 = ((e) y91Var2).parentLayout;
                                    List fragmentStack = ir5Var4.getFragmentStack();
                                    ir5Var5 = ((e) y91Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(ir5Var5.getFragmentStack().size() - 3);
                                    if (eVar instanceof gw1) {
                                        bm.g3(new xw0(t91Var, (gw1) eVar, w91Var, (byte) 11), 300L);
                                    }
                                }
                            }
                            y91Var2.finishPreviewFragment();
                            break;
                        default:
                            y91 y91Var3 = t91Var.b.y;
                            int i = w91Var.h;
                            y91Var3.R = i;
                            y91Var3.Q = i;
                            y91Var3.H = true;
                            y91Var3.D0();
                            y91Var3.u0();
                            y91Var3.finishPreviewFragment();
                            break;
                    }
                }
            });
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
            c8 c8Var3 = new c8(y91Var.getParentActivity(), false, true);
            c8Var3.k(ki6.M0(2131752048, null), R.drawable.msg_delete, null);
            c8Var3.setMinimumWidth(uv7.p2);
            c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: s91
                public final /* synthetic */ t91 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ir5 ir5Var2;
                    ir5 ir5Var3;
                    ir5 ir5Var4;
                    byte b3 = b;
                    t91 t91Var = this.b;
                    switch (b3) {
                        case 0:
                            y91 y91Var2 = t91Var.b.y;
                            ir5Var2 = ((e) y91Var2).parentLayout;
                            if (ir5Var2.getFragmentStack().size() >= 3) {
                                ir5Var3 = ((e) y91Var2).parentLayout;
                                List fragmentStack = ir5Var3.getFragmentStack();
                                ir5Var4 = ((e) y91Var2).parentLayout;
                                e eVar = (e) fragmentStack.get(ir5Var4.getFragmentStack().size() - 3);
                                if (eVar instanceof gw1) {
                                    dk.q(y91Var2, 1, y91Var2.getMessagesController().X1(Long.valueOf(y91Var2.y)), null, false, new vj2(t91Var, (gw1) eVar, false, (byte) 12), null);
                                }
                            }
                            y91Var2.finishPreviewFragment();
                            break;
                        default:
                            t91Var.b.y.finishPreviewFragment();
                            break;
                    }
                }
            });
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        y91Var.w = new wb((byte) 4, this.a, this);
        y91Var.w.setOnClickListener(new View.OnClickListener(this) { // from class: s91
            public final /* synthetic */ t91 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ir5 ir5Var2;
                ir5 ir5Var3;
                ir5 ir5Var4;
                byte b3 = b2;
                t91 t91Var = this.b;
                switch (b3) {
                    case 0:
                        y91 y91Var2 = t91Var.b.y;
                        ir5Var2 = ((e) y91Var2).parentLayout;
                        if (ir5Var2.getFragmentStack().size() >= 3) {
                            ir5Var3 = ((e) y91Var2).parentLayout;
                            List fragmentStack = ir5Var3.getFragmentStack();
                            ir5Var4 = ((e) y91Var2).parentLayout;
                            e eVar = (e) fragmentStack.get(ir5Var4.getFragmentStack().size() - 3);
                            if (eVar instanceof gw1) {
                                dk.q(y91Var2, 1, y91Var2.getMessagesController().X1(Long.valueOf(y91Var2.y)), null, false, new vj2(t91Var, (gw1) eVar, false, (byte) 12), null);
                            }
                        }
                        y91Var2.finishPreviewFragment();
                        break;
                    default:
                        t91Var.b.y.finishPreviewFragment();
                        break;
                }
            }
        });
        y91Var.w.setVisibility(8);
        y91Var.w.setFitsSystemWindows(true);
        ir5Var = ((e) y91Var).parentLayout;
        ir5Var.getOverlayContainerView().addView(y91Var.w, l3f.c(-1.0f, -1));
        y91Var.z0();
        y91Var.presentFragmentAsPreviewWithMenu(gw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ir5 ir5Var;
        ir5 ir5Var2;
        ir5 ir5Var3;
        ir5 ir5Var4;
        ir5 ir5Var5;
        w91 a;
        db7 db7Var;
        c09 c09Var;
        v91 v91Var = this.b;
        y91 y91Var = v91Var.y;
        ir5Var = ((e) y91Var).parentLayout;
        if (ir5Var != null) {
            if (((y91Var.f0 == 1 && v91Var.n != null) || y91Var.g0 != null) && (a = a(motionEvent.getX(), motionEvent.getY())) != null && (db7Var = a.a) != null && (c09Var = y91Var.N) != null) {
                if (y91Var.g0 != null) {
                    smb orCreateStoryViewer = y91Var.getOrCreateStoryViewer();
                    Context context = v91Var.getContext();
                    db7 db7Var2 = a.a;
                    TL_stories.StoryItem storyItem = db7Var2.l;
                    int f1 = db7Var2.f1();
                    xfb xfbVar = y91Var.g0;
                    ekd ekdVar = y91Var.h0;
                    orCreateStoryViewer.h = ilc.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(xfbVar.d));
                    orCreateStoryViewer.P0 = f1;
                    orCreateStoryViewer.K(context, storyItem, arrayList, 0, xfbVar, null, ekdVar, true);
                } else {
                    int f12 = db7Var.f1();
                    int i = a.c;
                    tsa tsaVar = (tsa) c09Var.b;
                    isa[] isaVarArr = tsaVar.w1;
                    int i2 = -1;
                    for (int i3 = 0; i3 < isaVarArr[0].a.size(); i3++) {
                        if (((db7) isaVarArr[0].a.get(i3)).f1() == f12) {
                            i2 = i3;
                        }
                    }
                    nra R = tsaVar.R(0);
                    if (i2 < 0 || R == null) {
                        tsaVar.z0(0, f12, i, true);
                    } else {
                        R.x.g1(i2, 0);
                    }
                    if (R != null) {
                        R.J = f12;
                        R.K = false;
                    }
                    y91Var.finishFragment();
                }
            }
            if (v91Var.n != null) {
                if (y91Var.H) {
                    w91 a2 = a(motionEvent.getX(), motionEvent.getY());
                    if (a2 != null) {
                        ValueAnimator valueAnimator = y91Var.S;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            y91Var.S = null;
                        }
                        int i4 = y91Var.Q;
                        if (i4 == 0 && y91Var.R == 0) {
                            int i5 = a2.h;
                            y91Var.R = i5;
                            y91Var.Q = i5;
                        } else {
                            int i6 = a2.h;
                            int i7 = y91Var.R;
                            if (i4 == i6) {
                                if (i7 == i6) {
                                    y91Var.R = 0;
                                    y91Var.Q = 0;
                                } else {
                                    y91Var.Q = i7;
                                }
                            } else if (i7 == i6) {
                                y91Var.R = i4;
                            } else if (i4 != i7) {
                                y91Var.R = i6;
                                y91Var.Q = i6;
                            } else if (i6 > i7) {
                                y91Var.R = i6;
                            } else {
                                y91Var.Q = i6;
                            }
                        }
                        y91Var.D0();
                        y91Var.u0();
                        return false;
                    }
                } else {
                    w91 a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != null) {
                        ir5Var2 = ((e) y91Var).parentLayout;
                        if (ir5Var2 != null) {
                            ir5Var3 = ((e) y91Var).parentLayout;
                            if (ir5Var3.getFragmentStack().size() >= 2) {
                                ir5Var4 = ((e) y91Var).parentLayout;
                                List fragmentStack = ir5Var4.getFragmentStack();
                                ir5Var5 = ((e) y91Var).parentLayout;
                                e eVar = (e) fragmentStack.get(ir5Var5.getFragmentStack().size() - 2);
                                if (eVar instanceof gw1) {
                                    y91Var.finishFragment();
                                    ((gw1) eVar).i8(a3.h);
                                    return false;
                                }
                            }
                        }
                    }
                    if (a3 != null && y91Var.O != null) {
                        y91Var.finishFragment();
                        y91Var.O.i8(a3.h);
                    }
                }
            }
        }
        return false;
    }
}
