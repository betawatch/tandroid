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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class a extends FrameLayout {
    public final Paint a;
    public final RectF b;
    public final /* synthetic */ z6c c;
    public final /* synthetic */ ChatActivityEnterView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ChatActivityEnterView chatActivityEnterView, Activity activity, z6c z6cVar) {
        super(activity);
        this.d = chatActivityEnterView;
        this.c = z6cVar;
        this.a = new Paint(1);
        this.b = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ChatActivityEnterView chatActivityEnterView = this.d;
        if (!chatActivityEnterView.e1 && !chatActivityEnterView.o9) {
            vz1 vz1Var = chatActivityEnterView.W0;
            float f = 1.0f;
            if (vz1Var != null && vz1Var.getVisibility() == 0) {
                f = 1.0f - chatActivityEnterView.W0.getAlpha();
            }
            float O = cn.O(19.0f);
            int M0 = chatActivityEnterView.M0(d7c.Je);
            Paint paint = this.a;
            paint.setColor(M0);
            float O2 = cn.O(3.0f);
            float O3 = cn.O(38.0f);
            float measuredWidth = (getMeasuredWidth() - cn.O(38.0f)) - O2;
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
    
        if (k09.B(r6) == false) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:492:0x00b8, code lost:
    
        if (k09.B(r7) == false) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:455:0x096b  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x096e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        s sVar;
        rz1 rz1Var;
        long j;
        boolean z;
        long j2;
        boolean z2;
        st3 st3Var;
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
        e6a e6aVar;
        TLRPC.Chat chat;
        TLRPC.UserFull userFull;
        ChatActivityEnterView chatActivityEnterView = this.d;
        a aVar = chatActivityEnterView.d1;
        g gVar = chatActivityEnterView.B4;
        ky1 ky1Var = chatActivityEnterView.Z6;
        c02 c02Var = chatActivityEnterView.N0;
        wx1 wx1Var = chatActivityEnterView.H3;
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
                    cn.r(ky1Var);
                    if (z7) {
                        chatActivityEnterView.k0();
                        chatActivityEnterView.o0();
                        st3 st3Var2 = chatActivityEnterView.m1;
                        if (st3Var2 == null || !st3Var2.s()) {
                            u02 u02Var = chatActivityEnterView.I0;
                            if (u02Var != null && u02Var.length() > 0) {
                                chatActivityEnterView.K1();
                                return true;
                            }
                        } else {
                            st3 st3Var3 = chatActivityEnterView.m1;
                            if (st3Var3.s0 && st3Var3.s()) {
                                Editable text = st3Var3.f.a.I0.getText();
                                if (text == null || text.toString().trim().length() <= 0) {
                                    st3Var3.v();
                                    return true;
                                }
                                st3Var3.E();
                                return true;
                            }
                        }
                    }
                } else if (actionMasked2 == 0) {
                    chatActivityEnterView.W6 = (byte) 0;
                    cn.r(ky1Var);
                }
                return true;
            }
            chatActivityEnterView.g0();
            int actionMasked3 = motionEvent.getActionMasked();
            if (actionMasked3 == 0 || actionMasked3 == 1 || actionMasked3 == 3) {
                chatActivityEnterView.B8 = Float.NaN;
                if (chatActivityEnterView.D8) {
                    chatActivityEnterView.D8 = false;
                    if (wx1Var != null) {
                        sVar = wx1Var.u3;
                    }
                    sVar = null;
                    if (sVar != null) {
                        t0d t0dVar = sVar.c2;
                        r0d r0dVar = t0dVar.M;
                        if (t0dVar.x) {
                            t0dVar.x = false;
                            t0dVar.removeCallbacks(r0dVar);
                            t0dVar.postDelayed(r0dVar, 2000L);
                            t0dVar.invalidate();
                        }
                    }
                }
            }
            if (motionEvent.getAction() == 0) {
                if (!ChatActivityEnterView.this.m5) {
                    chatActivityEnterView.q0();
                    if (wx1Var == null) {
                        userFull = chatActivityEnterView.O;
                        chat = null;
                    } else {
                        chat = wx1Var.e;
                        userFull = wx1Var.y8;
                    }
                    if (!chatActivityEnterView.o1 && ((chat != null && !fh2.v(chat) && (!fh2.s(chat) || !chatActivityEnterView.W2)) || (userFull != null && userFull.voice_messages_forbidden))) {
                        chatActivityEnterView.R3.m1();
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
                    st3 st3Var4 = chatActivityEnterView.m1;
                    if (st3Var4 != null && st3Var4.q()) {
                        chatActivityEnterView.m1.n();
                    }
                    if (!chatActivityEnterView.W2) {
                        gVar.run();
                        return true;
                    }
                    chatActivityEnterView.A4 = false;
                    chatActivityEnterView.z4 = true;
                    cn.h3(gVar, 150L);
                    return true;
                }
                if (chatActivityEnterView.o1 && !chatActivityEnterView.g1) {
                    chatActivityEnterView.W6 = (byte) 1;
                    cn.r(ky1Var);
                    cn.h3(ky1Var, ViewConfiguration.getLongPressTimeout());
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
                boolean z8 = chatActivityEnterView.W2;
                if (!z8 || chatActivityEnterView.A4) {
                    chatActivityEnterView.v3 = -1.0f;
                    if (!z8 || !chatActivityEnterView.g1) {
                        if (chatActivityEnterView.x3 && chatActivityEnterView.d()) {
                            Activity activity = chatActivityEnterView.G3;
                            long a = wx1Var.a();
                            oo0 oo0Var = new oo0((byte) 29);
                            wd wdVar = new wd((byte) 20);
                            Pattern pattern = el.a;
                            z6c z6cVar = this.c;
                            el.H(activity, a, -1L, 0, false, oo0Var, wdVar, new bl(z6cVar), z6cVar);
                        }
                        if (el.a0(chatActivityEnterView.U, chatActivityEnterView.I3)) {
                            if (chatActivityEnterView.g1) {
                                ChatActivityEnterView.SlideTextView slideTextView = chatActivityEnterView.c2;
                                if (slideTextView != null) {
                                    slideTextView.setEnabled(false);
                                }
                                chatActivityEnterView.R3.D0();
                            } else {
                                if (chatActivityEnterView.m5) {
                                    chatActivityEnterView.A4 = true;
                                }
                                MediaController.x().B0(chatActivityEnterView.S);
                                chatActivityEnterView.R3.u0(0);
                                ChatActivityEnterView.SlideTextView slideTextView2 = chatActivityEnterView.c2;
                                if (slideTextView2 != null) {
                                    slideTextView2.setEnabled(false);
                                }
                            }
                            el.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new cxc(this) { // from class: xz1
                                public final /* synthetic */ a b;

                                {
                                    this.b = this;
                                }

                                @Override // cxc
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
                        chatActivityEnterView.r3();
                        MediaController.x().A0(chatActivityEnterView.d() ? 3 : 1, 0, true, chatActivityEnterView.S);
                        chatActivityEnterView.R3.u0(0);
                    } else {
                        if (el.a0(chatActivityEnterView.U, chatActivityEnterView.I3)) {
                            ChatActivityEnterView.SlideTextView slideTextView3 = chatActivityEnterView.c2;
                            if (slideTextView3 != null) {
                                slideTextView3.setEnabled(false);
                            }
                            chatActivityEnterView.R3.D0();
                            el.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new cxc(this) { // from class: xz1
                                public final /* synthetic */ a b;

                                {
                                    this.b = this;
                                }

                                @Override // cxc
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
                        chatActivityEnterView.R3.v1(1, 0, chatActivityEnterView.S ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0, chatActivityEnterView.G8, 0L, true);
                        chatActivityEnterView.G8 = 0L;
                        c02Var.setEffect(0L);
                    }
                    chatActivityEnterView.c3();
                    chatActivityEnterView.x3 = false;
                    chatActivityEnterView.k0 = false;
                    Runnable runnable = new Runnable(this) { // from class: yz1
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
                    cn.h3(runnable, 200L);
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
                        chatActivityEnterView.R3.v1(2, 0, chatActivityEnterView.S ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0, chatActivityEnterView.G8, 0L, true);
                        j3 = 0;
                        chatActivityEnterView.G8 = 0L;
                        c02Var.setEffect(0L);
                        z3 = false;
                    } else {
                        j3 = 0;
                        z3 = false;
                        chatActivityEnterView.R3.u0(0);
                        MediaController.x().A0(0, 0, false, chatActivityEnterView.S);
                    }
                    chatActivityEnterView.a2 = j3;
                    chatActivityEnterView.x3 = z3;
                    chatActivityEnterView.K2(5, true);
                    return z3;
                }
                ChatActivityEnterView.RecordCircle recordCircle2 = chatActivityEnterView.F2;
                if ((recordCircle2 != null && ChatActivityEnterView.this.m5) || ((rz1Var = chatActivityEnterView.i1) != null && rz1Var.getVisibility() == 0)) {
                    if (!chatActivityEnterView.z4) {
                        return false;
                    }
                    cn.r(gVar);
                    return false;
                }
                if ((((aVar.getX() + motionEvent.getX()) - chatActivityEnterView.v3) / chatActivityEnterView.w3) + 1.0f < 0.45d) {
                    if (chatActivityEnterView.o1 && (st3Var = chatActivityEnterView.m1) != null && st3Var.r()) {
                        st3 st3Var5 = chatActivityEnterView.m1;
                        if (st3Var5.s0 && st3Var5.s()) {
                            st3Var5.v();
                        }
                        z2 = false;
                        j2 = 0;
                    } else if (chatActivityEnterView.W2 && chatActivityEnterView.g1) {
                        chatActivityEnterView.R3.v1(2, 0, chatActivityEnterView.S ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0, chatActivityEnterView.G8, 0L, true);
                        j2 = 0;
                        chatActivityEnterView.G8 = 0L;
                        c02Var.setEffect(0L);
                        z2 = false;
                    } else {
                        j2 = 0;
                        z2 = false;
                        chatActivityEnterView.R3.u0(0);
                        MediaController.x().A0(0, 0, false, chatActivityEnterView.S);
                    }
                    chatActivityEnterView.a2 = j2;
                    chatActivityEnterView.x3 = z2;
                    chatActivityEnterView.K2(5, true);
                    return true;
                }
                if (chatActivityEnterView.z4) {
                    cn.r(gVar);
                    if (!chatActivityEnterView.o1 || chatActivityEnterView.r1) {
                        if (chatActivityEnterView.V0()) {
                            chatActivityEnterView.R3.x(false);
                        } else if ((chatActivityEnterView.C0 || chatActivityEnterView.o1) && chatActivityEnterView.B0) {
                            chatActivityEnterView.R3.x(!chatActivityEnterView.g1);
                            chatActivityEnterView.d2(!chatActivityEnterView.g1, true);
                        } else {
                            chatActivityEnterView.R3.m1();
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
                            chatActivityEnterView.p0();
                            return true;
                        }
                        if (chatActivityEnterView.C0) {
                            if (el.a0(chatActivityEnterView.U, chatActivityEnterView.I3)) {
                                if (chatActivityEnterView.m5) {
                                    chatActivityEnterView.A4 = true;
                                }
                                MediaController.x().B0(chatActivityEnterView.S);
                                chatActivityEnterView.R3.u0(0);
                                ChatActivityEnterView.SlideTextView slideTextView4 = chatActivityEnterView.c2;
                                if (slideTextView4 != null) {
                                    slideTextView4.setEnabled(false);
                                }
                                final byte b3 = 3;
                                el.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new cxc(this) { // from class: xz1
                                    public final /* synthetic */ a b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // cxc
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
                            if (chatActivityEnterView.x3 && chatActivityEnterView.d()) {
                                Activity activity2 = chatActivityEnterView.G3;
                                long a2 = wx1Var.a();
                                zz1 zz1Var = new zz1((byte) 0);
                                wd wdVar2 = new wd((byte) 21);
                                z6c z6cVar2 = this.c;
                                el.H(activity2, a2, -1L, 0, false, zz1Var, wdVar2, new bl(z6cVar2), z6cVar2);
                            }
                            chatActivityEnterView.r3();
                            z = false;
                            chatActivityEnterView.R3.u0(0);
                            MediaController.x().A0(chatActivityEnterView.d() ? 3 : 1, 0, true, chatActivityEnterView.S);
                            chatActivityEnterView.c3();
                            chatActivityEnterView.x3 = z;
                            chatActivityEnterView.k0 = z;
                            Runnable runnable2 = new Runnable(this) { // from class: yz1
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
                            cn.h3(runnable2, !chatActivityEnterView.l6 ? 500L : j);
                            return true;
                        }
                        chatActivityEnterView.R3.m1();
                    } else {
                        if (el.a0(chatActivityEnterView.U, chatActivityEnterView.I3)) {
                            ChatActivityEnterView.SlideTextView slideTextView5 = chatActivityEnterView.c2;
                            if (slideTextView5 != null) {
                                slideTextView5.setEnabled(false);
                            }
                            chatActivityEnterView.R3.D0();
                            final byte b4 = 2;
                            el.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new cxc(this) { // from class: xz1
                                public final /* synthetic */ a b;

                                {
                                    this.b = this;
                                }

                                @Override // cxc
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
                        chatActivityEnterView.R3.v1(1, 0, chatActivityEnterView.S ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0, chatActivityEnterView.G8, 0L, true);
                        j = 0;
                        chatActivityEnterView.G8 = 0L;
                        c02Var.setEffect(0L);
                    }
                    z = false;
                    chatActivityEnterView.c3();
                    chatActivityEnterView.x3 = z;
                    chatActivityEnterView.k0 = z;
                    Runnable runnable22 = new Runnable(this) { // from class: yz1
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
                    cn.h3(runnable22, !chatActivityEnterView.l6 ? 500L : j);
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
                        if (f3 > 0.0f && f4 > 0.0f && hypot > cn.M(16.0f) && degrees >= 25.0d && degrees <= 65.0d) {
                            chatActivityEnterView.A1 = true;
                        } else if (!z10 || f3 <= 0.0f || f4 <= 0.0f || hypot <= cn.M(10.0f) || degrees < 15.0d || degrees > 75.0d) {
                            chatActivityEnterView.A1 = false;
                        } else {
                            chatActivityEnterView.A1 = true;
                        }
                        float M = cn.M(64.0f);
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
                                if (recordCircle3 == null || !recordCircle3.isShown() || chatActivityEnterView.F2.P <= cn.M(4.0f)) {
                                    fArr = null;
                                } else {
                                    int[] iArr = new int[2];
                                    chatActivityEnterView.F2.getLocationInWindow(iArr);
                                    float f6 = iArr[0];
                                    ChatActivityEnterView.RecordCircle recordCircle4 = chatActivityEnterView.F2;
                                    fArr = new float[]{f6 + recordCircle4.N, iArr[1] + recordCircle4.O, recordCircle4.P};
                                }
                                d22 d22Var = chatActivityEnterView.d2;
                                if (d22Var == null || d22Var.getWidth() <= 0 || !chatActivityEnterView.d2.isShown() || chatActivityEnterView.d2.getScaleX() <= 0.5f) {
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
                                st3 F0 = chatActivityEnterView.F0();
                                int M0 = chatActivityEnterView.M0(d7c.Uf);
                                F0.l0 = fArr2;
                                F0.r0 = M0;
                                st3 F02 = chatActivityEnterView.F0();
                                int M02 = chatActivityEnterView.M0(d7c.Of);
                                F02.m0 = fArr;
                                F02.n0 = M02;
                                chatActivityEnterView.F0().M(false);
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
                        if (chatActivityEnterView.p3()) {
                            if (wx1Var != null) {
                                sVar2 = wx1Var.u3;
                            }
                            sVar2 = null;
                            if (sVar2 != null) {
                                t0d t0dVar2 = sVar2.c2;
                                if (Float.isNaN(chatActivityEnterView.B8)) {
                                    chatActivityEnterView.B8 = y;
                                } else {
                                    float width = (aVar.getWidth() / 2.0f) - x;
                                    if (!chatActivityEnterView.D8 ? width <= cn.M(28.0f) || width >= cn.M(110.0f) : width <= cn.M(20.0f) || width >= cn.M(120.0f)) {
                                        aVar.getLocationInWindow(iArr2);
                                        float f7 = iArr2[1] + y;
                                        chatActivityEnterView.getLocationInWindow(iArr2);
                                        int i = iArr2[1];
                                        rz1 rz1Var2 = chatActivityEnterView.r2;
                                        float top = (i + (rz1Var2 != null ? rz1Var2.getTop() : 0)) - cn.M(f);
                                        int[] iArr3 = sVar2.f2;
                                        n36 n36Var = sVar2.x;
                                        if (n36Var == null || n36Var.getHeight() == 0) {
                                            f2 = Float.NaN;
                                        } else {
                                            n36Var.getLocationInWindow(iArr3);
                                            f2 = (n36Var.getScaleY() * (n36Var.getHeight() - cn.M(32.0f))) + iArr3[1];
                                        }
                                        float M2 = top - cn.M(40.0f);
                                        if (Float.isNaN(f2)) {
                                            f2 = top - cn.M(90.0f);
                                        }
                                        float min = Math.min(M2, f2 + cn.M(f));
                                        if (chatActivityEnterView.D8 || f7 < top) {
                                            chatActivityEnterView.D8 = true;
                                            float i2 = Utilities.i((top - f7) / (top - min), 1.0f, 0.0f);
                                            if (sVar2.V != null && sVar2.b0 != null && (e6aVar = sVar2.a0) != null && e6aVar.a()) {
                                                float max = Math.max(1.01f, Math.min(f, sVar2.b0.d));
                                                ValueAnimator valueAnimator = sVar2.e2;
                                                if (valueAnimator != null) {
                                                    valueAnimator.cancel();
                                                }
                                                float exp = (float) Math.exp(Math.log(max) * i2);
                                                sVar2.d2 = exp;
                                                float f8 = (exp - 1.0f) / (max - 1.0f);
                                                sVar2.D0 = f8;
                                                sVar2.V.G(f8);
                                                if (!sVar2.Z0) {
                                                    float f9 = sVar2.d2;
                                                    t0dVar2.removeCallbacks(t0dVar2.N);
                                                    t0dVar2.n = f9;
                                                    if (!t0dVar2.w) {
                                                        t0dVar2.setShown(true);
                                                    }
                                                    t0dVar2.x = true;
                                                    t0dVar2.removeCallbacks(t0dVar2.M);
                                                    t0dVar2.invalidate();
                                                }
                                            }
                                        }
                                    } else if (chatActivityEnterView.D8) {
                                        chatActivityEnterView.D8 = false;
                                        r0d r0dVar2 = t0dVar2.M;
                                        if (t0dVar2.x) {
                                            t0dVar2.x = false;
                                            t0dVar2.removeCallbacks(r0dVar2);
                                            t0dVar2.postDelayed(r0dVar2, 2000L);
                                            t0dVar2.invalidate();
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
                            if (chatActivityEnterView2.l5 || chatActivityEnterView2.a5 < 0.7f || chatActivityEnterView2.b5 - chatActivityEnterView2.c5 < cn.M(57.0f)) {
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
                                    if (measuredWidth > cn.M(140.0f)) {
                                        chatActivityEnterView.w3 = cn.M(140.0f);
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
                                        chatActivityEnterView.R3.v1(2, 0, chatActivityEnterView.S ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0, chatActivityEnterView.G8, 0L, true);
                                        chatActivityEnterView.G8 = 0L;
                                        c02Var.setEffect(0L);
                                        z6 = false;
                                    } else {
                                        z6 = false;
                                        chatActivityEnterView.R3.u0(0);
                                        MediaController.x().A0(0, 0, false, chatActivityEnterView.S);
                                    }
                                    chatActivityEnterView.x3 = z6;
                                    chatActivityEnterView.K2(5, true);
                                }
                            } else {
                                chatActivityEnterView2.m5 = true;
                                l lVar4 = chatActivityEnterView2.G2;
                                if (lVar4 != null && cq7.g1().getInt("voicepausehint", 0) <= 3 && !fqf.a()) {
                                    lVar4.h();
                                    g22 g22Var = new g22(lVar4.getContext());
                                    lVar4.a = g22Var;
                                    g22Var.p(1.0f, 0.0f);
                                    lVar4.a.r(true);
                                    lVar4.a.o(15.0f, 8.0f, 8.0f, 8.0f);
                                    lVar4.a.v(uo6.M0(2131742958, null));
                                    cq7.g1().edit().putInt("voicepausehint", cq7.g1().getInt("voicepausehint", 0) + 1).apply();
                                    lVar4.addView(lVar4.a, eff.d(-1, -1.0f, v28.D1, 0.0f, 0.0f, 54.0f, 58.0f));
                                    g22 g22Var2 = lVar4.a;
                                    z5 = false;
                                    g22Var2.u0 = new a22(lVar4, g22Var2, (byte) 0);
                                    g22Var2.y();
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
