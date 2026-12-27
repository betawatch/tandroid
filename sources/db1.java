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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class db1 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ Context a;
    public final /* synthetic */ fb1 b;

    public db1(fb1 fb1Var, Context context) {
        this.b = fb1Var;
        this.a = context;
    }

    public final gb1 a(float f, float f2) {
        gb1 gb1Var;
        fb1 fb1Var = this.b;
        if (fb1Var.n != null) {
            int i = fb1Var.e;
            float measuredWidth = fb1Var.getMeasuredWidth() / 7.0f;
            float M = an.M(52.0f);
            int M2 = an.M(44.0f) / 2;
            int i2 = 0;
            for (int i3 = 0; i3 < fb1Var.d; i3++) {
                float f3 = (measuredWidth / 2.0f) + (i * measuredWidth);
                float M3 = (M / 2.0f) + (i2 * M) + an.M(44.0f);
                float f4 = M2;
                if (f >= f3 - f4 && f <= f3 + f4 && f2 >= M3 - f4 && f2 <= M3 + f4 && (gb1Var = (gb1) fb1Var.n.get(i3, null)) != null) {
                    return gb1Var;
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
        final gb1 a;
        yw5 yw5Var;
        super.onLongPress(motionEvent);
        fb1 fb1Var = this.b;
        ib1 ib1Var = fb1Var.y;
        if (ib1Var.i0 != 0 || an.S1() || (a = a(motionEvent.getX(), motionEvent.getY())) == null) {
            return;
        }
        final byte b = 0;
        try {
            fb1Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        Bundle bundle = new Bundle();
        long j = ib1Var.y;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("start_from_date", a.h);
        bundle.putBoolean("need_remove_previous_same_chat_activity", false);
        rx1 rx1Var = new rx1(bundle);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 0, ib1Var.getResourceProvider(), ib1Var.getParentActivity());
        qsd.h(ord.A8, ib1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        final byte b2 = 1;
        c8 c8Var = new c8(ib1Var.getParentActivity(), true, false);
        c8Var.k(qo6.M0(2131748707, null), R.drawable.msg_message, null);
        c8Var.setMinimumWidth(e38.p2);
        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: bb1
            public final /* synthetic */ db1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                yw5 yw5Var2;
                yw5 yw5Var3;
                yw5 yw5Var4;
                yw5 yw5Var5;
                byte b3 = b;
                gb1 gb1Var = a;
                db1 db1Var = this.b;
                switch (b3) {
                    case 0:
                        ib1 ib1Var2 = db1Var.b.y;
                        yw5Var2 = ((e) ib1Var2).parentLayout;
                        if (yw5Var2 != null) {
                            yw5Var3 = ((e) ib1Var2).parentLayout;
                            if (yw5Var3.getFragmentStack().size() >= 3) {
                                yw5Var4 = ((e) ib1Var2).parentLayout;
                                List fragmentStack = yw5Var4.getFragmentStack();
                                yw5Var5 = ((e) ib1Var2).parentLayout;
                                e eVar = (e) fragmentStack.get(yw5Var5.getFragmentStack().size() - 3);
                                if (eVar instanceof rx1) {
                                    an.i3(new fy0(db1Var, (rx1) eVar, gb1Var, (byte) 11), 300L);
                                }
                            }
                        }
                        ib1Var2.finishPreviewFragment();
                        break;
                    default:
                        ib1 ib1Var3 = db1Var.b.y;
                        int i = gb1Var.h;
                        ib1Var3.U = i;
                        ib1Var3.T = i;
                        ib1Var3.K = true;
                        ib1Var3.K0();
                        ib1Var3.B0();
                        ib1Var3.finishPreviewFragment();
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        if (ib1Var.h0) {
            c8 c8Var2 = new c8(ib1Var.getParentActivity(), false, false);
            c8Var2.k(qo6.M0(2131745206, null), R.drawable.msg_select, null);
            c8Var2.setMinimumWidth(e38.p2);
            c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: bb1
                public final /* synthetic */ db1 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    yw5 yw5Var2;
                    yw5 yw5Var3;
                    yw5 yw5Var4;
                    yw5 yw5Var5;
                    byte b3 = b2;
                    gb1 gb1Var = a;
                    db1 db1Var = this.b;
                    switch (b3) {
                        case 0:
                            ib1 ib1Var2 = db1Var.b.y;
                            yw5Var2 = ((e) ib1Var2).parentLayout;
                            if (yw5Var2 != null) {
                                yw5Var3 = ((e) ib1Var2).parentLayout;
                                if (yw5Var3.getFragmentStack().size() >= 3) {
                                    yw5Var4 = ((e) ib1Var2).parentLayout;
                                    List fragmentStack = yw5Var4.getFragmentStack();
                                    yw5Var5 = ((e) ib1Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(yw5Var5.getFragmentStack().size() - 3);
                                    if (eVar instanceof rx1) {
                                        an.i3(new fy0(db1Var, (rx1) eVar, gb1Var, (byte) 11), 300L);
                                    }
                                }
                            }
                            ib1Var2.finishPreviewFragment();
                            break;
                        default:
                            ib1 ib1Var3 = db1Var.b.y;
                            int i = gb1Var.h;
                            ib1Var3.U = i;
                            ib1Var3.T = i;
                            ib1Var3.K = true;
                            ib1Var3.K0();
                            ib1Var3.B0();
                            ib1Var3.finishPreviewFragment();
                            break;
                    }
                }
            });
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
            c8 c8Var3 = new c8(ib1Var.getParentActivity(), false, true);
            c8Var3.k(qo6.M0(2131752012, null), R.drawable.msg_delete, null);
            c8Var3.setMinimumWidth(e38.p2);
            c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: cb1
                public final /* synthetic */ db1 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    yw5 yw5Var2;
                    yw5 yw5Var3;
                    yw5 yw5Var4;
                    byte b3 = b;
                    db1 db1Var = this.b;
                    switch (b3) {
                        case 0:
                            ib1 ib1Var2 = db1Var.b.y;
                            yw5Var2 = ((e) ib1Var2).parentLayout;
                            if (yw5Var2.getFragmentStack().size() >= 3) {
                                yw5Var3 = ((e) ib1Var2).parentLayout;
                                List fragmentStack = yw5Var3.getFragmentStack();
                                yw5Var4 = ((e) ib1Var2).parentLayout;
                                e eVar = (e) fragmentStack.get(yw5Var4.getFragmentStack().size() - 3);
                                if (eVar instanceof rx1) {
                                    dl.q(ib1Var2, 1, ib1Var2.getMessagesController().b2(Long.valueOf(ib1Var2.y)), null, false, new sl2(db1Var, (rx1) eVar, (byte) 12), null);
                                }
                            }
                            ib1Var2.finishPreviewFragment();
                            break;
                        default:
                            db1Var.b.y.finishPreviewFragment();
                            break;
                    }
                }
            });
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        ib1Var.w = new wb((byte) 4, this.a, this);
        ib1Var.w.setOnClickListener(new View.OnClickListener(this) { // from class: cb1
            public final /* synthetic */ db1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                yw5 yw5Var2;
                yw5 yw5Var3;
                yw5 yw5Var4;
                byte b3 = b2;
                db1 db1Var = this.b;
                switch (b3) {
                    case 0:
                        ib1 ib1Var2 = db1Var.b.y;
                        yw5Var2 = ((e) ib1Var2).parentLayout;
                        if (yw5Var2.getFragmentStack().size() >= 3) {
                            yw5Var3 = ((e) ib1Var2).parentLayout;
                            List fragmentStack = yw5Var3.getFragmentStack();
                            yw5Var4 = ((e) ib1Var2).parentLayout;
                            e eVar = (e) fragmentStack.get(yw5Var4.getFragmentStack().size() - 3);
                            if (eVar instanceof rx1) {
                                dl.q(ib1Var2, 1, ib1Var2.getMessagesController().b2(Long.valueOf(ib1Var2.y)), null, false, new sl2(db1Var, (rx1) eVar, (byte) 12), null);
                            }
                        }
                        ib1Var2.finishPreviewFragment();
                        break;
                    default:
                        db1Var.b.y.finishPreviewFragment();
                        break;
                }
            }
        });
        ib1Var.w.setVisibility(8);
        ib1Var.w.setFitsSystemWindows(true);
        yw5Var = ((e) ib1Var).parentLayout;
        yw5Var.getOverlayContainerView().addView(ib1Var.w, tzg.c(-1.0f, -1));
        ib1Var.G0();
        ib1Var.presentFragmentAsPreviewWithMenu(rx1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        yw5 yw5Var;
        yw5 yw5Var2;
        yw5 yw5Var3;
        yw5 yw5Var4;
        yw5 yw5Var5;
        gb1 a;
        vh7 vh7Var;
        zl8 zl8Var;
        fb1 fb1Var = this.b;
        ib1 ib1Var = fb1Var.y;
        yw5Var = ((e) ib1Var).parentLayout;
        if (yw5Var != null) {
            if (((ib1Var.i0 == 1 && fb1Var.n != null) || ib1Var.j0 != null) && (a = a(motionEvent.getX(), motionEvent.getY())) != null && (vh7Var = a.a) != null && (zl8Var = ib1Var.Q) != null) {
                if (ib1Var.j0 != null) {
                    ewb orCreateStoryViewer = ib1Var.getOrCreateStoryViewer();
                    Context context = fb1Var.getContext();
                    vh7 vh7Var2 = a.a;
                    TL_stories.StoryItem storyItem = vh7Var2.l;
                    int i1 = vh7Var2.i1();
                    fpb fpbVar = ib1Var.j0;
                    mgf mgfVar = ib1Var.k0;
                    orCreateStoryViewer.h = mfe.w0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(fpbVar.d));
                    orCreateStoryViewer.S0 = i1;
                    orCreateStoryViewer.K(context, storyItem, arrayList, 0, fpbVar, null, mgfVar, true);
                } else {
                    int i12 = vh7Var.i1();
                    int i = a.c;
                    s1b s1bVar = (s1b) zl8Var.b;
                    h1b[] h1bVarArr = s1bVar.i1;
                    int i2 = -1;
                    for (int i3 = 0; i3 < h1bVarArr[0].a.size(); i3++) {
                        if (((vh7) h1bVarArr[0].a.get(i3)).i1() == i12) {
                            i2 = i3;
                        }
                    }
                    o0b Q = s1bVar.Q(0);
                    if (i2 < 0 || Q == null) {
                        s1bVar.B0(0, i12, i, true);
                    } else {
                        s1bVar.w();
                        Q.s.g1(i2, 0);
                    }
                    if (Q != null) {
                        Q.K = i12;
                        Q.L = false;
                    }
                    ib1Var.finishFragment();
                }
            }
            if (fb1Var.n != null) {
                if (ib1Var.K) {
                    gb1 a2 = a(motionEvent.getX(), motionEvent.getY());
                    if (a2 != null) {
                        ValueAnimator valueAnimator = ib1Var.V;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            ib1Var.V = null;
                        }
                        int i4 = ib1Var.T;
                        if (i4 == 0 && ib1Var.U == 0) {
                            int i5 = a2.h;
                            ib1Var.U = i5;
                            ib1Var.T = i5;
                        } else {
                            int i6 = a2.h;
                            int i7 = ib1Var.U;
                            if (i4 == i6) {
                                if (i7 == i6) {
                                    ib1Var.U = 0;
                                    ib1Var.T = 0;
                                } else {
                                    ib1Var.T = i7;
                                }
                            } else if (i7 == i6) {
                                ib1Var.U = i4;
                            } else if (i4 != i7) {
                                ib1Var.U = i6;
                                ib1Var.T = i6;
                            } else if (i6 > i7) {
                                ib1Var.U = i6;
                            } else {
                                ib1Var.T = i6;
                            }
                        }
                        ib1Var.K0();
                        ib1Var.B0();
                        return false;
                    }
                } else {
                    gb1 a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != null) {
                        yw5Var2 = ((e) ib1Var).parentLayout;
                        if (yw5Var2 != null) {
                            yw5Var3 = ((e) ib1Var).parentLayout;
                            if (yw5Var3.getFragmentStack().size() >= 2) {
                                yw5Var4 = ((e) ib1Var).parentLayout;
                                List fragmentStack = yw5Var4.getFragmentStack();
                                yw5Var5 = ((e) ib1Var).parentLayout;
                                e eVar = (e) fragmentStack.get(yw5Var5.getFragmentStack().size() - 2);
                                if (eVar instanceof rx1) {
                                    ib1Var.finishFragment();
                                    ((rx1) eVar).w8(a3.h);
                                    return false;
                                }
                            }
                        }
                    }
                    if (a3 != null && ib1Var.R != null) {
                        ib1Var.finishFragment();
                        ib1Var.R.w8(a3.h);
                    }
                }
            }
        }
        return false;
    }
}
