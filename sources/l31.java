// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l31 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ l31(FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = obj;
    }

    public final i91 a(float f, float f2) {
        i91 i91Var;
        h91 h91Var = (h91) this.c;
        if (h91Var.n != null) {
            int i = h91Var.e;
            float measuredWidth = h91Var.getMeasuredWidth() / 7.0f;
            float M = pm.M(52.0f);
            int M2 = pm.M(44.0f) / 2;
            int i2 = 0;
            for (int i3 = 0; i3 < h91Var.d; i3++) {
                float f3 = (measuredWidth / 2.0f) + (i * measuredWidth);
                float M3 = (M / 2.0f) + (i2 * M) + pm.M(44.0f);
                float f4 = M2;
                if (f >= f3 - f4 && f <= f3 + f4 && f2 >= M3 - f4 && f2 <= M3 + f4 && (i91Var = (i91) h91Var.n.get(i3, null)) != null) {
                    return i91Var;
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
        switch (this.a) {
            case 0:
                c31 c31Var = (c31) this.b;
                o21 o21Var = (o21) this.c;
                if (o21Var.s) {
                    return false;
                }
                hl4 hl4Var = c31.IN_OUT_OFFSET_Y;
                o21Var.w = c31Var.c(true);
                o21Var.x = c31Var.c(false);
                return true;
            default:
                return true;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        switch (this.a) {
            case 0:
                o21 o21Var = (o21) this.c;
                c31 c31Var = (c31) this.b;
                final byte b = 0;
                if (Math.abs(f) <= 2000.0f) {
                    return false;
                }
                final byte b2 = 1;
                boolean z = (f < 0.0f && o21Var.w) || (f > 0.0f && o21Var.x);
                eoa eoaVar = new eoa(c31Var, eoa.o, Math.signum(f) * c31Var.getWidth() * 2.0f);
                if (!z) {
                    eoaVar.a(new ft3(this) { // from class: j31
                        public final /* synthetic */ l31 b;

                        {
                            this.b = this;
                        }

                        @Override // ft3
                        public final void a(eoa eoaVar2, boolean z2, float f3, float f4) {
                            byte b3 = b;
                            l31 l31Var = this.b;
                            switch (b3) {
                                case 0:
                                    ((o21) l31Var.c).H.b();
                                    break;
                                default:
                                    ((o21) l31Var.c).H.b();
                                    break;
                            }
                        }
                    });
                    eoaVar.b(new d30(c31Var, (byte) 2));
                }
                eoaVar.m.a(1.0f);
                eoaVar.m.b(100.0f);
                eoaVar.a = f;
                eoaVar.h();
                if (z) {
                    eoa eoaVar2 = new eoa((Object) c31Var, (hl4) eoa.v, 0.0f);
                    eoaVar2.a(new ft3(this) { // from class: j31
                        public final /* synthetic */ l31 b;

                        {
                            this.b = this;
                        }

                        @Override // ft3
                        public final void a(eoa eoaVar22, boolean z2, float f3, float f4) {
                            byte b3 = b2;
                            l31 l31Var = this.b;
                            switch (b3) {
                                case 0:
                                    ((o21) l31Var.c).H.b();
                                    break;
                                default:
                                    ((o21) l31Var.c).H.b();
                                    break;
                            }
                        }
                    });
                    eoaVar2.b(new k31());
                    eoaVar.m.a(1.0f);
                    eoaVar.m.b(10.0f);
                    eoaVar.a = f;
                    eoaVar2.h();
                }
                o21Var.s = true;
                return true;
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        final i91 a;
        hm5 hm5Var;
        switch (this.a) {
            case 1:
                super.onLongPress(motionEvent);
                h91 h91Var = (h91) this.c;
                k91 k91Var = h91Var.y;
                if (k91Var.i0 == 0 && !pm.S1() && (a = a(motionEvent.getX(), motionEvent.getY())) != null) {
                    final byte b = 0;
                    try {
                        h91Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    Bundle bundle = new Bundle();
                    long j = k91Var.y;
                    if (j > 0) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putInt("start_from_date", a.h);
                    bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                    ku1 ku1Var = new ku1(bundle);
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 0, k91Var.getResourceProvider(), k91Var.getParentActivity());
                    fwe.h(eve.A8, k91Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    final byte b2 = 1;
                    c8 c8Var = new c8(k91Var.getParentActivity(), true, false);
                    c8Var.k(md6.M0(2131748707, null), R.drawable.msg_message, null);
                    c8Var.setMinimumWidth(jq7.p2);
                    c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: e91
                        public final /* synthetic */ l31 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            hm5 hm5Var2;
                            hm5 hm5Var3;
                            hm5 hm5Var4;
                            hm5 hm5Var5;
                            byte b3 = b;
                            i91 i91Var = a;
                            l31 l31Var = this.b;
                            switch (b3) {
                                case 0:
                                    k91 k91Var2 = ((h91) l31Var.c).y;
                                    hm5Var2 = ((e) k91Var2).parentLayout;
                                    if (hm5Var2 != null) {
                                        hm5Var3 = ((e) k91Var2).parentLayout;
                                        if (hm5Var3.getFragmentStack().size() >= 3) {
                                            hm5Var4 = ((e) k91Var2).parentLayout;
                                            List fragmentStack = hm5Var4.getFragmentStack();
                                            hm5Var5 = ((e) k91Var2).parentLayout;
                                            e eVar = (e) fragmentStack.get(hm5Var5.getFragmentStack().size() - 3);
                                            if (eVar instanceof ku1) {
                                                pm.i3(new vv0(l31Var, (ku1) eVar, i91Var, (byte) 12), 300L);
                                            }
                                        }
                                    }
                                    k91Var2.finishPreviewFragment();
                                    break;
                                default:
                                    k91 k91Var3 = ((h91) l31Var.c).y;
                                    int i = i91Var.h;
                                    k91Var3.U = i;
                                    k91Var3.T = i;
                                    k91Var3.K = true;
                                    k91Var3.K0();
                                    k91Var3.B0();
                                    k91Var3.finishPreviewFragment();
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                    if (k91Var.h0) {
                        c8 c8Var2 = new c8(k91Var.getParentActivity(), false, false);
                        c8Var2.k(md6.M0(2131745173, null), R.drawable.msg_select, null);
                        c8Var2.setMinimumWidth(jq7.p2);
                        c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: e91
                            public final /* synthetic */ l31 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                hm5 hm5Var2;
                                hm5 hm5Var3;
                                hm5 hm5Var4;
                                hm5 hm5Var5;
                                byte b3 = b2;
                                i91 i91Var = a;
                                l31 l31Var = this.b;
                                switch (b3) {
                                    case 0:
                                        k91 k91Var2 = ((h91) l31Var.c).y;
                                        hm5Var2 = ((e) k91Var2).parentLayout;
                                        if (hm5Var2 != null) {
                                            hm5Var3 = ((e) k91Var2).parentLayout;
                                            if (hm5Var3.getFragmentStack().size() >= 3) {
                                                hm5Var4 = ((e) k91Var2).parentLayout;
                                                List fragmentStack = hm5Var4.getFragmentStack();
                                                hm5Var5 = ((e) k91Var2).parentLayout;
                                                e eVar = (e) fragmentStack.get(hm5Var5.getFragmentStack().size() - 3);
                                                if (eVar instanceof ku1) {
                                                    pm.i3(new vv0(l31Var, (ku1) eVar, i91Var, (byte) 12), 300L);
                                                }
                                            }
                                        }
                                        k91Var2.finishPreviewFragment();
                                        break;
                                    default:
                                        k91 k91Var3 = ((h91) l31Var.c).y;
                                        int i = i91Var.h;
                                        k91Var3.U = i;
                                        k91Var3.T = i;
                                        k91Var3.K = true;
                                        k91Var3.K0();
                                        k91Var3.B0();
                                        k91Var3.finishPreviewFragment();
                                        break;
                                }
                            }
                        });
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                        c8 c8Var3 = new c8(k91Var.getParentActivity(), false, true);
                        c8Var3.k(md6.M0(2131752012, null), R.drawable.msg_delete, null);
                        c8Var3.setMinimumWidth(jq7.p2);
                        c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: f91
                            public final /* synthetic */ l31 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                hm5 hm5Var2;
                                hm5 hm5Var3;
                                hm5 hm5Var4;
                                byte b3 = b;
                                l31 l31Var = this.b;
                                switch (b3) {
                                    case 0:
                                        k91 k91Var2 = ((h91) l31Var.c).y;
                                        hm5Var2 = ((e) k91Var2).parentLayout;
                                        if (hm5Var2.getFragmentStack().size() >= 3) {
                                            hm5Var3 = ((e) k91Var2).parentLayout;
                                            List fragmentStack = hm5Var3.getFragmentStack();
                                            hm5Var4 = ((e) k91Var2).parentLayout;
                                            e eVar = (e) fragmentStack.get(hm5Var4.getFragmentStack().size() - 3);
                                            if (eVar instanceof ku1) {
                                                sk.q(k91Var2, 1, k91Var2.getMessagesController().b2(Long.valueOf(k91Var2.y)), null, false, new yg2(l31Var, (ku1) eVar, (byte) 12), null);
                                            }
                                        }
                                        k91Var2.finishPreviewFragment();
                                        break;
                                    default:
                                        ((h91) l31Var.c).y.finishPreviewFragment();
                                        break;
                                }
                            }
                        });
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                    k91Var.w = new wb((byte) 5, (Context) this.b, this);
                    k91Var.w.setOnClickListener(new View.OnClickListener(this) { // from class: f91
                        public final /* synthetic */ l31 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            hm5 hm5Var2;
                            hm5 hm5Var3;
                            hm5 hm5Var4;
                            byte b3 = b2;
                            l31 l31Var = this.b;
                            switch (b3) {
                                case 0:
                                    k91 k91Var2 = ((h91) l31Var.c).y;
                                    hm5Var2 = ((e) k91Var2).parentLayout;
                                    if (hm5Var2.getFragmentStack().size() >= 3) {
                                        hm5Var3 = ((e) k91Var2).parentLayout;
                                        List fragmentStack = hm5Var3.getFragmentStack();
                                        hm5Var4 = ((e) k91Var2).parentLayout;
                                        e eVar = (e) fragmentStack.get(hm5Var4.getFragmentStack().size() - 3);
                                        if (eVar instanceof ku1) {
                                            sk.q(k91Var2, 1, k91Var2.getMessagesController().b2(Long.valueOf(k91Var2.y)), null, false, new yg2(l31Var, (ku1) eVar, (byte) 12), null);
                                        }
                                    }
                                    k91Var2.finishPreviewFragment();
                                    break;
                                default:
                                    ((h91) l31Var.c).y.finishPreviewFragment();
                                    break;
                            }
                        }
                    });
                    k91Var.w.setVisibility(8);
                    k91Var.w.setFitsSystemWindows(true);
                    hm5Var = ((e) k91Var).parentLayout;
                    hm5Var.getOverlayContainerView().addView(k91Var.w, f2i.c(-1.0f, -1));
                    k91Var.G0();
                    k91Var.presentFragmentAsPreviewWithMenu(ku1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    break;
                }
                break;
            default:
                super.onLongPress(motionEvent);
                break;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        switch (this.a) {
            case 0:
                c31 c31Var = (c31) this.b;
                o21 o21Var = (o21) this.c;
                float f3 = o21Var.h + f;
                o21Var.h = f3;
                float f4 = o21Var.n + f2;
                o21Var.n = f4;
                if (Utilities.u(0.0f, 0.0f, f3, f4) > pm.e) {
                    o21Var.r = true;
                }
                if (!o21Var.d) {
                    return false;
                }
                float f5 = o21Var.f - f;
                o21Var.f = f5;
                c31Var.setTranslationX(f5);
                float f6 = o21Var.f;
                if (f6 != 0.0f && ((f6 >= 0.0f || !o21Var.w) && (f6 <= 0.0f || !o21Var.x))) {
                    return true;
                }
                c31Var.setAlpha(1.0f - (Math.abs(f6) / c31Var.getWidth()));
                return true;
            default:
                return super.onScroll(motionEvent, motionEvent2, f, f2);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        hm5 hm5Var;
        hm5 hm5Var2;
        hm5 hm5Var3;
        hm5 hm5Var4;
        hm5 hm5Var5;
        i91 a;
        n57 n57Var;
        vm7 vm7Var;
        switch (this.a) {
            case 1:
                h91 h91Var = (h91) this.c;
                k91 k91Var = h91Var.y;
                hm5Var = ((e) k91Var).parentLayout;
                if (hm5Var != null) {
                    if (((k91Var.i0 == 1 && h91Var.n != null) || k91Var.j0 != null) && (a = a(motionEvent.getX(), motionEvent.getY())) != null && (n57Var = a.a) != null && (vm7Var = k91Var.Q) != null) {
                        if (k91Var.j0 != null) {
                            v9b orCreateStoryViewer = k91Var.getOrCreateStoryViewer();
                            Context context = h91Var.getContext();
                            n57 n57Var2 = a.a;
                            i0d i0dVar = n57Var2.l;
                            int j1 = n57Var2.j1();
                            g3b g3bVar = k91Var.j0;
                            pk6 pk6Var = k91Var.k0;
                            orCreateStoryViewer.h = yhf.w0;
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(Long.valueOf(g3bVar.d));
                            orCreateStoryViewer.S0 = j1;
                            orCreateStoryViewer.K(context, i0dVar, arrayList, 0, g3bVar, null, pk6Var, true);
                        } else {
                            int j12 = n57Var.j1();
                            int i = a.c;
                            yga ygaVar = (yga) vm7Var.b;
                            pga[] pgaVarArr = ygaVar.i1;
                            int i2 = -1;
                            for (int i3 = 0; i3 < pgaVarArr[0].a.size(); i3++) {
                                if (((n57) pgaVarArr[0].a.get(i3)).j1() == j12) {
                                    i2 = i3;
                                }
                            }
                            ega R = ygaVar.R(0);
                            if (i2 < 0 || R == null) {
                                ygaVar.C0(0, j12, i, true);
                            } else {
                                ygaVar.w();
                                R.s.g1(i2, 0);
                            }
                            if (R != null) {
                                R.K = j12;
                                R.L = false;
                            }
                            k91Var.finishFragment();
                        }
                    }
                    if (h91Var.n != null) {
                        if (k91Var.K) {
                            i91 a2 = a(motionEvent.getX(), motionEvent.getY());
                            if (a2 != null) {
                                ValueAnimator valueAnimator = k91Var.V;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    k91Var.V = null;
                                }
                                int i4 = k91Var.T;
                                if (i4 == 0 && k91Var.U == 0) {
                                    int i5 = a2.h;
                                    k91Var.U = i5;
                                    k91Var.T = i5;
                                } else {
                                    int i6 = a2.h;
                                    int i7 = k91Var.U;
                                    if (i4 == i6) {
                                        if (i7 == i6) {
                                            k91Var.U = 0;
                                            k91Var.T = 0;
                                        } else {
                                            k91Var.T = i7;
                                        }
                                    } else if (i7 == i6) {
                                        k91Var.U = i4;
                                    } else if (i4 != i7) {
                                        k91Var.U = i6;
                                        k91Var.T = i6;
                                    } else if (i6 > i7) {
                                        k91Var.U = i6;
                                    } else {
                                        k91Var.T = i6;
                                    }
                                }
                                k91Var.K0();
                                k91Var.B0();
                            }
                        } else {
                            i91 a3 = a(motionEvent.getX(), motionEvent.getY());
                            if (a3 != null) {
                                hm5Var2 = ((e) k91Var).parentLayout;
                                if (hm5Var2 != null) {
                                    hm5Var3 = ((e) k91Var).parentLayout;
                                    if (hm5Var3.getFragmentStack().size() >= 2) {
                                        hm5Var4 = ((e) k91Var).parentLayout;
                                        List fragmentStack = hm5Var4.getFragmentStack();
                                        hm5Var5 = ((e) k91Var).parentLayout;
                                        e eVar = (e) fragmentStack.get(hm5Var5.getFragmentStack().size() - 2);
                                        if (eVar instanceof ku1) {
                                            k91Var.finishFragment();
                                            ((ku1) eVar).w8(a3.h);
                                        }
                                    }
                                }
                            }
                            if (a3 != null && k91Var.R != null) {
                                k91Var.finishFragment();
                                k91Var.R.w8(a3.h);
                            }
                        }
                    }
                }
                return false;
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
