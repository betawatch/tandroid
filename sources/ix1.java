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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ix1 implements xf2 {
    public final /* synthetic */ yx1 a;

    public ix1(yx1 yx1Var) {
        this.a = yx1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x04ff, code lost:
    
        if (r12.paid_reactions_available == false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0505, code lost:
    
        if (r10.isEmpty() != false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x0540, code lost:
    
        if (r6.f != null) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0548, code lost:
    
        if (hh2.p0(r6.e) == false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x054e, code lost:
    
        if (r10.isEmpty() != false) goto L161;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x06a5  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x06d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x06df  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x082b A[LOOP:2: B:227:0x0829->B:228:0x082b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x088f  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x08a9  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0935  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x07c6  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x04cf  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r11v53 */
    @Override // xf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A(eg2 eg2Var, TLRPC.TodoItem todoItem) {
        hec hecVar;
        TLRPC.TodoItem todoItem2;
        final int i;
        TLRPC.TodoCompletion todoCompletion;
        fi7 fi7Var;
        boolean z;
        String str;
        final ?? r11;
        hec hecVar2;
        yx1 yx1Var;
        hec hecVar3;
        int i2;
        fi7 fi7Var2;
        boolean z2;
        h8c h8cVar;
        boolean z3;
        boolean z4;
        boolean z5;
        fi7 fi7Var3;
        ArrayList arrayList;
        ArrayList arrayList2;
        g76 g76Var;
        io1 io1Var;
        h8c h8cVar2;
        kec kecVar;
        ViewGroup viewGroup;
        yx1 yx1Var2;
        boolean z6;
        ko0 ko0Var;
        int size;
        int i3;
        ViewGroup viewGroup2;
        kec kecVar2;
        boolean z7;
        TLRPC.User user;
        TLRPC.User user2;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        String str2;
        boolean z8;
        final byte b;
        String str3;
        Calendar calendar;
        int i4;
        int i5;
        final yx1 yx1Var3 = this.a;
        if (yx1Var3.getParentActivity() != null && yx1Var3.getParentActivity() != null) {
            ws5 ws5Var = yx1Var3.Q1;
            if (ws5Var != null && ws5Var.c0) {
                ws5Var.f(true);
            }
            vv1 vv1Var = yx1Var3.U1;
            if (vv1Var != null && vv1Var.c0) {
                vv1Var.f(true);
            }
            fi7 primaryMessageObject = eg2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia q1 = fi7.q1(primaryMessageObject);
            if (primaryMessageObject != null && (q1 instanceof TLRPC.TL_messageMediaToDo)) {
                yx1Var3.z5 = primaryMessageObject;
                yx1Var3.A5 = null;
                final kec kecVar3 = new kec(yx1Var3.getParentActivity(), yx1Var3.getResourceProvider());
                final int i6 = todoItem.id;
                kecVar3.O = eg2Var;
                kecVar3.S = i6;
                fi7 messageObject = eg2Var.getMessageObject();
                kecVar3.K = messageObject;
                kecVar3.L = messageObject != null && messageObject.a4();
                eg2 eg2Var2 = kecVar3.O;
                hec hecVar4 = kecVar3.c;
                if (eg2Var2 != null) {
                    kecVar3.P = yx1Var3.X9 - cn.M(4.0f);
                    kecVar3.Q = eg2Var.h;
                    if (eg2Var.getParent() instanceof View) {
                        View view = (View) eg2Var.getParent();
                        kecVar3.P = view.getY() + kecVar3.P;
                        kecVar3.Q = view.getY() + kecVar3.Q;
                    }
                    int width = kecVar3.O.getWidth();
                    int height = kecVar3.O.getHeight();
                    kecVar3.O.getHeight();
                    iec iecVar = new iec(kecVar3, kecVar3.getContext(), hwc.w0, kecVar3.O.getResourcesProvider(), i6, width, height);
                    kecVar3.M = iecVar;
                    kecVar3.O.r0(iecVar);
                    kecVar3.M.s0(kecVar3.O);
                    kecVar3.M.setDelegate(new jec(kecVar3));
                    iec iecVar2 = kecVar3.M;
                    fi7 fi7Var4 = kecVar3.K;
                    ai7 currentMessagesGroup = kecVar3.O.getCurrentMessagesGroup();
                    eg2 eg2Var3 = kecVar3.O;
                    iecVar2.M3(fi7Var4, currentMessagesGroup, eg2Var3.I, eg2Var3.H, eg2Var3.J, false);
                    hecVar4.addView(kecVar3.M, new FrameLayout.LayoutParams(kecVar3.O.getWidth(), height, 51));
                    jz8 jz8Var = new jz8(kecVar3.getContext(), hwc.w0, kecVar3.O.getResourcesProvider(), width, height, (byte) 1);
                    kecVar3.N = jz8Var;
                    kecVar3.O.t0(jz8Var);
                    kecVar3.O.r0(kecVar3.N);
                    kecVar3.N.s0(kecVar3.O);
                    kecVar3.N.setDelegate(new cyf((byte) 28));
                    jz8 jz8Var2 = kecVar3.N;
                    fi7 fi7Var5 = kecVar3.K;
                    ai7 currentMessagesGroup2 = kecVar3.O.getCurrentMessagesGroup();
                    eg2 eg2Var4 = kecVar3.O;
                    jz8Var2.M3(fi7Var5, currentMessagesGroup2, eg2Var4.I, eg2Var4.H, eg2Var4.J, false);
                    hecVar4.addView(kecVar3.N, new FrameLayout.LayoutParams(kecVar3.O.getWidth(), height, 51));
                }
                gu1 gu1Var = kecVar3.e;
                gu1Var.bringToFront();
                hec hecVar5 = kecVar3.d;
                hecVar5.bringToFront();
                kecVar3.h.bringToFront();
                gu1Var.w(false);
                h8c h8cVar3 = kecVar3.a;
                g76 I = g76.I(hecVar4, h8cVar3, null);
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) fi7.q1(kecVar3.K);
                int i7 = 0;
                while (true) {
                    hecVar = hecVar4;
                    if (i7 >= tL_messageMediaToDo.todo.list.size()) {
                        todoItem2 = null;
                        i = -1;
                        break;
                    }
                    if (tL_messageMediaToDo.todo.list.get(i7).id == i6) {
                        todoItem2 = tL_messageMediaToDo.todo.list.get(i7);
                        i = i7;
                        break;
                    }
                    i7++;
                    hecVar4 = hecVar;
                }
                int i8 = 0;
                while (true) {
                    if (i8 >= tL_messageMediaToDo.completions.size()) {
                        todoCompletion = null;
                        break;
                    }
                    if (tL_messageMediaToDo.completions.get(i8).id == i6) {
                        todoCompletion = tL_messageMediaToDo.completions.get(i8);
                        break;
                    }
                    i8++;
                }
                if (!kecVar3.K.q()) {
                    fi7Var = primaryMessageObject;
                    z = false;
                    str = null;
                } else if (todoCompletion != null) {
                    long j = todoCompletion.date * 1000;
                    try {
                        calendar = Calendar.getInstance();
                        i4 = calendar.get(6);
                        i5 = calendar.get(1);
                        calendar.setTimeInMillis(j);
                        fi7Var = primaryMessageObject;
                    } catch (Exception e) {
                        e = e;
                        fi7Var = primaryMessageObject;
                    }
                    try {
                        int i9 = calendar.get(6);
                        int i10 = calendar.get(1);
                        str3 = (i9 == i4 && i5 == i10) ? xo6.a0(null, null, 2131743525, xo6.D0().o0().format(new Date(j))) : (i9 + 1 == i4 && i5 == i10) ? xo6.a0(null, null, 2131743524, xo6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? xo6.a0(null, null, 2131743526, xo6.D0().p0().format(new Date(j)), xo6.D0().o0().format(new Date(j))) : xo6.a0(null, null, 2131743526, xo6.D0().B0().format(new Date(j)), xo6.D0().o0().format(new Date(j)));
                        b = 1;
                    } catch (Exception e2) {
                        e = e2;
                        b = 1;
                        tk4.g(e, true);
                        str3 = "LOC_ERR";
                        I.p(14, -1, str3);
                        I.k();
                        str = null;
                        z = false;
                        I.b(R.drawable.msg_cancel, xo6.M0(2131743496, null), new Runnable() { // from class: dec
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                int i11 = i6;
                                yx1 yx1Var4 = yx1Var3;
                                kec kecVar4 = kecVar3;
                                switch (b2) {
                                    case 0:
                                        xy8 xy8Var = new xy8(yx1Var4);
                                        xy8Var.A0(fi7.q1(kecVar4.K), false, i11);
                                        xy8Var.i0 = new l9a(kecVar4, yx1Var4, (byte) 17);
                                        yx1Var4.presentFragment(xy8Var);
                                        kecVar4.b(false);
                                        break;
                                    case 1:
                                        if (yx1Var4.b8()) {
                                            Toast.makeText(kecVar4.getContext(), xo6.M0(2131748129, null), 1).show();
                                        } else {
                                            iec iecVar3 = kecVar4.M;
                                            iecVar3.f4(iecVar3.i2(i11), false);
                                        }
                                        kecVar4.b(true);
                                        break;
                                    default:
                                        if (yx1Var4.b8()) {
                                            Toast.makeText(kecVar4.getContext(), xo6.M0(2131748129, null), 1).show();
                                        } else {
                                            iec iecVar4 = kecVar4.M;
                                            iecVar4.f4(iecVar4.i2(i11), false);
                                        }
                                        kecVar4.b(true);
                                        break;
                                }
                            }
                        }, false);
                        byte b2 = 16;
                        if (todoItem2 == null) {
                        }
                        if (kecVar3.K.u(yx1Var3.e)) {
                        }
                        yx1Var = yx1Var3;
                        hecVar3 = hecVar;
                        i2 = 51;
                        I.W(l8c.q1(0.06f, l8c.u0(l8c.y8, h8cVar3)));
                        no0 k = fie.k(h8cVar3);
                        ko0 ko0Var2 = kecVar3.J;
                        I.T(ko0Var2, k, r11);
                        I.b0();
                        ViewGroup viewGroup3 = I.H;
                        kecVar3.U = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        kecVar3.U.setPivotY(0.0f);
                        hec hecVar6 = hecVar2;
                        hecVar6.addView(kecVar3.U, mgf.e(-2, -2, i2));
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        yx1Var.P6(fi7Var, arrayList3, arrayList4, arrayList5);
                        io1 io1Var2 = new io1(yx1Var, (byte) 11);
                        fi7Var2 = kecVar3.K;
                        ArrayList arrayList6 = yx1Var.getMediaDataController().n;
                        if (yx1Var.B()) {
                        }
                        if (fi7Var2.w3()) {
                        }
                        if (!z2) {
                        }
                        if (yx1Var.e != null) {
                        }
                        if (!z2) {
                        }
                        z5 = false;
                        TLRPC.User user3 = yx1Var.f;
                        if (user3 == null) {
                        }
                        g76 J = g76.J(hecVar3, yx1Var.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList3.size();
                        i3 = 0;
                        while (i3 < size) {
                        }
                        g76Var.W(l8c.q1(0.06f, l8c.u0(l8c.y8, h8cVar2)));
                        g76Var.T(ko0Var, fie.k(h8cVar2), false);
                        g76Var.b0();
                        ViewGroup viewGroup4 = g76Var.H;
                        kecVar.W = viewGroup4;
                        viewGroup4.setPivotX(0.0f);
                        kecVar.W.setPivotY(0.0f);
                        viewGroup.addView(kecVar.W, mgf.e(-2, -2, 51));
                        viewGroup2 = kecVar.W;
                        if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        kecVar2.e();
                        kecVar2.g0 = new qw1(this, (byte) 5);
                        kecVar2.show();
                        return z7;
                    }
                    I.p(14, -1, str3);
                    I.k();
                    str = null;
                    z = false;
                    I.b(R.drawable.msg_cancel, xo6.M0(2131743496, null), new Runnable() { // from class: dec
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b;
                            int i11 = i6;
                            yx1 yx1Var4 = yx1Var3;
                            kec kecVar4 = kecVar3;
                            switch (b22) {
                                case 0:
                                    xy8 xy8Var = new xy8(yx1Var4);
                                    xy8Var.A0(fi7.q1(kecVar4.K), false, i11);
                                    xy8Var.i0 = new l9a(kecVar4, yx1Var4, (byte) 17);
                                    yx1Var4.presentFragment(xy8Var);
                                    kecVar4.b(false);
                                    break;
                                case 1:
                                    if (yx1Var4.b8()) {
                                        Toast.makeText(kecVar4.getContext(), xo6.M0(2131748129, null), 1).show();
                                    } else {
                                        iec iecVar3 = kecVar4.M;
                                        iecVar3.f4(iecVar3.i2(i11), false);
                                    }
                                    kecVar4.b(true);
                                    break;
                                default:
                                    if (yx1Var4.b8()) {
                                        Toast.makeText(kecVar4.getContext(), xo6.M0(2131748129, null), 1).show();
                                    } else {
                                        iec iecVar4 = kecVar4.M;
                                        iecVar4.f4(iecVar4.i2(i11), false);
                                    }
                                    kecVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                } else {
                    fi7Var = primaryMessageObject;
                    z = false;
                    str = null;
                    final byte b3 = 2;
                    I.b(R.drawable.msg_select, xo6.M0(2131743533, null), new Runnable() { // from class: dec
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b3;
                            int i11 = i6;
                            yx1 yx1Var4 = yx1Var3;
                            kec kecVar4 = kecVar3;
                            switch (b22) {
                                case 0:
                                    xy8 xy8Var = new xy8(yx1Var4);
                                    xy8Var.A0(fi7.q1(kecVar4.K), false, i11);
                                    xy8Var.i0 = new l9a(kecVar4, yx1Var4, (byte) 17);
                                    yx1Var4.presentFragment(xy8Var);
                                    kecVar4.b(false);
                                    break;
                                case 1:
                                    if (yx1Var4.b8()) {
                                        Toast.makeText(kecVar4.getContext(), xo6.M0(2131748129, null), 1).show();
                                    } else {
                                        iec iecVar3 = kecVar4.M;
                                        iecVar3.f4(iecVar3.i2(i11), false);
                                    }
                                    kecVar4.b(true);
                                    break;
                                default:
                                    if (yx1Var4.b8()) {
                                        Toast.makeText(kecVar4.getContext(), xo6.M0(2131748129, null), 1).show();
                                    } else {
                                        iec iecVar4 = kecVar4.M;
                                        iecVar4.f4(iecVar4.i2(i11), false);
                                    }
                                    kecVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                }
                byte b22 = 16;
                if (todoItem2 == null) {
                    I.b(R.drawable.menu_reply, xo6.M0(2131743517, str), new fpb(kecVar3, yx1Var3, todoItem2, b22), z);
                    if (fi7.E0(kecVar3.K.k) < 0) {
                        pq7 v1 = pq7.v1(kecVar3.K.K1);
                        String q = km3.q(v1.e2(fi7.E0(kecVar3.K.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(v1.S2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            StringBuilder sb2 = new StringBuilder("c/");
                            hecVar2 = hecVar5;
                            sb2.append(-fi7.E0(kecVar3.K.k));
                            q = sb2.toString();
                        } else {
                            hecVar2 = hecVar5;
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(kecVar3.K.i1());
                        sb.append("?task=");
                        sb.append(todoItem2.id);
                        String sb3 = sb.toString();
                        str2 = null;
                        z8 = false;
                        I.b(R.drawable.msg_link, xo6.M0(2131751685, null), new y9c((Object) kecVar3, (Object) sb3, (byte) 5), false);
                    } else {
                        hecVar2 = hecVar5;
                        str2 = null;
                        z8 = false;
                    }
                    I.b(R.drawable.msg_copy, xo6.M0(2131751690, str2), new y9c((Object) kecVar3, (Object) todoItem2, (byte) 6), z8);
                    r11 = z8;
                } else {
                    r11 = z;
                    hecVar2 = hecVar5;
                }
                if (kecVar3.K.u(yx1Var3.e)) {
                    I.b(R.drawable.msg_edit, xo6.M0(2131743520, null), new Runnable() { // from class: dec
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b222 = r11;
                            int i11 = i;
                            yx1 yx1Var4 = yx1Var3;
                            kec kecVar4 = kecVar3;
                            switch (b222) {
                                case 0:
                                    xy8 xy8Var = new xy8(yx1Var4);
                                    xy8Var.A0(fi7.q1(kecVar4.K), false, i11);
                                    xy8Var.i0 = new l9a(kecVar4, yx1Var4, (byte) 17);
                                    yx1Var4.presentFragment(xy8Var);
                                    kecVar4.b(false);
                                    break;
                                case 1:
                                    if (yx1Var4.b8()) {
                                        Toast.makeText(kecVar4.getContext(), xo6.M0(2131748129, null), 1).show();
                                    } else {
                                        iec iecVar3 = kecVar4.M;
                                        iecVar3.f4(iecVar3.i2(i11), false);
                                    }
                                    kecVar4.b(true);
                                    break;
                                default:
                                    if (yx1Var4.b8()) {
                                        Toast.makeText(kecVar4.getContext(), xo6.M0(2131748129, null), 1).show();
                                    } else {
                                        iec iecVar4 = kecVar4.M;
                                        iecVar4.f4(iecVar4.i2(i11), false);
                                    }
                                    kecVar4.b(true);
                                    break;
                            }
                        }
                    }, r11);
                    if (tL_messageMediaToDo.todo.list.size() > 1) {
                        yx1Var = yx1Var3;
                        hecVar3 = hecVar;
                        i2 = 51;
                        I.b(R.drawable.msg_delete, xo6.M0(2131743521, null), new qxa((Object) kecVar3, (Object) tL_messageMediaToDo, i6, (Object) yx1Var, (byte) 15), r11);
                        I.W(l8c.q1(0.06f, l8c.u0(l8c.y8, h8cVar3)));
                        no0 k2 = fie.k(h8cVar3);
                        ko0 ko0Var22 = kecVar3.J;
                        I.T(ko0Var22, k2, r11);
                        I.b0();
                        ViewGroup viewGroup32 = I.H;
                        kecVar3.U = viewGroup32;
                        viewGroup32.setPivotX(0.0f);
                        kecVar3.U.setPivotY(0.0f);
                        hec hecVar62 = hecVar2;
                        hecVar62.addView(kecVar3.U, mgf.e(-2, -2, i2));
                        ArrayList arrayList32 = new ArrayList();
                        ArrayList arrayList42 = new ArrayList();
                        ArrayList arrayList52 = new ArrayList();
                        yx1Var.P6(fi7Var, arrayList32, arrayList42, arrayList52);
                        io1 io1Var22 = new io1(yx1Var, (byte) 11);
                        fi7Var2 = kecVar3.K;
                        ArrayList arrayList62 = yx1Var.getMediaDataController().n;
                        z2 = yx1Var.B() && !yx1Var.b8() && yx1Var.f == null && fi7Var2.F2() && !((hh2.T(yx1Var.e) && !yx1Var.e.megagroup) || hh2.p0(yx1Var.e) || arrayList62.isEmpty() || !fi7Var2.k.reactions.can_see_list || fi7Var2.w4());
                        if (fi7Var2.w3()) {
                            h8cVar = h8cVar3;
                            TLRPC.ChatFull O0 = yx1Var.getMessagesController().O0(-fi7Var2.d1());
                            if (O0 != null) {
                                if (!yx1Var.B()) {
                                    if (yx1Var.k4 != 5) {
                                        if (!yx1Var.b8()) {
                                            if (fi7Var2.o4()) {
                                                if (O0.available_reactions instanceof TLRPC.TL_chatReactionsNone) {
                                                }
                                            }
                                        }
                                    }
                                }
                                z3 = false;
                            }
                            z3 = true;
                        } else {
                            h8cVar = h8cVar3;
                            if (!fi7Var2.w4() && yx1Var.k4 != 5 && !yx1Var.B() && !yx1Var.b8() && fi7Var2.o4()) {
                                if ((r12 = yx1Var.x8) != null) {
                                }
                            }
                            z3 = false;
                        }
                        z4 = (!z2 || yx1Var.b8() || yx1Var.e == null || !fi7Var2.a4() || !fi7Var2.B4() || fi7Var2.k3() || fi7Var2.z4() || fi7Var2.y4() || fi7Var2.k.media_unread || fi7Var2.R4() || ConnectionsManager.getInstance(yx1Var.getCurrentAccount()).getCurrentTime() - fi7Var2.k.date >= yx1Var.getMessagesController().r4.d1.f() || (!hh2.n0(yx1Var.e) && hh2.T(yx1Var.e)) || (chatFull = yx1Var.x8) == null || chatFull.participants_count > yx1Var.getMessagesController().r4.c1.f() || (fi7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || yx1Var.k4 == 3 || !fi7Var2.z() || hh2.p0(yx1Var.e)) ? false : true;
                        if (yx1Var.e != null && !fi7Var2.Z3() && hh2.p0(yx1Var.e) && hh2.A(yx1Var.getCurrentAccount(), yx1Var.e, 24)) {
                            long j2 = yx1Var.e.linked_monoforum_id;
                            fi7Var2.d1();
                        }
                        if (!z2 && yx1Var.e == null && yx1Var.h == null && (user = yx1Var.f) != null && !uwc.D(user) && !uwc.B(yx1Var.f) && !uwc.u(yx1Var.f)) {
                            user2 = yx1Var.f;
                            if (!user2.bot && !uwc.C(user2.id) && (((userFull = yx1Var.y8) == null || !userFull.read_dates_private) && !yx1Var.b8() && fi7Var2.a4() && fi7Var2.B4() && !fi7Var2.k3() && !fi7Var2.z4() && !fi7Var2.y4() && !fi7Var2.k.media_unread && !fi7Var2.R4() && yx1Var.getConnectionsManager().getCurrentTime() - fi7Var2.k.date < yx1Var.getMessagesController().r4.e1.f() && !(fi7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                                z5 = true;
                                TLRPC.User user32 = yx1Var.f;
                                boolean z9 = ((user32 == null && (uwc.B(user32) || uwc.u(yx1Var.f))) || yx1Var.b8() || !fi7Var2.j3() || (fi7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                                g76 J2 = g76.J(hecVar3, yx1Var.getResourceProvider(), null, !z2 || z4);
                                if (z4) {
                                    oj7 oj7Var = new oj7(kecVar3.getContext(), yx1Var.getCurrentAccount(), fi7Var2, yx1Var.e);
                                    FrameLayout frameLayout = new FrameLayout(kecVar3.getContext());
                                    frameLayout.addView(oj7Var, mgf.c(36.0f, -1));
                                    io1Var = io1Var22;
                                    g76 M = J2.M();
                                    c8 c8Var = new c8(0, kecVar3.a, kecVar3.getContext(), true, false);
                                    c8Var.setItemHeight(44);
                                    fi7Var3 = fi7Var2;
                                    c8Var.k(xo6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                                    c8Var.getTextView().setPadding(xo6.a0 ? 0 : cn.M(40.0f), 0, xo6.a0 ? cn.M(40.0f) : 0, 0);
                                    FrameLayout frameLayout2 = new FrameLayout(kecVar3.getContext());
                                    LinearLayout linearLayout = new LinearLayout(kecVar3.getContext());
                                    h8c h8cVar4 = h8cVar;
                                    n9c.h(l8c.A8, h8cVar4, linearLayout);
                                    linearLayout.setOrientation(1);
                                    yx1Var2 = yx1Var;
                                    uo9 a = oj7Var.a();
                                    frameLayout2.addView(c8Var);
                                    linearLayout.addView(frameLayout2);
                                    z6 = z3;
                                    linearLayout.addView(new l8(kecVar3.getContext(), h8cVar4), mgf.o(-1, 8));
                                    frameLayout2.setOnClickListener(new fz8(J2, (byte) 1));
                                    arrayList = arrayList42;
                                    arrayList2 = arrayList52;
                                    gec gecVar = new gec(kecVar3, oj7Var, yx1Var2, a, linearLayout, J2, M);
                                    g76Var = J2;
                                    kecVar = kecVar3;
                                    oj7Var.setOnClickListener(gecVar);
                                    linearLayout.addView(a, mgf.o(-1, -2));
                                    M.q(linearLayout);
                                    g76Var.q(frameLayout);
                                    g76Var.k();
                                    h8cVar2 = h8cVar4;
                                    ko0Var = ko0Var22;
                                    viewGroup = hecVar62;
                                } else {
                                    fi7Var3 = fi7Var2;
                                    arrayList = arrayList42;
                                    arrayList2 = arrayList52;
                                    g76Var = J2;
                                    io1Var = io1Var22;
                                    h8cVar2 = h8cVar;
                                    kecVar = kecVar3;
                                    viewGroup = hecVar62;
                                    yx1Var2 = yx1Var;
                                    z6 = z3;
                                    ko0Var = ko0Var22;
                                    if (z5) {
                                        g76Var.r(new ij7(kecVar.getContext(), 0, fi7Var3, new cec(kecVar, (byte) 0), kecVar.a), mgf.o(-1, 36));
                                        g76Var.k();
                                    } else if (z9) {
                                        g76Var.r(new ij7(kecVar.getContext(), 1, fi7Var3, new cec(kecVar, (byte) 2), kecVar.a), mgf.o(-1, 36));
                                        g76Var.k();
                                    }
                                }
                                size = arrayList32.size();
                                i3 = 0;
                                while (i3 < size) {
                                    g76Var.b(((Integer) arrayList32.get(i3)).intValue(), (CharSequence) arrayList.get(i3), new fec((Object) kecVar, (Object) io1Var, ((Integer) arrayList2.get(i3)).intValue(), (byte) 0), false);
                                    i3++;
                                    arrayList32 = arrayList32;
                                }
                                g76Var.W(l8c.q1(0.06f, l8c.u0(l8c.y8, h8cVar2)));
                                g76Var.T(ko0Var, fie.k(h8cVar2), false);
                                g76Var.b0();
                                ViewGroup viewGroup42 = g76Var.H;
                                kecVar.W = viewGroup42;
                                viewGroup42.setPivotX(0.0f);
                                kecVar.W.setPivotY(0.0f);
                                viewGroup.addView(kecVar.W, mgf.e(-2, -2, 51));
                                viewGroup2 = kecVar.W;
                                if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup2).setOnSizeChangedListener(new jzb((Object) kecVar, (byte) 8));
                                    kecVar.W.setOnTouchListener(new c7(kecVar, (byte) 16));
                                }
                                if (z6) {
                                    yx1 yx1Var4 = yx1Var2;
                                    bm9 bm9Var = new bm9((yx1Var2.getUserConfig().e() > yx1Var2.a() ? 1 : (yx1Var2.getUserConfig().e() == yx1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, yx1Var2.getCurrentAccount(), kecVar.a, kecVar.getContext(), yx1Var4);
                                    bm9Var.a = true;
                                    bm9Var.setPadding(cn.M(4.0f) + (xo6.a0 ? 0 : 24), cn.M(4.0f), cn.M(4.0f) + (xo6.a0 ? 24 : 0), cn.M(22.0f));
                                    kecVar2 = kecVar;
                                    fi7 fi7Var6 = fi7Var3;
                                    bm9Var.setDelegate(new omd(kecVar2, yx1Var4, fi7Var6, bm9Var, false, (byte) 17));
                                    kecVar2.T = bm9Var;
                                    viewGroup.addView(bm9Var, mgf.e(-2, (int) ((bm9Var.getTopOffset() / cn.p) + 52.0f + 22.0f), 51));
                                    z7 = true;
                                    bm9Var.m(fi7Var6, yx1Var4.x8, true);
                                    kecVar2.T.setTransitionProgress(1.0f);
                                } else {
                                    kecVar2 = kecVar;
                                    z7 = true;
                                }
                                kecVar2.e();
                                kecVar2.g0 = new qw1(this, (byte) 5);
                                kecVar2.show();
                                return z7;
                            }
                        }
                        z5 = false;
                        TLRPC.User user322 = yx1Var.f;
                        if (user322 == null) {
                        }
                        g76 J22 = g76.J(hecVar3, yx1Var.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList32.size();
                        i3 = 0;
                        while (i3 < size) {
                        }
                        g76Var.W(l8c.q1(0.06f, l8c.u0(l8c.y8, h8cVar2)));
                        g76Var.T(ko0Var, fie.k(h8cVar2), false);
                        g76Var.b0();
                        ViewGroup viewGroup422 = g76Var.H;
                        kecVar.W = viewGroup422;
                        viewGroup422.setPivotX(0.0f);
                        kecVar.W.setPivotY(0.0f);
                        viewGroup.addView(kecVar.W, mgf.e(-2, -2, 51));
                        viewGroup2 = kecVar.W;
                        if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        kecVar2.e();
                        kecVar2.g0 = new qw1(this, (byte) 5);
                        kecVar2.show();
                        return z7;
                    }
                }
                yx1Var = yx1Var3;
                hecVar3 = hecVar;
                i2 = 51;
                I.W(l8c.q1(0.06f, l8c.u0(l8c.y8, h8cVar3)));
                no0 k22 = fie.k(h8cVar3);
                ko0 ko0Var222 = kecVar3.J;
                I.T(ko0Var222, k22, r11);
                I.b0();
                ViewGroup viewGroup322 = I.H;
                kecVar3.U = viewGroup322;
                viewGroup322.setPivotX(0.0f);
                kecVar3.U.setPivotY(0.0f);
                hec hecVar622 = hecVar2;
                hecVar622.addView(kecVar3.U, mgf.e(-2, -2, i2));
                ArrayList arrayList322 = new ArrayList();
                ArrayList arrayList422 = new ArrayList();
                ArrayList arrayList522 = new ArrayList();
                yx1Var.P6(fi7Var, arrayList322, arrayList422, arrayList522);
                io1 io1Var222 = new io1(yx1Var, (byte) 11);
                fi7Var2 = kecVar3.K;
                ArrayList arrayList622 = yx1Var.getMediaDataController().n;
                if (yx1Var.B()) {
                }
                if (fi7Var2.w3()) {
                }
                if (!z2) {
                }
                if (yx1Var.e != null) {
                    long j22 = yx1Var.e.linked_monoforum_id;
                    fi7Var2.d1();
                }
                if (!z2) {
                    user2 = yx1Var.f;
                    if (!user2.bot) {
                        z5 = true;
                        TLRPC.User user3222 = yx1Var.f;
                        if (user3222 == null) {
                        }
                        g76 J222 = g76.J(hecVar3, yx1Var.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList322.size();
                        i3 = 0;
                        while (i3 < size) {
                        }
                        g76Var.W(l8c.q1(0.06f, l8c.u0(l8c.y8, h8cVar2)));
                        g76Var.T(ko0Var, fie.k(h8cVar2), false);
                        g76Var.b0();
                        ViewGroup viewGroup4222 = g76Var.H;
                        kecVar.W = viewGroup4222;
                        viewGroup4222.setPivotX(0.0f);
                        kecVar.W.setPivotY(0.0f);
                        viewGroup.addView(kecVar.W, mgf.e(-2, -2, 51));
                        viewGroup2 = kecVar.W;
                        if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        kecVar2.e();
                        kecVar2.g0 = new qw1(this, (byte) 5);
                        kecVar2.show();
                        return z7;
                    }
                }
                z5 = false;
                TLRPC.User user32222 = yx1Var.f;
                if (user32222 == null) {
                }
                g76 J2222 = g76.J(hecVar3, yx1Var.getResourceProvider(), null, !z2 || z4);
                if (z4) {
                }
                size = arrayList322.size();
                i3 = 0;
                while (i3 < size) {
                }
                g76Var.W(l8c.q1(0.06f, l8c.u0(l8c.y8, h8cVar2)));
                g76Var.T(ko0Var, fie.k(h8cVar2), false);
                g76Var.b0();
                ViewGroup viewGroup42222 = g76Var.H;
                kecVar.W = viewGroup42222;
                viewGroup42222.setPivotX(0.0f);
                kecVar.W.setPivotY(0.0f);
                viewGroup.addView(kecVar.W, mgf.e(-2, -2, 51));
                viewGroup2 = kecVar.W;
                if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z6) {
                }
                kecVar2.e();
                kecVar2.g0 = new qw1(this, (byte) 5);
                kecVar2.show();
                return z7;
            }
        }
        return false;
    }

    @Override // xf2
    public final void A0(eg2 eg2Var, boolean z) {
        e(eg2Var, z, true, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // xf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(eg2 eg2Var) {
        fi7 messageObject;
        TLRPC.MessageReplies messageReplies;
        int i;
        long j;
        ai7 currentMessagesGroup = eg2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (fi7) arrayList.get(0);
                fi7 fi7Var = messageObject;
                messageReplies = fi7Var.k.replies;
                if (messageReplies == null) {
                    i = messageReplies.read_max_id;
                    j = messageReplies.channel_id;
                } else {
                    i = -1;
                    j = 0;
                }
                int i2 = i;
                long j2 = j;
                yx1 yx1Var = this.a;
                yx1Var.wa(yx1Var.e.id, fi7Var, fi7Var.i1(), j2, i2, 0, null);
            }
        }
        messageObject = eg2Var.getMessageObject();
        fi7 fi7Var2 = messageObject;
        messageReplies = fi7Var2.k.replies;
        if (messageReplies == null) {
        }
        int i22 = i;
        long j22 = j;
        yx1 yx1Var2 = this.a;
        yx1Var2.wa(yx1Var2.e.id, fi7Var2, fi7Var2.i1(), j22, i22, 0, null);
    }

    @Override // xf2
    public final void C1(eg2 eg2Var, TLObject tLObject, boolean z) {
        hx5 hx5Var;
        int i;
        int i2;
        hx5 hx5Var2;
        yx1 yx1Var = this.a;
        if (yx1Var.getParentActivity() == null || tLObject == null) {
            return;
        }
        hx5Var = ((e) yx1Var).parentLayout;
        if (hx5Var != null) {
            hx5Var2 = ((e) yx1Var).parentLayout;
            if (((ActionBarLayout) hx5Var2).w()) {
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
            if (hh2.V(z2 ? (TLRPC.Chat) tLObject : null)) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                i = ((e) yx1Var).currentAccount;
                long j = -chat.id;
                long j2 = chat.min ? 0L : chat.access_hash;
                i2 = ((e) yx1Var).currentAccount;
                xi4 xi4Var = new xi4(j, j2, 0, "open_channel", null, "channel_rec", null, ui4.g(i2), Utilities.b.nextLong());
                String i3 = ui4.i(i);
                if (i3 != null) {
                    ui4.e.postRunnable(new oi4(i3, xi4Var, (byte) 0));
                }
            }
            yx1Var.presentFragment(new yx1(bundle));
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, yx1Var.getResourceProvider(), yx1Var.getParentActivity());
        n9c.h(l8c.A8, yx1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        c8 c8Var = new c8(yx1Var.getParentActivity(), false, false);
        c8Var.k(xo6.M0(2131747373, null), R.drawable.msg_channel, null);
        c8Var.setMinimumWidth(j38.p2);
        c8Var.setOnClickListener(new z91(this, (byte) 11));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        c8 c8Var2 = new c8(yx1Var.getParentActivity(), false, false);
        c8Var2.k(xo6.M0(2131746223, null), R.drawable.msg_addbot, null);
        c8Var2.setMinimumWidth(j38.p2);
        c8Var2.setOnClickListener(new b0(this, (TLRPC.Chat) tLObject, eg2Var, (byte) 19));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
        yx1 yx1Var2 = new yx1(bundle);
        yx1Var2.ra = true;
        yx1Var.presentFragmentAsPreviewWithMenu(yx1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
        yx1Var.v5();
    }

    @Override // xf2
    public final void D(eg2 eg2Var, TLRPC.Document document, RectF rectF) {
        if (eg2Var == null || document == null) {
            return;
        }
        yx1 yx1Var = this.a;
        if (yx1Var.getParentLayout() == null || !V1(eg2Var)) {
            return;
        }
        boolean V3 = fi7.V3(document);
        eg2Var.setScrimBlockBounds(rectF);
        g76 K = g76.K(yx1Var, eg2Var);
        K.b(R.drawable.msg_download, xo6.M0(V3 ? 2131745470 : 2131745490, null), new jr1(this, eg2Var, document, (byte) 3), false);
        K.p = new sw1(eg2Var, rectF, (byte) 0);
        K.c0();
    }

    @Override // xf2
    public final void E(eg2 eg2Var) {
        fi7 messageObject = eg2Var.getMessageObject();
        messageObject.k.summarizedOpen = !r1.summarizedOpen;
        messageObject.u6(true);
        yx1 yx1Var = this.a;
        yx1Var.getMessagesStorage().c2(fi7.E0(messageObject.k), messageObject.k);
        yx1Var.getMessagesController().o4.h(messageObject, true, false);
        e(eg2Var, true, false, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v9, types: [org.telegram.tgnet.TLRPC$ChatParticipant] */
    /* JADX WARN: Type inference failed for: r8v0, types: [ix1] */
    @Override // xf2
    public final void E1(eg2 eg2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull O0;
        TLRPC.User currentUser = eg2Var.getCurrentUser();
        yx1 yx1Var = this.a;
        if (!cn.G1(yx1Var.getParentActivity()) || (chat = yx1Var.e) == null || currentUser == null || hh2.V(chat)) {
            return;
        }
        pq7 messagesController = yx1Var.getMessagesController();
        long j = yx1Var.e.id;
        long j2 = currentUser.id;
        mv6 mv6Var = (mv6) messagesController.v1.f(j);
        if (mv6Var == null && (O0 = messagesController.O0(j)) != null && O0.participants != null) {
            for (int i = 0; i < O0.participants.participants.size(); i++) {
                chatParticipant = O0.participants.participants.get(i);
                if (chatParticipant.user_id == j2) {
                    break;
                }
            }
        }
        chatParticipant = (TLObject) mv6Var.f(j2);
        d(eg2Var, chatParticipant);
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x00ff, code lost:
    
        if (km3.n(r5) != r8.p6) goto L77;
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
    @Override // xf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F(eg2 eg2Var, int i, float f, float f2, boolean z) {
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
        TLRPC.Chat N0;
        TLRPC.Message message2;
        TLRPC.MessageReplyHeader messageReplyHeader3;
        TLRPC.MessageReplyHeader messageReplyHeader4;
        TLRPC.Chat N02;
        TLRPC.MessageReplyHeader messageReplyHeader5;
        fi7 fi7Var;
        TLRPC.MessageReplyHeader messageReplyHeader6;
        TLRPC.MessageReplyHeader messageReplyHeader7;
        TLRPC.Message message3;
        TL_stories.StoryItem storyItem;
        a aVar;
        boolean b = b();
        yx1 yx1Var = this.a;
        if (!b && !z) {
            aVar = ((e) yx1Var).actionBar;
            if ((aVar.D() || yx1Var.i8()) && !yx1Var.C9.y(eg2Var.getMessageObject())) {
                yx1Var.Ya(eg2Var, f, f2, !eg2Var.N2(f));
                return;
            }
            return;
        }
        if (uwc.B(yx1Var.f)) {
            X0(eg2Var);
            return;
        }
        fi7 messageObject = eg2Var.getMessageObject();
        if (messageObject != null) {
            if (messageObject.q4() && (storyItem = (message3 = messageObject.k).replyStory) != null) {
                if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    ax2.v(null, 2131744053, d61.b0(yx1Var), R.raw.story_bomb1, 36);
                    return;
                }
                storyItem.dialogId = km3.n(message3.reply_to.peer);
                storyItem.messageId = messageObject.i1();
                storyItem.messageType = 3;
                kqb.b(storyItem, yx1Var.f);
                yx1Var.getOrCreateStoryViewer().J(yx1Var.getParentActivity(), storyItem, cqb.a(yx1Var.E0));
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
                long j2 = yx1Var.p6;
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
                                    j2 = km3.n(peer2);
                                }
                                j = Long.MAX_VALUE;
                            } else {
                                TLRPC.Peer peer3 = messageFwdHeader.saved_from_peer;
                                if (peer3 != null) {
                                    j2 = km3.n(peer3);
                                }
                                j = Long.MAX_VALUE;
                            }
                        }
                    } else {
                        if (!(peer instanceof TLRPC.TL_peerUser)) {
                            long n = km3.n(peer);
                            z2 = true;
                            j = n;
                            str3 = str2;
                            N0 = j >= 0 ? yx1Var.getMessagesController().N0(Long.valueOf(-j)) : null;
                            if (j != Long.MAX_VALUE) {
                                boolean z3 = z2;
                                if (j == yx1Var.p6 || N0 == null || hh2.t0(N0) || (!N0.left && !N0.kicked)) {
                                    if (((j == yx1Var.p6 && (!hh2.c0(yx1Var.e) || !z3)) || j == Long.MAX_VALUE) && (yx1Var.k4 != 3 || ((fi7Var = messageObject.C) != null && fi7Var.W1() == yx1Var.c()))) {
                                        int i2 = yx1Var.k4;
                                        if (i2 == 2 || i2 == 1) {
                                            yx1Var.v9.A(i);
                                            yx1Var.finishFragment();
                                            return;
                                        }
                                        if (bArr != 0) {
                                            yx1Var.p8 = bArr;
                                        } else if (num != null) {
                                            yx1Var.o8 = num;
                                        } else {
                                            TLRPC.Message message5 = messageObject.k;
                                            if (message5 != null && (messageReplyHeader5 = message5.reply_to) != null && messageReplyHeader5.quote) {
                                                yx1Var.l8 = true;
                                                yx1Var.n8 = messageReplyHeader5.quote_text;
                                                yx1Var.q8 = r9;
                                                yx1Var.k8 = true;
                                            }
                                        }
                                        fl7 fl7Var = new fl7((Object) this, i, (Object) messageObject, (Object) num, (Object) bArr, (byte) 10);
                                        if (!yx1Var.H0.R) {
                                            fl7Var.run();
                                            return;
                                        }
                                        yx1Var.K3 = false;
                                        yx1Var.Tb(false, true, false);
                                        yx1Var.Bd(yx1Var.getMediaDataController().f0(), yx1Var.getMediaDataController().i1, yx1Var.getMediaDataController().l0());
                                        cn.h3(fl7Var, 80L);
                                        return;
                                    }
                                    Integer num2 = num;
                                    byte[] bArr3 = bArr;
                                    if (LaunchActivity.O1 != null) {
                                        l31 l31Var = yx1Var.Jc;
                                        if (l31Var != null) {
                                            l31Var.a(false);
                                            yx1Var.Jc = null;
                                        }
                                        LaunchActivity launchActivity = LaunchActivity.O1;
                                        final uv uvVar = new uv(this, messageObject, eg2Var);
                                        yx1Var.Jc = uvVar;
                                        int i1 = messageObject.i1();
                                        ArrayList arrayList = launchActivity.h0;
                                        if (j < 0 && (N02 = pq7.v1(launchActivity.S).N0(Long.valueOf(-j))) != null && hh2.c0(N02)) {
                                            uvVar.d();
                                            final byte b2 = 0;
                                            launchActivity.m0(j, Integer.valueOf(i), str3, num2, bArr3, new Runnable() { // from class: qd6
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b3 = b2;
                                                    uv uvVar2 = uvVar;
                                                    switch (b3) {
                                                        case 0:
                                                            String str5 = LaunchActivity.J1;
                                                            uvVar2.c(false);
                                                            break;
                                                        default:
                                                            String str6 = LaunchActivity.J1;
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
                                            TLRPC.Chat N03 = pq7.v1(launchActivity.S).N0(Long.valueOf(j3));
                                            if (N03 != null && N03.forum) {
                                                final byte b3 = 1;
                                                launchActivity.m0(j, Integer.valueOf(i), str5, num2, bArr3, new Runnable() { // from class: qd6
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        byte b32 = b3;
                                                        uv uvVar2 = uvVar;
                                                        switch (b32) {
                                                            case 0:
                                                                String str52 = LaunchActivity.J1;
                                                                uvVar2.c(false);
                                                                break;
                                                            default:
                                                                String str6 = LaunchActivity.J1;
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
                                        if (eVar == null || pq7.v1(launchActivity.S).C(bundle, eVar, null, null)) {
                                            cn.g3(new md6(launchActivity, bundle, bArr3, i, num2, str5, i3, j, uvVar, eVar));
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
                                d61.b0(yx1Var).Q(R.raw.error, 36, xo6.M0((message6 == null && (messageReplyHeader3 = message6.reply_to) != null && messageReplyHeader3.quote) ? (N0 == null || !N0.megagroup) ? hh2.T(N0) ? 2131745993 : 2131745994 : 2131745992 : (N0 == null && N0.megagroup) ? 2131745815 : !hh2.T(N0) ? 2131745816 : 2131745817, null)).k(true);
                            } else {
                                messageObject.d1 = true;
                                yx1Var.md(messageObject, true);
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
                    d61.b0(yx1Var).Q(R.raw.error, 36, xo6.M0((message62 == null && (messageReplyHeader3 = message62.reply_to) != null && messageReplyHeader3.quote) ? (N0 == null || !N0.megagroup) ? hh2.T(N0) ? 2131745993 : 2131745994 : 2131745992 : (N0 == null && N0.megagroup) ? 2131745815 : !hh2.T(N0) ? 2131745816 : 2131745817, null)).k(true);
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
                d61.b0(yx1Var).Q(R.raw.error, 36, xo6.M0((message622 == null && (messageReplyHeader3 = message622.reply_to) != null && messageReplyHeader3.quote) ? (N0 == null || !N0.megagroup) ? hh2.T(N0) ? 2131745993 : 2131745994 : 2131745992 : (N0 == null && N0.megagroup) ? 2131745815 : !hh2.T(N0) ? 2131745816 : 2131745817, null)).k(true);
            }
            num = Integer.valueOf(messageReplyHeader7.todo_item_id);
            str = null;
            str2 = str;
            bArr = str;
            long j22 = yx1Var.p6;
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
            d61.b0(yx1Var).Q(R.raw.error, 36, xo6.M0((message6222 == null && (messageReplyHeader3 = message6222.reply_to) != null && messageReplyHeader3.quote) ? (N0 == null || !N0.megagroup) ? hh2.T(N0) ? 2131745993 : 2131745994 : 2131745992 : (N0 == null && N0.megagroup) ? 2131745815 : !hh2.T(N0) ? 2131745816 : 2131745817, null)).k(true);
        }
    }

    @Override // xf2
    public final boolean G() {
        SparseArray[] sparseArrayArr = this.a.s6;
        return sparseArrayArr[1].size() + sparseArrayArr[0].size() > 0;
    }

    @Override // xf2
    public final boolean G0(eg2 eg2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        int i;
        int i2;
        boolean x3 = fi7.x3(eg2Var.getMessageObject().k);
        yx1 yx1Var = this.a;
        if (x3) {
            TLRPC.Message message = eg2Var.getMessageObject().k;
            long n = km3.n(message != null ? message.from_id : null);
            d61 b0 = d61.b0(yx1Var);
            i2 = ((e) yx1Var).currentAccount;
            b0.Q(R.raw.passcode_lock_close, 36, cn.W2(xo6.a0(null, null, 2131743531, km3.k(i2, n)))).k(true);
            return false;
        }
        if (!eg2Var.getMessageObject().q()) {
            TLRPC.Message message2 = eg2Var.getMessageObject().k;
            long n2 = km3.n(message2 != null ? message2.from_id : null);
            d61 b02 = d61.b0(yx1Var);
            i = ((e) yx1Var).currentAccount;
            b02.Q(R.raw.passcode_lock_close, 36, cn.W2(xo6.a0(null, null, 2131743532, km3.k(i, n2)))).k(true);
            return false;
        }
        if (!yx1Var.getUserConfig().p()) {
            d61.b0(yx1Var).Q(R.raw.star_premium_2, 36, cn.R2(xo6.M0(2131743508, null), -1, 2, new qw1(this, (byte) 9), null)).k(true);
            return false;
        }
        final long M = hh2.M(yx1Var.e, yx1Var.x8, true);
        final eqa sendMessagesHelper = yx1Var.getSendMessagesHelper();
        final fi7 messageObject = eg2Var.getMessageObject();
        sendMessagesHelper.getClass();
        if (messageObject == null) {
            return true;
        }
        final int hash = Objects.hash(Long.valueOf(fi7.E0(messageObject.k)), Integer.valueOf(messageObject.i1()), Integer.valueOf(todoItem.id));
        sendMessagesHelper.L.put(Integer.valueOf(hash), Boolean.valueOf(z));
        TLMethod_messages_toggleTodoCompleted tLMethod_messages_toggleTodoCompleted = new TLMethod_messages_toggleTodoCompleted();
        tLMethod_messages_toggleTodoCompleted.msg_id = messageObject.i1();
        tLMethod_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().m1(fi7.E0(messageObject.k));
        if (z) {
            tLMethod_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
        } else {
            tLMethod_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
        }
        sendMessagesHelper.getConnectionsManager().sendRequest(tLMethod_messages_toggleTodoCompleted, new RequestDelegate() { // from class: ppa
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                eqa eqaVar = eqa.this;
                final boolean z2 = z;
                if (tL_error == null) {
                    final et7 messagesStorage = eqaVar.getMessagesStorage();
                    fi7 fi7Var = messageObject;
                    final long E0 = fi7.E0(fi7Var.k);
                    final int i1 = fi7Var.i1();
                    final int i3 = todoItem.id;
                    final long e = messagesStorage.getUserConfig().e();
                    final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                    pv3 pv3Var = messagesStorage.a;
                    final long j = M;
                    pv3Var.b(new Runnable() { // from class: ks7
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
                            et7 et7Var = et7.this;
                            long j2 = E0;
                            int i4 = i1;
                            long j3 = e;
                            long j4 = j;
                            int i5 = i3;
                            boolean z3 = z2;
                            int i6 = currentTime;
                            SQLiteCursor sQLiteCursor3 = null;
                            try {
                                sQLiteCursor = et7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
                                try {
                                    if (sQLiteCursor.next() && (byteBufferValue2 = sQLiteCursor.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), true);
                                        TLdeserialize.readAttachPath(byteBufferValue2, j3);
                                        byteBufferValue2.reuse();
                                        sQLiteCursor.dispose();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                                            fi7.n6(et7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia, i5, z3, i6);
                                            sQLitePreparedStatement = et7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                                            try {
                                                sQLitePreparedStatement.requery();
                                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                                fi7.E5(TLdeserialize);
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
                                                    tk4.g(e, true);
                                                    if (sQLiteCursor != null) {
                                                        sQLiteCursor.dispose();
                                                        sQLiteCursor = null;
                                                    }
                                                    if (sQLitePreparedStatement2 != null) {
                                                        sQLitePreparedStatement2.dispose();
                                                        sQLitePreparedStatement3 = null;
                                                        if (et7Var.u0(5, j2)) {
                                                        }
                                                    } else {
                                                        sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                                        if (et7Var.u0(5, j2)) {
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
                                if (et7Var.u0(5, j2)) {
                                    try {
                                        sQLiteCursor2 = sQLiteCursor;
                                        try {
                                            queryFinalized = et7Var.b.queryFinalized("SELECT data FROM messages_topics WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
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
                                            tk4.g(e, true);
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
                                            fi7.n6(et7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia2, i5, z3, i6);
                                            queryFinalized.dispose();
                                            try {
                                                SQLitePreparedStatement executeFast = et7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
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
                                                        tk4.g(e, true);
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
                    eqaVar.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                }
                cn.g3(new be4((Object) eqaVar, hash, z2, (byte) 3));
            }
        });
        return true;
    }

    @Override // xf2
    public final void G1(eg2 eg2Var) {
        fi7 messageObject = eg2Var.getMessageObject();
        yx1 yx1Var = this.a;
        yx1Var.z5 = messageObject;
        yx1Var.I7();
    }

    @Override // xf2
    public final void H(eg2 eg2Var, CharacterStyle characterStyle, boolean z) {
        y22 y22Var;
        yx1 yx1Var = this.a;
        if (!z && (y22Var = yx1Var.g4) != null) {
            y22Var.b(eg2Var.getMessageObject(), characterStyle instanceof otc ? "@" : (!(characterStyle instanceof URLSpan) || (characterStyle instanceof lx4)) ? null : ((URLSpan) characterStyle).getURL());
        }
        yx1Var.s6(characterStyle, z, eg2Var.getMessageObject(), eg2Var);
    }

    @Override // xf2
    public final cv8 H1() {
        return this.a.eb;
    }

    @Override // xf2
    public final boolean I() {
        yx1 yx1Var = this.a;
        return uwc.B(yx1Var.f) || uwc.D(yx1Var.f);
    }

    @Override // xf2
    public final void I0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        yx1 yx1Var = this.a;
        if (yx1Var.h8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) p1c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (yx1Var.getParentActivity() != null) {
            if (yx1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                lu1 lu1Var = yx1Var.e0;
                fi7 messageObject = eg2Var.getMessageObject();
                fi7 messageObject2 = eg2Var.getMessageObject();
                ct1 ct1Var = null;
                String str = tL_inlineButtonTypeUrl != null ? tL_inlineButtonTypeUrl.url : null;
                l31 l31Var = yx1Var.Jc;
                if (l31Var != null) {
                    l31Var.a(true);
                    yx1Var.Jc = null;
                }
                if (str == null || eg2Var.getMessageObject() == null) {
                    yx1Var.Jc = null;
                } else {
                    ct1Var = new ct1(yx1Var, eg2Var.getMessageObject().i1(), str, eg2Var, (byte) 1);
                    yx1Var.Jc = ct1Var;
                }
                lu1Var.w0(keyboardButtonProto, messageObject, messageObject2, ct1Var);
            }
        }
    }

    @Override // xf2
    public final void I1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new zo2(str2, str, false), 0, spannableString.length(), 33);
        cn.g(spannableString);
        d61.b0(this.a).i(xo6.M0(2131751945, null)).j();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[RETURN] */
    @Override // xf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean J1(long j) {
        TLRPC.ChatFull O0;
        yx1 yx1Var = this.a;
        TLRPC.Chat chat = yx1Var.e;
        if (chat != null && !hh2.V(chat)) {
            pq7 messagesController = yx1Var.getMessagesController();
            long j2 = yx1Var.e.id;
            if (j2 == j) {
                messagesController.getClass();
                return true;
            }
            mv6 mv6Var = (mv6) messagesController.v1.f(j2);
            if (mv6Var == null && (O0 = messagesController.O0(j2)) != null && O0.participants != null) {
                for (int i = 0; i < O0.participants.participants.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = O0.participants.participants.get(i);
                    if (chatParticipant.user_id == j) {
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            return true;
                        }
                    }
                }
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) mv6Var.f(j);
            if ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant instanceof TLRPC.TL_channelParticipantCreator)) {
            }
        }
        return false;
    }

    @Override // xf2
    public final void L0(eg2 eg2Var) {
        int i;
        int i2;
        yt1 yt1Var;
        fi7 primaryMessageObject = eg2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.k3 = !primaryMessageObject.k3;
            primaryMessageObject.M1 = true;
            yx1 yx1Var = this.a;
            vt1 vt1Var = yx1Var.E0;
            if (vt1Var != null && (yt1Var = yx1Var.G0) != null && yt1Var.y < 0) {
                for (int childCount = vt1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = yx1Var.E0.getChildAt(childCount);
                    yx1Var.E0.getClass();
                    i = RecyclerView.U(childAt);
                    if (i >= 0 && rke.d(childAt)) {
                        i2 = yx1Var.o7(childAt);
                        break;
                    }
                }
            }
            i = -1;
            i2 = 0;
            yx1Var.nd(primaryMessageObject, false);
            ws5 ws5Var = yx1Var.T1;
            if (ws5Var != null) {
                ws5Var.f(true);
            }
            if (i < 0 || eg2Var.getCurrentMessagesGroup() != null) {
                return;
            }
            yx1Var.G0.g1(i, i2);
        }
    }

    @Override // xf2
    public final void M0(eg2 eg2Var, float f, float f2) {
        this.a.e6(eg2Var, true, false, f, f2, false, false, false);
    }

    @Override // xf2
    public final void M1(eg2 eg2Var) {
        fi7 messageObject = eg2Var.getMessageObject();
        if (messageObject == null || messageObject.D != 27) {
            return;
        }
        messageObject.m6();
        messageObject.M1 = true;
        eg2Var.M1();
        eg2Var.requestLayout();
        this.a.H0.M(messageObject, false, false);
    }

    @Override // xf2
    public final int N() {
        return this.a.k4;
    }

    @Override // xf2
    public final void O(eg2 eg2Var) {
        fi7 primaryMessageObject = eg2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.nd(primaryMessageObject, false);
    }

    @Override // xf2
    public final String O0(eg2 eg2Var) {
        yx1 yx1Var;
        int i;
        if (eg2Var.getMessageObject() == null || (i = (yx1Var = this.a).Fc) == 0 || i != eg2Var.getMessageObject().i1() || yx1Var.Gc != 3) {
            return null;
        }
        return yx1Var.Ic;
    }

    @Override // xf2
    public final int P(eg2 eg2Var) {
        yx8 yx8Var;
        yx1 yx1Var = this.a;
        if (!yx1Var.Md.f || (yx8Var = yx1Var.Vd) == null || yx8Var.n != eg2Var || yx8Var.a.getWidth() <= 0) {
            return 0;
        }
        return yx1Var.Vd.a.getHeight();
    }

    @Override // xf2
    public final void P0(eg2 eg2Var) {
        if (eg2Var.getMessageObject().K3()) {
            R0();
            return;
        }
        yx1 yx1Var = this.a;
        if (yx1Var.E3 || yx1Var.E0 == null || yx1Var.getParentActivity() == null || yx1Var.fragmentView == null) {
            return;
        }
        if (yx1Var.N2 == null) {
            int indexOfChild = yx1Var.q1.indexOfChild(yx1Var.Y);
            if (indexOfChild == -1) {
                return;
            }
            ws5 D4 = yx1Var.D4(250.0f, 3, indexOfChild + 1, false);
            yx1Var.N2 = D4;
            D4.v(xo6.M0(2131748968, null));
        }
        fi7 messageObject = eg2Var.getMessageObject();
        if (messageObject != null) {
            TLRPC.User currentUser = eg2Var.getCurrentUser();
            float compactForwardHintTop = eg2Var.getCompactForwardHintTop();
            if (Float.isNaN(compactForwardHintTop)) {
                if (currentUser == null || currentUser.id != 0) {
                    compactForwardHintTop = cn.M(22.0f);
                    if (!messageObject.a4() && eg2Var.E9 && eg2Var.p9 != null) {
                        compactForwardHintTop += cn.M(20.0f);
                    }
                } else {
                    compactForwardHintTop = (eg2Var.getMeasuredHeight() - Math.max(0, eg2Var.getBottom() - ((View) eg2Var.getParent()).getMeasuredHeight())) - cn.M(50.0f);
                }
            }
            if (yx1Var.C7(eg2Var, compactForwardHintTop) > cn.M(80.0f)) {
                yx1Var.N2.z(yx1Var.B7(eg2Var, eg2Var.getForwardNameCenterX()), yx1Var.C7(eg2Var, compactForwardHintTop) - cn.M(4.0f), true);
            }
        }
    }

    @Override // xf2
    public final void Q(eg2 eg2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        yx1 yx1Var = this.a;
        if (yx1Var.getParentActivity() != null) {
            if (yx1Var.Fa == null) {
                dj9 dj9Var = new dj9(yx1Var.getParentActivity());
                yx1Var.Fa = dj9Var;
                yx1Var.q1.addView(dj9Var, mgf.e(-1, -1, 48));
            }
            dj9 dj9Var2 = yx1Var.Fa;
            HashMap hashMap = dj9Var2.a;
            ArrayList arrayList = dj9Var2.c;
            arrayList.clear();
            int i = dj9Var2.d;
            hwc h = hwc.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.Z) {
                ArrayList arrayList2 = x57.e0(i).m1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && pq7.v1(i).a2(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = pq7.v1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !km3.B(j3)) {
                        if (km3.D(dialog.id)) {
                            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(dialog.id));
                            if (a2 != null && !uwc.v(a2) && !uwc.z(a2) && !uwc.C(a2.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-dialog.id));
                            if (N0 != null && !N0.forum && !hh2.r0(N0) && ((!N0.gigagroup || hh2.N(N0)) && (!hh2.T(N0) || N0.creator || (((tL_chatAdminRights = N0.admin_rights) != null && tL_chatAdminRights.post_messages) || N0.megagroup)))) {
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
            String b = dj9.b(eg2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && km3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                cj9 cj9Var = new cj9(dj9Var2, eg2Var, arrayList5, new bh9(dj9Var2, b, (byte) 11));
                cj9Var.setBounds(0, 0, dj9Var2.getMeasuredWidth(), dj9Var2.getMeasuredHeight());
                cj9Var.setCallback(dj9Var2);
                if (hashMap.containsKey(b)) {
                    return;
                }
                hashMap.put(b, cj9Var);
            }
        }
    }

    @Override // xf2
    public final boolean Q0(eg2 eg2Var, TL_iv.PageBlock pageBlock) {
        fi7 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (eg2Var != null && pageBlock != null) {
            yx1 yx1Var = this.a;
            if (yx1Var.getParentActivity() != null && (messageObject = eg2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.z2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.z2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    p1a p1aVar = (p1a) arrayList2.get(i);
                    if (p1aVar instanceof c2a) {
                        arrayList.add(((c2a) p1aVar).w0);
                    } else if (p1aVar instanceof o2a) {
                        arrayList.add(((o2a) p1aVar).w0);
                    } else if (p1aVar instanceof u1a) {
                        ArrayList arrayList3 = ((u1a) p1aVar).d0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((j1a) obj).b);
                        }
                    } else if (p1aVar instanceof g2a) {
                        ArrayList arrayList4 = ((g2a) p1aVar).d0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((j1a) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.U1(null, yx1Var, null);
                    return r0.n1(null, null, null, null, null, null, null, indexOf, new ow1(yx1Var, arrayList), null, 0L, 0L, 0L, true, new nw1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override // xf2
    public final boolean Q1(fi7 fi7Var) {
        return !this.a.s.containsKey(fi7Var);
    }

    @Override // xf2
    public final iy1 R() {
        return this.a.Zc;
    }

    @Override // xf2
    public final void R0() {
        yx1 yx1Var = this.a;
        yx1Var.o6();
        UndoView undoView = yx1Var.R3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, yx1Var.p6, null);
    }

    @Override // xf2
    public final void R1(eg2 eg2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        a aVar;
        fi7 messageObject;
        if (chat == null) {
            return;
        }
        yx1 yx1Var = this.a;
        aVar = ((e) yx1Var).actionBar;
        if (aVar.D() || yx1Var.i8()) {
            yx1Var.Ya(eg2Var, f, f2, true);
            return;
        }
        if (z || !chat.signature_profiles || (messageObject = eg2Var.getMessageObject()) == null || fi7.E0(messageObject.k) == 1271266957) {
            h(eg2Var, chat, i, z);
        } else {
            yx1Var.La(km3.n(messageObject.k.from_id));
        }
    }

    @Override // xf2
    public final void S(fi7 fi7Var) {
        this.a.s.put(fi7Var, Boolean.TRUE);
    }

    @Override // xf2
    public final void S0(eg2 eg2Var) {
        yx1 yx1Var = this.a;
        if (!yx1Var.getMessagesController().l5()) {
            ef efVar = new ef(3, null, yx1Var.getParentActivity());
            efVar.r(200L);
            yx1Var.getMessagesController().S0(new se(this, efVar, eg2Var, (byte) 11));
        } else {
            if (eg2Var.getMessageObject() != null) {
                eg2Var.getMessageObject().u2 = Boolean.FALSE;
            }
            eg2Var.a4();
        }
    }

    @Override // xf2
    public final void S1(eg2 eg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        yx1 yx1Var = this.a;
        yx1Var.getSendMessagesHelper().m0(true, eg2Var.getMessageObject(), keyboardInlineButton, null, null, yx1Var);
    }

    @Override // xf2
    public final void T(eg2 eg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        dt1 dt1Var;
        int i;
        ds7 ds7Var;
        fi7 messageObject = eg2Var.getMessageObject();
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
                        TLRPC.TL_message U5 = yx1.U5(message);
                        if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                            U5.attachPath = tL_messageExtendedMedia.attachPath;
                        } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                            U5.attachPath = message.attachPath;
                        }
                        U5.media = tL_messageExtendedMedia.media;
                        U5.noforwards = true;
                        arrayList.add(new fi7(messageObject.K1, U5, false, true));
                    }
                }
                if (i2 <= -1 || arrayList.isEmpty()) {
                    return;
                }
                PhotoViewer r0 = PhotoViewer.r0();
                yx1 yx1Var = this.a;
                r0.U1(null, yx1Var, yx1Var.Ma);
                PhotoViewer.r0().o1(arrayList, i2, this.a.a(), 0L, 0L, this.a.pb);
                return;
            }
            return;
        }
        yx1 yx1Var2 = this.a;
        l31 l31Var = yx1Var2.Jc;
        if (l31Var != null) {
            l31Var.a(true);
            yx1Var2.Jc = null;
        }
        if (eg2Var.getMessageObject() == null) {
            yx1Var2.Jc = null;
            dt1Var = null;
        } else {
            dt1Var = new dt1(yx1Var2, eg2Var.getMessageObject().i1(), eg2Var, b);
            yx1Var2.Jc = dt1Var;
        }
        i = ((e) this.a).currentAccount;
        ygb v = ygb.v(i, false);
        Objects.requireNonNull(dt1Var);
        zq1 zq1Var = new zq1(dt1Var, (byte) 11);
        Context context = LaunchActivity.O1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        h8c F = ygb.F();
        if (messageObject == null || context == null) {
            ds7Var = null;
        } else {
            long E0 = fi7.E0(messageObject.k);
            int i1 = messageObject.i1();
            TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
            tL_inputInvoiceMessage.peer = pq7.v1(v.a).m1(E0);
            tL_inputInvoiceMessage.msg_id = i1;
            TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
            JSONObject u = sz0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
            }
            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
            ds7Var = new ds7(v, ConnectionsManager.getInstance(v.a).sendRequest(tLMethod_payments_getPaymentForm, new ww0((Object) v, (Object) messageObject, (Object) tL_inputInvoiceMessage, (Object) zq1Var, (byte) 24)), (byte) 24);
        }
        if (ds7Var != null) {
            dt1Var.b = ds7Var;
            dt1Var.d();
        }
    }

    @Override // xf2
    public final void T0(eg2 eg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.u6(eg2Var, reactionCount, z, f, f2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // xf2
    public final boolean T1(eg2 eg2Var, final TLRPC.User user) {
        char c;
        int i;
        se0 b;
        int i2;
        pu1 pu1Var;
        ou1 ou1Var;
        final byte b2 = 0;
        if (!g()) {
            return false;
        }
        yx1 yx1Var = this.a;
        final byte b3 = 1;
        ?? r2 = (yx1Var.e == null || ((pu1Var = yx1Var.h1) != null && pu1Var.getVisibility() == 0) || ((ou1Var = yx1Var.X) != null && ou1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat = yx1Var.e;
        ?? r4 = (chat == null || !(yx1Var.w4 == 0 || yx1Var.B4) || (hh2.T(chat) && !yx1Var.e.megagroup)) ? 0 : 1;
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
        TLRPC.UserFull b22 = yx1Var.getMessagesController().b2(user.id);
        if (b22 != null) {
            b = se0.c(user, b22, ye0VarArr);
            if (!vq4.h(b)) {
                i2 = ((e) yx1Var).classGuid;
                b = se0.b(user, i2, ye0VarArr);
            }
        } else {
            i = ((e) yx1Var).classGuid;
            b = se0.b(user, i, ye0VarArr);
        }
        if (vq4.h(b)) {
            vq4.q().G((ViewGroup) yx1Var.fragmentView, yx1Var.Ma, b, new eg((Object) this, (Object) eg2Var, (Object) user, (byte) 15));
            return true;
        }
        g76 K = g76.K(yx1Var, eg2Var);
        K.b(R.drawable.msg_openprofile, xo6.M0(2131747348, null), new Runnable(this) { // from class: vw1
            public final /* synthetic */ ix1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b2;
                TLRPC.User user2 = user;
                ix1 ix1Var = this.b;
                switch (b5) {
                    case 0:
                        ix1Var.m(user2, false);
                        break;
                    case 1:
                        ix1Var.c(user2);
                        break;
                    default:
                        ix1Var.a.Ja(user2);
                        break;
                }
            }
        }, false);
        K.b(R.drawable.msg_discussion, xo6.M0(2131745154, null), new jr1(this, eg2Var, user, (byte) 4), false);
        K.l(R.drawable.msg_mention, xo6.M0(2131748245, null), new Runnable(this) { // from class: vw1
            public final /* synthetic */ ix1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b3;
                TLRPC.User user2 = user;
                ix1 ix1Var = this.b;
                switch (b5) {
                    case 0:
                        ix1Var.m(user2, false);
                        break;
                    case 1:
                        ix1Var.c(user2);
                        break;
                    default:
                        ix1Var.a.Ja(user2);
                        break;
                }
            }
        }, r2);
        K.l(R.drawable.msg_search, xo6.M0(2131753712, null), new Runnable(this) { // from class: vw1
            public final /* synthetic */ ix1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TLRPC.User user2 = user;
                ix1 ix1Var = this.b;
                switch (b5) {
                    case 0:
                        ix1Var.m(user2, false);
                        break;
                    case 1:
                        ix1Var.c(user2);
                        break;
                    default:
                        ix1Var.a.Ja(user2);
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

    @Override // xf2
    public final void U(eg2 eg2Var, ad8 ad8Var) {
        TLRPC.Message message;
        if (eg2Var == null) {
            ad8Var.run();
            return;
        }
        fi7 messageObject = eg2Var.getMessageObject();
        if (messageObject == null || ((messageObject.z4() && !messageObject.k3()) || (message = messageObject.k) == null || message.rich_message == null)) {
            ad8Var.run();
        } else {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
        }
    }

    @Override // xf2
    public final void V(eg2 eg2Var, TLRPC.User user, float f, float f2) {
        a aVar;
        yx1 yx1Var = this.a;
        aVar = ((e) yx1Var).actionBar;
        boolean z = true;
        if (aVar.D() || yx1Var.i8()) {
            yx1Var.Ya(eg2Var, f, f2, true);
            return;
        }
        if (eg2Var != null && eg2Var.getMessageObject() != null && eg2Var.getMessageObject().C4()) {
            o1(eg2Var, 10);
            return;
        }
        if (!hh2.c0(yx1Var.e) && !yx1Var.q8()) {
            z = false;
        }
        m(user, z);
    }

    @Override // xf2
    public final void V0(eg2 eg2Var) {
        int i;
        ij2 ij2Var;
        ai7 ai7Var;
        int i2;
        yx1 yx1Var = this.a;
        dj9 dj9Var = yx1Var.Fa;
        if (dj9Var != null) {
            HashMap hashMap = dj9Var.a;
            cj9 cj9Var = (cj9) hashMap.get(dj9.b(eg2Var));
            w51 w51Var = null;
            fi7 fi7Var = cj9Var != null ? cj9Var.I : null;
            cj9 cj9Var2 = (cj9) yx1Var.Fa.a.get(dj9.b(eg2Var));
            long j = (cj9Var2 == null || (i2 = cj9Var2.V) == -1) ? 0L : cj9Var2.x[i2].d;
            if (fi7Var != null && j != 0) {
                Activity parentActivity = yx1Var.getParentActivity();
                i = ((e) yx1Var).currentAccount;
                if (!el.h(parentActivity, i, j, false)) {
                    ArrayList arrayList = (fi7Var.g1() == 0 || (ai7Var = (ai7) yx1Var.T6.f(fi7Var.g1())) == null) ? null : ai7Var.d;
                    if (arrayList == null) {
                        arrayList = yz6.r(fi7Var);
                    }
                    boolean z = j == hwc.h(hwc.w0).n;
                    long j2 = j;
                    ij2 ij2Var2 = new ij2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        ij2Var2.run();
                        ij2Var = null;
                    } else {
                        ij2Var = ij2Var2;
                    }
                    w51Var = d61.v(yx1Var.getParentActivity(), yx1Var, null, 1, j2, 1, yx1Var.getThemedColor(l8c.oj), yx1Var.getThemedColor(l8c.qj), 5000, false, ij2Var);
                    w51Var.k = true;
                    w51Var.k(w51Var.e instanceof h51);
                }
            }
            cj9 cj9Var3 = (cj9) hashMap.get(dj9.b(eg2Var));
            if (cj9Var3 != null) {
                if (w51Var == null) {
                    cj9Var3.V = -1;
                    cj9Var3.d();
                    return;
                }
                a51 a51Var = w51Var.e;
                if (!(a51Var instanceof d51)) {
                    cj9Var3.d();
                    return;
                }
                d51 d51Var = (d51) a51Var;
                cj9Var3.a0 = d51Var;
                d51Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = cj9Var3.a0.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new y(cj9Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override // xf2
    public final boolean V1(eg2 eg2Var) {
        fi7 messageObject = eg2Var == null ? null : eg2Var.getMessageObject();
        if (messageObject == null || messageObject.k == null) {
            return false;
        }
        yx1 yx1Var = this.a;
        return (yx1Var.k4 == 1 || yx1Var.e8() || messageObject.k.noforwards || messageObject.D == 29) ? false : true;
    }

    @Override // xf2
    public final void W(int i) {
        int i2;
        SpannableStringBuilder W2;
        int i3;
        byte b = 3;
        byte b2 = 2;
        byte b3 = 1;
        yx1 yx1Var = this.a;
        try {
            if (i == 0) {
                yx1Var.z5();
                iv1 iv1Var = yx1Var.S3;
                if (iv1Var != null) {
                    iv1Var.l(0L, 84, null, new qw1(this, b3));
                    yx1Var.S3.performHapticFeedback(3, 2);
                    return;
                }
                return;
            }
            if (i == 1) {
                String x = xo6.x(yx1Var.getMessagesController().N3, true);
                if (yx1Var.getMessagesController().N3 > 0) {
                    i3 = ((e) yx1Var).currentAccount;
                    W2 = cn.W2(xo6.G(rnc.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) yx1Var).currentAccount;
                    W2 = cn.W2(xo6.G(rnc.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                d61.b0(yx1Var).G(R.raw.transcribe, 6, W2).k(true);
                yx1Var.fragmentView.performHapticFeedback(3, 2);
                return;
            }
            if (i == 2 || i == 3) {
                String x2 = xo6.x(yx1Var.getMessagesController().N3, true);
                d61 b0 = d61.b0(yx1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) cn.W2(xo6.G(yx1Var.getMessagesController().M3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ").append(i == 2 ? cn.R2(xo6.M0(2131743414, null), -1, 0, new qw1(this, b2), null) : yx1Var.getMessagesController().N3 <= 0 ? "" : cn.R2(xo6.a0(null, null, 2131743413, x2), -1, 0, new qw1(this, b), null));
                b0.getClass();
                d51 d51Var = new d51(b0.X(), b0.c);
                d51Var.g(R.raw.transcribe, 36, 36, new String[0]);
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
                d51Var.b.setText(append);
                d51Var.b.setSingleLine(false);
                d51Var.b.setMaxLines(6);
                b0.b(d51Var, 7000).k(true);
                tz0.H.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override // xf2
    public final boolean X() {
        return this.a.k4 == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x010b, code lost:
    
        if (r1.noforwards == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0117, code lost:
    
        if (hh2.t0(r1) != false) goto L82;
     */
    @Override // xf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X0(eg2 eg2Var) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        int i;
        TLRPC.MessageFwdHeader messageFwdHeader;
        int i2;
        TLRPC.Message message2;
        int i3;
        TLRPC.Peer peer;
        ai7 ai7Var;
        int i4;
        yx1 yx1Var = this.a;
        if (yx1Var.getParentActivity() == null) {
            return;
        }
        imc imcVar = yx1Var.k2;
        boolean z = true;
        if (imcVar != null && yx1Var.w4 == 0 && (eg2Var.r6 || eg2Var.s6)) {
            imcVar.k(eg2Var.getMessageObject().f2(), true);
            return;
        }
        if (yx1Var.getMessagesController().A2()) {
            i4 = ((e) yx1Var).currentAccount;
            i5.b(i4);
            return;
        }
        lu1 lu1Var = yx1Var.e0;
        if (lu1Var != null) {
            lu1Var.W();
        }
        fi7 messageObject = eg2Var.getMessageObject();
        int i5 = yx1Var.k4;
        if (i5 == 2) {
            yx1Var.v9.A(messageObject.i1());
            yx1Var.finishFragment();
            return;
        }
        if (i5 == 3 || ((i5 == 7 && yx1Var.h4 == 2) || !((!uwc.B(yx1Var.f) && !uwc.D(yx1Var.f)) || (messageFwdHeader = messageObject.k.fwd_from) == null || messageFwdHeader.saved_from_peer == null))) {
            if (uwc.B(yx1Var.f) && (messageReplyHeader = (message = messageObject.k).reply_to) != null && (i = messageReplyHeader.reply_to_top_id) != 0) {
                yx1Var.wa(messageReplyHeader.reply_to_peer_id.channel_id, null, i, 0L, -1, message.fwd_from.saved_from_msg_id, messageObject);
                return;
            } else if (yx1Var.k4 == 7 && yx1Var.h4 == 2) {
                yx1Var.Ba(messageObject);
                return;
            } else {
                yx1Var.Ca(messageObject);
                return;
            }
        }
        ArrayList arrayList = (messageObject.g1() == 0 || (ai7Var = (ai7) yx1Var.T6.f(messageObject.g1())) == null) ? null : ai7Var.d;
        if (arrayList == null) {
            arrayList = yz6.r(messageObject);
        }
        if (yx1Var.getMessagesController().p5()) {
            int i6 = messageObject.K1;
            if (!messageObject.C4() && (((message2 = messageObject.k) == null || !message2.noforwards) && (i3 = messageObject.D) != 17 && i3 != 12)) {
                long E0 = fi7.E0(message2);
                TLRPC.Chat N0 = pq7.v1(i6).N0(Long.valueOf(-E0));
                if (N0 == null || !N0.noforwards) {
                    if (E0 >= 0 || !hh2.V(N0)) {
                        TLRPC.MessageFwdHeader messageFwdHeader2 = messageObject.k.fwd_from;
                        if (messageFwdHeader2 != null && (peer = messageFwdHeader2.from_id) != null && (messageFwdHeader2.flags & 4) != 0) {
                            long n = km3.n(peer);
                            TLRPC.Chat N02 = pq7.v1(i6).N0(Long.valueOf(-n));
                            if (n < 0) {
                                if (N02 != null) {
                                }
                                if (hh2.V(N02)) {
                                }
                            }
                        }
                    }
                    boolean z2 = z;
                    yx1Var.showDialog(new cx1(this, yx1Var.getParentActivity(), yx1Var, arrayList, hh2.T(yx1Var.e), z2, yx1Var.Ma, z2, messageObject));
                    Activity parentActivity = yx1Var.getParentActivity();
                    i2 = ((e) yx1Var).classGuid;
                    cn.k3(parentActivity, i2);
                    yx1Var.fragmentView.requestLayout();
                }
            }
        }
        z = false;
        boolean z22 = z;
        yx1Var.showDialog(new cx1(this, yx1Var.getParentActivity(), yx1Var, arrayList, hh2.T(yx1Var.e), z22, yx1Var.Ma, z22, messageObject));
        Activity parentActivity2 = yx1Var.getParentActivity();
        i2 = ((e) yx1Var).classGuid;
        cn.k3(parentActivity2, i2);
        yx1Var.fragmentView.requestLayout();
    }

    @Override // xf2
    public final CharacterStyle Y(eg2 eg2Var) {
        yx1 yx1Var;
        int i;
        if (eg2Var.getMessageObject() == null || (i = (yx1Var = this.a).Fc) == 0 || i != eg2Var.getMessageObject().i1() || yx1Var.Gc != 1) {
            return null;
        }
        return yx1Var.Hc;
    }

    @Override // xf2
    public final void Z0(eg2 eg2Var, ArrayList arrayList, int i, int i2, int i3) {
        fi7 messageObject = eg2Var.getMessageObject();
        if (messageObject != null) {
            int a = oz8.a(messageObject);
            boolean a2 = the.a(a, 7);
            yx1 yx1Var = this.a;
            if (a2) {
                d61.b0(yx1Var).Q(R.raw.e_hand_2, 36, oz8.b(a, messageObject)).j();
                return;
            }
            if (i < 0 && !arrayList.isEmpty()) {
                yx1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                eg2Var.X(true);
                return;
            }
            if (yx1Var.getParentActivity() != null) {
                if (yx1Var.G2 == null) {
                    int indexOfChild = yx1Var.q1.indexOfChild(yx1Var.Y);
                    if (indexOfChild == -1) {
                        return;
                    }
                    ws5 D4 = yx1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    yx1Var.G2 = D4;
                    D4.y0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<cg2> pollButtons = eg2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        cg2 cg2Var = pollButtons.get(i4);
                        float y = ((eg2Var.getY() + cg2Var.b) - cn.M(4.0f)) - yx1Var.X9;
                        yx1Var.J2 = cn.M(13.3f) + cg2Var.a;
                        int h = ds1.h(6.0f, cg2Var.b, i3);
                        yx1Var.K2 = h;
                        if (y > 0.0f) {
                            i2 = yx1Var.J2;
                            i3 = h;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        yx1Var.E0.C0(0, (int) f, null);
                        yx1Var.I2 = eg2Var;
                        return;
                    }
                }
                yx1Var.Bc(eg2Var, i, i2, i3);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xf2
    public final void Z1(eg2 eg2Var, float f, float f2) {
        fi7 messageObject = eg2Var.getMessageObject();
        int i = messageObject.D;
        yx1 yx1Var = this.a;
        if (i != 16) {
            yx1Var.e6(eg2Var, true, false, f, f2, messageObject.U3(), false, false);
            return;
        }
        TLRPC.MessageAction messageAction = messageObject.k.action;
        int i2 = 0;
        if (!(messageAction instanceof TLRPC.TL_messageActionConferenceCall)) {
            TLRPC.User user = yx1Var.f;
            if (user != null) {
                boolean V4 = messageObject.V4();
                TLRPC.UserFull userFull = yx1Var.y8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                d8d.m(user, V4, i2, yx1Var.getParentActivity(), yx1Var.getMessagesController().b2(yx1Var.f.id), yx1Var.getAccountInstance());
                return;
            }
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(Long.valueOf(yx1Var.a()));
        ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
        int size = arrayList.size();
        while (i2 < size) {
            TLRPC.Peer peer = arrayList.get(i2);
            i2++;
            hashSet.add(Long.valueOf(km3.n(peer)));
        }
        TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
        tL_inputGroupCallInviteMessage.msg_id = messageObject.i1();
        ef efVar = new ef(3, null, yx1Var.getParentActivity());
        TLMethod_phone_getGroupCall tLMethod_phone_getGroupCall = new TLMethod_phone_getGroupCall();
        tLMethod_phone_getGroupCall.call = tL_inputGroupCallInviteMessage;
        tLMethod_phone_getGroupCall.limit = yx1Var.getMessagesController().r4.L3.f();
        efVar.setOnCancelListener(new cw0(this, yx1Var.getConnectionsManager().sendRequest(tLMethod_phone_getGroupCall, new hq0((Object) this, (Object) efVar, (Object) hashSet, (Object) tL_inputGroupCallInviteMessage, (Object) messageObject, (byte) 5)), (byte) 2));
        efVar.r(600L);
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        yx1 yx1Var = this.a;
        lu1 lu1Var = yx1Var.e0;
        if (lu1Var != null) {
            CharSequence fieldText = lu1Var.getFieldText();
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
            String K = hh2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                yx1Var.e0.setFieldText(spannableStringBuilder);
                cn.h3(new qw1(this, (byte) 6), 200L);
            }
        }
    }

    @Override // xf2
    public final void a2() {
        this.a.V7();
    }

    @Override // xf2
    public final boolean b() {
        a aVar;
        a aVar2;
        boolean z;
        yx1 yx1Var = this.a;
        aVar = ((e) yx1Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) yx1Var).actionBar;
        if (aVar2.D() || yx1Var.i8()) {
            return false;
        }
        z = ((e) yx1Var).inPreviewMode;
        return !z;
    }

    @Override // xf2
    public final boolean b0() {
        boolean z;
        yx1 yx1Var = this.a;
        if (yx1Var.i8()) {
            return false;
        }
        z = ((e) yx1Var).inPreviewMode;
        return !z;
    }

    @Override // xf2
    public final void b2(eg2 eg2Var) {
        yx1 yx1Var = this.a;
        yx1Var.fb.k(eg2Var, yx1Var, true);
        yx1Var.E0.P0(false);
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        yx1 yx1Var = this.a;
        lu1 lu1Var = yx1Var.e0;
        if (lu1Var != null) {
            CharSequence fieldText = lu1Var.getFieldText();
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
            String p = uwc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(rl4.q(uwc.k(user, false), " "));
                spannableString.setSpan(new otc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            yx1Var.e0.setFieldText(spannableStringBuilder);
            cn.h3(new qw1(this, (byte) 7), 200L);
        }
    }

    @Override // xf2
    public final void c0(fi7 fi7Var) {
        if (fi7.X4(fi7Var.k)) {
            this.a.Lb(fi7Var, true);
        }
    }

    @Override // xf2
    public final void c1(eg2 eg2Var, float f, float f2) {
        cj9 cj9Var;
        dj9 dj9Var = this.a.Fa;
        if (dj9Var == null || (cj9Var = (cj9) dj9Var.a.get(dj9.b(eg2Var))) == null) {
            return;
        }
        zi9[] zi9VarArr = cj9Var.x;
        RectF rectF = cj9Var.r;
        if (cj9Var.Q) {
            float f3 = (f - rectF.left) + cj9Var.Y;
            float f4 = (f2 - rectF.top) + cj9Var.Z;
            int b = (((float) (-cn.M(37.0f))) >= f4 || f4 >= rectF.height()) ? -1 : qhf.b((int) Math.floor((f3 - (cn.M(9.0f) - (cn.M(11.0f) / 2.0f))) / cn.M(53.0f)), 0, zi9VarArr.length - 1);
            if (cj9Var.V != b) {
                cj9Var.a.performHapticFeedback(3, 1);
                cj9Var.V = b;
                int i = 0;
                while (i < zi9VarArr.length) {
                    zi9 zi9Var = zi9VarArr[i];
                    boolean z = b == i;
                    if (zi9Var.p != z) {
                        ValueAnimator valueAnimator = zi9Var.n;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        zi9Var.p = z;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(zi9Var.o, z ? 1.0f : 0.0f);
                        zi9Var.n = ofFloat;
                        ofFloat.setDuration(180L);
                        zi9Var.n.addUpdateListener(zi9Var);
                        zi9Var.n.setInterpolator(bj9.a);
                        zi9Var.n.start();
                    }
                    zi9 zi9Var2 = zi9VarArr[i];
                    boolean z2 = b == i || b == -1;
                    if (zi9Var2.m != z2) {
                        ValueAnimator valueAnimator2 = zi9Var2.k;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        zi9Var2.m = z2;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(zi9Var2.l, z2 ? 1.0f : 0.0f);
                        zi9Var2.k = ofFloat2;
                        ofFloat2.setDuration(180L);
                        zi9Var2.k.addUpdateListener(zi9Var2);
                        zi9Var2.k.setInterpolator(bj9.a);
                        zi9Var2.k.start();
                    }
                    i++;
                }
            }
        }
    }

    public final void d(eg2 eg2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        h8c h8cVar;
        TLRPC.User currentUser = eg2Var.getCurrentUser();
        yx1 yx1Var = this.a;
        yx1Var.getUserConfig().f();
        if (!cn.G1(yx1Var.getParentActivity()) || (chat = yx1Var.e) == null || currentUser == null || hh2.V(chat)) {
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
                z = channelParticipant.promoted_by == yx1Var.getUserConfig().e();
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
                    z2 = channelParticipant2.promoted_by == yx1Var.getUserConfig().e();
                } else {
                    z2 = false;
                    z4 = false;
                }
                str2 = channelParticipant2.rank;
                z3 = z2;
                boolean z6 = z4;
                boolean z7 = z5;
                Activity parentActivity = yx1Var.getParentActivity();
                i = ((e) yx1Var).currentAccount;
                long j = -yx1Var.e.id;
                h8cVar = ((e) yx1Var).resourceProvider;
                b4c.b(parentActivity, i, j, currentUser, str2, z6, z7, z3, h8cVar);
            }
            if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                if (hh2.T(yx1Var.e)) {
                    TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
                    yx1Var.getMessagesController();
                    tLMethod_channels_getParticipant.channel = pq7.j1(yx1Var.e);
                    tLMethod_channels_getParticipant.participant = yx1Var.getMessagesController().m1(currentUser.id);
                    yx1Var.getConnectionsManager().sendRequestTyped(tLMethod_channels_getParticipant, new oc((byte) 0), new ej2((Object) this, (Object) eg2Var, (byte) 8));
                    return;
                }
                return;
            }
            if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                z = false;
                z5 = true;
            } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                z = ((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == yx1Var.getUserConfig().e();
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
        Activity parentActivity2 = yx1Var.getParentActivity();
        i = ((e) yx1Var).currentAccount;
        long j2 = -yx1Var.e.id;
        h8cVar = ((e) yx1Var).resourceProvider;
        b4c.b(parentActivity2, i, j2, currentUser, str2, z62, z72, z3, h8cVar);
    }

    @Override // xf2
    public final void d0(String str) {
        yx1 yx1Var = this.a;
        pu1 pu1Var = yx1Var.h1;
        if (pu1Var == null || pu1Var.getVisibility() != 0) {
            ou1 ou1Var = yx1Var.X;
            if ((ou1Var == null || ou1Var.getVisibility() != 0) && yx1Var.e0 != null && str != null && str.length() > 0) {
                yx1Var.e0.setFieldText("@" + str + " ");
                yx1Var.e0.u1();
            }
        }
    }

    @Override // xf2
    public final void d1(eg2 eg2Var) {
        yx8 yx8Var = this.a.Vd;
        if (yx8Var == null || yx8Var.n != eg2Var) {
            return;
        }
        yx8Var.x.getClass();
    }

    @Override // xf2
    public final void d2(eg2 eg2Var, boolean z, boolean z2) {
        e(eg2Var, z, true, z2);
    }

    public final void e(eg2 eg2Var, boolean z, boolean z2, boolean z3) {
        fi7 primaryMessageObject;
        int i;
        int i2;
        yt1 yt1Var;
        if (eg2Var == null || (primaryMessageObject = eg2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        yx1 yx1Var = this.a;
        vt1 vt1Var = yx1Var.E0;
        if (vt1Var != null && (yt1Var = yx1Var.G0) != null && yt1Var.y < 0) {
            for (int childCount = vt1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = yx1Var.E0.getChildAt(childCount);
                yx1Var.E0.getClass();
                i = RecyclerView.U(childAt);
                if (i >= 0 && rke.d(childAt)) {
                    i2 = yx1Var.o7(childAt);
                    break;
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && eg2Var.getCurrentMessagesGroup() == null) {
            yt1 yt1Var2 = yx1Var.G0;
            if (z3) {
                yx1Var.E0.getClass();
                yt1Var2.h1(RecyclerView.U(eg2Var), eg2Var.getTop() - ((int) yx1Var.X9), false);
            } else {
                yt1Var2.g1(i, i2);
            }
        }
        yx1Var.g1 = z2;
        yx1Var.nd(primaryMessageObject, false);
        yx1Var.g1 = false;
    }

    @Override // xf2
    public final void e0(eg2 eg2Var, int i) {
        boolean z = eg2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        yx1 yx1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) eg2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (yx1Var.p6 != j) {
                yx1Var.presentFragment(yx1.na(j));
            } else {
                yx1Var.t1.e(false, false);
            }
        }
        if (eg2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            yx1Var.presentFragment(ProfileActivity.m3(((TLRPC.TL_messageMediaGiveawayResults) eg2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override // xf2
    public final boolean e1() {
        yx1 yx1Var = this.a;
        return yx1Var.q1.getMeasuredWidth() > yx1Var.q1.getMeasuredHeight();
    }

    @Override // xf2
    public final boolean e2(int i) {
        boolean z;
        hx5 hx5Var;
        hx5 hx5Var2;
        if (i != 16 && i != R.id.acc_action_small_button && i != R.id.acc_action_msg_options) {
            return false;
        }
        yx1 yx1Var = this.a;
        z = ((e) yx1Var).inPreviewMode;
        if (!z || !yx1Var.ra) {
            return !b();
        }
        hx5Var = ((e) yx1Var).parentLayout;
        if (hx5Var != null) {
            hx5Var2 = ((e) yx1Var).parentLayout;
            ((ActionBarLayout) hx5Var2).p();
        }
        return true;
    }

    @Override // xf2
    public final boolean f() {
        return false;
    }

    @Override // xf2
    public final boolean f1(fi7 fi7Var) {
        gw1 gw1Var;
        yx1 yx1Var = this.a;
        if (yx1Var.Ob != 0 && fi7Var.i1() == yx1Var.Ob && fi7.E0(fi7Var.k) == yx1Var.p6 && yx1Var.k4 == 0) {
            return true;
        }
        return (fi7.E0(fi7Var.k) == 1271266957 || ((gw1Var = yx1Var.H0) != null && gw1Var.R)) && yx1Var.k4 != 7;
    }

    @Override // xf2
    public final boolean f2(eg2 eg2Var, fi7 fi7Var) {
        long j;
        ViewGroup viewGroup;
        int i;
        oga ogaVar;
        ws5 ws5Var;
        y22 y22Var;
        boolean z;
        long j2;
        y22 y22Var2;
        if (fi7Var.e5() || fi7Var.r4()) {
            pga pgaVar = this.a.Ha;
            if (pgaVar == null || pgaVar.g0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!fi7Var.a4()) {
                            d61.b0(this.a).w(R.drawable.tooltip_sound, xo6.M0(2131742956, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.Ha = new pga(this.a.getParentActivity());
                pga pgaVar2 = this.a.Ha;
                hp1 Lb = !fi7Var.a4() ? this.a.Lb(fi7Var, true) : null;
                ij2 Kb = !fi7Var.a4() ? this.a.Kb(fi7Var) : null;
                Activity activity = pgaVar2.a;
                nga ngaVar = pgaVar2.c;
                pgaVar2.c0 = Lb;
                pgaVar2.d0 = Kb;
                oga ogaVar2 = pgaVar2.R;
                if (ogaVar2 != null) {
                    ngaVar.removeView(ogaVar2);
                    pgaVar2.R = null;
                }
                pgaVar2.S = eg2Var;
                fi7 messageObject = eg2Var.getMessageObject();
                pgaVar2.Q = messageObject;
                pgaVar2.W = messageObject != null && messageObject.s4();
                eg2 eg2Var2 = pgaVar2.S;
                pgaVar2.P = eg2Var2 != null ? eg2Var2.getResourcesProvider() : null;
                if (pgaVar2.S != null) {
                    pgaVar2.Y = 0.0f;
                    pgaVar2.Z = eg2Var.h;
                    if (eg2Var.getParent() instanceof View) {
                        View view = (View) eg2Var.getParent();
                        pgaVar2.Y = view.getY() + pgaVar2.Y;
                        pgaVar2.Z = view.getY() + pgaVar2.Z;
                    }
                    int width = pgaVar2.S.getWidth();
                    int height = pgaVar2.S.getHeight();
                    if (pgaVar2.W) {
                        height = Math.min(cn.M(360.0f), Math.min(width, cn.q.y));
                    }
                    pgaVar2.O = height - pgaVar2.S.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / cn.p);
                    j = 0;
                    int i2 = height;
                    viewGroup = ngaVar;
                    oga ogaVar3 = new oga(pgaVar2, pgaVar2.getContext(), hwc.w0, pgaVar2.S.getResourcesProvider(), width, i2);
                    pgaVar2.R = ogaVar3;
                    pgaVar2.S.t0(ogaVar3);
                    pgaVar2.R.s0(pgaVar2.S);
                    pgaVar2.R.setDelegate(new cyf((byte) 26));
                    oga ogaVar4 = pgaVar2.R;
                    fi7 fi7Var2 = pgaVar2.Q;
                    ai7 currentMessagesGroup = pgaVar2.S.getCurrentMessagesGroup();
                    eg2 eg2Var3 = pgaVar2.S;
                    ogaVar4.M3(fi7Var2, currentMessagesGroup, eg2Var3.I, eg2Var3.H, false, false);
                    if (!pgaVar2.W) {
                        i70 i70Var = new i70();
                        pgaVar2.a0 = i70Var;
                        oga ogaVar5 = pgaVar2.R;
                        i70Var.i = ogaVar5;
                        ogaVar5.gd = i70Var;
                        if (ogaVar5.getSeekBarWaveform() != null) {
                            gha seekBarWaveform = pgaVar2.R.getSeekBarWaveform();
                            seekBarWaveform.L = pgaVar2.s;
                            eg2 eg2Var4 = seekBarWaveform.n;
                            if (eg2Var4 != null) {
                                eg2Var4.invalidate();
                            }
                        }
                    }
                    pgaVar2.L = false;
                    viewGroup.addView(pgaVar2.R, new FrameLayout.LayoutParams(pgaVar2.S.getWidth(), i2, 17));
                    i = ceil;
                } else {
                    j = 0;
                    viewGroup = ngaVar;
                    i = 360;
                }
                TextureView textureView = pgaVar2.T;
                if (textureView != null) {
                    viewGroup.removeView(textureView);
                    pgaVar2.T = null;
                }
                if (pgaVar2.W) {
                    pgaVar2.U = false;
                    TextureView textureView2 = new TextureView(activity);
                    pgaVar2.T = textureView2;
                    viewGroup.addView(textureView2, 0, mgf.c(i, i));
                }
                m2d m2dVar = MediaController.x().m0;
                if (m2dVar != null) {
                    m2dVar.f0();
                }
                m2d m2dVar2 = pgaVar2.x;
                if (m2dVar2 != null) {
                    m2dVar2.f0();
                    pgaVar2.x.l0();
                    pgaVar2.x = null;
                }
                eg2 eg2Var5 = pgaVar2.S;
                if (eg2Var5 != null && eg2Var5.getMessageObject() != null) {
                    ok4.I(pgaVar2.S.getMessageObject().K1);
                    File L = ok4.L(pgaVar2.S.getMessageObject().I0());
                    if (L != null && !L.exists()) {
                        L = new File(L.getPath() + ".enc");
                    }
                    if (L == null || !L.exists()) {
                        ok4.I(pgaVar2.S.getMessageObject().K1);
                        L = ok4.P(pgaVar2.S.getMessageObject().k, false, true);
                        if (L != null && !L.exists()) {
                            L = new File(L.getPath() + ".enc");
                        }
                    }
                    if ((L == null || !L.exists()) && pgaVar2.S.getMessageObject().k.attachPath != null) {
                        L = new File(pgaVar2.S.getMessageObject().k.attachPath);
                    }
                    if (L != null && L.exists()) {
                        pgaVar2.x = new m2d();
                        l5a h = pgaVar2.W ? l5a.h(pgaVar2.S.getMessageObject(), L) : null;
                        pgaVar2.X = h;
                        if (h != null) {
                            pgaVar2.x.A0(Collections.singletonList(h));
                        }
                        m2d m2dVar3 = pgaVar2.x;
                        m2dVar3.N = new dw8(pgaVar2, (byte) 15);
                        if (pgaVar2.a0 != null) {
                            m2dVar3.O = new eg9(pgaVar2, (byte) 11);
                        }
                        if (pgaVar2.W) {
                            m2dVar3.z0(pgaVar2.T);
                        }
                        pgaVar2.x.i0(Uri.fromFile(L), "other");
                        pgaVar2.x.g0();
                        yz3 yz3Var = pgaVar2.I;
                        if (yz3Var != null) {
                            yz3Var.s = pgaVar2.x;
                            yz3Var.a();
                        }
                    }
                    yx1 yx1Var = this.a;
                    yx1Var.showDialog(yx1Var.Ha);
                    return false;
                }
                ws5 ws5Var2 = pgaVar2.y;
                if (ws5Var2 != null) {
                    viewGroup.removeView(ws5Var2);
                    pgaVar2.y = null;
                }
                fi7 fi7Var3 = pgaVar2.Q;
                boolean z2 = fi7Var3 != null && fi7Var3.a4();
                fi7 fi7Var4 = pgaVar2.Q;
                if (fi7Var4 != null && fi7.E0(fi7Var4.k) != hwc.h(pgaVar2.Q.K1).e()) {
                    ws5 ws5Var3 = new ws5(activity, 3);
                    pgaVar2.y = ws5Var3;
                    ws5Var3.r(true);
                    if (z2) {
                        long E0 = fi7.E0(pgaVar2.Q.k);
                        fi7 fi7Var5 = pgaVar2.Q;
                        String str = "";
                        if (E0 > j) {
                            TLRPC.User a2 = pq7.v1(fi7Var5.K1).a2(Long.valueOf(E0));
                            if (a2 != null) {
                                str = uwc.k(a2, true);
                            }
                        } else {
                            TLRPC.Chat N0 = pq7.v1(fi7Var5.K1).N0(Long.valueOf(-E0));
                            if (N0 != null) {
                                str = N0.title;
                            }
                        }
                        pgaVar2.y.v(cn.W2(xo6.a0(null, null, pgaVar2.W ? 2131743036 : 2131742957, str)));
                    } else {
                        pgaVar2.y.v(cn.W2(xo6.M0(pgaVar2.W ? 2131743037 : 2131742958, null)));
                    }
                    pgaVar2.y.s(12.0f);
                    pgaVar2.y.setPadding(cn.M((z2 || pgaVar2.S.I) ? 0.0f : 6.0f), 0, 0, 0);
                    boolean z3 = pgaVar2.W;
                    ws5 ws5Var4 = pgaVar2.y;
                    if (z3) {
                        ws5Var4.q(0.5f, 0.0f);
                        ws5Var = pgaVar2.y;
                        ws5Var.O = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        ws5Var4.q(0.0f, cn.M(34.0f));
                        ws5Var = pgaVar2.y;
                        ws5Var.O = Layout.Alignment.ALIGN_NORMAL;
                    }
                    ws5Var.x(14.0f);
                    ws5 ws5Var5 = pgaVar2.y;
                    ws5Var5.h = ws5.a(ws5Var5.getText(), pgaVar2.y.getTextPaint());
                    boolean z4 = pgaVar2.W;
                    ws5 ws5Var6 = pgaVar2.y;
                    eg2 eg2Var6 = pgaVar2.S;
                    if (z4) {
                        viewGroup.addView(ws5Var6, mgf.d((int) ((eg2Var6.getWidth() / cn.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((pgaVar2.S.getHeight() + pgaVar2.O) / cn.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        viewGroup.addView(ws5Var6, mgf.d((int) ((eg2Var6.getWidth() / cn.p) * 0.6f), 150.0f, 17, ((((pgaVar2.S.getWidth() * (-0.39999998f)) / 2.0f) + pgaVar2.S.getBoundsLeft()) / cn.p) + 1.0f, ((-75.0f) - ((pgaVar2.S.getHeight() / cn.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    pgaVar2.y.y();
                }
                TextView textView = pgaVar2.H;
                if (textView != null) {
                    viewGroup.removeView(textView);
                    pgaVar2.H = null;
                }
                TextView textView2 = new TextView(activity);
                pgaVar2.H = textView2;
                textView2.setTextColor(-1);
                pgaVar2.H.setTypeface(cn.o());
                boolean o = l8c.I.o();
                TextView textView3 = pgaVar2.H;
                if (o) {
                    textView3.setBackground(l8c.h0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(l8c.h0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                pgaVar2.H.setPadding(cn.M(12.0f), cn.M(6.0f), cn.M(12.0f), cn.M(6.0f));
                anf.a(pgaVar2.H);
                pgaVar2.H.setText(xo6.M0(z2 ? 2131742962 : 2131742959, null));
                pgaVar2.H.setOnClickListener(new lga(pgaVar2, (byte) 1));
                viewGroup.addView(pgaVar2.H, mgf.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (ogaVar = pgaVar2.R) != null && ogaVar.getMessageObject() != null && pgaVar2.R.getMessageObject().k != null) {
                    pgaVar2.R.getMessageObject().k.media_unread = false;
                    pgaVar2.R.invalidate();
                }
                yx1 yx1Var2 = this.a;
                yx1Var2.showDialog(yx1Var2.Ha);
                return false;
            }
        } else {
            if (fi7.d5(fi7Var.k) || fi7Var.s4()) {
                if (eg2Var.Q2()) {
                    float voiceHeaderTop = eg2Var.getVoiceHeaderTop() + eg2Var.getY();
                    yx1 yx1Var3 = this.a;
                    if (voiceHeaderTop >= yx1Var3.X9) {
                        yx1Var3.fa = fi7Var.i1();
                        this.a.ga = SystemClock.elapsedRealtime() + 1000;
                    }
                }
                boolean Q = MediaController.x().Q(fi7Var);
                if (!Q) {
                    this.a.fa = 0;
                }
                MediaController.x().q0(Q ? this.a.p6(fi7Var, false) : null, false);
                if (Q && (y22Var = this.a.g4) != null) {
                    y22Var.a(fi7Var, "open_media", ui4.f(fi7Var), null, true);
                }
                return Q;
            }
            if (fi7Var.U3()) {
                MediaController x = MediaController.x();
                ArrayList G = this.a.H0.G();
                yx1 yx1Var4 = this.a;
                long j3 = yx1Var4.h7;
                boolean z5 = !yx1Var4.H0.R;
                if (yx1Var4.B4) {
                    long c = yx1Var4.c();
                    z = z5;
                    j2 = c;
                } else {
                    z = z5;
                    j2 = 0;
                }
                boolean m0 = x.m0(G, fi7Var, j3, z, null, j2);
                if (m0 && (y22Var2 = this.a.g4) != null) {
                    y22Var2.a(fi7Var, "open_media", ui4.f(fi7Var), null, true);
                }
                return m0;
            }
        }
        return false;
    }

    public final boolean g() {
        yx1 yx1Var = this.a;
        if (uwc.D(yx1Var.f)) {
            return true;
        }
        TLRPC.Chat chat = yx1Var.e;
        if (chat != null) {
            return !hh2.T(chat) || yx1Var.e.megagroup;
        }
        return false;
    }

    @Override // xf2
    public final void g0(eg2 eg2Var) {
        fi7 messageObject = eg2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader == null || TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            return;
        }
        String N0 = xo6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
        if (TextUtils.isEmpty(N0)) {
            N0 = xo6.M0(2131746155, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
        fi7.d(spannableStringBuilder, false);
        ai7 currentMessagesGroup = eg2Var.getCurrentMessagesGroup();
        yx1 yx1Var = this.a;
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.e;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if ((((xh7) arrayList.get(i)).l & 1) != 0) {
                    fi7 fi7Var = (fi7) currentMessagesGroup.d.get(i);
                    if (fi7Var != messageObject) {
                        int childCount = yx1Var.E0.getChildCount();
                        for (int i2 = 0; i2 < childCount; i2++) {
                            View childAt = yx1Var.E0.getChildAt(i2);
                            if (childAt instanceof eg2) {
                                eg2 eg2Var2 = (eg2) childAt;
                                if (fi7Var.U(eg2Var2.getMessageObject())) {
                                    eg2Var = eg2Var2;
                                }
                            }
                        }
                        messageObject = fi7Var;
                    }
                } else {
                    i++;
                }
            }
        }
        yx1Var.wc(messageObject, spannableStringBuilder, 1);
        eg2Var.Z3(1, false, true);
    }

    @Override // xf2
    public final boolean g1(eg2 eg2Var, int i) {
        yx1 yx1Var = this.a;
        return yx1Var.Fc != 0 && eg2Var.getMessageObject() != null && yx1Var.Fc == eg2Var.getMessageObject().i1() && yx1Var.Gc == i;
    }

    @Override // xf2
    public final void g2() {
        yx1 yx1Var = this.a;
        if (!yx1Var.getUserConfig().p()) {
            d61.b0(yx1Var).Q(R.raw.star_premium_2, 36, cn.R2(xo6.H(',', "UnlockSimilarChannelsPremium", yx1Var.getMessagesController().r4.g2.f()), -1, 0, new qw1(this, (byte) 4), null)).j();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", yx1Var.p6);
        bundle.putInt("start_from", 10);
        yx1Var.presentFragment(new f07(bundle, yx1Var.t1.getSharedMediaPreloader()));
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(eg2 eg2Var, TLRPC.Chat chat, int i, boolean z) {
        int i2;
        dt1 dt1Var;
        dt1 dt1Var2;
        xi4 xi4Var;
        yx1 yx1Var = this.a;
        TLRPC.Chat chat2 = yx1Var.e;
        if (chat2 != null) {
            long j = chat.id;
            long j2 = chat2.id;
            if (j == j2) {
                qt1 qt1Var = yx1Var.t1;
                if (qt1Var != null && i == 0) {
                    qt1Var.e(false, false);
                    return;
                } else {
                    if (eg2Var.getMessageObject() != null) {
                        yx1Var.l(i, eg2Var.getMessageObject().i1(), true, 0, false, 0);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            if (j == j2 && !yx1Var.q8()) {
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
        y22 y22Var = yx1Var.g4;
        if (y22Var != null) {
            fi7 messageObject = eg2Var.getMessageObject();
            TLRPC.MessageFwdHeader messageFwdHeader = (messageObject == null || messageObject.i1() <= 0) ? null : messageObject.k.fwd_from;
            if (messageFwdHeader != null) {
                TLRPC.Peer peer = messageFwdHeader.from_id;
                if ((peer instanceof TLRPC.TL_peerChannel) && peer.channel_id == chat.id) {
                    int currentAccount = y22Var.r.getCurrentAccount();
                    String str = y22Var.y;
                    long E0 = fi7.E0(messageObject.k);
                    int i1 = messageObject.i1();
                    long j3 = chat.id;
                    int i3 = messageFwdHeader.channel_post;
                    int g = ui4.g(currentAccount);
                    long nextLong = Utilities.b.nextLong();
                    if (str.equals("saved")) {
                        xi4Var = null;
                    } else {
                        xi4Var = new xi4(-j3, 0L, i3, "open_channel", null, str, null, g, nextLong);
                        xi4Var.k = E0;
                        xi4Var.l = i1;
                    }
                    if (xi4Var != null) {
                        aj4 aj4Var = ui4.h;
                        cf cfVar = new cf(currentAccount, (Object) xi4Var, (byte) 25);
                        aj4Var.b = bundle;
                        aj4Var.c = cfVar;
                    }
                }
            }
        }
        if (z) {
            l31 l31Var = yx1Var.Jc;
            if (l31Var != null) {
                l31Var.a(true);
                yx1Var.Jc = null;
            }
            if (eg2Var != null && eg2Var.getMessageObject() != null) {
                dt1Var2 = new dt1(yx1Var, eg2Var.getMessageObject().i1(), eg2Var, (byte) 0);
                yx1Var.Jc = dt1Var2;
                if (yx1Var.getMessagesController().C(bundle, yx1Var, eg2Var.getMessageObject(), dt1Var2)) {
                    return;
                }
                yx1 yx1Var2 = new yx1(bundle);
                if (dt1Var2 == null || i2 == 0) {
                    yx1Var.presentFragment(yx1Var2);
                    return;
                }
                dt1 dt1Var3 = dt1Var2;
                cn.h3(new fl7((Object) this, (Object) dt1Var3, (Object) chat, i2, (Object) yx1Var2, (byte) 9), 5000L);
                dt1Var3.d();
                return;
            }
            dt1Var = null;
            yx1Var.Jc = null;
        } else {
            dt1Var = null;
        }
        dt1Var2 = dt1Var;
        if (yx1Var.getMessagesController().C(bundle, yx1Var, eg2Var.getMessageObject(), dt1Var2)) {
        }
    }

    @Override // xf2
    public final void h1(eg2 eg2Var, boolean z) {
        e(eg2Var, z, false, false);
    }

    @Override // xf2
    public final n6c h2() {
        return this.a.C9;
    }

    public final void i(eg2 eg2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, eg2Var.getMessageObject(), null)) {
                eVar.presentFragment(new yx1(bundle));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    @Override // xf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i0(eg2 eg2Var, boolean z) {
        fi7 messageObject;
        ai7 currentMessagesGroup = eg2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (fi7) arrayList.get(0);
                if (messageObject != null) {
                    yx1 yx1Var = this.a;
                    boolean z2 = !yx1Var.yd && messageObject.i1() == yx1Var.xd;
                    if (!z) {
                        return z2;
                    }
                    if (z2 && System.currentTimeMillis() - yx1Var.zd > 1000) {
                        return true;
                    }
                }
                return false;
            }
        }
        messageObject = eg2Var.getMessageObject();
        if (messageObject != null) {
        }
        return false;
    }

    @Override // xf2
    public final void i2(eg2 eg2Var) {
        this.a.Sa(eg2Var);
    }

    @Override // xf2
    public final void j() {
        org.telegram.messenger.a.t();
        boolean z = g41.a;
        org.telegram.messenger.a.q();
        m31.u(this.a.getParentActivity(), g41.g);
    }

    @Override // xf2
    public final void j0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        yx1 yx1Var = this.a;
        if (yx1Var.h8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) p1c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) p1c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
        if (yx1Var.getParentActivity() != null) {
            if (yx1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                if (tL_inlineButtonTypeCopy == null) {
                    if (tL_inlineButtonTypeUrl != null) {
                        yx1Var.va(null, tL_inlineButtonTypeUrl.url, true, eg2Var, eg2Var.getMessageObject());
                        try {
                            eg2Var.performHapticFeedback(0, 1);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                String str = tL_inlineButtonTypeCopy.copy_text;
                i01 i01Var = new i01(1, (h8c) yx1Var.Ma, (Context) yx1Var.getParentActivity(), false);
                i01Var.E();
                i01Var.R = str;
                i01Var.S = false;
                i01Var.T = true;
                CharSequence[] charSequenceArr = {xo6.M0(2131751690, null)};
                jj jjVar = new jj((Object) yx1Var, (Object) str, (byte) 3);
                i01Var.O = charSequenceArr;
                i01Var.N = jjVar;
                yx1Var.showDialog(i01Var);
            }
        }
    }

    @Override // xf2
    public final void j1(ci7 ci7Var) {
        StaticLayout staticLayout = ci7Var.e;
        if (staticLayout == null || staticLayout.getText() == null) {
            return;
        }
        String charSequence = ci7Var.e.getText().toString();
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new zo2(ci7Var.O, charSequence, false), 0, spannableString.length(), 33);
        cn.g(spannableString);
        d61.b0(this.a).i(xo6.M0(2131751945, null)).j();
    }

    @Override // xf2
    public final void k(eg2 eg2Var) {
        yx1 yx1Var = this.a;
        yx1Var.getNotificationCenter().k(j38.t3, Long.valueOf(yx1Var.p6), eg2Var);
    }

    public final void l(TLRPC.Chat chat) {
        if (chat != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    @Override // xf2
    public final void l0(eg2 eg2Var, int i, int i2) {
        fi7 messageObject;
        TLRPC.TL_factCheck V0;
        String str;
        yx1 yx1Var = this.a;
        ws5 ws5Var = yx1Var.T1;
        if (ws5Var != null) {
            ws5Var.f(true);
        }
        if (yx1Var.getParentActivity() == null || (messageObject = eg2Var.getMessageObject()) == null || (V0 = messageObject.V0()) == null || V0.country == null) {
            return;
        }
        try {
            str = new Locale("", V0.country).getDisplayCountry(xo6.D0().y);
        } catch (Exception e) {
            tk4.g(e, true);
            str = V0.country;
        }
        ws5 ws5Var2 = new ws5(yx1Var.getParentActivity(), 3);
        ws5Var2.r(true);
        ws5Var2.O = Layout.Alignment.ALIGN_NORMAL;
        ws5Var2.d = -1L;
        ws5Var2.a0 = true;
        ws5Var2.e = true;
        ws5Var2.s(12.0f);
        yx1Var.T1 = ws5Var2;
        ws5Var2.u0 = new dl1(this, ws5Var2, (byte) 23);
        ws5Var2.v(cn.W2(xo6.a0(null, null, 2131750771, str)));
        yx1Var.T1.l(yx1Var.P, null);
        yx1Var.q1.addView(yx1Var.T1, mgf.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
        yx1Var.q1.post(new at1((Object) this, (Object) eg2Var, i2, i, (byte) 2));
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
                yx1 yx1Var = this.a;
                TLRPC.User user2 = yx1Var.f;
                if (user2 != null && user2.id == j && yx1Var.k4 == 0 && yx1Var.t1 != null) {
                    i3 = ((e) yx1Var).currentAccount;
                    if (nu0.m0(i3, user.id) != null) {
                        yx1Var.t1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) yx1Var).currentAccount;
                    nu0 m0 = nu0.m0(i, user.id);
                    if (m0 != null) {
                        yx1Var.presentFragment(m0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = yx1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.V3(i4);
                Activity parentActivity = yx1Var.getParentActivity();
                i2 = ((e) yx1Var).classGuid;
                cn.k3(parentActivity, i2);
                yx1Var.presentFragment(profileActivity);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xf2
    public final boolean m0(eg2 eg2Var, TLRPC.Chat chat) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        se0 se0Var;
        int i6;
        int i7;
        pu1 pu1Var;
        ou1 ou1Var;
        if (!g()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(hh2.K(chat, false));
        yx1 yx1Var = this.a;
        byte b = 1;
        int i8 = (isEmpty || yx1Var.e == null || ((pu1Var = yx1Var.h1) != null && pu1Var.getVisibility() == 0) || ((ou1Var = yx1Var.X) != null && ou1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat2 = yx1Var.e;
        int i9 = (chat2 == null || !(yx1Var.w4 == 0 || yx1Var.B4) || (hh2.T(chat2) && !yx1Var.e.megagroup)) ? 0 : 1;
        TLRPC.Chat chat3 = yx1Var.e;
        int i10 = (chat3 == null || chat3.id != chat.id || yx1Var.q8()) ? 1 : 0;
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
        TLRPC.ChatFull O0 = yx1Var.getMessagesController().O0(chat.id);
        if (O0 != null) {
            se0Var = se0.a(chat, O0, ye0VarArr);
            i4 = i8;
            i5 = i9;
            i3 = i10;
            str = null;
        } else {
            i2 = ((e) yx1Var).classGuid;
            xz5 m = xz5.m(hwc.w0, 0, chat);
            xz5 m2 = xz5.m(hwc.w0, 1, chat);
            String str2 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            i3 = i10;
            i4 = i8;
            i5 = i9;
            str = null;
            se0Var = new se0(m, m2, null, str2, null, null, chatPhoto != null ? chatPhoto.strippedBitmap : null, chat, ye0VarArr, new re0(i2, j38.V, chat));
        }
        if (vq4.h(se0Var)) {
            vq4.q().G((ViewGroup) yx1Var.fragmentView, yx1Var.Ma, se0Var, new eg((Object) this, (Object) chat, (Object) eg2Var, (byte) 16));
            return true;
        }
        g76 K = g76.K(yx1Var, eg2Var);
        K.b(R.drawable.msg_openprofile, xo6.M0(2131747348, str), new tw1(this, chat, b), false);
        if (chat.broadcast) {
            i6 = R.drawable.msg_channel;
            i7 = 2131747373;
        } else {
            i6 = R.drawable.msg_discussion;
            i7 = 2131747361;
        }
        K.l(i6, xo6.M0(i7, str), new jr1(this, eg2Var, chat, (byte) 5), i3);
        K.l(R.drawable.msg_mention, xo6.M0(2131748245, str), new tw1(this, chat, (byte) 2), i4);
        K.l(R.drawable.msg_search, xo6.M0(2131753712, str), new tw1(this, chat, (byte) 3), i5);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -cn.M(48.0f));
        K.c0();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x066a, code lost:
    
        if (r0.exists() == false) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x072d, code lost:
    
        if (r2.startsWith("text/x-web-markdown") == false) goto L203;
     */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0772 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    @Override // xf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n0(eg2 eg2Var, float f, float f2, boolean z) {
        y22 y22Var;
        int i;
        fi7 fi7Var;
        boolean z2;
        fi7 fi7Var2;
        long j;
        long j2;
        long j3;
        File file;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        int i2;
        fi7 messageObject = eg2Var.getMessageObject();
        int i3 = messageObject.D;
        TLRPC.Message message2 = messageObject.k;
        int i4 = 2;
        if (i3 == 23) {
            TLRPC.MessageMedia messageMedia2 = message2.media;
            TL_stories.StoryItem storyItem = messageMedia2.storyItem;
            if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                return;
            }
            storyItem.dialogId = km3.n(messageMedia2.peer);
            storyItem.messageId = messageObject.i1();
            storyItem.messageType = 2;
            kqb.b(storyItem, this.a.f);
            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), messageObject.k.media.storyItem, cqb.a(this.a.E0));
            return;
        }
        byte b = 1;
        if (fi7.X4(message2)) {
            i2 = ((e) this.a).currentAccount;
            if (ix3.q(i2).b(messageObject.k) == 1) {
                messageObject.P = true;
            }
        } else {
            messageObject.P = true;
        }
        if (messageObject.y4()) {
            this.a.e6(eg2Var, false, false, f, f2, true, false, false);
            return;
        }
        if (messageObject.z4()) {
            return;
        }
        byte b2 = 0;
        if (z && (message = messageObject.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && !TextUtils.isEmpty(webPage.url)) {
            String str = messageObject.k.media.webpage.url;
            cn.L0(str, false);
            if (this.a.Aa(str, eg2Var, null, messageObject.i1(), 2)) {
                return;
            }
            l31 l31Var = this.a.Jc;
            if (l31Var != null) {
                l31Var.a(true);
            }
            this.a.Jc = eg2Var.getMessageObject() != null ? new bx1(this, eg2Var, b2) : null;
            m31.t(this.a.getParentActivity(), Uri.parse(str), true, false, false, this.a.Jc, null, false, true, false, false);
            return;
        }
        if (messageObject.f3()) {
            rw1 rw1Var = new rw1(this, messageObject, b2);
            TLRPC.MessageMedia r1 = fi7.r1(messageObject.k);
            TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) (TLRPC.TL_messageMediaDice.class.isInstance(r1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaDice.class.cast(r1) : null);
            if (tL_messageMediaDice == null || !TextUtils.equals("🎲", tL_messageMediaDice.emoticon)) {
                rw1Var.run();
                return;
            }
            pq7 messagesController = this.a.getMessagesController();
            se seVar = new se(this, messageObject, rw1Var, (byte) 12);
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
            messagesController.getConnectionsManager().sendRequestTyped(new TLMethod_messages_getEmojiGameInfo(), new oc((byte) 0), new yl7(messagesController, (byte) 5));
            return;
        }
        if ((messageObject.Q2() && (!messageObject.P2() || (this.a.fb.e.containsKey(y24.p(fi7.V(messageObject.I0()))) && this.a.f != null))) || messageObject.h4()) {
            this.a.pb(eg2Var);
            yx1 yx1Var = this.a;
            yx1Var.fb.k(eg2Var, yx1Var, true);
            this.a.E0.P0(false);
            return;
        }
        byte b3 = 6;
        if (messageObject.A5()) {
            hp1 Lb = this.a.Lb(messageObject, false);
            ij2 Kb = this.a.Kb(messageObject);
            eg2Var.invalidate();
            final SecretMediaViewer d = SecretMediaViewer.d();
            final Activity parentActivity = this.a.getParentActivity();
            int i5 = hwc.w0;
            d.a = i5;
            ImageReceiver imageReceiver = d.h;
            imageReceiver.d = i5;
            if (d.b != parentActivity) {
                d.b = parentActivity;
                d.i1 = new hda(parentActivity, null);
                if6 if6Var = new if6((byte) 19, parentActivity, d);
                d.d = if6Var;
                if6Var.setBackgroundDrawable(d.n0);
                d.d.setFocusable(true);
                d.d.setFocusableInTouchMode(true);
                d.d.setClipChildren(false);
                d.d.setClipToPadding(false);
                d.e = new wga(d, parentActivity);
                View view = new View(parentActivity);
                d.f = view;
                view.setBackgroundColor(2130706432);
                d.e.addView(d.f, mgf.e(-1, -2, 80));
                d.e.setFocusable(false);
                d.d.addView(d.e);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d.e.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.gravity = 51;
                d.e.setLayoutParams(layoutParams);
                d.e.setFitsSystemWindows(true);
                d.e.setOnApplyWindowInsetsListener(new zy0(d, (byte) 2));
                d.e.setSystemUiVisibility(1792);
                GestureDetector gestureDetector = new GestureDetector(d.e.getContext(), d);
                d.N0 = gestureDetector;
                gestureDetector.setOnDoubleTapListener(d);
                p40 p40Var = new p40(b3, parentActivity, d);
                d.J = p40Var;
                p40Var.setTitleColor(-1);
                d.J.setSubtitleColor(-1);
                d.J.setBackgroundColor(2130706432);
                d.J.setOccupyStatusBar(true);
                d.J.K(1090519039, false);
                d.J.L(-1, false);
                d.J.setBackButtonImage(R.drawable.ic_ab_back);
                d.J.setTitleRightMargin(cn.M(70.0f));
                d.e.addView(d.J, mgf.c(-2.0f, -1));
                d.J.setActionBarMenuOnItemClick(new v49(d, (byte) 13));
                ws5 ws5Var = new ws5(parentActivity, 1);
                d.r = ws5Var;
                ws5Var.p(1.0f, -26.0f);
                d.r.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
                d.e.addView(d.r, mgf.d(-1, 80.0f, 53, 0.0f, 48.0f, 0.0f, 0.0f));
                iga igaVar = new iga(d, parentActivity);
                d.n = igaVar;
                d.e.addView(igaVar, mgf.d(j38.D1, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
                zp8 zp8Var = new zp8(d, (byte) 16);
                d.W = new jga(d, parentActivity);
                View view2 = new View(parentActivity);
                d.V = view2;
                view2.setBackgroundColor(2130706432);
                d.W.addView(d.V, mgf.e(-1, -1, j38.D1));
                p5b p5bVar = new p5b(d.e.getContext());
                d.U = p5bVar;
                p5bVar.setTextColor(-1);
                d.U.setGravity(53);
                d.U.setTextSize(14);
                d.U.setImportantForAccessibility(2);
                d.W.addView(d.U, mgf.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
                x79 x79Var = new x79((byte) 4, parentActivity, d);
                d.T = x79Var;
                u2d u2dVar = new u2d(x79Var);
                d.S = u2dVar;
                u2dVar.z = cn.M(2.0f);
                u2d u2dVar2 = d.S;
                u2dVar2.k = 872415231;
                u2dVar2.l = 872415231;
                u2dVar2.m = -1;
                u2dVar2.n = -1;
                u2dVar2.A = 1509949439;
                u2dVar2.j = zp8Var;
                d.W.addView(d.T);
                d.e.addView(d.W, mgf.e(-1, 48, 80));
                hs8 hs8Var = new hs8(null, new cb3(), (byte) 1);
                d.a0 = hs8Var;
                hs8Var.j0 = true;
                hs8Var.h0 = false;
                ut8 ut8Var = new ut8(d.e.getContext());
                d.b0 = ut8Var;
                ut8Var.setFactory(new ViewSwitcher.ViewFactory() { // from class: ega
                    @Override // android.widget.ViewSwitcher.ViewFactory
                    public final View makeView() {
                        SecretMediaViewer secretMediaViewer = SecretMediaViewer.this;
                        return new tt8(parentActivity, secretMediaViewer.c0, secretMediaViewer.a0, new os0(secretMediaViewer, (byte) 3), new dga());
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
                imageView.setBackground(l8c.I(cn.M(64.0f), 1711276032));
                mw8 mw8Var = new mw8(28);
                d.Y = mw8Var;
                mw8Var.setCallback(d.X);
                d.X.setImageDrawable(d.Y);
                d.X.setScaleType(ImageView.ScaleType.CENTER);
                d.X.setScaleX(0.6f);
                d.X.setScaleY(0.6f);
                d.X.setAlpha(0.0f);
                d.X.setPivotX(cn.M(32.0f));
                d.X.setPivotY(cn.M(32.0f));
                d.e.addView(d.X, mgf.e(64, 64, 17));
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
                x6c m = d.a0.m(d.d.getContext());
                cn.F2(m);
                d.e.addView(m);
                d.a0.Q(d.e);
                d.a0.i0 = true;
            }
            SecretMediaViewer.d().h(messageObject, this.a.ob, Lb, Kb);
            return;
        }
        if (fi7.R2(messageObject.I0()) && fi7.m1(messageObject.I0()) != null) {
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(fi7.m1(messageObject.I0()));
            yx1 yx1Var2 = this.a;
            o54 o54Var = new o54(yx1Var2, yx1Var2.getParentActivity(), this.a.Ma, arrayList3);
            boolean c8 = this.a.c8();
            o54Var.j0 = c8;
            o54Var.h = c8;
            this.a.showDialog(o54Var);
            return;
        }
        if (fi7.n1(messageObject.k) != null) {
            iob iobVar = new iob(this.a.getParentActivity(), this.a, fi7.n1(messageObject.k), null, (this.a.h1.getVisibility() == 0 || !((chat = this.a.e) == null || hh2.t(chat))) ? null : this.a.e0, this.a.Ma);
            boolean c82 = this.a.c8();
            iobVar.j0 = c82;
            iobVar.h = c82;
            this.a.showDialog(iobVar);
            return;
        }
        if (fi7.X4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.m5()) || fi7.F3(messageObject.k))) {
            if (messageObject.C4()) {
                if (fi7.F3(messageObject.k) || fi7.d4(messageObject.k)) {
                    this.a.fa(messageObject, true, false);
                    if (messageObject.T0 != null) {
                        l31 l31Var2 = this.a.Jc;
                        if (l31Var2 != null) {
                            l31Var2.a(true);
                        }
                        this.a.Jc = eg2Var.getMessageObject() != null ? new bx1(this, eg2Var, b) : null;
                        Activity parentActivity2 = this.a.getParentActivity();
                        Uri parse = Uri.parse(messageObject.T0);
                        yx1 yx1Var3 = this.a;
                        m31.t(parentActivity2, parse, true, false, false, yx1Var3.Jc, null, false, yx1Var3.getMessagesController().r4.P2.f, false, false);
                        return;
                    }
                    return;
                }
                if (fi7.X4(messageObject.k)) {
                    this.a.fa(messageObject, true, false);
                }
            }
            if (messageObject.P0() > 0.0d && messageObject.o2() > 0 && !messageObject.r3) {
                messageObject.c0 = (float) (messageObject.o2() / messageObject.P0());
            }
            if (!this.a.Da(eg2Var, messageObject) || (y22Var = this.a.g4) == null) {
                return;
            }
            y22Var.a(messageObject, "open_media", ui4.f(messageObject), null, false);
            return;
        }
        int i6 = messageObject.D;
        if (i6 == 3) {
            this.a.Lb(messageObject, true);
            try {
                String str2 = messageObject.k.attachPath;
                File file2 = (str2 == null || str2.length() == 0) ? null : new File(messageObject.k.attachPath);
                if (file2 == null || !file2.exists()) {
                    ok4 fileLoader = this.a.getFileLoader();
                    TLRPC.Message message3 = messageObject.k;
                    fileLoader.getClass();
                    file2 = ok4.P(message3, false, true);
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
                tk4.g(e, true);
                this.a.L4(messageObject);
                return;
            }
        }
        if (i6 == 4) {
            if (cn.L1(this.a)) {
                boolean O3 = messageObject.O3();
                yx1 yx1Var4 = this.a;
                if (!O3) {
                    eq6 eq6Var = new eq6(yx1Var4.h != null ? 0 : 3);
                    eq6Var.P0 = this.a;
                    eq6Var.O0(messageObject);
                    this.a.presentFragment(eq6Var);
                    return;
                }
                TLRPC.Chat chat2 = yx1Var4.e;
                if (chat2 != null && !hh2.n(chat2) && !this.a.e.megagroup) {
                    i4 = 6;
                }
                eq6 eq6Var2 = new eq6(i4);
                eq6Var2.P0 = this.a;
                eq6Var2.O0(messageObject);
                this.a.presentFragment(eq6Var2);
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
                ok4 fileLoader2 = this.a.getFileLoader();
                TLRPC.Message message4 = messageObject.k;
                fileLoader2.getClass();
                File P = ok4.P(message4, false, true);
                if (P.exists()) {
                    file = P;
                }
            }
            k8c r = l8c.r(file, messageObject.M0(), null, true);
            yx1 yx1Var5 = this.a;
            if (r != null) {
                yx1Var5.presentFragment(new hbc(r));
                return;
            }
            yx1Var5.R4 = -1;
        }
        if (messageObject.x()) {
            PhotoViewer r0 = PhotoViewer.r0();
            yx1 yx1Var6 = this.a;
            r0.U1(null, yx1Var6, yx1Var6.Ma);
            PhotoViewer r02 = PhotoViewer.r0();
            yx1 yx1Var7 = this.a;
            if (messageObject.D != 0) {
                j = yx1Var7.p6;
                j2 = yx1Var7.h7;
                j3 = yx1Var7.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            fi7Var = messageObject;
            r02.m1(fi7Var, yx1Var7, j, j2, j3, this.a.ob);
            z2 = true;
        } else {
            fi7Var = messageObject;
            z2 = false;
        }
        Pattern pattern = bz6.a;
        String U0 = fi7Var.U0();
        if (!"md".equalsIgnoreCase(U0) && !"mkd".equalsIgnoreCase(U0) && !"mdwn".equalsIgnoreCase(U0) && !"mkdn".equalsIgnoreCase(U0) && !"mdown".equalsIgnoreCase(U0) && !"markdown".equalsIgnoreCase(U0)) {
            String x1 = fi7Var.x1();
            if (x1 != null) {
                String lowerCase = x1.toLowerCase();
                if (!lowerCase.startsWith("text/markdown")) {
                    if (!lowerCase.startsWith("text/x-markdown")) {
                    }
                }
            }
            if (!bz6.g(fi7Var)) {
                fi7Var2 = fi7Var;
                if (z2) {
                    try {
                        cn.v2(fi7Var2, this.a.getParentActivity(), this.a.Ma, false);
                        return;
                    } catch (Exception e2) {
                        tk4.g(e2, true);
                        this.a.L4(fi7Var2);
                        return;
                    }
                }
                return;
            }
        }
        fi7Var2 = fi7Var;
        yx1 yx1Var8 = this.a;
        if (yx1Var8.getParentActivity() != null) {
            ef efVar = new ef(3, yx1Var8.Ma, yx1Var8.getParentActivity());
            efVar.setCanceledOnTouchOutside(false);
            boolean[] zArr = {false};
            efVar.setOnCancelListener(new cr1(zArr, (byte) 0));
            efVar.r(150L);
            new Thread(new dr1(yx1Var8, fi7Var2, efVar, zArr, (byte) 0)).start();
        }
        z2 = true;
        if (z2) {
        }
    }

    @Override // xf2
    public final void o(eg2 eg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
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
        h8c h8cVar;
        h8c h8cVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        fi7 messageObject = eg2Var.getMessageObject();
        TLRPC.MessageMedia q1 = fi7.q1(messageObject);
        if (messageMedia == null || messageObject == null || !(q1 instanceof TLRPC.TL_messageMediaPoll)) {
            return;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) q1;
        TLRPC.WebPage webPage = messageMedia.webpage;
        if (webPage != null) {
            r1(eg2Var, webPage, webPage.url, messageMedia.safe);
            return;
        }
        TLRPC.GeoPoint geoPoint = messageMedia.geo;
        yx1 yx1Var = this.a;
        if (geoPoint != null) {
            if (cn.L1(yx1Var)) {
                fx1 fx1Var = new fx1(3);
                h8cVar2 = ((e) yx1Var).resourceProvider;
                fx1Var.setResourceProvider(h8cVar2);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = yx1Var.getMessagesController().B1(yx1Var.a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                tL_messageMediaGeo.geo = messageMedia.geo;
                String str = messageMedia.address;
                if (str == null) {
                    str = (pollAnswer == null || (tL_textWithEntities = pollAnswer.text) == null) ? "" : tL_textWithEntities.text;
                }
                tL_messageMediaGeo.address = str;
                tL_message.media = tL_messageMediaGeo;
                fx1Var.Y0 = false;
                fx1Var.O0(new fi7(hwc.w0, tL_message, false, false));
                yx1Var.presentFragment(fx1Var);
                return;
            }
            return;
        }
        if (fi7.X2(messageMedia.document)) {
            p13.e().m(yx1Var.getParentActivity());
            p13.e().l(new gx1(this, tL_messageMediaPoll, pollAnswer, eg2Var));
            p13 e = p13.e();
            TLRPC.Document document4 = messageMedia.document;
            int i9 = fi7.R2(document4) ? 2 : 0;
            fi7 messageObject2 = eg2Var.getMessageObject();
            h8cVar = ((e) yx1Var).resourceProvider;
            e.j(document4, null, "", null, null, i9, false, messageObject2, h8cVar, j38.d3);
            return;
        }
        if (fi7.V3(messageMedia.document)) {
            fi7 fi7Var = MediaController.x().y0;
            if (MediaController.x().H(messageObject) && fi7Var != null) {
                if (fi7Var.m0 == (i == -3)) {
                    if (MediaController.x().G()) {
                        MediaController.x().Q(fi7Var);
                        return;
                    } else {
                        MediaController.x().P(fi7Var, true);
                        return;
                    }
                }
            }
            TLRPC.Message message = messageObject.k;
            TLRPC.TL_message U5 = yx1.U5(message);
            U5.media = messageMedia;
            U5.attachPath = jy8.c(i, message);
            ArrayList arrayList = new ArrayList();
            i8 = ((e) yx1Var).currentAccount;
            fi7 fi7Var2 = new fi7(i8, U5, false, true);
            fi7Var2.m0 = i == -3;
            arrayList.add(fi7Var2);
            if (MediaController.x().H(messageObject)) {
                MediaController.x().l(false, true, false, false);
            }
            MediaController.x().m0(arrayList, fi7Var2, 0L, true, null, 0L);
            return;
        }
        TLRPC.Document document5 = messageMedia.document;
        if (document5 != null && !fi7.W4(document5)) {
            i6 = ((e) yx1Var).currentAccount;
            TLRPC.Document document6 = messageMedia.document;
            sl4 sl4Var = new sl4(i6, messageObject, document6, jy8.c(i, messageObject.k));
            if (sl4Var.g) {
                ok4.I(i6).g(document6);
                sl4Var.a();
                eg2Var.W();
                return;
            }
            if (!sl4Var.f) {
                ok4.I(i6).a0(document6, messageObject, 2, 0);
                sl4Var.a();
                eg2Var.W();
                return;
            }
            TLRPC.Message message2 = messageObject.k;
            TLRPC.TL_message U52 = yx1.U5(message2);
            U52.media = messageMedia;
            U52.attachPath = jy8.c(i, message2);
            i7 = ((e) yx1Var).currentAccount;
            hx1 hx1Var = new hx1(i7, U52, false, true);
            if (!fi7.y(messageMedia.document)) {
                try {
                    cn.v2(hx1Var, yx1Var.getParentActivity(), yx1Var.Ma, false);
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    yx1Var.L4(hx1Var);
                    return;
                }
            }
            PhotoViewer.r0().U1(null, yx1Var, yx1Var.Ma);
            PhotoViewer r0 = PhotoViewer.r0();
            if (hx1Var.D != 0) {
                j = yx1Var.p6;
                j2 = yx1Var.h7;
                j3 = yx1Var.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            r0.m1(hx1Var, yx1Var, j, j2, j3, yx1Var.ob);
            return;
        }
        TLRPC.Message message3 = messageObject.k;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
        if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || fi7.W4(document3))) {
            i2 = messageMedia3 == messageMedia ? arrayList3.size() : -1;
            TLRPC.TL_message U53 = yx1.U5(message3);
            U53.media = messageMedia3;
            U53.attachPath = jy8.c(-2, message3);
            i5 = ((e) yx1Var).currentAccount;
            arrayList3.add(new yw1(i5, U53, false, true));
            arrayList2.add(-2);
        } else {
            i2 = -1;
        }
        if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || fi7.W4(document2))) {
            if (messageMedia2 == messageMedia) {
                i2 = arrayList3.size();
            }
            TLRPC.TL_message U54 = yx1.U5(message3);
            U54.media = messageMedia2;
            U54.attachPath = jy8.c(-3, message3);
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            U54.message = pollResults2.solution;
            U54.entities = pollResults2.solution_entities;
            i4 = ((e) yx1Var).currentAccount;
            arrayList3.add(new zw1(i4, U54, false, true));
            arrayList2.add(-3);
        }
        aec.b(tL_messageMediaPoll.poll, yx1Var.getUserConfig().e());
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
        if (arrayList4 == null) {
            arrayList4 = poll.answers;
        }
        int i10 = i2;
        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
            TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
            TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
            if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || fi7.W4(document))) {
                if (pollAnswer2.unshuffled_index == i) {
                    i10 = arrayList3.size();
                }
                TLRPC.TL_message U55 = yx1.U5(message3);
                U55.media = messageMedia4;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                U55.message = tL_textWithEntities2.text;
                U55.entities = tL_textWithEntities2.entities;
                U55.attachPath = jy8.c(pollAnswer2.unshuffled_index, message3);
                i3 = ((e) yx1Var).currentAccount;
                arrayList3.add(new ax1(i3, U55, false, true));
                arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
            }
        }
        if (i10 <= -1 || arrayList3.isEmpty()) {
            return;
        }
        messageObject.s0 = arrayList2;
        PhotoViewer.r0().U1(null, yx1Var, yx1Var.Ma);
        PhotoViewer.r0().o1(arrayList3, i10, yx1Var.a(), 0L, 0L, yx1Var.pb);
    }

    @Override // xf2
    public final void o0() {
        eg2 eg2Var;
        fi7 messageObject;
        ho l;
        yx1 yx1Var = this.a;
        if (yx1Var.E3 || yxa.u0 || yx1Var.E0 == null || yx1Var.getParentActivity() == null || yx1Var.fragmentView == null) {
            return;
        }
        ws5 ws5Var = yx1Var.M2;
        if (ws5Var == null) {
            int indexOfChild = yx1Var.q1.indexOfChild(yx1Var.Y);
            if (indexOfChild == -1) {
                return;
            }
            ws5 D4 = yx1Var.D4(250.0f, 3, indexOfChild + 1, false);
            yx1Var.M2 = D4;
            D4.d = 10000L;
            D4.n(yx1Var.getParentActivity().getResources().getDrawable(R.drawable.tooltip_sound).mutate());
            yx1Var.M2.v(xo6.M0(2131753716, null));
        } else if (ws5Var.c0) {
            return;
        }
        int childCount = yx1Var.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = yx1Var.E0.getChildAt(i);
            if ((childAt instanceof eg2) && (messageObject = (eg2Var = (eg2) childAt).getMessageObject()) != null && fi7.X4(messageObject.k) && (l = eg2Var.getPhotoImage().l()) != null && l.o() >= 3000 && !yx1Var.M2.c0) {
                ImageReceiver photoImage = eg2Var.getPhotoImage();
                float C7 = yx1Var.C7(eg2Var, photoImage.P0);
                float f = photoImage.R0;
                View view = (View) eg2Var.getParent();
                float C72 = yx1Var.C7(eg2Var, -eg2Var.getTop());
                if (C7 <= cn.M(80.0f)) {
                    continue;
                } else if ((C7 + f) - C72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                    yx1Var.oc = eg2Var;
                    ws5 ws5Var2 = yx1Var.M2;
                    ws5Var2.u0 = new hq1(yx1Var, (byte) 11);
                    ws5Var2.z(yx1Var.B7(eg2Var, eg2Var.getNoSoundIconCenterX()), C7, true);
                    yxa.E(true);
                    return;
                }
            }
        }
    }

    @Override // xf2
    public final void o1(eg2 eg2Var, int i) {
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
        fi7 messageObject = eg2Var.getMessageObject();
        File file = null;
        byte b = 1;
        if (i == 19) {
            l31 l31Var = this.a.Jc;
            if (l31Var != null) {
                l31Var.a(true);
            }
            this.a.Jc = eg2Var.getMessageObject() != null ? new bx1(this, eg2Var, (byte) 2) : null;
            yx1 yx1Var = this.a;
            final l31 l31Var2 = yx1Var.Jc;
            final Activity parentActivity = yx1Var.getParentActivity();
            final h8c resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            l31Var2.d();
            l31Var2.b = new tp0(atomicBoolean, (byte) 0);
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
            final String b2 = xp0.b(messageObject);
            TLRPC.Chat N0 = pq7.v1(hwc.w0).N0(Long.valueOf(-messageObject.d1()));
            final boolean z = N0 != null && hh2.V(N0);
            final long j = messageObject.k.date * 1000;
            nq0.e(messageObject, new kyc(atomicBoolean, l31Var2, z, b2, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) { // from class: up0
                public final /* synthetic */ AtomicBoolean a;
                public final /* synthetic */ l31 b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ String d;
                public final /* synthetic */ TLRPC.TL_messageMediaGiveaway e;
                public final /* synthetic */ Activity f;
                public final /* synthetic */ h8c g;

                {
                    this.e = tL_messageMediaGiveaway2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override // kyc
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
                    h8c h8cVar = this.g;
                    if (z2) {
                        xp0.d(z3, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, h8cVar);
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        xp0.e(z3, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, h8cVar);
                    }
                }
            }, new np0(atomicBoolean, l31Var2, (byte) 0));
            return;
        }
        if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z2 = g41.a;
            org.telegram.messenger.a.q();
            m31.u(this.a.getParentActivity(), g41.g);
            return;
        }
        if (i == 84) {
            this.a.Ra(eg2Var);
            return;
        }
        if (i == 80) {
            yx1 yx1Var2 = this.a;
            ro roVar = wz8.K1;
            if (yx1Var2.getParentActivity() != null) {
                yx1Var2.showDialog(new wz8(yx1Var2.getContext(), yx1Var2.getCurrentAccount(), messageObject, yx1Var2.getResourceProvider()));
                return;
            }
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 == null || (webPage = messageMedia4.webpage) == null || webPage.cached_page == null) {
                return;
            }
            y22 y22Var = this.a.g4;
            if (y22Var != null) {
                String str = webPage.url;
                dj4 dj4Var = y22Var.n;
                long uptimeMillis = SystemClock.uptimeMillis();
                if (str == null || !str.equals(dj4Var.a) || uptimeMillis - dj4Var.b >= 1000) {
                    dj4Var.a = str;
                    dj4Var.b = uptimeMillis;
                    y22Var.a(messageObject, "open_iv", null, null, false);
                }
            }
            LaunchActivity launchActivity = LaunchActivity.O1;
            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.O1.P().k(messageObject) == null) {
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
                user2 = pq7.v1(i5).a2(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            yx1 yx1Var3 = this.a;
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
                yx1Var3.presentFragment(new ProfileActivity(bundle, null));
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
                yx1Var3.showDialog(new mo8(yx1Var3, null, user2, null, file, ao8.i(str2, false), str4, str5, yx1Var3.Ma));
                return;
            } catch (Exception e) {
                tk4.g(e, true);
                return;
            }
        }
        if (i == 30) {
            this.a.presentFragment(new yx1(yz6.i(messageObject.k.media.user_id, "user_id")));
            return;
        }
        if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = pq7.v1(i4).a2(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.a2)) {
                    f = messageObject.a2.toString();
                } else if (TextUtils.isEmpty(user.phone)) {
                    String str6 = fi7.r1(messageObject.k).phone_number;
                    f = !TextUtils.isEmpty(str6) ? ao8.g().f(str6) : xo6.M0(2131747394, null);
                } else {
                    f = xyb.j(new StringBuilder("+"), user.phone, ao8.g());
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", f);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new bz2(bundle2));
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
            l31 l31Var3 = this.a.Jc;
            if (l31Var3 != null) {
                l31Var3.a(true);
            }
            this.a.Jc = eg2Var.getMessageObject() != null ? new bx1(this, eg2Var, (byte) 3) : null;
            if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                String group = matcher.group(1);
                i2 = ((e) this.a).currentAccount;
                if (x57.e0(i2).r0(group) == null) {
                    this.a.Jc.d();
                    TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_inputStickerSetShortName.short_name = group;
                    tLMethod_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                    i3 = ((e) this.a).currentAccount;
                    this.a.Jc.b = new cf((Object) this, ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_getStickerSet, new vb1(b, this, z3)), (byte) 22);
                    return;
                }
            }
            m31.t(this.a.getParentActivity(), Uri.parse(webPage2.url), true, true, false, this.a.Jc, null, false, true, false, false);
            return;
        }
        if (messageObject.C4()) {
            this.a.fa(messageObject, false, false);
            if (messageObject.T0 != null) {
                l31 l31Var4 = this.a.Jc;
                if (l31Var4 != null) {
                    l31Var4.a(true);
                }
                this.a.Jc = eg2Var.getMessageObject() != null ? new bx1(this, eg2Var, (byte) 4) : null;
                Activity parentActivity2 = this.a.getParentActivity();
                Uri parse = Uri.parse(messageObject.T0);
                yx1 yx1Var4 = this.a;
                m31.t(parentActivity2, parse, true, false, false, yx1Var4.Jc, null, false, yx1Var4.getMessagesController().r4.P2.f, false, false);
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
                        storyItem.dialogId = km3.n(tL_webPageAttributeStory.peer);
                        tL_webPageAttributeStory.storyItem.messageId = messageObject.i1();
                        tL_webPageAttributeStory.storyItem.messageType = 1;
                        this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, cqb.a(this.a.E0));
                        return;
                    }
                }
            }
            if (this.a.Aa(webPage3.url, eg2Var, null, messageObject.i1(), 2)) {
                return;
            }
            l31 l31Var5 = this.a.Jc;
            if (l31Var5 != null) {
                l31Var5.a(true);
            }
            this.a.Jc = eg2Var.getMessageObject() != null ? new bx1(this, eg2Var, b3) : null;
            m31.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.Jc, null, false, true, false, false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x068c, code lost:
    
        if (r8.paid_reactions_available == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0692, code lost:
    
        if (r6.isEmpty() != false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x06cc, code lost:
    
        if (r5.f != null) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x06d4, code lost:
    
        if (hh2.p0(r5.e) == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x06da, code lost:
    
        if (r6.isEmpty() != false) goto L183;
     */
    /* JADX WARN: Removed duplicated region for block: B:253:0x086e  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x09a9 A[LOOP:3: B:262:0x09a7->B:263:0x09a9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0a15  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0a2f  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0abb  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x094c  */
    @Override // xf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p0(eg2 eg2Var, TLRPC.PollAnswer pollAnswer) {
        kz8 kz8Var;
        TLRPC.PollAnswer pollAnswer2;
        kz8 kz8Var2;
        yx1 yx1Var;
        hz8 hz8Var;
        fi7 fi7Var;
        ViewGroup viewGroup;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        fi7 fi7Var2;
        yx1 yx1Var2;
        g76 g76Var;
        kz8 kz8Var3;
        ArrayList arrayList2;
        int size;
        int i;
        ViewGroup viewGroup2;
        kz8 kz8Var4;
        boolean z3;
        TLRPC.User user;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        boolean z4;
        byte[] bArr;
        hz8 hz8Var2;
        TLRPC.PollAnswerVoters pollAnswerVoters;
        boolean z5;
        kz8 kz8Var5;
        ArrayList arrayList3;
        byte[] bArr2;
        TLRPC.PollAnswer pollAnswer3;
        boolean z6;
        String str;
        ArrayList<TLRPC.PollAnswerVoters> arrayList4;
        hz8 hz8Var3;
        yx1 yx1Var3 = this.a;
        if (yx1Var3.getParentActivity() != null && yx1Var3.getParentActivity() != null) {
            ws5 ws5Var = yx1Var3.Q1;
            if (ws5Var != null && ws5Var.c0) {
                ws5Var.f(true);
            }
            vv1 vv1Var = yx1Var3.U1;
            if (vv1Var != null && vv1Var.c0) {
                vv1Var.f(true);
            }
            fi7 primaryMessageObject = eg2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia q1 = fi7.q1(primaryMessageObject);
            if (primaryMessageObject != null && (q1 instanceof TLRPC.TL_messageMediaPoll)) {
                yx1Var3.z5 = primaryMessageObject;
                yx1Var3.A5 = null;
                kz8 kz8Var6 = new kz8(yx1Var3.getParentActivity(), yx1Var3.getResourceProvider());
                byte[] bArr3 = pollAnswer.option;
                kz8Var6.P = eg2Var;
                kz8Var6.T = bArr3;
                fi7 messageObject = eg2Var.getMessageObject();
                kz8Var6.L = messageObject;
                kz8Var6.M = messageObject != null && messageObject.a4();
                eg2 eg2Var2 = kz8Var6.P;
                hz8 hz8Var4 = kz8Var6.d;
                if (eg2Var2 != null) {
                    kz8Var6.Q = yx1Var3.X9 - cn.M(4.0f);
                    kz8Var6.R = eg2Var.h;
                    if (eg2Var.getParent() instanceof View) {
                        View view = (View) eg2Var.getParent();
                        kz8Var6.Q = view.getY() + kz8Var6.Q;
                        kz8Var6.R = view.getY() + kz8Var6.R;
                    }
                    int width = kz8Var6.P.getWidth();
                    int height = kz8Var6.P.getHeight();
                    kz8Var6.P.getHeight();
                    iz8 iz8Var = new iz8(kz8Var6, kz8Var6.getContext(), hwc.w0, kz8Var6.P.getResourcesProvider(), bArr3, width, height);
                    kz8Var = kz8Var6;
                    kz8Var.N = iz8Var;
                    kz8Var.P.r0(iz8Var);
                    kz8Var.N.s0(kz8Var.P);
                    kz8Var.N.setDelegate(new vrf((byte) 24));
                    iz8 iz8Var2 = kz8Var.N;
                    fi7 fi7Var3 = kz8Var.L;
                    ai7 currentMessagesGroup = kz8Var.P.getCurrentMessagesGroup();
                    eg2 eg2Var3 = kz8Var.P;
                    iz8Var2.M3(fi7Var3, currentMessagesGroup, eg2Var3.I, eg2Var3.H, eg2Var3.J, false);
                    iz8 iz8Var3 = kz8Var.N;
                    iz8Var3.k6 = bArr3;
                    hz8Var4.addView(iz8Var3, new FrameLayout.LayoutParams(kz8Var.P.getWidth(), height, 51));
                    jz8 jz8Var = new jz8(kz8Var.getContext(), hwc.w0, kz8Var.P.getResourcesProvider(), width, height, (byte) 0);
                    kz8Var.O = jz8Var;
                    kz8Var.P.t0(jz8Var);
                    kz8Var.P.r0(kz8Var.O);
                    kz8Var.O.s0(kz8Var.P);
                    kz8Var.O.setDelegate(new sye());
                    jz8 jz8Var2 = kz8Var.O;
                    fi7 fi7Var4 = kz8Var.L;
                    ai7 currentMessagesGroup2 = kz8Var.P.getCurrentMessagesGroup();
                    eg2 eg2Var4 = kz8Var.P;
                    jz8Var2.M3(fi7Var4, currentMessagesGroup2, eg2Var4.I, eg2Var4.H, eg2Var4.J, false);
                    hz8Var4.addView(kz8Var.O, new FrameLayout.LayoutParams(kz8Var.P.getWidth(), height, 51));
                } else {
                    kz8Var = kz8Var6;
                }
                gu1 gu1Var = kz8Var.f;
                gu1Var.bringToFront();
                hz8 hz8Var5 = kz8Var.e;
                hz8Var5.bringToFront();
                kz8Var.n.bringToFront();
                gu1Var.w(false);
                Activity activity = kz8Var.a;
                View view2 = new View(activity);
                h8c h8cVar = kz8Var.b;
                g76 J = g76.J(hz8Var4, h8cVar, view2, true);
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) fi7.q1(kz8Var.L);
                kz8Var.Z = fi7.i5(tL_messageMediaPoll);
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
                ko0 ko0Var = kz8Var.K;
                if (pollAnswer2 != null) {
                    TLRPC.Poll poll = tL_messageMediaPoll.poll;
                    boolean z7 = (poll.closed || poll.revoting_disabled) ? false : true;
                    boolean z8 = poll.multiple_choice;
                    ArrayList arrayList5 = new ArrayList();
                    TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                    if (pollResults == null || (arrayList4 = pollResults.results) == null) {
                        z4 = z8;
                        bArr = bArr3;
                        hz8Var2 = hz8Var4;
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
                                hz8Var3 = hz8Var4;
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
                                hz8Var3 = hz8Var4;
                            }
                            arrayList4 = arrayList6;
                            i3 = i4;
                            bArr3 = bArr4;
                            hz8Var4 = hz8Var3;
                        }
                        bArr = bArr3;
                        hz8Var2 = hz8Var4;
                        pollAnswerVoters = pollAnswerVoters2;
                    }
                    if (pollAnswerVoters == null || pollAnswerVoters.voters <= 0 || !fi7.A(tL_messageMediaPoll)) {
                        kz8Var5 = kz8Var;
                        arrayList3 = arrayList5;
                        fi7Var = primaryMessageObject;
                        bArr2 = bArr;
                        hz8Var = hz8Var2;
                    } else {
                        kn9 kn9Var = new kn9(yx1Var3.getCurrentAccount(), h8cVar, activity);
                        g76 M = J.M();
                        M.W(l8c.q1(0.06f, l8c.u0(l8c.y8, h8cVar)));
                        ao0 k = fie.k(h8cVar);
                        View view3 = M.I;
                        arrayList3 = arrayList5;
                        byte b = 0;
                        if (view3 != null) {
                            io0 c = ko0Var.c(view3, null, false);
                            c.q(k);
                            view3.setBackground(c);
                        }
                        M.b(R.drawable.ic_ab_back, xo6.M0(2131753710, null), new yq1(J, b), false);
                        M.k();
                        kz8Var5 = kz8Var;
                        fi7Var = primaryMessageObject;
                        byte[] bArr5 = bArr;
                        hz8Var = hz8Var2;
                        View a = kn9Var.a(yx1Var3, fi7.E0(kz8Var.L.k), kz8Var.L.i1(), bArr5, pollAnswerVoters.voters, new je5((Object) kz8Var, (Object) yx1Var3, (byte) 25));
                        yx1Var3 = yx1Var3;
                        bArr2 = bArr5;
                        M.q(a);
                        kn9Var.setMinimumHeight(cn.M(48.0f));
                        kn9Var.setText(xo6.G(pollAnswerVoters.voters, "PollVotesCount", new Object[0]));
                        kn9Var.a.d(pollAnswerVoters.recent_voters, false);
                        kn9Var.setLayoutParams(mgf.o(-1, 48));
                        int i8 = l8c.C5;
                        l4a W = l8c.W(l8c.v0(null, i8, false), 12, 0);
                        j9c M2 = n9c.M(i8);
                        kn9Var.setBackground(W);
                        n9c.j(kn9Var, W, null, M2, null);
                        kn9Var.setOnClickListener(new r46(J, M, (byte) 27));
                        J.q(kn9Var);
                        J.k();
                    }
                    if (!z7) {
                        yx1Var = yx1Var3;
                        pollAnswer3 = pollAnswer2;
                        kz8Var2 = kz8Var5;
                    } else if (z5) {
                        CharSequence M0 = xo6.M0(2131743270, null);
                        TLRPC.PollAnswer pollAnswer6 = pollAnswer2;
                        kz8Var2 = kz8Var5;
                        Runnable ez8Var = new ez8(kz8Var2, z4, yx1Var3, arrayList3, pollAnswer6);
                        yx1Var = yx1Var3;
                        pollAnswer3 = pollAnswer6;
                        J.b(R.drawable.msg_unvote, M0, ez8Var, false);
                    } else {
                        yx1Var = yx1Var3;
                        pollAnswer3 = pollAnswer2;
                        kz8Var2 = kz8Var5;
                        if (oz8.a(kz8Var2.L) == 0) {
                            J.b(R.drawable.msg_select, xo6.M0(2131746717, null), new ez8(kz8Var2, z4, pollAnswer3, yx1Var, arrayList3), false);
                        }
                    }
                    byte b2 = 20;
                    if (yx1Var.T4()) {
                        J.b(R.drawable.menu_reply, xo6.M0(2131746731, null), new r98(kz8Var2, yx1Var, pollAnswer3, b2), false);
                    }
                    if (fi7.E0(kz8Var2.L.k) >= 0 || pollAnswer3.option == null) {
                        viewGroup = hz8Var5;
                        z6 = false;
                        str = null;
                    } else {
                        pq7 v1 = pq7.v1(kz8Var2.L.K1);
                        viewGroup = hz8Var5;
                        String q = km3.q(v1.e2(fi7.E0(kz8Var2.L.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(v1.S2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-fi7.E0(kz8Var2.L.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(kz8Var2.L.i1());
                        sb.append("?option=");
                        sb.append(new String(Base64.encode(pollAnswer3.option, 9)));
                        String sb2 = sb.toString();
                        str = null;
                        CharSequence M02 = xo6.M0(2131751685, null);
                        Runnable bj8Var = new bj8(kz8Var2, sb2, b2);
                        z6 = false;
                        J.b(R.drawable.msg_link, M02, bj8Var, false);
                    }
                    J.b(R.drawable.msg_copy, xo6.M0(2131751690, str), new bj8(kz8Var2, pollAnswer3, (byte) 21), z6);
                    TLRPC.Peer peer = pollAnswer3.added_by;
                    if (peer != null) {
                        long n = km3.n(peer);
                        long e = hwc.h(kz8Var2.L.K1).e();
                        yx1 yx1Var4 = yx1Var;
                        long currentTime = ConnectionsManager.getInstance(kz8Var2.L.K1).getCurrentTime();
                        long g = pq7.v1(kz8Var2.L.K1).r4.c0.g(TimeUnit.SECONDS) + pollAnswer3.date;
                        if (!fi7.x3(kz8Var2.L.k)) {
                            TLRPC.Poll poll2 = tL_messageMediaPoll.poll;
                            if (!poll2.closed && (poll2.creator || (n == e && currentTime < g))) {
                                J.b(R.drawable.msg_delete, xo6.M0(2131751521, null), new bj8(kz8Var2, bArr2, (byte) 22), true);
                            }
                        }
                        J.k();
                        TLObject e2 = pq7.v1(kz8Var2.L.K1).e2(n);
                        SpannableStringBuilder V2 = cn.V2(xo6.V(null, null, 2131746742, km3.t(e2), xo6.x(pollAnswer3.date, true)));
                        yx1Var = yx1Var4;
                        gp6 gp6Var = new gp6((Object) kz8Var2, n, (Object) yx1Var, (byte) 25);
                        Context context = J.e;
                        FrameLayout frameLayout = new FrameLayout(context);
                        int i9 = l8c.c6;
                        h8c h8cVar2 = J.d;
                        l4a W2 = l8c.W(l8c.u0(i9, h8cVar2), 0, 12);
                        j9c M3 = n9c.M(i9);
                        frameLayout.setBackground(W2);
                        n9c.j(frameLayout, W2, null, M3, h8cVar2);
                        yg0 yg0Var = new yg0(context);
                        yg0Var.setRoundRadius(cn.M(17.0f));
                        le0 le0Var = new le0((h8c) null);
                        le0Var.k(e2);
                        yg0Var.g(e2, le0Var);
                        frameLayout.addView(yg0Var, mgf.d(34, 34.0f, 51, 13.0f, 11.0f, 0.0f, 11.0f));
                        TextView textView = new TextView(context);
                        n9c.X(textView, l8c.d5, h8cVar2);
                        textView.setTextSize(1, 14.0f);
                        textView.setText(V2);
                        textView.setMaxWidth(cn.M(150.0f));
                        textView.setLineSpacing(cn.M(3.0f), 1.0f);
                        frameLayout.addView(textView, mgf.d(-2, -2.0f, 55, 59.0f, 8.0f, 16.0f, 0.0f));
                        frameLayout.setOnClickListener(new r46(J, gp6Var, (byte) 2));
                        J.r(frameLayout, mgf.o(-1, -2));
                    }
                } else {
                    kz8Var2 = kz8Var;
                    yx1Var = yx1Var3;
                    hz8Var = hz8Var4;
                    fi7Var = primaryMessageObject;
                    viewGroup = hz8Var5;
                }
                J.W(l8c.q1(0.06f, l8c.u0(l8c.y8, h8cVar)));
                J.T(ko0Var, fie.k(h8cVar), false);
                J.b0();
                ViewGroup viewGroup3 = J.H;
                kz8Var2.V = viewGroup3;
                viewGroup3.setPivotX(0.0f);
                kz8Var2.V.setPivotY(0.0f);
                viewGroup.addView(kz8Var2.V, mgf.e(-2, -2, 51));
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                yx1Var.P6(fi7Var, arrayList9, arrayList10, arrayList11);
                io1 io1Var = new io1(yx1Var, (byte) 11);
                fi7 fi7Var5 = kz8Var2.L;
                ArrayList arrayList12 = yx1Var.getMediaDataController().n;
                boolean z9 = (yx1Var.B() || yx1Var.b8() || yx1Var.f != null || !fi7Var5.F2() || (hh2.T(yx1Var.e) && !yx1Var.e.megagroup) || hh2.p0(yx1Var.e) || arrayList12.isEmpty() || !fi7Var5.k.reactions.can_see_list || fi7Var5.w4()) ? false : true;
                if (fi7Var5.w3()) {
                    arrayList = arrayList10;
                    TLRPC.ChatFull O0 = yx1Var.getMessagesController().O0(-fi7Var5.d1());
                    if (O0 != null) {
                        if (!yx1Var.B()) {
                            if (yx1Var.k4 != 5) {
                                if (!yx1Var.b8()) {
                                    if (fi7Var5.o4()) {
                                        if (O0.available_reactions instanceof TLRPC.TL_chatReactionsNone) {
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
                    if (!fi7Var5.w4() && yx1Var.k4 != 5 && !yx1Var.B() && !yx1Var.b8() && fi7Var5.o4()) {
                        if ((r8 = yx1Var.x8) != null) {
                        }
                    }
                    z = false;
                }
                boolean z10 = z;
                boolean z11 = (z9 || yx1Var.b8() || yx1Var.e == null || !fi7Var5.a4() || !fi7Var5.B4() || fi7Var5.k3() || fi7Var5.z4() || fi7Var5.y4() || fi7Var5.k.media_unread || fi7Var5.R4() || ConnectionsManager.getInstance(yx1Var.getCurrentAccount()).getCurrentTime() - fi7Var5.k.date >= yx1Var.getMessagesController().r4.d1.f() || (!hh2.n0(yx1Var.e) && hh2.T(yx1Var.e)) || (chatFull = yx1Var.x8) == null || chatFull.participants_count > yx1Var.getMessagesController().r4.c1.f() || (fi7Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || yx1Var.k4 == 3 || !fi7Var5.z() || hh2.p0(yx1Var.e)) ? false : true;
                if (yx1Var.e != null && !fi7Var5.Z3() && hh2.p0(yx1Var.e) && hh2.A(yx1Var.getCurrentAccount(), yx1Var.e, 24)) {
                    long j = yx1Var.e.linked_monoforum_id;
                    fi7Var5.d1();
                }
                if (!z9 && yx1Var.e == null && yx1Var.h == null && (user = yx1Var.f) != null && !uwc.D(user) && !uwc.B(yx1Var.f) && !uwc.u(yx1Var.f)) {
                    TLRPC.User user2 = yx1Var.f;
                    if (!user2.bot && !uwc.C(user2.id) && (((userFull = yx1Var.y8) == null || !userFull.read_dates_private) && !yx1Var.b8() && fi7Var5.a4() && fi7Var5.B4() && !fi7Var5.k3() && !fi7Var5.z4() && !fi7Var5.y4() && !fi7Var5.k.media_unread && !fi7Var5.R4() && yx1Var.getConnectionsManager().getCurrentTime() - fi7Var5.k.date < yx1Var.getMessagesController().r4.e1.f() && !(fi7Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                        z2 = true;
                        TLRPC.User user3 = yx1Var.f;
                        boolean z12 = ((user3 == null && (uwc.B(user3) || uwc.u(yx1Var.f))) || yx1Var.b8() || !fi7Var5.j3() || (fi7Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                        g76 J2 = g76.J(hz8Var, yx1Var.getResourceProvider(), null, !z9 || z11);
                        if (z11) {
                            fi7Var2 = fi7Var5;
                            yx1Var2 = yx1Var;
                            g76Var = J2;
                            kz8Var3 = kz8Var2;
                            arrayList2 = arrayList11;
                            if (z2) {
                                g76Var.r(new ij7(kz8Var3.getContext(), 0, fi7Var2, new cz8(kz8Var3, (byte) 1), kz8Var3.b), mgf.o(-1, 36));
                                g76Var.k();
                            } else if (z12) {
                                g76Var.r(new ij7(kz8Var3.getContext(), 1, fi7Var2, new cz8(kz8Var3, (byte) 2), kz8Var3.b), mgf.o(-1, 36));
                                g76Var.k();
                            }
                        } else {
                            oj7 oj7Var = new oj7(kz8Var2.getContext(), yx1Var.getCurrentAccount(), fi7Var5, yx1Var.e);
                            FrameLayout frameLayout2 = new FrameLayout(kz8Var2.getContext());
                            frameLayout2.addView(oj7Var, mgf.c(36.0f, -1));
                            g76 M4 = J2.M();
                            c8 c8Var = new c8(0, kz8Var2.b, kz8Var2.getContext(), true, false);
                            c8Var.setItemHeight(44);
                            c8Var.k(xo6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                            kz8 kz8Var7 = kz8Var2;
                            c8Var.getTextView().setPadding(xo6.a0 ? 0 : cn.M(40.0f), 0, xo6.a0 ? cn.M(40.0f) : 0, 0);
                            FrameLayout frameLayout3 = new FrameLayout(kz8Var7.getContext());
                            LinearLayout linearLayout = new LinearLayout(kz8Var7.getContext());
                            n9c.h(l8c.A8, h8cVar, linearLayout);
                            linearLayout.setOrientation(1);
                            fi7Var2 = fi7Var5;
                            yx1Var2 = yx1Var;
                            uo9 a2 = oj7Var.a();
                            frameLayout3.addView(c8Var);
                            linearLayout.addView(frameLayout3);
                            linearLayout.addView(new l8(kz8Var7.getContext(), h8cVar), mgf.o(-1, 8));
                            frameLayout3.setOnClickListener(new fz8(J2, (byte) 0));
                            gz8 gz8Var = new gz8(kz8Var7, oj7Var, yx1Var2, a2, linearLayout, J2, M4);
                            g76Var = J2;
                            kz8Var3 = kz8Var7;
                            oj7Var.setOnClickListener(gz8Var);
                            linearLayout.addView(a2, mgf.o(-1, -2));
                            M4.q(linearLayout);
                            g76Var.q(frameLayout2);
                            g76Var.k();
                            io1Var = io1Var;
                            arrayList2 = arrayList11;
                        }
                        size = arrayList9.size();
                        i = 0;
                        while (i < size) {
                            g76Var.b(((Integer) arrayList9.get(i)).intValue(), (CharSequence) arrayList.get(i), new xf5(kz8Var3, io1Var, ((Integer) arrayList2.get(i)).intValue(), (byte) 28), false);
                            i++;
                            arrayList9 = arrayList9;
                            arrayList2 = arrayList2;
                        }
                        g76Var.W(l8c.q1(0.06f, l8c.u0(l8c.y8, h8cVar)));
                        g76Var.T(ko0Var, fie.k(h8cVar), false);
                        g76Var.b0();
                        ViewGroup viewGroup4 = g76Var.H;
                        kz8Var3.X = viewGroup4;
                        viewGroup4.setPivotX(0.0f);
                        kz8Var3.X.setPivotY(0.0f);
                        viewGroup.addView(kz8Var3.X, mgf.e(-2, -2, 51));
                        viewGroup2 = kz8Var3.X;
                        if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup2).setOnSizeChangedListener(new xc8(kz8Var3, (byte) 16));
                            kz8Var3.X.setOnTouchListener(new c7(kz8Var3, (byte) 13));
                        }
                        if (z10) {
                            kz8Var4 = kz8Var3;
                            z3 = true;
                        } else {
                            yx1 yx1Var5 = yx1Var2;
                            bm9 bm9Var = new bm9((yx1Var2.getUserConfig().e() > yx1Var2.a() ? 1 : (yx1Var2.getUserConfig().e() == yx1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, yx1Var2.getCurrentAccount(), kz8Var3.b, kz8Var3.getContext(), yx1Var5);
                            bm9Var.a = true;
                            bm9Var.setPadding(cn.M(4.0f) + (xo6.a0 ? 0 : 24), cn.M(4.0f), cn.M(4.0f) + (xo6.a0 ? 24 : 0), cn.M(22.0f));
                            kz8Var4 = kz8Var3;
                            fi7 fi7Var6 = fi7Var2;
                            bm9Var.setDelegate(new omd(kz8Var4, yx1Var5, fi7Var6, bm9Var, false, (byte) 13));
                            kz8Var4.U = bm9Var;
                            viewGroup.addView(bm9Var, mgf.e(-2, (int) ((bm9Var.getTopOffset() / cn.p) + 52.0f + 22.0f), 51));
                            z3 = true;
                            bm9Var.m(fi7Var6, yx1Var5.x8, true);
                            kz8Var4.U.setTransitionProgress(1.0f);
                        }
                        kz8Var4.e();
                        kz8Var4.i0 = new qw1(this, (byte) 0);
                        kz8Var4.show();
                        return z3;
                    }
                }
                z2 = false;
                TLRPC.User user32 = yx1Var.f;
                if (user32 == null) {
                }
                g76 J22 = g76.J(hz8Var, yx1Var.getResourceProvider(), null, !z9 || z11);
                if (z11) {
                }
                size = arrayList9.size();
                i = 0;
                while (i < size) {
                }
                g76Var.W(l8c.q1(0.06f, l8c.u0(l8c.y8, h8cVar)));
                g76Var.T(ko0Var, fie.k(h8cVar), false);
                g76Var.b0();
                ViewGroup viewGroup42 = g76Var.H;
                kz8Var3.X = viewGroup42;
                viewGroup42.setPivotX(0.0f);
                kz8Var3.X.setPivotY(0.0f);
                viewGroup.addView(kz8Var3.X, mgf.e(-2, -2, 51));
                viewGroup2 = kz8Var3.X;
                if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z10) {
                }
                kz8Var4.e();
                kz8Var4.i0 = new qw1(this, (byte) 0);
                kz8Var4.show();
                return z3;
            }
        }
        return false;
    }

    @Override // xf2
    public final void p1(eg2 eg2Var, boolean z, boolean z2) {
        e(eg2Var, z, false, z2);
    }

    @Override // xf2
    public final void q() {
        this.a.Pc();
    }

    @Override // xf2
    public final void q1(fi7 fi7Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            yx1 yx1Var = this.a;
            n24.E0(yx1Var, fi7Var, yx1Var.ob, str2, str3, str4, str, i, i2, -1, yx1Var.c8());
        } catch (Throwable th) {
            tk4.g(th, true);
        }
    }

    @Override // xf2
    public final void r0(eg2 eg2Var, long j) {
        Bundle i = yz6.i(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(i, eVar, eg2Var.getMessageObject(), null)) {
            eVar.presentFragment(new yx1(i));
        }
    }

    @Override // xf2
    public final void r1(eg2 eg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        boolean z2 = (z || !m31.j(str, false, false)) ? z : true;
        yx1 yx1Var = this.a;
        y22 y22Var = yx1Var.g4;
        if (y22Var != null) {
            y22Var.b(eg2Var.getMessageObject(), str);
        }
        l31 l31Var = yx1Var.Jc;
        if (l31Var != null) {
            l31Var.a(true);
        }
        yx1Var.Jc = eg2Var.getMessageObject() == null ? null : new ex1(this, eg2Var);
        if (z2 || m31.g(parse, false, null)) {
            m31.t(yx1Var.getParentActivity(), parse, true, true, false, yx1Var.Jc, null, false, true, false, false);
        } else {
            el.o0(yx1Var, str, true, true, true, !z2, yx1Var.Jc, webPage, yx1Var.Ma);
        }
    }

    @Override // xf2
    public final String s(long j) {
        TLRPC.Peer peer;
        String C0;
        yx1 yx1Var = this.a;
        if (!uwc.w(yx1Var.f)) {
            TLRPC.Chat chat = yx1Var.e;
            if (chat != null && !hh2.V(chat) && (C0 = yx1Var.getMessagesController().C0(yx1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = yx1Var.v4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return xo6.M0(2131743468, null);
            }
        }
        return null;
    }

    @Override // xf2
    public final boolean s0(eg2 eg2Var) {
        int i;
        fi7 messageObject;
        TLRPC.Message message;
        if (eg2Var == null) {
            return false;
        }
        yx1 yx1Var = this.a;
        if (yx1Var.getParentActivity() == null) {
            return false;
        }
        i = ((e) yx1Var).currentAccount;
        if (!pq7.v1(i).I4() || (messageObject = eg2Var.getMessageObject()) == null || (message = messageObject.k) == null || message.rich_message == null) {
            return false;
        }
        if (!messageObject.M2 || message.translatedRichMessage == null) {
            return messageObject.u(yx1Var.e);
        }
        return false;
    }

    @Override // xf2
    public final void s1(eg2 eg2Var) {
        fi7 messageObject = eg2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override // xf2
    public final int t0() {
        yx1 yx1Var = this.a;
        vt1 vt1Var = yx1Var.E0;
        if (vt1Var == null) {
            return 0;
        }
        return (vt1Var.getMeasuredHeight() - yx1Var.E0.getPaddingBottom()) - ((int) yx1Var.X9);
    }

    @Override // xf2
    public final boolean t1() {
        yx1 yx1Var = this.a;
        return yx1Var.q1.getKeyboardHeight() + yx1Var.Wa >= cn.M(20.0f);
    }

    @Override // xf2
    public final void u1(eg2 eg2Var, ht0 ht0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        fi7 messageObject = eg2Var.getMessageObject();
        if (messageObject == null || (message = messageObject.k) == null) {
            return;
        }
        byte b = ht0Var.a;
        byte b2 = 4;
        yx1 yx1Var = this.a;
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    yx1Var.e6(eg2Var, true, false, eg2Var.getLastTouchX(), eg2Var.getLastTouchY(), true, false, true);
                    return;
                } else {
                    if (b == 4) {
                        yx1Var.k2.k(messageObject.f2(), true);
                        return;
                    }
                    return;
                }
            }
            if (message.suggested_post != null) {
                i = ((e) yx1Var).currentAccount;
                boolean A = hh2.A(i, yx1Var.e, 24);
                if (A) {
                    i2 = ((e) yx1Var).currentAccount;
                    hh2.A(i2, yx1Var.e, 5);
                }
                gi giVar = new gi((Object) this, (Object) message, A, (Object) messageObject, (byte) 6);
                TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                yx1Var.y5(giVar, jl.m(suggestedPost != null ? suggestedPost.price : null), !A);
                return;
            }
            return;
        }
        long n = km3.n(message.from_id);
        byte b3 = 0;
        ww1 ww1Var = new ww1(this, message, b3);
        Pattern pattern = el.a;
        Activity parentActivity = yx1Var.getParentActivity();
        kf kfVar = new kf(0, null, parentActivity);
        String M0 = xo6.M0(2131743833, null);
        ef efVar = kfVar.a;
        efVar.V = M0;
        efVar.X = cn.W2(xo6.a0(null, null, 2131743832, pq7.v1(hwc.w0).D1(n, false)));
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        frameLayout.setClipChildren(false);
        EditText editText = new EditText(parentActivity);
        n9c.X(editText, l8c.A6, null);
        editText.setHint(xo6.M0(2131743831, null));
        n9c.D(editText, l8c.B6, null);
        editText.setTextSize(1, 16.0f);
        editText.setBackground(l8c.R(parentActivity));
        editText.setMaxLines(4);
        editText.setRawInputType(147457);
        editText.setImeOptions(6);
        editText.setFilters(new InputFilter[]{new vk(parentActivity)});
        editText.setPadding(xo6.a0 ? cn.M(24.0f) : 0, cn.M(8.0f), xo6.a0 ? 0 : cn.M(24.0f), cn.M(8.0f));
        editText.setSelection(editText.getText().toString().length());
        kfVar.n(frameLayout);
        kfVar.j(xo6.M0(2131751527, null), new n(ww1Var, editText, b2));
        kfVar.g(xo6.M0(2131752532, null), null);
        efVar.R = new sg(editText, b3);
        frameLayout.addView(editText, mgf.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
        editText.requestFocus();
        cn.h3(new b1(editText, (byte) 15), 100L);
        yx1Var.showDialog(efVar);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            n9c.X(textView, l8c.k7, null);
        }
    }

    @Override // xf2
    public final void v(eg2 eg2Var, float f, float f2) {
        yx1 yx1Var = this.a;
        yx1Var.e6(eg2Var, false, false, f, f2, true, false, false);
        yx1Var.E0.getClass();
        yx1Var.Rc(RecyclerView.U(eg2Var));
    }

    @Override // xf2
    public final boolean x0(long j) {
        TLRPC.ChatFull O0;
        yx1 yx1Var = this.a;
        TLRPC.Chat chat = yx1Var.e;
        if (chat == null || hh2.V(chat)) {
            return false;
        }
        pq7 messagesController = yx1Var.getMessagesController();
        long j2 = yx1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && N0 != null && N0.creator) {
            return true;
        }
        mv6 mv6Var = (mv6) messagesController.v1.f(j2);
        if (mv6Var == null && (O0 = messagesController.O0(j2)) != null && O0.participants != null) {
            for (int i = 0; i < O0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = O0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) mv6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override // xf2
    public final void x1() {
        h8c h8cVar;
        yx1 yx1Var = this.a;
        if (yx1Var.q1 == null || yx1Var.getParentActivity() == null) {
            return;
        }
        Context context = yx1Var.q1.getContext();
        h8cVar = ((e) yx1Var).resourceProvider;
        iq5.V0(context, yx1Var, h8cVar, null);
    }

    @Override // xf2
    public final void y(eg2 eg2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        xz5 b;
        String str2;
        boolean isEmpty = TextUtils.isEmpty(str);
        yx1 yx1Var = this.a;
        if (!isEmpty) {
            m31.u(yx1Var.getParentActivity(), "https://" + yx1Var.getMessagesController().S2 + "/nft/" + str);
            return;
        }
        i = ((e) yx1Var).currentAccount;
        n29 n29Var = new n29(yx1Var, i, user, null, null, yx1Var.Ma);
        eg2Var.getLocationOnScreen(new int[2]);
        n29Var.p2 = eg2Var.getNameStatusX();
        n29Var.q2 = eg2Var.getNameStatusY();
        n29Var.t2 = eg2Var.getScaleX();
        n29Var.r2 = eg2Var.getLeft();
        n29Var.s2 = eg2Var.getTop();
        n29Var.u2 = eg2Var;
        int f = uwc.f(user);
        if (f < 7) {
            n29Var.o2 = Integer.valueOf(yx1Var.getThemedColor(l8c.l8[f]));
        } else {
            i2 = ((e) yx1Var).currentAccount;
            gq7 gq7Var = pq7.v1(i2).K3;
            fq7 d = gq7Var != null ? gq7Var.d(f) : null;
            n29Var.o2 = d != null ? Integer.valueOf(d.f()) : null;
        }
        pn pnVar = eg2Var.Pa;
        if (pnVar != null && (pnVar.f[0] instanceof rn)) {
            n29Var.t2 *= 0.95f;
            if (document != null) {
                yg0 yg0Var = new yg0(yx1Var.getParentActivity());
                q0c d2 = hw3.d(document.thumbs, l8c.g6, 0.2f, false);
                TLRPC.PhotoSize y = ok4.y(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = xz5.b(document);
                    if (d2 != null) {
                        d2.d = 512;
                        d2.e = 512;
                    }
                    str2 = "160_160_g";
                } else {
                    if (d2 != null && fi7.U2(document, false)) {
                        d2.d = 512;
                        d2.e = 512;
                    }
                    b = xz5.b(document);
                    str2 = "160_160";
                }
                xz5 xz5Var = b;
                String str3 = str2;
                yg0Var.setLayerNum(7);
                yg0Var.setRoundRadius(cn.M(4.0f));
                yg0Var.k(xz5Var, str3, xz5.c(y, document), "140_140", d2, document);
                if (fi7.N4(document)) {
                    Integer num = n29Var.o2;
                    yg0Var.setColorFilter(new PorterDuffColorFilter(num != null ? num.intValue() : yx1Var.getThemedColor(l8c.p6), PorterDuff.Mode.SRC_IN));
                    n29Var.w2 = fi7.m1(document);
                } else {
                    n29Var.w2 = fi7.m1(document);
                }
                n29Var.v2 = yg0Var;
                n29Var.y2 = true;
            }
        }
        yx1Var.showDialog(n29Var);
    }

    @Override // xf2
    public final boolean y1(co coVar) {
        TLRPC.InputStickerSet m1;
        int i;
        yx1 yx1Var = this.a;
        if (!yx1Var.getMessagesController().R3() && coVar != null && !coVar.standard) {
            long documentId = coVar.getDocumentId();
            TLRPC.Document document = coVar.document;
            if (document == null) {
                i = ((e) yx1Var).currentAccount;
                document = rn.e(i, documentId);
            }
            if (document != null && (m1 = fi7.m1(document)) != null) {
                x57.e0(hwc.w0).o0(m1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(m1);
                o54 o54Var = new o54(yx1Var, yx1Var.getParentActivity(), yx1Var.Ma, arrayList);
                g54 g54Var = o54Var.o1;
                g54Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(g54Var);
                g54Var.r = imageReceiver;
                if (g54Var.d) {
                    imageReceiver.H();
                }
                g54Var.s = true;
                g54Var.w.f(true, 1.0f);
                g54Var.r.Y(xz5.b(document), "140_140", xz5.c(ok4.y(document.thumbs, 90, false, null, false), document), "140_140", hw3.d(document.thumbs, l8c.g6, 0.2f, true), 0L, null, null, 0);
                g54Var.r.l0(7);
                ImageReceiver imageReceiver2 = g54Var.r;
                imageReceiver2.y0 = true;
                imageReceiver2.x0 = true;
                imageReceiver2.L(1);
                ImageReceiver imageReceiver3 = g54Var.r;
                imageReceiver3.A0 = true;
                imageReceiver3.o0(g54Var);
                boolean c8 = yx1Var.c8();
                o54Var.j0 = c8;
                o54Var.h = c8;
                yx1Var.showDialog(o54Var);
                return true;
            }
        }
        return false;
    }

    @Override // xf2
    public final void z(eg2 eg2Var) {
        fi7 messageObject;
        if (eg2Var == null || (messageObject = eg2Var.getMessageObject()) == null || messageObject.k == null) {
            return;
        }
        int i1 = messageObject.i1();
        yx1 yx1Var = this.a;
        if (yx1Var.Fc == i1 && yx1Var.Gc == 7) {
            return;
        }
        TLRPC.InputPeer m1 = yx1Var.getMessagesController().m1(fi7.E0(messageObject.k));
        TLMethod_messages_getRichMessage tLMethod_messages_getRichMessage = new TLMethod_messages_getRichMessage();
        tLMethod_messages_getRichMessage.peer = m1;
        tLMethod_messages_getRichMessage.id = i1;
        l31 l31Var = yx1Var.Jc;
        if (l31Var != null) {
            l31Var.a(true);
            yx1Var.Jc = null;
        }
        int[] iArr = new int[1];
        dt1 dt1Var = new dt1(yx1Var, i1, eg2Var, (byte) 2);
        dt1Var.b = new dl1(yx1Var, iArr, (byte) 14);
        yx1Var.Jc = dt1Var;
        dt1Var.d();
        iArr[0] = yx1Var.getConnectionsManager().sendRequestTyped(tLMethod_messages_getRichMessage, new oc((byte) 0), new qp1(yx1Var, dt1Var, iArr, eg2Var, messageObject, (byte) 2));
    }
}
