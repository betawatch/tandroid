// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.util.Base64;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ViewSwitcher;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_channels_getParticipant;
import org.telegram.tlgen.TLMethod_messages_getEmojiGameInfo;
import org.telegram.tlgen.TLMethod_messages_getRichMessage;
import org.telegram.tlgen.TLMethod_messages_getStickerSet;
import org.telegram.tlgen.TLMethod_messages_toggleTodoCompleted;
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.tlgen.TLMethod_phone_getGroupCall;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gx1 implements wf2 {
    public final /* synthetic */ wx1 a;

    public gx1(wx1 wx1Var) {
        this.a = wx1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x04f3, code lost:
    
        if (r8.paid_reactions_available == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x04f9, code lost:
    
        if (r10.isEmpty() != false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x0533, code lost:
    
        if (r6.f != null) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x053b, code lost:
    
        if (fh2.p0(r6.e) == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0541, code lost:
    
        if (r10.isEmpty() != false) goto L158;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0607  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x06c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0816 A[LOOP:2: B:227:0x0814->B:228:0x0816, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0878  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x091d  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x07b4  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x04c4  */
    /* JADX WARN: Type inference failed for: r10v25, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v7, types: [boolean, byte] */
    @Override // wf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A(dg2 dg2Var, TLRPC.TodoItem todoItem) {
        xcc xccVar;
        TLRPC.TodoItem todoItem2;
        final int i;
        TLRPC.TodoCompletion todoCompletion;
        qh7 qh7Var;
        String str;
        final boolean z;
        wx1 wx1Var;
        xcc xccVar2;
        int i2;
        qh7 qh7Var2;
        boolean z2;
        xcc xccVar3;
        boolean z3;
        boolean z4;
        boolean z5;
        qh7 qh7Var3;
        adc adcVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        wx1 wx1Var2;
        go1 go1Var;
        d76 d76Var;
        boolean z6;
        jo0 jo0Var;
        int size;
        int i3;
        ViewGroup viewGroup;
        adc adcVar2;
        boolean z7;
        TLRPC.User user;
        TLRPC.User user2;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        String str2;
        final byte b;
        String str3;
        Calendar calendar;
        final wx1 wx1Var3 = this.a;
        if (wx1Var3.getParentActivity() != null && wx1Var3.getParentActivity() != null) {
            ss5 ss5Var = wx1Var3.Q1;
            if (ss5Var != null && ss5Var.c0) {
                ss5Var.f(true);
            }
            tv1 tv1Var = wx1Var3.U1;
            if (tv1Var != null && tv1Var.c0) {
                tv1Var.f(true);
            }
            qh7 primaryMessageObject = dg2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia q1 = qh7.q1(primaryMessageObject);
            if (primaryMessageObject != null && (q1 instanceof TLRPC.TL_messageMediaToDo)) {
                wx1Var3.z5 = primaryMessageObject;
                wx1Var3.A5 = null;
                final adc adcVar3 = new adc(wx1Var3.getParentActivity(), wx1Var3.getResourceProvider());
                final int i4 = todoItem.id;
                adcVar3.O = dg2Var;
                adcVar3.S = i4;
                qh7 messageObject = dg2Var.getMessageObject();
                adcVar3.K = messageObject;
                adcVar3.L = messageObject != null && messageObject.a4();
                dg2 dg2Var2 = adcVar3.O;
                xcc xccVar4 = adcVar3.c;
                if (dg2Var2 != null) {
                    adcVar3.P = wx1Var3.X9 - cn.M(4.0f);
                    adcVar3.Q = dg2Var.h;
                    if (dg2Var.getParent() instanceof View) {
                        View view = (View) dg2Var.getParent();
                        adcVar3.P = view.getY() + adcVar3.P;
                        adcVar3.Q = view.getY() + adcVar3.Q;
                    }
                    int width = adcVar3.O.getWidth();
                    int height = adcVar3.O.getHeight();
                    adcVar3.O.getHeight();
                    ycc yccVar = new ycc(adcVar3, adcVar3.getContext(), yuc.w0, adcVar3.O.getResourcesProvider(), i4, width, height);
                    adcVar3.M = yccVar;
                    adcVar3.O.r0(yccVar);
                    adcVar3.M.s0(adcVar3.O);
                    adcVar3.M.setDelegate(new zcc(adcVar3));
                    ycc yccVar2 = adcVar3.M;
                    qh7 qh7Var4 = adcVar3.K;
                    lh7 currentMessagesGroup = adcVar3.O.getCurrentMessagesGroup();
                    dg2 dg2Var3 = adcVar3.O;
                    yccVar2.M3(qh7Var4, currentMessagesGroup, dg2Var3.I, dg2Var3.H, dg2Var3.J, false);
                    xccVar4.addView(adcVar3.M, new FrameLayout.LayoutParams(adcVar3.O.getWidth(), height, 51));
                    jy8 jy8Var = new jy8(adcVar3.getContext(), yuc.w0, adcVar3.O.getResourcesProvider(), width, height, (byte) 1);
                    adcVar3.N = jy8Var;
                    adcVar3.O.t0(jy8Var);
                    adcVar3.O.r0(adcVar3.N);
                    adcVar3.N.s0(adcVar3.O);
                    adcVar3.N.setDelegate(new twf((byte) 28));
                    jy8 jy8Var2 = adcVar3.N;
                    qh7 qh7Var5 = adcVar3.K;
                    lh7 currentMessagesGroup2 = adcVar3.O.getCurrentMessagesGroup();
                    dg2 dg2Var4 = adcVar3.O;
                    jy8Var2.M3(qh7Var5, currentMessagesGroup2, dg2Var4.I, dg2Var4.H, dg2Var4.J, false);
                    xccVar4.addView(adcVar3.N, new FrameLayout.LayoutParams(adcVar3.O.getWidth(), height, 51));
                }
                eu1 eu1Var = adcVar3.e;
                eu1Var.bringToFront();
                xcc xccVar5 = adcVar3.d;
                xccVar5.bringToFront();
                adcVar3.h.bringToFront();
                eu1Var.w(false);
                z6c z6cVar = adcVar3.a;
                d76 I = d76.I(xccVar4, z6cVar, null);
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) qh7.q1(adcVar3.K);
                int i5 = 0;
                while (true) {
                    xccVar = xccVar4;
                    if (i5 >= tL_messageMediaToDo.todo.list.size()) {
                        todoItem2 = null;
                        i = -1;
                        break;
                    }
                    if (tL_messageMediaToDo.todo.list.get(i5).id == i4) {
                        todoItem2 = tL_messageMediaToDo.todo.list.get(i5);
                        i = i5;
                        break;
                    }
                    i5++;
                    xccVar4 = xccVar;
                }
                int i6 = 0;
                while (true) {
                    if (i6 >= tL_messageMediaToDo.completions.size()) {
                        todoCompletion = null;
                        break;
                    }
                    if (tL_messageMediaToDo.completions.get(i6).id == i4) {
                        todoCompletion = tL_messageMediaToDo.completions.get(i6);
                        break;
                    }
                    i6++;
                }
                if (!adcVar3.K.q()) {
                    qh7Var = primaryMessageObject;
                    str = null;
                    z = 0;
                } else if (todoCompletion != null) {
                    long j = todoCompletion.date * 1000;
                    try {
                        calendar = Calendar.getInstance();
                        qh7Var = primaryMessageObject;
                    } catch (Exception e) {
                        e = e;
                        qh7Var = primaryMessageObject;
                    }
                    try {
                        int i7 = calendar.get(6);
                        int i8 = calendar.get(1);
                        calendar.setTimeInMillis(j);
                        int i9 = calendar.get(6);
                        int i10 = calendar.get(1);
                        str3 = (i9 == i7 && i8 == i10) ? uo6.a0(null, null, 2131743528, uo6.D0().o0().format(new Date(j))) : (i9 + 1 == i7 && i8 == i10) ? uo6.a0(null, null, 2131743527, uo6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? uo6.a0(null, null, 2131743529, uo6.D0().p0().format(new Date(j)), uo6.D0().o0().format(new Date(j))) : uo6.a0(null, null, 2131743529, uo6.D0().B0().format(new Date(j)), uo6.D0().o0().format(new Date(j)));
                        b = 1;
                    } catch (Exception e2) {
                        e = e2;
                        b = 1;
                        rk4.g(e, true);
                        str3 = "LOC_ERR";
                        I.p(14, -1, str3);
                        I.k();
                        str = null;
                        z = 0;
                        I.b(R.drawable.msg_cancel, uo6.M0(2131743499, null), new Runnable() { // from class: tcc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                int i11 = i4;
                                wx1 wx1Var4 = wx1Var3;
                                adc adcVar4 = adcVar3;
                                switch (b2) {
                                    case 0:
                                        xx8 xx8Var = new xx8(wx1Var4);
                                        xx8Var.A0(qh7.q1(adcVar4.K), false, i11);
                                        xx8Var.i0 = new l8a(adcVar4, wx1Var4, (byte) 17);
                                        wx1Var4.presentFragment(xx8Var);
                                        adcVar4.b(false);
                                        break;
                                    case 1:
                                        if (wx1Var4.c8()) {
                                            Toast.makeText(adcVar4.getContext(), uo6.M0(2131748132, null), 1).show();
                                        } else {
                                            ycc yccVar3 = adcVar4.M;
                                            yccVar3.f4(yccVar3.i2(i11), false);
                                        }
                                        adcVar4.b(true);
                                        break;
                                    default:
                                        if (wx1Var4.c8()) {
                                            Toast.makeText(adcVar4.getContext(), uo6.M0(2131748132, null), 1).show();
                                        } else {
                                            ycc yccVar4 = adcVar4.M;
                                            yccVar4.f4(yccVar4.i2(i11), false);
                                        }
                                        adcVar4.b(true);
                                        break;
                                }
                            }
                        }, false);
                        if (todoItem2 != null) {
                        }
                        if (adcVar3.K.u(wx1Var3.e)) {
                        }
                        wx1Var = wx1Var3;
                        xccVar2 = xccVar;
                        i2 = 51;
                        I.W(d7c.q1(0.06f, d7c.u0(d7c.y8, z6cVar)));
                        mo0 k = che.k(z6cVar);
                        jo0 jo0Var2 = adcVar3.J;
                        I.T(jo0Var2, k, z);
                        I.b0();
                        ViewGroup viewGroup2 = I.H;
                        adcVar3.U = viewGroup2;
                        viewGroup2.setPivotX(0.0f);
                        adcVar3.U.setPivotY(0.0f);
                        xccVar5.addView(adcVar3.U, eff.e(-2, -2, i2));
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        wx1Var.P6(qh7Var, arrayList3, arrayList4, arrayList5);
                        go1 go1Var2 = new go1(wx1Var, (byte) 11);
                        qh7Var2 = adcVar3.K;
                        ArrayList arrayList6 = wx1Var.getMediaDataController().n;
                        if (wx1Var.B()) {
                        }
                        if (qh7Var2.w3()) {
                        }
                        boolean z8 = z3;
                        if (!z2) {
                        }
                        if (wx1Var.e != null) {
                        }
                        if (!z2) {
                        }
                        z5 = false;
                        TLRPC.User user3 = wx1Var.f;
                        if (user3 == null) {
                        }
                        d76 J = d76.J(xccVar2, wx1Var.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList3.size();
                        while (i3 < size) {
                        }
                        d76Var.W(d7c.q1(0.06f, d7c.u0(d7c.y8, z6cVar)));
                        d76Var.T(jo0Var, che.k(z6cVar), false);
                        d76Var.b0();
                        ViewGroup viewGroup3 = d76Var.H;
                        adcVar.W = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        adcVar.W.setPivotY(0.0f);
                        ViewGroup viewGroup4 = xccVar3;
                        viewGroup4.addView(adcVar.W, eff.e(-2, -2, 51));
                        viewGroup = adcVar.W;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        adcVar2.e();
                        adcVar2.g0 = new ow1(this, (byte) 5);
                        adcVar2.show();
                        return z7;
                    }
                    I.p(14, -1, str3);
                    I.k();
                    str = null;
                    z = 0;
                    I.b(R.drawable.msg_cancel, uo6.M0(2131743499, null), new Runnable() { // from class: tcc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            int i11 = i4;
                            wx1 wx1Var4 = wx1Var3;
                            adc adcVar4 = adcVar3;
                            switch (b2) {
                                case 0:
                                    xx8 xx8Var = new xx8(wx1Var4);
                                    xx8Var.A0(qh7.q1(adcVar4.K), false, i11);
                                    xx8Var.i0 = new l8a(adcVar4, wx1Var4, (byte) 17);
                                    wx1Var4.presentFragment(xx8Var);
                                    adcVar4.b(false);
                                    break;
                                case 1:
                                    if (wx1Var4.c8()) {
                                        Toast.makeText(adcVar4.getContext(), uo6.M0(2131748132, null), 1).show();
                                    } else {
                                        ycc yccVar3 = adcVar4.M;
                                        yccVar3.f4(yccVar3.i2(i11), false);
                                    }
                                    adcVar4.b(true);
                                    break;
                                default:
                                    if (wx1Var4.c8()) {
                                        Toast.makeText(adcVar4.getContext(), uo6.M0(2131748132, null), 1).show();
                                    } else {
                                        ycc yccVar4 = adcVar4.M;
                                        yccVar4.f4(yccVar4.i2(i11), false);
                                    }
                                    adcVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                } else {
                    qh7Var = primaryMessageObject;
                    str = null;
                    z = 0;
                    final byte b2 = 2;
                    I.b(R.drawable.msg_select, uo6.M0(2131743536, null), new Runnable() { // from class: tcc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            int i11 = i4;
                            wx1 wx1Var4 = wx1Var3;
                            adc adcVar4 = adcVar3;
                            switch (b22) {
                                case 0:
                                    xx8 xx8Var = new xx8(wx1Var4);
                                    xx8Var.A0(qh7.q1(adcVar4.K), false, i11);
                                    xx8Var.i0 = new l8a(adcVar4, wx1Var4, (byte) 17);
                                    wx1Var4.presentFragment(xx8Var);
                                    adcVar4.b(false);
                                    break;
                                case 1:
                                    if (wx1Var4.c8()) {
                                        Toast.makeText(adcVar4.getContext(), uo6.M0(2131748132, null), 1).show();
                                    } else {
                                        ycc yccVar3 = adcVar4.M;
                                        yccVar3.f4(yccVar3.i2(i11), false);
                                    }
                                    adcVar4.b(true);
                                    break;
                                default:
                                    if (wx1Var4.c8()) {
                                        Toast.makeText(adcVar4.getContext(), uo6.M0(2131748132, null), 1).show();
                                    } else {
                                        ycc yccVar4 = adcVar4.M;
                                        yccVar4.f4(yccVar4.i2(i11), false);
                                    }
                                    adcVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                }
                if (todoItem2 != null) {
                    I.b(R.drawable.menu_reply, uo6.M0(2131743520, str), new gob(adcVar3, wx1Var3, todoItem2, (byte) 15), z);
                    if (qh7.E0(adcVar3.K.k) < 0) {
                        cq7 w1 = cq7.w1(adcVar3.K.K1);
                        String q = im3.q(w1.f2(qh7.E0(adcVar3.K.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(w1.S2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-qh7.E0(adcVar3.K.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(adcVar3.K.i1());
                        sb.append("?task=");
                        sb.append(todoItem2.id);
                        String sb2 = sb.toString();
                        str2 = null;
                        z = 0;
                        I.b(R.drawable.msg_link, uo6.M0(2131751685, null), new wbc((Object) adcVar3, (Object) sb2, (byte) 1), false);
                    } else {
                        str2 = null;
                        z = 0;
                    }
                    I.b(R.drawable.msg_copy, uo6.M0(2131751690, str2), new wbc((Object) adcVar3, (Object) todoItem2, (byte) 2), z);
                }
                if (adcVar3.K.u(wx1Var3.e)) {
                    I.b(R.drawable.msg_edit, uo6.M0(2131743523, null), new Runnable() { // from class: tcc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = z;
                            int i11 = i;
                            wx1 wx1Var4 = wx1Var3;
                            adc adcVar4 = adcVar3;
                            switch (b22) {
                                case 0:
                                    xx8 xx8Var = new xx8(wx1Var4);
                                    xx8Var.A0(qh7.q1(adcVar4.K), false, i11);
                                    xx8Var.i0 = new l8a(adcVar4, wx1Var4, (byte) 17);
                                    wx1Var4.presentFragment(xx8Var);
                                    adcVar4.b(false);
                                    break;
                                case 1:
                                    if (wx1Var4.c8()) {
                                        Toast.makeText(adcVar4.getContext(), uo6.M0(2131748132, null), 1).show();
                                    } else {
                                        ycc yccVar3 = adcVar4.M;
                                        yccVar3.f4(yccVar3.i2(i11), false);
                                    }
                                    adcVar4.b(true);
                                    break;
                                default:
                                    if (wx1Var4.c8()) {
                                        Toast.makeText(adcVar4.getContext(), uo6.M0(2131748132, null), 1).show();
                                    } else {
                                        ycc yccVar4 = adcVar4.M;
                                        yccVar4.f4(yccVar4.i2(i11), false);
                                    }
                                    adcVar4.b(true);
                                    break;
                            }
                        }
                    }, z);
                    if (tL_messageMediaToDo.todo.list.size() > 1) {
                        wx1Var = wx1Var3;
                        xccVar2 = xccVar;
                        i2 = 51;
                        I.b(R.drawable.msg_delete, uo6.M0(2131743524, null), new qwa((Object) adcVar3, (Object) tL_messageMediaToDo, i4, (Object) wx1Var, (byte) 15), z);
                        I.W(d7c.q1(0.06f, d7c.u0(d7c.y8, z6cVar)));
                        mo0 k2 = che.k(z6cVar);
                        jo0 jo0Var22 = adcVar3.J;
                        I.T(jo0Var22, k2, z);
                        I.b0();
                        ViewGroup viewGroup22 = I.H;
                        adcVar3.U = viewGroup22;
                        viewGroup22.setPivotX(0.0f);
                        adcVar3.U.setPivotY(0.0f);
                        xccVar5.addView(adcVar3.U, eff.e(-2, -2, i2));
                        ArrayList arrayList32 = new ArrayList();
                        ArrayList arrayList42 = new ArrayList();
                        ArrayList arrayList52 = new ArrayList();
                        wx1Var.P6(qh7Var, arrayList32, arrayList42, arrayList52);
                        go1 go1Var22 = new go1(wx1Var, (byte) 11);
                        qh7Var2 = adcVar3.K;
                        ArrayList arrayList62 = wx1Var.getMediaDataController().n;
                        z2 = wx1Var.B() && !wx1Var.c8() && wx1Var.f == null && qh7Var2.F2() && !((fh2.T(wx1Var.e) && !wx1Var.e.megagroup) || fh2.p0(wx1Var.e) || arrayList62.isEmpty() || !qh7Var2.k.reactions.can_see_list || qh7Var2.w4());
                        if (qh7Var2.w3()) {
                            xccVar3 = xccVar5;
                            TLRPC.ChatFull P0 = wx1Var.getMessagesController().P0(-qh7Var2.d1());
                            if (P0 != null) {
                                if (!wx1Var.B()) {
                                    if (wx1Var.k4 != 5) {
                                        if (!wx1Var.c8()) {
                                            if (qh7Var2.o4()) {
                                                if (P0.available_reactions instanceof TLRPC.TL_chatReactionsNone) {
                                                }
                                            }
                                        }
                                    }
                                }
                                z3 = false;
                            }
                            z3 = true;
                        } else {
                            xccVar3 = xccVar5;
                            if (!qh7Var2.w4() && wx1Var.k4 != 5 && !wx1Var.B() && !wx1Var.c8() && qh7Var2.o4()) {
                                if ((r8 = wx1Var.x8) != null) {
                                }
                            }
                            z3 = false;
                        }
                        boolean z82 = z3;
                        z4 = (!z2 || wx1Var.c8() || wx1Var.e == null || !qh7Var2.a4() || !qh7Var2.B4() || qh7Var2.k3() || qh7Var2.z4() || qh7Var2.y4() || qh7Var2.k.media_unread || qh7Var2.R4() || ConnectionsManager.getInstance(wx1Var.getCurrentAccount()).getCurrentTime() - qh7Var2.k.date >= wx1Var.getMessagesController().r4.d1.f() || (!fh2.n0(wx1Var.e) && fh2.T(wx1Var.e)) || (chatFull = wx1Var.x8) == null || chatFull.participants_count > wx1Var.getMessagesController().r4.c1.f() || (qh7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || wx1Var.k4 == 3 || !qh7Var2.z() || fh2.p0(wx1Var.e)) ? false : true;
                        if (wx1Var.e != null && !qh7Var2.Z3() && fh2.p0(wx1Var.e) && fh2.A(wx1Var.getCurrentAccount(), wx1Var.e, 24)) {
                            long j2 = wx1Var.e.linked_monoforum_id;
                            qh7Var2.d1();
                        }
                        if (!z2 && wx1Var.e == null && wx1Var.h == null && (user = wx1Var.f) != null && !lvc.D(user) && !lvc.B(wx1Var.f) && !lvc.u(wx1Var.f)) {
                            user2 = wx1Var.f;
                            if (!user2.bot && !lvc.C(user2.id) && (((userFull = wx1Var.y8) == null || !userFull.read_dates_private) && !wx1Var.c8() && qh7Var2.a4() && qh7Var2.B4() && !qh7Var2.k3() && !qh7Var2.z4() && !qh7Var2.y4() && !qh7Var2.k.media_unread && !qh7Var2.R4() && wx1Var.getConnectionsManager().getCurrentTime() - qh7Var2.k.date < wx1Var.getMessagesController().r4.e1.f() && !(qh7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                                z5 = true;
                                TLRPC.User user32 = wx1Var.f;
                                boolean z9 = ((user32 == null && (lvc.B(user32) || lvc.u(wx1Var.f))) || wx1Var.c8() || !qh7Var2.j3() || (qh7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                                d76 J2 = d76.J(xccVar2, wx1Var.getResourceProvider(), null, !z2 || z4);
                                if (z4) {
                                    aj7 aj7Var = new aj7(adcVar3.getContext(), wx1Var.getCurrentAccount(), qh7Var2, wx1Var.e);
                                    FrameLayout frameLayout = new FrameLayout(adcVar3.getContext());
                                    frameLayout.addView(aj7Var, eff.c(36.0f, -1));
                                    d76 M = J2.M();
                                    c8 c8Var = new c8(0, adcVar3.a, adcVar3.getContext(), true, false);
                                    c8Var.setItemHeight(44);
                                    qh7Var3 = qh7Var2;
                                    c8Var.k(uo6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                                    c8Var.getTextView().setPadding(uo6.a0 ? 0 : cn.M(40.0f), 0, uo6.a0 ? cn.M(40.0f) : 0, 0);
                                    FrameLayout frameLayout2 = new FrameLayout(adcVar3.getContext());
                                    LinearLayout linearLayout = new LinearLayout(adcVar3.getContext());
                                    f8c.h(d7c.A8, z6cVar, linearLayout);
                                    linearLayout.setOrientation(1);
                                    arrayList2 = arrayList52;
                                    wx1Var2 = wx1Var;
                                    un9 a = aj7Var.a();
                                    frameLayout2.addView(c8Var);
                                    linearLayout.addView(frameLayout2);
                                    z6 = z82;
                                    linearLayout.addView(new l8(adcVar3.getContext(), z6cVar), eff.o(-1, 8));
                                    frameLayout2.setOnClickListener(new fy8(J2, (byte) 1));
                                    go1Var = go1Var22;
                                    arrayList = arrayList42;
                                    wcc wccVar = new wcc(adcVar3, aj7Var, wx1Var2, a, linearLayout, J2, M);
                                    d76Var = J2;
                                    adcVar = adcVar3;
                                    aj7Var.setOnClickListener(wccVar);
                                    linearLayout.addView(a, eff.o(-1, -2));
                                    M.q(linearLayout);
                                    d76Var.q(frameLayout);
                                    d76Var.k();
                                    jo0Var = jo0Var22;
                                } else {
                                    qh7Var3 = qh7Var2;
                                    adcVar = adcVar3;
                                    arrayList = arrayList42;
                                    arrayList2 = arrayList52;
                                    wx1Var2 = wx1Var;
                                    go1Var = go1Var22;
                                    d76Var = J2;
                                    z6 = z82;
                                    jo0Var = jo0Var22;
                                    if (z5) {
                                        d76Var.r(new ui7(adcVar.getContext(), 0, qh7Var3, new scc(adcVar, (byte) 0), adcVar.a), eff.o(-1, 36));
                                        d76Var.k();
                                    } else if (z9) {
                                        d76Var.r(new ui7(adcVar.getContext(), 1, qh7Var3, new scc(adcVar, (byte) 2), adcVar.a), eff.o(-1, 36));
                                        d76Var.k();
                                    }
                                }
                                size = arrayList32.size();
                                for (i3 = 0; i3 < size; i3++) {
                                    d76Var.b(((Integer) arrayList32.get(i3)).intValue(), (CharSequence) arrayList.get(i3), new vcc((Object) adcVar, (Object) go1Var, ((Integer) arrayList2.get(i3)).intValue(), (byte) 0), false);
                                }
                                d76Var.W(d7c.q1(0.06f, d7c.u0(d7c.y8, z6cVar)));
                                d76Var.T(jo0Var, che.k(z6cVar), false);
                                d76Var.b0();
                                ViewGroup viewGroup32 = d76Var.H;
                                adcVar.W = viewGroup32;
                                viewGroup32.setPivotX(0.0f);
                                adcVar.W.setPivotY(0.0f);
                                ViewGroup viewGroup42 = xccVar3;
                                viewGroup42.addView(adcVar.W, eff.e(-2, -2, 51));
                                viewGroup = adcVar.W;
                                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new p0c((Object) adcVar, (byte) 7));
                                    adcVar.W.setOnTouchListener(new c7(adcVar, (byte) 16));
                                }
                                if (z6) {
                                    wx1 wx1Var4 = wx1Var2;
                                    bl9 bl9Var = new bl9((wx1Var2.getUserConfig().e() > wx1Var2.a() ? 1 : (wx1Var2.getUserConfig().e() == wx1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, wx1Var2.getCurrentAccount(), adcVar.a, adcVar.getContext(), wx1Var4);
                                    bl9Var.a = true;
                                    bl9Var.setPadding(cn.M(4.0f) + (uo6.a0 ? 0 : 24), cn.M(4.0f), cn.M(4.0f) + (uo6.a0 ? 24 : 0), cn.M(22.0f));
                                    adcVar2 = adcVar;
                                    qh7 qh7Var6 = qh7Var3;
                                    bl9Var.setDelegate(new fld(adcVar2, wx1Var4, qh7Var6, bl9Var, false, (byte) 17));
                                    adcVar2.T = bl9Var;
                                    viewGroup42.addView(bl9Var, eff.e(-2, (int) ((bl9Var.getTopOffset() / cn.p) + 52.0f + 22.0f), 51));
                                    z7 = true;
                                    bl9Var.m(qh7Var6, wx1Var4.x8, true);
                                    adcVar2.T.setTransitionProgress(1.0f);
                                } else {
                                    adcVar2 = adcVar;
                                    z7 = true;
                                }
                                adcVar2.e();
                                adcVar2.g0 = new ow1(this, (byte) 5);
                                adcVar2.show();
                                return z7;
                            }
                        }
                        z5 = false;
                        TLRPC.User user322 = wx1Var.f;
                        if (user322 == null) {
                        }
                        d76 J22 = d76.J(xccVar2, wx1Var.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList32.size();
                        while (i3 < size) {
                        }
                        d76Var.W(d7c.q1(0.06f, d7c.u0(d7c.y8, z6cVar)));
                        d76Var.T(jo0Var, che.k(z6cVar), false);
                        d76Var.b0();
                        ViewGroup viewGroup322 = d76Var.H;
                        adcVar.W = viewGroup322;
                        viewGroup322.setPivotX(0.0f);
                        adcVar.W.setPivotY(0.0f);
                        ViewGroup viewGroup422 = xccVar3;
                        viewGroup422.addView(adcVar.W, eff.e(-2, -2, 51));
                        viewGroup = adcVar.W;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        adcVar2.e();
                        adcVar2.g0 = new ow1(this, (byte) 5);
                        adcVar2.show();
                        return z7;
                    }
                }
                wx1Var = wx1Var3;
                xccVar2 = xccVar;
                i2 = 51;
                I.W(d7c.q1(0.06f, d7c.u0(d7c.y8, z6cVar)));
                mo0 k22 = che.k(z6cVar);
                jo0 jo0Var222 = adcVar3.J;
                I.T(jo0Var222, k22, z);
                I.b0();
                ViewGroup viewGroup222 = I.H;
                adcVar3.U = viewGroup222;
                viewGroup222.setPivotX(0.0f);
                adcVar3.U.setPivotY(0.0f);
                xccVar5.addView(adcVar3.U, eff.e(-2, -2, i2));
                ArrayList arrayList322 = new ArrayList();
                ArrayList arrayList422 = new ArrayList();
                ArrayList arrayList522 = new ArrayList();
                wx1Var.P6(qh7Var, arrayList322, arrayList422, arrayList522);
                go1 go1Var222 = new go1(wx1Var, (byte) 11);
                qh7Var2 = adcVar3.K;
                ArrayList arrayList622 = wx1Var.getMediaDataController().n;
                if (wx1Var.B()) {
                }
                if (qh7Var2.w3()) {
                }
                boolean z822 = z3;
                if (!z2) {
                }
                if (wx1Var.e != null) {
                    long j22 = wx1Var.e.linked_monoforum_id;
                    qh7Var2.d1();
                }
                if (!z2) {
                    user2 = wx1Var.f;
                    if (!user2.bot) {
                        z5 = true;
                        TLRPC.User user3222 = wx1Var.f;
                        if (user3222 == null) {
                        }
                        d76 J222 = d76.J(xccVar2, wx1Var.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList322.size();
                        while (i3 < size) {
                        }
                        d76Var.W(d7c.q1(0.06f, d7c.u0(d7c.y8, z6cVar)));
                        d76Var.T(jo0Var, che.k(z6cVar), false);
                        d76Var.b0();
                        ViewGroup viewGroup3222 = d76Var.H;
                        adcVar.W = viewGroup3222;
                        viewGroup3222.setPivotX(0.0f);
                        adcVar.W.setPivotY(0.0f);
                        ViewGroup viewGroup4222 = xccVar3;
                        viewGroup4222.addView(adcVar.W, eff.e(-2, -2, 51));
                        viewGroup = adcVar.W;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        adcVar2.e();
                        adcVar2.g0 = new ow1(this, (byte) 5);
                        adcVar2.show();
                        return z7;
                    }
                }
                z5 = false;
                TLRPC.User user32222 = wx1Var.f;
                if (user32222 == null) {
                }
                d76 J2222 = d76.J(xccVar2, wx1Var.getResourceProvider(), null, !z2 || z4);
                if (z4) {
                }
                size = arrayList322.size();
                while (i3 < size) {
                }
                d76Var.W(d7c.q1(0.06f, d7c.u0(d7c.y8, z6cVar)));
                d76Var.T(jo0Var, che.k(z6cVar), false);
                d76Var.b0();
                ViewGroup viewGroup32222 = d76Var.H;
                adcVar.W = viewGroup32222;
                viewGroup32222.setPivotX(0.0f);
                adcVar.W.setPivotY(0.0f);
                ViewGroup viewGroup42222 = xccVar3;
                viewGroup42222.addView(adcVar.W, eff.e(-2, -2, 51));
                viewGroup = adcVar.W;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z6) {
                }
                adcVar2.e();
                adcVar2.g0 = new ow1(this, (byte) 5);
                adcVar2.show();
                return z7;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // wf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0(dg2 dg2Var) {
        qh7 messageObject;
        TLRPC.MessageReplies messageReplies;
        int i;
        long j;
        lh7 currentMessagesGroup = dg2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (qh7) arrayList.get(0);
                qh7 qh7Var = messageObject;
                messageReplies = qh7Var.k.replies;
                if (messageReplies == null) {
                    i = messageReplies.read_max_id;
                    j = messageReplies.channel_id;
                } else {
                    i = -1;
                    j = 0;
                }
                int i2 = i;
                long j2 = j;
                wx1 wx1Var = this.a;
                wx1Var.xa(wx1Var.e.id, qh7Var, qh7Var.i1(), j2, i2, 0, null);
            }
        }
        messageObject = dg2Var.getMessageObject();
        qh7 qh7Var2 = messageObject;
        messageReplies = qh7Var2.k.replies;
        if (messageReplies == null) {
        }
        int i22 = i;
        long j22 = j;
        wx1 wx1Var2 = this.a;
        wx1Var2.xa(wx1Var2.e.id, qh7Var2, qh7Var2.i1(), j22, i22, 0, null);
    }

    @Override // wf2
    public final void B1(dg2 dg2Var, TLObject tLObject, boolean z) {
        dx5 dx5Var;
        int i;
        int i2;
        dx5 dx5Var2;
        wx1 wx1Var = this.a;
        if (wx1Var.getParentActivity() == null || tLObject == null) {
            return;
        }
        dx5Var = ((e) wx1Var).parentLayout;
        if (dx5Var != null) {
            dx5Var2 = ((e) wx1Var).parentLayout;
            if (((ActionBarLayout) dx5Var2).w()) {
                return;
            }
        }
        Bundle bundle = new Bundle();
        boolean z2 = tLObject instanceof TLRPC.Chat;
        if (z2) {
            bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
        } else if (!(tLObject instanceof TLRPC.User)) {
            return;
        } else {
            bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
        }
        if (!z || !z2) {
            if (fh2.V(z2 ? (TLRPC.Chat) tLObject : null)) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                i = ((e) wx1Var).currentAccount;
                long j = -chat.id;
                long j2 = chat.min ? 0L : chat.access_hash;
                i2 = ((e) wx1Var).currentAccount;
                vi4 vi4Var = new vi4(j, j2, 0, "open_channel", null, "channel_rec", null, si4.g(i2), Utilities.b.nextLong());
                String i3 = si4.i(i);
                if (i3 != null) {
                    si4.e.postRunnable(new mi4(i3, vi4Var, (byte) 0));
                }
            }
            wx1Var.presentFragment(new wx1(bundle));
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, wx1Var.getResourceProvider(), wx1Var.getParentActivity());
        f8c.h(d7c.A8, wx1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        c8 c8Var = new c8(wx1Var.getParentActivity(), false, false);
        c8Var.k(uo6.M0(2131747376, null), R.drawable.msg_channel, null);
        c8Var.setMinimumWidth(v28.p2);
        c8Var.setOnClickListener(new x91(this, (byte) 11));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        c8 c8Var2 = new c8(wx1Var.getParentActivity(), false, false);
        c8Var2.k(uo6.M0(2131746226, null), R.drawable.msg_addbot, null);
        c8Var2.setMinimumWidth(v28.p2);
        c8Var2.setOnClickListener(new b0(this, (TLRPC.Chat) tLObject, dg2Var, (byte) 19));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
        wx1 wx1Var2 = new wx1(bundle);
        wx1Var2.ra = true;
        wx1Var.presentFragmentAsPreviewWithMenu(wx1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
        wx1Var.v5();
    }

    @Override // wf2
    public final void D(dg2 dg2Var, TLRPC.Document document, RectF rectF) {
        if (dg2Var == null || document == null) {
            return;
        }
        wx1 wx1Var = this.a;
        if (wx1Var.getParentLayout() == null || !V1(dg2Var)) {
            return;
        }
        boolean V3 = qh7.V3(document);
        dg2Var.setScrimBlockBounds(rectF);
        d76 K = d76.K(wx1Var, dg2Var);
        K.b(R.drawable.msg_download, uo6.M0(V3 ? 2131745473 : 2131745493, null), new hr1(this, dg2Var, document, (byte) 3), false);
        K.p = new qw1(dg2Var, rectF, (byte) 0);
        K.c0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v9, types: [org.telegram.tgnet.TLRPC$ChatParticipant] */
    /* JADX WARN: Type inference failed for: r8v0, types: [gx1] */
    @Override // wf2
    public final void D1(dg2 dg2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull P0;
        TLRPC.User currentUser = dg2Var.getCurrentUser();
        wx1 wx1Var = this.a;
        if (!cn.G1(wx1Var.getParentActivity()) || (chat = wx1Var.e) == null || currentUser == null || fh2.V(chat)) {
            return;
        }
        cq7 messagesController = wx1Var.getMessagesController();
        long j = wx1Var.e.id;
        long j2 = currentUser.id;
        jv6 jv6Var = (jv6) messagesController.v1.f(j);
        if (jv6Var == null && (P0 = messagesController.P0(j)) != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                chatParticipant = P0.participants.participants.get(i);
                if (chatParticipant.user_id == j2) {
                    break;
                }
            }
        }
        chatParticipant = (TLObject) jv6Var.f(j2);
        d(dg2Var, chatParticipant);
    }

    @Override // wf2
    public final void E(dg2 dg2Var) {
        qh7 messageObject = dg2Var.getMessageObject();
        messageObject.k.summarizedOpen = !r1.summarizedOpen;
        messageObject.u6(true);
        wx1 wx1Var = this.a;
        wx1Var.getMessagesStorage().c2(qh7.E0(messageObject.k), messageObject.k);
        wx1Var.getMessagesController().o4.h(messageObject, true, false);
        e(dg2Var, true, false, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x00ff, code lost:
    
        if (im3.n(r5) != r8.p6) goto L77;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013f  */
    @Override // wf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F(dg2 dg2Var, int i, float f, float f2, boolean z) {
        Integer num;
        String str;
        TLRPC.MessageReplyHeader messageReplyHeader;
        String str2;
        byte[] bArr;
        TLRPC.MessageReplyHeader messageReplyHeader2;
        byte[] bArr2;
        TLRPC.Message message;
        String str3;
        long j;
        boolean z2;
        TLRPC.Chat O0;
        TLRPC.Message message2;
        TLRPC.MessageReplyHeader messageReplyHeader3;
        TLRPC.MessageReplyHeader messageReplyHeader4;
        TLRPC.Chat O02;
        TLRPC.MessageReplyHeader messageReplyHeader5;
        qh7 qh7Var;
        TLRPC.MessageReplyHeader messageReplyHeader6;
        TLRPC.MessageReplyHeader messageReplyHeader7;
        TLRPC.Message message3;
        TL_stories.StoryItem storyItem;
        a aVar;
        boolean b = b();
        wx1 wx1Var = this.a;
        if (!b && !z) {
            aVar = ((e) wx1Var).actionBar;
            if ((aVar.E() || wx1Var.j8()) && !wx1Var.C9.y(dg2Var.getMessageObject())) {
                wx1Var.Za(dg2Var, f, f2, !dg2Var.N2(f));
                return;
            }
            return;
        }
        if (lvc.B(wx1Var.f)) {
            W0(dg2Var);
            return;
        }
        qh7 messageObject = dg2Var.getMessageObject();
        if (messageObject != null) {
            if (messageObject.q4() && (storyItem = (message3 = messageObject.k).replyStory) != null) {
                if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    yw2.v(null, 2131744056, b61.b0(wx1Var), R.raw.story_bomb1, 36);
                    return;
                }
                storyItem.dialogId = im3.n(message3.reply_to.peer);
                storyItem.messageId = messageObject.i1();
                storyItem.messageType = 3;
                lpb.b(storyItem, wx1Var.f);
                wx1Var.getOrCreateStoryViewer().J(wx1Var.getParentActivity(), storyItem, cpb.a(wx1Var.E0));
                return;
            }
            TLRPC.Message message4 = messageObject.k;
            if (message4 == null || (messageReplyHeader7 = message4.reply_to) == null || (messageReplyHeader7.flags & 2048) == 0) {
                if (message4 != null && (messageReplyHeader2 = message4.reply_to) != null && (bArr2 = messageReplyHeader2.poll_option) != null) {
                    num = null;
                    str2 = null;
                    bArr = bArr2;
                } else if (message4 == null || (messageReplyHeader = message4.reply_to) == null || !messageReplyHeader.quote) {
                    num = null;
                    str = null;
                } else {
                    String str4 = messageReplyHeader.quote_text;
                    r9 = (messageReplyHeader.flags & 1024) != 0 ? messageReplyHeader.quote_offset : -1;
                    num = null;
                    str2 = str4;
                    bArr = 0;
                }
                long j2 = wx1Var.p6;
                message = messageObject.k;
                if (message == null && (messageReplyHeader6 = message.reply_to) != null) {
                    TLRPC.Peer peer = messageReplyHeader6.reply_to_peer_id;
                    if (peer == null) {
                        str3 = str2;
                        TLRPC.MessageFwdHeader messageFwdHeader = messageReplyHeader6.reply_from;
                        if (messageFwdHeader != null) {
                            TLRPC.Peer peer2 = messageFwdHeader.from_id;
                            if (peer2 != null) {
                                if (!(peer2 instanceof TLRPC.TL_peerUser)) {
                                    j2 = im3.n(peer2);
                                }
                                j = Long.MAX_VALUE;
                            } else {
                                TLRPC.Peer peer3 = messageFwdHeader.saved_from_peer;
                                if (peer3 != null) {
                                    j2 = im3.n(peer3);
                                }
                                j = Long.MAX_VALUE;
                            }
                        }
                    } else {
                        if (!(peer instanceof TLRPC.TL_peerUser)) {
                            long n = im3.n(peer);
                            z2 = true;
                            j = n;
                            str3 = str2;
                            O0 = j >= 0 ? wx1Var.getMessagesController().O0(Long.valueOf(-j)) : null;
                            if (j != Long.MAX_VALUE) {
                                boolean z3 = z2;
                                if (j == wx1Var.p6 || O0 == null || fh2.t0(O0) || (!O0.left && !O0.kicked)) {
                                    if (((j == wx1Var.p6 && (!fh2.c0(wx1Var.e) || !z3)) || j == Long.MAX_VALUE) && (wx1Var.k4 != 3 || ((qh7Var = messageObject.C) != null && qh7Var.W1() == wx1Var.c()))) {
                                        int i2 = wx1Var.k4;
                                        if (i2 == 2 || i2 == 1) {
                                            wx1Var.v9.A(i);
                                            wx1Var.finishFragment();
                                            return;
                                        }
                                        if (bArr != 0) {
                                            wx1Var.p8 = bArr;
                                        } else if (num != null) {
                                            wx1Var.o8 = num;
                                        } else {
                                            TLRPC.Message message5 = messageObject.k;
                                            if (message5 != null && (messageReplyHeader5 = message5.reply_to) != null && messageReplyHeader5.quote) {
                                                wx1Var.l8 = true;
                                                wx1Var.n8 = messageReplyHeader5.quote_text;
                                                wx1Var.q8 = r9;
                                                wx1Var.k8 = true;
                                            }
                                        }
                                        pk7 pk7Var = new pk7((Object) this, i, (Object) messageObject, (Object) num, (Object) bArr, (byte) 10);
                                        if (!wx1Var.H0.R) {
                                            pk7Var.run();
                                            return;
                                        }
                                        wx1Var.K3 = false;
                                        wx1Var.Ub(false, true, false);
                                        wx1Var.Cd(wx1Var.getMediaDataController().f0(), wx1Var.getMediaDataController().i1, wx1Var.getMediaDataController().l0());
                                        cn.h3(pk7Var, 80L);
                                        return;
                                    }
                                    Integer num2 = num;
                                    byte[] bArr3 = bArr;
                                    if (LaunchActivity.N1 != null) {
                                        j31 j31Var = wx1Var.Jc;
                                        if (j31Var != null) {
                                            j31Var.a(false);
                                            wx1Var.Jc = null;
                                        }
                                        LaunchActivity launchActivity = LaunchActivity.N1;
                                        final uv uvVar = new uv(this, messageObject, dg2Var);
                                        wx1Var.Jc = uvVar;
                                        int i1 = messageObject.i1();
                                        ArrayList arrayList = launchActivity.h0;
                                        if (j < 0 && (O02 = cq7.w1(launchActivity.S).O0(Long.valueOf(-j))) != null && fh2.c0(O02)) {
                                            uvVar.d();
                                            final byte b2 = 0;
                                            launchActivity.m0(j, Integer.valueOf(i), str3, num2, bArr3, new Runnable() { // from class: sd6
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b3 = b2;
                                                    uv uvVar2 = uvVar;
                                                    switch (b3) {
                                                        case 0:
                                                            String str5 = LaunchActivity.I1;
                                                            uvVar2.c(false);
                                                            break;
                                                        default:
                                                            String str6 = LaunchActivity.I1;
                                                            uvVar2.c(false);
                                                            break;
                                                    }
                                                }
                                            }, i1, r9);
                                            return;
                                        }
                                        String str5 = str3;
                                        int i3 = r9;
                                        uvVar.d();
                                        Bundle bundle = new Bundle();
                                        if (j >= 0) {
                                            bundle.putLong("user_id", j);
                                        } else {
                                            long j3 = -j;
                                            TLRPC.Chat O03 = cq7.w1(launchActivity.S).O0(Long.valueOf(j3));
                                            if (O03 != null && O03.forum) {
                                                final byte b3 = 1;
                                                launchActivity.m0(j, Integer.valueOf(i), str5, num2, bArr3, new Runnable() { // from class: sd6
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        byte b32 = b3;
                                                        uv uvVar2 = uvVar;
                                                        switch (b32) {
                                                            case 0:
                                                                String str52 = LaunchActivity.I1;
                                                                uvVar2.c(false);
                                                                break;
                                                            default:
                                                                String str6 = LaunchActivity.I1;
                                                                uvVar2.c(false);
                                                                break;
                                                        }
                                                    }
                                                }, i1, i3);
                                                return;
                                            }
                                            bundle.putLong("chat_id", j3);
                                        }
                                        bundle.putInt("message_id", i);
                                        e eVar = !arrayList.isEmpty() ? (e) y50.g(1, arrayList) : null;
                                        if (eVar == null || cq7.w1(launchActivity.S).C(bundle, eVar, null, null)) {
                                            cn.g3(new od6(launchActivity, bundle, bArr3, i, num2, str5, i3, j, uvVar, eVar));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            message2 = messageObject.k;
                            if (message2 != null || (messageReplyHeader4 = message2.reply_to) == null || TextUtils.isEmpty(messageReplyHeader4.quote_text) || !messageObject.c1 || messageObject.d1 || messageObject.d6()) {
                                TLRPC.Message message6 = messageObject.k;
                                b61.b0(wx1Var).Q(R.raw.error, 36, uo6.M0((message6 == null && (messageReplyHeader3 = message6.reply_to) != null && messageReplyHeader3.quote) ? (O0 == null || !O0.megagroup) ? fh2.T(O0) ? 2131745996 : 2131745997 : 2131745995 : (O0 == null && O0.megagroup) ? 2131745818 : !fh2.T(O0) ? 2131745819 : 2131745820, null)).k(true);
                            } else {
                                messageObject.d1 = true;
                                wx1Var.nd(messageObject, true);
                                return;
                            }
                        }
                        str3 = str2;
                    }
                    z2 = false;
                    if (j >= 0) {
                    }
                    if (j != Long.MAX_VALUE) {
                    }
                    message2 = messageObject.k;
                    if (message2 != null) {
                    }
                    TLRPC.Message message62 = messageObject.k;
                    b61.b0(wx1Var).Q(R.raw.error, 36, uo6.M0((message62 == null && (messageReplyHeader3 = message62.reply_to) != null && messageReplyHeader3.quote) ? (O0 == null || !O0.megagroup) ? fh2.T(O0) ? 2131745996 : 2131745997 : 2131745995 : (O0 == null && O0.megagroup) ? 2131745818 : !fh2.T(O0) ? 2131745819 : 2131745820, null)).k(true);
                }
                str3 = str2;
                j = j2;
                z2 = false;
                if (j >= 0) {
                }
                if (j != Long.MAX_VALUE) {
                }
                message2 = messageObject.k;
                if (message2 != null) {
                }
                TLRPC.Message message622 = messageObject.k;
                b61.b0(wx1Var).Q(R.raw.error, 36, uo6.M0((message622 == null && (messageReplyHeader3 = message622.reply_to) != null && messageReplyHeader3.quote) ? (O0 == null || !O0.megagroup) ? fh2.T(O0) ? 2131745996 : 2131745997 : 2131745995 : (O0 == null && O0.megagroup) ? 2131745818 : !fh2.T(O0) ? 2131745819 : 2131745820, null)).k(true);
            }
            num = Integer.valueOf(messageReplyHeader7.todo_item_id);
            str = null;
            str2 = str;
            bArr = str;
            long j22 = wx1Var.p6;
            message = messageObject.k;
            if (message == null) {
            }
            str3 = str2;
            j = j22;
            z2 = false;
            if (j >= 0) {
            }
            if (j != Long.MAX_VALUE) {
            }
            message2 = messageObject.k;
            if (message2 != null) {
            }
            TLRPC.Message message6222 = messageObject.k;
            b61.b0(wx1Var).Q(R.raw.error, 36, uo6.M0((message6222 == null && (messageReplyHeader3 = message6222.reply_to) != null && messageReplyHeader3.quote) ? (O0 == null || !O0.megagroup) ? fh2.T(O0) ? 2131745996 : 2131745997 : 2131745995 : (O0 == null && O0.megagroup) ? 2131745818 : !fh2.T(O0) ? 2131745819 : 2131745820, null)).k(true);
        }
    }

    @Override // wf2
    public final boolean F0(dg2 dg2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        int i;
        int i2;
        boolean x3 = qh7.x3(dg2Var.getMessageObject().k);
        wx1 wx1Var = this.a;
        if (x3) {
            TLRPC.Message message = dg2Var.getMessageObject().k;
            long n = im3.n(message != null ? message.from_id : null);
            b61 b0 = b61.b0(wx1Var);
            i2 = ((e) wx1Var).currentAccount;
            b0.Q(R.raw.passcode_lock_close, 36, cn.W2(uo6.a0(null, null, 2131743534, im3.k(i2, n)))).k(true);
            return false;
        }
        if (!dg2Var.getMessageObject().q()) {
            TLRPC.Message message2 = dg2Var.getMessageObject().k;
            long n2 = im3.n(message2 != null ? message2.from_id : null);
            b61 b02 = b61.b0(wx1Var);
            i = ((e) wx1Var).currentAccount;
            b02.Q(R.raw.passcode_lock_close, 36, cn.W2(uo6.a0(null, null, 2131743535, im3.k(i, n2)))).k(true);
            return false;
        }
        if (!wx1Var.getUserConfig().p()) {
            b61.b0(wx1Var).Q(R.raw.star_premium_2, 36, cn.R2(uo6.M0(2131743511, null), -1, 2, new ow1(this, (byte) 9), null)).k(true);
            return false;
        }
        final long M = fh2.M(wx1Var.e, wx1Var.x8, true);
        final epa sendMessagesHelper = wx1Var.getSendMessagesHelper();
        final qh7 messageObject = dg2Var.getMessageObject();
        sendMessagesHelper.getClass();
        if (messageObject == null) {
            return true;
        }
        final int hash = Objects.hash(Long.valueOf(qh7.E0(messageObject.k)), Integer.valueOf(messageObject.i1()), Integer.valueOf(todoItem.id));
        sendMessagesHelper.L.put(Integer.valueOf(hash), Boolean.valueOf(z));
        TLMethod_messages_toggleTodoCompleted tLMethod_messages_toggleTodoCompleted = new TLMethod_messages_toggleTodoCompleted();
        tLMethod_messages_toggleTodoCompleted.msg_id = messageObject.i1();
        tLMethod_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().n1(qh7.E0(messageObject.k));
        if (z) {
            tLMethod_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
        } else {
            tLMethod_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
        }
        sendMessagesHelper.getConnectionsManager().sendRequest(tLMethod_messages_toggleTodoCompleted, new RequestDelegate() { // from class: poa
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                epa epaVar = epa.this;
                final boolean z2 = z;
                if (tL_error == null) {
                    final qs7 messagesStorage = epaVar.getMessagesStorage();
                    qh7 qh7Var = messageObject;
                    final long E0 = qh7.E0(qh7Var.k);
                    final int i1 = qh7Var.i1();
                    final int i3 = todoItem.id;
                    final long e = messagesStorage.getUserConfig().e();
                    final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                    nv3 nv3Var = messagesStorage.a;
                    final long j = M;
                    nv3Var.b(new Runnable() { // from class: wr7
                        /* JADX WARN: Removed duplicated region for block: B:104:0x01a7  */
                        /* JADX WARN: Removed duplicated region for block: B:106:0x01ac  */
                        /* JADX WARN: Removed duplicated region for block: B:31:0x01a0 A[ORIG_RETURN, RETURN] */
                        /* JADX WARN: Removed duplicated region for block: B:33:0x00d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:55:0x0168  */
                        /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:66:0x018b  */
                        /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:72:0x0197  */
                        /* JADX WARN: Removed duplicated region for block: B:74:0x019c  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            SQLitePreparedStatement sQLitePreparedStatement;
                            SQLiteCursor sQLiteCursor;
                            SQLitePreparedStatement sQLitePreparedStatement2;
                            SQLitePreparedStatement sQLitePreparedStatement3;
                            SQLiteCursor sQLiteCursor2;
                            SQLiteCursor queryFinalized;
                            NativeByteBuffer byteBufferValue;
                            NativeByteBuffer byteBufferValue2;
                            qs7 qs7Var = qs7.this;
                            long j2 = E0;
                            int i4 = i1;
                            long j3 = e;
                            long j4 = j;
                            int i5 = i3;
                            boolean z3 = z2;
                            int i6 = currentTime;
                            SQLiteCursor sQLiteCursor3 = null;
                            try {
                                sQLiteCursor = qs7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
                                try {
                                    if (sQLiteCursor.next() && (byteBufferValue2 = sQLiteCursor.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), true);
                                        TLdeserialize.readAttachPath(byteBufferValue2, j3);
                                        byteBufferValue2.reuse();
                                        sQLiteCursor.dispose();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                                            qh7.n6(qs7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia, i5, z3, i6);
                                            sQLitePreparedStatement = qs7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                                            try {
                                                sQLitePreparedStatement.requery();
                                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                                qh7.E5(TLdeserialize);
                                                TLdeserialize.serializeToStream(nativeByteBuffer);
                                                sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer);
                                                sQLitePreparedStatement.bindInteger(2, i4);
                                                sQLitePreparedStatement.bindLong(3, j2);
                                                sQLitePreparedStatement.step();
                                                sQLitePreparedStatement.dispose();
                                                nativeByteBuffer.reuse();
                                            } catch (Exception e2) {
                                                e = e2;
                                                sQLitePreparedStatement2 = sQLitePreparedStatement;
                                                sQLiteCursor = null;
                                                try {
                                                    rk4.g(e, true);
                                                    if (sQLiteCursor != null) {
                                                        sQLiteCursor.dispose();
                                                        sQLiteCursor = null;
                                                    }
                                                    if (sQLitePreparedStatement2 != null) {
                                                        sQLitePreparedStatement2.dispose();
                                                        sQLitePreparedStatement3 = null;
                                                        if (qs7Var.u0(5, j2)) {
                                                        }
                                                    } else {
                                                        sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                                        if (qs7Var.u0(5, j2)) {
                                                        }
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    sQLiteCursor3 = sQLiteCursor;
                                                    sQLitePreparedStatement = sQLitePreparedStatement2;
                                                    if (sQLiteCursor3 != null) {
                                                        sQLiteCursor3.dispose();
                                                    }
                                                    if (sQLitePreparedStatement != null) {
                                                        sQLitePreparedStatement.dispose();
                                                    }
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                if (sQLiteCursor3 != null) {
                                                }
                                                if (sQLitePreparedStatement != null) {
                                                }
                                                throw th;
                                            }
                                        }
                                        sQLiteCursor = null;
                                    }
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                        sQLiteCursor = null;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    sQLitePreparedStatement2 = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    sQLiteCursor3 = sQLiteCursor;
                                    sQLitePreparedStatement = null;
                                }
                            } catch (Exception e4) {
                                e = e4;
                                sQLiteCursor = null;
                                sQLitePreparedStatement2 = null;
                            } catch (Throwable th4) {
                                th = th4;
                                sQLitePreparedStatement = null;
                            }
                            sQLitePreparedStatement3 = null;
                            try {
                                if (qs7Var.u0(5, j2)) {
                                    try {
                                        sQLiteCursor2 = sQLiteCursor;
                                        try {
                                            queryFinalized = qs7Var.b.queryFinalized("SELECT data FROM messages_topics WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
                                            try {
                                            } catch (Exception e5) {
                                                e = e5;
                                                sQLiteCursor3 = queryFinalized;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                sQLiteCursor3 = queryFinalized;
                                            }
                                        } catch (Exception e6) {
                                            e = e6;
                                            sQLiteCursor3 = sQLiteCursor2;
                                            rk4.g(e, true);
                                            if (sQLiteCursor3 != null) {
                                            }
                                            if (sQLitePreparedStatement3 == null) {
                                            }
                                            sQLitePreparedStatement3.dispose();
                                        } catch (Throwable th6) {
                                            th = th6;
                                            sQLiteCursor3 = sQLiteCursor2;
                                            if (sQLiteCursor3 != null) {
                                            }
                                            if (sQLitePreparedStatement3 != null) {
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        sQLiteCursor2 = sQLiteCursor;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        sQLiteCursor2 = sQLiteCursor;
                                    }
                                    if (queryFinalized.next() && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                        TLdeserialize2.readAttachPath(byteBufferValue, j3);
                                        byteBufferValue.reuse();
                                        TLRPC.MessageMedia messageMedia2 = TLdeserialize2.media;
                                        if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                                            qh7.n6(qs7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia2, i5, z3, i6);
                                            queryFinalized.dispose();
                                            try {
                                                SQLitePreparedStatement executeFast = qs7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                                                try {
                                                    executeFast.requery();
                                                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(TLdeserialize2.getObjectSize());
                                                    TLdeserialize2.serializeToStream(nativeByteBuffer2);
                                                    executeFast.bindByteBuffer(1, nativeByteBuffer2);
                                                    executeFast.bindInteger(2, i4);
                                                    executeFast.bindLong(3, j2);
                                                    executeFast.step();
                                                    executeFast.dispose();
                                                    try {
                                                        nativeByteBuffer2.reuse();
                                                        sQLitePreparedStatement3 = null;
                                                        if (sQLiteCursor3 != null) {
                                                            sQLiteCursor3.dispose();
                                                        }
                                                        if (sQLitePreparedStatement3 == null) {
                                                            return;
                                                        }
                                                    } catch (Exception e8) {
                                                        e = e8;
                                                        sQLitePreparedStatement3 = null;
                                                        rk4.g(e, true);
                                                        if (sQLiteCursor3 != null) {
                                                            sQLiteCursor3.dispose();
                                                        }
                                                        if (sQLitePreparedStatement3 == null) {
                                                            return;
                                                        }
                                                        sQLitePreparedStatement3.dispose();
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        sQLitePreparedStatement3 = null;
                                                        if (sQLiteCursor3 != null) {
                                                            sQLiteCursor3.dispose();
                                                        }
                                                        if (sQLitePreparedStatement3 != null) {
                                                            sQLitePreparedStatement3.dispose();
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Exception e9) {
                                                    e = e9;
                                                    sQLitePreparedStatement3 = executeFast;
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                    sQLitePreparedStatement3 = executeFast;
                                                }
                                            } catch (Exception e10) {
                                                e = e10;
                                            }
                                            sQLitePreparedStatement3.dispose();
                                        }
                                    }
                                    sQLiteCursor3 = queryFinalized;
                                    if (sQLiteCursor3 != null) {
                                    }
                                    if (sQLitePreparedStatement3 == null) {
                                    }
                                    sQLitePreparedStatement3.dispose();
                                }
                            } catch (Throwable th10) {
                                th = th10;
                            }
                        }
                    });
                    epaVar.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                }
                cn.g3(new zd4((Object) epaVar, hash, z2, (byte) 3));
            }
        });
        return true;
    }

    @Override // wf2
    public final void F1(dg2 dg2Var) {
        qh7 messageObject = dg2Var.getMessageObject();
        wx1 wx1Var = this.a;
        wx1Var.z5 = messageObject;
        wx1Var.I7();
    }

    @Override // wf2
    public final boolean G() {
        SparseArray[] sparseArrayArr = this.a.s6;
        return sparseArrayArr[1].size() + sparseArrayArr[0].size() > 0;
    }

    @Override // wf2
    public final cu8 G1() {
        return this.a.eb;
    }

    @Override // wf2
    public final void H(dg2 dg2Var, CharacterStyle characterStyle, boolean z) {
        w22 w22Var;
        wx1 wx1Var = this.a;
        if (!z && (w22Var = wx1Var.g4) != null) {
            w22Var.b(dg2Var.getMessageObject(), characterStyle instanceof fsc ? "@" : (!(characterStyle instanceof URLSpan) || (characterStyle instanceof jx4)) ? null : ((URLSpan) characterStyle).getURL());
        }
        wx1Var.s6(characterStyle, z, dg2Var.getMessageObject(), dg2Var);
    }

    @Override // wf2
    public final void H0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        wx1 wx1Var = this.a;
        if (wx1Var.i8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) i0c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (wx1Var.getParentActivity() != null) {
            if (wx1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                ju1 ju1Var = wx1Var.e0;
                qh7 messageObject = dg2Var.getMessageObject();
                qh7 messageObject2 = dg2Var.getMessageObject();
                at1 at1Var = null;
                String str = tL_inlineButtonTypeUrl != null ? tL_inlineButtonTypeUrl.url : null;
                j31 j31Var = wx1Var.Jc;
                if (j31Var != null) {
                    j31Var.a(true);
                    wx1Var.Jc = null;
                }
                if (str == null || dg2Var.getMessageObject() == null) {
                    wx1Var.Jc = null;
                } else {
                    at1Var = new at1(wx1Var, dg2Var.getMessageObject().i1(), str, dg2Var, (byte) 1);
                    wx1Var.Jc = at1Var;
                }
                ju1Var.w0(keyboardButtonProto, messageObject, messageObject2, at1Var);
            }
        }
    }

    @Override // wf2
    public final void H1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new xo2(str2, str, false), 0, spannableString.length(), 33);
        cn.g(spannableString);
        b61.b0(this.a).i(uo6.M0(2131751945, null)).j();
    }

    @Override // wf2
    public final boolean I() {
        wx1 wx1Var = this.a;
        return lvc.B(wx1Var.f) || lvc.D(wx1Var.f);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[RETURN] */
    @Override // wf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean I1(long j) {
        TLRPC.ChatFull P0;
        wx1 wx1Var = this.a;
        TLRPC.Chat chat = wx1Var.e;
        if (chat != null && !fh2.V(chat)) {
            cq7 messagesController = wx1Var.getMessagesController();
            long j2 = wx1Var.e.id;
            if (j2 == j) {
                messagesController.getClass();
                return true;
            }
            jv6 jv6Var = (jv6) messagesController.v1.f(j2);
            if (jv6Var == null && (P0 = messagesController.P0(j2)) != null && P0.participants != null) {
                for (int i = 0; i < P0.participants.participants.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(i);
                    if (chatParticipant.user_id == j) {
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            return true;
                        }
                    }
                }
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) jv6Var.f(j);
            if ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant instanceof TLRPC.TL_channelParticipantCreator)) {
            }
        }
        return false;
    }

    @Override // wf2
    public final void K0(dg2 dg2Var) {
        int i;
        int i2;
        wt1 wt1Var;
        qh7 primaryMessageObject = dg2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.k3 = !primaryMessageObject.k3;
            primaryMessageObject.M1 = true;
            wx1 wx1Var = this.a;
            tt1 tt1Var = wx1Var.E0;
            if (tt1Var != null && (wt1Var = wx1Var.G0) != null && wt1Var.y < 0) {
                for (int childCount = tt1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = wx1Var.E0.getChildAt(childCount);
                    wx1Var.E0.getClass();
                    i = RecyclerView.U(childAt);
                    if (i >= 0 && lje.d(childAt)) {
                        i2 = wx1Var.o7(childAt);
                        break;
                    }
                }
            }
            i = -1;
            i2 = 0;
            wx1Var.od(primaryMessageObject, false);
            ss5 ss5Var = wx1Var.T1;
            if (ss5Var != null) {
                ss5Var.f(true);
            }
            if (i < 0 || dg2Var.getCurrentMessagesGroup() != null) {
                return;
            }
            wx1Var.G0.g1(i, i2);
        }
    }

    @Override // wf2
    public final void K1(dg2 dg2Var, mj8 mj8Var) {
        TLRPC.Message message;
        if (dg2Var == null) {
            mj8Var.run();
            return;
        }
        qh7 messageObject = dg2Var.getMessageObject();
        if (messageObject == null || ((messageObject.z4() && !messageObject.k3()) || (message = messageObject.k) == null || message.rich_message == null)) {
            mj8Var.run();
        } else {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
        }
    }

    @Override // wf2
    public final void L0(dg2 dg2Var, float f, float f2) {
        this.a.e6(dg2Var, true, false, f, f2, false, false, false);
    }

    @Override // wf2
    public final void M1(dg2 dg2Var) {
        qh7 messageObject = dg2Var.getMessageObject();
        if (messageObject == null || messageObject.D != 27) {
            return;
        }
        messageObject.m6();
        messageObject.M1 = true;
        dg2Var.M1();
        dg2Var.requestLayout();
        this.a.H0.M(messageObject, false, false);
    }

    @Override // wf2
    public final int N() {
        return this.a.k4;
    }

    @Override // wf2
    public final String N0(dg2 dg2Var) {
        wx1 wx1Var;
        int i;
        if (dg2Var.getMessageObject() == null || (i = (wx1Var = this.a).Fc) == 0 || i != dg2Var.getMessageObject().i1() || wx1Var.Gc != 3) {
            return null;
        }
        return wx1Var.Ic;
    }

    @Override // wf2
    public final void O(dg2 dg2Var) {
        qh7 primaryMessageObject = dg2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.od(primaryMessageObject, false);
    }

    @Override // wf2
    public final void O0(dg2 dg2Var) {
        if (dg2Var.getMessageObject().K3()) {
            Q0();
            return;
        }
        wx1 wx1Var = this.a;
        if (wx1Var.E3 || wx1Var.E0 == null || wx1Var.getParentActivity() == null || wx1Var.fragmentView == null) {
            return;
        }
        if (wx1Var.N2 == null) {
            int indexOfChild = wx1Var.q1.indexOfChild(wx1Var.Y);
            if (indexOfChild == -1) {
                return;
            }
            ss5 D4 = wx1Var.D4(250.0f, 3, indexOfChild + 1, false);
            wx1Var.N2 = D4;
            D4.v(uo6.M0(2131748971, null));
        }
        qh7 messageObject = dg2Var.getMessageObject();
        if (messageObject != null) {
            TLRPC.User currentUser = dg2Var.getCurrentUser();
            float compactForwardHintTop = dg2Var.getCompactForwardHintTop();
            if (Float.isNaN(compactForwardHintTop)) {
                if (currentUser == null || currentUser.id != 0) {
                    compactForwardHintTop = cn.M(22.0f);
                    if (!messageObject.a4() && dg2Var.E9 && dg2Var.p9 != null) {
                        compactForwardHintTop += cn.M(20.0f);
                    }
                } else {
                    compactForwardHintTop = (dg2Var.getMeasuredHeight() - Math.max(0, dg2Var.getBottom() - ((View) dg2Var.getParent()).getMeasuredHeight())) - cn.M(50.0f);
                }
            }
            if (wx1Var.C7(dg2Var, compactForwardHintTop) > cn.M(80.0f)) {
                wx1Var.N2.z(wx1Var.B7(dg2Var, dg2Var.getForwardNameCenterX()), wx1Var.C7(dg2Var, compactForwardHintTop) - cn.M(4.0f), true);
            }
        }
    }

    @Override // wf2
    public final int P(dg2 dg2Var) {
        yw8 yw8Var;
        wx1 wx1Var = this.a;
        if (!wx1Var.Md.f || (yw8Var = wx1Var.Vd) == null || yw8Var.n != dg2Var || yw8Var.a.getWidth() <= 0) {
            return 0;
        }
        return wx1Var.Vd.a.getHeight();
    }

    @Override // wf2
    public final boolean P0(dg2 dg2Var, TL_iv.PageBlock pageBlock) {
        qh7 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (dg2Var != null && pageBlock != null) {
            wx1 wx1Var = this.a;
            if (wx1Var.getParentActivity() != null && (messageObject = dg2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.z2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.z2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    o0a o0aVar = (o0a) arrayList2.get(i);
                    if (o0aVar instanceof b1a) {
                        arrayList.add(((b1a) o0aVar).w0);
                    } else if (o0aVar instanceof n1a) {
                        arrayList.add(((n1a) o0aVar).w0);
                    } else if (o0aVar instanceof t0a) {
                        ArrayList arrayList3 = ((t0a) o0aVar).d0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((i0a) obj).b);
                        }
                    } else if (o0aVar instanceof f1a) {
                        ArrayList arrayList4 = ((f1a) o0aVar).d0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((i0a) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.U1(null, wx1Var, null);
                    return r0.n1(null, null, null, null, null, null, null, indexOf, new mw1(wx1Var, arrayList), null, 0L, 0L, 0L, true, new lw1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override // wf2
    public final void Q(dg2 dg2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        wx1 wx1Var = this.a;
        if (wx1Var.getParentActivity() != null) {
            if (wx1Var.Fa == null) {
                di9 di9Var = new di9(wx1Var.getParentActivity());
                wx1Var.Fa = di9Var;
                wx1Var.q1.addView(di9Var, eff.e(-1, -1, 48));
            }
            di9 di9Var2 = wx1Var.Fa;
            HashMap hashMap = di9Var2.a;
            ArrayList arrayList = di9Var2.c;
            arrayList.clear();
            int i = di9Var2.d;
            yuc h = yuc.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.Z) {
                ArrayList arrayList2 = i57.e0(i).m1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && cq7.w1(i).b2(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = cq7.w1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !im3.B(j3)) {
                        if (im3.D(dialog.id)) {
                            TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(dialog.id));
                            if (b2 != null && !lvc.v(b2) && !lvc.z(b2) && !lvc.C(b2.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-dialog.id));
                            if (O0 != null && !O0.forum && !fh2.r0(O0) && ((!O0.gigagroup || fh2.N(O0)) && (!fh2.T(O0) || O0.creator || (((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_messages) || O0.megagroup)))) {
                                int i5 = dialog.folder_id;
                                long j5 = dialog.id;
                                if (i5 == 1) {
                                    arrayList3.add(Long.valueOf(j5));
                                } else {
                                    arrayList.add(Long.valueOf(j5));
                                }
                            }
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
            String b = di9.b(dg2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && im3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                ci9 ci9Var = new ci9(di9Var2, dg2Var, arrayList5, new jg9(di9Var2, b, (byte) 8));
                ci9Var.setBounds(0, 0, di9Var2.getMeasuredWidth(), di9Var2.getMeasuredHeight());
                ci9Var.setCallback(di9Var2);
                if (hashMap.containsKey(b)) {
                    return;
                }
                hashMap.put(b, ci9Var);
            }
        }
    }

    @Override // wf2
    public final void Q0() {
        wx1 wx1Var = this.a;
        wx1Var.o6();
        UndoView undoView = wx1Var.R3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, wx1Var.p6, null);
    }

    @Override // wf2
    public final boolean Q1(qh7 qh7Var) {
        return !this.a.s.containsKey(qh7Var);
    }

    @Override // wf2
    public final gy1 R() {
        return this.a.Zc;
    }

    @Override // wf2
    public final void R0(dg2 dg2Var) {
        wx1 wx1Var = this.a;
        if (!wx1Var.getMessagesController().m5()) {
            ef efVar = new ef(3, null, wx1Var.getParentActivity());
            efVar.r(200L);
            wx1Var.getMessagesController().T0(new se(this, efVar, dg2Var, (byte) 11));
        } else {
            if (dg2Var.getMessageObject() != null) {
                dg2Var.getMessageObject().u2 = Boolean.FALSE;
            }
            dg2Var.a4();
        }
    }

    @Override // wf2
    public final void R1(dg2 dg2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        a aVar;
        qh7 messageObject;
        if (chat == null) {
            return;
        }
        wx1 wx1Var = this.a;
        aVar = ((e) wx1Var).actionBar;
        if (aVar.E() || wx1Var.j8()) {
            wx1Var.Za(dg2Var, f, f2, true);
            return;
        }
        if (z || !chat.signature_profiles || (messageObject = dg2Var.getMessageObject()) == null || qh7.E0(messageObject.k) == 1271266957) {
            h(dg2Var, chat, i, z);
        } else {
            wx1Var.Ma(im3.n(messageObject.k.from_id));
        }
    }

    @Override // wf2
    public final void S(qh7 qh7Var) {
        this.a.s.put(qh7Var, Boolean.TRUE);
    }

    @Override // wf2
    public final void S0(dg2 dg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.u6(dg2Var, reactionCount, z, f, f2);
    }

    @Override // wf2
    public final void S1(dg2 dg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        wx1 wx1Var = this.a;
        wx1Var.getSendMessagesHelper().m0(true, dg2Var.getMessageObject(), keyboardInlineButton, null, null, wx1Var);
    }

    @Override // wf2
    public final void T(dg2 dg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        bt1 bt1Var;
        int i;
        pr7 pr7Var;
        qh7 messageObject = dg2Var.getMessageObject();
        byte b = 1;
        if (!(messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview)) {
            TLRPC.Message message = messageObject.k;
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
                ArrayList arrayList = new ArrayList();
                int i2 = -1;
                for (int i3 = 0; i3 < tL_messageMediaPaidMedia.extended_media.size(); i3++) {
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = tL_messageMediaPaidMedia.extended_media.get(i3);
                    if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMedia) {
                        TLRPC.TL_messageExtendedMedia tL_messageExtendedMedia = (TLRPC.TL_messageExtendedMedia) messageExtendedMedia2;
                        if (tL_messageExtendedMedia == messageExtendedMedia) {
                            i2 = arrayList.size();
                        }
                        TLRPC.TL_message U5 = wx1.U5(message);
                        if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                            U5.attachPath = tL_messageExtendedMedia.attachPath;
                        } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                            U5.attachPath = message.attachPath;
                        }
                        U5.media = tL_messageExtendedMedia.media;
                        U5.noforwards = true;
                        arrayList.add(new qh7(messageObject.K1, U5, false, true));
                    }
                }
                if (i2 <= -1 || arrayList.isEmpty()) {
                    return;
                }
                PhotoViewer r0 = PhotoViewer.r0();
                wx1 wx1Var = this.a;
                r0.U1(null, wx1Var, wx1Var.Ma);
                PhotoViewer.r0().o1(arrayList, i2, this.a.a(), 0L, 0L, this.a.pb);
                return;
            }
            return;
        }
        wx1 wx1Var2 = this.a;
        j31 j31Var = wx1Var2.Jc;
        if (j31Var != null) {
            j31Var.a(true);
            wx1Var2.Jc = null;
        }
        if (dg2Var.getMessageObject() == null) {
            wx1Var2.Jc = null;
            bt1Var = null;
        } else {
            bt1Var = new bt1(wx1Var2, dg2Var.getMessageObject().i1(), dg2Var, b);
            wx1Var2.Jc = bt1Var;
        }
        i = ((e) this.a).currentAccount;
        zfb v = zfb.v(i, false);
        Objects.requireNonNull(bt1Var);
        xq1 xq1Var = new xq1(bt1Var, (byte) 11);
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        z6c F = zfb.F();
        if (messageObject == null || context == null) {
            pr7Var = null;
        } else {
            long E0 = qh7.E0(messageObject.k);
            int i1 = messageObject.i1();
            TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
            tL_inputInvoiceMessage.peer = cq7.w1(v.a).n1(E0);
            tL_inputInvoiceMessage.msg_id = i1;
            TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
            JSONObject u = rz0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
            }
            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
            pr7Var = new pr7(v, ConnectionsManager.getInstance(v.a).sendRequest(tLMethod_payments_getPaymentForm, new vw0((Object) v, (Object) messageObject, (Object) tL_inputInvoiceMessage, (Object) xq1Var, (byte) 24)), (byte) 24);
        }
        if (pr7Var != null) {
            bt1Var.b = pr7Var;
            bt1Var.d();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // wf2
    public final boolean T1(dg2 dg2Var, final TLRPC.User user) {
        char c;
        int i;
        se0 b;
        int i2;
        nu1 nu1Var;
        mu1 mu1Var;
        final byte b2 = 0;
        if (!g()) {
            return false;
        }
        wx1 wx1Var = this.a;
        final byte b3 = 1;
        ?? r2 = (wx1Var.e == null || ((nu1Var = wx1Var.h1) != null && nu1Var.getVisibility() == 0) || ((mu1Var = wx1Var.X) != null && mu1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat = wx1Var.e;
        ?? r4 = (chat == null || !(wx1Var.w4 == 0 || wx1Var.B4) || (fh2.T(chat) && !wx1Var.e.megagroup)) ? 0 : 1;
        ye0[] ye0VarArr = new ye0[r2 + 2 + r4];
        ye0VarArr[0] = ye0.d;
        ye0VarArr[1] = ye0.h;
        final byte b4 = 2;
        if (r2 != 0) {
            ye0VarArr[2] = ye0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            ye0VarArr[c] = ye0.r;
        }
        TLRPC.UserFull c2 = wx1Var.getMessagesController().c2(user.id);
        if (c2 != null) {
            b = se0.c(user, c2, ye0VarArr);
            if (!tq4.h(b)) {
                i2 = ((e) wx1Var).classGuid;
                b = se0.b(user, i2, ye0VarArr);
            }
        } else {
            i = ((e) wx1Var).classGuid;
            b = se0.b(user, i, ye0VarArr);
        }
        if (tq4.h(b)) {
            tq4.q().G((ViewGroup) wx1Var.fragmentView, wx1Var.Ma, b, new eg((Object) this, (Object) dg2Var, (Object) user, (byte) 15));
            return true;
        }
        d76 K = d76.K(wx1Var, dg2Var);
        K.b(R.drawable.msg_openprofile, uo6.M0(2131747351, null), new Runnable(this) { // from class: tw1
            public final /* synthetic */ gx1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b2;
                TLRPC.User user2 = user;
                gx1 gx1Var = this.b;
                switch (b5) {
                    case 0:
                        gx1Var.m(user2, false);
                        break;
                    case 1:
                        gx1Var.c(user2);
                        break;
                    default:
                        gx1Var.a.Ka(user2);
                        break;
                }
            }
        }, false);
        K.b(R.drawable.msg_discussion, uo6.M0(2131745157, null), new hr1(this, dg2Var, user, (byte) 4), false);
        K.l(R.drawable.msg_mention, uo6.M0(2131748248, null), new Runnable(this) { // from class: tw1
            public final /* synthetic */ gx1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b3;
                TLRPC.User user2 = user;
                gx1 gx1Var = this.b;
                switch (b5) {
                    case 0:
                        gx1Var.m(user2, false);
                        break;
                    case 1:
                        gx1Var.c(user2);
                        break;
                    default:
                        gx1Var.a.Ka(user2);
                        break;
                }
            }
        }, r2);
        K.l(R.drawable.msg_search, uo6.M0(2131753712, null), new Runnable(this) { // from class: tw1
            public final /* synthetic */ gx1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TLRPC.User user2 = user;
                gx1 gx1Var = this.b;
                switch (b5) {
                    case 0:
                        gx1Var.m(user2, false);
                        break;
                    case 1:
                        gx1Var.c(user2);
                        break;
                    default:
                        gx1Var.a.Ka(user2);
                        break;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -cn.M(48.0f));
        K.c0();
        return true;
    }

    @Override // wf2
    public final void U(dg2 dg2Var, TLRPC.User user, float f, float f2) {
        a aVar;
        wx1 wx1Var = this.a;
        aVar = ((e) wx1Var).actionBar;
        boolean z = true;
        if (aVar.E() || wx1Var.j8()) {
            wx1Var.Za(dg2Var, f, f2, true);
            return;
        }
        if (dg2Var != null && dg2Var.getMessageObject() != null && dg2Var.getMessageObject().C4()) {
            n1(dg2Var, 10);
            return;
        }
        if (!fh2.c0(wx1Var.e) && !wx1Var.r8()) {
            z = false;
        }
        m(user, z);
    }

    @Override // wf2
    public final void U0(dg2 dg2Var) {
        int i;
        gj2 gj2Var;
        lh7 lh7Var;
        int i2;
        wx1 wx1Var = this.a;
        di9 di9Var = wx1Var.Fa;
        if (di9Var != null) {
            HashMap hashMap = di9Var.a;
            ci9 ci9Var = (ci9) hashMap.get(di9.b(dg2Var));
            u51 u51Var = null;
            qh7 qh7Var = ci9Var != null ? ci9Var.I : null;
            ci9 ci9Var2 = (ci9) wx1Var.Fa.a.get(di9.b(dg2Var));
            long j = (ci9Var2 == null || (i2 = ci9Var2.V) == -1) ? 0L : ci9Var2.x[i2].d;
            if (qh7Var != null && j != 0) {
                Activity parentActivity = wx1Var.getParentActivity();
                i = ((e) wx1Var).currentAccount;
                if (!el.h(parentActivity, i, j, false)) {
                    ArrayList arrayList = (qh7Var.g1() == 0 || (lh7Var = (lh7) wx1Var.T6.f(qh7Var.g1())) == null) ? null : lh7Var.d;
                    if (arrayList == null) {
                        arrayList = jz6.s(qh7Var);
                    }
                    boolean z = j == yuc.h(yuc.w0).n;
                    long j2 = j;
                    gj2 gj2Var2 = new gj2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        gj2Var2.run();
                        gj2Var = null;
                    } else {
                        gj2Var = gj2Var2;
                    }
                    u51Var = b61.v(wx1Var.getParentActivity(), wx1Var, null, 1, j2, 1, wx1Var.getThemedColor(d7c.oj), wx1Var.getThemedColor(d7c.qj), 5000, false, gj2Var);
                    u51Var.k = true;
                    u51Var.k(u51Var.e instanceof f51);
                }
            }
            ci9 ci9Var3 = (ci9) hashMap.get(di9.b(dg2Var));
            if (ci9Var3 != null) {
                if (u51Var == null) {
                    ci9Var3.V = -1;
                    ci9Var3.d();
                    return;
                }
                y41 y41Var = u51Var.e;
                if (!(y41Var instanceof b51)) {
                    ci9Var3.d();
                    return;
                }
                b51 b51Var = (b51) y41Var;
                ci9Var3.a0 = b51Var;
                b51Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = ci9Var3.a0.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new y(ci9Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override // wf2
    public final void V(int i) {
        int i2;
        SpannableStringBuilder W2;
        int i3;
        byte b = 3;
        byte b2 = 2;
        byte b3 = 1;
        wx1 wx1Var = this.a;
        try {
            if (i == 0) {
                wx1Var.z5();
                gv1 gv1Var = wx1Var.S3;
                if (gv1Var != null) {
                    gv1Var.l(0L, 84, null, new ow1(this, b3));
                    wx1Var.S3.performHapticFeedback(3, 2);
                    return;
                }
                return;
            }
            if (i == 1) {
                String x = uo6.x(wx1Var.getMessagesController().N3, true);
                if (wx1Var.getMessagesController().N3 > 0) {
                    i3 = ((e) wx1Var).currentAccount;
                    W2 = cn.W2(uo6.G(jmc.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) wx1Var).currentAccount;
                    W2 = cn.W2(uo6.G(jmc.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                b61.b0(wx1Var).G(R.raw.transcribe, 6, W2).k(true);
                wx1Var.fragmentView.performHapticFeedback(3, 2);
                return;
            }
            if (i == 2 || i == 3) {
                String x2 = uo6.x(wx1Var.getMessagesController().N3, true);
                b61 b0 = b61.b0(wx1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) cn.W2(uo6.G(wx1Var.getMessagesController().M3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ").append(i == 2 ? cn.R2(uo6.M0(2131743417, null), -1, 0, new ow1(this, b2), null) : wx1Var.getMessagesController().N3 <= 0 ? "" : cn.R2(uo6.a0(null, null, 2131743416, x2), -1, 0, new ow1(this, b), null));
                b0.getClass();
                b51 b51Var = new b51(b0.X(), b0.c);
                b51Var.g(R.raw.transcribe, 36, 36, new String[0]);
                if (append != null) {
                    String charSequence = append.toString();
                    int i4 = 0;
                    for (int indexOf = charSequence.indexOf(10); indexOf >= 0 && indexOf < append.length(); indexOf = charSequence.indexOf(10, indexOf + 1)) {
                        if (i4 >= 6) {
                            append.replace(indexOf, indexOf + 1, (CharSequence) " ");
                        }
                        i4++;
                    }
                }
                b51Var.b.setText(append);
                b51Var.b.setSingleLine(false);
                b51Var.b.setMaxLines(6);
                b0.b(b51Var, 7000).k(true);
                sz0.H.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override // wf2
    public final boolean V1(dg2 dg2Var) {
        qh7 messageObject = dg2Var == null ? null : dg2Var.getMessageObject();
        if (messageObject == null || messageObject.k == null) {
            return false;
        }
        wx1 wx1Var = this.a;
        return (wx1Var.k4 == 1 || wx1Var.f8() || messageObject.k.noforwards || messageObject.D == 29) ? false : true;
    }

    @Override // wf2
    public final boolean W() {
        return this.a.k4 == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x010b, code lost:
    
        if (r1.noforwards == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0117, code lost:
    
        if (fh2.t0(r1) != false) goto L82;
     */
    @Override // wf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W0(dg2 dg2Var) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        int i;
        TLRPC.MessageFwdHeader messageFwdHeader;
        int i2;
        TLRPC.Message message2;
        int i3;
        TLRPC.Peer peer;
        lh7 lh7Var;
        int i4;
        wx1 wx1Var = this.a;
        if (wx1Var.getParentActivity() == null) {
            return;
        }
        ykc ykcVar = wx1Var.k2;
        boolean z = true;
        if (ykcVar != null && wx1Var.w4 == 0 && (dg2Var.r6 || dg2Var.s6)) {
            ykcVar.k(dg2Var.getMessageObject().f2(), true);
            return;
        }
        if (wx1Var.getMessagesController().B2()) {
            i4 = ((e) wx1Var).currentAccount;
            i5.b(i4);
            return;
        }
        ju1 ju1Var = wx1Var.e0;
        if (ju1Var != null) {
            ju1Var.W();
        }
        qh7 messageObject = dg2Var.getMessageObject();
        int i5 = wx1Var.k4;
        if (i5 == 2) {
            wx1Var.v9.A(messageObject.i1());
            wx1Var.finishFragment();
            return;
        }
        if (i5 == 3 || ((i5 == 7 && wx1Var.h4 == 2) || !((!lvc.B(wx1Var.f) && !lvc.D(wx1Var.f)) || (messageFwdHeader = messageObject.k.fwd_from) == null || messageFwdHeader.saved_from_peer == null))) {
            if (lvc.B(wx1Var.f) && (messageReplyHeader = (message = messageObject.k).reply_to) != null && (i = messageReplyHeader.reply_to_top_id) != 0) {
                wx1Var.xa(messageReplyHeader.reply_to_peer_id.channel_id, null, i, 0L, -1, message.fwd_from.saved_from_msg_id, messageObject);
                return;
            } else if (wx1Var.k4 == 7 && wx1Var.h4 == 2) {
                wx1Var.Ca(messageObject);
                return;
            } else {
                wx1Var.Da(messageObject);
                return;
            }
        }
        ArrayList arrayList = (messageObject.g1() == 0 || (lh7Var = (lh7) wx1Var.T6.f(messageObject.g1())) == null) ? null : lh7Var.d;
        if (arrayList == null) {
            arrayList = jz6.s(messageObject);
        }
        if (wx1Var.getMessagesController().q5()) {
            int i6 = messageObject.K1;
            if (!messageObject.C4() && (((message2 = messageObject.k) == null || !message2.noforwards) && (i3 = messageObject.D) != 17 && i3 != 12)) {
                long E0 = qh7.E0(message2);
                TLRPC.Chat O0 = cq7.w1(i6).O0(Long.valueOf(-E0));
                if (O0 == null || !O0.noforwards) {
                    if (E0 >= 0 || !fh2.V(O0)) {
                        TLRPC.MessageFwdHeader messageFwdHeader2 = messageObject.k.fwd_from;
                        if (messageFwdHeader2 != null && (peer = messageFwdHeader2.from_id) != null && (messageFwdHeader2.flags & 4) != 0) {
                            long n = im3.n(peer);
                            TLRPC.Chat O02 = cq7.w1(i6).O0(Long.valueOf(-n));
                            if (n < 0) {
                                if (O02 != null) {
                                }
                                if (fh2.V(O02)) {
                                }
                            }
                        }
                    }
                    boolean z2 = z;
                    wx1Var.showDialog(new ax1(this, wx1Var.getParentActivity(), wx1Var, arrayList, fh2.T(wx1Var.e), z2, wx1Var.Ma, z2, messageObject));
                    Activity parentActivity = wx1Var.getParentActivity();
                    i2 = ((e) wx1Var).classGuid;
                    cn.k3(parentActivity, i2);
                    wx1Var.fragmentView.requestLayout();
                }
            }
        }
        z = false;
        boolean z22 = z;
        wx1Var.showDialog(new ax1(this, wx1Var.getParentActivity(), wx1Var, arrayList, fh2.T(wx1Var.e), z22, wx1Var.Ma, z22, messageObject));
        Activity parentActivity2 = wx1Var.getParentActivity();
        i2 = ((e) wx1Var).classGuid;
        cn.k3(parentActivity2, i2);
        wx1Var.fragmentView.requestLayout();
    }

    @Override // wf2
    public final CharacterStyle X(dg2 dg2Var) {
        wx1 wx1Var;
        int i;
        if (dg2Var.getMessageObject() == null || (i = (wx1Var = this.a).Fc) == 0 || i != dg2Var.getMessageObject().i1() || wx1Var.Gc != 1) {
            return null;
        }
        return wx1Var.Hc;
    }

    @Override // wf2
    public final void Y0(dg2 dg2Var, ArrayList arrayList, int i, int i2, int i3) {
        qh7 messageObject = dg2Var.getMessageObject();
        if (messageObject != null) {
            int a = oy8.a(messageObject);
            boolean a2 = pge.a(a, 7);
            wx1 wx1Var = this.a;
            if (a2) {
                b61.b0(wx1Var).Q(R.raw.e_hand_2, 36, oy8.b(a, messageObject)).j();
                return;
            }
            if (i < 0 && !arrayList.isEmpty()) {
                wx1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                dg2Var.X(true);
                return;
            }
            if (wx1Var.getParentActivity() != null) {
                if (wx1Var.G2 == null) {
                    int indexOfChild = wx1Var.q1.indexOfChild(wx1Var.Y);
                    if (indexOfChild == -1) {
                        return;
                    }
                    ss5 D4 = wx1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    wx1Var.G2 = D4;
                    D4.y0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<bg2> pollButtons = dg2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        bg2 bg2Var = pollButtons.get(i4);
                        float y = ((dg2Var.getY() + bg2Var.b) - cn.M(4.0f)) - wx1Var.X9;
                        wx1Var.J2 = cn.M(13.3f) + bg2Var.a;
                        int h = bs1.h(6.0f, bg2Var.b, i3);
                        wx1Var.K2 = h;
                        if (y > 0.0f) {
                            i2 = wx1Var.J2;
                            i3 = h;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        wx1Var.E0.C0(0, (int) f, null);
                        wx1Var.I2 = dg2Var;
                        return;
                    }
                }
                wx1Var.Cc(dg2Var, i, i2, i3);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wf2
    public final void Z1(dg2 dg2Var, float f, float f2) {
        qh7 messageObject = dg2Var.getMessageObject();
        int i = messageObject.D;
        wx1 wx1Var = this.a;
        if (i != 16) {
            wx1Var.e6(dg2Var, true, false, f, f2, messageObject.U3(), false, false);
            return;
        }
        TLRPC.MessageAction messageAction = messageObject.k.action;
        int i2 = 0;
        if (!(messageAction instanceof TLRPC.TL_messageActionConferenceCall)) {
            TLRPC.User user = wx1Var.f;
            if (user != null) {
                boolean V4 = messageObject.V4();
                TLRPC.UserFull userFull = wx1Var.y8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                t6d.m(user, V4, i2, wx1Var.getParentActivity(), wx1Var.getMessagesController().c2(wx1Var.f.id), wx1Var.getAccountInstance());
                return;
            }
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(Long.valueOf(wx1Var.a()));
        ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
        int size = arrayList.size();
        while (i2 < size) {
            TLRPC.Peer peer = arrayList.get(i2);
            i2++;
            hashSet.add(Long.valueOf(im3.n(peer)));
        }
        TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
        tL_inputGroupCallInviteMessage.msg_id = messageObject.i1();
        ef efVar = new ef(3, null, wx1Var.getParentActivity());
        TLMethod_phone_getGroupCall tLMethod_phone_getGroupCall = new TLMethod_phone_getGroupCall();
        tLMethod_phone_getGroupCall.call = tL_inputGroupCallInviteMessage;
        tLMethod_phone_getGroupCall.limit = wx1Var.getMessagesController().r4.L3.f();
        efVar.setOnCancelListener(new bw0(this, wx1Var.getConnectionsManager().sendRequest(tLMethod_phone_getGroupCall, new gq0((Object) this, (Object) efVar, (Object) hashSet, (Object) tL_inputGroupCallInviteMessage, (Object) messageObject, (byte) 5)), (byte) 2));
        efVar.r(600L);
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        wx1 wx1Var = this.a;
        ju1 ju1Var = wx1Var.e0;
        if (ju1Var != null) {
            CharSequence fieldText = ju1Var.getFieldText();
            if (fieldText != null) {
                spannableStringBuilder = new SpannableStringBuilder(fieldText);
                if (fieldText.charAt(fieldText.length() - 1) != ' ') {
                    spannableStringBuilder.append((CharSequence) " ");
                }
            } else {
                spannableStringBuilder = new SpannableStringBuilder();
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != ' ') {
                spannableStringBuilder.append(' ');
            }
            String K = fh2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                wx1Var.e0.setFieldText(spannableStringBuilder);
                cn.h3(new ow1(this, (byte) 6), 200L);
            }
        }
    }

    @Override // wf2
    public final boolean a0() {
        boolean z;
        wx1 wx1Var = this.a;
        if (wx1Var.j8()) {
            return false;
        }
        z = ((e) wx1Var).inPreviewMode;
        return !z;
    }

    @Override // wf2
    public final void a2() {
        this.a.V7();
    }

    @Override // wf2
    public final boolean b() {
        a aVar;
        a aVar2;
        boolean z;
        wx1 wx1Var = this.a;
        aVar = ((e) wx1Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) wx1Var).actionBar;
        if (aVar2.E() || wx1Var.j8()) {
            return false;
        }
        z = ((e) wx1Var).inPreviewMode;
        return !z;
    }

    @Override // wf2
    public final void b0(qh7 qh7Var) {
        if (qh7.X4(qh7Var.k)) {
            this.a.Mb(qh7Var, true);
        }
    }

    @Override // wf2
    public final void b1(dg2 dg2Var, float f, float f2) {
        ci9 ci9Var;
        di9 di9Var = this.a.Fa;
        if (di9Var == null || (ci9Var = (ci9) di9Var.a.get(di9.b(dg2Var))) == null) {
            return;
        }
        zh9[] zh9VarArr = ci9Var.x;
        RectF rectF = ci9Var.r;
        if (ci9Var.Q) {
            float f3 = (f - rectF.left) + ci9Var.Y;
            float f4 = (f2 - rectF.top) + ci9Var.Z;
            int b = (((float) (-cn.M(37.0f))) >= f4 || f4 >= rectF.height()) ? -1 : igf.b((int) Math.floor((f3 - (cn.M(9.0f) - (cn.M(11.0f) / 2.0f))) / cn.M(53.0f)), 0, zh9VarArr.length - 1);
            if (ci9Var.V != b) {
                ci9Var.a.performHapticFeedback(3, 1);
                ci9Var.V = b;
                int i = 0;
                while (i < zh9VarArr.length) {
                    zh9 zh9Var = zh9VarArr[i];
                    boolean z = b == i;
                    if (zh9Var.p != z) {
                        ValueAnimator valueAnimator = zh9Var.n;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        zh9Var.p = z;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(zh9Var.o, z ? 1.0f : 0.0f);
                        zh9Var.n = ofFloat;
                        ofFloat.setDuration(180L);
                        zh9Var.n.addUpdateListener(zh9Var);
                        zh9Var.n.setInterpolator(bi9.a);
                        zh9Var.n.start();
                    }
                    zh9 zh9Var2 = zh9VarArr[i];
                    boolean z2 = b == i || b == -1;
                    if (zh9Var2.m != z2) {
                        ValueAnimator valueAnimator2 = zh9Var2.k;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        zh9Var2.m = z2;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(zh9Var2.l, z2 ? 1.0f : 0.0f);
                        zh9Var2.k = ofFloat2;
                        ofFloat2.setDuration(180L);
                        zh9Var2.k.addUpdateListener(zh9Var2);
                        zh9Var2.k.setInterpolator(bi9.a);
                        zh9Var2.k.start();
                    }
                    i++;
                }
            }
        }
    }

    @Override // wf2
    public final void b2(dg2 dg2Var) {
        wx1 wx1Var = this.a;
        wx1Var.fb.k(dg2Var, wx1Var, true);
        wx1Var.E0.P0(false);
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        wx1 wx1Var = this.a;
        ju1 ju1Var = wx1Var.e0;
        if (ju1Var != null) {
            CharSequence fieldText = ju1Var.getFieldText();
            if (fieldText != null) {
                spannableStringBuilder = new SpannableStringBuilder(fieldText);
                if (fieldText.charAt(fieldText.length() - 1) != ' ') {
                    spannableStringBuilder.append((CharSequence) " ");
                }
            } else {
                spannableStringBuilder = new SpannableStringBuilder();
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != ' ') {
                spannableStringBuilder.append(' ');
            }
            String p = lvc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(pl4.q(lvc.k(user, false), " "));
                spannableString.setSpan(new fsc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            wx1Var.e0.setFieldText(spannableStringBuilder);
            cn.h3(new ow1(this, (byte) 7), 200L);
        }
    }

    @Override // wf2
    public final void c0(String str) {
        wx1 wx1Var = this.a;
        nu1 nu1Var = wx1Var.h1;
        if (nu1Var == null || nu1Var.getVisibility() != 0) {
            mu1 mu1Var = wx1Var.X;
            if ((mu1Var == null || mu1Var.getVisibility() != 0) && wx1Var.e0 != null && str != null && str.length() > 0) {
                wx1Var.e0.setFieldText("@" + str + " ");
                wx1Var.e0.u1();
            }
        }
    }

    @Override // wf2
    public final void c1(dg2 dg2Var) {
        yw8 yw8Var = this.a.Vd;
        if (yw8Var == null || yw8Var.n != dg2Var) {
            return;
        }
        yw8Var.x.getClass();
    }

    public final void d(dg2 dg2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        z6c z6cVar;
        TLRPC.User currentUser = dg2Var.getCurrentUser();
        wx1 wx1Var = this.a;
        wx1Var.getUserConfig().f();
        if (!cn.G1(wx1Var.getParentActivity()) || (chat = wx1Var.e) == null || currentUser == null || fh2.V(chat)) {
            return;
        }
        boolean z4 = true;
        boolean z5 = false;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                z = false;
                z5 = true;
            } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                z = channelParticipant.promoted_by == wx1Var.getUserConfig().e();
            } else {
                z = false;
                z4 = false;
            }
            str = channelParticipant.rank;
        } else {
            if (tLObject instanceof TLRPC.TL_chatChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant2 = ((TLRPC.TL_chatChannelParticipant) tLObject).channelParticipant;
                if (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) {
                    z2 = false;
                    z5 = true;
                } else if (channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) {
                    z2 = channelParticipant2.promoted_by == wx1Var.getUserConfig().e();
                } else {
                    z2 = false;
                    z4 = false;
                }
                str2 = channelParticipant2.rank;
                z3 = z2;
                boolean z6 = z4;
                boolean z7 = z5;
                Activity parentActivity = wx1Var.getParentActivity();
                i = ((e) wx1Var).currentAccount;
                long j = -wx1Var.e.id;
                z6cVar = ((e) wx1Var).resourceProvider;
                v2c.b(parentActivity, i, j, currentUser, str2, z6, z7, z3, z6cVar);
            }
            if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                if (fh2.T(wx1Var.e)) {
                    TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
                    wx1Var.getMessagesController();
                    tLMethod_channels_getParticipant.channel = cq7.k1(wx1Var.e);
                    tLMethod_channels_getParticipant.participant = wx1Var.getMessagesController().n1(currentUser.id);
                    wx1Var.getConnectionsManager().sendRequestTyped(tLMethod_channels_getParticipant, new oc((byte) 0), new cj2((Object) this, (Object) dg2Var, (byte) 8));
                    return;
                }
                return;
            }
            if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                z = false;
                z5 = true;
            } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                z = ((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == wx1Var.getUserConfig().e();
            } else {
                z = false;
                z4 = false;
            }
            str = ((TLRPC.ChatParticipant) tLObject).rank;
        }
        z3 = z;
        str2 = str;
        boolean z62 = z4;
        boolean z72 = z5;
        Activity parentActivity2 = wx1Var.getParentActivity();
        i = ((e) wx1Var).currentAccount;
        long j2 = -wx1Var.e.id;
        z6cVar = ((e) wx1Var).resourceProvider;
        v2c.b(parentActivity2, i, j2, currentUser, str2, z62, z72, z3, z6cVar);
    }

    @Override // wf2
    public final void d0(dg2 dg2Var, int i) {
        boolean z = dg2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        wx1 wx1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) dg2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (wx1Var.p6 != j) {
                wx1Var.presentFragment(wx1.oa(j));
            } else {
                wx1Var.t1.e(false, false);
            }
        }
        if (dg2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            wx1Var.presentFragment(ProfileActivity.m3(((TLRPC.TL_messageMediaGiveawayResults) dg2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override // wf2
    public final boolean d1() {
        wx1 wx1Var = this.a;
        return wx1Var.q1.getMeasuredWidth() > wx1Var.q1.getMeasuredHeight();
    }

    @Override // wf2
    public final void d2(dg2 dg2Var, boolean z, boolean z2) {
        e(dg2Var, z, true, z2);
    }

    public final void e(dg2 dg2Var, boolean z, boolean z2, boolean z3) {
        qh7 primaryMessageObject;
        int i;
        int i2;
        wt1 wt1Var;
        if (dg2Var == null || (primaryMessageObject = dg2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        wx1 wx1Var = this.a;
        tt1 tt1Var = wx1Var.E0;
        if (tt1Var != null && (wt1Var = wx1Var.G0) != null && wt1Var.y < 0) {
            for (int childCount = tt1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = wx1Var.E0.getChildAt(childCount);
                wx1Var.E0.getClass();
                i = RecyclerView.U(childAt);
                if (i >= 0 && lje.d(childAt)) {
                    i2 = wx1Var.o7(childAt);
                    break;
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && dg2Var.getCurrentMessagesGroup() == null) {
            wt1 wt1Var2 = wx1Var.G0;
            if (z3) {
                wx1Var.E0.getClass();
                wt1Var2.h1(RecyclerView.U(dg2Var), dg2Var.getTop() - ((int) wx1Var.X9), false);
            } else {
                wt1Var2.g1(i, i2);
            }
        }
        wx1Var.g1 = z2;
        wx1Var.od(primaryMessageObject, false);
        wx1Var.g1 = false;
    }

    @Override // wf2
    public final boolean e1(qh7 qh7Var) {
        ew1 ew1Var;
        wx1 wx1Var = this.a;
        if (wx1Var.Ob != 0 && qh7Var.i1() == wx1Var.Ob && qh7.E0(qh7Var.k) == wx1Var.p6 && wx1Var.k4 == 0) {
            return true;
        }
        return (qh7.E0(qh7Var.k) == 1271266957 || ((ew1Var = wx1Var.H0) != null && ew1Var.R)) && wx1Var.k4 != 7;
    }

    @Override // wf2
    public final boolean e2(int i) {
        boolean z;
        dx5 dx5Var;
        dx5 dx5Var2;
        if (i != 16 && i != R.id.acc_action_small_button && i != R.id.acc_action_msg_options) {
            return false;
        }
        wx1 wx1Var = this.a;
        z = ((e) wx1Var).inPreviewMode;
        if (!z || !wx1Var.ra) {
            return !b();
        }
        dx5Var = ((e) wx1Var).parentLayout;
        if (dx5Var != null) {
            dx5Var2 = ((e) wx1Var).parentLayout;
            ((ActionBarLayout) dx5Var2).p();
        }
        return true;
    }

    @Override // wf2
    public final boolean f() {
        return false;
    }

    @Override // wf2
    public final void f0(dg2 dg2Var) {
        qh7 messageObject = dg2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader == null || TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            return;
        }
        String N0 = uo6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
        if (TextUtils.isEmpty(N0)) {
            N0 = uo6.M0(2131746158, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
        qh7.d(spannableStringBuilder, false);
        lh7 currentMessagesGroup = dg2Var.getCurrentMessagesGroup();
        wx1 wx1Var = this.a;
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.e;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if ((((ih7) arrayList.get(i)).l & 1) != 0) {
                    qh7 qh7Var = (qh7) currentMessagesGroup.d.get(i);
                    if (qh7Var != messageObject) {
                        int childCount = wx1Var.E0.getChildCount();
                        for (int i2 = 0; i2 < childCount; i2++) {
                            View childAt = wx1Var.E0.getChildAt(i2);
                            if (childAt instanceof dg2) {
                                dg2 dg2Var2 = (dg2) childAt;
                                if (qh7Var.U(dg2Var2.getMessageObject())) {
                                    dg2Var = dg2Var2;
                                }
                            }
                        }
                        messageObject = qh7Var;
                    }
                } else {
                    i++;
                }
            }
        }
        wx1Var.xc(messageObject, spannableStringBuilder, 1);
        dg2Var.Z3(1, false, true);
    }

    @Override // wf2
    public final boolean f1(dg2 dg2Var, int i) {
        wx1 wx1Var = this.a;
        return wx1Var.Fc != 0 && dg2Var.getMessageObject() != null && wx1Var.Fc == dg2Var.getMessageObject().i1() && wx1Var.Gc == i;
    }

    @Override // wf2
    public final boolean f2(dg2 dg2Var, qh7 qh7Var) {
        long j;
        ViewGroup viewGroup;
        int i;
        pfa pfaVar;
        ss5 ss5Var;
        w22 w22Var;
        boolean z;
        long j2;
        w22 w22Var2;
        if (qh7Var.e5() || qh7Var.r4()) {
            qfa qfaVar = this.a.Ha;
            if (qfaVar == null || qfaVar.g0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!qh7Var.a4()) {
                            b61.b0(this.a).w(R.drawable.tooltip_sound, uo6.M0(2131742959, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.Ha = new qfa(this.a.getParentActivity());
                qfa qfaVar2 = this.a.Ha;
                fp1 Mb = !qh7Var.a4() ? this.a.Mb(qh7Var, true) : null;
                gj2 Lb = !qh7Var.a4() ? this.a.Lb(qh7Var) : null;
                Activity activity = qfaVar2.a;
                ofa ofaVar = qfaVar2.c;
                qfaVar2.c0 = Mb;
                qfaVar2.d0 = Lb;
                pfa pfaVar2 = qfaVar2.R;
                if (pfaVar2 != null) {
                    ofaVar.removeView(pfaVar2);
                    qfaVar2.R = null;
                }
                qfaVar2.S = dg2Var;
                qh7 messageObject = dg2Var.getMessageObject();
                qfaVar2.Q = messageObject;
                qfaVar2.W = messageObject != null && messageObject.s4();
                dg2 dg2Var2 = qfaVar2.S;
                qfaVar2.P = dg2Var2 != null ? dg2Var2.getResourcesProvider() : null;
                if (qfaVar2.S != null) {
                    qfaVar2.Y = 0.0f;
                    qfaVar2.Z = dg2Var.h;
                    if (dg2Var.getParent() instanceof View) {
                        View view = (View) dg2Var.getParent();
                        qfaVar2.Y = view.getY() + qfaVar2.Y;
                        qfaVar2.Z = view.getY() + qfaVar2.Z;
                    }
                    int width = qfaVar2.S.getWidth();
                    int height = qfaVar2.S.getHeight();
                    if (qfaVar2.W) {
                        height = Math.min(cn.M(360.0f), Math.min(width, cn.q.y));
                    }
                    qfaVar2.O = height - qfaVar2.S.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / cn.p);
                    j = 0;
                    int i2 = height;
                    viewGroup = ofaVar;
                    pfa pfaVar3 = new pfa(qfaVar2, qfaVar2.getContext(), yuc.w0, qfaVar2.S.getResourcesProvider(), width, i2);
                    qfaVar2.R = pfaVar3;
                    qfaVar2.S.t0(pfaVar3);
                    qfaVar2.R.s0(qfaVar2.S);
                    qfaVar2.R.setDelegate(new twf((byte) 26));
                    pfa pfaVar4 = qfaVar2.R;
                    qh7 qh7Var2 = qfaVar2.Q;
                    lh7 currentMessagesGroup = qfaVar2.S.getCurrentMessagesGroup();
                    dg2 dg2Var3 = qfaVar2.S;
                    pfaVar4.M3(qh7Var2, currentMessagesGroup, dg2Var3.I, dg2Var3.H, false, false);
                    if (!qfaVar2.W) {
                        i70 i70Var = new i70();
                        qfaVar2.a0 = i70Var;
                        pfa pfaVar5 = qfaVar2.R;
                        i70Var.i = pfaVar5;
                        pfaVar5.gd = i70Var;
                        if (pfaVar5.getSeekBarWaveform() != null) {
                            gga seekBarWaveform = qfaVar2.R.getSeekBarWaveform();
                            seekBarWaveform.L = qfaVar2.s;
                            dg2 dg2Var4 = seekBarWaveform.n;
                            if (dg2Var4 != null) {
                                dg2Var4.invalidate();
                            }
                        }
                    }
                    qfaVar2.L = false;
                    viewGroup.addView(qfaVar2.R, new FrameLayout.LayoutParams(qfaVar2.S.getWidth(), i2, 17));
                    i = ceil;
                } else {
                    j = 0;
                    viewGroup = ofaVar;
                    i = 360;
                }
                TextureView textureView = qfaVar2.T;
                if (textureView != null) {
                    viewGroup.removeView(textureView);
                    qfaVar2.T = null;
                }
                if (qfaVar2.W) {
                    qfaVar2.U = false;
                    TextureView textureView2 = new TextureView(activity);
                    qfaVar2.T = textureView2;
                    viewGroup.addView(textureView2, 0, eff.c(i, i));
                }
                a1d a1dVar = MediaController.x().m0;
                if (a1dVar != null) {
                    a1dVar.f0();
                }
                a1d a1dVar2 = qfaVar2.x;
                if (a1dVar2 != null) {
                    a1dVar2.f0();
                    qfaVar2.x.l0();
                    qfaVar2.x = null;
                }
                dg2 dg2Var5 = qfaVar2.S;
                if (dg2Var5 != null && dg2Var5.getMessageObject() != null) {
                    mk4.I(qfaVar2.S.getMessageObject().K1);
                    File L = mk4.L(qfaVar2.S.getMessageObject().I0());
                    if (L != null && !L.exists()) {
                        L = new File(L.getPath() + ".enc");
                    }
                    if (L == null || !L.exists()) {
                        mk4.I(qfaVar2.S.getMessageObject().K1);
                        L = mk4.P(qfaVar2.S.getMessageObject().k, false, true);
                        if (L != null && !L.exists()) {
                            L = new File(L.getPath() + ".enc");
                        }
                    }
                    if ((L == null || !L.exists()) && qfaVar2.S.getMessageObject().k.attachPath != null) {
                        L = new File(qfaVar2.S.getMessageObject().k.attachPath);
                    }
                    if (L != null && L.exists()) {
                        qfaVar2.x = new a1d();
                        k4a h = qfaVar2.W ? k4a.h(qfaVar2.S.getMessageObject(), L) : null;
                        qfaVar2.X = h;
                        if (h != null) {
                            qfaVar2.x.A0(Collections.singletonList(h));
                        }
                        a1d a1dVar3 = qfaVar2.x;
                        a1dVar3.N = new dv8(qfaVar2, (byte) 15);
                        if (qfaVar2.a0 != null) {
                            a1dVar3.O = new ef9(qfaVar2, (byte) 11);
                        }
                        if (qfaVar2.W) {
                            a1dVar3.z0(qfaVar2.T);
                        }
                        qfaVar2.x.i0(Uri.fromFile(L), "other");
                        qfaVar2.x.g0();
                        wz3 wz3Var = qfaVar2.I;
                        if (wz3Var != null) {
                            wz3Var.s = qfaVar2.x;
                            wz3Var.a();
                        }
                    }
                    wx1 wx1Var = this.a;
                    wx1Var.showDialog(wx1Var.Ha);
                    return false;
                }
                ss5 ss5Var2 = qfaVar2.y;
                if (ss5Var2 != null) {
                    viewGroup.removeView(ss5Var2);
                    qfaVar2.y = null;
                }
                qh7 qh7Var3 = qfaVar2.Q;
                boolean z2 = qh7Var3 != null && qh7Var3.a4();
                qh7 qh7Var4 = qfaVar2.Q;
                if (qh7Var4 != null && qh7.E0(qh7Var4.k) != yuc.h(qfaVar2.Q.K1).e()) {
                    ss5 ss5Var3 = new ss5(activity, 3);
                    qfaVar2.y = ss5Var3;
                    ss5Var3.r(true);
                    if (z2) {
                        long E0 = qh7.E0(qfaVar2.Q.k);
                        qh7 qh7Var5 = qfaVar2.Q;
                        String str = "";
                        if (E0 > j) {
                            TLRPC.User b2 = cq7.w1(qh7Var5.K1).b2(Long.valueOf(E0));
                            if (b2 != null) {
                                str = lvc.k(b2, true);
                            }
                        } else {
                            TLRPC.Chat O0 = cq7.w1(qh7Var5.K1).O0(Long.valueOf(-E0));
                            if (O0 != null) {
                                str = O0.title;
                            }
                        }
                        qfaVar2.y.v(cn.W2(uo6.a0(null, null, qfaVar2.W ? 2131743039 : 2131742960, str)));
                    } else {
                        qfaVar2.y.v(cn.W2(uo6.M0(qfaVar2.W ? 2131743040 : 2131742961, null)));
                    }
                    qfaVar2.y.s(12.0f);
                    qfaVar2.y.setPadding(cn.M((z2 || qfaVar2.S.I) ? 0.0f : 6.0f), 0, 0, 0);
                    boolean z3 = qfaVar2.W;
                    ss5 ss5Var4 = qfaVar2.y;
                    if (z3) {
                        ss5Var4.q(0.5f, 0.0f);
                        ss5Var = qfaVar2.y;
                        ss5Var.O = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        ss5Var4.q(0.0f, cn.M(34.0f));
                        ss5Var = qfaVar2.y;
                        ss5Var.O = Layout.Alignment.ALIGN_NORMAL;
                    }
                    ss5Var.x(14.0f);
                    ss5 ss5Var5 = qfaVar2.y;
                    ss5Var5.h = ss5.a(ss5Var5.getText(), qfaVar2.y.getTextPaint());
                    boolean z4 = qfaVar2.W;
                    ss5 ss5Var6 = qfaVar2.y;
                    dg2 dg2Var6 = qfaVar2.S;
                    if (z4) {
                        viewGroup.addView(ss5Var6, eff.d((int) ((dg2Var6.getWidth() / cn.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((qfaVar2.S.getHeight() + qfaVar2.O) / cn.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        viewGroup.addView(ss5Var6, eff.d((int) ((dg2Var6.getWidth() / cn.p) * 0.6f), 150.0f, 17, ((((qfaVar2.S.getWidth() * (-0.39999998f)) / 2.0f) + qfaVar2.S.getBoundsLeft()) / cn.p) + 1.0f, ((-75.0f) - ((qfaVar2.S.getHeight() / cn.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    qfaVar2.y.y();
                }
                TextView textView = qfaVar2.H;
                if (textView != null) {
                    viewGroup.removeView(textView);
                    qfaVar2.H = null;
                }
                TextView textView2 = new TextView(activity);
                qfaVar2.H = textView2;
                textView2.setTextColor(-1);
                qfaVar2.H.setTypeface(cn.o());
                boolean o = d7c.I.o();
                TextView textView3 = qfaVar2.H;
                if (o) {
                    textView3.setBackground(d7c.h0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(d7c.h0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                qfaVar2.H.setPadding(cn.M(12.0f), cn.M(6.0f), cn.M(12.0f), cn.M(6.0f));
                slf.a(qfaVar2.H);
                qfaVar2.H.setText(uo6.M0(z2 ? 2131742965 : 2131742962, null));
                qfaVar2.H.setOnClickListener(new lfa(qfaVar2, (byte) 1));
                viewGroup.addView(qfaVar2.H, eff.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (pfaVar = qfaVar2.R) != null && pfaVar.getMessageObject() != null && qfaVar2.R.getMessageObject().k != null) {
                    qfaVar2.R.getMessageObject().k.media_unread = false;
                    qfaVar2.R.invalidate();
                }
                wx1 wx1Var2 = this.a;
                wx1Var2.showDialog(wx1Var2.Ha);
                return false;
            }
        } else {
            if (qh7.d5(qh7Var.k) || qh7Var.s4()) {
                if (dg2Var.Q2()) {
                    float voiceHeaderTop = dg2Var.getVoiceHeaderTop() + dg2Var.getY();
                    wx1 wx1Var3 = this.a;
                    if (voiceHeaderTop >= wx1Var3.X9) {
                        wx1Var3.fa = qh7Var.i1();
                        this.a.ga = SystemClock.elapsedRealtime() + 1000;
                    }
                }
                boolean Q = MediaController.x().Q(qh7Var);
                if (!Q) {
                    this.a.fa = 0;
                }
                MediaController.x().q0(Q ? this.a.p6(qh7Var, false) : null, false);
                if (Q && (w22Var = this.a.g4) != null) {
                    w22Var.a(qh7Var, "open_media", si4.f(qh7Var), null, true);
                }
                return Q;
            }
            if (qh7Var.U3()) {
                MediaController x = MediaController.x();
                ArrayList G = this.a.H0.G();
                wx1 wx1Var4 = this.a;
                long j3 = wx1Var4.h7;
                boolean z5 = !wx1Var4.H0.R;
                if (wx1Var4.B4) {
                    long c = wx1Var4.c();
                    z = z5;
                    j2 = c;
                } else {
                    z = z5;
                    j2 = 0;
                }
                boolean m0 = x.m0(G, qh7Var, j3, z, null, j2);
                if (m0 && (w22Var2 = this.a.g4) != null) {
                    w22Var2.a(qh7Var, "open_media", si4.f(qh7Var), null, true);
                }
                return m0;
            }
        }
        return false;
    }

    public final boolean g() {
        wx1 wx1Var = this.a;
        if (lvc.D(wx1Var.f)) {
            return true;
        }
        TLRPC.Chat chat = wx1Var.e;
        if (chat != null) {
            return !fh2.T(chat) || wx1Var.e.megagroup;
        }
        return false;
    }

    @Override // wf2
    public final void g1(dg2 dg2Var, boolean z) {
        e(dg2Var, z, false, false);
    }

    @Override // wf2
    public final void g2() {
        wx1 wx1Var = this.a;
        if (!wx1Var.getUserConfig().p()) {
            b61.b0(wx1Var).Q(R.raw.star_premium_2, 36, cn.R2(uo6.H(',', "UnlockSimilarChannelsPremium", wx1Var.getMessagesController().r4.g2.f()), -1, 0, new ow1(this, (byte) 4), null)).j();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", wx1Var.p6);
        bundle.putInt("start_from", 10);
        wx1Var.presentFragment(new qz6(bundle, wx1Var.t1.getSharedMediaPreloader()));
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(dg2 dg2Var, TLRPC.Chat chat, int i, boolean z) {
        int i2;
        bt1 bt1Var;
        bt1 bt1Var2;
        vi4 vi4Var;
        wx1 wx1Var = this.a;
        TLRPC.Chat chat2 = wx1Var.e;
        if (chat2 != null) {
            long j = chat.id;
            long j2 = chat2.id;
            if (j == j2) {
                ot1 ot1Var = wx1Var.t1;
                if (ot1Var != null && i == 0) {
                    ot1Var.e(false, false);
                    return;
                } else {
                    if (dg2Var.getMessageObject() != null) {
                        wx1Var.l(i, dg2Var.getMessageObject().i1(), true, 0, false, 0);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            if (j == j2 && !wx1Var.r8()) {
                return;
            }
        } else {
            i2 = i;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        if (i2 != 0) {
            bundle.putInt("message_id", i2);
        }
        w22 w22Var = wx1Var.g4;
        if (w22Var != null) {
            qh7 messageObject = dg2Var.getMessageObject();
            TLRPC.MessageFwdHeader messageFwdHeader = (messageObject == null || messageObject.i1() <= 0) ? null : messageObject.k.fwd_from;
            if (messageFwdHeader != null) {
                TLRPC.Peer peer = messageFwdHeader.from_id;
                if ((peer instanceof TLRPC.TL_peerChannel) && peer.channel_id == chat.id) {
                    int currentAccount = w22Var.r.getCurrentAccount();
                    String str = w22Var.y;
                    long E0 = qh7.E0(messageObject.k);
                    int i1 = messageObject.i1();
                    long j3 = chat.id;
                    int i3 = messageFwdHeader.channel_post;
                    int g = si4.g(currentAccount);
                    long nextLong = Utilities.b.nextLong();
                    if (str.equals("saved")) {
                        vi4Var = null;
                    } else {
                        vi4Var = new vi4(-j3, 0L, i3, "open_channel", null, str, null, g, nextLong);
                        vi4Var.k = E0;
                        vi4Var.l = i1;
                    }
                    if (vi4Var != null) {
                        yi4 yi4Var = si4.h;
                        cf cfVar = new cf(currentAccount, (Object) vi4Var, (byte) 25);
                        yi4Var.b = bundle;
                        yi4Var.c = cfVar;
                    }
                }
            }
        }
        if (z) {
            j31 j31Var = wx1Var.Jc;
            if (j31Var != null) {
                j31Var.a(true);
                wx1Var.Jc = null;
            }
            if (dg2Var != null && dg2Var.getMessageObject() != null) {
                bt1Var2 = new bt1(wx1Var, dg2Var.getMessageObject().i1(), dg2Var, (byte) 0);
                wx1Var.Jc = bt1Var2;
                if (wx1Var.getMessagesController().C(bundle, wx1Var, dg2Var.getMessageObject(), bt1Var2)) {
                    return;
                }
                wx1 wx1Var2 = new wx1(bundle);
                if (bt1Var2 == null || i2 == 0) {
                    wx1Var.presentFragment(wx1Var2);
                    return;
                }
                bt1 bt1Var3 = bt1Var2;
                cn.h3(new pk7((Object) this, (Object) bt1Var3, (Object) chat, i2, (Object) wx1Var2, (byte) 9), 5000L);
                bt1Var3.d();
                return;
            }
            bt1Var = null;
            wx1Var.Jc = null;
        } else {
            bt1Var = null;
        }
        bt1Var2 = bt1Var;
        if (wx1Var.getMessagesController().C(bundle, wx1Var, dg2Var.getMessageObject(), bt1Var2)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    @Override // wf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h0(dg2 dg2Var, boolean z) {
        qh7 messageObject;
        lh7 currentMessagesGroup = dg2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (qh7) arrayList.get(0);
                if (messageObject != null) {
                    wx1 wx1Var = this.a;
                    boolean z2 = !wx1Var.yd && messageObject.i1() == wx1Var.xd;
                    if (!z) {
                        return z2;
                    }
                    if (z2 && System.currentTimeMillis() - wx1Var.zd > 1000) {
                        return true;
                    }
                }
                return false;
            }
        }
        messageObject = dg2Var.getMessageObject();
        if (messageObject != null) {
        }
        return false;
    }

    @Override // wf2
    public final g5c h2() {
        return this.a.C9;
    }

    public final void i(dg2 dg2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, dg2Var.getMessageObject(), null)) {
                eVar.presentFragment(new wx1(bundle));
            }
        }
    }

    @Override // wf2
    public final void i0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        wx1 wx1Var = this.a;
        if (wx1Var.i8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) i0c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) i0c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
        if (wx1Var.getParentActivity() != null) {
            if (wx1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                if (tL_inlineButtonTypeCopy == null) {
                    if (tL_inlineButtonTypeUrl != null) {
                        wx1Var.wa(null, tL_inlineButtonTypeUrl.url, true, dg2Var, dg2Var.getMessageObject());
                        try {
                            dg2Var.performHapticFeedback(0, 1);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                String str = tL_inlineButtonTypeCopy.copy_text;
                h01 h01Var = new h01(1, (z6c) wx1Var.Ma, (Context) wx1Var.getParentActivity(), false);
                h01Var.E();
                h01Var.R = str;
                h01Var.S = false;
                h01Var.T = true;
                CharSequence[] charSequenceArr = {uo6.M0(2131751690, null)};
                jj jjVar = new jj((Object) wx1Var, (Object) str, (byte) 3);
                h01Var.O = charSequenceArr;
                h01Var.N = jjVar;
                wx1Var.showDialog(h01Var);
            }
        }
    }

    @Override // wf2
    public final void i1(nh7 nh7Var) {
        StaticLayout staticLayout = nh7Var.e;
        if (staticLayout == null || staticLayout.getText() == null) {
            return;
        }
        String charSequence = nh7Var.e.getText().toString();
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new xo2(nh7Var.O, charSequence, false), 0, spannableString.length(), 33);
        cn.g(spannableString);
        b61.b0(this.a).i(uo6.M0(2131751945, null)).j();
    }

    @Override // wf2
    public final void i2(dg2 dg2Var) {
        this.a.Ta(dg2Var);
    }

    @Override // wf2
    public final void j() {
        org.telegram.messenger.a.t();
        boolean z = e41.a;
        org.telegram.messenger.a.q();
        k31.u(this.a.getParentActivity(), e41.g);
    }

    @Override // wf2
    public final void k(dg2 dg2Var) {
        wx1 wx1Var = this.a;
        wx1Var.getNotificationCenter().k(v28.t3, Long.valueOf(wx1Var.p6), dg2Var);
    }

    @Override // wf2
    public final void k0(dg2 dg2Var, int i, int i2) {
        qh7 messageObject;
        TLRPC.TL_factCheck V0;
        String str;
        wx1 wx1Var = this.a;
        ss5 ss5Var = wx1Var.T1;
        if (ss5Var != null) {
            ss5Var.f(true);
        }
        if (wx1Var.getParentActivity() == null || (messageObject = dg2Var.getMessageObject()) == null || (V0 = messageObject.V0()) == null || V0.country == null) {
            return;
        }
        try {
            str = new Locale("", V0.country).getDisplayCountry(uo6.D0().y);
        } catch (Exception e) {
            rk4.g(e, true);
            str = V0.country;
        }
        ss5 ss5Var2 = new ss5(wx1Var.getParentActivity(), 3);
        ss5Var2.r(true);
        ss5Var2.O = Layout.Alignment.ALIGN_NORMAL;
        ss5Var2.d = -1L;
        ss5Var2.a0 = true;
        ss5Var2.e = true;
        ss5Var2.s(12.0f);
        wx1Var.T1 = ss5Var2;
        ss5Var2.u0 = new bl1(this, ss5Var2, (byte) 23);
        ss5Var2.v(cn.W2(uo6.a0(null, null, 2131750771, str)));
        wx1Var.T1.l(wx1Var.P, null);
        wx1Var.q1.addView(wx1Var.T1, eff.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
        wx1Var.q1.post(new ys1((Object) this, (Object) dg2Var, i2, i, (byte) 2));
    }

    public final void l(TLRPC.Chat chat) {
        if (chat != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wf2
    public final boolean l0(dg2 dg2Var, TLRPC.Chat chat) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        se0 se0Var;
        int i6;
        int i7;
        nu1 nu1Var;
        mu1 mu1Var;
        if (!g()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(fh2.K(chat, false));
        wx1 wx1Var = this.a;
        byte b = 1;
        int i8 = (isEmpty || wx1Var.e == null || ((nu1Var = wx1Var.h1) != null && nu1Var.getVisibility() == 0) || ((mu1Var = wx1Var.X) != null && mu1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat2 = wx1Var.e;
        int i9 = (chat2 == null || !(wx1Var.w4 == 0 || wx1Var.B4) || (fh2.T(chat2) && !wx1Var.e.megagroup)) ? 0 : 1;
        TLRPC.Chat chat3 = wx1Var.e;
        int i10 = (chat3 == null || chat3.id != chat.id || wx1Var.r8()) ? 1 : 0;
        ye0[] ye0VarArr = new ye0[i10 + 1 + i8 + i9];
        ye0VarArr[0] = ye0.d;
        if (i10 != 0) {
            ye0VarArr[1] = chat.broadcast ? ye0.e : ye0.f;
            i = 2;
        } else {
            i = 1;
        }
        if (i8 != 0) {
            ye0VarArr[i] = ye0.n;
            i++;
        }
        if (i9 != 0) {
            ye0VarArr[i] = ye0.r;
        }
        TLRPC.ChatFull P0 = wx1Var.getMessagesController().P0(chat.id);
        if (P0 != null) {
            se0Var = se0.a(chat, P0, ye0VarArr);
            i4 = i8;
            i5 = i9;
            i3 = i10;
            str = null;
        } else {
            i2 = ((e) wx1Var).classGuid;
            tz5 m = tz5.m(yuc.w0, 0, chat);
            tz5 m2 = tz5.m(yuc.w0, 1, chat);
            String str2 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            i3 = i10;
            i4 = i8;
            i5 = i9;
            str = null;
            se0Var = new se0(m, m2, null, str2, null, null, chatPhoto != null ? chatPhoto.strippedBitmap : null, chat, ye0VarArr, new re0(i2, v28.V, chat));
        }
        if (tq4.h(se0Var)) {
            tq4.q().G((ViewGroup) wx1Var.fragmentView, wx1Var.Ma, se0Var, new eg((Object) this, (Object) chat, (Object) dg2Var, (byte) 16));
            return true;
        }
        d76 K = d76.K(wx1Var, dg2Var);
        K.b(R.drawable.msg_openprofile, uo6.M0(2131747351, str), new rw1(this, chat, b), false);
        if (chat.broadcast) {
            i6 = R.drawable.msg_channel;
            i7 = 2131747376;
        } else {
            i6 = R.drawable.msg_discussion;
            i7 = 2131747364;
        }
        K.l(i6, uo6.M0(i7, str), new hr1(this, dg2Var, chat, (byte) 5), i3);
        K.l(R.drawable.msg_mention, uo6.M0(2131748248, str), new rw1(this, chat, (byte) 2), i4);
        K.l(R.drawable.msg_search, uo6.M0(2131753712, str), new rw1(this, chat, (byte) 3), i5);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -cn.M(48.0f));
        K.c0();
        return true;
    }

    public final void m(TLRPC.User user, boolean z) {
        int i;
        int i2;
        int i3;
        if (user != null) {
            long j = user.id;
            if (j != 489000) {
                TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                int i4 = 0;
                if (userProfilePhoto == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                    z = false;
                }
                wx1 wx1Var = this.a;
                TLRPC.User user2 = wx1Var.f;
                if (user2 != null && user2.id == j && wx1Var.k4 == 0 && wx1Var.t1 != null) {
                    i3 = ((e) wx1Var).currentAccount;
                    if (mu0.m0(i3, user.id) != null) {
                        wx1Var.t1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) wx1Var).currentAccount;
                    mu0 m0 = mu0.m0(i, user.id);
                    if (m0 != null) {
                        wx1Var.presentFragment(m0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = wx1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.V3(i4);
                Activity parentActivity = wx1Var.getParentActivity();
                i2 = ((e) wx1Var).classGuid;
                cn.k3(parentActivity, i2);
                wx1Var.presentFragment(profileActivity);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x066a, code lost:
    
        if (r0.exists() == false) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x072d, code lost:
    
        if (r2.startsWith("text/x-web-markdown") == false) goto L203;
     */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0772 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    @Override // wf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m0(dg2 dg2Var, float f, float f2, boolean z) {
        w22 w22Var;
        int i;
        qh7 qh7Var;
        boolean z2;
        qh7 qh7Var2;
        long j;
        long j2;
        long j3;
        File file;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        int i2;
        qh7 messageObject = dg2Var.getMessageObject();
        int i3 = messageObject.D;
        TLRPC.Message message2 = messageObject.k;
        int i4 = 2;
        if (i3 == 23) {
            TLRPC.MessageMedia messageMedia2 = message2.media;
            TL_stories.StoryItem storyItem = messageMedia2.storyItem;
            if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                return;
            }
            storyItem.dialogId = im3.n(messageMedia2.peer);
            storyItem.messageId = messageObject.i1();
            storyItem.messageType = 2;
            lpb.b(storyItem, this.a.f);
            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), messageObject.k.media.storyItem, cpb.a(this.a.E0));
            return;
        }
        byte b = 1;
        if (qh7.X4(message2)) {
            i2 = ((e) this.a).currentAccount;
            if (gx3.q(i2).b(messageObject.k) == 1) {
                messageObject.P = true;
            }
        } else {
            messageObject.P = true;
        }
        if (messageObject.y4()) {
            this.a.e6(dg2Var, false, false, f, f2, true, false, false);
            return;
        }
        if (messageObject.z4()) {
            return;
        }
        byte b2 = 0;
        if (z && (message = messageObject.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && !TextUtils.isEmpty(webPage.url)) {
            String str = messageObject.k.media.webpage.url;
            cn.L0(str, false);
            if (this.a.Ba(str, dg2Var, null, messageObject.i1(), 2)) {
                return;
            }
            j31 j31Var = this.a.Jc;
            if (j31Var != null) {
                j31Var.a(true);
            }
            this.a.Jc = dg2Var.getMessageObject() != null ? new zw1(this, dg2Var, b2) : null;
            k31.t(this.a.getParentActivity(), Uri.parse(str), true, false, false, this.a.Jc, null, false, true, false, false);
            return;
        }
        byte b3 = 12;
        if (messageObject.f3()) {
            pw1 pw1Var = new pw1(this, messageObject, b2);
            TLRPC.MessageMedia r1 = qh7.r1(messageObject.k);
            TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) (TLRPC.TL_messageMediaDice.class.isInstance(r1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaDice.class.cast(r1) : null);
            if (tL_messageMediaDice == null || !TextUtils.equals("🎲", tL_messageMediaDice.emoticon)) {
                pw1Var.run();
                return;
            }
            cq7 messagesController = this.a.getMessagesController();
            se seVar = new se(this, messageObject, pw1Var, b3);
            TLRPC.EmojiGameInfo emojiGameInfo = messagesController.u5;
            if (emojiGameInfo != null) {
                seVar.a(Boolean.valueOf(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo));
                return;
            }
            ArrayList arrayList = messagesController.t5;
            if (arrayList != null) {
                arrayList.add(seVar);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            messagesController.t5 = arrayList2;
            arrayList2.add(seVar);
            messagesController.getConnectionsManager().sendRequestTyped(new TLMethod_messages_getEmojiGameInfo(), new oc((byte) 0), new il7(messagesController, (byte) 5));
            return;
        }
        if ((messageObject.Q2() && (!messageObject.P2() || (this.a.fb.e.containsKey(w24.p(qh7.V(messageObject.I0()))) && this.a.f != null))) || messageObject.h4()) {
            this.a.qb(dg2Var);
            wx1 wx1Var = this.a;
            wx1Var.fb.k(dg2Var, wx1Var, true);
            this.a.E0.P0(false);
            return;
        }
        byte b4 = 6;
        if (messageObject.A5()) {
            fp1 Mb = this.a.Mb(messageObject, false);
            gj2 Lb = this.a.Lb(messageObject);
            dg2Var.invalidate();
            final SecretMediaViewer d = SecretMediaViewer.d();
            final Activity parentActivity = this.a.getParentActivity();
            int i5 = yuc.w0;
            d.a = i5;
            ImageReceiver imageReceiver = d.h;
            imageReceiver.d = i5;
            if (d.b != parentActivity) {
                d.b = parentActivity;
                d.i1 = new hca(parentActivity, null);
                ff6 ff6Var = new ff6((byte) 19, parentActivity, d);
                d.d = ff6Var;
                ff6Var.setBackgroundDrawable(d.n0);
                d.d.setFocusable(true);
                d.d.setFocusableInTouchMode(true);
                d.d.setClipChildren(false);
                d.d.setClipToPadding(false);
                d.e = new xfa(d, parentActivity);
                View view = new View(parentActivity);
                d.f = view;
                view.setBackgroundColor(2130706432);
                d.e.addView(d.f, eff.e(-1, -2, 80));
                d.e.setFocusable(false);
                d.d.addView(d.e);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d.e.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.gravity = 51;
                d.e.setLayoutParams(layoutParams);
                d.e.setFitsSystemWindows(true);
                d.e.setOnApplyWindowInsetsListener(new yy0(d, (byte) 2));
                d.e.setSystemUiVisibility(1792);
                GestureDetector gestureDetector = new GestureDetector(d.e.getContext(), d);
                d.N0 = gestureDetector;
                gestureDetector.setOnDoubleTapListener(d);
                p40 p40Var = new p40(b4, parentActivity, d);
                d.J = p40Var;
                p40Var.setTitleColor(-1);
                d.J.setSubtitleColor(-1);
                d.J.setBackgroundColor(2130706432);
                d.J.setOccupyStatusBar(true);
                d.J.L(1090519039, false);
                d.J.M(-1, false);
                d.J.setBackButtonImage(R.drawable.ic_ab_back);
                d.J.setTitleRightMargin(cn.M(70.0f));
                d.e.addView(d.J, eff.c(-2.0f, -1));
                d.J.setActionBarMenuOnItemClick(new y39(d, (byte) 12));
                ss5 ss5Var = new ss5(parentActivity, 1);
                d.r = ss5Var;
                ss5Var.p(1.0f, -26.0f);
                d.r.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
                d.e.addView(d.r, eff.d(-1, 80.0f, 53, 0.0f, 48.0f, 0.0f, 0.0f));
                ifa ifaVar = new ifa(d, parentActivity);
                d.n = ifaVar;
                d.e.addView(ifaVar, eff.d(v28.D1, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
                ap8 ap8Var = new ap8(d, (byte) 16);
                d.W = new jfa(d, parentActivity);
                View view2 = new View(parentActivity);
                d.V = view2;
                view2.setBackgroundColor(2130706432);
                d.W.addView(d.V, eff.e(-1, -1, v28.D1));
                q4b q4bVar = new q4b(d.e.getContext());
                d.U = q4bVar;
                q4bVar.setTextColor(-1);
                d.U.setGravity(53);
                d.U.setTextSize(14);
                d.U.setImportantForAccessibility(2);
                d.W.addView(d.U, eff.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
                a79 a79Var = new a79((byte) 4, parentActivity, d);
                d.T = a79Var;
                i1d i1dVar = new i1d(a79Var);
                d.S = i1dVar;
                i1dVar.z = cn.M(2.0f);
                i1d i1dVar2 = d.S;
                i1dVar2.k = 872415231;
                i1dVar2.l = 872415231;
                i1dVar2.m = -1;
                i1dVar2.n = -1;
                i1dVar2.A = 1509949439;
                i1dVar2.j = ap8Var;
                d.W.addView(d.T);
                d.e.addView(d.W, eff.e(-1, 48, 80));
                hr8 hr8Var = new hr8(null, new ab3(), (byte) 1);
                d.a0 = hr8Var;
                hr8Var.j0 = true;
                hr8Var.h0 = false;
                us8 us8Var = new us8(d.e.getContext());
                d.b0 = us8Var;
                us8Var.setFactory(new ViewSwitcher.ViewFactory() { // from class: efa
                    @Override // android.widget.ViewSwitcher.ViewFactory
                    public final View makeView() {
                        SecretMediaViewer secretMediaViewer = SecretMediaViewer.this;
                        return new ts8(parentActivity, secretMediaViewer.c0, secretMediaViewer.a0, new ns0(secretMediaViewer, (byte) 3), new dfa());
                    }
                });
                d.b0.setVisibility(4);
                if (!d.y1) {
                    d.y1 = true;
                    d.b0.setLayerType(2, null);
                    d.b0.getCurrentView().setLayerType(2, null);
                    d.b0.getNextView().setLayerType(2, null);
                }
                ImageView imageView = new ImageView(parentActivity);
                d.X = imageView;
                imageView.setBackground(d7c.I(cn.M(64.0f), 1711276032));
                mv8 mv8Var = new mv8(28);
                d.Y = mv8Var;
                mv8Var.setCallback(d.X);
                d.X.setImageDrawable(d.Y);
                d.X.setScaleType(ImageView.ScaleType.CENTER);
                d.X.setScaleX(0.6f);
                d.X.setScaleY(0.6f);
                d.X.setAlpha(0.0f);
                d.X.setPivotX(cn.M(32.0f));
                d.X.setPivotY(cn.M(32.0f));
                d.e.addView(d.X, eff.e(64, 64, 17));
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
                d.c = layoutParams2;
                layoutParams2.height = -1;
                layoutParams2.format = -3;
                layoutParams2.width = -1;
                layoutParams2.gravity = 48;
                layoutParams2.type = 99;
                layoutParams2.flags = -2147409656;
                cn.j2();
                imageReceiver.o0(d.e);
                imageReceiver.Y0 = true;
                q5c m = d.a0.m(d.d.getContext());
                cn.F2(m);
                d.e.addView(m);
                d.a0.Q(d.e);
                d.a0.i0 = true;
            }
            SecretMediaViewer.d().h(messageObject, this.a.ob, Mb, Lb);
            return;
        }
        if (qh7.R2(messageObject.I0()) && qh7.m1(messageObject.I0()) != null) {
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(qh7.m1(messageObject.I0()));
            wx1 wx1Var2 = this.a;
            m54 m54Var = new m54(wx1Var2, wx1Var2.getParentActivity(), this.a.Ma, arrayList3);
            boolean d8 = this.a.d8();
            m54Var.j0 = d8;
            m54Var.h = d8;
            this.a.showDialog(m54Var);
            return;
        }
        if (qh7.n1(messageObject.k) != null) {
            jnb jnbVar = new jnb(this.a.getParentActivity(), this.a, qh7.n1(messageObject.k), null, (this.a.h1.getVisibility() == 0 || !((chat = this.a.e) == null || fh2.t(chat))) ? null : this.a.e0, this.a.Ma);
            boolean d82 = this.a.d8();
            jnbVar.j0 = d82;
            jnbVar.h = d82;
            this.a.showDialog(jnbVar);
            return;
        }
        if (qh7.X4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.m5()) || qh7.F3(messageObject.k))) {
            if (messageObject.C4()) {
                if (qh7.F3(messageObject.k) || qh7.d4(messageObject.k)) {
                    this.a.ga(messageObject, true, false);
                    if (messageObject.T0 != null) {
                        j31 j31Var2 = this.a.Jc;
                        if (j31Var2 != null) {
                            j31Var2.a(true);
                        }
                        this.a.Jc = dg2Var.getMessageObject() == null ? null : new zw1(this, dg2Var, b);
                        Activity parentActivity2 = this.a.getParentActivity();
                        Uri parse = Uri.parse(messageObject.T0);
                        wx1 wx1Var3 = this.a;
                        k31.t(parentActivity2, parse, true, false, false, wx1Var3.Jc, null, false, wx1Var3.getMessagesController().r4.P2.f, false, false);
                        return;
                    }
                    return;
                }
                if (qh7.X4(messageObject.k)) {
                    this.a.ga(messageObject, true, false);
                }
            }
            if (messageObject.P0() > 0.0d && messageObject.o2() > 0 && !messageObject.r3) {
                messageObject.c0 = (float) (messageObject.o2() / messageObject.P0());
            }
            if (!this.a.Ea(dg2Var, messageObject) || (w22Var = this.a.g4) == null) {
                return;
            }
            w22Var.a(messageObject, "open_media", si4.f(messageObject), null, false);
            return;
        }
        int i6 = messageObject.D;
        if (i6 == 3) {
            this.a.Mb(messageObject, true);
            try {
                String str2 = messageObject.k.attachPath;
                File file2 = (str2 == null || str2.length() == 0) ? null : new File(messageObject.k.attachPath);
                if (file2 == null || !file2.exists()) {
                    mk4 fileLoader = this.a.getFileLoader();
                    TLRPC.Message message3 = messageObject.k;
                    fileLoader.getClass();
                    file2 = mk4.P(message3, false, true);
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (Build.VERSION.SDK_INT >= 24) {
                    intent.setFlags(1);
                    Activity parentActivity3 = this.a.getParentActivity();
                    org.telegram.messenger.a.d();
                    intent.setDataAndType(FileProvider.c(parentActivity3, "org.telegram.messenger.beta.provider", file2), "video/mp4");
                } else {
                    intent.setDataAndType(Uri.fromFile(file2), "video/mp4");
                }
                this.a.getParentActivity().startActivityForResult(intent, 500);
                return;
            } catch (Exception e) {
                rk4.g(e, true);
                this.a.L4(messageObject);
                return;
            }
        }
        if (i6 == 4) {
            if (cn.L1(this.a)) {
                boolean O3 = messageObject.O3();
                wx1 wx1Var4 = this.a;
                if (!O3) {
                    bq6 bq6Var = new bq6(wx1Var4.h != null ? 0 : 3);
                    bq6Var.P0 = this.a;
                    bq6Var.O0(messageObject);
                    this.a.presentFragment(bq6Var);
                    return;
                }
                TLRPC.Chat chat2 = wx1Var4.e;
                if (chat2 != null && !fh2.n(chat2) && !this.a.e.megagroup) {
                    i4 = 6;
                }
                bq6 bq6Var2 = new bq6(i4);
                bq6Var2.P0 = this.a;
                bq6Var2.O0(messageObject);
                this.a.presentFragment(bq6Var2);
                return;
            }
            return;
        }
        if (i6 != 9 && i6 != 0) {
            return;
        }
        if (messageObject.M0().toLowerCase().endsWith("attheme")) {
            String str3 = messageObject.k.attachPath;
            if (str3 != null && str3.length() != 0) {
                file = new File(messageObject.k.attachPath);
            }
            file = null;
            if (file == null) {
                mk4 fileLoader2 = this.a.getFileLoader();
                TLRPC.Message message4 = messageObject.k;
                fileLoader2.getClass();
                File P = mk4.P(message4, false, true);
                if (P.exists()) {
                    file = P;
                }
            }
            c7c r = d7c.r(file, messageObject.M0(), null, true);
            wx1 wx1Var5 = this.a;
            if (r != null) {
                wx1Var5.presentFragment(new y9c(r));
                return;
            }
            wx1Var5.R4 = -1;
        }
        if (messageObject.x()) {
            PhotoViewer r0 = PhotoViewer.r0();
            wx1 wx1Var6 = this.a;
            r0.U1(null, wx1Var6, wx1Var6.Ma);
            PhotoViewer r02 = PhotoViewer.r0();
            wx1 wx1Var7 = this.a;
            if (messageObject.D != 0) {
                j = wx1Var7.p6;
                j2 = wx1Var7.h7;
                j3 = wx1Var7.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            qh7Var = messageObject;
            r02.m1(qh7Var, wx1Var7, j, j2, j3, this.a.ob);
            z2 = true;
        } else {
            qh7Var = messageObject;
            z2 = false;
        }
        Pattern pattern = my6.a;
        String U0 = qh7Var.U0();
        if (!"md".equalsIgnoreCase(U0) && !"mkd".equalsIgnoreCase(U0) && !"mdwn".equalsIgnoreCase(U0) && !"mkdn".equalsIgnoreCase(U0) && !"mdown".equalsIgnoreCase(U0) && !"markdown".equalsIgnoreCase(U0)) {
            String x1 = qh7Var.x1();
            if (x1 != null) {
                String lowerCase = x1.toLowerCase();
                if (!lowerCase.startsWith("text/markdown")) {
                    if (!lowerCase.startsWith("text/x-markdown")) {
                    }
                }
            }
            if (!my6.g(qh7Var)) {
                qh7Var2 = qh7Var;
                if (z2) {
                    try {
                        cn.v2(qh7Var2, this.a.getParentActivity(), this.a.Ma, false);
                        return;
                    } catch (Exception e2) {
                        rk4.g(e2, true);
                        this.a.L4(qh7Var2);
                        return;
                    }
                }
                return;
            }
        }
        qh7Var2 = qh7Var;
        wx1 wx1Var8 = this.a;
        if (wx1Var8.getParentActivity() != null) {
            ef efVar = new ef(3, wx1Var8.Ma, wx1Var8.getParentActivity());
            efVar.setCanceledOnTouchOutside(false);
            boolean[] zArr = {false};
            efVar.setOnCancelListener(new ar1(zArr, (byte) 0));
            efVar.r(150L);
            new Thread(new br1(wx1Var8, qh7Var2, efVar, zArr, (byte) 0)).start();
        }
        z2 = true;
        if (z2) {
        }
    }

    @Override // wf2
    public final void n0() {
        dg2 dg2Var;
        qh7 messageObject;
        ho l;
        wx1 wx1Var = this.a;
        if (wx1Var.E3 || xwa.u0 || wx1Var.E0 == null || wx1Var.getParentActivity() == null || wx1Var.fragmentView == null) {
            return;
        }
        ss5 ss5Var = wx1Var.M2;
        if (ss5Var == null) {
            int indexOfChild = wx1Var.q1.indexOfChild(wx1Var.Y);
            if (indexOfChild == -1) {
                return;
            }
            ss5 D4 = wx1Var.D4(250.0f, 3, indexOfChild + 1, false);
            wx1Var.M2 = D4;
            D4.d = 10000L;
            D4.n(wx1Var.getParentActivity().getResources().getDrawable(R.drawable.tooltip_sound).mutate());
            wx1Var.M2.v(uo6.M0(2131753716, null));
        } else if (ss5Var.c0) {
            return;
        }
        int childCount = wx1Var.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = wx1Var.E0.getChildAt(i);
            if ((childAt instanceof dg2) && (messageObject = (dg2Var = (dg2) childAt).getMessageObject()) != null && qh7.X4(messageObject.k) && (l = dg2Var.getPhotoImage().l()) != null && l.o() >= 3000 && !wx1Var.M2.c0) {
                ImageReceiver photoImage = dg2Var.getPhotoImage();
                float C7 = wx1Var.C7(dg2Var, photoImage.P0);
                float f = photoImage.R0;
                View view = (View) dg2Var.getParent();
                float C72 = wx1Var.C7(dg2Var, -dg2Var.getTop());
                if (C7 <= cn.M(80.0f)) {
                    continue;
                } else if ((C7 + f) - C72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                    wx1Var.oc = dg2Var;
                    ss5 ss5Var2 = wx1Var.M2;
                    ss5Var2.u0 = new fq1(wx1Var, (byte) 11);
                    ss5Var2.z(wx1Var.B7(dg2Var, dg2Var.getNoSoundIconCenterX()), C7, true);
                    xwa.E(true);
                    return;
                }
            }
        }
    }

    @Override // wf2
    public final void n1(dg2 dg2Var, int i) {
        int i2;
        int i3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        TL_stories.StoryItem storyItem;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.User user;
        String f;
        int i4;
        TLRPC.User user2;
        int i5;
        TLRPC.WebPage webPage;
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        qh7 messageObject = dg2Var.getMessageObject();
        File file = null;
        byte b = 1;
        if (i == 19) {
            j31 j31Var = this.a.Jc;
            if (j31Var != null) {
                j31Var.a(true);
            }
            this.a.Jc = dg2Var.getMessageObject() != null ? new zw1(this, dg2Var, (byte) 2) : null;
            wx1 wx1Var = this.a;
            final j31 j31Var2 = wx1Var.Jc;
            final Activity parentActivity = wx1Var.getParentActivity();
            final z6c resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            j31Var2.d();
            j31Var2.b = new sp0(atomicBoolean, (byte) 0);
            TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
            if (messageMedia3 instanceof TLRPC.TL_messageMediaGiveawayResults) {
                TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = (TLRPC.TL_messageMediaGiveawayResults) messageMedia3;
                tL_messageMediaGiveaway = new TLRPC.TL_messageMediaGiveaway();
                tL_messageMediaGiveaway.prize_description = tL_messageMediaGiveawayResults.prize_description;
                tL_messageMediaGiveaway.months = tL_messageMediaGiveawayResults.months;
                tL_messageMediaGiveaway.quantity = tL_messageMediaGiveawayResults.winners_count + tL_messageMediaGiveawayResults.unclaimed_count;
                tL_messageMediaGiveaway.only_new_subscribers = tL_messageMediaGiveawayResults.only_new_subscribers;
                tL_messageMediaGiveaway.until_date = tL_messageMediaGiveawayResults.until_date;
                tL_messageMediaGiveaway.stars = tL_messageMediaGiveawayResults.stars;
                tL_messageMediaGiveaway.flags = tL_messageMediaGiveawayResults.flags;
            } else {
                tL_messageMediaGiveaway = (TLRPC.TL_messageMediaGiveaway) messageMedia3;
            }
            final TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway2 = tL_messageMediaGiveaway;
            final String b2 = wp0.b(messageObject);
            TLRPC.Chat O0 = cq7.w1(yuc.w0).O0(Long.valueOf(-messageObject.d1()));
            final boolean z = O0 != null && fh2.V(O0);
            final long j = messageObject.k.date * 1000;
            mq0.e(messageObject, new cxc(atomicBoolean, j31Var2, z, b2, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) { // from class: tp0
                public final /* synthetic */ AtomicBoolean a;
                public final /* synthetic */ j31 b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ String d;
                public final /* synthetic */ TLRPC.TL_messageMediaGiveaway e;
                public final /* synthetic */ Activity f;
                public final /* synthetic */ z6c g;

                {
                    this.e = tL_messageMediaGiveaway2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override // cxc
                public final void a(Object obj) {
                    TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                    if (this.a.get()) {
                        return;
                    }
                    this.b.b();
                    boolean z2 = payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo;
                    boolean z3 = this.c;
                    String str = this.d;
                    TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway3 = this.e;
                    Activity activity = this.f;
                    z6c z6cVar = this.g;
                    if (z2) {
                        wp0.d(z3, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, z6cVar);
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        wp0.e(z3, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, z6cVar);
                    }
                }
            }, new mp0(atomicBoolean, j31Var2, (byte) 0));
            return;
        }
        if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z2 = e41.a;
            org.telegram.messenger.a.q();
            k31.u(this.a.getParentActivity(), e41.g);
            return;
        }
        if (i == 84) {
            this.a.Sa(dg2Var);
            return;
        }
        if (i == 80) {
            wx1 wx1Var2 = this.a;
            ro roVar = xy8.K1;
            if (wx1Var2.getParentActivity() != null) {
                wx1Var2.showDialog(new xy8(wx1Var2.getContext(), wx1Var2.getCurrentAccount(), messageObject, wx1Var2.getResourceProvider()));
                return;
            }
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 == null || (webPage = messageMedia4.webpage) == null || webPage.cached_page == null) {
                return;
            }
            w22 w22Var = this.a.g4;
            if (w22Var != null) {
                String str = webPage.url;
                bj4 bj4Var = w22Var.n;
                long uptimeMillis = SystemClock.uptimeMillis();
                if (str == null || !str.equals(bj4Var.a) || uptimeMillis - bj4Var.b >= 1000) {
                    bj4Var.a = str;
                    bj4Var.b = uptimeMillis;
                    w22Var.a(messageObject, "open_iv", null, null, false);
                }
            }
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(messageObject) == null) {
                this.a.createArticleViewer(false).L(messageObject, null, null, null);
                return;
            }
            return;
        }
        byte b3 = 5;
        if (i == 5) {
            long j2 = messageObject.k.media.user_id;
            if (j2 != 0) {
                i5 = ((e) this.a).currentAccount;
                user2 = cq7.w1(i5).b2(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            wx1 wx1Var3 = this.a;
            TLRPC.MessageMedia messageMedia5 = messageObject.k.media;
            String str2 = messageMedia5.phone_number;
            String str3 = messageMedia5.vcard;
            String str4 = messageMedia5.first_name;
            String str5 = messageMedia5.last_name;
            if (user2 != null) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user2.id);
                bundle.putBoolean("show_add_to_contacts", true);
                bundle.putString("vcard", str3);
                bundle.putString("vcard_phone", str2);
                bundle.putString("vcard_first_name", str4);
                bundle.putString("vcard_last_name", str5);
                wx1Var3.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File j1 = cn.j1();
                    j1.mkdirs();
                    file = new File(j1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                wx1Var3.showDialog(new mn8(wx1Var3, null, user2, null, file, an8.i(str2, false), str4, str5, wx1Var3.Ma));
                return;
            } catch (Exception e) {
                rk4.g(e, true);
                return;
            }
        }
        if (i == 30) {
            this.a.presentFragment(new wx1(jz6.j(messageObject.k.media.user_id, "user_id")));
            return;
        }
        if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = cq7.w1(i4).b2(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.a2)) {
                    f = messageObject.a2.toString();
                } else if (TextUtils.isEmpty(user.phone)) {
                    String str6 = qh7.r1(messageObject.k).phone_number;
                    f = !TextUtils.isEmpty(str6) ? an8.g().f(str6) : uo6.M0(2131747397, null);
                } else {
                    f = bxb.k(new StringBuilder("+"), user.phone, an8.g());
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", f);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new zy2(bundle2));
                return;
            }
            return;
        }
        if (i == 23 || i == 24) {
            boolean z3 = i == 24;
            TLRPC.Message message2 = messageObject.k;
            TLRPC.WebPage webPage2 = (message2 == null || (messageMedia = message2.media) == null) ? null : messageMedia.webpage;
            if (webPage2 == null || webPage2.url == null) {
                return;
            }
            Matcher matcher = Pattern.compile("^https?\\:\\/\\/t\\.me\\/add(?:emoji|stickers)\\/(.+)$").matcher(webPage2.url);
            j31 j31Var3 = this.a.Jc;
            if (j31Var3 != null) {
                j31Var3.a(true);
            }
            this.a.Jc = dg2Var.getMessageObject() != null ? new zw1(this, dg2Var, (byte) 3) : null;
            if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                String group = matcher.group(1);
                i2 = ((e) this.a).currentAccount;
                if (i57.e0(i2).r0(group) == null) {
                    this.a.Jc.d();
                    TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_inputStickerSetShortName.short_name = group;
                    tLMethod_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                    i3 = ((e) this.a).currentAccount;
                    this.a.Jc.b = new cf((Object) this, ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_getStickerSet, new tb1(b, this, z3)), (byte) 22);
                    return;
                }
            }
            k31.t(this.a.getParentActivity(), Uri.parse(webPage2.url), true, true, false, this.a.Jc, null, false, true, false, false);
            return;
        }
        if (messageObject.C4()) {
            this.a.ga(messageObject, false, false);
            if (messageObject.T0 != null) {
                j31 j31Var4 = this.a.Jc;
                if (j31Var4 != null) {
                    j31Var4.a(true);
                }
                this.a.Jc = dg2Var.getMessageObject() != null ? new zw1(this, dg2Var, (byte) 4) : null;
                Activity parentActivity2 = this.a.getParentActivity();
                Uri parse = Uri.parse(messageObject.T0);
                wx1 wx1Var4 = this.a;
                k31.t(parentActivity2, parse, true, false, false, wx1Var4.Jc, null, false, wx1Var4.getMessagesController().r4.P2.f, false, false);
                return;
            }
            return;
        }
        TLRPC.WebPage d2 = messageObject.d2();
        if (d2 == null && (message = messageObject.k) != null && (messageMedia2 = message.media) != null) {
            d2 = messageMedia2.webpage;
        }
        TLRPC.WebPage webPage3 = d2;
        if (webPage3 != null) {
            if (webPage3.attributes != null) {
                for (int i6 = 0; i6 < webPage3.attributes.size(); i6++) {
                    if ((webPage3.attributes.get(i6) instanceof TLRPC.TL_webPageAttributeStory) && (storyItem = (tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) webPage3.attributes.get(i6)).storyItem) != null) {
                        storyItem.dialogId = im3.n(tL_webPageAttributeStory.peer);
                        tL_webPageAttributeStory.storyItem.messageId = messageObject.i1();
                        tL_webPageAttributeStory.storyItem.messageType = 1;
                        this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, cpb.a(this.a.E0));
                        return;
                    }
                }
            }
            if (this.a.Ba(webPage3.url, dg2Var, null, messageObject.i1(), 2)) {
                return;
            }
            j31 j31Var5 = this.a.Jc;
            if (j31Var5 != null) {
                j31Var5.a(true);
            }
            this.a.Jc = dg2Var.getMessageObject() != null ? new zw1(this, dg2Var, b3) : null;
            k31.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.Jc, null, false, true, false, false);
        }
    }

    @Override // wf2
    public final void o(dg2 dg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        int i2;
        TLRPC.Document document;
        int i3;
        TLRPC.PollResults pollResults;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.Document document2;
        int i4;
        TLRPC.Document document3;
        int i5;
        int i6;
        int i7;
        long j;
        long j2;
        long j3;
        int i8;
        z6c z6cVar;
        z6c z6cVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        qh7 messageObject = dg2Var.getMessageObject();
        TLRPC.MessageMedia q1 = qh7.q1(messageObject);
        if (messageMedia == null || messageObject == null || !(q1 instanceof TLRPC.TL_messageMediaPoll)) {
            return;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) q1;
        TLRPC.WebPage webPage = messageMedia.webpage;
        if (webPage != null) {
            q1(dg2Var, webPage, webPage.url, messageMedia.safe);
            return;
        }
        TLRPC.GeoPoint geoPoint = messageMedia.geo;
        wx1 wx1Var = this.a;
        if (geoPoint != null) {
            if (cn.L1(wx1Var)) {
                dx1 dx1Var = new dx1(3);
                z6cVar2 = ((e) wx1Var).resourceProvider;
                dx1Var.setResourceProvider(z6cVar2);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = wx1Var.getMessagesController().C1(wx1Var.a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                tL_messageMediaGeo.geo = messageMedia.geo;
                String str = messageMedia.address;
                if (str == null) {
                    str = (pollAnswer == null || (tL_textWithEntities = pollAnswer.text) == null) ? "" : tL_textWithEntities.text;
                }
                tL_messageMediaGeo.address = str;
                tL_message.media = tL_messageMediaGeo;
                dx1Var.Y0 = false;
                dx1Var.O0(new qh7(yuc.w0, tL_message, false, false));
                wx1Var.presentFragment(dx1Var);
                return;
            }
            return;
        }
        if (qh7.X2(messageMedia.document)) {
            n13.e().m(wx1Var.getParentActivity());
            n13.e().l(new ex1(this, tL_messageMediaPoll, pollAnswer, dg2Var));
            n13 e = n13.e();
            TLRPC.Document document4 = messageMedia.document;
            int i9 = qh7.R2(document4) ? 2 : 0;
            qh7 messageObject2 = dg2Var.getMessageObject();
            z6cVar = ((e) wx1Var).resourceProvider;
            e.j(document4, null, "", null, null, i9, false, messageObject2, z6cVar, v28.d3);
            return;
        }
        if (qh7.V3(messageMedia.document)) {
            qh7 qh7Var = MediaController.x().y0;
            if (MediaController.x().H(messageObject) && qh7Var != null) {
                if (qh7Var.m0 == (i == -3)) {
                    if (MediaController.x().G()) {
                        MediaController.x().Q(qh7Var);
                        return;
                    } else {
                        MediaController.x().P(qh7Var, true);
                        return;
                    }
                }
            }
            TLRPC.Message message = messageObject.k;
            TLRPC.TL_message U5 = wx1.U5(message);
            U5.media = messageMedia;
            U5.attachPath = jx8.c(i, message);
            ArrayList arrayList = new ArrayList();
            i8 = ((e) wx1Var).currentAccount;
            qh7 qh7Var2 = new qh7(i8, U5, false, true);
            qh7Var2.m0 = i == -3;
            arrayList.add(qh7Var2);
            if (MediaController.x().H(messageObject)) {
                MediaController.x().l(false, true, false, false);
            }
            MediaController.x().m0(arrayList, qh7Var2, 0L, true, null, 0L);
            return;
        }
        TLRPC.Document document5 = messageMedia.document;
        if (document5 != null && !qh7.W4(document5)) {
            i6 = ((e) wx1Var).currentAccount;
            TLRPC.Document document6 = messageMedia.document;
            ql4 ql4Var = new ql4(i6, messageObject, document6, jx8.c(i, messageObject.k));
            if (ql4Var.g) {
                mk4.I(i6).g(document6);
                ql4Var.a();
                dg2Var.W();
                return;
            }
            if (!ql4Var.f) {
                mk4.I(i6).a0(document6, messageObject, 2, 0);
                ql4Var.a();
                dg2Var.W();
                return;
            }
            TLRPC.Message message2 = messageObject.k;
            TLRPC.TL_message U52 = wx1.U5(message2);
            U52.media = messageMedia;
            U52.attachPath = jx8.c(i, message2);
            i7 = ((e) wx1Var).currentAccount;
            fx1 fx1Var = new fx1(i7, U52, false, true);
            if (!qh7.y(messageMedia.document)) {
                try {
                    cn.v2(fx1Var, wx1Var.getParentActivity(), wx1Var.Ma, false);
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    wx1Var.L4(fx1Var);
                    return;
                }
            }
            PhotoViewer.r0().U1(null, wx1Var, wx1Var.Ma);
            PhotoViewer r0 = PhotoViewer.r0();
            if (fx1Var.D != 0) {
                j = wx1Var.p6;
                j2 = wx1Var.h7;
                j3 = wx1Var.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            r0.m1(fx1Var, wx1Var, j, j2, j3, wx1Var.ob);
            return;
        }
        TLRPC.Message message3 = messageObject.k;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
        if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || qh7.W4(document3))) {
            i2 = messageMedia3 == messageMedia ? arrayList3.size() : -1;
            TLRPC.TL_message U53 = wx1.U5(message3);
            U53.media = messageMedia3;
            U53.attachPath = jx8.c(-2, message3);
            i5 = ((e) wx1Var).currentAccount;
            arrayList3.add(new ww1(i5, U53, false, true));
            arrayList2.add(-2);
        } else {
            i2 = -1;
        }
        if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || qh7.W4(document2))) {
            if (messageMedia2 == messageMedia) {
                i2 = arrayList3.size();
            }
            TLRPC.TL_message U54 = wx1.U5(message3);
            U54.media = messageMedia2;
            U54.attachPath = jx8.c(-3, message3);
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            U54.message = pollResults2.solution;
            U54.entities = pollResults2.solution_entities;
            i4 = ((e) wx1Var).currentAccount;
            arrayList3.add(new xw1(i4, U54, false, true));
            arrayList2.add(-3);
        }
        qcc.b(tL_messageMediaPoll.poll, wx1Var.getUserConfig().e());
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
        if (arrayList4 == null) {
            arrayList4 = poll.answers;
        }
        int i10 = i2;
        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
            TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
            TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
            if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || qh7.W4(document))) {
                if (pollAnswer2.unshuffled_index == i) {
                    i10 = arrayList3.size();
                }
                TLRPC.TL_message U55 = wx1.U5(message3);
                U55.media = messageMedia4;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                U55.message = tL_textWithEntities2.text;
                U55.entities = tL_textWithEntities2.entities;
                U55.attachPath = jx8.c(pollAnswer2.unshuffled_index, message3);
                i3 = ((e) wx1Var).currentAccount;
                arrayList3.add(new yw1(i3, U55, false, true));
                arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
            }
        }
        if (i10 <= -1 || arrayList3.isEmpty()) {
            return;
        }
        messageObject.s0 = arrayList2;
        PhotoViewer.r0().U1(null, wx1Var, wx1Var.Ma);
        PhotoViewer.r0().o1(arrayList3, i10, wx1Var.a(), 0L, 0L, wx1Var.pb);
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x0690, code lost:
    
        if (r8.paid_reactions_available == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0696, code lost:
    
        if (r6.isEmpty() != false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x06d0, code lost:
    
        if (r5.f != null) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x06d8, code lost:
    
        if (fh2.p0(r5.e) == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x06de, code lost:
    
        if (r6.isEmpty() != false) goto L183;
     */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x09ad A[LOOP:3: B:262:0x09ab->B:263:0x09ad, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0a19  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0a33  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0abf  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0950  */
    @Override // wf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean o0(dg2 dg2Var, TLRPC.PollAnswer pollAnswer) {
        ky8 ky8Var;
        TLRPC.PollAnswer pollAnswer2;
        ky8 ky8Var2;
        wx1 wx1Var;
        hy8 hy8Var;
        qh7 qh7Var;
        ViewGroup viewGroup;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        qh7 qh7Var2;
        wx1 wx1Var2;
        d76 d76Var;
        ky8 ky8Var3;
        ArrayList arrayList2;
        int size;
        int i;
        ViewGroup viewGroup2;
        ky8 ky8Var4;
        boolean z3;
        TLRPC.User user;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        boolean z4;
        byte[] bArr;
        hy8 hy8Var2;
        TLRPC.PollAnswerVoters pollAnswerVoters;
        boolean z5;
        ky8 ky8Var5;
        ArrayList arrayList3;
        byte[] bArr2;
        TLRPC.PollAnswer pollAnswer3;
        String str;
        boolean z6;
        ArrayList<TLRPC.PollAnswerVoters> arrayList4;
        hy8 hy8Var3;
        wx1 wx1Var3 = this.a;
        if (wx1Var3.getParentActivity() != null && wx1Var3.getParentActivity() != null) {
            ss5 ss5Var = wx1Var3.Q1;
            if (ss5Var != null && ss5Var.c0) {
                ss5Var.f(true);
            }
            tv1 tv1Var = wx1Var3.U1;
            if (tv1Var != null && tv1Var.c0) {
                tv1Var.f(true);
            }
            qh7 primaryMessageObject = dg2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia q1 = qh7.q1(primaryMessageObject);
            if (primaryMessageObject != null && (q1 instanceof TLRPC.TL_messageMediaPoll)) {
                wx1Var3.z5 = primaryMessageObject;
                wx1Var3.A5 = null;
                ky8 ky8Var6 = new ky8(wx1Var3.getParentActivity(), wx1Var3.getResourceProvider());
                byte[] bArr3 = pollAnswer.option;
                ky8Var6.P = dg2Var;
                ky8Var6.T = bArr3;
                qh7 messageObject = dg2Var.getMessageObject();
                ky8Var6.L = messageObject;
                ky8Var6.M = messageObject != null && messageObject.a4();
                dg2 dg2Var2 = ky8Var6.P;
                hy8 hy8Var4 = ky8Var6.d;
                if (dg2Var2 != null) {
                    ky8Var6.Q = wx1Var3.X9 - cn.M(4.0f);
                    ky8Var6.R = dg2Var.h;
                    if (dg2Var.getParent() instanceof View) {
                        View view = (View) dg2Var.getParent();
                        ky8Var6.Q = view.getY() + ky8Var6.Q;
                        ky8Var6.R = view.getY() + ky8Var6.R;
                    }
                    int width = ky8Var6.P.getWidth();
                    int height = ky8Var6.P.getHeight();
                    ky8Var6.P.getHeight();
                    iy8 iy8Var = new iy8(ky8Var6, ky8Var6.getContext(), yuc.w0, ky8Var6.P.getResourcesProvider(), bArr3, width, height);
                    ky8Var = ky8Var6;
                    ky8Var.N = iy8Var;
                    ky8Var.P.r0(iy8Var);
                    ky8Var.N.s0(ky8Var.P);
                    ky8Var.N.setDelegate(new mqf((byte) 24));
                    iy8 iy8Var2 = ky8Var.N;
                    qh7 qh7Var3 = ky8Var.L;
                    lh7 currentMessagesGroup = ky8Var.P.getCurrentMessagesGroup();
                    dg2 dg2Var3 = ky8Var.P;
                    iy8Var2.M3(qh7Var3, currentMessagesGroup, dg2Var3.I, dg2Var3.H, dg2Var3.J, false);
                    iy8 iy8Var3 = ky8Var.N;
                    iy8Var3.k6 = bArr3;
                    hy8Var4.addView(iy8Var3, new FrameLayout.LayoutParams(ky8Var.P.getWidth(), height, 51));
                    jy8 jy8Var = new jy8(ky8Var.getContext(), yuc.w0, ky8Var.P.getResourcesProvider(), width, height, (byte) 0);
                    ky8Var.O = jy8Var;
                    ky8Var.P.t0(jy8Var);
                    ky8Var.P.r0(ky8Var.O);
                    ky8Var.O.s0(ky8Var.P);
                    ky8Var.O.setDelegate(new jxe());
                    jy8 jy8Var2 = ky8Var.O;
                    qh7 qh7Var4 = ky8Var.L;
                    lh7 currentMessagesGroup2 = ky8Var.P.getCurrentMessagesGroup();
                    dg2 dg2Var4 = ky8Var.P;
                    jy8Var2.M3(qh7Var4, currentMessagesGroup2, dg2Var4.I, dg2Var4.H, dg2Var4.J, false);
                    hy8Var4.addView(ky8Var.O, new FrameLayout.LayoutParams(ky8Var.P.getWidth(), height, 51));
                } else {
                    ky8Var = ky8Var6;
                }
                eu1 eu1Var = ky8Var.f;
                eu1Var.bringToFront();
                hy8 hy8Var5 = ky8Var.e;
                hy8Var5.bringToFront();
                ky8Var.n.bringToFront();
                eu1Var.w(false);
                Activity activity = ky8Var.a;
                View view2 = new View(activity);
                z6c z6cVar = ky8Var.b;
                d76 J = d76.J(hy8Var4, z6cVar, view2, true);
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) qh7.q1(ky8Var.L);
                ky8Var.Z = qh7.i5(tL_messageMediaPoll);
                int i2 = 0;
                while (true) {
                    if (i2 >= tL_messageMediaPoll.poll.answers.size()) {
                        pollAnswer2 = null;
                        break;
                    }
                    if (Arrays.equals(tL_messageMediaPoll.poll.answers.get(i2).option, bArr3)) {
                        pollAnswer2 = tL_messageMediaPoll.poll.answers.get(i2);
                        break;
                    }
                    i2++;
                }
                jo0 jo0Var = ky8Var.K;
                if (pollAnswer2 != null) {
                    TLRPC.Poll poll = tL_messageMediaPoll.poll;
                    boolean z7 = (poll.closed || poll.revoting_disabled) ? false : true;
                    boolean z8 = poll.multiple_choice;
                    ArrayList arrayList5 = new ArrayList();
                    TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                    if (pollResults == null || (arrayList4 = pollResults.results) == null) {
                        z4 = z8;
                        bArr = bArr3;
                        hy8Var2 = hy8Var4;
                        pollAnswerVoters = null;
                        z5 = false;
                    } else {
                        int size2 = arrayList4.size();
                        z4 = z8;
                        int i3 = 0;
                        z5 = false;
                        TLRPC.PollAnswerVoters pollAnswerVoters2 = null;
                        while (i3 < size2) {
                            TLRPC.PollAnswerVoters pollAnswerVoters3 = arrayList4.get(i3);
                            int i4 = i3 + 1;
                            TLRPC.PollAnswerVoters pollAnswerVoters4 = pollAnswerVoters3;
                            ArrayList<TLRPC.PollAnswerVoters> arrayList6 = arrayList4;
                            boolean equals = Arrays.equals(pollAnswerVoters4.option, bArr3);
                            if (equals) {
                                pollAnswerVoters2 = pollAnswerVoters4;
                            }
                            byte[] bArr4 = bArr3;
                            if (pollAnswerVoters4.chosen) {
                                if (equals) {
                                    z5 = true;
                                }
                                ArrayList<TLRPC.PollAnswer> arrayList7 = tL_messageMediaPoll.poll.answers;
                                int size3 = arrayList7.size();
                                hy8Var3 = hy8Var4;
                                int i5 = 0;
                                while (i5 < size3) {
                                    TLRPC.PollAnswer pollAnswer4 = arrayList7.get(i5);
                                    int i6 = i5 + 1;
                                    ArrayList<TLRPC.PollAnswer> arrayList8 = arrayList7;
                                    TLRPC.PollAnswer pollAnswer5 = pollAnswer4;
                                    int i7 = size3;
                                    if (Arrays.equals(pollAnswer5.option, pollAnswerVoters4.option)) {
                                        arrayList5.add(pollAnswer5);
                                    }
                                    size3 = i7;
                                    arrayList7 = arrayList8;
                                    i5 = i6;
                                }
                            } else {
                                hy8Var3 = hy8Var4;
                            }
                            arrayList4 = arrayList6;
                            i3 = i4;
                            bArr3 = bArr4;
                            hy8Var4 = hy8Var3;
                        }
                        bArr = bArr3;
                        hy8Var2 = hy8Var4;
                        pollAnswerVoters = pollAnswerVoters2;
                    }
                    if (pollAnswerVoters == null || pollAnswerVoters.voters <= 0 || !qh7.A(tL_messageMediaPoll)) {
                        ky8Var5 = ky8Var;
                        arrayList3 = arrayList5;
                        qh7Var = primaryMessageObject;
                        bArr2 = bArr;
                        hy8Var = hy8Var2;
                    } else {
                        km9 km9Var = new km9(wx1Var3.getCurrentAccount(), z6cVar, activity);
                        d76 M = J.M();
                        M.W(d7c.q1(0.06f, d7c.u0(d7c.y8, z6cVar)));
                        zn0 k = che.k(z6cVar);
                        View view3 = M.I;
                        arrayList3 = arrayList5;
                        byte b = 0;
                        if (view3 != null) {
                            ho0 c = jo0Var.c(view3, null, false);
                            c.q(k);
                            view3.setBackground(c);
                        }
                        M.b(R.drawable.ic_ab_back, uo6.M0(2131753710, null), new wq1(J, b), false);
                        M.k();
                        ky8Var5 = ky8Var;
                        qh7Var = primaryMessageObject;
                        byte[] bArr5 = bArr;
                        hy8Var = hy8Var2;
                        View a = km9Var.a(wx1Var3, qh7.E0(ky8Var.L.k), ky8Var.L.i1(), bArr5, pollAnswerVoters.voters, new fe5((Object) ky8Var, (Object) wx1Var3, (byte) 24));
                        wx1Var3 = wx1Var3;
                        bArr2 = bArr5;
                        M.q(a);
                        km9Var.setMinimumHeight(cn.M(48.0f));
                        km9Var.setText(uo6.G(pollAnswerVoters.voters, "PollVotesCount", new Object[0]));
                        km9Var.a.d(pollAnswerVoters.recent_voters, false);
                        km9Var.setLayoutParams(eff.o(-1, 48));
                        int i8 = d7c.C5;
                        k3a W = d7c.W(d7c.v0(null, i8, false), 12, 0);
                        b8c M2 = f8c.M(i8);
                        km9Var.setBackground(W);
                        f8c.j(km9Var, W, null, M2, null);
                        km9Var.setOnClickListener(new o46(J, M, (byte) 27));
                        J.q(km9Var);
                        J.k();
                    }
                    if (!z7) {
                        wx1Var = wx1Var3;
                        pollAnswer3 = pollAnswer2;
                        ky8Var2 = ky8Var5;
                    } else if (z5) {
                        CharSequence M0 = uo6.M0(2131743273, null);
                        TLRPC.PollAnswer pollAnswer6 = pollAnswer2;
                        ky8Var2 = ky8Var5;
                        Runnable ey8Var = new ey8(ky8Var2, z4, wx1Var3, arrayList3, pollAnswer6);
                        wx1Var = wx1Var3;
                        pollAnswer3 = pollAnswer6;
                        J.b(R.drawable.msg_unvote, M0, ey8Var, false);
                    } else {
                        wx1Var = wx1Var3;
                        pollAnswer3 = pollAnswer2;
                        ky8Var2 = ky8Var5;
                        if (oy8.a(ky8Var2.L) == 0) {
                            J.b(R.drawable.msg_select, uo6.M0(2131746720, null), new ey8(ky8Var2, z4, pollAnswer3, wx1Var, arrayList3), false);
                        }
                    }
                    byte b2 = 19;
                    if (wx1Var.T4()) {
                        J.b(R.drawable.menu_reply, uo6.M0(2131746734, null), new m98(ky8Var2, wx1Var, pollAnswer3, b2), false);
                    }
                    if (qh7.E0(ky8Var2.L.k) >= 0 || pollAnswer3.option == null) {
                        viewGroup = hy8Var5;
                        str = null;
                        z6 = false;
                    } else {
                        cq7 w1 = cq7.w1(ky8Var2.L.K1);
                        viewGroup = hy8Var5;
                        String q = im3.q(w1.f2(qh7.E0(ky8Var2.L.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(w1.S2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-qh7.E0(ky8Var2.L.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(ky8Var2.L.i1());
                        sb.append("?option=");
                        sb.append(new String(Base64.encode(pollAnswer3.option, 9)));
                        str = null;
                        z6 = false;
                        J.b(R.drawable.msg_link, uo6.M0(2131751685, null), new vk8(ky8Var2, sb.toString(), (byte) 17), false);
                    }
                    J.b(R.drawable.msg_copy, uo6.M0(2131751690, str), new vk8(ky8Var2, pollAnswer3, (byte) 18), z6);
                    TLRPC.Peer peer = pollAnswer3.added_by;
                    if (peer != null) {
                        long n = im3.n(peer);
                        long e = yuc.h(ky8Var2.L.K1).e();
                        ky8 ky8Var7 = ky8Var2;
                        long currentTime = ConnectionsManager.getInstance(ky8Var2.L.K1).getCurrentTime();
                        TLRPC.PollAnswer pollAnswer7 = pollAnswer3;
                        long g = cq7.w1(ky8Var7.L.K1).r4.c0.g(TimeUnit.SECONDS) + pollAnswer3.date;
                        if (!qh7.x3(ky8Var7.L.k)) {
                            TLRPC.Poll poll2 = tL_messageMediaPoll.poll;
                            if (!poll2.closed && (poll2.creator || (n == e && currentTime < g))) {
                                J.b(R.drawable.msg_delete, uo6.M0(2131751521, null), new vk8(ky8Var7, bArr2, (byte) 19), true);
                            }
                        }
                        J.k();
                        TLObject f2 = cq7.w1(ky8Var7.L.K1).f2(n);
                        SpannableStringBuilder V2 = cn.V2(uo6.V(null, null, 2131746745, im3.t(f2), uo6.x(pollAnswer7.date, true)));
                        ky8Var2 = ky8Var7;
                        dp6 dp6Var = new dp6((Object) ky8Var2, n, (Object) wx1Var, (byte) 25);
                        Context context = J.e;
                        FrameLayout frameLayout = new FrameLayout(context);
                        int i9 = d7c.c6;
                        z6c z6cVar2 = J.d;
                        k3a W2 = d7c.W(d7c.u0(i9, z6cVar2), 0, 12);
                        b8c M3 = f8c.M(i9);
                        frameLayout.setBackground(W2);
                        f8c.j(frameLayout, W2, null, M3, z6cVar2);
                        yg0 yg0Var = new yg0(context);
                        yg0Var.setRoundRadius(cn.M(17.0f));
                        le0 le0Var = new le0((z6c) null);
                        le0Var.k(f2);
                        yg0Var.g(f2, le0Var);
                        frameLayout.addView(yg0Var, eff.d(34, 34.0f, 51, 13.0f, 11.0f, 0.0f, 11.0f));
                        TextView textView = new TextView(context);
                        f8c.X(textView, d7c.d5, z6cVar2);
                        textView.setTextSize(1, 14.0f);
                        textView.setText(V2);
                        textView.setMaxWidth(cn.M(150.0f));
                        textView.setLineSpacing(cn.M(3.0f), 1.0f);
                        frameLayout.addView(textView, eff.d(-2, -2.0f, 55, 59.0f, 8.0f, 16.0f, 0.0f));
                        frameLayout.setOnClickListener(new o46(J, dp6Var, (byte) 2));
                        J.r(frameLayout, eff.o(-1, -2));
                    }
                } else {
                    ky8Var2 = ky8Var;
                    wx1Var = wx1Var3;
                    hy8Var = hy8Var4;
                    qh7Var = primaryMessageObject;
                    viewGroup = hy8Var5;
                }
                J.W(d7c.q1(0.06f, d7c.u0(d7c.y8, z6cVar)));
                J.T(jo0Var, che.k(z6cVar), false);
                J.b0();
                ViewGroup viewGroup3 = J.H;
                ky8Var2.V = viewGroup3;
                viewGroup3.setPivotX(0.0f);
                ky8Var2.V.setPivotY(0.0f);
                viewGroup.addView(ky8Var2.V, eff.e(-2, -2, 51));
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                wx1Var.P6(qh7Var, arrayList9, arrayList10, arrayList11);
                go1 go1Var = new go1(wx1Var, (byte) 11);
                qh7 qh7Var5 = ky8Var2.L;
                ArrayList arrayList12 = wx1Var.getMediaDataController().n;
                boolean z9 = (wx1Var.B() || wx1Var.c8() || wx1Var.f != null || !qh7Var5.F2() || (fh2.T(wx1Var.e) && !wx1Var.e.megagroup) || fh2.p0(wx1Var.e) || arrayList12.isEmpty() || !qh7Var5.k.reactions.can_see_list || qh7Var5.w4()) ? false : true;
                if (qh7Var5.w3()) {
                    arrayList = arrayList10;
                    TLRPC.ChatFull P0 = wx1Var.getMessagesController().P0(-qh7Var5.d1());
                    if (P0 != null) {
                        if (!wx1Var.B()) {
                            if (wx1Var.k4 != 5) {
                                if (!wx1Var.c8()) {
                                    if (qh7Var5.o4()) {
                                        if (P0.available_reactions instanceof TLRPC.TL_chatReactionsNone) {
                                        }
                                    }
                                }
                            }
                        }
                        z = false;
                    }
                    z = true;
                } else {
                    arrayList = arrayList10;
                    if (!qh7Var5.w4() && wx1Var.k4 != 5 && !wx1Var.B() && !wx1Var.c8() && qh7Var5.o4()) {
                        if ((r8 = wx1Var.x8) != null) {
                        }
                    }
                    z = false;
                }
                boolean z10 = z;
                boolean z11 = (z9 || wx1Var.c8() || wx1Var.e == null || !qh7Var5.a4() || !qh7Var5.B4() || qh7Var5.k3() || qh7Var5.z4() || qh7Var5.y4() || qh7Var5.k.media_unread || qh7Var5.R4() || ConnectionsManager.getInstance(wx1Var.getCurrentAccount()).getCurrentTime() - qh7Var5.k.date >= wx1Var.getMessagesController().r4.d1.f() || (!fh2.n0(wx1Var.e) && fh2.T(wx1Var.e)) || (chatFull = wx1Var.x8) == null || chatFull.participants_count > wx1Var.getMessagesController().r4.c1.f() || (qh7Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || wx1Var.k4 == 3 || !qh7Var5.z() || fh2.p0(wx1Var.e)) ? false : true;
                if (wx1Var.e != null && !qh7Var5.Z3() && fh2.p0(wx1Var.e) && fh2.A(wx1Var.getCurrentAccount(), wx1Var.e, 24)) {
                    long j = wx1Var.e.linked_monoforum_id;
                    qh7Var5.d1();
                }
                if (!z9 && wx1Var.e == null && wx1Var.h == null && (user = wx1Var.f) != null && !lvc.D(user) && !lvc.B(wx1Var.f) && !lvc.u(wx1Var.f)) {
                    TLRPC.User user2 = wx1Var.f;
                    if (!user2.bot && !lvc.C(user2.id) && (((userFull = wx1Var.y8) == null || !userFull.read_dates_private) && !wx1Var.c8() && qh7Var5.a4() && qh7Var5.B4() && !qh7Var5.k3() && !qh7Var5.z4() && !qh7Var5.y4() && !qh7Var5.k.media_unread && !qh7Var5.R4() && wx1Var.getConnectionsManager().getCurrentTime() - qh7Var5.k.date < wx1Var.getMessagesController().r4.e1.f() && !(qh7Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                        z2 = true;
                        TLRPC.User user3 = wx1Var.f;
                        boolean z12 = ((user3 == null && (lvc.B(user3) || lvc.u(wx1Var.f))) || wx1Var.c8() || !qh7Var5.j3() || (qh7Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                        d76 J2 = d76.J(hy8Var, wx1Var.getResourceProvider(), null, !z9 || z11);
                        if (z11) {
                            qh7Var2 = qh7Var5;
                            wx1Var2 = wx1Var;
                            d76Var = J2;
                            ky8Var3 = ky8Var2;
                            arrayList2 = arrayList11;
                            if (z2) {
                                d76Var.r(new ui7(ky8Var3.getContext(), 0, qh7Var2, new cy8(ky8Var3, (byte) 1), ky8Var3.b), eff.o(-1, 36));
                                d76Var.k();
                            } else if (z12) {
                                d76Var.r(new ui7(ky8Var3.getContext(), 1, qh7Var2, new cy8(ky8Var3, (byte) 2), ky8Var3.b), eff.o(-1, 36));
                                d76Var.k();
                            }
                        } else {
                            aj7 aj7Var = new aj7(ky8Var2.getContext(), wx1Var.getCurrentAccount(), qh7Var5, wx1Var.e);
                            FrameLayout frameLayout2 = new FrameLayout(ky8Var2.getContext());
                            frameLayout2.addView(aj7Var, eff.c(36.0f, -1));
                            d76 M4 = J2.M();
                            c8 c8Var = new c8(0, ky8Var2.b, ky8Var2.getContext(), true, false);
                            c8Var.setItemHeight(44);
                            c8Var.k(uo6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                            ky8 ky8Var8 = ky8Var2;
                            c8Var.getTextView().setPadding(uo6.a0 ? 0 : cn.M(40.0f), 0, uo6.a0 ? cn.M(40.0f) : 0, 0);
                            FrameLayout frameLayout3 = new FrameLayout(ky8Var8.getContext());
                            LinearLayout linearLayout = new LinearLayout(ky8Var8.getContext());
                            f8c.h(d7c.A8, z6cVar, linearLayout);
                            linearLayout.setOrientation(1);
                            qh7Var2 = qh7Var5;
                            wx1Var2 = wx1Var;
                            un9 a2 = aj7Var.a();
                            frameLayout3.addView(c8Var);
                            linearLayout.addView(frameLayout3);
                            linearLayout.addView(new l8(ky8Var8.getContext(), z6cVar), eff.o(-1, 8));
                            frameLayout3.setOnClickListener(new fy8(J2, (byte) 0));
                            gy8 gy8Var = new gy8(ky8Var8, aj7Var, wx1Var2, a2, linearLayout, J2, M4);
                            d76Var = J2;
                            ky8Var3 = ky8Var8;
                            aj7Var.setOnClickListener(gy8Var);
                            linearLayout.addView(a2, eff.o(-1, -2));
                            M4.q(linearLayout);
                            d76Var.q(frameLayout2);
                            d76Var.k();
                            go1Var = go1Var;
                            arrayList2 = arrayList11;
                        }
                        size = arrayList9.size();
                        i = 0;
                        while (i < size) {
                            d76Var.b(((Integer) arrayList9.get(i)).intValue(), (CharSequence) arrayList.get(i), new tf5(ky8Var3, go1Var, ((Integer) arrayList2.get(i)).intValue(), (byte) 28), false);
                            i++;
                            arrayList9 = arrayList9;
                            arrayList2 = arrayList2;
                        }
                        d76Var.W(d7c.q1(0.06f, d7c.u0(d7c.y8, z6cVar)));
                        d76Var.T(jo0Var, che.k(z6cVar), false);
                        d76Var.b0();
                        ViewGroup viewGroup4 = d76Var.H;
                        ky8Var3.X = viewGroup4;
                        viewGroup4.setPivotX(0.0f);
                        ky8Var3.X.setPivotY(0.0f);
                        viewGroup.addView(ky8Var3.X, eff.e(-2, -2, 51));
                        viewGroup2 = ky8Var3.X;
                        if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup2).setOnSizeChangedListener(new dc8(ky8Var3, (byte) 15));
                            ky8Var3.X.setOnTouchListener(new c7(ky8Var3, (byte) 13));
                        }
                        if (z10) {
                            ky8Var4 = ky8Var3;
                            z3 = true;
                        } else {
                            wx1 wx1Var4 = wx1Var2;
                            bl9 bl9Var = new bl9((wx1Var2.getUserConfig().e() > wx1Var2.a() ? 1 : (wx1Var2.getUserConfig().e() == wx1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, wx1Var2.getCurrentAccount(), ky8Var3.b, ky8Var3.getContext(), wx1Var4);
                            bl9Var.a = true;
                            bl9Var.setPadding(cn.M(4.0f) + (uo6.a0 ? 0 : 24), cn.M(4.0f), cn.M(4.0f) + (uo6.a0 ? 24 : 0), cn.M(22.0f));
                            ky8Var4 = ky8Var3;
                            qh7 qh7Var6 = qh7Var2;
                            bl9Var.setDelegate(new fld(ky8Var4, wx1Var4, qh7Var6, bl9Var, false, (byte) 13));
                            ky8Var4.U = bl9Var;
                            viewGroup.addView(bl9Var, eff.e(-2, (int) ((bl9Var.getTopOffset() / cn.p) + 52.0f + 22.0f), 51));
                            z3 = true;
                            bl9Var.m(qh7Var6, wx1Var4.x8, true);
                            ky8Var4.U.setTransitionProgress(1.0f);
                        }
                        ky8Var4.e();
                        ky8Var4.i0 = new ow1(this, (byte) 0);
                        ky8Var4.show();
                        return z3;
                    }
                }
                z2 = false;
                TLRPC.User user32 = wx1Var.f;
                if (user32 == null) {
                }
                d76 J22 = d76.J(hy8Var, wx1Var.getResourceProvider(), null, !z9 || z11);
                if (z11) {
                }
                size = arrayList9.size();
                i = 0;
                while (i < size) {
                }
                d76Var.W(d7c.q1(0.06f, d7c.u0(d7c.y8, z6cVar)));
                d76Var.T(jo0Var, che.k(z6cVar), false);
                d76Var.b0();
                ViewGroup viewGroup42 = d76Var.H;
                ky8Var3.X = viewGroup42;
                viewGroup42.setPivotX(0.0f);
                ky8Var3.X.setPivotY(0.0f);
                viewGroup.addView(ky8Var3.X, eff.e(-2, -2, 51));
                viewGroup2 = ky8Var3.X;
                if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z10) {
                }
                ky8Var4.e();
                ky8Var4.i0 = new ow1(this, (byte) 0);
                ky8Var4.show();
                return z3;
            }
        }
        return false;
    }

    @Override // wf2
    public final void o1(dg2 dg2Var, boolean z, boolean z2) {
        e(dg2Var, z, false, z2);
    }

    @Override // wf2
    public final void p1(qh7 qh7Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            wx1 wx1Var = this.a;
            l24.E0(wx1Var, qh7Var, wx1Var.ob, str2, str3, str4, str, i, i2, -1, wx1Var.d8());
        } catch (Throwable th) {
            rk4.g(th, true);
        }
    }

    @Override // wf2
    public final void q() {
        this.a.Qc();
    }

    @Override // wf2
    public final void q0(dg2 dg2Var, long j) {
        Bundle j2 = jz6.j(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(j2, eVar, dg2Var.getMessageObject(), null)) {
            eVar.presentFragment(new wx1(j2));
        }
    }

    @Override // wf2
    public final void q1(dg2 dg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        boolean z2 = (z || !k31.j(str, false, false)) ? z : true;
        wx1 wx1Var = this.a;
        w22 w22Var = wx1Var.g4;
        if (w22Var != null) {
            w22Var.b(dg2Var.getMessageObject(), str);
        }
        j31 j31Var = wx1Var.Jc;
        if (j31Var != null) {
            j31Var.a(true);
        }
        wx1Var.Jc = dg2Var.getMessageObject() == null ? null : new cx1(this, dg2Var);
        if (z2 || k31.g(parse, false, null)) {
            k31.t(wx1Var.getParentActivity(), parse, true, true, false, wx1Var.Jc, null, false, true, false, false);
        } else {
            el.o0(wx1Var, str, true, true, true, !z2, wx1Var.Jc, webPage, wx1Var.Ma);
        }
    }

    @Override // wf2
    public final boolean r0(dg2 dg2Var) {
        int i;
        qh7 messageObject;
        TLRPC.Message message;
        if (dg2Var == null) {
            return false;
        }
        wx1 wx1Var = this.a;
        if (wx1Var.getParentActivity() == null) {
            return false;
        }
        i = ((e) wx1Var).currentAccount;
        if (!cq7.w1(i).J4() || (messageObject = dg2Var.getMessageObject()) == null || (message = messageObject.k) == null || message.rich_message == null) {
            return false;
        }
        if (!messageObject.M2 || message.translatedRichMessage == null) {
            return messageObject.u(wx1Var.e);
        }
        return false;
    }

    @Override // wf2
    public final void r1(dg2 dg2Var) {
        qh7 messageObject = dg2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override // wf2
    public final String s(long j) {
        TLRPC.Peer peer;
        String D0;
        wx1 wx1Var = this.a;
        if (!lvc.w(wx1Var.f)) {
            TLRPC.Chat chat = wx1Var.e;
            if (chat != null && !fh2.V(chat) && (D0 = wx1Var.getMessagesController().D0(wx1Var.e.id, j)) != null) {
                return D0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = wx1Var.v4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return uo6.M0(2131743471, null);
            }
        }
        return null;
    }

    @Override // wf2
    public final int s0() {
        wx1 wx1Var = this.a;
        tt1 tt1Var = wx1Var.E0;
        if (tt1Var == null) {
            return 0;
        }
        return (tt1Var.getMeasuredHeight() - wx1Var.E0.getPaddingBottom()) - ((int) wx1Var.X9);
    }

    @Override // wf2
    public final boolean s1() {
        wx1 wx1Var = this.a;
        return wx1Var.q1.getKeyboardHeight() + wx1Var.Wa >= cn.M(20.0f);
    }

    @Override // wf2
    public final void t1(dg2 dg2Var, gt0 gt0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        qh7 messageObject = dg2Var.getMessageObject();
        if (messageObject == null || (message = messageObject.k) == null) {
            return;
        }
        byte b = gt0Var.a;
        byte b2 = 4;
        wx1 wx1Var = this.a;
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    wx1Var.e6(dg2Var, true, false, dg2Var.getLastTouchX(), dg2Var.getLastTouchY(), true, false, true);
                    return;
                } else {
                    if (b == 4) {
                        wx1Var.k2.k(messageObject.f2(), true);
                        return;
                    }
                    return;
                }
            }
            if (message.suggested_post != null) {
                i = ((e) wx1Var).currentAccount;
                boolean A = fh2.A(i, wx1Var.e, 24);
                if (A) {
                    i2 = ((e) wx1Var).currentAccount;
                    fh2.A(i2, wx1Var.e, 5);
                }
                gi giVar = new gi((Object) this, (Object) message, A, (Object) messageObject, (byte) 6);
                TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                wx1Var.y5(giVar, jl.m(suggestedPost != null ? suggestedPost.price : null), !A);
                return;
            }
            return;
        }
        long n = im3.n(message.from_id);
        byte b3 = 0;
        uw1 uw1Var = new uw1(this, message, b3);
        Pattern pattern = el.a;
        Activity parentActivity = wx1Var.getParentActivity();
        kf kfVar = new kf(0, null, parentActivity);
        String M0 = uo6.M0(2131743836, null);
        ef efVar = kfVar.a;
        efVar.V = M0;
        efVar.X = cn.W2(uo6.a0(null, null, 2131743835, cq7.w1(yuc.w0).E1(n, false)));
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        frameLayout.setClipChildren(false);
        EditText editText = new EditText(parentActivity);
        f8c.X(editText, d7c.A6, null);
        editText.setHint(uo6.M0(2131743834, null));
        f8c.D(editText, d7c.B6, null);
        editText.setTextSize(1, 16.0f);
        editText.setBackground(d7c.R(parentActivity));
        editText.setMaxLines(4);
        editText.setRawInputType(147457);
        editText.setImeOptions(6);
        editText.setFilters(new InputFilter[]{new vk(parentActivity)});
        editText.setPadding(uo6.a0 ? cn.M(24.0f) : 0, cn.M(8.0f), uo6.a0 ? 0 : cn.M(24.0f), cn.M(8.0f));
        editText.setSelection(editText.getText().toString().length());
        kfVar.n(frameLayout);
        kfVar.j(uo6.M0(2131751527, null), new n(uw1Var, editText, b2));
        kfVar.g(uo6.M0(2131752532, null), null);
        efVar.R = new sg(editText, b3);
        frameLayout.addView(editText, eff.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
        editText.requestFocus();
        cn.h3(new b1(editText, (byte) 15), 100L);
        wx1Var.showDialog(efVar);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            f8c.X(textView, d7c.k7, null);
        }
    }

    @Override // wf2
    public final void v(dg2 dg2Var, float f, float f2) {
        wx1 wx1Var = this.a;
        wx1Var.e6(dg2Var, false, false, f, f2, true, false, false);
        wx1Var.E0.getClass();
        wx1Var.Sc(RecyclerView.U(dg2Var));
    }

    @Override // wf2
    public final boolean w0(long j) {
        TLRPC.ChatFull P0;
        wx1 wx1Var = this.a;
        TLRPC.Chat chat = wx1Var.e;
        if (chat == null || fh2.V(chat)) {
            return false;
        }
        cq7 messagesController = wx1Var.getMessagesController();
        long j2 = wx1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && O0 != null && O0.creator) {
            return true;
        }
        jv6 jv6Var = (jv6) messagesController.v1.f(j2);
        if (jv6Var == null && (P0 = messagesController.P0(j2)) != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) jv6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override // wf2
    public final void w1() {
        z6c z6cVar;
        wx1 wx1Var = this.a;
        if (wx1Var.q1 == null || wx1Var.getParentActivity() == null) {
            return;
        }
        Context context = wx1Var.q1.getContext();
        z6cVar = ((e) wx1Var).resourceProvider;
        eq5.V0(context, wx1Var, z6cVar, null);
    }

    @Override // wf2
    public final boolean x1(co coVar) {
        TLRPC.InputStickerSet m1;
        int i;
        wx1 wx1Var = this.a;
        if (!wx1Var.getMessagesController().S3() && coVar != null && !coVar.standard) {
            long documentId = coVar.getDocumentId();
            TLRPC.Document document = coVar.document;
            if (document == null) {
                i = ((e) wx1Var).currentAccount;
                document = rn.e(i, documentId);
            }
            if (document != null && (m1 = qh7.m1(document)) != null) {
                i57.e0(yuc.w0).o0(m1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(m1);
                m54 m54Var = new m54(wx1Var, wx1Var.getParentActivity(), wx1Var.Ma, arrayList);
                e54 e54Var = m54Var.o1;
                e54Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(e54Var);
                e54Var.r = imageReceiver;
                if (e54Var.d) {
                    imageReceiver.H();
                }
                e54Var.s = true;
                e54Var.w.f(true, 1.0f);
                e54Var.r.Y(tz5.b(document), "140_140", tz5.c(mk4.y(document.thumbs, 90, false, null, false), document), "140_140", fw3.d(document.thumbs, d7c.g6, 0.2f, true), 0L, null, null, 0);
                e54Var.r.l0(7);
                ImageReceiver imageReceiver2 = e54Var.r;
                imageReceiver2.y0 = true;
                imageReceiver2.x0 = true;
                imageReceiver2.L(1);
                ImageReceiver imageReceiver3 = e54Var.r;
                imageReceiver3.A0 = true;
                imageReceiver3.o0(e54Var);
                boolean d8 = wx1Var.d8();
                m54Var.j0 = d8;
                m54Var.h = d8;
                wx1Var.showDialog(m54Var);
                return true;
            }
        }
        return false;
    }

    @Override // wf2
    public final void y(dg2 dg2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        tz5 b;
        String str2;
        boolean isEmpty = TextUtils.isEmpty(str);
        wx1 wx1Var = this.a;
        if (!isEmpty) {
            k31.u(wx1Var.getParentActivity(), "https://" + wx1Var.getMessagesController().S2 + "/nft/" + str);
            return;
        }
        i = ((e) wx1Var).currentAccount;
        n19 n19Var = new n19(wx1Var, i, user, null, null, wx1Var.Ma);
        dg2Var.getLocationOnScreen(new int[2]);
        n19Var.p2 = dg2Var.getNameStatusX();
        n19Var.q2 = dg2Var.getNameStatusY();
        n19Var.t2 = dg2Var.getScaleX();
        n19Var.r2 = dg2Var.getLeft();
        n19Var.s2 = dg2Var.getTop();
        n19Var.u2 = dg2Var;
        int f = lvc.f(user);
        if (f < 7) {
            n19Var.o2 = Integer.valueOf(wx1Var.getThemedColor(d7c.l8[f]));
        } else {
            i2 = ((e) wx1Var).currentAccount;
            tp7 tp7Var = cq7.w1(i2).K3;
            sp7 d = tp7Var != null ? tp7Var.d(f) : null;
            n19Var.o2 = d != null ? Integer.valueOf(d.f()) : null;
        }
        pn pnVar = dg2Var.Pa;
        if (pnVar != null && (pnVar.f[0] instanceof rn)) {
            n19Var.t2 *= 0.95f;
            if (document != null) {
                yg0 yg0Var = new yg0(wx1Var.getParentActivity());
                jzb d2 = fw3.d(document.thumbs, d7c.g6, 0.2f, false);
                TLRPC.PhotoSize y = mk4.y(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = tz5.b(document);
                    if (d2 != null) {
                        d2.d = 512;
                        d2.e = 512;
                    }
                    str2 = "160_160_g";
                } else {
                    if (d2 != null && qh7.U2(document, false)) {
                        d2.d = 512;
                        d2.e = 512;
                    }
                    b = tz5.b(document);
                    str2 = "160_160";
                }
                tz5 tz5Var = b;
                String str3 = str2;
                yg0Var.setLayerNum(7);
                yg0Var.setRoundRadius(cn.M(4.0f));
                yg0Var.k(tz5Var, str3, tz5.c(y, document), "140_140", d2, document);
                if (qh7.N4(document)) {
                    Integer num = n19Var.o2;
                    yg0Var.setColorFilter(new PorterDuffColorFilter(num != null ? num.intValue() : wx1Var.getThemedColor(d7c.p6), PorterDuff.Mode.SRC_IN));
                    n19Var.w2 = qh7.m1(document);
                } else {
                    n19Var.w2 = qh7.m1(document);
                }
                n19Var.v2 = yg0Var;
                n19Var.y2 = true;
            }
        }
        wx1Var.showDialog(n19Var);
    }

    @Override // wf2
    public final void z(dg2 dg2Var) {
        qh7 messageObject;
        if (dg2Var == null || (messageObject = dg2Var.getMessageObject()) == null || messageObject.k == null) {
            return;
        }
        int i1 = messageObject.i1();
        wx1 wx1Var = this.a;
        if (wx1Var.Fc == i1 && wx1Var.Gc == 7) {
            return;
        }
        TLRPC.InputPeer n1 = wx1Var.getMessagesController().n1(qh7.E0(messageObject.k));
        TLMethod_messages_getRichMessage tLMethod_messages_getRichMessage = new TLMethod_messages_getRichMessage();
        tLMethod_messages_getRichMessage.peer = n1;
        tLMethod_messages_getRichMessage.id = i1;
        j31 j31Var = wx1Var.Jc;
        if (j31Var != null) {
            j31Var.a(true);
            wx1Var.Jc = null;
        }
        int[] iArr = new int[1];
        bt1 bt1Var = new bt1(wx1Var, i1, dg2Var, (byte) 2);
        bt1Var.b = new bl1(wx1Var, iArr, (byte) 14);
        wx1Var.Jc = bt1Var;
        bt1Var.d();
        iArr[0] = wx1Var.getConnectionsManager().sendRequestTyped(tLMethod_messages_getRichMessage, new oc((byte) 0), new op1(wx1Var, bt1Var, iArr, dg2Var, messageObject, (byte) 2));
    }

    @Override // wf2
    public final void z0(dg2 dg2Var, boolean z) {
        e(dg2Var, z, true, false);
    }
}
