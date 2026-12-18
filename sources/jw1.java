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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jw1 implements ve2 {
    public final /* synthetic */ zw1 a;

    public jw1(zw1 zw1Var) {
        this.a = zw1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x04f7, code lost:
    
        if (r8.paid_reactions_available == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x04fd, code lost:
    
        if (r11.isEmpty() != false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x0537, code lost:
    
        if (r6.f != null) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x053f, code lost:
    
        if (dg2.p0(r6.e) == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x0545, code lost:
    
        if (r11.isEmpty() != false) goto L159;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0614  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x06d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0827 A[LOOP:2: B:226:0x0825->B:227:0x0827, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x088a  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x08a5  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0933  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x08a2  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x07c5  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x04c8  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r11v42 */
    @Override // ve2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A(bf2 bf2Var, TLRPC.TodoItem todoItem) {
        bcc bccVar;
        TLRPC.TodoItem todoItem2;
        final int i;
        TLRPC.TodoCompletion todoCompletion;
        ug7 ug7Var;
        String str;
        boolean z;
        final ?? r11;
        zw1 zw1Var;
        bcc bccVar2;
        int i2;
        jn0 jn0Var;
        ug7 ug7Var2;
        boolean z2;
        boolean z3;
        boolean z4;
        jn0 jn0Var2;
        ViewGroup viewGroup;
        boolean z5;
        ug7 ug7Var3;
        ecc eccVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        zw1 zw1Var2;
        kn1 kn1Var;
        y56 y56Var;
        boolean z6;
        jn0 jn0Var3;
        int size;
        int i3;
        ViewGroup viewGroup2;
        byte b;
        ecc eccVar2;
        boolean z7;
        TLRPC.User user;
        TLRPC.User user2;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        String str2;
        boolean z8;
        final byte b2;
        String str3;
        Calendar calendar;
        final zw1 zw1Var3 = this.a;
        if (zw1Var3.getParentActivity() != null && zw1Var3.getParentActivity() != null) {
            pr5 pr5Var = zw1Var3.P1;
            if (pr5Var != null && pr5Var.c0) {
                pr5Var.f(true);
            }
            xu1 xu1Var = zw1Var3.T1;
            if (xu1Var != null && xu1Var.c0) {
                xu1Var.f(true);
            }
            ug7 primaryMessageObject = bf2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia n1 = ug7.n1(primaryMessageObject);
            if (primaryMessageObject != null && (n1 instanceof TLRPC.TL_messageMediaToDo)) {
                zw1Var3.y5 = primaryMessageObject;
                zw1Var3.z5 = null;
                final ecc eccVar3 = new ecc(zw1Var3.getParentActivity(), zw1Var3.getResourceProvider());
                final int i4 = todoItem.id;
                eccVar3.O = bf2Var;
                eccVar3.S = i4;
                ug7 messageObject = bf2Var.getMessageObject();
                eccVar3.K = messageObject;
                eccVar3.L = messageObject != null && messageObject.T3();
                bf2 bf2Var2 = eccVar3.O;
                bcc bccVar3 = eccVar3.c;
                if (bf2Var2 != null) {
                    eccVar3.P = zw1Var3.V9 - cm.M(4.0f);
                    eccVar3.Q = bf2Var.h;
                    if (bf2Var.getParent() instanceof View) {
                        View view = (View) bf2Var.getParent();
                        eccVar3.P = view.getY() + eccVar3.P;
                        eccVar3.Q = view.getY() + eccVar3.Q;
                    }
                    int width = eccVar3.O.getWidth();
                    int height = eccVar3.O.getHeight();
                    eccVar3.O.getHeight();
                    ccc cccVar = new ccc(eccVar3, eccVar3.getContext(), ztc.w0, eccVar3.O.getResourcesProvider(), i4, width, height);
                    eccVar3.M = cccVar;
                    eccVar3.O.q0(cccVar);
                    eccVar3.M.r0(eccVar3.O);
                    eccVar3.M.setDelegate(new dcc(eccVar3));
                    ccc cccVar2 = eccVar3.M;
                    ug7 ug7Var4 = eccVar3.K;
                    pg7 currentMessagesGroup = eccVar3.O.getCurrentMessagesGroup();
                    bf2 bf2Var3 = eccVar3.O;
                    cccVar2.D3(ug7Var4, currentMessagesGroup, bf2Var3.I, bf2Var3.H, bf2Var3.J, false);
                    bccVar3.addView(eccVar3.M, new FrameLayout.LayoutParams(eccVar3.O.getWidth(), height, 51));
                    wx8 wx8Var = new wx8(eccVar3.getContext(), ztc.w0, eccVar3.O.getResourcesProvider(), width, height, (byte) 1);
                    eccVar3.N = wx8Var;
                    eccVar3.O.s0(wx8Var);
                    eccVar3.O.q0(eccVar3.N);
                    eccVar3.N.r0(eccVar3.O);
                    eccVar3.N.setDelegate(new pvf((byte) 28));
                    wx8 wx8Var2 = eccVar3.N;
                    ug7 ug7Var5 = eccVar3.K;
                    pg7 currentMessagesGroup2 = eccVar3.O.getCurrentMessagesGroup();
                    bf2 bf2Var4 = eccVar3.O;
                    wx8Var2.D3(ug7Var5, currentMessagesGroup2, bf2Var4.I, bf2Var4.H, bf2Var4.J, false);
                    bccVar3.addView(eccVar3.N, new FrameLayout.LayoutParams(eccVar3.O.getWidth(), height, 51));
                }
                jt1 jt1Var = eccVar3.e;
                jt1Var.bringToFront();
                bcc bccVar4 = eccVar3.d;
                bccVar4.bringToFront();
                eccVar3.h.bringToFront();
                jt1Var.w(false);
                f6c f6cVar = eccVar3.a;
                y56 I = y56.I(bccVar3, f6cVar, null);
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) ug7.n1(eccVar3.K);
                int i5 = 0;
                while (true) {
                    bccVar = bccVar3;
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
                    bccVar3 = bccVar;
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
                if (!eccVar3.K.q()) {
                    ug7Var = primaryMessageObject;
                    str = null;
                    z = false;
                } else if (todoCompletion != null) {
                    long j = todoCompletion.date * 1000;
                    try {
                        calendar = Calendar.getInstance();
                        ug7Var = primaryMessageObject;
                    } catch (Exception e) {
                        e = e;
                        ug7Var = primaryMessageObject;
                    }
                    try {
                        int i7 = calendar.get(6);
                        int i8 = calendar.get(1);
                        calendar.setTimeInMillis(j);
                        int i9 = calendar.get(6);
                        int i10 = calendar.get(1);
                        str3 = (i9 == i7 && i8 == i10) ? on6.a0(null, null, 2131743601, on6.D0().o0().format(new Date(j))) : (i9 + 1 == i7 && i8 == i10) ? on6.a0(null, null, 2131743600, on6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? on6.a0(null, null, 2131743602, on6.D0().p0().format(new Date(j)), on6.D0().o0().format(new Date(j))) : on6.a0(null, null, 2131743602, on6.D0().B0().format(new Date(j)), on6.D0().o0().format(new Date(j)));
                        b2 = 1;
                    } catch (Exception e2) {
                        e = e2;
                        b2 = 1;
                        pj4.g(e, true);
                        str3 = "LOC_ERR";
                        I.p(14, -1, str3);
                        I.k();
                        str = null;
                        z = false;
                        I.b(R.drawable.msg_cancel, on6.M0(2131743572, null), new Runnable() { // from class: ybc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                int i11 = i4;
                                zw1 zw1Var4 = zw1Var3;
                                ecc eccVar4 = eccVar3;
                                switch (b3) {
                                    case 0:
                                        kx8 kx8Var = new kx8(zw1Var4);
                                        kx8Var.A0(ug7.n1(eccVar4.K), false, i11);
                                        kx8Var.i0 = new g8a(eccVar4, zw1Var4, (byte) 17);
                                        zw1Var4.presentFragment(kx8Var);
                                        eccVar4.b(false);
                                        break;
                                    case 1:
                                        if (zw1Var4.a8()) {
                                            Toast.makeText(eccVar4.getContext(), on6.M0(2131748175, null), 1).show();
                                        } else {
                                            ccc cccVar3 = eccVar4.M;
                                            cccVar3.W3(cccVar3.f2(i11), false);
                                        }
                                        eccVar4.b(true);
                                        break;
                                    default:
                                        if (zw1Var4.a8()) {
                                            Toast.makeText(eccVar4.getContext(), on6.M0(2131748175, null), 1).show();
                                        } else {
                                            ccc cccVar4 = eccVar4.M;
                                            cccVar4.W3(cccVar4.f2(i11), false);
                                        }
                                        eccVar4.b(true);
                                        break;
                                }
                            }
                        }, false);
                        if (todoItem2 == null) {
                        }
                        if (eccVar3.K.u(zw1Var3.e)) {
                        }
                        zw1Var = zw1Var3;
                        bccVar2 = bccVar;
                        i2 = 51;
                        I.W(j6c.p1(0.06f, j6c.u0(j6c.y8, f6cVar)));
                        nn0 k = pfe.k(f6cVar);
                        jn0Var = eccVar3.J;
                        I.T(jn0Var, k, r11);
                        I.b0();
                        ViewGroup viewGroup3 = I.H;
                        eccVar3.U = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        eccVar3.U.setPivotY(0.0f);
                        bccVar4.addView(eccVar3.U, zdf.e(-2, -2, i2));
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        zw1Var.O6(ug7Var, arrayList3, arrayList4, arrayList5);
                        kn1 kn1Var2 = new kn1(zw1Var, (byte) 11);
                        ug7Var2 = eccVar3.K;
                        ArrayList arrayList6 = zw1Var.getMediaDataController().n;
                        if (zw1Var.B()) {
                        }
                        if (ug7Var2.p3()) {
                        }
                        boolean z9 = z3;
                        if (!z2) {
                        }
                        if (zw1Var.e == null) {
                        }
                        jn0Var2 = jn0Var;
                        viewGroup = bccVar4;
                        if (!z2) {
                        }
                        z5 = false;
                        TLRPC.User user3 = zw1Var.f;
                        if (user3 == null) {
                        }
                        boolean z10 = z5;
                        y56 J = y56.J(bccVar2, zw1Var.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList3.size();
                        while (i3 < size) {
                        }
                        y56Var.W(j6c.p1(0.06f, j6c.u0(j6c.y8, f6cVar)));
                        y56Var.T(jn0Var3, pfe.k(f6cVar), false);
                        y56Var.b0();
                        ViewGroup viewGroup4 = y56Var.H;
                        eccVar.W = viewGroup4;
                        viewGroup4.setPivotX(0.0f);
                        eccVar.W.setPivotY(0.0f);
                        viewGroup.addView(eccVar.W, zdf.e(-2, -2, 51));
                        viewGroup2 = eccVar.W;
                        if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        eccVar2.e();
                        eccVar2.g0 = new sv1(this, (byte) 5);
                        eccVar2.show();
                        return z7;
                    }
                    I.p(14, -1, str3);
                    I.k();
                    str = null;
                    z = false;
                    I.b(R.drawable.msg_cancel, on6.M0(2131743572, null), new Runnable() { // from class: ybc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            int i11 = i4;
                            zw1 zw1Var4 = zw1Var3;
                            ecc eccVar4 = eccVar3;
                            switch (b3) {
                                case 0:
                                    kx8 kx8Var = new kx8(zw1Var4);
                                    kx8Var.A0(ug7.n1(eccVar4.K), false, i11);
                                    kx8Var.i0 = new g8a(eccVar4, zw1Var4, (byte) 17);
                                    zw1Var4.presentFragment(kx8Var);
                                    eccVar4.b(false);
                                    break;
                                case 1:
                                    if (zw1Var4.a8()) {
                                        Toast.makeText(eccVar4.getContext(), on6.M0(2131748175, null), 1).show();
                                    } else {
                                        ccc cccVar3 = eccVar4.M;
                                        cccVar3.W3(cccVar3.f2(i11), false);
                                    }
                                    eccVar4.b(true);
                                    break;
                                default:
                                    if (zw1Var4.a8()) {
                                        Toast.makeText(eccVar4.getContext(), on6.M0(2131748175, null), 1).show();
                                    } else {
                                        ccc cccVar4 = eccVar4.M;
                                        cccVar4.W3(cccVar4.f2(i11), false);
                                    }
                                    eccVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                } else {
                    ug7Var = primaryMessageObject;
                    str = null;
                    z = false;
                    final byte b3 = 2;
                    I.b(R.drawable.msg_select, on6.M0(2131743609, null), new Runnable() { // from class: ybc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            int i11 = i4;
                            zw1 zw1Var4 = zw1Var3;
                            ecc eccVar4 = eccVar3;
                            switch (b32) {
                                case 0:
                                    kx8 kx8Var = new kx8(zw1Var4);
                                    kx8Var.A0(ug7.n1(eccVar4.K), false, i11);
                                    kx8Var.i0 = new g8a(eccVar4, zw1Var4, (byte) 17);
                                    zw1Var4.presentFragment(kx8Var);
                                    eccVar4.b(false);
                                    break;
                                case 1:
                                    if (zw1Var4.a8()) {
                                        Toast.makeText(eccVar4.getContext(), on6.M0(2131748175, null), 1).show();
                                    } else {
                                        ccc cccVar3 = eccVar4.M;
                                        cccVar3.W3(cccVar3.f2(i11), false);
                                    }
                                    eccVar4.b(true);
                                    break;
                                default:
                                    if (zw1Var4.a8()) {
                                        Toast.makeText(eccVar4.getContext(), on6.M0(2131748175, null), 1).show();
                                    } else {
                                        ccc cccVar4 = eccVar4.M;
                                        cccVar4.W3(cccVar4.f2(i11), false);
                                    }
                                    eccVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                }
                if (todoItem2 == null) {
                    I.b(R.drawable.menu_reply, on6.M0(2131743593, str), new hsb(eccVar3, zw1Var3, todoItem2, (byte) 9), z);
                    if (ug7.B0(eccVar3.K.k) < 0) {
                        ep7 s1 = ep7.s1(eccVar3.K.K1);
                        String q = gl3.q(s1.b2(ug7.B0(eccVar3.K.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(s1.S2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-ug7.B0(eccVar3.K.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(eccVar3.K.f1());
                        sb.append("?task=");
                        sb.append(todoItem2.id);
                        String sb2 = sb.toString();
                        str2 = null;
                        z8 = false;
                        I.b(R.drawable.msg_link, on6.M0(2131751721, null), new hob(eccVar3, sb2, (byte) 25), false);
                    } else {
                        str2 = null;
                        z8 = false;
                    }
                    I.b(R.drawable.msg_copy, on6.M0(2131751726, str2), new hob(eccVar3, todoItem2, (byte) 26), z8);
                    r11 = z8;
                } else {
                    r11 = z;
                }
                if (eccVar3.K.u(zw1Var3.e)) {
                    I.b(R.drawable.msg_edit, on6.M0(2131743596, null), new Runnable() { // from class: ybc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = r11;
                            int i11 = i;
                            zw1 zw1Var4 = zw1Var3;
                            ecc eccVar4 = eccVar3;
                            switch (b32) {
                                case 0:
                                    kx8 kx8Var = new kx8(zw1Var4);
                                    kx8Var.A0(ug7.n1(eccVar4.K), false, i11);
                                    kx8Var.i0 = new g8a(eccVar4, zw1Var4, (byte) 17);
                                    zw1Var4.presentFragment(kx8Var);
                                    eccVar4.b(false);
                                    break;
                                case 1:
                                    if (zw1Var4.a8()) {
                                        Toast.makeText(eccVar4.getContext(), on6.M0(2131748175, null), 1).show();
                                    } else {
                                        ccc cccVar3 = eccVar4.M;
                                        cccVar3.W3(cccVar3.f2(i11), false);
                                    }
                                    eccVar4.b(true);
                                    break;
                                default:
                                    if (zw1Var4.a8()) {
                                        Toast.makeText(eccVar4.getContext(), on6.M0(2131748175, null), 1).show();
                                    } else {
                                        ccc cccVar4 = eccVar4.M;
                                        cccVar4.W3(cccVar4.f2(i11), false);
                                    }
                                    eccVar4.b(true);
                                    break;
                            }
                        }
                    }, r11);
                    if (tL_messageMediaToDo.todo.list.size() > 1) {
                        zw1Var = zw1Var3;
                        bccVar2 = bccVar;
                        i2 = 51;
                        I.b(R.drawable.msg_delete, on6.M0(2131743597, null), new qta((Object) eccVar3, (Object) tL_messageMediaToDo, i4, (Object) zw1Var, (byte) 16), r11);
                        I.W(j6c.p1(0.06f, j6c.u0(j6c.y8, f6cVar)));
                        nn0 k2 = pfe.k(f6cVar);
                        jn0Var = eccVar3.J;
                        I.T(jn0Var, k2, r11);
                        I.b0();
                        ViewGroup viewGroup32 = I.H;
                        eccVar3.U = viewGroup32;
                        viewGroup32.setPivotX(0.0f);
                        eccVar3.U.setPivotY(0.0f);
                        bccVar4.addView(eccVar3.U, zdf.e(-2, -2, i2));
                        ArrayList arrayList32 = new ArrayList();
                        ArrayList arrayList42 = new ArrayList();
                        ArrayList arrayList52 = new ArrayList();
                        zw1Var.O6(ug7Var, arrayList32, arrayList42, arrayList52);
                        kn1 kn1Var22 = new kn1(zw1Var, (byte) 11);
                        ug7Var2 = eccVar3.K;
                        ArrayList arrayList62 = zw1Var.getMediaDataController().n;
                        z2 = zw1Var.B() && !zw1Var.a8() && zw1Var.f == null && ug7Var2.A2() && !((dg2.T(zw1Var.e) && !zw1Var.e.megagroup) || dg2.p0(zw1Var.e) || arrayList62.isEmpty() || !ug7Var2.k.reactions.can_see_list || ug7Var2.p4());
                        if (ug7Var2.p3()) {
                            TLRPC.ChatFull N0 = zw1Var.getMessagesController().N0(-ug7Var2.a1());
                            if (N0 != null) {
                                if (zw1Var.B()) {
                                    if (zw1Var.j4 == 5) {
                                        if (zw1Var.a8()) {
                                            if (!ug7Var2.h4()) {
                                                if (N0.available_reactions instanceof TLRPC.TL_chatReactionsNone) {
                                                }
                                            }
                                        }
                                    }
                                }
                                z3 = false;
                            }
                            z3 = true;
                        } else {
                            if (!ug7Var2.p4() && zw1Var.j4 != 5 && !zw1Var.B() && !zw1Var.a8() && ug7Var2.h4()) {
                                if ((r8 = zw1Var.v8) != null) {
                                }
                            }
                            z3 = false;
                        }
                        boolean z92 = z3;
                        z4 = (!z2 || zw1Var.a8() || zw1Var.e == null || !ug7Var2.T3() || !ug7Var2.u4() || ug7Var2.d3() || ug7Var2.s4() || ug7Var2.r4() || ug7Var2.k.media_unread || ug7Var2.K4() || ConnectionsManager.getInstance(zw1Var.getCurrentAccount()).getCurrentTime() - ug7Var2.k.date >= zw1Var.getMessagesController().q4.Y0.f() || (!dg2.n0(zw1Var.e) && dg2.T(zw1Var.e)) || (chatFull = zw1Var.v8) == null || chatFull.participants_count > zw1Var.getMessagesController().q4.X0.f() || (ug7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || zw1Var.j4 == 3 || !ug7Var2.z() || dg2.p0(zw1Var.e)) ? false : true;
                        if (zw1Var.e == null && !ug7Var2.S3() && dg2.p0(zw1Var.e)) {
                            jn0Var2 = jn0Var;
                            if (dg2.A(zw1Var.getCurrentAccount(), zw1Var.e, 24)) {
                                viewGroup = bccVar4;
                                long j2 = zw1Var.e.linked_monoforum_id;
                                ug7Var2.a1();
                                if (!z2 && zw1Var.e == null && zw1Var.h == null && (user = zw1Var.f) != null && !muc.D(user) && !muc.B(zw1Var.f) && !muc.u(zw1Var.f)) {
                                    user2 = zw1Var.f;
                                    if (!user2.bot && !muc.C(user2.id) && (((userFull = zw1Var.w8) == null || !userFull.read_dates_private) && !zw1Var.a8() && ug7Var2.T3() && ug7Var2.u4() && !ug7Var2.d3() && !ug7Var2.s4() && !ug7Var2.r4() && !ug7Var2.k.media_unread && !ug7Var2.K4() && zw1Var.getConnectionsManager().getCurrentTime() - ug7Var2.k.date < zw1Var.getMessagesController().q4.Z0.f() && !(ug7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                                        z5 = true;
                                        TLRPC.User user32 = zw1Var.f;
                                        boolean z11 = ((user32 == null && (muc.B(user32) || muc.u(zw1Var.f))) || zw1Var.a8() || !ug7Var2.c3() || (ug7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                                        boolean z102 = z5;
                                        y56 J2 = y56.J(bccVar2, zw1Var.getResourceProvider(), null, !z2 || z4);
                                        if (z4) {
                                            ug7Var3 = ug7Var2;
                                            eccVar = eccVar3;
                                            arrayList = arrayList42;
                                            arrayList2 = arrayList52;
                                            zw1Var2 = zw1Var;
                                            kn1Var = kn1Var22;
                                            y56Var = J2;
                                            z6 = z92;
                                            jn0Var3 = jn0Var2;
                                            if (z102) {
                                                y56Var.r(new xh7(eccVar.getContext(), 0, ug7Var3, new xbc(eccVar, (byte) 0), eccVar.a), zdf.o(-1, 36));
                                                y56Var.k();
                                            } else if (z11) {
                                                y56Var.r(new xh7(eccVar.getContext(), 1, ug7Var3, new xbc(eccVar, (byte) 2), eccVar.a), zdf.o(-1, 36));
                                                y56Var.k();
                                            }
                                        } else {
                                            di7 di7Var = new di7(eccVar3.getContext(), zw1Var.getCurrentAccount(), ug7Var2, zw1Var.e);
                                            FrameLayout frameLayout = new FrameLayout(eccVar3.getContext());
                                            frameLayout.addView(di7Var, zdf.c(36.0f, -1));
                                            y56 M = J2.M();
                                            c8 c8Var = new c8(0, eccVar3.a, eccVar3.getContext(), true, false);
                                            c8Var.setItemHeight(44);
                                            ug7Var3 = ug7Var2;
                                            c8Var.k(on6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
                                            c8Var.getTextView().setPadding(on6.a0 ? 0 : cm.M(40.0f), 0, on6.a0 ? cm.M(40.0f) : 0, 0);
                                            FrameLayout frameLayout2 = new FrameLayout(eccVar3.getContext());
                                            LinearLayout linearLayout = new LinearLayout(eccVar3.getContext());
                                            m7c.h(j6c.A8, f6cVar, linearLayout);
                                            linearLayout.setOrientation(1);
                                            arrayList2 = arrayList52;
                                            zw1Var2 = zw1Var;
                                            bn9 a = di7Var.a();
                                            frameLayout2.addView(c8Var);
                                            linearLayout.addView(frameLayout2);
                                            z6 = z92;
                                            linearLayout.addView(new l8(eccVar3.getContext(), f6cVar), zdf.o(-1, 8));
                                            frameLayout2.setOnClickListener(new sx8(J2, (byte) 1));
                                            kn1Var = kn1Var22;
                                            arrayList = arrayList42;
                                            jn0Var3 = jn0Var2;
                                            acc accVar = new acc(eccVar3, di7Var, zw1Var2, a, linearLayout, J2, M);
                                            y56Var = J2;
                                            eccVar = eccVar3;
                                            di7Var.setOnClickListener(accVar);
                                            linearLayout.addView(a, zdf.o(-1, -2));
                                            M.q(linearLayout);
                                            y56Var.q(frameLayout);
                                            y56Var.k();
                                        }
                                        size = arrayList32.size();
                                        for (i3 = 0; i3 < size; i3++) {
                                            y56Var.b(((Integer) arrayList32.get(i3)).intValue(), (CharSequence) arrayList.get(i3), new xac((Object) eccVar, (Object) kn1Var, ((Integer) arrayList2.get(i3)).intValue(), (byte) 1), false);
                                        }
                                        y56Var.W(j6c.p1(0.06f, j6c.u0(j6c.y8, f6cVar)));
                                        y56Var.T(jn0Var3, pfe.k(f6cVar), false);
                                        y56Var.b0();
                                        ViewGroup viewGroup42 = y56Var.H;
                                        eccVar.W = viewGroup42;
                                        viewGroup42.setPivotX(0.0f);
                                        eccVar.W.setPivotY(0.0f);
                                        viewGroup.addView(eccVar.W, zdf.e(-2, -2, 51));
                                        viewGroup2 = eccVar.W;
                                        if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                            b = 3;
                                        } else {
                                            b = 3;
                                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup2).setOnSizeChangedListener(new t6c(eccVar, b));
                                            eccVar.W.setOnTouchListener(new c7(eccVar, (byte) 16));
                                        }
                                        if (z6) {
                                            eccVar2 = eccVar;
                                            z7 = true;
                                        } else {
                                            zw1 zw1Var4 = zw1Var2;
                                            hk9 hk9Var = new hk9((zw1Var2.getUserConfig().e() > zw1Var2.a() ? 1 : (zw1Var2.getUserConfig().e() == zw1Var2.a() ? 0 : -1)) == 0 ? b : (byte) 0, zw1Var2.getCurrentAccount(), eccVar.a, eccVar.getContext(), zw1Var4);
                                            hk9Var.a = true;
                                            hk9Var.setPadding(cm.M(4.0f) + (on6.a0 ? 0 : 24), cm.M(4.0f), cm.M(4.0f) + (on6.a0 ? 24 : 0), cm.M(22.0f));
                                            eccVar2 = eccVar;
                                            ug7 ug7Var6 = ug7Var3;
                                            hk9Var.setDelegate(new zjd(eccVar2, zw1Var4, ug7Var6, hk9Var, false, (byte) 17));
                                            eccVar2.T = hk9Var;
                                            viewGroup.addView(hk9Var, zdf.e(-2, (int) ((hk9Var.getTopOffset() / cm.p) + 52.0f + 22.0f), 51));
                                            z7 = true;
                                            hk9Var.m(ug7Var6, zw1Var4.v8, true);
                                            eccVar2.T.setTransitionProgress(1.0f);
                                        }
                                        eccVar2.e();
                                        eccVar2.g0 = new sv1(this, (byte) 5);
                                        eccVar2.show();
                                        return z7;
                                    }
                                }
                                z5 = false;
                                TLRPC.User user322 = zw1Var.f;
                                if (user322 == null) {
                                }
                                boolean z1022 = z5;
                                y56 J22 = y56.J(bccVar2, zw1Var.getResourceProvider(), null, !z2 || z4);
                                if (z4) {
                                }
                                size = arrayList32.size();
                                while (i3 < size) {
                                }
                                y56Var.W(j6c.p1(0.06f, j6c.u0(j6c.y8, f6cVar)));
                                y56Var.T(jn0Var3, pfe.k(f6cVar), false);
                                y56Var.b0();
                                ViewGroup viewGroup422 = y56Var.H;
                                eccVar.W = viewGroup422;
                                viewGroup422.setPivotX(0.0f);
                                eccVar.W.setPivotY(0.0f);
                                viewGroup.addView(eccVar.W, zdf.e(-2, -2, 51));
                                viewGroup2 = eccVar.W;
                                if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                }
                                if (z6) {
                                }
                                eccVar2.e();
                                eccVar2.g0 = new sv1(this, (byte) 5);
                                eccVar2.show();
                                return z7;
                            }
                        } else {
                            jn0Var2 = jn0Var;
                        }
                        viewGroup = bccVar4;
                        if (!z2) {
                            user2 = zw1Var.f;
                            if (!user2.bot) {
                                z5 = true;
                                TLRPC.User user3222 = zw1Var.f;
                                if (user3222 == null) {
                                }
                                boolean z10222 = z5;
                                y56 J222 = y56.J(bccVar2, zw1Var.getResourceProvider(), null, !z2 || z4);
                                if (z4) {
                                }
                                size = arrayList32.size();
                                while (i3 < size) {
                                }
                                y56Var.W(j6c.p1(0.06f, j6c.u0(j6c.y8, f6cVar)));
                                y56Var.T(jn0Var3, pfe.k(f6cVar), false);
                                y56Var.b0();
                                ViewGroup viewGroup4222 = y56Var.H;
                                eccVar.W = viewGroup4222;
                                viewGroup4222.setPivotX(0.0f);
                                eccVar.W.setPivotY(0.0f);
                                viewGroup.addView(eccVar.W, zdf.e(-2, -2, 51));
                                viewGroup2 = eccVar.W;
                                if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                }
                                if (z6) {
                                }
                                eccVar2.e();
                                eccVar2.g0 = new sv1(this, (byte) 5);
                                eccVar2.show();
                                return z7;
                            }
                        }
                        z5 = false;
                        TLRPC.User user32222 = zw1Var.f;
                        if (user32222 == null) {
                        }
                        boolean z102222 = z5;
                        y56 J2222 = y56.J(bccVar2, zw1Var.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList32.size();
                        while (i3 < size) {
                        }
                        y56Var.W(j6c.p1(0.06f, j6c.u0(j6c.y8, f6cVar)));
                        y56Var.T(jn0Var3, pfe.k(f6cVar), false);
                        y56Var.b0();
                        ViewGroup viewGroup42222 = y56Var.H;
                        eccVar.W = viewGroup42222;
                        viewGroup42222.setPivotX(0.0f);
                        eccVar.W.setPivotY(0.0f);
                        viewGroup.addView(eccVar.W, zdf.e(-2, -2, 51));
                        viewGroup2 = eccVar.W;
                        if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        eccVar2.e();
                        eccVar2.g0 = new sv1(this, (byte) 5);
                        eccVar2.show();
                        return z7;
                    }
                }
                zw1Var = zw1Var3;
                bccVar2 = bccVar;
                i2 = 51;
                I.W(j6c.p1(0.06f, j6c.u0(j6c.y8, f6cVar)));
                nn0 k22 = pfe.k(f6cVar);
                jn0Var = eccVar3.J;
                I.T(jn0Var, k22, r11);
                I.b0();
                ViewGroup viewGroup322 = I.H;
                eccVar3.U = viewGroup322;
                viewGroup322.setPivotX(0.0f);
                eccVar3.U.setPivotY(0.0f);
                bccVar4.addView(eccVar3.U, zdf.e(-2, -2, i2));
                ArrayList arrayList322 = new ArrayList();
                ArrayList arrayList422 = new ArrayList();
                ArrayList arrayList522 = new ArrayList();
                zw1Var.O6(ug7Var, arrayList322, arrayList422, arrayList522);
                kn1 kn1Var222 = new kn1(zw1Var, (byte) 11);
                ug7Var2 = eccVar3.K;
                ArrayList arrayList622 = zw1Var.getMediaDataController().n;
                if (zw1Var.B()) {
                }
                if (ug7Var2.p3()) {
                }
                boolean z922 = z3;
                if (!z2) {
                }
                if (zw1Var.e == null) {
                }
                jn0Var2 = jn0Var;
                viewGroup = bccVar4;
                if (!z2) {
                }
                z5 = false;
                TLRPC.User user322222 = zw1Var.f;
                if (user322222 == null) {
                }
                boolean z1022222 = z5;
                y56 J22222 = y56.J(bccVar2, zw1Var.getResourceProvider(), null, !z2 || z4);
                if (z4) {
                }
                size = arrayList322.size();
                while (i3 < size) {
                }
                y56Var.W(j6c.p1(0.06f, j6c.u0(j6c.y8, f6cVar)));
                y56Var.T(jn0Var3, pfe.k(f6cVar), false);
                y56Var.b0();
                ViewGroup viewGroup422222 = y56Var.H;
                eccVar.W = viewGroup422222;
                viewGroup422222.setPivotX(0.0f);
                eccVar.W.setPivotY(0.0f);
                viewGroup.addView(eccVar.W, zdf.e(-2, -2, 51));
                viewGroup2 = eccVar.W;
                if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z6) {
                }
                eccVar2.e();
                eccVar2.g0 = new sv1(this, (byte) 5);
                eccVar2.show();
                return z7;
            }
        }
        return false;
    }

    @Override // ve2
    public final void B0(bf2 bf2Var, boolean z) {
        e(bf2Var, z, true, false);
    }

    @Override // ve2
    public final void D(bf2 bf2Var, TLRPC.Document document, RectF rectF) {
        if (bf2Var == null || document == null) {
            return;
        }
        zw1 zw1Var = this.a;
        if (zw1Var.getParentLayout() == null || !U1(bf2Var)) {
            return;
        }
        boolean O3 = ug7.O3(document);
        bf2Var.setScrimBlockBounds(rectF);
        y56 K = y56.K(zw1Var, bf2Var);
        K.b(R.drawable.msg_download, on6.M0(O3 ? 2131745515 : 2131745535, null), new hq1(this, bf2Var, document, (byte) 3), false);
        K.p = new uv1(bf2Var, rectF, (byte) 0);
        K.c0();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // ve2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D0(bf2 bf2Var) {
        ug7 messageObject;
        TLRPC.MessageReplies messageReplies;
        int i;
        long j;
        pg7 currentMessagesGroup = bf2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (ug7) arrayList.get(0);
                ug7 ug7Var = messageObject;
                messageReplies = ug7Var.k.replies;
                if (messageReplies == null) {
                    i = messageReplies.read_max_id;
                    j = messageReplies.channel_id;
                } else {
                    i = -1;
                    j = 0;
                }
                int i2 = i;
                long j2 = j;
                zw1 zw1Var = this.a;
                zw1Var.ta(zw1Var.e.id, ug7Var, ug7Var.f1(), j2, i2, 0, null);
            }
        }
        messageObject = bf2Var.getMessageObject();
        ug7 ug7Var2 = messageObject;
        messageReplies = ug7Var2.k.replies;
        if (messageReplies == null) {
        }
        int i22 = i;
        long j22 = j;
        zw1 zw1Var2 = this.a;
        zw1Var2.ta(zw1Var2.e.id, ug7Var2, ug7Var2.f1(), j22, i22, 0, null);
    }

    @Override // ve2
    public final void D1(bf2 bf2Var, TLObject tLObject, boolean z) {
        aw5 aw5Var;
        int i;
        int i2;
        aw5 aw5Var2;
        zw1 zw1Var = this.a;
        if (zw1Var.getParentActivity() == null || tLObject == null) {
            return;
        }
        aw5Var = ((e) zw1Var).parentLayout;
        if (aw5Var != null) {
            aw5Var2 = ((e) zw1Var).parentLayout;
            if (((ActionBarLayout) aw5Var2).v()) {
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
        byte b = 0;
        if (!z || !z2) {
            if (dg2.V(z2 ? (TLRPC.Chat) tLObject : null)) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                i = ((e) zw1Var).currentAccount;
                long j = -chat.id;
                long j2 = chat.min ? 0L : chat.access_hash;
                i2 = ((e) zw1Var).currentAccount;
                th4 th4Var = new th4(j, j2, 0, "open_channel", null, "channel_rec", null, qh4.g(i2), Utilities.b.nextLong());
                String i3 = qh4.i(i);
                if (i3 != null) {
                    qh4.e.postRunnable(new kh4(i3, th4Var, b));
                }
            }
            zw1Var.presentFragment(new zw1(bundle));
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, zw1Var.getResourceProvider(), zw1Var.getParentActivity());
        m7c.h(j6c.A8, zw1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        c8 c8Var = new c8(zw1Var.getParentActivity(), false, false);
        c8Var.k(on6.M0(2131747417, null), R.drawable.msg_channel, null);
        c8Var.setMinimumWidth(v18.p2);
        c8Var.setOnClickListener(new o91(this, (byte) 10));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        c8 c8Var2 = new c8(zw1Var.getParentActivity(), false, false);
        c8Var2.k(on6.M0(2131746268, null), R.drawable.msg_addbot, null);
        c8Var2.setMinimumWidth(v18.p2);
        c8Var2.setOnClickListener(new b0(this, (TLRPC.Chat) tLObject, bf2Var, (byte) 19));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
        zw1 zw1Var2 = new zw1(bundle);
        zw1Var2.pa = true;
        zw1Var.presentFragmentAsPreviewWithMenu(zw1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
        zw1Var.v5();
    }

    @Override // ve2
    public final void E(bf2 bf2Var) {
        ug7 messageObject = bf2Var.getMessageObject();
        messageObject.k.summarizedOpen = !r1.summarizedOpen;
        messageObject.n6(true);
        zw1 zw1Var = this.a;
        zw1Var.getMessagesStorage().c2(ug7.B0(messageObject.k), messageObject.k);
        zw1Var.getMessagesController().o4.h(messageObject, true, false);
        e(bf2Var, true, false, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v9, types: [org.telegram.tgnet.TLRPC$ChatParticipant] */
    /* JADX WARN: Type inference failed for: r8v0, types: [jw1] */
    @Override // ve2
    public final void E1(bf2 bf2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull N0;
        TLRPC.User currentUser = bf2Var.getCurrentUser();
        zw1 zw1Var = this.a;
        if (!cm.F1(zw1Var.getParentActivity()) || (chat = zw1Var.e) == null || currentUser == null || dg2.V(chat)) {
            return;
        }
        ep7 messagesController = zw1Var.getMessagesController();
        long j = zw1Var.e.id;
        long j2 = currentUser.id;
        cu6 cu6Var = (cu6) messagesController.v1.f(j);
        if (cu6Var == null && (N0 = messagesController.N0(j)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j2) {
                    break;
                }
            }
        }
        chatParticipant = (TLObject) cu6Var.f(j2);
        d(bf2Var, chatParticipant);
    }

    @Override // ve2
    public final void G1(bf2 bf2Var) {
        ug7 messageObject = bf2Var.getMessageObject();
        zw1 zw1Var = this.a;
        zw1Var.y5 = messageObject;
        zw1Var.G7();
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x00ff, code lost:
    
        if (gl3.n(r5) != r8.o6) goto L77;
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
    @Override // ve2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(bf2 bf2Var, int i, float f, float f2, boolean z) {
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
        TLRPC.Chat M0;
        TLRPC.Message message2;
        TLRPC.MessageReplyHeader messageReplyHeader3;
        TLRPC.MessageReplyHeader messageReplyHeader4;
        TLRPC.Chat M02;
        TLRPC.MessageReplyHeader messageReplyHeader5;
        ug7 ug7Var;
        TLRPC.MessageReplyHeader messageReplyHeader6;
        TLRPC.MessageReplyHeader messageReplyHeader7;
        TLRPC.Message message3;
        TL_stories.StoryItem storyItem;
        a aVar;
        boolean b = b();
        zw1 zw1Var = this.a;
        if (!b && !z) {
            aVar = ((e) zw1Var).actionBar;
            if ((aVar.B() || zw1Var.f8()) && !zw1Var.A9.y(bf2Var.getMessageObject())) {
                zw1Var.Va(bf2Var, f, f2, !bf2Var.F2(f));
                return;
            }
            return;
        }
        if (muc.B(zw1Var.f)) {
            Y0(bf2Var);
            return;
        }
        ug7 messageObject = bf2Var.getMessageObject();
        if (messageObject != null) {
            if (messageObject.j4() && (storyItem = (message3 = messageObject.k).replyStory) != null) {
                if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    xv2.v(null, 2131744127, d51.b0(zw1Var), R.raw.story_bomb1, 36);
                    return;
                }
                storyItem.dialogId = gl3.n(message3.reply_to.peer);
                storyItem.messageId = messageObject.f1();
                storyItem.messageType = 3;
                mob.b(storyItem, zw1Var.f);
                zw1Var.getOrCreateStoryViewer().J(zw1Var.getParentActivity(), storyItem, dob.a(zw1Var.D0));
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
                long j2 = zw1Var.o6;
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
                                    j2 = gl3.n(peer2);
                                }
                                j = Long.MAX_VALUE;
                            } else {
                                TLRPC.Peer peer3 = messageFwdHeader.saved_from_peer;
                                if (peer3 != null) {
                                    j2 = gl3.n(peer3);
                                }
                                j = Long.MAX_VALUE;
                            }
                        }
                    } else {
                        if (!(peer instanceof TLRPC.TL_peerUser)) {
                            long n = gl3.n(peer);
                            z2 = true;
                            j = n;
                            str3 = str2;
                            M0 = j >= 0 ? zw1Var.getMessagesController().M0(Long.valueOf(-j)) : null;
                            if (j != Long.MAX_VALUE) {
                                boolean z3 = z2;
                                if (j == zw1Var.o6 || M0 == null || dg2.t0(M0) || (!M0.left && !M0.kicked)) {
                                    if (((j == zw1Var.o6 && (!dg2.c0(zw1Var.e) || !z3)) || j == Long.MAX_VALUE) && (zw1Var.j4 != 3 || ((ug7Var = messageObject.C) != null && ug7Var.S1() == zw1Var.c()))) {
                                        int i2 = zw1Var.j4;
                                        if (i2 == 2 || i2 == 1) {
                                            zw1Var.t9.z(i);
                                            zw1Var.finishFragment();
                                            return;
                                        }
                                        if (bArr != 0) {
                                            zw1Var.n8 = bArr;
                                        } else if (num != null) {
                                            zw1Var.m8 = num;
                                        } else {
                                            TLRPC.Message message5 = messageObject.k;
                                            if (message5 != null && (messageReplyHeader5 = message5.reply_to) != null && messageReplyHeader5.quote) {
                                                zw1Var.j8 = true;
                                                zw1Var.l8 = messageReplyHeader5.quote_text;
                                                zw1Var.o8 = r9;
                                                zw1Var.i8 = true;
                                            }
                                        }
                                        tj7 tj7Var = new tj7((Object) this, i, (Object) messageObject, (Object) num, (Object) bArr, (byte) 10);
                                        if (!zw1Var.G0.R) {
                                            tj7Var.run();
                                            return;
                                        }
                                        zw1Var.J3 = false;
                                        zw1Var.Qb(false, true, false);
                                        zw1Var.vd(zw1Var.getMediaDataController().e0(), zw1Var.getMediaDataController().i1, zw1Var.getMediaDataController().k0());
                                        cm.g3(tj7Var, 80L);
                                        return;
                                    }
                                    Integer num2 = num;
                                    byte[] bArr3 = bArr;
                                    if (LaunchActivity.L1 != null) {
                                        k21 k21Var = zw1Var.Fc;
                                        if (k21Var != null) {
                                            k21Var.a(false);
                                            zw1Var.Fc = null;
                                        }
                                        LaunchActivity launchActivity = LaunchActivity.L1;
                                        final uu uuVar = new uu(this, messageObject, bf2Var);
                                        zw1Var.Fc = uuVar;
                                        int f1 = messageObject.f1();
                                        ArrayList arrayList = launchActivity.h0;
                                        if (j < 0 && (M02 = ep7.s1(launchActivity.S).M0(Long.valueOf(-j))) != null && dg2.c0(M02)) {
                                            uuVar.d();
                                            final byte b2 = 0;
                                            launchActivity.l0(j, Integer.valueOf(i), str3, num2, bArr3, new Runnable() { // from class: nc6
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b3 = b2;
                                                    uu uuVar2 = uuVar;
                                                    switch (b3) {
                                                        case 0:
                                                            String str5 = LaunchActivity.G1;
                                                            uuVar2.c(false);
                                                            break;
                                                        default:
                                                            String str6 = LaunchActivity.G1;
                                                            uuVar2.c(false);
                                                            break;
                                                    }
                                                }
                                            }, f1, r9);
                                            return;
                                        }
                                        String str5 = str3;
                                        int i3 = r9;
                                        uuVar.d();
                                        Bundle bundle = new Bundle();
                                        if (j >= 0) {
                                            bundle.putLong("user_id", j);
                                        } else {
                                            long j3 = -j;
                                            TLRPC.Chat M03 = ep7.s1(launchActivity.S).M0(Long.valueOf(j3));
                                            if (M03 != null && M03.forum) {
                                                final byte b3 = 1;
                                                launchActivity.l0(j, Integer.valueOf(i), str5, num2, bArr3, new Runnable() { // from class: nc6
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        byte b32 = b3;
                                                        uu uuVar2 = uuVar;
                                                        switch (b32) {
                                                            case 0:
                                                                String str52 = LaunchActivity.G1;
                                                                uuVar2.c(false);
                                                                break;
                                                            default:
                                                                String str6 = LaunchActivity.G1;
                                                                uuVar2.c(false);
                                                                break;
                                                        }
                                                    }
                                                }, f1, i3);
                                                return;
                                            }
                                            bundle.putLong("chat_id", j3);
                                        }
                                        bundle.putInt("message_id", i);
                                        e eVar = !arrayList.isEmpty() ? (e) y40.g(1, arrayList) : null;
                                        if (eVar == null || ep7.s1(launchActivity.S).C(bundle, eVar, null, null)) {
                                            cm.f3(new yb6(launchActivity, bundle, bArr3, i, num2, str5, i3, j, uuVar, eVar));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            message2 = messageObject.k;
                            if (message2 != null || (messageReplyHeader4 = message2.reply_to) == null || TextUtils.isEmpty(messageReplyHeader4.quote_text) || !messageObject.c1 || messageObject.d1 || messageObject.W5()) {
                                TLRPC.Message message6 = messageObject.k;
                                d51.b0(zw1Var).Q(R.raw.error, 36, on6.M0((message6 == null && (messageReplyHeader3 = message6.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? dg2.T(M0) ? 2131746038 : 2131746039 : 2131746037 : (M0 == null && M0.megagroup) ? 2131745860 : !dg2.T(M0) ? 2131745861 : 2131745862, null)).k(true);
                            } else {
                                messageObject.d1 = true;
                                zw1Var.gd(messageObject, true);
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
                    d51.b0(zw1Var).Q(R.raw.error, 36, on6.M0((message62 == null && (messageReplyHeader3 = message62.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? dg2.T(M0) ? 2131746038 : 2131746039 : 2131746037 : (M0 == null && M0.megagroup) ? 2131745860 : !dg2.T(M0) ? 2131745861 : 2131745862, null)).k(true);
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
                d51.b0(zw1Var).Q(R.raw.error, 36, on6.M0((message622 == null && (messageReplyHeader3 = message622.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? dg2.T(M0) ? 2131746038 : 2131746039 : 2131746037 : (M0 == null && M0.megagroup) ? 2131745860 : !dg2.T(M0) ? 2131745861 : 2131745862, null)).k(true);
            }
            num = Integer.valueOf(messageReplyHeader7.todo_item_id);
            str = null;
            str2 = str;
            bArr = str;
            long j22 = zw1Var.o6;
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
            d51.b0(zw1Var).Q(R.raw.error, 36, on6.M0((message6222 == null && (messageReplyHeader3 = message6222.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? dg2.T(M0) ? 2131746038 : 2131746039 : 2131746037 : (M0 == null && M0.megagroup) ? 2131745860 : !dg2.T(M0) ? 2131745861 : 2131745862, null)).k(true);
        }
    }

    @Override // ve2
    public final boolean H0(bf2 bf2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        int i;
        int i2;
        boolean q3 = ug7.q3(bf2Var.getMessageObject().k);
        zw1 zw1Var = this.a;
        if (q3) {
            TLRPC.Message message = bf2Var.getMessageObject().k;
            long n = gl3.n(message != null ? message.from_id : null);
            d51 b0 = d51.b0(zw1Var);
            i2 = ((e) zw1Var).currentAccount;
            b0.Q(R.raw.passcode_lock_close, 36, cm.V2(on6.a0(null, null, 2131743607, gl3.k(i2, n)))).k(true);
            return false;
        }
        if (!bf2Var.getMessageObject().q()) {
            TLRPC.Message message2 = bf2Var.getMessageObject().k;
            long n2 = gl3.n(message2 != null ? message2.from_id : null);
            d51 b02 = d51.b0(zw1Var);
            i = ((e) zw1Var).currentAccount;
            b02.Q(R.raw.passcode_lock_close, 36, cm.V2(on6.a0(null, null, 2131743608, gl3.k(i, n2)))).k(true);
            return false;
        }
        if (!zw1Var.getUserConfig().p()) {
            d51.b0(zw1Var).Q(R.raw.star_premium_2, 36, cm.Q2(on6.M0(2131743584, null), -1, 2, new sv1(this, (byte) 9), null)).k(true);
            return false;
        }
        final long M = dg2.M(zw1Var.e, zw1Var.v8, true);
        final noa sendMessagesHelper = zw1Var.getSendMessagesHelper();
        final ug7 messageObject = bf2Var.getMessageObject();
        sendMessagesHelper.getClass();
        if (messageObject == null) {
            return true;
        }
        final int hash = Objects.hash(Long.valueOf(ug7.B0(messageObject.k)), Integer.valueOf(messageObject.f1()), Integer.valueOf(todoItem.id));
        sendMessagesHelper.L.put(Integer.valueOf(hash), Boolean.valueOf(z));
        TLRPC.TL_messages_toggleTodoCompleted tL_messages_toggleTodoCompleted = new TLRPC.TL_messages_toggleTodoCompleted();
        tL_messages_toggleTodoCompleted.msg_id = messageObject.f1();
        tL_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().j1(ug7.B0(messageObject.k));
        if (z) {
            tL_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
        } else {
            tL_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
        }
        sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_toggleTodoCompleted, new RequestDelegate() { // from class: yna
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                noa noaVar = noa.this;
                final boolean z2 = z;
                if (tL_error == null) {
                    final sr7 messagesStorage = noaVar.getMessagesStorage();
                    ug7 ug7Var = messageObject;
                    final long B0 = ug7.B0(ug7Var.k);
                    final int f1 = ug7Var.f1();
                    final int i3 = todoItem.id;
                    final long e = messagesStorage.getUserConfig().e();
                    final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                    iu3 iu3Var = messagesStorage.a;
                    final long j = M;
                    iu3Var.b(new Runnable() { // from class: yq7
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
                            sr7 sr7Var = sr7.this;
                            long j2 = B0;
                            int i4 = f1;
                            long j3 = e;
                            long j4 = j;
                            int i5 = i3;
                            boolean z3 = z2;
                            int i6 = currentTime;
                            SQLiteCursor sQLiteCursor3 = null;
                            try {
                                sQLiteCursor = sr7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
                                try {
                                    if (sQLiteCursor.next() && (byteBufferValue2 = sQLiteCursor.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), true);
                                        TLdeserialize.readAttachPath(byteBufferValue2, j3);
                                        byteBufferValue2.reuse();
                                        sQLiteCursor.dispose();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                                            ug7.g6(sr7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia, i5, z3, i6);
                                            sQLitePreparedStatement = sr7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                                            try {
                                                sQLitePreparedStatement.requery();
                                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                                ug7.x5(TLdeserialize);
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
                                                    pj4.g(e, true);
                                                    if (sQLiteCursor != null) {
                                                        sQLiteCursor.dispose();
                                                        sQLiteCursor = null;
                                                    }
                                                    if (sQLitePreparedStatement2 != null) {
                                                        sQLitePreparedStatement2.dispose();
                                                        sQLitePreparedStatement3 = null;
                                                        if (sr7Var.u0(5, j2)) {
                                                        }
                                                    } else {
                                                        sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                                        if (sr7Var.u0(5, j2)) {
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
                                if (sr7Var.u0(5, j2)) {
                                    try {
                                        sQLiteCursor2 = sQLiteCursor;
                                        try {
                                            queryFinalized = sr7Var.b.queryFinalized("SELECT data FROM messages_topics WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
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
                                            pj4.g(e, true);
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
                                            ug7.g6(sr7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia2, i5, z3, i6);
                                            queryFinalized.dispose();
                                            try {
                                                SQLitePreparedStatement executeFast = sr7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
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
                                                        pj4.g(e, true);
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
                    noaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                }
                cm.f3(new wc4((Object) noaVar, hash, z2, (byte) 3));
            }
        });
        return true;
    }

    @Override // ve2
    public final qt8 H1() {
        return this.a.cb;
    }

    @Override // ve2
    public final boolean I() {
        SparseArray[] sparseArrayArr = this.a.r6;
        return sparseArrayArr[1].size() + sparseArrayArr[0].size() > 0;
    }

    @Override // ve2
    public final void I0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        zw1 zw1Var = this.a;
        if (zw1Var.e8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) nzb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (zw1Var.getParentActivity() != null) {
            if (zw1Var.g1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                ot1 ot1Var = zw1Var.d0;
                ug7 messageObject = bf2Var.getMessageObject();
                ug7 messageObject2 = bf2Var.getMessageObject();
                es1 es1Var = null;
                String str = tL_inlineButtonTypeUrl != null ? tL_inlineButtonTypeUrl.url : null;
                k21 k21Var = zw1Var.Fc;
                if (k21Var != null) {
                    k21Var.a(true);
                    zw1Var.Fc = null;
                }
                if (str == null || bf2Var.getMessageObject() == null) {
                    zw1Var.Fc = null;
                } else {
                    es1Var = new es1(zw1Var, bf2Var.getMessageObject().f1(), str, bf2Var, (byte) 1);
                    zw1Var.Fc = es1Var;
                }
                ot1Var.u0(keyboardButtonProto, messageObject, messageObject2, es1Var);
            }
        }
    }

    @Override // ve2
    public final void J(bf2 bf2Var, CharacterStyle characterStyle, boolean z) {
        b22 b22Var;
        zw1 zw1Var = this.a;
        if (!z && (b22Var = zw1Var.f4) != null) {
            b22Var.b(bf2Var.getMessageObject(), characterStyle instanceof grc ? "@" : (!(characterStyle instanceof URLSpan) || (characterStyle instanceof hw4)) ? null : ((URLSpan) characterStyle).getURL());
        }
        zw1Var.s6(characterStyle, z, bf2Var.getMessageObject(), bf2Var);
    }

    @Override // ve2
    public final void J1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new xn2(str2, str, false), 0, spannableString.length(), 33);
        cm.g(spannableString);
        d51.b0(this.a).i(on6.M0(2131751981, null)).j();
    }

    @Override // ve2
    public final boolean K() {
        zw1 zw1Var = this.a;
        return muc.B(zw1Var.f) || muc.D(zw1Var.f);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[RETURN] */
    @Override // ve2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean K1(long j) {
        TLRPC.ChatFull N0;
        zw1 zw1Var = this.a;
        TLRPC.Chat chat = zw1Var.e;
        if (chat != null && !dg2.V(chat)) {
            ep7 messagesController = zw1Var.getMessagesController();
            long j2 = zw1Var.e.id;
            if (j2 == j) {
                messagesController.getClass();
                return true;
            }
            cu6 cu6Var = (cu6) messagesController.v1.f(j2);
            if (cu6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
                for (int i = 0; i < N0.participants.participants.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                    if (chatParticipant.user_id == j) {
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            return true;
                        }
                    }
                }
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) cu6Var.f(j);
            if ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant instanceof TLRPC.TL_channelParticipantCreator)) {
            }
        }
        return false;
    }

    @Override // ve2
    public final void L0(bf2 bf2Var) {
        int i;
        int i2;
        at1 at1Var;
        ug7 primaryMessageObject = bf2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.g3 = !primaryMessageObject.g3;
            primaryMessageObject.M1 = true;
            zw1 zw1Var = this.a;
            xs1 xs1Var = zw1Var.D0;
            if (xs1Var != null && (at1Var = zw1Var.F0) != null && at1Var.y < 0) {
                for (int childCount = xs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = zw1Var.D0.getChildAt(childCount);
                    zw1Var.D0.getClass();
                    i = RecyclerView.U(childAt);
                    if (i >= 0 && bie.d(childAt)) {
                        i2 = zw1Var.n7(childAt);
                        break;
                    }
                }
            }
            i = -1;
            i2 = 0;
            zw1Var.hd(primaryMessageObject, false);
            pr5 pr5Var = zw1Var.S1;
            if (pr5Var != null) {
                pr5Var.f(true);
            }
            if (i < 0 || bf2Var.getCurrentMessagesGroup() != null) {
                return;
            }
            zw1Var.F0.g1(i, i2);
        }
    }

    @Override // ve2
    public final void M0(bf2 bf2Var, float f, float f2) {
        this.a.e6(bf2Var, true, false, f, f2, false, false, false);
    }

    @Override // ve2
    public final void M1(bf2 bf2Var) {
        ug7 messageObject = bf2Var.getMessageObject();
        if (messageObject == null || messageObject.D != 27) {
            return;
        }
        messageObject.f6();
        messageObject.M1 = true;
        bf2Var.J1();
        bf2Var.requestLayout();
        this.a.G0.M(messageObject, false, false);
    }

    @Override // ve2
    public final boolean O1(ug7 ug7Var) {
        return !this.a.s.containsKey(ug7Var);
    }

    @Override // ve2
    public final int P() {
        return this.a.j4;
    }

    @Override // ve2
    public final String P0(bf2 bf2Var) {
        zw1 zw1Var;
        int i;
        if (bf2Var.getMessageObject() == null || (i = (zw1Var = this.a).Bc) == 0 || i != bf2Var.getMessageObject().f1() || zw1Var.Cc != 3) {
            return null;
        }
        return zw1Var.Ec;
    }

    @Override // ve2
    public final void P1(bf2 bf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        a aVar;
        ug7 messageObject;
        if (chat == null) {
            return;
        }
        zw1 zw1Var = this.a;
        aVar = ((e) zw1Var).actionBar;
        if (aVar.B() || zw1Var.f8()) {
            zw1Var.Va(bf2Var, f, f2, true);
            return;
        }
        if (z || !chat.signature_profiles || (messageObject = bf2Var.getMessageObject()) == null || ug7.B0(messageObject.k) == 1271266957) {
            g(bf2Var, chat, i, z);
        } else {
            zw1Var.Ia(gl3.n(messageObject.k.from_id));
        }
    }

    @Override // ve2
    public final void Q(bf2 bf2Var) {
        ug7 primaryMessageObject = bf2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.hd(primaryMessageObject, false);
    }

    @Override // ve2
    public final void Q0(bf2 bf2Var) {
        float M;
        if (bf2Var.getMessageObject().D3()) {
            S0();
            return;
        }
        zw1 zw1Var = this.a;
        if (zw1Var.D3 || zw1Var.D0 == null || zw1Var.getParentActivity() == null || zw1Var.fragmentView == null) {
            return;
        }
        if (zw1Var.M2 == null) {
            int indexOfChild = zw1Var.p1.indexOfChild(zw1Var.X);
            if (indexOfChild == -1) {
                return;
            }
            pr5 D4 = zw1Var.D4(250.0f, 3, indexOfChild + 1, false);
            zw1Var.M2 = D4;
            D4.v(on6.M0(2131749014, null));
        }
        ug7 messageObject = bf2Var.getMessageObject();
        if (messageObject != null) {
            TLRPC.User currentUser = bf2Var.getCurrentUser();
            if (currentUser == null || currentUser.id != 0) {
                float M2 = cm.M(22.0f);
                M = (messageObject.T3() || !bf2Var.E9 || bf2Var.p9 == null) ? M2 : cm.M(20.0f) + M2;
            } else {
                M = (bf2Var.getMeasuredHeight() - Math.max(0, bf2Var.getBottom() - ((View) bf2Var.getParent()).getMeasuredHeight())) - cm.M(50.0f);
            }
            if (zw1Var.A7(bf2Var, M) > cm.M(80.0f)) {
                zw1Var.M2.y(zw1Var.z7(bf2Var, bf2Var.getForwardNameCenterX()), zw1Var.A7(bf2Var, M) - cm.M(4.0f), true);
            }
        }
    }

    @Override // ve2
    public final void Q1(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        zw1 zw1Var = this.a;
        zw1Var.getSendMessagesHelper().m0(true, bf2Var.getMessageObject(), keyboardInlineButton, null, null, zw1Var);
    }

    @Override // ve2
    public final int R(bf2 bf2Var) {
        lw8 lw8Var;
        zw1 zw1Var = this.a;
        if (!zw1Var.Id.f || (lw8Var = zw1Var.Rd) == null || lw8Var.n != bf2Var || lw8Var.a.getWidth() <= 0) {
            return 0;
        }
        return zw1Var.Rd.a.getHeight();
    }

    @Override // ve2
    public final boolean R0(bf2 bf2Var, TL_iv.PageBlock pageBlock) {
        ug7 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (bf2Var != null && pageBlock != null) {
            zw1 zw1Var = this.a;
            if (zw1Var.getParentActivity() != null && (messageObject = bf2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.y2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.y2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    yz9 yz9Var = (yz9) arrayList2.get(i);
                    if (yz9Var instanceof l0a) {
                        arrayList.add(((l0a) yz9Var).w0);
                    } else if (yz9Var instanceof y0a) {
                        arrayList.add(((y0a) yz9Var).w0);
                    } else if (yz9Var instanceof d0a) {
                        ArrayList arrayList3 = ((d0a) yz9Var).d0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((sz9) obj).b);
                        }
                    } else if (yz9Var instanceof p0a) {
                        ArrayList arrayList4 = ((p0a) yz9Var).d0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((sz9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer q0 = PhotoViewer.q0();
                    q0.T1(null, zw1Var, null);
                    return q0.m1(null, null, null, null, null, null, null, indexOf, new qv1(zw1Var, arrayList), null, 0L, 0L, 0L, true, new pv1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // ve2
    public final boolean R1(bf2 bf2Var, final TLRPC.User user) {
        char c;
        int i;
        sd0 b;
        int i2;
        st1 st1Var;
        rt1 rt1Var;
        final byte b2 = 0;
        if (!f()) {
            return false;
        }
        zw1 zw1Var = this.a;
        final byte b3 = 1;
        ?? r2 = (zw1Var.e == null || ((st1Var = zw1Var.g1) != null && st1Var.getVisibility() == 0) || ((rt1Var = zw1Var.W) != null && rt1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat = zw1Var.e;
        ?? r4 = (chat == null || !(zw1Var.v4 == 0 || zw1Var.A4) || (dg2.T(chat) && !zw1Var.e.megagroup)) ? 0 : 1;
        yd0[] yd0VarArr = new yd0[r2 + 2 + r4];
        yd0VarArr[0] = yd0.d;
        yd0VarArr[1] = yd0.h;
        final byte b4 = 2;
        if (r2 != 0) {
            yd0VarArr[2] = yd0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            yd0VarArr[c] = yd0.r;
        }
        TLRPC.UserFull Y1 = zw1Var.getMessagesController().Y1(user.id);
        if (Y1 != null) {
            b = sd0.c(user, Y1, yd0VarArr);
            if (!pp4.h(b)) {
                i2 = ((e) zw1Var).classGuid;
                b = sd0.b(user, i2, yd0VarArr);
            }
        } else {
            i = ((e) zw1Var).classGuid;
            b = sd0.b(user, i, yd0VarArr);
        }
        if (pp4.h(b)) {
            pp4.p().G((ViewGroup) zw1Var.fragmentView, zw1Var.Ka, b, new df((Object) this, (Object) bf2Var, (Object) user, (byte) 15));
            return true;
        }
        y56 K = y56.K(zw1Var, bf2Var);
        K.b(R.drawable.msg_openprofile, on6.M0(2131747392, null), new Runnable(this) { // from class: xv1
            public final /* synthetic */ jw1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b2;
                TLRPC.User user2 = user;
                jw1 jw1Var = this.b;
                switch (b5) {
                    case 0:
                        jw1Var.l(user2, false);
                        break;
                    case 1:
                        jw1Var.c(user2);
                        break;
                    default:
                        jw1Var.a.Ga(user2);
                        break;
                }
            }
        }, false);
        K.b(R.drawable.msg_discussion, on6.M0(2131745199, null), new hq1(this, bf2Var, user, (byte) 4), false);
        K.l(R.drawable.msg_mention, on6.M0(2131748291, null), new Runnable(this) { // from class: xv1
            public final /* synthetic */ jw1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b3;
                TLRPC.User user2 = user;
                jw1 jw1Var = this.b;
                switch (b5) {
                    case 0:
                        jw1Var.l(user2, false);
                        break;
                    case 1:
                        jw1Var.c(user2);
                        break;
                    default:
                        jw1Var.a.Ga(user2);
                        break;
                }
            }
        }, r2);
        K.l(R.drawable.msg_search, on6.M0(2131753744, null), new Runnable(this) { // from class: xv1
            public final /* synthetic */ jw1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TLRPC.User user2 = user;
                jw1 jw1Var = this.b;
                switch (b5) {
                    case 0:
                        jw1Var.l(user2, false);
                        break;
                    case 1:
                        jw1Var.c(user2);
                        break;
                    default:
                        jw1Var.a.Ga(user2);
                        break;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -cm.M(48.0f));
        K.c0();
        return true;
    }

    @Override // ve2
    public final void S(bf2 bf2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        zw1 zw1Var = this.a;
        if (zw1Var.getParentActivity() != null) {
            if (zw1Var.Da == null) {
                jh9 jh9Var = new jh9(zw1Var.getParentActivity());
                zw1Var.Da = jh9Var;
                zw1Var.p1.addView(jh9Var, zdf.e(-1, -1, 48));
            }
            jh9 jh9Var2 = zw1Var.Da;
            HashMap hashMap = jh9Var2.a;
            ArrayList arrayList = jh9Var2.c;
            arrayList.clear();
            int i = jh9Var2.d;
            ztc h = ztc.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.Z) {
                ArrayList arrayList2 = l47.d0(i).m1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && ep7.s1(i).X1(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = ep7.s1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !gl3.B(j3)) {
                        if (gl3.D(dialog.id)) {
                            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(dialog.id));
                            if (X1 != null && !muc.v(X1) && !muc.z(X1) && !muc.C(X1.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-dialog.id));
                            if (M0 != null && !M0.forum && !dg2.r0(M0) && ((!M0.gigagroup || dg2.N(M0)) && (!dg2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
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
            String b = jh9.b(bf2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && gl3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                ih9 ih9Var = new ih9(jh9Var2, bf2Var, arrayList5, new of9(jh9Var2, b, (byte) 7));
                ih9Var.setBounds(0, 0, jh9Var2.getMeasuredWidth(), jh9Var2.getMeasuredHeight());
                ih9Var.setCallback(jh9Var2);
                if (hashMap.containsKey(b)) {
                    return;
                }
                hashMap.put(b, ih9Var);
            }
        }
    }

    @Override // ve2
    public final void S0() {
        zw1 zw1Var = this.a;
        zw1Var.o6();
        UndoView undoView = zw1Var.Q3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, zw1Var.o6, null);
    }

    @Override // ve2
    public final jx1 T() {
        return this.a.Vc;
    }

    @Override // ve2
    public final void T0(bf2 bf2Var) {
        zw1 zw1Var = this.a;
        if (!zw1Var.getMessagesController().h5()) {
            ee eeVar = new ee(3, null, zw1Var.getParentActivity());
            eeVar.r(200L);
            zw1Var.getMessagesController().R0(new sd(this, eeVar, bf2Var, (byte) 11));
        } else {
            if (bf2Var.getMessageObject() != null) {
                bf2Var.getMessageObject().t2 = Boolean.FALSE;
            }
            bf2Var.R3();
        }
    }

    @Override // ve2
    public final void U(ug7 ug7Var) {
        this.a.s.put(ug7Var, Boolean.TRUE);
    }

    @Override // ve2
    public final void U0(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.u6(bf2Var, reactionCount, z, f, f2);
    }

    @Override // ve2
    public final boolean U1(bf2 bf2Var) {
        ug7 messageObject = bf2Var == null ? null : bf2Var.getMessageObject();
        if (messageObject == null || messageObject.k == null) {
            return false;
        }
        zw1 zw1Var = this.a;
        return (zw1Var.j4 == 1 || zw1Var.d8() || messageObject.k.noforwards || messageObject.D == 29) ? false : true;
    }

    @Override // ve2
    public final void V(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        fs1 fs1Var;
        int i;
        do7 do7Var;
        ug7 messageObject = bf2Var.getMessageObject();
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
                        TLRPC.TL_message U5 = zw1.U5(message);
                        if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                            U5.attachPath = tL_messageExtendedMedia.attachPath;
                        } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                            U5.attachPath = message.attachPath;
                        }
                        U5.media = tL_messageExtendedMedia.media;
                        U5.noforwards = true;
                        arrayList.add(new ug7(messageObject.K1, U5, false, true));
                    }
                }
                if (i2 <= -1 || arrayList.isEmpty()) {
                    return;
                }
                PhotoViewer q0 = PhotoViewer.q0();
                zw1 zw1Var = this.a;
                q0.T1(null, zw1Var, zw1Var.Ka);
                PhotoViewer.q0().n1(arrayList, i2, this.a.a(), 0L, 0L, this.a.nb);
                return;
            }
            return;
        }
        zw1 zw1Var2 = this.a;
        k21 k21Var = zw1Var2.Fc;
        if (k21Var != null) {
            k21Var.a(true);
            zw1Var2.Fc = null;
        }
        if (bf2Var.getMessageObject() == null) {
            zw1Var2.Fc = null;
            fs1Var = null;
        } else {
            fs1Var = new fs1(zw1Var2, bf2Var.getMessageObject().f1(), bf2Var, b);
            zw1Var2.Fc = fs1Var;
        }
        i = ((e) this.a).currentAccount;
        afb v = afb.v(i, false);
        Objects.requireNonNull(fs1Var);
        fq1 fq1Var = new fq1(fs1Var, (byte) 9);
        Context context = LaunchActivity.L1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        f6c F = afb.F();
        if (messageObject == null || context == null) {
            do7Var = null;
        } else {
            long B0 = ug7.B0(messageObject.k);
            int f1 = messageObject.f1();
            TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
            tL_inputInvoiceMessage.peer = ep7.s1(v.a).j1(B0);
            tL_inputInvoiceMessage.msg_id = f1;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = ty0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
            do7Var = new do7(v, ConnectionsManager.getInstance(v.a).sendRequest(tL_payments_getPaymentForm, new xv0((Object) v, (Object) messageObject, (Object) tL_inputInvoiceMessage, (Object) fq1Var, (byte) 24)), (byte) 24);
        }
        if (do7Var != null) {
            fs1Var.b = do7Var;
            fs1Var.d();
        }
    }

    @Override // ve2
    public final void W(bf2 bf2Var, lb8 lb8Var) {
        TLRPC.Message message;
        if (bf2Var == null) {
            lb8Var.run();
            return;
        }
        ug7 messageObject = bf2Var.getMessageObject();
        if (messageObject == null || ((messageObject.s4() && !messageObject.d3()) || (message = messageObject.k) == null || message.rich_message == null)) {
            lb8Var.run();
        } else {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
        }
    }

    @Override // ve2
    public final void W0(bf2 bf2Var) {
        int i;
        ei2 ei2Var;
        pg7 pg7Var;
        int i2;
        zw1 zw1Var = this.a;
        jh9 jh9Var = zw1Var.Da;
        if (jh9Var != null) {
            HashMap hashMap = jh9Var.a;
            ih9 ih9Var = (ih9) hashMap.get(jh9.b(bf2Var));
            w41 w41Var = null;
            ug7 ug7Var = ih9Var != null ? ih9Var.I : null;
            ih9 ih9Var2 = (ih9) zw1Var.Da.a.get(jh9.b(bf2Var));
            long j = (ih9Var2 == null || (i2 = ih9Var2.V) == -1) ? 0L : ih9Var2.x[i2].d;
            if (ug7Var != null && j != 0) {
                Activity parentActivity = zw1Var.getParentActivity();
                i = ((e) zw1Var).currentAccount;
                if (!ek.h(parentActivity, i, j, false)) {
                    ArrayList arrayList = (ug7Var.d1() == 0 || (pg7Var = (pg7) zw1Var.S6.f(ug7Var.d1())) == null) ? null : pg7Var.d;
                    if (arrayList == null) {
                        arrayList = ny6.r(ug7Var);
                    }
                    boolean z = j == ztc.h(ztc.w0).n;
                    long j2 = j;
                    ei2 ei2Var2 = new ei2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        ei2Var2.run();
                        ei2Var = null;
                    } else {
                        ei2Var = ei2Var2;
                    }
                    w41Var = d51.v(zw1Var.getParentActivity(), zw1Var, null, 1, j2, 1, zw1Var.getThemedColor(j6c.oj), zw1Var.getThemedColor(j6c.qj), 5000, false, ei2Var);
                    w41Var.k = true;
                    w41Var.k(w41Var.e instanceof h41);
                }
            }
            ih9 ih9Var3 = (ih9) hashMap.get(jh9.b(bf2Var));
            if (ih9Var3 != null) {
                if (w41Var == null) {
                    ih9Var3.V = -1;
                    ih9Var3.d();
                    return;
                }
                a41 a41Var = w41Var.e;
                if (!(a41Var instanceof d41)) {
                    ih9Var3.d();
                    return;
                }
                d41 d41Var = (d41) a41Var;
                ih9Var3.a0 = d41Var;
                d41Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = ih9Var3.a0.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new y(ih9Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ve2
    public final void W1(bf2 bf2Var, float f, float f2) {
        ug7 messageObject = bf2Var.getMessageObject();
        int i = messageObject.D;
        zw1 zw1Var = this.a;
        if (i != 16) {
            zw1Var.e6(bf2Var, true, false, f, f2, messageObject.N3(), false, false);
            return;
        }
        TLRPC.MessageAction messageAction = messageObject.k.action;
        int i2 = 0;
        if (!(messageAction instanceof TLRPC.TL_messageActionConferenceCall)) {
            TLRPC.User user = zw1Var.f;
            if (user != null) {
                boolean O4 = messageObject.O4();
                TLRPC.UserFull userFull = zw1Var.w8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                u5d.m(user, O4, i2, zw1Var.getParentActivity(), zw1Var.getMessagesController().Y1(zw1Var.f.id), zw1Var.getAccountInstance());
                return;
            }
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(Long.valueOf(zw1Var.a()));
        ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
        int size = arrayList.size();
        while (i2 < size) {
            TLRPC.Peer peer = arrayList.get(i2);
            i2++;
            hashSet.add(Long.valueOf(gl3.n(peer)));
        }
        TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
        tL_inputGroupCallInviteMessage.msg_id = messageObject.f1();
        ee eeVar = new ee(3, null, zw1Var.getParentActivity());
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallInviteMessage;
        getgroupcall.limit = zw1Var.getMessagesController().q4.G3.f();
        eeVar.setOnCancelListener(new dv0(this, zw1Var.getConnectionsManager().sendRequest(getgroupcall, new hp0((Object) this, (Object) eeVar, (Object) hashSet, (Object) tL_inputGroupCallInviteMessage, (Object) messageObject, (byte) 5)), (byte) 2));
        eeVar.r(600L);
    }

    @Override // ve2
    public final void X(bf2 bf2Var, TLRPC.User user, float f, float f2) {
        a aVar;
        zw1 zw1Var = this.a;
        aVar = ((e) zw1Var).actionBar;
        boolean z = true;
        if (aVar.B() || zw1Var.f8()) {
            zw1Var.Va(bf2Var, f, f2, true);
            return;
        }
        if (bf2Var != null && bf2Var.getMessageObject() != null && bf2Var.getMessageObject().v4()) {
            p1(bf2Var, 10);
            return;
        }
        if (!dg2.c0(zw1Var.e) && !zw1Var.n8()) {
            z = false;
        }
        l(user, z);
    }

    @Override // ve2
    public final void X1() {
        this.a.T7();
    }

    @Override // ve2
    public final void Y(int i) {
        int i2;
        SpannableStringBuilder V2;
        int i3;
        byte b = 3;
        byte b2 = 2;
        byte b3 = 1;
        zw1 zw1Var = this.a;
        try {
            if (i == 0) {
                zw1Var.z5();
                ku1 ku1Var = zw1Var.R3;
                if (ku1Var != null) {
                    ku1Var.l(0L, 84, null, new sv1(this, b3));
                    zw1Var.R3.performHapticFeedback(3, 2);
                    return;
                }
                return;
            }
            if (i == 1) {
                String x = on6.x(zw1Var.getMessagesController().N3, true);
                if (zw1Var.getMessagesController().N3 > 0) {
                    i3 = ((e) zw1Var).currentAccount;
                    V2 = cm.V2(on6.G(nlc.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) zw1Var).currentAccount;
                    V2 = cm.V2(on6.G(nlc.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                d51.b0(zw1Var).G(R.raw.transcribe, 6, V2).k(true);
                zw1Var.fragmentView.performHapticFeedback(3, 2);
                return;
            }
            if (i == 2 || i == 3) {
                String x2 = on6.x(zw1Var.getMessagesController().N3, true);
                d51 b0 = d51.b0(zw1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) cm.V2(on6.G(zw1Var.getMessagesController().M3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ").append(i == 2 ? cm.Q2(on6.M0(2131743490, null), -1, 0, new sv1(this, b2), null) : zw1Var.getMessagesController().N3 <= 0 ? "" : cm.Q2(on6.a0(null, null, 2131743489, x2), -1, 0, new sv1(this, b), null));
                b0.getClass();
                d41 d41Var = new d41(b0.X(), b0.c);
                d41Var.g(R.raw.transcribe, 36, 36, new String[0]);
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
                d41Var.b.setText(append);
                d41Var.b.setSingleLine(false);
                d41Var.b.setMaxLines(6);
                b0.b(d41Var, 7000).k(true);
                uy0.H.a();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x010b, code lost:
    
        if (r1.noforwards == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0117, code lost:
    
        if (dg2.t0(r1) != false) goto L82;
     */
    @Override // ve2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y0(bf2 bf2Var) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        int i;
        TLRPC.MessageFwdHeader messageFwdHeader;
        int i2;
        TLRPC.Message message2;
        int i3;
        TLRPC.Peer peer;
        pg7 pg7Var;
        int i4;
        zw1 zw1Var = this.a;
        if (zw1Var.getParentActivity() == null) {
            return;
        }
        ekc ekcVar = zw1Var.j2;
        boolean z = true;
        if (ekcVar != null && zw1Var.v4 == 0 && (bf2Var.r6 || bf2Var.s6)) {
            ekcVar.k(bf2Var.getMessageObject().b2(), true);
            return;
        }
        if (zw1Var.getMessagesController().x2()) {
            i4 = ((e) zw1Var).currentAccount;
            i5.b(i4);
            return;
        }
        ot1 ot1Var = zw1Var.d0;
        if (ot1Var != null) {
            ot1Var.V();
        }
        ug7 messageObject = bf2Var.getMessageObject();
        int i5 = zw1Var.j4;
        if (i5 == 2) {
            zw1Var.t9.z(messageObject.f1());
            zw1Var.finishFragment();
            return;
        }
        if (i5 == 3 || ((i5 == 7 && zw1Var.g4 == 2) || !((!muc.B(zw1Var.f) && !muc.D(zw1Var.f)) || (messageFwdHeader = messageObject.k.fwd_from) == null || messageFwdHeader.saved_from_peer == null))) {
            if (muc.B(zw1Var.f) && (messageReplyHeader = (message = messageObject.k).reply_to) != null && (i = messageReplyHeader.reply_to_top_id) != 0) {
                zw1Var.ta(messageReplyHeader.reply_to_peer_id.channel_id, null, i, 0L, -1, message.fwd_from.saved_from_msg_id, messageObject);
                return;
            } else if (zw1Var.j4 == 7 && zw1Var.g4 == 2) {
                zw1Var.ya(messageObject);
                return;
            } else {
                zw1Var.za(messageObject);
                return;
            }
        }
        ArrayList arrayList = (messageObject.d1() == 0 || (pg7Var = (pg7) zw1Var.S6.f(messageObject.d1())) == null) ? null : pg7Var.d;
        if (arrayList == null) {
            arrayList = ny6.r(messageObject);
        }
        if (zw1Var.getMessagesController().l5()) {
            int i6 = messageObject.K1;
            if (!messageObject.v4() && (((message2 = messageObject.k) == null || !message2.noforwards) && (i3 = messageObject.D) != 17 && i3 != 12)) {
                long B0 = ug7.B0(message2);
                TLRPC.Chat M0 = ep7.s1(i6).M0(Long.valueOf(-B0));
                if (M0 == null || !M0.noforwards) {
                    if (B0 >= 0 || !dg2.V(M0)) {
                        TLRPC.MessageFwdHeader messageFwdHeader2 = messageObject.k.fwd_from;
                        if (messageFwdHeader2 != null && (peer = messageFwdHeader2.from_id) != null && (messageFwdHeader2.flags & 4) != 0) {
                            long n = gl3.n(peer);
                            TLRPC.Chat M02 = ep7.s1(i6).M0(Long.valueOf(-n));
                            if (n < 0) {
                                if (M02 != null) {
                                }
                                if (dg2.V(M02)) {
                                }
                            }
                        }
                    }
                    boolean z2 = z;
                    zw1Var.showDialog(new dw1(this, zw1Var.getParentActivity(), zw1Var, arrayList, dg2.T(zw1Var.e), z2, zw1Var.Ka, z2, messageObject));
                    Activity parentActivity = zw1Var.getParentActivity();
                    i2 = ((e) zw1Var).classGuid;
                    cm.j3(parentActivity, i2);
                    zw1Var.fragmentView.requestLayout();
                }
            }
        }
        z = false;
        boolean z22 = z;
        zw1Var.showDialog(new dw1(this, zw1Var.getParentActivity(), zw1Var, arrayList, dg2.T(zw1Var.e), z22, zw1Var.Ka, z22, messageObject));
        Activity parentActivity2 = zw1Var.getParentActivity();
        i2 = ((e) zw1Var).classGuid;
        cm.j3(parentActivity2, i2);
        zw1Var.fragmentView.requestLayout();
    }

    @Override // ve2
    public final void Y1(bf2 bf2Var) {
        zw1 zw1Var = this.a;
        zw1Var.db.k(bf2Var, zw1Var, true);
        zw1Var.D0.O0(false);
    }

    @Override // ve2
    public final boolean Z() {
        return this.a.j4 == 0;
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        zw1 zw1Var = this.a;
        ot1 ot1Var = zw1Var.d0;
        if (ot1Var != null) {
            CharSequence fieldText = ot1Var.getFieldText();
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
            String K = dg2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                zw1Var.d0.setFieldText(spannableStringBuilder);
                cm.g3(new sv1(this, (byte) 6), 200L);
            }
        }
    }

    @Override // ve2
    public final CharacterStyle a0(bf2 bf2Var) {
        zw1 zw1Var;
        int i;
        if (bf2Var.getMessageObject() == null || (i = (zw1Var = this.a).Bc) == 0 || i != bf2Var.getMessageObject().f1() || zw1Var.Cc != 1) {
            return null;
        }
        return zw1Var.Dc;
    }

    @Override // ve2
    public final void a1(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3) {
        ug7 messageObject = bf2Var.getMessageObject();
        if (messageObject != null) {
            int a = by8.a(messageObject);
            boolean a2 = dfe.a(a, 7);
            zw1 zw1Var = this.a;
            if (a2) {
                d51.b0(zw1Var).Q(R.raw.e_hand_2, 36, by8.b(a, messageObject)).j();
                return;
            }
            if (i < 0 && !arrayList.isEmpty()) {
                zw1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                bf2Var.Y(true);
                return;
            }
            if (zw1Var.getParentActivity() != null) {
                if (zw1Var.F2 == null) {
                    int indexOfChild = zw1Var.p1.indexOfChild(zw1Var.X);
                    if (indexOfChild == -1) {
                        return;
                    }
                    pr5 D4 = zw1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    zw1Var.F2 = D4;
                    D4.y0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<af2> pollButtons = bf2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        af2 af2Var = pollButtons.get(i4);
                        float y = ((bf2Var.getY() + af2Var.b) - cm.M(4.0f)) - zw1Var.V9;
                        zw1Var.I2 = cm.M(13.3f) + af2Var.a;
                        int h = fr1.h(6.0f, af2Var.b, i3);
                        zw1Var.J2 = h;
                        if (y > 0.0f) {
                            i2 = zw1Var.I2;
                            i3 = h;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        zw1Var.D0.C0(0, (int) f, null);
                        zw1Var.H2 = bf2Var;
                        return;
                    }
                }
                zw1Var.wc(bf2Var, i, i2, i3);
            }
        }
    }

    @Override // ve2
    public final void a2(bf2 bf2Var, boolean z, boolean z2) {
        e(bf2Var, z, true, z2);
    }

    @Override // ve2
    public final boolean b() {
        a aVar;
        a aVar2;
        boolean z;
        zw1 zw1Var = this.a;
        aVar = ((e) zw1Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) zw1Var).actionBar;
        if (aVar2.B() || zw1Var.f8()) {
            return false;
        }
        z = ((e) zw1Var).inPreviewMode;
        return !z;
    }

    @Override // ve2
    public final boolean b2(int i) {
        boolean z;
        aw5 aw5Var;
        aw5 aw5Var2;
        if (i != 16 && i != R.id.acc_action_small_button && i != R.id.acc_action_msg_options) {
            return false;
        }
        zw1 zw1Var = this.a;
        z = ((e) zw1Var).inPreviewMode;
        if (!z || !zw1Var.pa) {
            return !b();
        }
        aw5Var = ((e) zw1Var).parentLayout;
        if (aw5Var != null) {
            aw5Var2 = ((e) zw1Var).parentLayout;
            ((ActionBarLayout) aw5Var2).o();
        }
        return true;
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        zw1 zw1Var = this.a;
        ot1 ot1Var = zw1Var.d0;
        if (ot1Var != null) {
            CharSequence fieldText = ot1Var.getFieldText();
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
            String p = muc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(nk4.q(muc.k(user, false), " "));
                spannableString.setSpan(new grc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            zw1Var.d0.setFieldText(spannableStringBuilder);
            cm.g3(new sv1(this, (byte) 7), 200L);
        }
    }

    @Override // ve2
    public final boolean c0() {
        boolean z;
        zw1 zw1Var = this.a;
        if (zw1Var.f8()) {
            return false;
        }
        z = ((e) zw1Var).inPreviewMode;
        return !z;
    }

    @Override // ve2
    public final boolean c2(bf2 bf2Var, ug7 ug7Var) {
        long j;
        ViewGroup viewGroup;
        int i;
        yea yeaVar;
        pr5 pr5Var;
        b22 b22Var;
        boolean z;
        long j2;
        b22 b22Var2;
        if (ug7Var.X4() || ug7Var.k4()) {
            zea zeaVar = this.a.Fa;
            if (zeaVar == null || zeaVar.g0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!ug7Var.T3()) {
                            d51.b0(this.a).w(R.drawable.tooltip_sound, on6.M0(2131743032, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.Fa = new zea(this.a.getParentActivity());
                zea zeaVar2 = this.a.Fa;
                io1 Ib = !ug7Var.T3() ? this.a.Ib(ug7Var, true) : null;
                ei2 Hb = !ug7Var.T3() ? this.a.Hb(ug7Var) : null;
                Activity activity = zeaVar2.a;
                xea xeaVar = zeaVar2.c;
                zeaVar2.c0 = Ib;
                zeaVar2.d0 = Hb;
                yea yeaVar2 = zeaVar2.R;
                if (yeaVar2 != null) {
                    xeaVar.removeView(yeaVar2);
                    zeaVar2.R = null;
                }
                zeaVar2.S = bf2Var;
                ug7 messageObject = bf2Var.getMessageObject();
                zeaVar2.Q = messageObject;
                zeaVar2.W = messageObject != null && messageObject.l4();
                bf2 bf2Var2 = zeaVar2.S;
                zeaVar2.P = bf2Var2 != null ? bf2Var2.getResourcesProvider() : null;
                if (zeaVar2.S != null) {
                    zeaVar2.Y = 0.0f;
                    zeaVar2.Z = bf2Var.h;
                    if (bf2Var.getParent() instanceof View) {
                        View view = (View) bf2Var.getParent();
                        zeaVar2.Y = view.getY() + zeaVar2.Y;
                        zeaVar2.Z = view.getY() + zeaVar2.Z;
                    }
                    int width = zeaVar2.S.getWidth();
                    int height = zeaVar2.S.getHeight();
                    if (zeaVar2.W) {
                        height = Math.min(cm.M(360.0f), Math.min(width, cm.q.y));
                    }
                    zeaVar2.O = height - zeaVar2.S.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / cm.p);
                    j = 0;
                    int i2 = height;
                    viewGroup = xeaVar;
                    yea yeaVar3 = new yea(zeaVar2, zeaVar2.getContext(), ztc.w0, zeaVar2.S.getResourcesProvider(), width, i2);
                    zeaVar2.R = yeaVar3;
                    zeaVar2.S.s0(yeaVar3);
                    zeaVar2.R.r0(zeaVar2.S);
                    zeaVar2.R.setDelegate(new pvf((byte) 26));
                    yea yeaVar4 = zeaVar2.R;
                    ug7 ug7Var2 = zeaVar2.Q;
                    pg7 currentMessagesGroup = zeaVar2.S.getCurrentMessagesGroup();
                    bf2 bf2Var3 = zeaVar2.S;
                    yeaVar4.D3(ug7Var2, currentMessagesGroup, bf2Var3.I, bf2Var3.H, false, false);
                    if (!zeaVar2.W) {
                        i60 i60Var = new i60();
                        zeaVar2.a0 = i60Var;
                        yea yeaVar5 = zeaVar2.R;
                        i60Var.i = yeaVar5;
                        yeaVar5.Xc = i60Var;
                        if (yeaVar5.getSeekBarWaveform() != null) {
                            qfa seekBarWaveform = zeaVar2.R.getSeekBarWaveform();
                            seekBarWaveform.L = zeaVar2.s;
                            bf2 bf2Var4 = seekBarWaveform.n;
                            if (bf2Var4 != null) {
                                bf2Var4.invalidate();
                            }
                        }
                    }
                    zeaVar2.L = false;
                    viewGroup.addView(zeaVar2.R, new FrameLayout.LayoutParams(zeaVar2.S.getWidth(), i2, 17));
                    i = ceil;
                } else {
                    j = 0;
                    viewGroup = xeaVar;
                    i = 360;
                }
                TextureView textureView = zeaVar2.T;
                if (textureView != null) {
                    viewGroup.removeView(textureView);
                    zeaVar2.T = null;
                }
                if (zeaVar2.W) {
                    zeaVar2.U = false;
                    TextureView textureView2 = new TextureView(activity);
                    zeaVar2.T = textureView2;
                    viewGroup.addView(textureView2, 0, zdf.c(i, i));
                }
                b0d b0dVar = MediaController.x().m0;
                if (b0dVar != null) {
                    b0dVar.f0();
                }
                b0d b0dVar2 = zeaVar2.x;
                if (b0dVar2 != null) {
                    b0dVar2.f0();
                    zeaVar2.x.l0();
                    zeaVar2.x = null;
                }
                bf2 bf2Var5 = zeaVar2.S;
                if (bf2Var5 != null && bf2Var5.getMessageObject() != null) {
                    kj4.H(zeaVar2.S.getMessageObject().K1);
                    File K = kj4.K(zeaVar2.S.getMessageObject().F0());
                    if (K != null && !K.exists()) {
                        K = new File(K.getPath() + ".enc");
                    }
                    if (K == null || !K.exists()) {
                        kj4.H(zeaVar2.S.getMessageObject().K1);
                        K = kj4.O(zeaVar2.S.getMessageObject().k, false, true);
                        if (K != null && !K.exists()) {
                            K = new File(K.getPath() + ".enc");
                        }
                    }
                    if ((K == null || !K.exists()) && zeaVar2.S.getMessageObject().k.attachPath != null) {
                        K = new File(zeaVar2.S.getMessageObject().k.attachPath);
                    }
                    if (K != null && K.exists()) {
                        zeaVar2.x = new b0d();
                        w3a h = zeaVar2.W ? w3a.h(zeaVar2.S.getMessageObject(), K) : null;
                        zeaVar2.X = h;
                        if (h != null) {
                            zeaVar2.x.A0(Collections.singletonList(h));
                        }
                        b0d b0dVar3 = zeaVar2.x;
                        b0dVar3.N = new it8(zeaVar2, (byte) 14);
                        if (zeaVar2.a0 != null) {
                            b0dVar3.O = new kf8(zeaVar2, (byte) 21);
                        }
                        if (zeaVar2.W) {
                            b0dVar3.z0(zeaVar2.T);
                        }
                        zeaVar2.x.i0(Uri.fromFile(K), "other");
                        zeaVar2.x.g0();
                        qy3 qy3Var = zeaVar2.I;
                        if (qy3Var != null) {
                            qy3Var.s = zeaVar2.x;
                            qy3Var.a();
                        }
                    }
                    zw1 zw1Var = this.a;
                    zw1Var.showDialog(zw1Var.Fa);
                    return false;
                }
                pr5 pr5Var2 = zeaVar2.y;
                if (pr5Var2 != null) {
                    viewGroup.removeView(pr5Var2);
                    zeaVar2.y = null;
                }
                ug7 ug7Var3 = zeaVar2.Q;
                boolean z2 = ug7Var3 != null && ug7Var3.T3();
                ug7 ug7Var4 = zeaVar2.Q;
                if (ug7Var4 != null && ug7.B0(ug7Var4.k) != ztc.h(zeaVar2.Q.K1).e()) {
                    pr5 pr5Var3 = new pr5(activity, 3);
                    zeaVar2.y = pr5Var3;
                    pr5Var3.r(true);
                    if (z2) {
                        long B0 = ug7.B0(zeaVar2.Q.k);
                        ug7 ug7Var5 = zeaVar2.Q;
                        String str = "";
                        if (B0 > j) {
                            TLRPC.User X1 = ep7.s1(ug7Var5.K1).X1(Long.valueOf(B0));
                            if (X1 != null) {
                                str = muc.k(X1, true);
                            }
                        } else {
                            TLRPC.Chat M0 = ep7.s1(ug7Var5.K1).M0(Long.valueOf(-B0));
                            if (M0 != null) {
                                str = M0.title;
                            }
                        }
                        zeaVar2.y.v(cm.V2(on6.a0(null, null, zeaVar2.W ? 2131743112 : 2131743033, str)));
                    } else {
                        zeaVar2.y.v(cm.V2(on6.M0(zeaVar2.W ? 2131743113 : 2131743034, null)));
                    }
                    zeaVar2.y.s(12.0f);
                    zeaVar2.y.setPadding(cm.M((z2 || zeaVar2.S.I) ? 0.0f : 6.0f), 0, 0, 0);
                    boolean z3 = zeaVar2.W;
                    pr5 pr5Var4 = zeaVar2.y;
                    if (z3) {
                        pr5Var4.q(0.5f, 0.0f);
                        pr5Var = zeaVar2.y;
                        pr5Var.O = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        pr5Var4.q(0.0f, cm.M(34.0f));
                        pr5Var = zeaVar2.y;
                        pr5Var.O = Layout.Alignment.ALIGN_NORMAL;
                    }
                    pr5Var.w(14.0f);
                    pr5 pr5Var5 = zeaVar2.y;
                    pr5Var5.h = pr5.a(pr5Var5.getText(), zeaVar2.y.getTextPaint());
                    boolean z4 = zeaVar2.W;
                    pr5 pr5Var6 = zeaVar2.y;
                    bf2 bf2Var6 = zeaVar2.S;
                    if (z4) {
                        viewGroup.addView(pr5Var6, zdf.d((int) ((bf2Var6.getWidth() / cm.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((zeaVar2.S.getHeight() + zeaVar2.O) / cm.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        viewGroup.addView(pr5Var6, zdf.d((int) ((bf2Var6.getWidth() / cm.p) * 0.6f), 150.0f, 17, ((((zeaVar2.S.getWidth() * (-0.39999998f)) / 2.0f) + zeaVar2.S.getBoundsLeft()) / cm.p) + 1.0f, ((-75.0f) - ((zeaVar2.S.getHeight() / cm.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    zeaVar2.y.x();
                }
                TextView textView = zeaVar2.H;
                if (textView != null) {
                    viewGroup.removeView(textView);
                    zeaVar2.H = null;
                }
                TextView textView2 = new TextView(activity);
                zeaVar2.H = textView2;
                textView2.setTextColor(-1);
                zeaVar2.H.setTypeface(cm.o());
                boolean o = j6c.I.o();
                TextView textView3 = zeaVar2.H;
                if (o) {
                    textView3.setBackground(j6c.g0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(j6c.g0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                zeaVar2.H.setPadding(cm.M(12.0f), cm.M(6.0f), cm.M(12.0f), cm.M(6.0f));
                nkf.a(zeaVar2.H);
                zeaVar2.H.setText(on6.M0(z2 ? 2131743038 : 2131743035, null));
                zeaVar2.H.setOnClickListener(new vea(zeaVar2, (byte) 1));
                viewGroup.addView(zeaVar2.H, zdf.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (yeaVar = zeaVar2.R) != null && yeaVar.getMessageObject() != null && zeaVar2.R.getMessageObject().k != null) {
                    zeaVar2.R.getMessageObject().k.media_unread = false;
                    zeaVar2.R.invalidate();
                }
                zw1 zw1Var2 = this.a;
                zw1Var2.showDialog(zw1Var2.Fa);
                return false;
            }
        } else {
            if (ug7.W4(ug7Var.k) || ug7Var.l4()) {
                if (bf2Var.I2()) {
                    float voiceHeaderTop = bf2Var.getVoiceHeaderTop() + bf2Var.getY();
                    zw1 zw1Var3 = this.a;
                    if (voiceHeaderTop >= zw1Var3.V9) {
                        zw1Var3.da = ug7Var.f1();
                        this.a.ea = SystemClock.elapsedRealtime() + 1000;
                    }
                }
                boolean Q = MediaController.x().Q(ug7Var);
                if (!Q) {
                    this.a.da = 0;
                }
                MediaController.x().q0(Q ? this.a.p6(ug7Var, false) : null, false);
                if (Q && (b22Var = this.a.f4) != null) {
                    b22Var.a(ug7Var, "open_media", qh4.f(ug7Var), null, true);
                }
                return Q;
            }
            if (ug7Var.N3()) {
                MediaController x = MediaController.x();
                ArrayList G = this.a.G0.G();
                zw1 zw1Var4 = this.a;
                long j3 = zw1Var4.g7;
                boolean z5 = !zw1Var4.G0.R;
                if (zw1Var4.A4) {
                    long c = zw1Var4.c();
                    z = z5;
                    j2 = c;
                } else {
                    z = z5;
                    j2 = 0;
                }
                boolean m0 = x.m0(G, ug7Var, j3, z, null, j2);
                if (m0 && (b22Var2 = this.a.f4) != null) {
                    b22Var2.a(ug7Var, "open_media", qh4.f(ug7Var), null, true);
                }
                return m0;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(bf2 bf2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        f6c f6cVar;
        TLRPC.User currentUser = bf2Var.getCurrentUser();
        zw1 zw1Var = this.a;
        zw1Var.getUserConfig().f();
        if (!cm.F1(zw1Var.getParentActivity()) || (chat = zw1Var.e) == null || currentUser == null || dg2.V(chat)) {
            return;
        }
        boolean z4 = true;
        byte b = 0;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                z = false;
                b = 1;
            } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                z = channelParticipant.promoted_by == zw1Var.getUserConfig().e();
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
                    b = 1;
                } else if (channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) {
                    z2 = channelParticipant2.promoted_by == zw1Var.getUserConfig().e();
                } else {
                    z2 = false;
                    z4 = false;
                }
                str2 = channelParticipant2.rank;
                z3 = z2;
                boolean z5 = z4;
                boolean z6 = b;
                Activity parentActivity = zw1Var.getParentActivity();
                i = ((e) zw1Var).currentAccount;
                long j = -zw1Var.e.id;
                f6cVar = ((e) zw1Var).resourceProvider;
                a2c.b(parentActivity, i, j, currentUser, str2, z5, z6, z3, f6cVar);
            }
            if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                if (dg2.T(zw1Var.e)) {
                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                    zw1Var.getMessagesController();
                    tL_channels_getParticipant.channel = ep7.i1(zw1Var.e);
                    tL_channels_getParticipant.participant = zw1Var.getMessagesController().j1(currentUser.id);
                    zw1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new tc(b), new ai2((Object) this, (Object) bf2Var, (byte) 6));
                    return;
                }
                return;
            }
            if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                z = false;
                b = 1;
            } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                z = ((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == zw1Var.getUserConfig().e();
            } else {
                z = false;
                z4 = false;
            }
            str = ((TLRPC.ChatParticipant) tLObject).rank;
        }
        z3 = z;
        str2 = str;
        boolean z52 = z4;
        boolean z62 = b;
        Activity parentActivity2 = zw1Var.getParentActivity();
        i = ((e) zw1Var).currentAccount;
        long j2 = -zw1Var.e.id;
        f6cVar = ((e) zw1Var).resourceProvider;
        a2c.b(parentActivity2, i, j2, currentUser, str2, z52, z62, z3, f6cVar);
    }

    @Override // ve2
    public final void d0(ug7 ug7Var) {
        if (ug7.Q4(ug7Var.k)) {
            this.a.Ib(ug7Var, true);
        }
    }

    @Override // ve2
    public final void d2() {
        zw1 zw1Var = this.a;
        if (!zw1Var.getUserConfig().p()) {
            d51.b0(zw1Var).Q(R.raw.star_premium_2, 36, cm.Q2(on6.H(',', "UnlockSimilarChannelsPremium", zw1Var.getMessagesController().q4.b2.f()), -1, 0, new sv1(this, (byte) 4), null)).j();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", zw1Var.o6);
        bundle.putInt("start_from", 10);
        zw1Var.presentFragment(new uy6(bundle, zw1Var.s1.getSharedMediaPreloader()));
    }

    public final void e(bf2 bf2Var, boolean z, boolean z2, boolean z3) {
        ug7 primaryMessageObject;
        int i;
        int i2;
        at1 at1Var;
        if (bf2Var == null || (primaryMessageObject = bf2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        zw1 zw1Var = this.a;
        xs1 xs1Var = zw1Var.D0;
        if (xs1Var != null && (at1Var = zw1Var.F0) != null && at1Var.y < 0) {
            for (int childCount = xs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = zw1Var.D0.getChildAt(childCount);
                zw1Var.D0.getClass();
                i = RecyclerView.U(childAt);
                if (i >= 0 && bie.d(childAt)) {
                    i2 = zw1Var.n7(childAt);
                    break;
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && bf2Var.getCurrentMessagesGroup() == null) {
            at1 at1Var2 = zw1Var.F0;
            if (z3) {
                zw1Var.D0.getClass();
                at1Var2.h1(RecyclerView.U(bf2Var), bf2Var.getTop() - ((int) zw1Var.V9), false);
            } else {
                at1Var2.g1(i, i2);
            }
        }
        zw1Var.f1 = z2;
        zw1Var.hd(primaryMessageObject, false);
        zw1Var.f1 = false;
    }

    @Override // ve2
    public final void e0(String str) {
        zw1 zw1Var = this.a;
        st1 st1Var = zw1Var.g1;
        if (st1Var == null || st1Var.getVisibility() != 0) {
            rt1 rt1Var = zw1Var.W;
            if ((rt1Var == null || rt1Var.getVisibility() != 0) && zw1Var.d0 != null && str != null && str.length() > 0) {
                zw1Var.d0.setFieldText("@" + str + " ");
                zw1Var.d0.q1();
            }
        }
    }

    @Override // ve2
    public final l4c e2() {
        return this.a.A9;
    }

    public final boolean f() {
        zw1 zw1Var = this.a;
        if (muc.D(zw1Var.f)) {
            return true;
        }
        TLRPC.Chat chat = zw1Var.e;
        if (chat != null) {
            return !dg2.T(chat) || zw1Var.e.megagroup;
        }
        return false;
    }

    @Override // ve2
    public final void f0(bf2 bf2Var, int i) {
        boolean z = bf2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        zw1 zw1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) bf2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (zw1Var.o6 != j) {
                zw1Var.presentFragment(zw1.ka(j));
            } else {
                zw1Var.s1.e(false, false);
            }
        }
        if (bf2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            zw1Var.presentFragment(ProfileActivity.i3(((TLRPC.TL_messageMediaGiveawayResults) bf2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override // ve2
    public final void f1(bf2 bf2Var, float f, float f2) {
        ih9 ih9Var;
        jh9 jh9Var = this.a.Da;
        if (jh9Var == null || (ih9Var = (ih9) jh9Var.a.get(jh9.b(bf2Var))) == null) {
            return;
        }
        fh9[] fh9VarArr = ih9Var.x;
        RectF rectF = ih9Var.r;
        if (ih9Var.Q) {
            float f3 = (f - rectF.left) + ih9Var.Y;
            float f4 = (f2 - rectF.top) + ih9Var.Z;
            int b = (((float) (-cm.M(37.0f))) >= f4 || f4 >= rectF.height()) ? -1 : dff.b((int) Math.floor((f3 - (cm.M(9.0f) - (cm.M(11.0f) / 2.0f))) / cm.M(53.0f)), 0, fh9VarArr.length - 1);
            if (ih9Var.V != b) {
                ih9Var.a.performHapticFeedback(3, 1);
                ih9Var.V = b;
                int i = 0;
                while (i < fh9VarArr.length) {
                    fh9 fh9Var = fh9VarArr[i];
                    boolean z = b == i;
                    if (fh9Var.p != z) {
                        ValueAnimator valueAnimator = fh9Var.n;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        fh9Var.p = z;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(fh9Var.o, z ? 1.0f : 0.0f);
                        fh9Var.n = ofFloat;
                        ofFloat.setDuration(180L);
                        fh9Var.n.addUpdateListener(fh9Var);
                        fh9Var.n.setInterpolator(hh9.a);
                        fh9Var.n.start();
                    }
                    fh9 fh9Var2 = fh9VarArr[i];
                    boolean z2 = b == i || b == -1;
                    if (fh9Var2.m != z2) {
                        ValueAnimator valueAnimator2 = fh9Var2.k;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        fh9Var2.m = z2;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(fh9Var2.l, z2 ? 1.0f : 0.0f);
                        fh9Var2.k = ofFloat2;
                        ofFloat2.setDuration(180L);
                        fh9Var2.k.addUpdateListener(fh9Var2);
                        fh9Var2.k.setInterpolator(hh9.a);
                        fh9Var2.k.start();
                    }
                    i++;
                }
            }
        }
    }

    @Override // ve2
    public final void f2(bf2 bf2Var) {
        this.a.Pa(bf2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(bf2 bf2Var, TLRPC.Chat chat, int i, boolean z) {
        int i2;
        fs1 fs1Var;
        fs1 fs1Var2;
        th4 th4Var;
        zw1 zw1Var = this.a;
        TLRPC.Chat chat2 = zw1Var.e;
        if (chat2 != null) {
            long j = chat.id;
            long j2 = chat2.id;
            if (j == j2) {
                ss1 ss1Var = zw1Var.s1;
                if (ss1Var != null && i == 0) {
                    ss1Var.e(false, false);
                    return;
                } else {
                    if (bf2Var.getMessageObject() != null) {
                        zw1Var.l(i, bf2Var.getMessageObject().f1(), true, 0, false, 0);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            if (j == j2 && !zw1Var.n8()) {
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
        b22 b22Var = zw1Var.f4;
        if (b22Var != null) {
            ug7 messageObject = bf2Var.getMessageObject();
            TLRPC.MessageFwdHeader messageFwdHeader = (messageObject == null || messageObject.f1() <= 0) ? null : messageObject.k.fwd_from;
            if (messageFwdHeader != null) {
                TLRPC.Peer peer = messageFwdHeader.from_id;
                if ((peer instanceof TLRPC.TL_peerChannel) && peer.channel_id == chat.id) {
                    int currentAccount = b22Var.r.getCurrentAccount();
                    String str = b22Var.y;
                    long B0 = ug7.B0(messageObject.k);
                    int f1 = messageObject.f1();
                    long j3 = chat.id;
                    int i3 = messageFwdHeader.channel_post;
                    int g = qh4.g(currentAccount);
                    long nextLong = Utilities.b.nextLong();
                    if (str.equals("saved")) {
                        th4Var = null;
                    } else {
                        th4Var = new th4(-j3, 0L, i3, "open_channel", null, str, null, g, nextLong);
                        th4Var.k = B0;
                        th4Var.l = f1;
                    }
                    if (th4Var != null) {
                        bb4 bb4Var = qh4.g;
                        ce ceVar = new ce(currentAccount, (Object) th4Var, (byte) 25);
                        bb4Var.b = bundle;
                        bb4Var.c = ceVar;
                    }
                }
            }
        }
        if (z) {
            k21 k21Var = zw1Var.Fc;
            if (k21Var != null) {
                k21Var.a(true);
                zw1Var.Fc = null;
            }
            if (bf2Var != null && bf2Var.getMessageObject() != null) {
                fs1Var2 = new fs1(zw1Var, bf2Var.getMessageObject().f1(), bf2Var, (byte) 0);
                zw1Var.Fc = fs1Var2;
                if (zw1Var.getMessagesController().C(bundle, zw1Var, bf2Var.getMessageObject(), fs1Var2)) {
                    return;
                }
                zw1 zw1Var2 = new zw1(bundle);
                if (fs1Var2 == null || i2 == 0) {
                    zw1Var.presentFragment(zw1Var2);
                    return;
                }
                fs1 fs1Var3 = fs1Var2;
                cm.g3(new tj7((Object) this, (Object) fs1Var3, (Object) chat, i2, (Object) zw1Var2, (byte) 9), 5000L);
                fs1Var3.d();
                return;
            }
            fs1Var = null;
            zw1Var.Fc = null;
        } else {
            fs1Var = null;
        }
        fs1Var2 = fs1Var;
        if (zw1Var.getMessagesController().C(bundle, zw1Var, bf2Var.getMessageObject(), fs1Var2)) {
        }
    }

    @Override // ve2
    public final void g1(bf2 bf2Var) {
        lw8 lw8Var = this.a.Rd;
        if (lw8Var == null || lw8Var.n != bf2Var) {
            return;
        }
        lw8Var.x.getClass();
    }

    public final void h(bf2 bf2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, bf2Var.getMessageObject(), null)) {
                eVar.presentFragment(new zw1(bundle));
            }
        }
    }

    @Override // ve2
    public final void h0(bf2 bf2Var) {
        ug7 messageObject = bf2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader == null || TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            return;
        }
        String N0 = on6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
        if (TextUtils.isEmpty(N0)) {
            N0 = on6.M0(2131746200, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
        ug7.d(spannableStringBuilder, false);
        pg7 currentMessagesGroup = bf2Var.getCurrentMessagesGroup();
        zw1 zw1Var = this.a;
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.e;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if ((((mg7) arrayList.get(i)).l & 1) != 0) {
                    ug7 ug7Var = (ug7) currentMessagesGroup.d.get(i);
                    if (ug7Var != messageObject) {
                        int childCount = zw1Var.D0.getChildCount();
                        for (int i2 = 0; i2 < childCount; i2++) {
                            View childAt = zw1Var.D0.getChildAt(i2);
                            if (childAt instanceof bf2) {
                                bf2 bf2Var2 = (bf2) childAt;
                                if (ug7Var.T(bf2Var2.getMessageObject())) {
                                    bf2Var = bf2Var2;
                                }
                            }
                        }
                        messageObject = ug7Var;
                    }
                } else {
                    i++;
                }
            }
        }
        zw1Var.rc(messageObject, spannableStringBuilder, 1);
        bf2Var.Q3(1, false, true);
    }

    @Override // ve2
    public final boolean h1() {
        zw1 zw1Var = this.a;
        return zw1Var.p1.getMeasuredWidth() > zw1Var.p1.getMeasuredHeight();
    }

    @Override // ve2
    public final boolean i() {
        return false;
    }

    @Override // ve2
    public final boolean i1(ug7 ug7Var) {
        iv1 iv1Var;
        zw1 zw1Var = this.a;
        if (zw1Var.Mb != 0 && ug7Var.f1() == zw1Var.Mb && ug7.B0(ug7Var.k) == zw1Var.o6 && zw1Var.j4 == 0) {
            return true;
        }
        return (ug7.B0(ug7Var.k) == 1271266957 || ((iv1Var = zw1Var.G0) != null && iv1Var.R)) && zw1Var.j4 != 7;
    }

    public final void j(TLRPC.Chat chat) {
        if (chat != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    @Override // ve2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j0(bf2 bf2Var, boolean z) {
        ug7 messageObject;
        pg7 currentMessagesGroup = bf2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (ug7) arrayList.get(0);
                if (messageObject != null) {
                    zw1 zw1Var = this.a;
                    boolean z2 = !zw1Var.ud && messageObject.f1() == zw1Var.td;
                    if (!z) {
                        return z2;
                    }
                    if (z2 && System.currentTimeMillis() - zw1Var.vd > 1000) {
                        return true;
                    }
                }
                return false;
            }
        }
        messageObject = bf2Var.getMessageObject();
        if (messageObject != null) {
        }
        return false;
    }

    @Override // ve2
    public final boolean j1(bf2 bf2Var, int i) {
        zw1 zw1Var = this.a;
        return zw1Var.Bc != 0 && bf2Var.getMessageObject() != null && zw1Var.Bc == bf2Var.getMessageObject().f1() && zw1Var.Cc == i;
    }

    @Override // ve2
    public final void k() {
        org.telegram.messenger.a.t();
        boolean z = g31.a;
        org.telegram.messenger.a.q();
        l21.u(this.a.getParentActivity(), g31.g);
    }

    @Override // ve2
    public final void k0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        zw1 zw1Var = this.a;
        if (zw1Var.e8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) nzb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) nzb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
        if (zw1Var.getParentActivity() != null) {
            if (zw1Var.g1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                if (tL_inlineButtonTypeCopy == null) {
                    if (tL_inlineButtonTypeUrl != null) {
                        zw1Var.sa(null, tL_inlineButtonTypeUrl.url, true, bf2Var, bf2Var.getMessageObject());
                        try {
                            bf2Var.performHapticFeedback(0, 1);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                String str = tL_inlineButtonTypeCopy.copy_text;
                jz0 jz0Var = new jz0(1, (f6c) zw1Var.Ka, (Context) zw1Var.getParentActivity(), false);
                jz0Var.D();
                jz0Var.R = str;
                jz0Var.S = false;
                jz0Var.T = true;
                CharSequence[] charSequenceArr = {on6.M0(2131751726, null)};
                ji jiVar = new ji((Object) zw1Var, (Object) str, (byte) 3);
                jz0Var.O = charSequenceArr;
                jz0Var.N = jiVar;
                zw1Var.showDialog(jz0Var);
            }
        }
    }

    @Override // ve2
    public final void k1(bf2 bf2Var, boolean z) {
        e(bf2Var, z, false, false);
    }

    public final void l(TLRPC.User user, boolean z) {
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
                zw1 zw1Var = this.a;
                TLRPC.User user2 = zw1Var.f;
                if (user2 != null && user2.id == j && zw1Var.j4 == 0 && zw1Var.s1 != null) {
                    i3 = ((e) zw1Var).currentAccount;
                    if (nt0.m0(i3, user.id) != null) {
                        zw1Var.s1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) zw1Var).currentAccount;
                    nt0 m0 = nt0.m0(i, user.id);
                    if (m0 != null) {
                        zw1Var.presentFragment(m0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = zw1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.Q3(i4);
                Activity parentActivity = zw1Var.getParentActivity();
                i2 = ((e) zw1Var).classGuid;
                cm.j3(parentActivity, i2);
                zw1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override // ve2
    public final void l0(bf2 bf2Var, int i, int i2) {
        ug7 messageObject;
        TLRPC.TL_factCheck S0;
        String str;
        zw1 zw1Var = this.a;
        pr5 pr5Var = zw1Var.S1;
        if (pr5Var != null) {
            pr5Var.f(true);
        }
        if (zw1Var.getParentActivity() == null || (messageObject = bf2Var.getMessageObject()) == null || (S0 = messageObject.S0()) == null || S0.country == null) {
            return;
        }
        try {
            str = new Locale("", S0.country).getDisplayCountry(on6.D0().y);
        } catch (Exception e) {
            pj4.g(e, true);
            str = S0.country;
        }
        pr5 pr5Var2 = new pr5(zw1Var.getParentActivity(), 3);
        pr5Var2.r(true);
        pr5Var2.O = Layout.Alignment.ALIGN_NORMAL;
        pr5Var2.d = -1L;
        pr5Var2.a0 = true;
        pr5Var2.e = true;
        pr5Var2.s(12.0f);
        zw1Var.S1 = pr5Var2;
        pr5Var2.u0 = new bl1(this, pr5Var2, (byte) 22);
        pr5Var2.v(cm.V2(on6.a0(null, null, 2131750807, str)));
        zw1Var.S1.l(zw1Var.O, null);
        zw1Var.p1.addView(zw1Var.S1, zdf.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
        zw1Var.p1.post(new cs1((Object) this, (Object) bf2Var, i2, i, (byte) 2));
    }

    @Override // ve2
    public final void l1(rg7 rg7Var) {
        StaticLayout staticLayout = rg7Var.e;
        if (staticLayout == null || staticLayout.getText() == null) {
            return;
        }
        String charSequence = rg7Var.e.getText().toString();
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new xn2(rg7Var.O, charSequence, false), 0, spannableString.length(), 33);
        cm.g(spannableString);
        d51.b0(this.a).i(on6.M0(2131751981, null)).j();
    }

    @Override // ve2
    public final void m(bf2 bf2Var) {
        zw1 zw1Var = this.a;
        zw1Var.getNotificationCenter().k(v18.q3, Long.valueOf(zw1Var.o6), bf2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ve2
    public final boolean m0(bf2 bf2Var, TLRPC.Chat chat) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        sd0 sd0Var;
        int i6;
        int i7;
        st1 st1Var;
        rt1 rt1Var;
        if (!f()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(dg2.K(chat, false));
        zw1 zw1Var = this.a;
        byte b = 1;
        int i8 = (isEmpty || zw1Var.e == null || ((st1Var = zw1Var.g1) != null && st1Var.getVisibility() == 0) || ((rt1Var = zw1Var.W) != null && rt1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat2 = zw1Var.e;
        int i9 = (chat2 == null || !(zw1Var.v4 == 0 || zw1Var.A4) || (dg2.T(chat2) && !zw1Var.e.megagroup)) ? 0 : 1;
        TLRPC.Chat chat3 = zw1Var.e;
        int i10 = (chat3 == null || chat3.id != chat.id || zw1Var.n8()) ? 1 : 0;
        yd0[] yd0VarArr = new yd0[i10 + 1 + i8 + i9];
        yd0VarArr[0] = yd0.d;
        if (i10 != 0) {
            yd0VarArr[1] = chat.broadcast ? yd0.e : yd0.f;
            i = 2;
        } else {
            i = 1;
        }
        if (i8 != 0) {
            yd0VarArr[i] = yd0.n;
            i++;
        }
        if (i9 != 0) {
            yd0VarArr[i] = yd0.r;
        }
        TLRPC.ChatFull N0 = zw1Var.getMessagesController().N0(chat.id);
        if (N0 != null) {
            sd0Var = sd0.a(chat, N0, yd0VarArr);
            i4 = i8;
            i5 = i9;
            i3 = i10;
            str = null;
        } else {
            i2 = ((e) zw1Var).classGuid;
            qy5 m = qy5.m(ztc.w0, 0, chat);
            qy5 m2 = qy5.m(ztc.w0, 1, chat);
            String str2 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            i3 = i10;
            i4 = i8;
            i5 = i9;
            str = null;
            sd0Var = new sd0(m, m2, null, str2, null, null, chatPhoto != null ? chatPhoto.strippedBitmap : null, chat, yd0VarArr, new rd0(i2, v18.V, chat));
        }
        if (pp4.h(sd0Var)) {
            pp4.p().G((ViewGroup) zw1Var.fragmentView, zw1Var.Ka, sd0Var, new df((Object) this, (Object) chat, (Object) bf2Var, (byte) 16));
            return true;
        }
        y56 K = y56.K(zw1Var, bf2Var);
        K.b(R.drawable.msg_openprofile, on6.M0(2131747392, str), new vv1(this, chat, b), false);
        if (chat.broadcast) {
            i6 = R.drawable.msg_channel;
            i7 = 2131747417;
        } else {
            i6 = R.drawable.msg_discussion;
            i7 = 2131747405;
        }
        K.l(i6, on6.M0(i7, str), new hq1(this, bf2Var, chat, (byte) 5), i3);
        K.l(R.drawable.msg_mention, on6.M0(2131748291, str), new vv1(this, chat, (byte) 2), i4);
        K.l(R.drawable.msg_search, on6.M0(2131753744, str), new vv1(this, chat, (byte) 3), i5);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -cm.M(48.0f));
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
    @Override // ve2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o0(bf2 bf2Var, float f, float f2, boolean z) {
        b22 b22Var;
        int i;
        ug7 ug7Var;
        boolean z2;
        ug7 ug7Var2;
        long j;
        long j2;
        long j3;
        File file;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        int i2;
        ug7 messageObject = bf2Var.getMessageObject();
        int i3 = messageObject.D;
        TLRPC.Message message2 = messageObject.k;
        int i4 = 2;
        if (i3 == 23) {
            TLRPC.MessageMedia messageMedia2 = message2.media;
            TL_stories.StoryItem storyItem = messageMedia2.storyItem;
            if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                return;
            }
            storyItem.dialogId = gl3.n(messageMedia2.peer);
            storyItem.messageId = messageObject.f1();
            storyItem.messageType = 2;
            mob.b(storyItem, this.a.f);
            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), messageObject.k.media.storyItem, dob.a(this.a.D0));
            return;
        }
        byte b = 1;
        if (ug7.Q4(message2)) {
            i2 = ((e) this.a).currentAccount;
            if (bw3.q(i2).b(messageObject.k) == 1) {
                messageObject.P = true;
            }
        } else {
            messageObject.P = true;
        }
        if (messageObject.r4()) {
            this.a.e6(bf2Var, false, false, f, f2, true, false, false);
            return;
        }
        if (messageObject.s4()) {
            return;
        }
        byte b2 = 0;
        if (z && (message = messageObject.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && !TextUtils.isEmpty(webPage.url)) {
            String str = messageObject.k.media.webpage.url;
            cm.K0(str, false);
            if (this.a.xa(str, bf2Var, null, messageObject.f1(), 2)) {
                return;
            }
            k21 k21Var = this.a.Fc;
            if (k21Var != null) {
                k21Var.a(true);
            }
            this.a.Fc = bf2Var.getMessageObject() != null ? new cw1(this, bf2Var, b2) : null;
            l21.t(this.a.getParentActivity(), Uri.parse(str), true, false, false, this.a.Fc, null, false, true, false, false);
            return;
        }
        if (messageObject.Y2()) {
            tv1 tv1Var = new tv1(this, messageObject, b2);
            TLRPC.MessageMedia o1 = ug7.o1(messageObject.k);
            TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) (TLRPC.TL_messageMediaDice.class.isInstance(o1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaDice.class.cast(o1) : null);
            if (tL_messageMediaDice == null || !TextUtils.equals("🎲", tL_messageMediaDice.emoticon)) {
                tv1Var.run();
                return;
            }
            ep7 messagesController = this.a.getMessagesController();
            sd sdVar = new sd(this, messageObject, tv1Var, (byte) 12);
            TLRPC.EmojiGameInfo emojiGameInfo = messagesController.t5;
            if (emojiGameInfo != null) {
                sdVar.a(Boolean.valueOf(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo));
                return;
            }
            ArrayList arrayList = messagesController.s5;
            if (arrayList != null) {
                arrayList.add(sdVar);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            messagesController.s5 = arrayList2;
            arrayList2.add(sdVar);
            messagesController.getConnectionsManager().sendRequestTyped(new TLRPC.TL_messages_getEmojiGameInfo(), new tc(b2), new kk7(messagesController, (byte) 5));
            return;
        }
        if ((messageObject.L2() && (!messageObject.K2() || (this.a.db.e.containsKey(q14.p(ug7.U(messageObject.F0()))) && this.a.f != null))) || messageObject.a4()) {
            this.a.mb(bf2Var);
            zw1 zw1Var = this.a;
            zw1Var.db.k(bf2Var, zw1Var, true);
            this.a.D0.O0(false);
            return;
        }
        byte b3 = 6;
        if (messageObject.t5()) {
            io1 Ib = this.a.Ib(messageObject, false);
            ei2 Hb = this.a.Hb(messageObject);
            bf2Var.invalidate();
            final SecretMediaViewer d = SecretMediaViewer.d();
            final Activity parentActivity = this.a.getParentActivity();
            int i5 = ztc.w0;
            d.a = i5;
            ImageReceiver imageReceiver = d.h;
            imageReceiver.d = i5;
            if (d.b != parentActivity) {
                d.b = parentActivity;
                d.i1 = new tba(parentActivity, null);
                la6 la6Var = new la6((byte) 20, parentActivity, d);
                d.d = la6Var;
                la6Var.setBackgroundDrawable(d.n0);
                d.d.setFocusable(true);
                d.d.setFocusableInTouchMode(true);
                d.d.setClipChildren(false);
                d.d.setClipToPadding(false);
                d.e = new gfa(d, parentActivity);
                View view = new View(parentActivity);
                d.f = view;
                view.setBackgroundColor(2130706432);
                d.e.addView(d.f, zdf.e(-1, -2, 80));
                d.e.setFocusable(false);
                d.d.addView(d.e);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d.e.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.gravity = 51;
                d.e.setLayoutParams(layoutParams);
                d.e.setFitsSystemWindows(true);
                d.e.setOnApplyWindowInsetsListener(new ay0(d, (byte) 2));
                d.e.setSystemUiVisibility(1792);
                GestureDetector gestureDetector = new GestureDetector(d.e.getContext(), d);
                d.N0 = gestureDetector;
                gestureDetector.setOnDoubleTapListener(d);
                o30 o30Var = new o30(b3, parentActivity, d);
                d.J = o30Var;
                o30Var.setTitleColor(-1);
                d.J.setSubtitleColor(-1);
                d.J.setBackgroundColor(2130706432);
                d.J.setOccupyStatusBar(true);
                d.J.I(1090519039, false);
                d.J.J(-1, false);
                d.J.setBackButtonImage(R.drawable.ic_ab_back);
                d.J.setTitleRightMargin(cm.M(70.0f));
                d.e.addView(d.J, zdf.c(-2.0f, -1));
                d.J.setActionBarMenuOnItemClick(new h39(d, (byte) 13));
                pr5 pr5Var = new pr5(parentActivity, 1);
                d.r = pr5Var;
                pr5Var.p(1.0f, -26.0f);
                d.r.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
                d.e.addView(d.r, zdf.d(-1, 80.0f, 53, 0.0f, 48.0f, 0.0f, 0.0f));
                sea seaVar = new sea(d, parentActivity);
                d.n = seaVar;
                d.e.addView(seaVar, zdf.d(v18.D1, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
                pf9 pf9Var = new pf9((Object) d, (byte) 8);
                d.W = new tea(d, parentActivity);
                View view2 = new View(parentActivity);
                d.V = view2;
                view2.setBackgroundColor(2130706432);
                d.W.addView(d.V, zdf.e(-1, -1, v18.D1));
                t3b t3bVar = new t3b(d.e.getContext());
                d.U = t3bVar;
                t3bVar.setTextColor(-1);
                d.U.setGravity(53);
                d.U.setTextSize(14);
                d.U.setImportantForAccessibility(2);
                d.W.addView(d.U, zdf.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
                l69 l69Var = new l69((byte) 4, parentActivity, d);
                d.T = l69Var;
                k0d k0dVar = new k0d(l69Var);
                d.S = k0dVar;
                k0dVar.z = cm.M(2.0f);
                k0d k0dVar2 = d.S;
                k0dVar2.k = 872415231;
                k0dVar2.l = 872415231;
                k0dVar2.m = -1;
                k0dVar2.n = -1;
                k0dVar2.A = 1509949439;
                k0dVar2.j = pf9Var;
                d.W.addView(d.T);
                d.e.addView(d.W, zdf.e(-1, 48, 80));
                tq8 tq8Var = new tq8(null, new y93(), (byte) 1);
                d.a0 = tq8Var;
                tq8Var.j0 = true;
                tq8Var.h0 = false;
                hs8 hs8Var = new hs8(d.e.getContext());
                d.b0 = hs8Var;
                hs8Var.setFactory(new ViewSwitcher.ViewFactory() { // from class: oea
                    @Override // android.widget.ViewSwitcher.ViewFactory
                    public final View makeView() {
                        SecretMediaViewer secretMediaViewer = SecretMediaViewer.this;
                        return new gs8(parentActivity, secretMediaViewer.c0, secretMediaViewer.a0, new or0(secretMediaViewer, (byte) 3), new nea());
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
                imageView.setBackground(j6c.H(cm.M(64.0f), 1711276032));
                zu8 zu8Var = new zu8(28);
                d.Y = zu8Var;
                zu8Var.setCallback(d.X);
                d.X.setImageDrawable(d.Y);
                d.X.setScaleType(ImageView.ScaleType.CENTER);
                d.X.setScaleX(0.6f);
                d.X.setScaleY(0.6f);
                d.X.setAlpha(0.0f);
                d.X.setPivotX(cm.M(32.0f));
                d.X.setPivotY(cm.M(32.0f));
                d.e.addView(d.X, zdf.e(64, 64, 17));
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
                d.c = layoutParams2;
                layoutParams2.height = -1;
                layoutParams2.format = -3;
                layoutParams2.width = -1;
                layoutParams2.gravity = 48;
                layoutParams2.type = 99;
                layoutParams2.flags = -2147409656;
                cm.i2();
                imageReceiver.o0(d.e);
                imageReceiver.Y0 = true;
                v4c m = d.a0.m(d.d.getContext());
                cm.E2(m);
                d.e.addView(m);
                d.a0.Q(d.e);
                d.a0.i0 = true;
            }
            SecretMediaViewer.d().h(messageObject, this.a.mb, Ib, Hb);
            return;
        }
        if (ug7.M2(messageObject.F0()) && ug7.j1(messageObject.F0()) != null) {
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(ug7.j1(messageObject.F0()));
            zw1 zw1Var2 = this.a;
            h44 h44Var = new h44(zw1Var2, zw1Var2.getParentActivity(), this.a.Ka, arrayList3);
            boolean b8 = this.a.b8();
            h44Var.j0 = b8;
            h44Var.h = b8;
            this.a.showDialog(h44Var);
            return;
        }
        if (ug7.k1(messageObject.k) != null) {
            lmb lmbVar = new lmb(this.a.getParentActivity(), this.a, ug7.k1(messageObject.k), null, (this.a.g1.getVisibility() == 0 || !((chat = this.a.e) == null || dg2.t(chat))) ? null : this.a.d0, this.a.Ka);
            boolean b82 = this.a.b8();
            lmbVar.j0 = b82;
            lmbVar.h = b82;
            this.a.showDialog(lmbVar);
            return;
        }
        if (ug7.Q4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.f5()) || ug7.y3(messageObject.k))) {
            if (messageObject.v4()) {
                if (ug7.y3(messageObject.k) || ug7.W3(messageObject.k)) {
                    this.a.ca(messageObject, true, false);
                    if (messageObject.T0 != null) {
                        k21 k21Var2 = this.a.Fc;
                        if (k21Var2 != null) {
                            k21Var2.a(true);
                        }
                        this.a.Fc = bf2Var.getMessageObject() != null ? new cw1(this, bf2Var, b) : null;
                        Activity parentActivity2 = this.a.getParentActivity();
                        Uri parse = Uri.parse(messageObject.T0);
                        zw1 zw1Var3 = this.a;
                        l21.t(parentActivity2, parse, true, false, false, zw1Var3.Fc, null, false, zw1Var3.getMessagesController().q4.K2.f, false, false);
                        return;
                    }
                    return;
                }
                if (ug7.Q4(messageObject.k)) {
                    this.a.ca(messageObject, true, false);
                }
            }
            if (messageObject.M0() > 0.0d && messageObject.k2() > 0 && !messageObject.n3) {
                messageObject.c0 = (float) (messageObject.k2() / messageObject.M0());
            }
            if (!this.a.Aa(bf2Var, messageObject) || (b22Var = this.a.f4) == null) {
                return;
            }
            b22Var.a(messageObject, "open_media", qh4.f(messageObject), null, false);
            return;
        }
        int i6 = messageObject.D;
        if (i6 == 3) {
            this.a.Ib(messageObject, true);
            try {
                String str2 = messageObject.k.attachPath;
                File file2 = (str2 == null || str2.length() == 0) ? null : new File(messageObject.k.attachPath);
                if (file2 == null || !file2.exists()) {
                    kj4 fileLoader = this.a.getFileLoader();
                    TLRPC.Message message3 = messageObject.k;
                    fileLoader.getClass();
                    file2 = kj4.O(message3, false, true);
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
                pj4.g(e, true);
                this.a.L4(messageObject);
                return;
            }
        }
        if (i6 == 4) {
            if (cm.K1(this.a)) {
                boolean H3 = messageObject.H3();
                zw1 zw1Var4 = this.a;
                if (!H3) {
                    vo6 vo6Var = new vo6(zw1Var4.h != null ? 0 : 3);
                    vo6Var.P0 = this.a;
                    vo6Var.O0(messageObject);
                    this.a.presentFragment(vo6Var);
                    return;
                }
                TLRPC.Chat chat2 = zw1Var4.e;
                if (chat2 != null && !dg2.n(chat2) && !this.a.e.megagroup) {
                    i4 = 6;
                }
                vo6 vo6Var2 = new vo6(i4);
                vo6Var2.P0 = this.a;
                vo6Var2.O0(messageObject);
                this.a.presentFragment(vo6Var2);
                return;
            }
            return;
        }
        if (i6 != 9 && i6 != 0) {
            return;
        }
        if (messageObject.J0().toLowerCase().endsWith("attheme")) {
            String str3 = messageObject.k.attachPath;
            if (str3 != null && str3.length() != 0) {
                file = new File(messageObject.k.attachPath);
            }
            file = null;
            if (file == null) {
                kj4 fileLoader2 = this.a.getFileLoader();
                TLRPC.Message message4 = messageObject.k;
                fileLoader2.getClass();
                File O = kj4.O(message4, false, true);
                if (O.exists()) {
                    file = O;
                }
            }
            i6c r = j6c.r(file, messageObject.J0(), null, true);
            zw1 zw1Var5 = this.a;
            if (r != null) {
                zw1Var5.presentFragment(new f9c(r));
                return;
            }
            zw1Var5.Q4 = -1;
        }
        if (messageObject.x()) {
            PhotoViewer q0 = PhotoViewer.q0();
            zw1 zw1Var6 = this.a;
            q0.T1(null, zw1Var6, zw1Var6.Ka);
            PhotoViewer q02 = PhotoViewer.q0();
            zw1 zw1Var7 = this.a;
            if (messageObject.D != 0) {
                j = zw1Var7.o6;
                j2 = zw1Var7.g7;
                j3 = zw1Var7.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            ug7Var = messageObject;
            q02.l1(ug7Var, zw1Var7, j, j2, j3, this.a.mb);
            z2 = true;
        } else {
            ug7Var = messageObject;
            z2 = false;
        }
        Pattern pattern = rx6.a;
        String R0 = ug7Var.R0();
        if (!"md".equalsIgnoreCase(R0) && !"mkd".equalsIgnoreCase(R0) && !"mdwn".equalsIgnoreCase(R0) && !"mkdn".equalsIgnoreCase(R0) && !"mdown".equalsIgnoreCase(R0) && !"markdown".equalsIgnoreCase(R0)) {
            String u1 = ug7Var.u1();
            if (u1 != null) {
                String lowerCase = u1.toLowerCase();
                if (!lowerCase.startsWith("text/markdown")) {
                    if (!lowerCase.startsWith("text/x-markdown")) {
                    }
                }
            }
            if (!rx6.g(ug7Var)) {
                ug7Var2 = ug7Var;
                if (z2) {
                    try {
                        cm.u2(ug7Var2, this.a.getParentActivity(), this.a.Ka, false);
                        return;
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                        this.a.L4(ug7Var2);
                        return;
                    }
                }
                return;
            }
        }
        ug7Var2 = ug7Var;
        zw1 zw1Var8 = this.a;
        if (zw1Var8.getParentActivity() != null) {
            ee eeVar = new ee(3, zw1Var8.Ka, zw1Var8.getParentActivity());
            eeVar.setCanceledOnTouchOutside(false);
            boolean[] zArr = {false};
            eeVar.setOnCancelListener(new dq1(zArr, (byte) 0));
            eeVar.r(150L);
            new Thread(new eq1((Object) zw1Var8, (Object) ug7Var2, (Object) eeVar, (Object) zArr, (byte) 0)).start();
        }
        z2 = true;
        if (z2) {
        }
    }

    @Override // ve2
    public final void p(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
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
        f6c f6cVar;
        f6c f6cVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        ug7 messageObject = bf2Var.getMessageObject();
        TLRPC.MessageMedia n1 = ug7.n1(messageObject);
        if (messageMedia == null || messageObject == null || !(n1 instanceof TLRPC.TL_messageMediaPoll)) {
            return;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
        TLRPC.WebPage webPage = messageMedia.webpage;
        if (webPage != null) {
            s1(bf2Var, webPage, webPage.url, messageMedia.safe);
            return;
        }
        TLRPC.GeoPoint geoPoint = messageMedia.geo;
        zw1 zw1Var = this.a;
        if (geoPoint != null) {
            if (cm.K1(zw1Var)) {
                gw1 gw1Var = new gw1(3);
                f6cVar2 = ((e) zw1Var).resourceProvider;
                gw1Var.setResourceProvider(f6cVar2);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = zw1Var.getMessagesController().y1(zw1Var.a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                tL_messageMediaGeo.geo = messageMedia.geo;
                String str = messageMedia.address;
                if (str == null) {
                    str = (pollAnswer == null || (tL_textWithEntities = pollAnswer.text) == null) ? "" : tL_textWithEntities.text;
                }
                tL_messageMediaGeo.address = str;
                tL_message.media = tL_messageMediaGeo;
                gw1Var.Y0 = false;
                gw1Var.O0(new ug7(ztc.w0, tL_message, false, false));
                zw1Var.presentFragment(gw1Var);
                return;
            }
            return;
        }
        if (ug7.S2(messageMedia.document)) {
            n03.e().m(zw1Var.getParentActivity());
            n03.e().l(new hw1(this, tL_messageMediaPoll, pollAnswer, bf2Var));
            n03 e = n03.e();
            TLRPC.Document document4 = messageMedia.document;
            int i9 = ug7.M2(document4) ? 2 : 0;
            ug7 messageObject2 = bf2Var.getMessageObject();
            f6cVar = ((e) zw1Var).resourceProvider;
            e.j(document4, null, "", null, null, i9, false, messageObject2, f6cVar, v18.d3);
            return;
        }
        if (ug7.O3(messageMedia.document)) {
            ug7 ug7Var = MediaController.x().y0;
            if (MediaController.x().H(messageObject) && ug7Var != null) {
                if (ug7Var.m0 == (i == -3)) {
                    if (MediaController.x().G()) {
                        MediaController.x().Q(ug7Var);
                        return;
                    } else {
                        MediaController.x().P(ug7Var, true);
                        return;
                    }
                }
            }
            TLRPC.Message message = messageObject.k;
            TLRPC.TL_message U5 = zw1.U5(message);
            U5.media = messageMedia;
            U5.attachPath = ww8.c(i, message);
            ArrayList arrayList = new ArrayList();
            i8 = ((e) zw1Var).currentAccount;
            ug7 ug7Var2 = new ug7(i8, U5, false, true);
            ug7Var2.m0 = i == -3;
            arrayList.add(ug7Var2);
            if (MediaController.x().H(messageObject)) {
                MediaController.x().l(false, true, false, false);
            }
            MediaController.x().m0(arrayList, ug7Var2, 0L, true, null, 0L);
            return;
        }
        TLRPC.Document document5 = messageMedia.document;
        if (document5 != null && !ug7.P4(document5)) {
            i6 = ((e) zw1Var).currentAccount;
            TLRPC.Document document6 = messageMedia.document;
            ok4 ok4Var = new ok4(i6, messageObject, document6, ww8.c(i, messageObject.k));
            if (ok4Var.g) {
                kj4.H(i6).g(document6);
                ok4Var.a();
                bf2Var.X();
                return;
            }
            if (!ok4Var.f) {
                kj4.H(i6).Z(document6, messageObject, 2, 0);
                ok4Var.a();
                bf2Var.X();
                return;
            }
            TLRPC.Message message2 = messageObject.k;
            TLRPC.TL_message U52 = zw1.U5(message2);
            U52.media = messageMedia;
            U52.attachPath = ww8.c(i, message2);
            i7 = ((e) zw1Var).currentAccount;
            iw1 iw1Var = new iw1(i7, U52, false, true);
            if (!ug7.y(messageMedia.document)) {
                try {
                    cm.u2(iw1Var, zw1Var.getParentActivity(), zw1Var.Ka, false);
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    zw1Var.L4(iw1Var);
                    return;
                }
            }
            PhotoViewer.q0().T1(null, zw1Var, zw1Var.Ka);
            PhotoViewer q0 = PhotoViewer.q0();
            if (iw1Var.D != 0) {
                j = zw1Var.o6;
                j2 = zw1Var.g7;
                j3 = zw1Var.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            q0.l1(iw1Var, zw1Var, j, j2, j3, zw1Var.mb);
            return;
        }
        TLRPC.Message message3 = messageObject.k;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
        if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || ug7.P4(document3))) {
            i2 = messageMedia3 == messageMedia ? arrayList3.size() : -1;
            TLRPC.TL_message U53 = zw1.U5(message3);
            U53.media = messageMedia3;
            U53.attachPath = ww8.c(-2, message3);
            i5 = ((e) zw1Var).currentAccount;
            arrayList3.add(new zv1(i5, U53, false, true));
            arrayList2.add(-2);
        } else {
            i2 = -1;
        }
        if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || ug7.P4(document2))) {
            if (messageMedia2 == messageMedia) {
                i2 = arrayList3.size();
            }
            TLRPC.TL_message U54 = zw1.U5(message3);
            U54.media = messageMedia2;
            U54.attachPath = ww8.c(-3, message3);
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            U54.message = pollResults2.solution;
            U54.entities = pollResults2.solution_entities;
            i4 = ((e) zw1Var).currentAccount;
            arrayList3.add(new aw1(i4, U54, false, true));
            arrayList2.add(-3);
        }
        vbc.b(tL_messageMediaPoll.poll, zw1Var.getUserConfig().e());
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
        if (arrayList4 == null) {
            arrayList4 = poll.answers;
        }
        int i10 = i2;
        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
            TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
            TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
            if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || ug7.P4(document))) {
                if (pollAnswer2.unshuffled_index == i) {
                    i10 = arrayList3.size();
                }
                TLRPC.TL_message U55 = zw1.U5(message3);
                U55.media = messageMedia4;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                U55.message = tL_textWithEntities2.text;
                U55.entities = tL_textWithEntities2.entities;
                U55.attachPath = ww8.c(pollAnswer2.unshuffled_index, message3);
                i3 = ((e) zw1Var).currentAccount;
                arrayList3.add(new bw1(i3, U55, false, true));
                arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
            }
        }
        if (i10 <= -1 || arrayList3.isEmpty()) {
            return;
        }
        messageObject.s0 = arrayList2;
        PhotoViewer.q0().T1(null, zw1Var, zw1Var.Ka);
        PhotoViewer.q0().n1(arrayList3, i10, zw1Var.a(), 0L, 0L, zw1Var.nb);
    }

    @Override // ve2
    public final void p0() {
        bf2 bf2Var;
        ug7 messageObject;
        gn l;
        zw1 zw1Var = this.a;
        if (zw1Var.D3 || hwa.v0 || zw1Var.D0 == null || zw1Var.getParentActivity() == null || zw1Var.fragmentView == null) {
            return;
        }
        pr5 pr5Var = zw1Var.L2;
        if (pr5Var == null) {
            int indexOfChild = zw1Var.p1.indexOfChild(zw1Var.X);
            if (indexOfChild == -1) {
                return;
            }
            pr5 D4 = zw1Var.D4(250.0f, 3, indexOfChild + 1, false);
            zw1Var.L2 = D4;
            D4.d = 10000L;
            D4.n(zw1Var.getParentActivity().getResources().getDrawable(R.drawable.tooltip_sound).mutate());
            zw1Var.L2.v(on6.M0(2131753748, null));
        } else if (pr5Var.c0) {
            return;
        }
        int childCount = zw1Var.D0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = zw1Var.D0.getChildAt(i);
            if ((childAt instanceof bf2) && (messageObject = (bf2Var = (bf2) childAt).getMessageObject()) != null && ug7.Q4(messageObject.k) && (l = bf2Var.getPhotoImage().l()) != null && l.o() >= 3000 && !zw1Var.L2.c0) {
                ImageReceiver photoImage = bf2Var.getPhotoImage();
                float A7 = zw1Var.A7(bf2Var, photoImage.P0);
                float f = photoImage.R0;
                View view = (View) bf2Var.getParent();
                float A72 = zw1Var.A7(bf2Var, -bf2Var.getTop());
                if (A7 <= cm.M(80.0f)) {
                    continue;
                } else if ((A7 + f) - A72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                    zw1Var.mc = bf2Var;
                    pr5 pr5Var2 = zw1Var.L2;
                    pr5Var2.u0 = new jp1(zw1Var, (byte) 10);
                    pr5Var2.y(zw1Var.z7(bf2Var, bf2Var.getNoSoundIconCenterX()), A7, true);
                    hwa.C(true);
                    return;
                }
            }
        }
    }

    @Override // ve2
    public final void p1(bf2 bf2Var, int i) {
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
        ug7 messageObject = bf2Var.getMessageObject();
        File file = null;
        byte b = 1;
        if (i == 19) {
            k21 k21Var = this.a.Fc;
            if (k21Var != null) {
                k21Var.a(true);
            }
            this.a.Fc = bf2Var.getMessageObject() != null ? new cw1(this, bf2Var, (byte) 2) : null;
            zw1 zw1Var = this.a;
            final k21 k21Var2 = zw1Var.Fc;
            final Activity parentActivity = zw1Var.getParentActivity();
            final f6c resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            k21Var2.d();
            k21Var2.b = new to0(atomicBoolean, (byte) 0);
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
            final String b2 = xo0.b(messageObject);
            TLRPC.Chat M0 = ep7.s1(ztc.w0).M0(Long.valueOf(-messageObject.a1()));
            final boolean z = M0 != null && dg2.V(M0);
            final long j = messageObject.k.date * 1000;
            np0.e(messageObject, new yvc(atomicBoolean, k21Var2, z, b2, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) { // from class: uo0
                public final /* synthetic */ AtomicBoolean a;
                public final /* synthetic */ k21 b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ String d;
                public final /* synthetic */ TLRPC.TL_messageMediaGiveaway e;
                public final /* synthetic */ Activity f;
                public final /* synthetic */ f6c g;

                {
                    this.e = tL_messageMediaGiveaway2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override // yvc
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
                    f6c f6cVar = this.g;
                    if (z2) {
                        xo0.d(z3, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, f6cVar);
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        xo0.e(z3, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, f6cVar);
                    }
                }
            }, new no0(atomicBoolean, k21Var2, (byte) 0));
            return;
        }
        if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z2 = g31.a;
            org.telegram.messenger.a.q();
            l21.u(this.a.getParentActivity(), g31.g);
            return;
        }
        if (i == 84) {
            this.a.Oa(bf2Var);
            return;
        }
        if (i == 80) {
            zw1 zw1Var2 = this.a;
            qn qnVar = jy8.K1;
            if (zw1Var2.getParentActivity() != null) {
                zw1Var2.showDialog(new jy8(zw1Var2.getContext(), zw1Var2.getCurrentAccount(), messageObject, zw1Var2.getResourceProvider()));
                return;
            }
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 == null || (webPage = messageMedia4.webpage) == null || webPage.cached_page == null) {
                return;
            }
            b22 b22Var = this.a.f4;
            if (b22Var != null) {
                String str = webPage.url;
                yh4 yh4Var = b22Var.n;
                long uptimeMillis = SystemClock.uptimeMillis();
                if (str == null || !str.equals(yh4Var.a) || uptimeMillis - yh4Var.b >= 1000) {
                    yh4Var.a = str;
                    yh4Var.b = uptimeMillis;
                    b22Var.a(messageObject, "open_iv", null, null, false);
                }
            }
            LaunchActivity launchActivity = LaunchActivity.L1;
            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.L1.O().k(messageObject) == null) {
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
                user2 = ep7.s1(i5).X1(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            zw1 zw1Var3 = this.a;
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
                zw1Var3.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File i1 = cm.i1();
                    i1.mkdirs();
                    file = new File(i1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                zw1Var3.showDialog(new an8(zw1Var3, null, user2, null, file, om8.i(str2, false), str4, str5, zw1Var3.Ka));
                return;
            } catch (Exception e) {
                pj4.g(e, true);
                return;
            }
        }
        if (i == 30) {
            this.a.presentFragment(new zw1(ny6.i(messageObject.k.media.user_id, "user_id")));
            return;
        }
        if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = ep7.s1(i4).X1(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.Z1)) {
                    f = messageObject.Z1.toString();
                } else if (TextUtils.isEmpty(user.phone)) {
                    String str6 = ug7.o1(messageObject.k).phone_number;
                    f = !TextUtils.isEmpty(str6) ? om8.g().f(str6) : on6.M0(2131747438, null);
                } else {
                    f = cyb.i(new StringBuilder("+"), user.phone, om8.g());
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", f);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new yx2(bundle2));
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
            k21 k21Var3 = this.a.Fc;
            if (k21Var3 != null) {
                k21Var3.a(true);
            }
            this.a.Fc = bf2Var.getMessageObject() != null ? new cw1(this, bf2Var, (byte) 3) : null;
            if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                String group = matcher.group(1);
                i2 = ((e) this.a).currentAccount;
                if (l47.d0(i2).q0(group) == null) {
                    this.a.Fc.d();
                    TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_inputStickerSetShortName.short_name = group;
                    tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                    i3 = ((e) this.a).currentAccount;
                    this.a.Fc.b = new ce((Object) this, ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getStickerSet, new wa1(b, this, z3)), (byte) 22);
                    return;
                }
            }
            l21.t(this.a.getParentActivity(), Uri.parse(webPage2.url), true, true, false, this.a.Fc, null, false, true, false, false);
            return;
        }
        if (messageObject.v4()) {
            this.a.ca(messageObject, false, false);
            if (messageObject.T0 != null) {
                k21 k21Var4 = this.a.Fc;
                if (k21Var4 != null) {
                    k21Var4.a(true);
                }
                this.a.Fc = bf2Var.getMessageObject() != null ? new cw1(this, bf2Var, (byte) 4) : null;
                Activity parentActivity2 = this.a.getParentActivity();
                Uri parse = Uri.parse(messageObject.T0);
                zw1 zw1Var4 = this.a;
                l21.t(parentActivity2, parse, true, false, false, zw1Var4.Fc, null, false, zw1Var4.getMessagesController().q4.K2.f, false, false);
                return;
            }
            return;
        }
        TLRPC.WebPage Z1 = messageObject.Z1();
        if (Z1 == null && (message = messageObject.k) != null && (messageMedia2 = message.media) != null) {
            Z1 = messageMedia2.webpage;
        }
        TLRPC.WebPage webPage3 = Z1;
        if (webPage3 != null) {
            if (webPage3.attributes != null) {
                for (int i6 = 0; i6 < webPage3.attributes.size(); i6++) {
                    if ((webPage3.attributes.get(i6) instanceof TLRPC.TL_webPageAttributeStory) && (storyItem = (tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) webPage3.attributes.get(i6)).storyItem) != null) {
                        storyItem.dialogId = gl3.n(tL_webPageAttributeStory.peer);
                        tL_webPageAttributeStory.storyItem.messageId = messageObject.f1();
                        tL_webPageAttributeStory.storyItem.messageType = 1;
                        this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, dob.a(this.a.D0));
                        return;
                    }
                }
            }
            if (this.a.xa(webPage3.url, bf2Var, null, messageObject.f1(), 2)) {
                return;
            }
            k21 k21Var5 = this.a.Fc;
            if (k21Var5 != null) {
                k21Var5.a(true);
            }
            this.a.Fc = bf2Var.getMessageObject() != null ? new cw1(this, bf2Var, b3) : null;
            l21.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.Fc, null, false, true, false, false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x068e, code lost:
    
        if (r8.paid_reactions_available == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0694, code lost:
    
        if (r6.isEmpty() != false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x06ce, code lost:
    
        if (r5.f != null) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x06d6, code lost:
    
        if (dg2.p0(r5.e) == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x06dc, code lost:
    
        if (r6.isEmpty() != false) goto L183;
     */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0870  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x09ab A[LOOP:3: B:262:0x09a9->B:263:0x09ab, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0a17  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0a2f  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0abb  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x094e  */
    @Override // ve2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q0(bf2 bf2Var, TLRPC.PollAnswer pollAnswer) {
        xx8 xx8Var;
        TLRPC.PollAnswer pollAnswer2;
        xx8 xx8Var2;
        zw1 zw1Var;
        ux8 ux8Var;
        ug7 ug7Var;
        ViewGroup viewGroup;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        ug7 ug7Var2;
        zw1 zw1Var2;
        y56 y56Var;
        xx8 xx8Var3;
        ArrayList arrayList2;
        int size;
        int i;
        ViewGroup viewGroup2;
        xx8 xx8Var4;
        boolean z3;
        TLRPC.User user;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        boolean z4;
        byte[] bArr;
        ux8 ux8Var2;
        TLRPC.PollAnswerVoters pollAnswerVoters;
        boolean z5;
        xx8 xx8Var5;
        ArrayList arrayList3;
        byte[] bArr2;
        TLRPC.PollAnswer pollAnswer3;
        String str;
        String str2;
        boolean z6;
        ArrayList<TLRPC.PollAnswerVoters> arrayList4;
        ux8 ux8Var3;
        zw1 zw1Var3 = this.a;
        if (zw1Var3.getParentActivity() != null && zw1Var3.getParentActivity() != null) {
            pr5 pr5Var = zw1Var3.P1;
            if (pr5Var != null && pr5Var.c0) {
                pr5Var.f(true);
            }
            xu1 xu1Var = zw1Var3.T1;
            if (xu1Var != null && xu1Var.c0) {
                xu1Var.f(true);
            }
            ug7 primaryMessageObject = bf2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia n1 = ug7.n1(primaryMessageObject);
            if (primaryMessageObject != null && (n1 instanceof TLRPC.TL_messageMediaPoll)) {
                zw1Var3.y5 = primaryMessageObject;
                zw1Var3.z5 = null;
                xx8 xx8Var6 = new xx8(zw1Var3.getParentActivity(), zw1Var3.getResourceProvider());
                byte[] bArr3 = pollAnswer.option;
                xx8Var6.P = bf2Var;
                xx8Var6.T = bArr3;
                ug7 messageObject = bf2Var.getMessageObject();
                xx8Var6.L = messageObject;
                xx8Var6.M = messageObject != null && messageObject.T3();
                bf2 bf2Var2 = xx8Var6.P;
                ux8 ux8Var4 = xx8Var6.d;
                if (bf2Var2 != null) {
                    xx8Var6.Q = zw1Var3.V9 - cm.M(4.0f);
                    xx8Var6.R = bf2Var.h;
                    if (bf2Var.getParent() instanceof View) {
                        View view = (View) bf2Var.getParent();
                        xx8Var6.Q = view.getY() + xx8Var6.Q;
                        xx8Var6.R = view.getY() + xx8Var6.R;
                    }
                    int width = xx8Var6.P.getWidth();
                    int height = xx8Var6.P.getHeight();
                    xx8Var6.P.getHeight();
                    vx8 vx8Var = new vx8(xx8Var6, xx8Var6.getContext(), ztc.w0, xx8Var6.P.getResourcesProvider(), bArr3, width, height);
                    xx8Var = xx8Var6;
                    xx8Var.N = vx8Var;
                    xx8Var.P.q0(vx8Var);
                    xx8Var.N.r0(xx8Var.P);
                    xx8Var.N.setDelegate(new ipf((byte) 24));
                    vx8 vx8Var2 = xx8Var.N;
                    ug7 ug7Var3 = xx8Var.L;
                    pg7 currentMessagesGroup = xx8Var.P.getCurrentMessagesGroup();
                    bf2 bf2Var3 = xx8Var.P;
                    vx8Var2.D3(ug7Var3, currentMessagesGroup, bf2Var3.I, bf2Var3.H, bf2Var3.J, false);
                    vx8 vx8Var3 = xx8Var.N;
                    vx8Var3.k6 = bArr3;
                    ux8Var4.addView(vx8Var3, new FrameLayout.LayoutParams(xx8Var.P.getWidth(), height, 51));
                    wx8 wx8Var = new wx8(xx8Var.getContext(), ztc.w0, xx8Var.P.getResourcesProvider(), width, height, (byte) 0);
                    xx8Var.O = wx8Var;
                    xx8Var.P.s0(wx8Var);
                    xx8Var.P.q0(xx8Var.O);
                    xx8Var.O.r0(xx8Var.P);
                    xx8Var.O.setDelegate(new ewe());
                    wx8 wx8Var2 = xx8Var.O;
                    ug7 ug7Var4 = xx8Var.L;
                    pg7 currentMessagesGroup2 = xx8Var.P.getCurrentMessagesGroup();
                    bf2 bf2Var4 = xx8Var.P;
                    wx8Var2.D3(ug7Var4, currentMessagesGroup2, bf2Var4.I, bf2Var4.H, bf2Var4.J, false);
                    ux8Var4.addView(xx8Var.O, new FrameLayout.LayoutParams(xx8Var.P.getWidth(), height, 51));
                } else {
                    xx8Var = xx8Var6;
                }
                jt1 jt1Var = xx8Var.f;
                jt1Var.bringToFront();
                ux8 ux8Var5 = xx8Var.e;
                ux8Var5.bringToFront();
                xx8Var.n.bringToFront();
                jt1Var.w(false);
                Activity activity = xx8Var.a;
                View view2 = new View(activity);
                f6c f6cVar = xx8Var.b;
                y56 J = y56.J(ux8Var4, f6cVar, view2, true);
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) ug7.n1(xx8Var.L);
                xx8Var.Z = ug7.b5(tL_messageMediaPoll);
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
                jn0 jn0Var = xx8Var.K;
                if (pollAnswer2 != null) {
                    TLRPC.Poll poll = tL_messageMediaPoll.poll;
                    boolean z7 = (poll.closed || poll.revoting_disabled) ? false : true;
                    boolean z8 = poll.multiple_choice;
                    ArrayList arrayList5 = new ArrayList();
                    TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                    if (pollResults == null || (arrayList4 = pollResults.results) == null) {
                        z4 = z8;
                        bArr = bArr3;
                        ux8Var2 = ux8Var4;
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
                                ux8Var3 = ux8Var4;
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
                                ux8Var3 = ux8Var4;
                            }
                            arrayList4 = arrayList6;
                            i3 = i4;
                            bArr3 = bArr4;
                            ux8Var4 = ux8Var3;
                        }
                        bArr = bArr3;
                        ux8Var2 = ux8Var4;
                        pollAnswerVoters = pollAnswerVoters2;
                    }
                    if (pollAnswerVoters == null || pollAnswerVoters.voters <= 0 || !ug7.A(tL_messageMediaPoll)) {
                        xx8Var5 = xx8Var;
                        arrayList3 = arrayList5;
                        ug7Var = primaryMessageObject;
                        bArr2 = bArr;
                        ux8Var = ux8Var2;
                    } else {
                        ql9 ql9Var = new ql9(zw1Var3.getCurrentAccount(), f6cVar, activity);
                        y56 M = J.M();
                        M.W(j6c.p1(0.06f, j6c.u0(j6c.y8, f6cVar)));
                        zm0 k = pfe.k(f6cVar);
                        View view3 = M.I;
                        arrayList3 = arrayList5;
                        byte b = 0;
                        if (view3 != null) {
                            hn0 c = jn0Var.c(view3, null, false);
                            c.q(k);
                            view3.setBackground(c);
                        }
                        M.b(R.drawable.ic_ab_back, on6.M0(2131753742, null), new aq1(J, b), false);
                        M.k();
                        xx8Var5 = xx8Var;
                        ug7Var = primaryMessageObject;
                        byte[] bArr5 = bArr;
                        ux8Var = ux8Var2;
                        View a = ql9Var.a(zw1Var3, ug7.B0(xx8Var.L.k), xx8Var.L.f1(), bArr5, pollAnswerVoters.voters, new cd5(xx8Var, zw1Var3, (byte) 22));
                        zw1Var3 = zw1Var3;
                        bArr2 = bArr5;
                        M.q(a);
                        ql9Var.setMinimumHeight(cm.M(48.0f));
                        ql9Var.setText(on6.G(pollAnswerVoters.voters, "PollVotesCount", new Object[0]));
                        ql9Var.a.d(pollAnswerVoters.recent_voters, false);
                        ql9Var.setLayoutParams(zdf.o(-1, 48));
                        int i8 = j6c.C5;
                        w2a V = j6c.V(j6c.v0(null, i8, false), 12, 0);
                        i7c M2 = m7c.M(i8);
                        ql9Var.setBackground(V);
                        m7c.j(ql9Var, V, null, M2, null);
                        ql9Var.setOnClickListener(new k36(J, M, (byte) 27));
                        J.q(ql9Var);
                        J.k();
                    }
                    if (!z7) {
                        zw1Var = zw1Var3;
                        pollAnswer3 = pollAnswer2;
                        xx8Var2 = xx8Var5;
                        str = null;
                    } else if (z5) {
                        str = null;
                        CharSequence M0 = on6.M0(2131743346, null);
                        TLRPC.PollAnswer pollAnswer6 = pollAnswer2;
                        xx8Var2 = xx8Var5;
                        Runnable rx8Var = new rx8(xx8Var2, z4, zw1Var3, arrayList3, pollAnswer6);
                        zw1Var = zw1Var3;
                        pollAnswer3 = pollAnswer6;
                        J.b(R.drawable.msg_unvote, M0, rx8Var, false);
                    } else {
                        zw1Var = zw1Var3;
                        pollAnswer3 = pollAnswer2;
                        xx8Var2 = xx8Var5;
                        str = null;
                        if (by8.a(xx8Var2.L) == 0) {
                            J.b(R.drawable.msg_select, on6.M0(2131746762, null), new rx8(xx8Var2, z4, pollAnswer3, zw1Var, arrayList3), false);
                        }
                    }
                    if (zw1Var.T4()) {
                        J.b(R.drawable.menu_reply, on6.M0(2131746776, str), new yf8((Object) xx8Var2, (Object) zw1Var, (Object) pollAnswer3, (byte) 15), false);
                    }
                    if (ug7.B0(xx8Var2.L.k) >= 0 || pollAnswer3.option == null) {
                        viewGroup = ux8Var5;
                        str2 = null;
                        z6 = false;
                    } else {
                        ep7 s1 = ep7.s1(xx8Var2.L.K1);
                        viewGroup = ux8Var5;
                        String q = gl3.q(s1.b2(ug7.B0(xx8Var2.L.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(s1.S2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-ug7.B0(xx8Var2.L.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(xx8Var2.L.f1());
                        sb.append("?option=");
                        sb.append(new String(Base64.encode(pollAnswer3.option, 9)));
                        String sb2 = sb.toString();
                        str2 = null;
                        z6 = false;
                        J.b(R.drawable.msg_link, on6.M0(2131751721, null), new ik8(xx8Var2, sb2, (byte) 17), false);
                    }
                    J.b(R.drawable.msg_copy, on6.M0(2131751726, str2), new ik8(xx8Var2, pollAnswer3, (byte) 18), z6);
                    TLRPC.Peer peer = pollAnswer3.added_by;
                    if (peer != null) {
                        long n = gl3.n(peer);
                        long e = ztc.h(xx8Var2.L.K1).e();
                        zw1 zw1Var4 = zw1Var;
                        long currentTime = ConnectionsManager.getInstance(xx8Var2.L.K1).getCurrentTime();
                        long g = ep7.s1(xx8Var2.L.K1).q4.Y.g(TimeUnit.SECONDS) + pollAnswer3.date;
                        if (!ug7.q3(xx8Var2.L.k)) {
                            TLRPC.Poll poll2 = tL_messageMediaPoll.poll;
                            if (!poll2.closed && (poll2.creator || (n == e && currentTime < g))) {
                                J.b(R.drawable.msg_delete, on6.M0(2131751557, null), new ik8(xx8Var2, bArr2, (byte) 19), true);
                            }
                        }
                        J.k();
                        TLObject b2 = ep7.s1(xx8Var2.L.K1).b2(n);
                        SpannableStringBuilder U2 = cm.U2(on6.V(null, null, 2131746787, gl3.t(b2), on6.x(pollAnswer3.date, true)));
                        zw1Var = zw1Var4;
                        xn6 xn6Var = new xn6((Object) xx8Var2, n, (Object) zw1Var, (byte) 25);
                        Context context = J.e;
                        FrameLayout frameLayout = new FrameLayout(context);
                        int i9 = j6c.c6;
                        f6c f6cVar2 = J.d;
                        w2a V2 = j6c.V(j6c.u0(i9, f6cVar2), 0, 12);
                        i7c M3 = m7c.M(i9);
                        frameLayout.setBackground(V2);
                        m7c.j(frameLayout, V2, null, M3, f6cVar2);
                        xf0 xf0Var = new xf0(context);
                        xf0Var.setRoundRadius(cm.M(17.0f));
                        ld0 ld0Var = new ld0((f6c) null);
                        ld0Var.k(b2);
                        xf0Var.g(b2, ld0Var);
                        frameLayout.addView(xf0Var, zdf.d(34, 34.0f, 51, 13.0f, 11.0f, 0.0f, 11.0f));
                        TextView textView = new TextView(context);
                        m7c.X(textView, j6c.d5, f6cVar2);
                        textView.setTextSize(1, 14.0f);
                        textView.setText(U2);
                        textView.setMaxWidth(cm.M(150.0f));
                        textView.setLineSpacing(cm.M(3.0f), 1.0f);
                        frameLayout.addView(textView, zdf.d(-2, -2.0f, 55, 59.0f, 8.0f, 16.0f, 0.0f));
                        frameLayout.setOnClickListener(new k36(J, xn6Var, (byte) 2));
                        J.r(frameLayout, zdf.o(-1, -2));
                    }
                } else {
                    xx8Var2 = xx8Var;
                    zw1Var = zw1Var3;
                    ux8Var = ux8Var4;
                    ug7Var = primaryMessageObject;
                    viewGroup = ux8Var5;
                }
                J.W(j6c.p1(0.06f, j6c.u0(j6c.y8, f6cVar)));
                J.T(jn0Var, pfe.k(f6cVar), false);
                J.b0();
                ViewGroup viewGroup3 = J.H;
                xx8Var2.V = viewGroup3;
                viewGroup3.setPivotX(0.0f);
                xx8Var2.V.setPivotY(0.0f);
                viewGroup.addView(xx8Var2.V, zdf.e(-2, -2, 51));
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                zw1Var.O6(ug7Var, arrayList9, arrayList10, arrayList11);
                kn1 kn1Var = new kn1(zw1Var, (byte) 11);
                ug7 ug7Var5 = xx8Var2.L;
                ArrayList arrayList12 = zw1Var.getMediaDataController().n;
                boolean z9 = (zw1Var.B() || zw1Var.a8() || zw1Var.f != null || !ug7Var5.A2() || (dg2.T(zw1Var.e) && !zw1Var.e.megagroup) || dg2.p0(zw1Var.e) || arrayList12.isEmpty() || !ug7Var5.k.reactions.can_see_list || ug7Var5.p4()) ? false : true;
                if (ug7Var5.p3()) {
                    arrayList = arrayList10;
                    TLRPC.ChatFull N0 = zw1Var.getMessagesController().N0(-ug7Var5.a1());
                    if (N0 != null) {
                        if (!zw1Var.B()) {
                            if (zw1Var.j4 != 5) {
                                if (!zw1Var.a8()) {
                                    if (ug7Var5.h4()) {
                                        if (N0.available_reactions instanceof TLRPC.TL_chatReactionsNone) {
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
                    if (!ug7Var5.p4() && zw1Var.j4 != 5 && !zw1Var.B() && !zw1Var.a8() && ug7Var5.h4()) {
                        if ((r8 = zw1Var.v8) != null) {
                        }
                    }
                    z = false;
                }
                boolean z10 = z;
                boolean z11 = (z9 || zw1Var.a8() || zw1Var.e == null || !ug7Var5.T3() || !ug7Var5.u4() || ug7Var5.d3() || ug7Var5.s4() || ug7Var5.r4() || ug7Var5.k.media_unread || ug7Var5.K4() || ConnectionsManager.getInstance(zw1Var.getCurrentAccount()).getCurrentTime() - ug7Var5.k.date >= zw1Var.getMessagesController().q4.Y0.f() || (!dg2.n0(zw1Var.e) && dg2.T(zw1Var.e)) || (chatFull = zw1Var.v8) == null || chatFull.participants_count > zw1Var.getMessagesController().q4.X0.f() || (ug7Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || zw1Var.j4 == 3 || !ug7Var5.z() || dg2.p0(zw1Var.e)) ? false : true;
                if (zw1Var.e != null && !ug7Var5.S3() && dg2.p0(zw1Var.e) && dg2.A(zw1Var.getCurrentAccount(), zw1Var.e, 24)) {
                    long j = zw1Var.e.linked_monoforum_id;
                    ug7Var5.a1();
                }
                if (!z9 && zw1Var.e == null && zw1Var.h == null && (user = zw1Var.f) != null && !muc.D(user) && !muc.B(zw1Var.f) && !muc.u(zw1Var.f)) {
                    TLRPC.User user2 = zw1Var.f;
                    if (!user2.bot && !muc.C(user2.id) && (((userFull = zw1Var.w8) == null || !userFull.read_dates_private) && !zw1Var.a8() && ug7Var5.T3() && ug7Var5.u4() && !ug7Var5.d3() && !ug7Var5.s4() && !ug7Var5.r4() && !ug7Var5.k.media_unread && !ug7Var5.K4() && zw1Var.getConnectionsManager().getCurrentTime() - ug7Var5.k.date < zw1Var.getMessagesController().q4.Z0.f() && !(ug7Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                        z2 = true;
                        TLRPC.User user3 = zw1Var.f;
                        boolean z12 = ((user3 == null && (muc.B(user3) || muc.u(zw1Var.f))) || zw1Var.a8() || !ug7Var5.c3() || (ug7Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                        y56 J2 = y56.J(ux8Var, zw1Var.getResourceProvider(), null, !z9 || z11);
                        if (z11) {
                            ug7Var2 = ug7Var5;
                            zw1Var2 = zw1Var;
                            y56Var = J2;
                            xx8Var3 = xx8Var2;
                            arrayList2 = arrayList11;
                            if (z2) {
                                y56Var.r(new xh7(xx8Var3.getContext(), 0, ug7Var2, new px8(xx8Var3, (byte) 1), xx8Var3.b), zdf.o(-1, 36));
                                y56Var.k();
                            } else if (z12) {
                                y56Var.r(new xh7(xx8Var3.getContext(), 1, ug7Var2, new px8(xx8Var3, (byte) 2), xx8Var3.b), zdf.o(-1, 36));
                                y56Var.k();
                            }
                        } else {
                            di7 di7Var = new di7(xx8Var2.getContext(), zw1Var.getCurrentAccount(), ug7Var5, zw1Var.e);
                            FrameLayout frameLayout2 = new FrameLayout(xx8Var2.getContext());
                            frameLayout2.addView(di7Var, zdf.c(36.0f, -1));
                            y56 M4 = J2.M();
                            c8 c8Var = new c8(0, xx8Var2.b, xx8Var2.getContext(), true, false);
                            c8Var.setItemHeight(44);
                            c8Var.k(on6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
                            xx8 xx8Var7 = xx8Var2;
                            c8Var.getTextView().setPadding(on6.a0 ? 0 : cm.M(40.0f), 0, on6.a0 ? cm.M(40.0f) : 0, 0);
                            FrameLayout frameLayout3 = new FrameLayout(xx8Var7.getContext());
                            LinearLayout linearLayout = new LinearLayout(xx8Var7.getContext());
                            m7c.h(j6c.A8, f6cVar, linearLayout);
                            linearLayout.setOrientation(1);
                            ug7Var2 = ug7Var5;
                            zw1Var2 = zw1Var;
                            bn9 a2 = di7Var.a();
                            frameLayout3.addView(c8Var);
                            linearLayout.addView(frameLayout3);
                            linearLayout.addView(new l8(xx8Var7.getContext(), f6cVar), zdf.o(-1, 8));
                            frameLayout3.setOnClickListener(new sx8(J2, (byte) 0));
                            tx8 tx8Var = new tx8(xx8Var7, di7Var, zw1Var2, a2, linearLayout, J2, M4);
                            y56Var = J2;
                            xx8Var3 = xx8Var7;
                            di7Var.setOnClickListener(tx8Var);
                            linearLayout.addView(a2, zdf.o(-1, -2));
                            M4.q(linearLayout);
                            y56Var.q(frameLayout2);
                            y56Var.k();
                            kn1Var = kn1Var;
                            arrayList2 = arrayList11;
                        }
                        size = arrayList9.size();
                        i = 0;
                        while (i < size) {
                            y56Var.b(((Integer) arrayList9.get(i)).intValue(), (CharSequence) arrayList.get(i), new rh5(xx8Var3, kn1Var, ((Integer) arrayList2.get(i)).intValue(), (byte) 29), false);
                            i++;
                            arrayList9 = arrayList9;
                            arrayList2 = arrayList2;
                        }
                        y56Var.W(j6c.p1(0.06f, j6c.u0(j6c.y8, f6cVar)));
                        y56Var.T(jn0Var, pfe.k(f6cVar), false);
                        y56Var.b0();
                        ViewGroup viewGroup4 = y56Var.H;
                        xx8Var3.X = viewGroup4;
                        viewGroup4.setPivotX(0.0f);
                        xx8Var3.X.setPivotY(0.0f);
                        viewGroup.addView(xx8Var3.X, zdf.e(-2, -2, 51));
                        viewGroup2 = xx8Var3.X;
                        if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup2).setOnSizeChangedListener(new td8(xx8Var3, (byte) 13));
                            xx8Var3.X.setOnTouchListener(new c7(xx8Var3, (byte) 13));
                        }
                        if (z10) {
                            xx8Var4 = xx8Var3;
                            z3 = true;
                        } else {
                            zw1 zw1Var5 = zw1Var2;
                            hk9 hk9Var = new hk9((zw1Var2.getUserConfig().e() > zw1Var2.a() ? 1 : (zw1Var2.getUserConfig().e() == zw1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, zw1Var2.getCurrentAccount(), xx8Var3.b, xx8Var3.getContext(), zw1Var5);
                            hk9Var.a = true;
                            hk9Var.setPadding(cm.M(4.0f) + (on6.a0 ? 0 : 24), cm.M(4.0f), cm.M(4.0f) + (on6.a0 ? 24 : 0), cm.M(22.0f));
                            xx8Var4 = xx8Var3;
                            ug7 ug7Var6 = ug7Var2;
                            hk9Var.setDelegate(new zjd(xx8Var4, zw1Var5, ug7Var6, hk9Var, false, (byte) 13));
                            xx8Var4.U = hk9Var;
                            viewGroup.addView(hk9Var, zdf.e(-2, (int) ((hk9Var.getTopOffset() / cm.p) + 52.0f + 22.0f), 51));
                            z3 = true;
                            hk9Var.m(ug7Var6, zw1Var5.v8, true);
                            xx8Var4.U.setTransitionProgress(1.0f);
                        }
                        xx8Var4.e();
                        xx8Var4.i0 = new sv1(this, (byte) 0);
                        xx8Var4.show();
                        return z3;
                    }
                }
                z2 = false;
                TLRPC.User user32 = zw1Var.f;
                if (user32 == null) {
                }
                y56 J22 = y56.J(ux8Var, zw1Var.getResourceProvider(), null, !z9 || z11);
                if (z11) {
                }
                size = arrayList9.size();
                i = 0;
                while (i < size) {
                }
                y56Var.W(j6c.p1(0.06f, j6c.u0(j6c.y8, f6cVar)));
                y56Var.T(jn0Var, pfe.k(f6cVar), false);
                y56Var.b0();
                ViewGroup viewGroup42 = y56Var.H;
                xx8Var3.X = viewGroup42;
                viewGroup42.setPivotX(0.0f);
                xx8Var3.X.setPivotY(0.0f);
                viewGroup.addView(xx8Var3.X, zdf.e(-2, -2, 51));
                viewGroup2 = xx8Var3.X;
                if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z10) {
                }
                xx8Var4.e();
                xx8Var4.i0 = new sv1(this, (byte) 0);
                xx8Var4.show();
                return z3;
            }
        }
        return false;
    }

    @Override // ve2
    public final void q1(bf2 bf2Var, boolean z, boolean z2) {
        e(bf2Var, z, false, z2);
    }

    @Override // ve2
    public final void r() {
        this.a.Jc();
    }

    @Override // ve2
    public final void r1(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            zw1 zw1Var = this.a;
            f14.D0(zw1Var, ug7Var, zw1Var.mb, str2, str3, str4, str, i, i2, -1, zw1Var.b8());
        } catch (Throwable th) {
            pj4.g(th, true);
        }
    }

    @Override // ve2
    public final void s1(bf2 bf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        boolean z2 = (z || !l21.j(str, false, false)) ? z : true;
        zw1 zw1Var = this.a;
        b22 b22Var = zw1Var.f4;
        if (b22Var != null) {
            b22Var.b(bf2Var.getMessageObject(), str);
        }
        k21 k21Var = zw1Var.Fc;
        if (k21Var != null) {
            k21Var.a(true);
        }
        zw1Var.Fc = bf2Var.getMessageObject() == null ? null : new fw1(this, bf2Var);
        if (z2 || l21.g(parse, false, null)) {
            l21.t(zw1Var.getParentActivity(), parse, true, true, false, zw1Var.Fc, null, false, true, false, false);
        } else {
            ek.o0(zw1Var, str, true, true, true, !z2, zw1Var.Fc, webPage, zw1Var.Ka);
        }
    }

    @Override // ve2
    public final String t(long j) {
        TLRPC.Peer peer;
        String C0;
        zw1 zw1Var = this.a;
        if (!muc.w(zw1Var.f)) {
            TLRPC.Chat chat = zw1Var.e;
            if (chat != null && !dg2.V(chat) && (C0 = zw1Var.getMessagesController().C0(zw1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = zw1Var.u4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return on6.M0(2131743544, null);
            }
        }
        return null;
    }

    @Override // ve2
    public final void t0(bf2 bf2Var, long j) {
        Bundle i = ny6.i(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(i, eVar, bf2Var.getMessageObject(), null)) {
            eVar.presentFragment(new zw1(i));
        }
    }

    @Override // ve2
    public final void t1(bf2 bf2Var) {
        ug7 messageObject = bf2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override // ve2
    public final boolean u0(bf2 bf2Var) {
        int i;
        ug7 messageObject;
        TLRPC.Message message;
        if (bf2Var == null) {
            return false;
        }
        zw1 zw1Var = this.a;
        if (zw1Var.getParentActivity() == null) {
            return false;
        }
        i = ((e) zw1Var).currentAccount;
        if (!ep7.s1(i).E4() || (messageObject = bf2Var.getMessageObject()) == null || (message = messageObject.k) == null || message.rich_message == null) {
            return false;
        }
        if (!messageObject.L2 || message.translatedRichMessage == null) {
            return messageObject.u(zw1Var.e);
        }
        return false;
    }

    @Override // ve2
    public final boolean u1() {
        zw1 zw1Var = this.a;
        return zw1Var.p1.getKeyboardHeight() + zw1Var.Ua >= cm.M(20.0f);
    }

    @Override // ve2
    public final void v(bf2 bf2Var, float f, float f2) {
        zw1 zw1Var = this.a;
        zw1Var.e6(bf2Var, false, false, f, f2, true, false, false);
        zw1Var.D0.getClass();
        zw1Var.Lc(RecyclerView.U(bf2Var));
    }

    @Override // ve2
    public final int v0() {
        zw1 zw1Var = this.a;
        xs1 xs1Var = zw1Var.D0;
        if (xs1Var == null) {
            return 0;
        }
        return (xs1Var.getMeasuredHeight() - zw1Var.D0.getPaddingBottom()) - ((int) zw1Var.V9);
    }

    @Override // ve2
    public final void v1(bf2 bf2Var, hs0 hs0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        ug7 messageObject = bf2Var.getMessageObject();
        if (messageObject == null || (message = messageObject.k) == null) {
            return;
        }
        byte b = hs0Var.a;
        byte b2 = 4;
        zw1 zw1Var = this.a;
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    zw1Var.e6(bf2Var, true, false, bf2Var.getLastTouchX(), bf2Var.getLastTouchY(), true, false, true);
                    return;
                } else {
                    if (b == 4) {
                        zw1Var.j2.k(messageObject.b2(), true);
                        return;
                    }
                    return;
                }
            }
            if (message.suggested_post != null) {
                i = ((e) zw1Var).currentAccount;
                boolean A = dg2.A(i, zw1Var.e, 24);
                if (A) {
                    i2 = ((e) zw1Var).currentAccount;
                    dg2.A(i2, zw1Var.e, 5);
                }
                gh ghVar = new gh((Object) this, (Object) message, A, (Object) messageObject, (byte) 6);
                TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                zw1Var.y5(ghVar, jk.m(suggestedPost != null ? suggestedPost.price : null), !A);
                return;
            }
            return;
        }
        long n = gl3.n(message.from_id);
        xid xidVar = new xid(this, message, (byte) 1);
        Pattern pattern = ek.a;
        Activity parentActivity = zw1Var.getParentActivity();
        byte b3 = 0;
        je jeVar = new je(0, null, parentActivity);
        String M0 = on6.M0(2131743907, null);
        ee eeVar = jeVar.a;
        eeVar.V = M0;
        eeVar.X = cm.V2(on6.a0(null, null, 2131743906, ep7.s1(ztc.w0).A1(n, false)));
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        frameLayout.setClipChildren(false);
        EditText editText = new EditText(parentActivity);
        m7c.X(editText, j6c.A6, null);
        editText.setHint(on6.M0(2131743905, null));
        m7c.D(editText, j6c.B6, null);
        editText.setTextSize(1, 16.0f);
        editText.setBackground(j6c.Q(parentActivity));
        editText.setMaxLines(4);
        editText.setRawInputType(147457);
        editText.setImeOptions(6);
        editText.setFilters(new InputFilter[]{new vj(parentActivity)});
        editText.setPadding(on6.a0 ? cm.M(24.0f) : 0, cm.M(8.0f), on6.a0 ? 0 : cm.M(24.0f), cm.M(8.0f));
        editText.setSelection(editText.getText().toString().length());
        jeVar.n(frameLayout);
        jeVar.j(on6.M0(2131751563, null), new n(xidVar, editText, b2));
        jeVar.g(on6.M0(2131752564, null), null);
        eeVar.R = new sf(editText, b3);
        frameLayout.addView(editText, zdf.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
        editText.requestFocus();
        cm.g3(new b1(editText, (byte) 13), 100L);
        zw1Var.showDialog(eeVar);
        TextView textView = (TextView) eeVar.d(-1);
        if (textView != null) {
            m7c.X(textView, j6c.k7, null);
        }
    }

    @Override // ve2
    public final void y(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        qy5 b;
        String str2;
        boolean isEmpty = TextUtils.isEmpty(str);
        zw1 zw1Var = this.a;
        if (!isEmpty) {
            l21.u(zw1Var.getParentActivity(), "https://" + zw1Var.getMessagesController().S2 + "/nft/" + str);
            return;
        }
        i = ((e) zw1Var).currentAccount;
        z09 z09Var = new z09(zw1Var, i, user, null, null, zw1Var.Ka);
        bf2Var.getLocationOnScreen(new int[2]);
        z09Var.p2 = bf2Var.getNameStatusX();
        z09Var.q2 = bf2Var.getNameStatusY();
        z09Var.t2 = bf2Var.getScaleX();
        z09Var.r2 = bf2Var.getLeft();
        z09Var.s2 = bf2Var.getTop();
        z09Var.u2 = bf2Var;
        int f = muc.f(user);
        if (f < 7) {
            z09Var.o2 = Integer.valueOf(zw1Var.getThemedColor(j6c.l8[f]));
        } else {
            i2 = ((e) zw1Var).currentAccount;
            vo7 vo7Var = ep7.s1(i2).K3;
            uo7 d = vo7Var != null ? vo7Var.d(f) : null;
            z09Var.o2 = d != null ? Integer.valueOf(d.f()) : null;
        }
        pm pmVar = bf2Var.Pa;
        if (pmVar != null && (pmVar.f[0] instanceof rm)) {
            z09Var.t2 *= 0.95f;
            if (document != null) {
                xf0 xf0Var = new xf0(zw1Var.getParentActivity());
                oyb d2 = av3.d(document.thumbs, j6c.g6, 0.2f, false);
                TLRPC.PhotoSize x = kj4.x(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = qy5.b(document);
                    if (d2 != null) {
                        d2.d = 512;
                        d2.e = 512;
                    }
                    str2 = "160_160_g";
                } else {
                    if (d2 != null && ug7.P2(document, false)) {
                        d2.d = 512;
                        d2.e = 512;
                    }
                    b = qy5.b(document);
                    str2 = "160_160";
                }
                qy5 qy5Var = b;
                String str3 = str2;
                xf0Var.setLayerNum(7);
                xf0Var.setRoundRadius(cm.M(4.0f));
                xf0Var.k(qy5Var, str3, qy5.c(x, document), "140_140", d2, document);
                if (ug7.G4(document)) {
                    Integer num = z09Var.o2;
                    xf0Var.setColorFilter(new PorterDuffColorFilter(num != null ? num.intValue() : zw1Var.getThemedColor(j6c.p6), PorterDuff.Mode.SRC_IN));
                    z09Var.w2 = ug7.j1(document);
                } else {
                    z09Var.w2 = ug7.j1(document);
                }
                z09Var.v2 = xf0Var;
                z09Var.y2 = true;
            }
        }
        zw1Var.showDialog(z09Var);
    }

    @Override // ve2
    public final boolean y0(long j) {
        TLRPC.ChatFull N0;
        zw1 zw1Var = this.a;
        TLRPC.Chat chat = zw1Var.e;
        if (chat == null || dg2.V(chat)) {
            return false;
        }
        ep7 messagesController = zw1Var.getMessagesController();
        long j2 = zw1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && M0 != null && M0.creator) {
            return true;
        }
        cu6 cu6Var = (cu6) messagesController.v1.f(j2);
        if (cu6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) cu6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override // ve2
    public final void y1() {
        f6c f6cVar;
        zw1 zw1Var = this.a;
        if (zw1Var.p1 == null || zw1Var.getParentActivity() == null) {
            return;
        }
        Context context = zw1Var.p1.getContext();
        f6cVar = ((e) zw1Var).resourceProvider;
        bp5.U0(context, zw1Var, f6cVar, null);
    }

    @Override // ve2
    public final void z(bf2 bf2Var) {
        ug7 messageObject;
        if (bf2Var == null || (messageObject = bf2Var.getMessageObject()) == null || messageObject.k == null) {
            return;
        }
        int f1 = messageObject.f1();
        zw1 zw1Var = this.a;
        if (zw1Var.Bc == f1 && zw1Var.Cc == 7) {
            return;
        }
        TLRPC.InputPeer j1 = zw1Var.getMessagesController().j1(ug7.B0(messageObject.k));
        TL_iv.getRichMessage getrichmessage = new TL_iv.getRichMessage();
        getrichmessage.peer = j1;
        getrichmessage.id = f1;
        k21 k21Var = zw1Var.Fc;
        if (k21Var != null) {
            k21Var.a(true);
            zw1Var.Fc = null;
        }
        int[] iArr = new int[1];
        fs1 fs1Var = new fs1(zw1Var, f1, bf2Var, (byte) 2);
        fs1Var.b = new bl1(zw1Var, iArr, (byte) 14);
        zw1Var.Fc = fs1Var;
        fs1Var.d();
        iArr[0] = zw1Var.getConnectionsManager().sendRequestTyped(getrichmessage, new tc((byte) 0), new so1(zw1Var, fs1Var, iArr, bf2Var, messageObject, (byte) 2));
    }

    @Override // ve2
    public final boolean z1(cn cnVar) {
        TLRPC.InputStickerSet j1;
        int i;
        zw1 zw1Var = this.a;
        if (!zw1Var.getMessagesController().N3() && cnVar != null && !cnVar.standard) {
            long documentId = cnVar.getDocumentId();
            TLRPC.Document document = cnVar.document;
            if (document == null) {
                i = ((e) zw1Var).currentAccount;
                document = rm.e(i, documentId);
            }
            if (document != null && (j1 = ug7.j1(document)) != null) {
                l47.d0(ztc.w0).n0(j1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(j1);
                h44 h44Var = new h44(zw1Var, zw1Var.getParentActivity(), zw1Var.Ka, arrayList);
                z34 z34Var = h44Var.o1;
                z34Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(z34Var);
                z34Var.r = imageReceiver;
                if (z34Var.d) {
                    imageReceiver.H();
                }
                z34Var.s = true;
                z34Var.w.e(true, 1.0f);
                z34Var.r.Y(qy5.b(document), "140_140", qy5.c(kj4.x(document.thumbs, 90, false, null, false), document), "140_140", av3.d(document.thumbs, j6c.g6, 0.2f, true), 0L, null, null, 0);
                z34Var.r.l0(7);
                ImageReceiver imageReceiver2 = z34Var.r;
                imageReceiver2.y0 = true;
                imageReceiver2.x0 = true;
                imageReceiver2.L(1);
                ImageReceiver imageReceiver3 = z34Var.r;
                imageReceiver3.A0 = true;
                imageReceiver3.o0(z34Var);
                boolean b8 = zw1Var.b8();
                h44Var.j0 = b8;
                h44Var.h = b8;
                zw1Var.showDialog(h44Var);
                return true;
            }
        }
        return false;
    }
}
