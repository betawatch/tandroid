package org.telegram.ui.Components;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import java.util.regex.Pattern;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class a extends FrameLayout {
    public final Paint a;
    public final RectF b;
    public final /* synthetic */ ule c;
    public final /* synthetic */ ChatActivityEnterView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ChatActivityEnterView chatActivityEnterView, Activity activity, ule uleVar) {
        super(activity);
        this.d = chatActivityEnterView;
        this.c = uleVar;
        this.a = new Paint(1);
        this.b = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ChatActivityEnterView chatActivityEnterView = this.d;
        if (!chatActivityEnterView.e1 && !chatActivityEnterView.o9) {
            wx1 wx1Var = chatActivityEnterView.W0;
            float f = 1.0f;
            if (wx1Var != null && wx1Var.getVisibility() == 0) {
                f = 1.0f - chatActivityEnterView.W0.getAlpha();
            }
            float O = nm.O(19.0f);
            int M0 = chatActivityEnterView.M0(yle.Je);
            Paint paint = this.a;
            paint.setColor(M0);
            float O2 = nm.O(3.0f);
            float O3 = nm.O(38.0f);
            float measuredWidth = (getMeasuredWidth() - nm.O(38.0f)) - O2;
            float measuredHeight = (getMeasuredHeight() - O3) - O2;
            float measuredWidth2 = getMeasuredWidth() - O2;
            float measuredHeight2 = getMeasuredHeight() - O2;
            RectF rectF = this.b;
            rectF.set(measuredWidth, measuredHeight, measuredWidth2, measuredHeight2);
            canvas.save();
            canvas.scale(f, f, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF, O, O, paint);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.d.o9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        if (r7 == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0455, code lost:
    
        if (nu8.B(r6) == false) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:492:0x00b8, code lost:
    
        if (nu8.B(r7) == false) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:455:0x096b  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x096e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        s sVar;
        tx1 tx1Var;
        long j;
        boolean z;
        long j2;
        boolean z2;
        nq3 nq3Var;
        long j3;
        boolean z3;
        float f;
        boolean z4;
        float[] fArr;
        float[] fArr2;
        ChatActivityEnterView.RecordCircle recordCircle;
        boolean z5;
        boolean z6;
        s sVar2;
        float f2;
        hz9 hz9Var;
        bxb bxbVar;
        l2d l2dVar;
        ChatActivityEnterView chatActivityEnterView = this.d;
        a aVar = chatActivityEnterView.d1;
        g gVar = chatActivityEnterView.B4;
        lw1 lw1Var = chatActivityEnterView.Z6;
        dy1 dy1Var = chatActivityEnterView.N0;
        yv1 yv1Var = chatActivityEnterView.H3;
        final byte b = 0;
        if (!chatActivityEnterView.o9) {
            final byte b2 = 1;
            if (chatActivityEnterView.L1) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 0) {
                    chatActivityEnterView.L1 = false;
                }
                return true;
            }
            if (chatActivityEnterView.W6 != 0) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 1 || actionMasked2 == 3) {
                    boolean z7 = chatActivityEnterView.W6 == 1 && actionMasked2 == 1;
                    chatActivityEnterView.W6 = (byte) 0;
                    nm.r(lw1Var);
                    if (z7) {
                        chatActivityEnterView.l0();
                        chatActivityEnterView.p0();
                        nq3 nq3Var2 = chatActivityEnterView.m1;
                        if (nq3Var2 == null || !nq3Var2.q()) {
                            vy1 vy1Var = chatActivityEnterView.I0;
                            if (vy1Var != null && vy1Var.length() > 0) {
                                chatActivityEnterView.K1();
                                return true;
                            }
                        } else {
                            nq3 nq3Var3 = chatActivityEnterView.m1;
                            if (nq3Var3.s0 && nq3Var3.q()) {
                                Editable text = nq3Var3.f.a.I0.getText();
                                if (text == null || text.toString().trim().length() <= 0) {
                                    nq3Var3.u();
                                    return true;
                                }
                                nq3Var3.E();
                                return true;
                            }
                        }
                    }
                } else if (actionMasked2 == 0) {
                    chatActivityEnterView.W6 = (byte) 0;
                    nm.r(lw1Var);
                }
                return true;
            }
            chatActivityEnterView.h0();
            int actionMasked3 = motionEvent.getActionMasked();
            if (actionMasked3 == 0 || actionMasked3 == 1 || actionMasked3 == 3) {
                chatActivityEnterView.B8 = Float.NaN;
                if (chatActivityEnterView.D8) {
                    chatActivityEnterView.D8 = false;
                    if (yv1Var != null) {
                        sVar = yv1Var.u3;
                    }
                    sVar = null;
                    if (sVar != null) {
                        rff rffVar = sVar.d2;
                        pff pffVar = rffVar.M;
                        if (rffVar.x) {
                            rffVar.x = false;
                            rffVar.removeCallbacks(pffVar);
                            rffVar.postDelayed(pffVar, 2000L);
                            rffVar.invalidate();
                        }
                    }
                }
            }
            if (motionEvent.getAction() == 0) {
                if (!ChatActivityEnterView.this.m5) {
                    chatActivityEnterView.r0();
                    if (yv1Var == null) {
                        l2dVar = chatActivityEnterView.O;
                        bxbVar = null;
                    } else {
                        bxbVar = yv1Var.e;
                        l2dVar = yv1Var.z8;
                    }
                    if (!chatActivityEnterView.o1 && ((bxbVar != null && !qe2.v(bxbVar) && (!qe2.s(bxbVar) || !chatActivityEnterView.W2)) || (l2dVar != null && l2dVar.voice_messages_forbidden))) {
                        chatActivityEnterView.R3.R0();
                        return true;
                    }
                    chatActivityEnterView.x1 = motionEvent.getX();
                    chatActivityEnterView.y1 = motionEvent.getY();
                    chatActivityEnterView.H1 = false;
                    chatActivityEnterView.L1 = false;
                    l lVar = chatActivityEnterView.G2;
                    if (lVar != null) {
                        lVar.r0 = false;
                        lVar.q0.f(true, 0.0f);
                    }
                    chatActivityEnterView.A1 = false;
                    chatActivityEnterView.z1 = 0.0f;
                    nq3 nq3Var4 = chatActivityEnterView.m1;
                    if (nq3Var4 != null && nq3Var4.o()) {
                        chatActivityEnterView.m1.m();
                    }
                    if (!chatActivityEnterView.W2) {
                        gVar.run();
                        return true;
                    }
                    chatActivityEnterView.A4 = false;
                    chatActivityEnterView.z4 = true;
                    nm.i3(gVar, 150L);
                    return true;
                }
                if (chatActivityEnterView.o1 && !chatActivityEnterView.g1) {
                    chatActivityEnterView.W6 = (byte) 1;
                    nm.r(lw1Var);
                    nm.i3(lw1Var, ViewConfiguration.getLongPressTimeout());
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
                boolean z8 = chatActivityEnterView.W2;
                if (!z8 || chatActivityEnterView.A4) {
                    chatActivityEnterView.v3 = -1.0f;
                    if (!z8 || !chatActivityEnterView.g1) {
                        if (chatActivityEnterView.x3 && chatActivityEnterView.e()) {
                            Activity activity = chatActivityEnterView.G3;
                            long a = yv1Var.a();
                            pn0 pn0Var = new pn0((byte) 29);
                            sd sdVar = new sd((byte) 20);
                            Pattern pattern = qk.a;
                            ule uleVar = this.c;
                            qk.H(activity, a, -1L, 0, false, pn0Var, sdVar, new nk(uleVar), uleVar);
                        }
                        if (qk.a0(chatActivityEnterView.U, chatActivityEnterView.I3)) {
                            if (chatActivityEnterView.g1) {
                                ChatActivityEnterView.SlideTextView slideTextView = chatActivityEnterView.c2;
                                if (slideTextView != null) {
                                    slideTextView.setEnabled(false);
                                }
                                chatActivityEnterView.R3.p0();
                            } else {
                                if (chatActivityEnterView.m5) {
                                    chatActivityEnterView.A4 = true;
                                }
                                MediaController.x().B0(chatActivityEnterView.S);
                                chatActivityEnterView.R3.f0(0);
                                ChatActivityEnterView.SlideTextView slideTextView2 = chatActivityEnterView.c2;
                                if (slideTextView2 != null) {
                                    slideTextView2.setEnabled(false);
                                }
                            }
                            qk.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new ubf(this) { // from class: yx1
                                public final /* synthetic */ a b;

                                {
                                    this.b = this;
                                }

                                @Override // ubf
                                public final void a(Object obj) {
                                    byte b3 = b2;
                                    a aVar2 = this.b;
                                    Long l = (Long) obj;
                                    switch (b3) {
                                        case 0:
                                            aVar2.d.L1(true, 0, 0, l.longValue(), false);
                                            break;
                                        case 1:
                                            aVar2.d.L1(true, 0, 0, l.longValue(), false);
                                            break;
                                        case 2:
                                            aVar2.d.L1(true, 0, 0, l.longValue(), false);
                                            break;
                                        default:
                                            aVar2.d.L1(true, 0, 0, l.longValue(), false);
                                            break;
                                    }
                                }
                            });
                            return true;
                        }
                        chatActivityEnterView.q3();
                        MediaController.x().A0(chatActivityEnterView.e() ? 3 : 1, 0, true, chatActivityEnterView.S);
                        chatActivityEnterView.R3.f0(0);
                    } else {
                        if (qk.a0(chatActivityEnterView.U, chatActivityEnterView.I3)) {
                            ChatActivityEnterView.SlideTextView slideTextView3 = chatActivityEnterView.c2;
                            if (slideTextView3 != null) {
                                slideTextView3.setEnabled(false);
                            }
                            chatActivityEnterView.R3.p0();
                            qk.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new ubf(this) { // from class: yx1
                                public final /* synthetic */ a b;

                                {
                                    this.b = this;
                                }

                                @Override // ubf
                                public final void a(Object obj) {
                                    byte b3 = b;
                                    a aVar2 = this.b;
                                    Long l = (Long) obj;
                                    switch (b3) {
                                        case 0:
                                            aVar2.d.L1(true, 0, 0, l.longValue(), false);
                                            break;
                                        case 1:
                                            aVar2.d.L1(true, 0, 0, l.longValue(), false);
                                            break;
                                        case 2:
                                            aVar2.d.L1(true, 0, 0, l.longValue(), false);
                                            break;
                                        default:
                                            aVar2.d.L1(true, 0, 0, l.longValue(), false);
                                            break;
                                    }
                                }
                            });
                            return true;
                        }
                        chatActivityEnterView.R3.i1(1, 0, chatActivityEnterView.S ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0, chatActivityEnterView.G8, 0L, true);
                        chatActivityEnterView.G8 = 0L;
                        dy1Var.setEffect(0L);
                    }
                    chatActivityEnterView.b3();
                    chatActivityEnterView.x3 = false;
                    chatActivityEnterView.k0 = false;
                    Runnable runnable = new Runnable(this) { // from class: zx1
                        public final /* synthetic */ a b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            a aVar2 = this.b;
                            switch (b3) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = aVar2.d;
                                    chatActivityEnterView2.j0 = null;
                                    chatActivityEnterView2.K2(1, true);
                                    break;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = aVar2.d;
                                    chatActivityEnterView3.j0 = null;
                                    chatActivityEnterView3.K2(1, true);
                                    break;
                            }
                        }
                    };
                    chatActivityEnterView.j0 = runnable;
                    nm.i3(runnable, 200L);
                }
                getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                motionEvent.getAction();
                chatActivityEnterView.A1 = false;
                chatActivityEnterView.z1 = 0.0f;
                if (motionEvent.getAction() == 3 && chatActivityEnterView.x3) {
                    if (chatActivityEnterView.a5 >= 0.7f) {
                        chatActivityEnterView.m5 = true;
                        chatActivityEnterView.t2();
                        return false;
                    }
                    if (chatActivityEnterView.W2 && chatActivityEnterView.g1) {
                        chatActivityEnterView.R3.i1(2, 0, chatActivityEnterView.S ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0, chatActivityEnterView.G8, 0L, true);
                        j3 = 0;
                        chatActivityEnterView.G8 = 0L;
                        dy1Var.setEffect(0L);
                        z3 = false;
                    } else {
                        j3 = 0;
                        z3 = false;
                        chatActivityEnterView.R3.f0(0);
                        MediaController.x().A0(0, 0, false, chatActivityEnterView.S);
                    }
                    chatActivityEnterView.a2 = j3;
                    chatActivityEnterView.x3 = z3;
                    chatActivityEnterView.K2(5, true);
                    return z3;
                }
                ChatActivityEnterView.RecordCircle recordCircle2 = chatActivityEnterView.F2;
                if ((recordCircle2 != null && ChatActivityEnterView.this.m5) || ((tx1Var = chatActivityEnterView.i1) != null && tx1Var.getVisibility() == 0)) {
                    if (!chatActivityEnterView.z4) {
                        return false;
                    }
                    nm.r(gVar);
                    return false;
                }
                if ((((aVar.getX() + motionEvent.getX()) - chatActivityEnterView.v3) / chatActivityEnterView.w3) + 1.0f < 0.45d) {
                    if (chatActivityEnterView.o1 && (nq3Var = chatActivityEnterView.m1) != null && nq3Var.p()) {
                        nq3 nq3Var5 = chatActivityEnterView.m1;
                        if (nq3Var5.s0 && nq3Var5.q()) {
                            nq3Var5.u();
                        }
                        z2 = false;
                        j2 = 0;
                    } else if (chatActivityEnterView.W2 && chatActivityEnterView.g1) {
                        chatActivityEnterView.R3.i1(2, 0, chatActivityEnterView.S ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0, chatActivityEnterView.G8, 0L, true);
                        j2 = 0;
                        chatActivityEnterView.G8 = 0L;
                        dy1Var.setEffect(0L);
                        z2 = false;
                    } else {
                        j2 = 0;
                        z2 = false;
                        chatActivityEnterView.R3.f0(0);
                        MediaController.x().A0(0, 0, false, chatActivityEnterView.S);
                    }
                    chatActivityEnterView.a2 = j2;
                    chatActivityEnterView.x3 = z2;
                    chatActivityEnterView.K2(5, true);
                    return true;
                }
                if (chatActivityEnterView.z4) {
                    nm.r(gVar);
                    if (!chatActivityEnterView.o1 || chatActivityEnterView.r1) {
                        if (chatActivityEnterView.V0()) {
                            chatActivityEnterView.R3.y(false);
                        } else if ((chatActivityEnterView.C0 || chatActivityEnterView.o1) && chatActivityEnterView.B0) {
                            chatActivityEnterView.R3.y(!chatActivityEnterView.g1);
                            chatActivityEnterView.d2(!chatActivityEnterView.g1, true);
                        } else {
                            chatActivityEnterView.R3.R0();
                        }
                    }
                    performHapticFeedback(3);
                    sendAccessibilityEvent(1);
                    return true;
                }
                boolean z9 = chatActivityEnterView.W2;
                if (!z9 || chatActivityEnterView.A4) {
                    chatActivityEnterView.v3 = -1.0f;
                    if (!z9 || !chatActivityEnterView.g1) {
                        j = 0;
                        if (chatActivityEnterView.o1) {
                            chatActivityEnterView.q0();
                            return true;
                        }
                        if (chatActivityEnterView.C0) {
                            if (qk.a0(chatActivityEnterView.U, chatActivityEnterView.I3)) {
                                if (chatActivityEnterView.m5) {
                                    chatActivityEnterView.A4 = true;
                                }
                                MediaController.x().B0(chatActivityEnterView.S);
                                chatActivityEnterView.R3.f0(0);
                                ChatActivityEnterView.SlideTextView slideTextView4 = chatActivityEnterView.c2;
                                if (slideTextView4 != null) {
                                    slideTextView4.setEnabled(false);
                                }
                                final byte b3 = 3;
                                qk.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new ubf(this) { // from class: yx1
                                    public final /* synthetic */ a b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // ubf
                                    public final void a(Object obj) {
                                        byte b32 = b3;
                                        a aVar2 = this.b;
                                        Long l = (Long) obj;
                                        switch (b32) {
                                            case 0:
                                                aVar2.d.L1(true, 0, 0, l.longValue(), false);
                                                break;
                                            case 1:
                                                aVar2.d.L1(true, 0, 0, l.longValue(), false);
                                                break;
                                            case 2:
                                                aVar2.d.L1(true, 0, 0, l.longValue(), false);
                                                break;
                                            default:
                                                aVar2.d.L1(true, 0, 0, l.longValue(), false);
                                                break;
                                        }
                                    }
                                });
                                return true;
                            }
                            if (chatActivityEnterView.x3 && chatActivityEnterView.e()) {
                                Activity activity2 = chatActivityEnterView.G3;
                                long a2 = yv1Var.a();
                                ay1 ay1Var = new ay1((byte) 0);
                                sd sdVar2 = new sd((byte) 21);
                                ule uleVar2 = this.c;
                                qk.H(activity2, a2, -1L, 0, false, ay1Var, sdVar2, new nk(uleVar2), uleVar2);
                            }
                            chatActivityEnterView.q3();
                            z = false;
                            chatActivityEnterView.R3.f0(0);
                            MediaController.x().A0(chatActivityEnterView.e() ? 3 : 1, 0, true, chatActivityEnterView.S);
                            chatActivityEnterView.b3();
                            chatActivityEnterView.x3 = z;
                            chatActivityEnterView.k0 = z;
                            Runnable runnable2 = new Runnable(this) { // from class: zx1
                                public final /* synthetic */ a b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b32 = b2;
                                    a aVar2 = this.b;
                                    switch (b32) {
                                        case 0:
                                            ChatActivityEnterView chatActivityEnterView2 = aVar2.d;
                                            chatActivityEnterView2.j0 = null;
                                            chatActivityEnterView2.K2(1, true);
                                            break;
                                        default:
                                            ChatActivityEnterView chatActivityEnterView3 = aVar2.d;
                                            chatActivityEnterView3.j0 = null;
                                            chatActivityEnterView3.K2(1, true);
                                            break;
                                    }
                                }
                            };
                            chatActivityEnterView.j0 = runnable2;
                            nm.i3(runnable2, !chatActivityEnterView.l6 ? 500L : j);
                            return true;
                        }
                        chatActivityEnterView.R3.R0();
                    } else {
                        if (qk.a0(chatActivityEnterView.U, chatActivityEnterView.I3)) {
                            ChatActivityEnterView.SlideTextView slideTextView5 = chatActivityEnterView.c2;
                            if (slideTextView5 != null) {
                                slideTextView5.setEnabled(false);
                            }
                            chatActivityEnterView.R3.p0();
                            final byte b4 = 2;
                            qk.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new ubf(this) { // from class: yx1
                                public final /* synthetic */ a b;

                                {
                                    this.b = this;
                                }

                                @Override // ubf
                                public final void a(Object obj) {
                                    byte b32 = b4;
                                    a aVar2 = this.b;
                                    Long l = (Long) obj;
                                    switch (b32) {
                                        case 0:
                                            aVar2.d.L1(true, 0, 0, l.longValue(), false);
                                            break;
                                        case 1:
                                            aVar2.d.L1(true, 0, 0, l.longValue(), false);
                                            break;
                                        case 2:
                                            aVar2.d.L1(true, 0, 0, l.longValue(), false);
                                            break;
                                        default:
                                            aVar2.d.L1(true, 0, 0, l.longValue(), false);
                                            break;
                                    }
                                }
                            });
                            return true;
                        }
                        chatActivityEnterView.R3.i1(1, 0, chatActivityEnterView.S ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0, chatActivityEnterView.G8, 0L, true);
                        j = 0;
                        chatActivityEnterView.G8 = 0L;
                        dy1Var.setEffect(0L);
                    }
                    z = false;
                    chatActivityEnterView.b3();
                    chatActivityEnterView.x3 = z;
                    chatActivityEnterView.k0 = z;
                    Runnable runnable22 = new Runnable(this) { // from class: zx1
                        public final /* synthetic */ a b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b2;
                            a aVar2 = this.b;
                            switch (b32) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = aVar2.d;
                                    chatActivityEnterView2.j0 = null;
                                    chatActivityEnterView2.K2(1, true);
                                    break;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = aVar2.d;
                                    chatActivityEnterView3.j0 = null;
                                    chatActivityEnterView3.K2(1, true);
                                    break;
                            }
                        }
                    };
                    chatActivityEnterView.j0 = runnable22;
                    nm.i3(runnable22, !chatActivityEnterView.l6 ? 500L : j);
                    return true;
                }
            } else if (motionEvent.getAction() == 2 && chatActivityEnterView.x3) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (!ChatActivityEnterView.this.m5) {
                    if (chatActivityEnterView.v0()) {
                        float f3 = chatActivityEnterView.x1 - x;
                        f = 10.0f;
                        float f4 = chatActivityEnterView.y1 - y;
                        double d = f3;
                        double d2 = f4;
                        float hypot = (float) Math.hypot(d, d2);
                        double degrees = Math.toDegrees(Math.atan2(d2, d));
                        boolean z10 = chatActivityEnterView.A1;
                        if (f3 > 0.0f && f4 > 0.0f && hypot > nm.M(16.0f) && degrees >= 25.0d && degrees <= 65.0d) {
                            chatActivityEnterView.A1 = true;
                        } else if (!z10 || f3 <= 0.0f || f4 <= 0.0f || hypot <= nm.M(10.0f) || degrees < 15.0d || degrees > 75.0d) {
                            chatActivityEnterView.A1 = false;
                        } else {
                            chatActivityEnterView.A1 = true;
                        }
                        float M = nm.M(64.0f);
                        float f5 = (f3 + f4) * 0.70710677f;
                        chatActivityEnterView.z1 = chatActivityEnterView.A1 ? Utilities.i(f5 / M, 1.0f, 0.0f) : 0.0f;
                        l lVar2 = chatActivityEnterView.G2;
                        if (lVar2 != null) {
                            lVar2.invalidate();
                        }
                        if (chatActivityEnterView.A1 && f5 >= M && chatActivityEnterView.x3) {
                            chatActivityEnterView.L1 = true;
                            l lVar3 = chatActivityEnterView.G2;
                            if (lVar3 != null) {
                                lVar3.r0 = true;
                                lVar3.invalidate();
                            }
                            try {
                                chatActivityEnterView.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            if (chatActivityEnterView.v0()) {
                                chatActivityEnterView.A1 = false;
                                chatActivityEnterView.z1 = 0.0f;
                                ChatActivityEnterView.RecordCircle recordCircle3 = chatActivityEnterView.F2;
                                if (recordCircle3 == null || !recordCircle3.isShown() || chatActivityEnterView.F2.P <= nm.M(4.0f)) {
                                    fArr = null;
                                } else {
                                    int[] iArr = new int[2];
                                    chatActivityEnterView.F2.getLocationInWindow(iArr);
                                    float f6 = iArr[0];
                                    ChatActivityEnterView.RecordCircle recordCircle4 = chatActivityEnterView.F2;
                                    fArr = new float[]{f6 + recordCircle4.N, iArr[1] + recordCircle4.O, recordCircle4.P};
                                }
                                e02 e02Var = chatActivityEnterView.d2;
                                if (e02Var == null || e02Var.getWidth() <= 0 || !chatActivityEnterView.d2.isShown() || chatActivityEnterView.d2.getScaleX() <= 0.5f) {
                                    fArr2 = null;
                                } else {
                                    chatActivityEnterView.d2.getLocationInWindow(new int[2]);
                                    chatActivityEnterView.e2.getLocationInWindow(new int[2]);
                                    fArr2 = new float[]{(chatActivityEnterView.d2.getWidth() / 2.0f) + (r7[0] - r9[0]), (chatActivityEnterView.d2.getHeight() / 2.0f) + (r7[1] - r9[1])};
                                }
                                if (chatActivityEnterView.x3 || ((recordCircle = chatActivityEnterView.F2) != null && ChatActivityEnterView.this.m5)) {
                                    chatActivityEnterView.a2 = 0L;
                                    chatActivityEnterView.G1 = true;
                                    chatActivityEnterView.H1 = true;
                                    try {
                                        chatActivityEnterView.I();
                                    } finally {
                                        chatActivityEnterView.G1 = false;
                                    }
                                }
                                nq3 F0 = chatActivityEnterView.F0();
                                int M0 = chatActivityEnterView.M0(yle.Uf);
                                F0.l0 = fArr2;
                                F0.r0 = M0;
                                nq3 F02 = chatActivityEnterView.F0();
                                int M02 = chatActivityEnterView.M0(yle.Of);
                                F02.m0 = fArr;
                                F02.n0 = M02;
                                chatActivityEnterView.F0().N(false);
                            }
                        }
                        z4 = chatActivityEnterView.A1;
                    } else {
                        chatActivityEnterView.A1 = false;
                        z4 = false;
                        f = 10.0f;
                    }
                    if (!z4) {
                        int[] iArr2 = chatActivityEnterView.C8;
                        if (chatActivityEnterView.o3()) {
                            if (yv1Var != null) {
                                sVar2 = yv1Var.u3;
                            }
                            sVar2 = null;
                            if (sVar2 != null) {
                                rff rffVar2 = sVar2.d2;
                                if (Float.isNaN(chatActivityEnterView.B8)) {
                                    chatActivityEnterView.B8 = y;
                                } else {
                                    float width = (aVar.getWidth() / 2.0f) - x;
                                    if (!chatActivityEnterView.D8 ? width <= nm.M(28.0f) || width >= nm.M(110.0f) : width <= nm.M(20.0f) || width >= nm.M(120.0f)) {
                                        aVar.getLocationInWindow(iArr2);
                                        float f7 = iArr2[1] + y;
                                        chatActivityEnterView.getLocationInWindow(iArr2);
                                        int i = iArr2[1];
                                        tx1 tx1Var2 = chatActivityEnterView.r2;
                                        float top = (i + (tx1Var2 != null ? tx1Var2.getTop() : 0)) - nm.M(f);
                                        int[] iArr3 = sVar2.g2;
                                        vx5 vx5Var = sVar2.y;
                                        if (vx5Var == null || vx5Var.getHeight() == 0) {
                                            f2 = Float.NaN;
                                        } else {
                                            vx5Var.getLocationInWindow(iArr3);
                                            f2 = (vx5Var.getScaleY() * (vx5Var.getHeight() - nm.M(32.0f))) + iArr3[1];
                                        }
                                        float M2 = top - nm.M(40.0f);
                                        if (Float.isNaN(f2)) {
                                            f2 = top - nm.M(90.0f);
                                        }
                                        float min = Math.min(M2, f2 + nm.M(f));
                                        if (chatActivityEnterView.D8 || f7 < top) {
                                            chatActivityEnterView.D8 = true;
                                            float i2 = Utilities.i((top - f7) / (top - min), 1.0f, 0.0f);
                                            if (sVar2.W != null && sVar2.c0 != null && (hz9Var = sVar2.b0) != null && hz9Var.a()) {
                                                float max = Math.max(1.01f, Math.min(f, sVar2.c0.d));
                                                ValueAnimator valueAnimator = sVar2.f2;
                                                if (valueAnimator != null) {
                                                    valueAnimator.cancel();
                                                }
                                                float exp = (float) Math.exp(Math.log(max) * i2);
                                                sVar2.e2 = exp;
                                                float f8 = (exp - 1.0f) / (max - 1.0f);
                                                sVar2.E0 = f8;
                                                sVar2.W.G(f8);
                                                if (!sVar2.a1) {
                                                    float f9 = sVar2.e2;
                                                    rffVar2.removeCallbacks(rffVar2.N);
                                                    rffVar2.n = f9;
                                                    if (!rffVar2.w) {
                                                        rffVar2.setShown(true);
                                                    }
                                                    rffVar2.x = true;
                                                    rffVar2.removeCallbacks(rffVar2.M);
                                                    rffVar2.invalidate();
                                                }
                                            }
                                        }
                                    } else if (chatActivityEnterView.D8) {
                                        chatActivityEnterView.D8 = false;
                                        pff pffVar2 = rffVar2.M;
                                        if (rffVar2.x) {
                                            rffVar2.x = false;
                                            rffVar2.removeCallbacks(pffVar2);
                                            rffVar2.postDelayed(pffVar2, 2000L);
                                            rffVar2.invalidate();
                                        }
                                    }
                                }
                            }
                        }
                        ChatActivityEnterView.RecordCircle recordCircle5 = chatActivityEnterView.F2;
                        ChatActivityEnterView chatActivityEnterView2 = ChatActivityEnterView.this;
                        if (!chatActivityEnterView2.m5) {
                            if (chatActivityEnterView2.c5 == -1.0f) {
                                chatActivityEnterView2.b5 = y;
                            }
                            chatActivityEnterView2.c5 = y;
                            recordCircle5.invalidate();
                            if (chatActivityEnterView2.l5 || chatActivityEnterView2.a5 < 0.7f || chatActivityEnterView2.b5 - chatActivityEnterView2.c5 < nm.M(57.0f)) {
                                ChatActivityEnterView.RecordCircle recordCircle6 = chatActivityEnterView.F2;
                                float f10 = x - recordCircle6.J;
                                float f11 = y - recordCircle6.K;
                                float f12 = (f11 * f11) + (f10 * f10);
                                recordCircle6.K = y;
                                recordCircle6.J = x;
                                ChatActivityEnterView chatActivityEnterView3 = ChatActivityEnterView.this;
                                if (chatActivityEnterView3.V4 && chatActivityEnterView3.X4 == 0.0f && f12 > recordCircle6.I) {
                                    chatActivityEnterView3.W4 = System.currentTimeMillis();
                                }
                                if (chatActivityEnterView.v3 == -1.0f) {
                                    chatActivityEnterView.v3 = x;
                                    float measuredWidth = (float) (chatActivityEnterView.e2.getMeasuredWidth() * 0.35d);
                                    chatActivityEnterView.w3 = measuredWidth;
                                    if (measuredWidth > nm.M(140.0f)) {
                                        chatActivityEnterView.w3 = nm.M(140.0f);
                                    }
                                }
                                float x2 = aVar.getX() + x;
                                float f13 = chatActivityEnterView.v3;
                                float f14 = ((x2 - f13) / chatActivityEnterView.w3) + 1.0f;
                                if (f13 != -1.0f) {
                                    float f15 = f14 <= 1.0f ? f14 < 0.0f ? 0.0f : f14 : 1.0f;
                                    ChatActivityEnterView.SlideTextView slideTextView6 = chatActivityEnterView.c2;
                                    if (slideTextView6 != null) {
                                        slideTextView6.r = f15;
                                    }
                                    chatActivityEnterView.setSlideToCancelProgress(f15);
                                    f14 = f15;
                                }
                                if (f14 == 0.0f) {
                                    if (chatActivityEnterView.W2 && chatActivityEnterView.g1) {
                                        chatActivityEnterView.R3.i1(2, 0, chatActivityEnterView.S ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0, chatActivityEnterView.G8, 0L, true);
                                        chatActivityEnterView.G8 = 0L;
                                        dy1Var.setEffect(0L);
                                        z6 = false;
                                    } else {
                                        z6 = false;
                                        chatActivityEnterView.R3.f0(0);
                                        MediaController.x().A0(0, 0, false, chatActivityEnterView.S);
                                    }
                                    chatActivityEnterView.x3 = z6;
                                    chatActivityEnterView.K2(5, true);
                                }
                            } else {
                                chatActivityEnterView2.m5 = true;
                                l lVar4 = chatActivityEnterView2.G2;
                                if (lVar4 != null && mk7.g1().getInt("voicepausehint", 0) <= 3 && !n5i.a()) {
                                    lVar4.h();
                                    h02 h02Var = new h02(lVar4.getContext());
                                    lVar4.a = h02Var;
                                    h02Var.p(1.0f, 0.0f);
                                    lVar4.a.r(true);
                                    lVar4.a.o(15.0f, 8.0f, 8.0f, 8.0f);
                                    lVar4.a.v(fj6.M0(2131742923, null));
                                    mk7.g1().edit().putInt("voicepausehint", mk7.g1().getInt("voicepausehint", 0) + 1).apply();
                                    lVar4.addView(lVar4.a, euh.d(-1, -1.0f, ex7.D1, 0.0f, 0.0f, 54.0f, 58.0f));
                                    h02 h02Var2 = lVar4.a;
                                    z5 = false;
                                    h02Var2.u0 = new b02(lVar4, h02Var2, (byte) 0);
                                    h02Var2.y();
                                    chatActivityEnterView.t2();
                                    return z5;
                                }
                            }
                        }
                        z5 = false;
                        chatActivityEnterView.t2();
                        return z5;
                    }
                }
            }
            return true;
        }
        return false;
    }
}
