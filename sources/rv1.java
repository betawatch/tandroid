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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rv1 implements nd2 {
    public final /* synthetic */ hw1 a;

    public rv1(hw1 hw1Var) {
        this.a = hw1Var;
    }

    @Override // nd2
    public final void A0(td2 td2Var, boolean z) {
        e(td2Var, z, true, false);
    }

    @Override // nd2
    public final void B1(td2 td2Var, rr0 rr0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        ca7 messageObject = td2Var.getMessageObject();
        if (messageObject == null || (message = messageObject.k) == null) {
            return;
        }
        byte b = rr0Var.a;
        byte b2 = 4;
        hw1 hw1Var = this.a;
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    hw1Var.Z5(td2Var, true, false, td2Var.getLastTouchX(), td2Var.getLastTouchY(), true, false, true);
                    return;
                } else {
                    if (b == 4) {
                        hw1Var.g2.k(messageObject.Z1(), true);
                        return;
                    }
                    return;
                }
            }
            if (message.suggested_post != null) {
                i = ((e) hw1Var).currentAccount;
                boolean A = ve2.A(i, hw1Var.e, 24);
                if (A) {
                    i2 = ((e) hw1Var).currentAccount;
                    ve2.A(i2, hw1Var.e, 5);
                }
                eh ehVar = new eh((Object) this, (Object) message, A, (Object) messageObject, (byte) 6);
                TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                hw1Var.t5(ehVar, hk.m(suggestedPost != null ? suggestedPost.price : null), !A);
                return;
            }
            return;
        }
        long n = fi3.n(message.from_id);
        y0 y0Var = new y0(this, message, (byte) 29);
        Pattern pattern = ck.a;
        Activity parentActivity = hw1Var.getParentActivity();
        byte b3 = 0;
        he heVar = new he(0, null, parentActivity);
        String M0 = jh6.M0(2131743959, null);
        ce ceVar = heVar.a;
        ceVar.S = M0;
        ceVar.U = am.V2(jh6.a0(null, null, 2131743958, li7.s1(djc.t0).A1(n, false)));
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        frameLayout.setClipChildren(false);
        EditText editText = new EditText(parentActivity);
        hxb.X(editText, jwb.G6, null);
        editText.setHint(jh6.M0(2131743957, null));
        hxb.D(editText, jwb.H6, null);
        editText.setTextSize(1, 16.0f);
        editText.setBackground(jwb.T(parentActivity));
        editText.setMaxLines(4);
        editText.setRawInputType(147457);
        editText.setImeOptions(6);
        editText.setFilters(new InputFilter[]{new tj(parentActivity)});
        editText.setPadding(jh6.a0 ? am.M(24.0f) : 0, am.M(8.0f), jh6.a0 ? 0 : am.M(24.0f), am.M(8.0f));
        editText.setSelection(editText.getText().toString().length());
        heVar.n(frameLayout);
        heVar.j(jh6.M0(2131751563, null), new o(y0Var, editText, b2));
        heVar.g(jh6.M0(2131752564, null), null);
        ceVar.O = new qf(editText, b3);
        frameLayout.addView(editText, b1f.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
        editText.requestFocus();
        am.g3(new c1(editText, (byte) 13), 100L);
        hw1Var.showDialog(ceVar);
        TextView textView = (TextView) ceVar.d(-1);
        if (textView != null) {
            hxb.X(textView, jwb.q7, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // nd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(td2 td2Var) {
        ca7 messageObject;
        TLRPC.MessageReplies messageReplies;
        int i;
        long j;
        x97 currentMessagesGroup = td2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (ca7) arrayList.get(0);
                ca7 ca7Var = messageObject;
                messageReplies = ca7Var.k.replies;
                if (messageReplies == null) {
                    i = messageReplies.read_max_id;
                    j = messageReplies.channel_id;
                } else {
                    i = -1;
                    j = 0;
                }
                int i2 = i;
                long j2 = j;
                hw1 hw1Var = this.a;
                hw1Var.qa(hw1Var.e.id, ca7Var, ca7Var.f1(), j2, i2, 0, null);
            }
        }
        messageObject = td2Var.getMessageObject();
        ca7 ca7Var2 = messageObject;
        messageReplies = ca7Var2.k.replies;
        if (messageReplies == null) {
        }
        int i22 = i;
        long j22 = j;
        hw1 hw1Var2 = this.a;
        hw1Var2.qa(hw1Var2.e.id, ca7Var2, ca7Var2.f1(), j22, i22, 0, null);
    }

    @Override // nd2
    public final void C1() {
        ewb ewbVar;
        hw1 hw1Var = this.a;
        if (hw1Var.m1 == null || hw1Var.getParentActivity() == null) {
            return;
        }
        Context context = hw1Var.m1.getContext();
        ewbVar = ((e) hw1Var).resourceProvider;
        jj5.U0(context, hw1Var, ewbVar, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x04f2, code lost:
    
        if (r8.paid_reactions_available == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x04f8, code lost:
    
        if (r15.isEmpty() != false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0532, code lost:
    
        if (r6.f != null) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x053a, code lost:
    
        if (ve2.p0(r6.e) == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x0540, code lost:
    
        if (r15.isEmpty() != false) goto L159;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x069f  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x06ca A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x06e1  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x082b A[LOOP:2: B:228:0x0829->B:229:0x082b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x088d  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x08a6  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0933  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x07c8  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x04c3  */
    /* JADX WARN: Type inference failed for: r10v58 */
    /* JADX WARN: Type inference failed for: r10v59 */
    /* JADX WARN: Type inference failed for: r10v7, types: [boolean, byte] */
    @Override // nd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(td2 td2Var, TLRPC.TodoItem todoItem) {
        q1c q1cVar;
        TLRPC.TodoItem todoItem2;
        final int i;
        TLRPC.TodoCompletion todoCompletion;
        ca7 ca7Var;
        String str;
        boolean z;
        hw1 hw1Var;
        q1c q1cVar2;
        int i2;
        tm0 tm0Var;
        ArrayList arrayList;
        ca7 ca7Var2;
        boolean z2;
        q1c q1cVar3;
        boolean z3;
        boolean z4;
        tm0 tm0Var2;
        ArrayList arrayList2;
        boolean z5;
        qm1 qm1Var;
        q1c q1cVar4;
        boolean z6;
        ca7 ca7Var3;
        t1c t1cVar;
        hw1 hw1Var2;
        tm0 tm0Var3;
        boolean z7;
        qm1 qm1Var2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int size;
        int i3;
        ViewGroup viewGroup;
        t1c t1cVar2;
        boolean z8;
        TLRPC.User user;
        TLRPC.User user2;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        String str2;
        boolean z9;
        final byte b;
        String str3;
        Calendar calendar;
        final hw1 hw1Var3 = this.a;
        if (hw1Var3.getParentActivity() != null && hw1Var3.getParentActivity() != null) {
            xl5 xl5Var = hw1Var3.M1;
            if (xl5Var != null && xl5Var.W) {
                xl5Var.f(true);
            }
            fu1 fu1Var = hw1Var3.Q1;
            if (fu1Var != null && fu1Var.W) {
                fu1Var.f(true);
            }
            ca7 primaryMessageObject = td2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia n1 = ca7.n1(primaryMessageObject);
            if (primaryMessageObject != null && (n1 instanceof TLRPC.TL_messageMediaToDo)) {
                hw1Var3.v5 = primaryMessageObject;
                hw1Var3.w5 = null;
                final t1c t1cVar3 = new t1c(hw1Var3.getParentActivity(), hw1Var3.getResourceProvider());
                final int i4 = todoItem.id;
                t1cVar3.L = td2Var;
                t1cVar3.P = i4;
                ca7 messageObject = td2Var.getMessageObject();
                t1cVar3.H = messageObject;
                t1cVar3.I = messageObject != null && messageObject.P3();
                td2 td2Var2 = t1cVar3.L;
                q1c q1cVar5 = t1cVar3.c;
                if (td2Var2 != null) {
                    t1cVar3.M = hw1Var3.R9 - am.M(4.0f);
                    t1cVar3.N = td2Var.h;
                    if (td2Var.getParent() instanceof View) {
                        View view = (View) td2Var.getParent();
                        t1cVar3.M = view.getY() + t1cVar3.M;
                        t1cVar3.N = view.getY() + t1cVar3.N;
                    }
                    int width = t1cVar3.L.getWidth();
                    int height = t1cVar3.L.getHeight();
                    t1cVar3.L.getHeight();
                    r1c r1cVar = new r1c(t1cVar3, t1cVar3.getContext(), djc.t0, t1cVar3.L.getResourcesProvider(), i4, width, height);
                    t1cVar3.J = r1cVar;
                    t1cVar3.L.s0(r1cVar);
                    t1cVar3.J.t0(t1cVar3.L);
                    t1cVar3.J.setDelegate(new s1c(t1cVar3));
                    r1c r1cVar2 = t1cVar3.J;
                    ca7 ca7Var4 = t1cVar3.H;
                    x97 currentMessagesGroup = t1cVar3.L.getCurrentMessagesGroup();
                    td2 td2Var3 = t1cVar3.L;
                    r1cVar2.A3(ca7Var4, currentMessagesGroup, td2Var3.F, td2Var3.E, td2Var3.G, false);
                    q1cVar5.addView(t1cVar3.J, new FrameLayout.LayoutParams(t1cVar3.L.getWidth(), height, 51));
                    zp8 zp8Var = new zp8(t1cVar3.getContext(), djc.t0, t1cVar3.L.getResourcesProvider(), width, height, (byte) 1);
                    t1cVar3.K = zp8Var;
                    t1cVar3.L.u0(zp8Var);
                    t1cVar3.L.s0(t1cVar3.K);
                    t1cVar3.K.t0(t1cVar3.L);
                    t1cVar3.K.setDelegate(new rrf((byte) 27));
                    zp8 zp8Var2 = t1cVar3.K;
                    ca7 ca7Var5 = t1cVar3.H;
                    x97 currentMessagesGroup2 = t1cVar3.L.getCurrentMessagesGroup();
                    td2 td2Var4 = t1cVar3.L;
                    zp8Var2.A3(ca7Var5, currentMessagesGroup2, td2Var4.F, td2Var4.E, td2Var4.G, false);
                    q1cVar5.addView(t1cVar3.K, new FrameLayout.LayoutParams(t1cVar3.L.getWidth(), height, 51));
                }
                rs1 rs1Var = t1cVar3.e;
                rs1Var.bringToFront();
                q1c q1cVar6 = t1cVar3.d;
                q1cVar6.bringToFront();
                t1cVar3.h.bringToFront();
                rs1Var.u(false);
                ewb ewbVar = t1cVar3.a;
                uz5 I = uz5.I(q1cVar5, ewbVar, null);
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) ca7.n1(t1cVar3.H);
                int i5 = 0;
                while (true) {
                    q1cVar = q1cVar5;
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
                    q1cVar5 = q1cVar;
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
                if (!t1cVar3.H.q()) {
                    ca7Var = primaryMessageObject;
                    str = null;
                    z = false;
                } else if (todoCompletion != null) {
                    long j = todoCompletion.date * 1000;
                    try {
                        calendar = Calendar.getInstance();
                        ca7Var = primaryMessageObject;
                    } catch (Exception e) {
                        e = e;
                        ca7Var = primaryMessageObject;
                    }
                    try {
                        int i7 = calendar.get(6);
                        int i8 = calendar.get(1);
                        calendar.setTimeInMillis(j);
                        int i9 = calendar.get(6);
                        int i10 = calendar.get(1);
                        str3 = (i9 == i7 && i8 == i10) ? jh6.a0(null, null, 2131743653, jh6.D0().o0().format(new Date(j))) : (i9 + 1 == i7 && i8 == i10) ? jh6.a0(null, null, 2131743652, jh6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? jh6.a0(null, null, 2131743654, jh6.D0().p0().format(new Date(j)), jh6.D0().o0().format(new Date(j))) : jh6.a0(null, null, 2131743654, jh6.D0().B0().format(new Date(j)), jh6.D0().o0().format(new Date(j)));
                        b = 1;
                    } catch (Exception e2) {
                        e = e2;
                        b = 1;
                        lf4.g(e, true);
                        str3 = "LOC_ERR";
                        I.p(14, -1, str3);
                        I.k();
                        str = null;
                        z = false;
                        I.b(R.drawable.msg_cancel, jh6.M0(2131743624, null), new Runnable() { // from class: m1c
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                int i11 = i4;
                                hw1 hw1Var4 = hw1Var3;
                                t1c t1cVar4 = t1cVar3;
                                switch (b2) {
                                    case 0:
                                        np8 np8Var = new np8(hw1Var4);
                                        np8Var.t0(ca7.n1(t1cVar4.H), false, i11);
                                        np8Var.f0 = new n4a(t1cVar4, hw1Var4, (byte) 14);
                                        hw1Var4.presentFragment(np8Var);
                                        t1cVar4.b(false);
                                        break;
                                    case 1:
                                        if (hw1Var4.X7()) {
                                            Toast.makeText(t1cVar4.getContext(), jh6.M0(2131748220, null), 1).show();
                                        } else {
                                            r1c r1cVar3 = t1cVar4.J;
                                            r1cVar3.R3(r1cVar3.g2(i11), false);
                                        }
                                        t1cVar4.b(true);
                                        break;
                                    default:
                                        if (hw1Var4.X7()) {
                                            Toast.makeText(t1cVar4.getContext(), jh6.M0(2131748220, null), 1).show();
                                        } else {
                                            r1c r1cVar4 = t1cVar4.J;
                                            r1cVar4.R3(r1cVar4.g2(i11), false);
                                        }
                                        t1cVar4.b(true);
                                        break;
                                }
                            }
                        }, false);
                        byte b2 = 10;
                        final ?? r10 = z;
                        if (todoItem2 != null) {
                        }
                        if (t1cVar3.H.u(hw1Var3.e)) {
                        }
                        hw1Var = hw1Var3;
                        q1cVar2 = q1cVar;
                        i2 = 51;
                        I.W(jwb.r1(0.06f, jwb.w0(jwb.E8, ewbVar)));
                        xm0 k = o2e.k(ewbVar);
                        tm0Var = t1cVar3.G;
                        I.T(tm0Var, k, r10);
                        I.b0();
                        ViewGroup viewGroup2 = I.H;
                        t1cVar3.R = viewGroup2;
                        viewGroup2.setPivotX(0.0f);
                        t1cVar3.R.setPivotY(0.0f);
                        q1cVar6.addView(t1cVar3.R, b1f.e(-2, -2, i2));
                        ArrayList arrayList5 = new ArrayList();
                        arrayList = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        hw1Var.J6(ca7Var, arrayList5, arrayList, arrayList6);
                        qm1 qm1Var3 = new qm1(hw1Var, b2);
                        ca7Var2 = t1cVar3.H;
                        ArrayList arrayList7 = hw1Var.getMediaDataController().n;
                        if (hw1Var.z()) {
                        }
                        if (ca7Var2.l3()) {
                        }
                        boolean z10 = z3;
                        if (!z2) {
                        }
                        if (hw1Var.e == null) {
                        }
                        tm0Var2 = tm0Var;
                        arrayList2 = arrayList;
                        if (!z2) {
                        }
                        z5 = false;
                        TLRPC.User user3 = hw1Var.f;
                        if (user3 == null) {
                        }
                        ewb resourceProvider = hw1Var.getResourceProvider();
                        if (z2) {
                        }
                        q1c q1cVar7 = q1cVar3;
                        qm1Var = qm1Var3;
                        q1cVar4 = q1cVar7;
                        z6 = true;
                        uz5 J = uz5.J(q1cVar4, resourceProvider, null, z6);
                        if (z4) {
                        }
                        size = arrayList5.size();
                        while (i3 < size) {
                        }
                        J.W(jwb.r1(0.06f, jwb.w0(jwb.E8, ewbVar)));
                        J.T(tm0Var3, o2e.k(ewbVar), false);
                        J.b0();
                        ViewGroup viewGroup3 = J.H;
                        t1cVar.T = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        t1cVar.T.setPivotY(0.0f);
                        q1cVar6.addView(t1cVar.T, b1f.e(-2, -2, 51));
                        viewGroup = t1cVar.T;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z7) {
                        }
                        t1cVar2.e();
                        t1cVar2.d0 = new av1(this, (byte) 5);
                        t1cVar2.show();
                        return z8;
                    }
                    I.p(14, -1, str3);
                    I.k();
                    str = null;
                    z = false;
                    I.b(R.drawable.msg_cancel, jh6.M0(2131743624, null), new Runnable() { // from class: m1c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b;
                            int i11 = i4;
                            hw1 hw1Var4 = hw1Var3;
                            t1c t1cVar4 = t1cVar3;
                            switch (b22) {
                                case 0:
                                    np8 np8Var = new np8(hw1Var4);
                                    np8Var.t0(ca7.n1(t1cVar4.H), false, i11);
                                    np8Var.f0 = new n4a(t1cVar4, hw1Var4, (byte) 14);
                                    hw1Var4.presentFragment(np8Var);
                                    t1cVar4.b(false);
                                    break;
                                case 1:
                                    if (hw1Var4.X7()) {
                                        Toast.makeText(t1cVar4.getContext(), jh6.M0(2131748220, null), 1).show();
                                    } else {
                                        r1c r1cVar3 = t1cVar4.J;
                                        r1cVar3.R3(r1cVar3.g2(i11), false);
                                    }
                                    t1cVar4.b(true);
                                    break;
                                default:
                                    if (hw1Var4.X7()) {
                                        Toast.makeText(t1cVar4.getContext(), jh6.M0(2131748220, null), 1).show();
                                    } else {
                                        r1c r1cVar4 = t1cVar4.J;
                                        r1cVar4.R3(r1cVar4.g2(i11), false);
                                    }
                                    t1cVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                } else {
                    ca7Var = primaryMessageObject;
                    str = null;
                    z = false;
                    final byte b3 = 2;
                    I.b(R.drawable.msg_select, jh6.M0(2131743661, null), new Runnable() { // from class: m1c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b3;
                            int i11 = i4;
                            hw1 hw1Var4 = hw1Var3;
                            t1c t1cVar4 = t1cVar3;
                            switch (b22) {
                                case 0:
                                    np8 np8Var = new np8(hw1Var4);
                                    np8Var.t0(ca7.n1(t1cVar4.H), false, i11);
                                    np8Var.f0 = new n4a(t1cVar4, hw1Var4, (byte) 14);
                                    hw1Var4.presentFragment(np8Var);
                                    t1cVar4.b(false);
                                    break;
                                case 1:
                                    if (hw1Var4.X7()) {
                                        Toast.makeText(t1cVar4.getContext(), jh6.M0(2131748220, null), 1).show();
                                    } else {
                                        r1c r1cVar3 = t1cVar4.J;
                                        r1cVar3.R3(r1cVar3.g2(i11), false);
                                    }
                                    t1cVar4.b(true);
                                    break;
                                default:
                                    if (hw1Var4.X7()) {
                                        Toast.makeText(t1cVar4.getContext(), jh6.M0(2131748220, null), 1).show();
                                    } else {
                                        r1c r1cVar4 = t1cVar4.J;
                                        r1cVar4.R3(r1cVar4.g2(i11), false);
                                    }
                                    t1cVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                }
                byte b22 = 10;
                final ?? r102 = z;
                if (todoItem2 != null) {
                    I.b(R.drawable.menu_reply, jh6.M0(2131743645, str), new ezb(t1cVar3, hw1Var3, todoItem2, (byte) 4), z);
                    if (ca7.B0(t1cVar3.H.k) < 0) {
                        li7 s1 = li7.s1(t1cVar3.H.K1);
                        String q = fi3.q(s1.b2(ca7.B0(t1cVar3.H.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(s1.P2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-ca7.B0(t1cVar3.H.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(t1cVar3.H.f1());
                        sb.append("?task=");
                        sb.append(todoItem2.id);
                        String sb2 = sb.toString();
                        str2 = null;
                        z9 = false;
                        I.b(R.drawable.msg_link, jh6.M0(2131751721, null), new nqb((Object) t1cVar3, (Object) sb2, (byte) 9), false);
                    } else {
                        str2 = null;
                        z9 = false;
                    }
                    I.b(R.drawable.msg_copy, jh6.M0(2131751726, str2), new nqb(t1cVar3, todoItem2, b22), z9);
                    r102 = z9;
                }
                if (t1cVar3.H.u(hw1Var3.e)) {
                    I.b(R.drawable.msg_edit, jh6.M0(2131743648, null), new Runnable() { // from class: m1c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b222 = r102;
                            int i11 = i;
                            hw1 hw1Var4 = hw1Var3;
                            t1c t1cVar4 = t1cVar3;
                            switch (b222) {
                                case 0:
                                    np8 np8Var = new np8(hw1Var4);
                                    np8Var.t0(ca7.n1(t1cVar4.H), false, i11);
                                    np8Var.f0 = new n4a(t1cVar4, hw1Var4, (byte) 14);
                                    hw1Var4.presentFragment(np8Var);
                                    t1cVar4.b(false);
                                    break;
                                case 1:
                                    if (hw1Var4.X7()) {
                                        Toast.makeText(t1cVar4.getContext(), jh6.M0(2131748220, null), 1).show();
                                    } else {
                                        r1c r1cVar3 = t1cVar4.J;
                                        r1cVar3.R3(r1cVar3.g2(i11), false);
                                    }
                                    t1cVar4.b(true);
                                    break;
                                default:
                                    if (hw1Var4.X7()) {
                                        Toast.makeText(t1cVar4.getContext(), jh6.M0(2131748220, null), 1).show();
                                    } else {
                                        r1c r1cVar4 = t1cVar4.J;
                                        r1cVar4.R3(r1cVar4.g2(i11), false);
                                    }
                                    t1cVar4.b(true);
                                    break;
                            }
                        }
                    }, r102);
                    if (tL_messageMediaToDo.todo.list.size() > 1) {
                        hw1Var = hw1Var3;
                        q1cVar2 = q1cVar;
                        i2 = 51;
                        I.b(R.drawable.msg_delete, jh6.M0(2131743649, null), new cka((Object) t1cVar3, (Object) tL_messageMediaToDo, i4, (Object) hw1Var, (byte) 15), r102);
                        I.W(jwb.r1(0.06f, jwb.w0(jwb.E8, ewbVar)));
                        xm0 k2 = o2e.k(ewbVar);
                        tm0Var = t1cVar3.G;
                        I.T(tm0Var, k2, r102);
                        I.b0();
                        ViewGroup viewGroup22 = I.H;
                        t1cVar3.R = viewGroup22;
                        viewGroup22.setPivotX(0.0f);
                        t1cVar3.R.setPivotY(0.0f);
                        q1cVar6.addView(t1cVar3.R, b1f.e(-2, -2, i2));
                        ArrayList arrayList52 = new ArrayList();
                        arrayList = new ArrayList();
                        ArrayList arrayList62 = new ArrayList();
                        hw1Var.J6(ca7Var, arrayList52, arrayList, arrayList62);
                        qm1 qm1Var32 = new qm1(hw1Var, b22);
                        ca7Var2 = t1cVar3.H;
                        ArrayList arrayList72 = hw1Var.getMediaDataController().n;
                        z2 = hw1Var.z() && !hw1Var.X7() && hw1Var.f == null && ca7Var2.x2() && !((ve2.T(hw1Var.e) && !hw1Var.e.megagroup) || ve2.p0(hw1Var.e) || arrayList72.isEmpty() || !ca7Var2.k.reactions.can_see_list || ca7Var2.l4());
                        if (ca7Var2.l3()) {
                            q1cVar3 = q1cVar2;
                            TLRPC.ChatFull N0 = hw1Var.getMessagesController().N0(-ca7Var2.a1());
                            if (N0 != null) {
                                if (!hw1Var.z()) {
                                    if (hw1Var.g4 != 5) {
                                        if (!hw1Var.X7()) {
                                            if (ca7Var2.d4()) {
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
                            q1cVar3 = q1cVar2;
                            if (!ca7Var2.l4() && hw1Var.g4 != 5 && !hw1Var.z() && !hw1Var.X7() && ca7Var2.d4()) {
                                if ((r8 = hw1Var.s8) != null) {
                                }
                            }
                            z3 = false;
                        }
                        boolean z102 = z3;
                        z4 = (!z2 || hw1Var.X7() || hw1Var.e == null || !ca7Var2.P3() || !ca7Var2.q4() || ca7Var2.Z2() || ca7Var2.o4() || ca7Var2.n4() || ca7Var2.k.media_unread || ca7Var2.F4() || ConnectionsManager.getInstance(hw1Var.getCurrentAccount()).getCurrentTime() - ca7Var2.k.date >= hw1Var.getMessagesController().n4.Y0.f() || (!ve2.n0(hw1Var.e) && ve2.T(hw1Var.e)) || (chatFull = hw1Var.s8) == null || chatFull.participants_count > hw1Var.getMessagesController().n4.X0.f() || (ca7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || hw1Var.g4 == 3 || !ca7Var2.z() || ve2.p0(hw1Var.e)) ? false : true;
                        if (hw1Var.e == null && !ca7Var2.O3() && ve2.p0(hw1Var.e) && ve2.A(hw1Var.getCurrentAccount(), hw1Var.e, 24)) {
                            tm0Var2 = tm0Var;
                            arrayList2 = arrayList;
                            long j2 = hw1Var.e.linked_monoforum_id;
                            ca7Var2.a1();
                        } else {
                            tm0Var2 = tm0Var;
                            arrayList2 = arrayList;
                        }
                        if (!z2 && hw1Var.e == null && hw1Var.h == null && (user = hw1Var.f) != null && !rjc.D(user) && !rjc.B(hw1Var.f) && !rjc.u(hw1Var.f)) {
                            user2 = hw1Var.f;
                            if (!user2.bot && !rjc.C(user2.id) && (((userFull = hw1Var.t8) == null || !userFull.read_dates_private) && !hw1Var.X7() && ca7Var2.P3() && ca7Var2.q4() && !ca7Var2.Z2() && !ca7Var2.o4() && !ca7Var2.n4() && !ca7Var2.k.media_unread && !ca7Var2.F4() && hw1Var.getConnectionsManager().getCurrentTime() - ca7Var2.k.date < hw1Var.getMessagesController().n4.Z0.f() && !(ca7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                                z5 = true;
                                TLRPC.User user32 = hw1Var.f;
                                boolean z11 = ((user32 == null && (rjc.B(user32) || rjc.u(hw1Var.f))) || hw1Var.X7() || !ca7Var2.Y2() || (ca7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                                ewb resourceProvider2 = hw1Var.getResourceProvider();
                                if (!z2 || z4) {
                                    q1c q1cVar72 = q1cVar3;
                                    qm1Var = qm1Var32;
                                    q1cVar4 = q1cVar72;
                                    z6 = true;
                                } else {
                                    q1c q1cVar8 = q1cVar3;
                                    qm1Var = qm1Var32;
                                    q1cVar4 = q1cVar8;
                                    z6 = false;
                                }
                                uz5 J2 = uz5.J(q1cVar4, resourceProvider2, null, z6);
                                if (z4) {
                                    nb7 nb7Var = new nb7(t1cVar3.getContext(), hw1Var.getCurrentAccount(), ca7Var2, hw1Var.e);
                                    FrameLayout frameLayout = new FrameLayout(t1cVar3.getContext());
                                    frameLayout.addView(nb7Var, b1f.c(36.0f, -1));
                                    uz5 M = J2.M();
                                    c8 c8Var = new c8(0, t1cVar3.a, t1cVar3.getContext(), true, false);
                                    c8Var.setItemHeight(44);
                                    ca7Var3 = ca7Var2;
                                    c8Var.k(jh6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
                                    c8Var.getTextView().setPadding(jh6.a0 ? 0 : am.M(40.0f), 0, jh6.a0 ? am.M(40.0f) : 0, 0);
                                    FrameLayout frameLayout2 = new FrameLayout(t1cVar3.getContext());
                                    LinearLayout linearLayout = new LinearLayout(t1cVar3.getContext());
                                    hxb.h(jwb.G8, ewbVar, linearLayout);
                                    linearLayout.setOrientation(1);
                                    hw1 hw1Var4 = hw1Var;
                                    ye9 a = nb7Var.a();
                                    frameLayout2.addView(c8Var);
                                    linearLayout.addView(frameLayout2);
                                    linearLayout.addView(new l8(t1cVar3.getContext(), ewbVar), b1f.o(-1, 8));
                                    frameLayout2.setOnClickListener(new vp8(J2, (byte) 1));
                                    tm0Var3 = tm0Var2;
                                    z7 = z102;
                                    qm1Var2 = qm1Var;
                                    arrayList3 = arrayList2;
                                    arrayList4 = arrayList62;
                                    p1c p1cVar = new p1c(t1cVar3, nb7Var, hw1Var4, a, linearLayout, J2, M);
                                    J2 = J2;
                                    t1cVar = t1cVar3;
                                    hw1Var2 = hw1Var4;
                                    nb7Var.setOnClickListener(p1cVar);
                                    linearLayout.addView(a, b1f.o(-1, -2));
                                    M.q(linearLayout);
                                    J2.q(frameLayout);
                                    J2.k();
                                } else {
                                    ca7Var3 = ca7Var2;
                                    t1cVar = t1cVar3;
                                    hw1Var2 = hw1Var;
                                    tm0Var3 = tm0Var2;
                                    z7 = z102;
                                    qm1Var2 = qm1Var;
                                    arrayList3 = arrayList2;
                                    arrayList4 = arrayList62;
                                    if (z5) {
                                        J2.r(new hb7(t1cVar.getContext(), 0, ca7Var3, new l1c(t1cVar, (byte) 0), t1cVar.a), b1f.o(-1, 36));
                                        J2.k();
                                    } else if (z11) {
                                        J2.r(new hb7(t1cVar.getContext(), 1, ca7Var3, new l1c(t1cVar, (byte) 2), t1cVar.a), b1f.o(-1, 36));
                                        J2.k();
                                    }
                                }
                                size = arrayList52.size();
                                for (i3 = 0; i3 < size; i3++) {
                                    J2.b(((Integer) arrayList52.get(i3)).intValue(), (CharSequence) arrayList3.get(i3), new o1c((Object) t1cVar, (Object) qm1Var2, ((Integer) arrayList4.get(i3)).intValue(), (byte) 0), false);
                                }
                                J2.W(jwb.r1(0.06f, jwb.w0(jwb.E8, ewbVar)));
                                J2.T(tm0Var3, o2e.k(ewbVar), false);
                                J2.b0();
                                ViewGroup viewGroup32 = J2.H;
                                t1cVar.T = viewGroup32;
                                viewGroup32.setPivotX(0.0f);
                                t1cVar.T.setPivotY(0.0f);
                                q1cVar6.addView(t1cVar.T, b1f.e(-2, -2, 51));
                                viewGroup = t1cVar.T;
                                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new cyb(t1cVar, (byte) 2));
                                    t1cVar.T.setOnTouchListener(new c7(t1cVar, (byte) 17));
                                }
                                if (z7) {
                                    hw1 hw1Var5 = hw1Var2;
                                    ec9 ec9Var = new ec9((hw1Var2.getUserConfig().e() > hw1Var2.a() ? 1 : (hw1Var2.getUserConfig().e() == hw1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, hw1Var2.getCurrentAccount(), t1cVar.a, t1cVar.getContext(), hw1Var5);
                                    ec9Var.a = true;
                                    ec9Var.setPadding(am.M(4.0f) + (jh6.a0 ? 0 : 24), am.M(4.0f), am.M(4.0f) + (jh6.a0 ? 24 : 0), am.M(22.0f));
                                    t1cVar2 = t1cVar;
                                    ca7 ca7Var6 = ca7Var3;
                                    ec9Var.setDelegate(new mga(t1cVar2, hw1Var5, ca7Var6, ec9Var, (byte) 17));
                                    t1cVar2.Q = ec9Var;
                                    q1cVar6.addView(ec9Var, b1f.e(-2, (int) ((ec9Var.getTopOffset() / am.p) + 52.0f + 22.0f), 51));
                                    z8 = true;
                                    ec9Var.m(ca7Var6, hw1Var5.s8, true);
                                    t1cVar2.Q.setTransitionProgress(1.0f);
                                } else {
                                    t1cVar2 = t1cVar;
                                    z8 = true;
                                }
                                t1cVar2.e();
                                t1cVar2.d0 = new av1(this, (byte) 5);
                                t1cVar2.show();
                                return z8;
                            }
                        }
                        z5 = false;
                        TLRPC.User user322 = hw1Var.f;
                        if (user322 == null) {
                        }
                        ewb resourceProvider22 = hw1Var.getResourceProvider();
                        if (z2) {
                        }
                        q1c q1cVar722 = q1cVar3;
                        qm1Var = qm1Var32;
                        q1cVar4 = q1cVar722;
                        z6 = true;
                        uz5 J22 = uz5.J(q1cVar4, resourceProvider22, null, z6);
                        if (z4) {
                        }
                        size = arrayList52.size();
                        while (i3 < size) {
                        }
                        J22.W(jwb.r1(0.06f, jwb.w0(jwb.E8, ewbVar)));
                        J22.T(tm0Var3, o2e.k(ewbVar), false);
                        J22.b0();
                        ViewGroup viewGroup322 = J22.H;
                        t1cVar.T = viewGroup322;
                        viewGroup322.setPivotX(0.0f);
                        t1cVar.T.setPivotY(0.0f);
                        q1cVar6.addView(t1cVar.T, b1f.e(-2, -2, 51));
                        viewGroup = t1cVar.T;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z7) {
                        }
                        t1cVar2.e();
                        t1cVar2.d0 = new av1(this, (byte) 5);
                        t1cVar2.show();
                        return z8;
                    }
                }
                hw1Var = hw1Var3;
                q1cVar2 = q1cVar;
                i2 = 51;
                I.W(jwb.r1(0.06f, jwb.w0(jwb.E8, ewbVar)));
                xm0 k22 = o2e.k(ewbVar);
                tm0Var = t1cVar3.G;
                I.T(tm0Var, k22, r102);
                I.b0();
                ViewGroup viewGroup222 = I.H;
                t1cVar3.R = viewGroup222;
                viewGroup222.setPivotX(0.0f);
                t1cVar3.R.setPivotY(0.0f);
                q1cVar6.addView(t1cVar3.R, b1f.e(-2, -2, i2));
                ArrayList arrayList522 = new ArrayList();
                arrayList = new ArrayList();
                ArrayList arrayList622 = new ArrayList();
                hw1Var.J6(ca7Var, arrayList522, arrayList, arrayList622);
                qm1 qm1Var322 = new qm1(hw1Var, b22);
                ca7Var2 = t1cVar3.H;
                ArrayList arrayList722 = hw1Var.getMediaDataController().n;
                if (hw1Var.z()) {
                }
                if (ca7Var2.l3()) {
                }
                boolean z1022 = z3;
                if (!z2) {
                }
                if (hw1Var.e == null) {
                }
                tm0Var2 = tm0Var;
                arrayList2 = arrayList;
                if (!z2) {
                    user2 = hw1Var.f;
                    if (!user2.bot) {
                        z5 = true;
                        TLRPC.User user3222 = hw1Var.f;
                        if (user3222 == null) {
                        }
                        ewb resourceProvider222 = hw1Var.getResourceProvider();
                        if (z2) {
                        }
                        q1c q1cVar7222 = q1cVar3;
                        qm1Var = qm1Var322;
                        q1cVar4 = q1cVar7222;
                        z6 = true;
                        uz5 J222 = uz5.J(q1cVar4, resourceProvider222, null, z6);
                        if (z4) {
                        }
                        size = arrayList522.size();
                        while (i3 < size) {
                        }
                        J222.W(jwb.r1(0.06f, jwb.w0(jwb.E8, ewbVar)));
                        J222.T(tm0Var3, o2e.k(ewbVar), false);
                        J222.b0();
                        ViewGroup viewGroup3222 = J222.H;
                        t1cVar.T = viewGroup3222;
                        viewGroup3222.setPivotX(0.0f);
                        t1cVar.T.setPivotY(0.0f);
                        q1cVar6.addView(t1cVar.T, b1f.e(-2, -2, 51));
                        viewGroup = t1cVar.T;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z7) {
                        }
                        t1cVar2.e();
                        t1cVar2.d0 = new av1(this, (byte) 5);
                        t1cVar2.show();
                        return z8;
                    }
                }
                z5 = false;
                TLRPC.User user32222 = hw1Var.f;
                if (user32222 == null) {
                }
                ewb resourceProvider2222 = hw1Var.getResourceProvider();
                if (z2) {
                }
                q1c q1cVar72222 = q1cVar3;
                qm1Var = qm1Var322;
                q1cVar4 = q1cVar72222;
                z6 = true;
                uz5 J2222 = uz5.J(q1cVar4, resourceProvider2222, null, z6);
                if (z4) {
                }
                size = arrayList522.size();
                while (i3 < size) {
                }
                J2222.W(jwb.r1(0.06f, jwb.w0(jwb.E8, ewbVar)));
                J2222.T(tm0Var3, o2e.k(ewbVar), false);
                J2222.b0();
                ViewGroup viewGroup32222 = J2222.H;
                t1cVar.T = viewGroup32222;
                viewGroup32222.setPivotX(0.0f);
                t1cVar.T.setPivotY(0.0f);
                q1cVar6.addView(t1cVar.T, b1f.e(-2, -2, 51));
                viewGroup = t1cVar.T;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z7) {
                }
                t1cVar2.e();
                t1cVar2.d0 = new av1(this, (byte) 5);
                t1cVar2.show();
                return z8;
            }
        }
        return false;
    }

    @Override // nd2
    public final boolean D1(an anVar) {
        TLRPC.InputStickerSet j1;
        int i;
        hw1 hw1Var = this.a;
        if (!hw1Var.getMessagesController().N3() && anVar != null && !anVar.standard) {
            long documentId = anVar.getDocumentId();
            TLRPC.Document document = anVar.document;
            if (document == null) {
                i = ((e) hw1Var).currentAccount;
                document = pm.e(i, documentId);
            }
            if (document != null && (j1 = ca7.j1(document)) != null) {
                rx6.d0(djc.t0).n0(j1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(j1);
                w04 w04Var = new w04(hw1Var, hw1Var.getParentActivity(), hw1Var.Ha, arrayList);
                o04 o04Var = w04Var.l1;
                o04Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(o04Var);
                o04Var.w = imageReceiver;
                if (o04Var.d) {
                    imageReceiver.I();
                }
                o04Var.x = true;
                o04Var.y.e(true, 1.0f);
                o04Var.w.Z(vs5.b(document), "140_140", vs5.c(gf4.x(document.thumbs, 90, false, null, false), document), "140_140", ur3.d(document.thumbs, jwb.m6, 0.2f, true), 0L, null, null, 0);
                o04Var.w.m0(7);
                ImageReceiver imageReceiver2 = o04Var.w;
                imageReceiver2.v0 = true;
                imageReceiver2.u0 = true;
                imageReceiver2.M(1);
                ImageReceiver imageReceiver3 = o04Var.w;
                imageReceiver3.x0 = true;
                imageReceiver3.p0(o04Var);
                boolean Y7 = hw1Var.Y7();
                w04Var.g0 = Y7;
                w04Var.h = Y7;
                hw1Var.showDialog(w04Var);
                return true;
            }
        }
        return false;
    }

    @Override // nd2
    public final void E(td2 td2Var, TLRPC.Document document, RectF rectF) {
        if (td2Var == null || document == null) {
            return;
        }
        hw1 hw1Var = this.a;
        if (hw1Var.getParentLayout() == null || !W1(td2Var)) {
            return;
        }
        boolean K3 = ca7.K3(document);
        td2Var.setScrimBlockBounds(rectF);
        uz5 K = uz5.K(hw1Var, td2Var);
        K.b(R.drawable.msg_download, jh6.M0(K3 ? 2131745567 : 2131745587, null), new wo1(this, td2Var, document, (byte) 5), false);
        K.p = new cv1(td2Var, rectF, (byte) 0);
        K.c0();
    }

    @Override // nd2
    public final void F(td2 td2Var) {
        ca7 messageObject = td2Var.getMessageObject();
        messageObject.k.summarizedOpen = !r1.summarizedOpen;
        messageObject.i6(true);
        hw1 hw1Var = this.a;
        hw1Var.getMessagesStorage().a2(ca7.B0(messageObject.k), messageObject.k);
        hw1Var.getMessagesController().l4.h(messageObject, true, false);
        e(td2Var, true, false, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x00ff, code lost:
    
        if (fi3.n(r5) != r8.l6) goto L77;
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
    @Override // nd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G(td2 td2Var, int i, float f, float f2, boolean z) {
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
        ca7 ca7Var;
        TLRPC.MessageReplyHeader messageReplyHeader6;
        TLRPC.MessageReplyHeader messageReplyHeader7;
        TLRPC.Message message3;
        TL_stories.StoryItem storyItem;
        a aVar;
        boolean b = b();
        hw1 hw1Var = this.a;
        if (!b && !z) {
            aVar = ((e) hw1Var).actionBar;
            if ((aVar.C() || hw1Var.c8()) && !hw1Var.w9.y(td2Var.getMessageObject())) {
                hw1Var.Sa(td2Var, f, f2, !td2Var.F2(f));
                return;
            }
            return;
        }
        if (rjc.B(hw1Var.f)) {
            d1(td2Var);
            return;
        }
        ca7 messageObject = td2Var.getMessageObject();
        if (messageObject != null) {
            if (messageObject.f4() && (storyItem = (message3 = messageObject.k).replyStory) != null) {
                if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    ku2.u(null, 2131744179, m41.b0(hw1Var), R.raw.story_bomb1, 36);
                    return;
                }
                storyItem.dialogId = fi3.n(message3.reply_to.peer);
                storyItem.messageId = messageObject.f1();
                storyItem.messageType = 3;
                cfb.b(storyItem, hw1Var.f);
                hw1Var.getOrCreateStoryViewer().J(hw1Var.getParentActivity(), storyItem, ueb.a(hw1Var.A0));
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
                long j2 = hw1Var.l6;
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
                                    j2 = fi3.n(peer2);
                                }
                                j = Long.MAX_VALUE;
                            } else {
                                TLRPC.Peer peer3 = messageFwdHeader.saved_from_peer;
                                if (peer3 != null) {
                                    j2 = fi3.n(peer3);
                                }
                                j = Long.MAX_VALUE;
                            }
                        }
                    } else {
                        if (!(peer instanceof TLRPC.TL_peerUser)) {
                            long n = fi3.n(peer);
                            z2 = true;
                            j = n;
                            str3 = str2;
                            M0 = j >= 0 ? hw1Var.getMessagesController().M0(Long.valueOf(-j)) : null;
                            if (j != Long.MAX_VALUE) {
                                boolean z3 = z2;
                                if (j == hw1Var.l6 || M0 == null || ve2.t0(M0) || (!M0.left && !M0.kicked)) {
                                    if (((j == hw1Var.l6 && (!ve2.c0(hw1Var.e) || !z3)) || j == Long.MAX_VALUE) && (hw1Var.g4 != 3 || ((ca7Var = messageObject.C) != null && ca7Var.Q1() == hw1Var.c()))) {
                                        int i2 = hw1Var.g4;
                                        if (i2 == 2 || i2 == 1) {
                                            hw1Var.p9.k(i);
                                            hw1Var.finishFragment();
                                            return;
                                        }
                                        if (bArr != 0) {
                                            hw1Var.k8 = bArr;
                                        } else if (num != null) {
                                            hw1Var.j8 = num;
                                        } else {
                                            TLRPC.Message message5 = messageObject.k;
                                            if (message5 != null && (messageReplyHeader5 = message5.reply_to) != null && messageReplyHeader5.quote) {
                                                hw1Var.g8 = true;
                                                hw1Var.i8 = messageReplyHeader5.quote_text;
                                                hw1Var.l8 = r9;
                                                hw1Var.f8 = true;
                                            }
                                        }
                                        ad7 ad7Var = new ad7((Object) this, i, (Object) messageObject, (Object) num, (Object) bArr, (byte) 10);
                                        if (!hw1Var.D0.O) {
                                            ad7Var.run();
                                            return;
                                        }
                                        hw1Var.G3 = false;
                                        hw1Var.Mb(false, true, false);
                                        hw1Var.qd(hw1Var.getMediaDataController().e0(), hw1Var.getMediaDataController().f1, hw1Var.getMediaDataController().k0());
                                        am.g3(ad7Var, 80L);
                                        return;
                                    }
                                    Integer num2 = num;
                                    byte[] bArr3 = bArr;
                                    if (LaunchActivity.I1 != null) {
                                        u11 u11Var = hw1Var.Cc;
                                        if (u11Var != null) {
                                            u11Var.a(false);
                                            hw1Var.Cc = null;
                                        }
                                        LaunchActivity launchActivity = LaunchActivity.I1;
                                        final ru ruVar = new ru(this, messageObject, td2Var);
                                        hw1Var.Cc = ruVar;
                                        int f1 = messageObject.f1();
                                        ArrayList arrayList = launchActivity.e0;
                                        if (j < 0 && (M02 = li7.s1(launchActivity.P).M0(Long.valueOf(-j))) != null && ve2.c0(M02)) {
                                            ruVar.d();
                                            final byte b2 = 0;
                                            launchActivity.l0(j, Integer.valueOf(i), str3, num2, bArr3, new Runnable() { // from class: g66
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b3 = b2;
                                                    ru ruVar2 = ruVar;
                                                    switch (b3) {
                                                        case 0:
                                                            String str5 = LaunchActivity.D1;
                                                            ruVar2.c(false);
                                                            break;
                                                        default:
                                                            String str6 = LaunchActivity.D1;
                                                            ruVar2.c(false);
                                                            break;
                                                    }
                                                }
                                            }, f1, r9);
                                            return;
                                        }
                                        String str5 = str3;
                                        int i3 = r9;
                                        ruVar.d();
                                        Bundle bundle = new Bundle();
                                        if (j >= 0) {
                                            bundle.putLong("user_id", j);
                                        } else {
                                            long j3 = -j;
                                            TLRPC.Chat M03 = li7.s1(launchActivity.P).M0(Long.valueOf(j3));
                                            if (M03 != null && M03.forum) {
                                                final byte b3 = 1;
                                                launchActivity.l0(j, Integer.valueOf(i), str5, num2, bArr3, new Runnable() { // from class: g66
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        byte b32 = b3;
                                                        ru ruVar2 = ruVar;
                                                        switch (b32) {
                                                            case 0:
                                                                String str52 = LaunchActivity.D1;
                                                                ruVar2.c(false);
                                                                break;
                                                            default:
                                                                String str6 = LaunchActivity.D1;
                                                                ruVar2.c(false);
                                                                break;
                                                        }
                                                    }
                                                }, f1, i3);
                                                return;
                                            }
                                            bundle.putLong("chat_id", j3);
                                        }
                                        bundle.putInt("message_id", i);
                                        e eVar = !arrayList.isEmpty() ? (e) j10.g(1, arrayList) : null;
                                        if (eVar == null || li7.s1(launchActivity.P).C(bundle, eVar, null, null)) {
                                            am.f3(new r56(launchActivity, bundle, bArr3, i, num2, str5, i3, j, ruVar, eVar));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            message2 = messageObject.k;
                            if (message2 != null || (messageReplyHeader4 = message2.reply_to) == null || TextUtils.isEmpty(messageReplyHeader4.quote_text) || !messageObject.c1 || messageObject.d1 || messageObject.R5()) {
                                TLRPC.Message message6 = messageObject.k;
                                m41.b0(hw1Var).Q(R.raw.error, 36, jh6.M0((message6 == null && (messageReplyHeader3 = message6.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? ve2.T(M0) ? 2131746090 : 2131746091 : 2131746089 : (M0 == null && M0.megagroup) ? 2131745912 : !ve2.T(M0) ? 2131745913 : 2131745914, null)).k(true);
                            } else {
                                messageObject.d1 = true;
                                hw1Var.bd(messageObject, true);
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
                    m41.b0(hw1Var).Q(R.raw.error, 36, jh6.M0((message62 == null && (messageReplyHeader3 = message62.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? ve2.T(M0) ? 2131746090 : 2131746091 : 2131746089 : (M0 == null && M0.megagroup) ? 2131745912 : !ve2.T(M0) ? 2131745913 : 2131745914, null)).k(true);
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
                m41.b0(hw1Var).Q(R.raw.error, 36, jh6.M0((message622 == null && (messageReplyHeader3 = message622.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? ve2.T(M0) ? 2131746090 : 2131746091 : 2131746089 : (M0 == null && M0.megagroup) ? 2131745912 : !ve2.T(M0) ? 2131745913 : 2131745914, null)).k(true);
            }
            num = Integer.valueOf(messageReplyHeader7.todo_item_id);
            str = null;
            str2 = str;
            bArr = str;
            long j22 = hw1Var.l6;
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
            m41.b0(hw1Var).Q(R.raw.error, 36, jh6.M0((message6222 == null && (messageReplyHeader3 = message6222.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? ve2.T(M0) ? 2131746090 : 2131746091 : 2131746089 : (M0 == null && M0.megagroup) ? 2131745912 : !ve2.T(M0) ? 2131745913 : 2131745914, null)).k(true);
        }
    }

    @Override // nd2
    public final boolean G0(td2 td2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        int i;
        int i2;
        boolean m3 = ca7.m3(td2Var.getMessageObject().k);
        hw1 hw1Var = this.a;
        if (m3) {
            TLRPC.Message message = td2Var.getMessageObject().k;
            long n = fi3.n(message != null ? message.from_id : null);
            m41 b0 = m41.b0(hw1Var);
            i2 = ((e) hw1Var).currentAccount;
            b0.Q(R.raw.passcode_lock_close, 36, am.V2(jh6.a0(null, null, 2131743659, fi3.k(i2, n)))).k(true);
            return false;
        }
        if (!td2Var.getMessageObject().q()) {
            TLRPC.Message message2 = td2Var.getMessageObject().k;
            long n2 = fi3.n(message2 != null ? message2.from_id : null);
            m41 b02 = m41.b0(hw1Var);
            i = ((e) hw1Var).currentAccount;
            b02.Q(R.raw.passcode_lock_close, 36, am.V2(jh6.a0(null, null, 2131743660, fi3.k(i, n2)))).k(true);
            return false;
        }
        if (!hw1Var.getUserConfig().p()) {
            m41.b0(hw1Var).Q(R.raw.star_premium_2, 36, am.Q2(jh6.M0(2131743636, null), -1, 2, new av1(this, (byte) 9), null)).k(true);
            return false;
        }
        final long M = ve2.M(hw1Var.e, hw1Var.s8, true);
        final ifa sendMessagesHelper = hw1Var.getSendMessagesHelper();
        final ca7 messageObject = td2Var.getMessageObject();
        sendMessagesHelper.getClass();
        if (messageObject == null) {
            return true;
        }
        final int hash = Objects.hash(Long.valueOf(ca7.B0(messageObject.k)), Integer.valueOf(messageObject.f1()), Integer.valueOf(todoItem.id));
        sendMessagesHelper.I.put(Integer.valueOf(hash), Boolean.valueOf(z));
        TLRPC.TL_messages_toggleTodoCompleted tL_messages_toggleTodoCompleted = new TLRPC.TL_messages_toggleTodoCompleted();
        tL_messages_toggleTodoCompleted.msg_id = messageObject.f1();
        tL_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().j1(ca7.B0(messageObject.k));
        if (z) {
            tL_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
        } else {
            tL_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
        }
        sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_toggleTodoCompleted, new RequestDelegate() { // from class: tea
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                ifa ifaVar = ifa.this;
                final boolean z2 = z;
                if (tL_error == null) {
                    final zk7 messagesStorage = ifaVar.getMessagesStorage();
                    ca7 ca7Var = messageObject;
                    final long B0 = ca7.B0(ca7Var.k);
                    final int f1 = ca7Var.f1();
                    final int i3 = todoItem.id;
                    final long e = messagesStorage.getUserConfig().e();
                    final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                    cr3 cr3Var = messagesStorage.a;
                    final long j = M;
                    cr3Var.b(new Runnable() { // from class: ek7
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
                            zk7 zk7Var = zk7.this;
                            long j2 = B0;
                            int i4 = f1;
                            long j3 = e;
                            long j4 = j;
                            int i5 = i3;
                            boolean z3 = z2;
                            int i6 = currentTime;
                            SQLiteCursor sQLiteCursor3 = null;
                            try {
                                sQLiteCursor = zk7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
                                try {
                                    if (sQLiteCursor.next() && (byteBufferValue2 = sQLiteCursor.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), true);
                                        TLdeserialize.readAttachPath(byteBufferValue2, j3);
                                        byteBufferValue2.reuse();
                                        sQLiteCursor.dispose();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                                            ca7.b6(zk7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia, i5, z3, i6);
                                            sQLitePreparedStatement = zk7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                                            try {
                                                sQLitePreparedStatement.requery();
                                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                                ca7.s5(TLdeserialize);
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
                                                    lf4.g(e, true);
                                                    if (sQLiteCursor != null) {
                                                        sQLiteCursor.dispose();
                                                        sQLiteCursor = null;
                                                    }
                                                    if (sQLitePreparedStatement2 != null) {
                                                        sQLitePreparedStatement2.dispose();
                                                        sQLitePreparedStatement3 = null;
                                                        if (zk7Var.u0(5, j2)) {
                                                        }
                                                    } else {
                                                        sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                                        if (zk7Var.u0(5, j2)) {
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
                                if (zk7Var.u0(5, j2)) {
                                    try {
                                        sQLiteCursor2 = sQLiteCursor;
                                        try {
                                            queryFinalized = zk7Var.b.queryFinalized("SELECT data FROM messages_topics WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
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
                                            lf4.g(e, true);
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
                                            ca7.b6(zk7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia2, i5, z3, i6);
                                            queryFinalized.dispose();
                                            try {
                                                SQLitePreparedStatement executeFast = zk7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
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
                                                        lf4.g(e, true);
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
                    ifaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                }
                am.f3(new b94((Object) ifaVar, hash, z2, (byte) 3));
            }
        });
        return true;
    }

    @Override // nd2
    public final void G1(td2 td2Var, TLObject tLObject, boolean z) {
        iq5 iq5Var;
        int i;
        int i2;
        iq5 iq5Var2;
        hw1 hw1Var = this.a;
        if (hw1Var.getParentActivity() == null || tLObject == null) {
            return;
        }
        iq5Var = ((e) hw1Var).parentLayout;
        if (iq5Var != null) {
            iq5Var2 = ((e) hw1Var).parentLayout;
            if (((ActionBarLayout) iq5Var2).v()) {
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
            if (ve2.V(z2 ? (TLRPC.Chat) tLObject : null)) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                i = ((e) hw1Var).currentAccount;
                long j = -chat.id;
                long j2 = chat.min ? 0L : chat.access_hash;
                i2 = ((e) hw1Var).currentAccount;
                qd4 qd4Var = new qd4(j, j2, 0, "open_channel", null, "channel_rec", null, nd4.g(i2), Utilities.b.nextLong());
                String i3 = nd4.i(i);
                if (i3 != null) {
                    nd4.e.postRunnable(new gd4(i3, qd4Var, b));
                }
            }
            hw1Var.presentFragment(new hw1(bundle));
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, hw1Var.getResourceProvider(), hw1Var.getParentActivity());
        hxb.h(jwb.G8, hw1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        c8 c8Var = new c8(hw1Var.getParentActivity(), false, false);
        c8Var.k(jh6.M0(2131747469, null), R.drawable.msg_channel, null);
        c8Var.setMinimumWidth(ru7.p2);
        c8Var.setOnClickListener(new u81(this, (byte) 10));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        c8 c8Var2 = new c8(hw1Var.getParentActivity(), false, false);
        c8Var2.k(jh6.M0(2131746320, null), R.drawable.msg_addbot, null);
        c8Var2.setMinimumWidth(ru7.p2);
        c8Var2.setOnClickListener(new c0(this, (TLRPC.Chat) tLObject, td2Var, (byte) 19));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
        hw1 hw1Var2 = new hw1(bundle);
        hw1Var2.ma = true;
        hw1Var.presentFragmentAsPreviewWithMenu(hw1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
        hw1Var.q5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v9, types: [org.telegram.tgnet.TLRPC$ChatParticipant] */
    /* JADX WARN: Type inference failed for: r8v0, types: [rv1] */
    @Override // nd2
    public final void H1(td2 td2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull N0;
        TLRPC.User currentUser = td2Var.getCurrentUser();
        hw1 hw1Var = this.a;
        if (!am.F1(hw1Var.getParentActivity()) || (chat = hw1Var.e) == null || currentUser == null || ve2.V(chat)) {
            return;
        }
        li7 messagesController = hw1Var.getMessagesController();
        long j = hw1Var.e.id;
        long j2 = currentUser.id;
        vn6 vn6Var = (vn6) messagesController.s1.f(j);
        if (vn6Var == null && (N0 = messagesController.N0(j)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j2) {
                    break;
                }
            }
        }
        chatParticipant = (TLObject) vn6Var.f(j2);
        d(td2Var, chatParticipant);
    }

    @Override // nd2
    public final void I0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        hw1 hw1Var = this.a;
        if (hw1Var.b8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) npb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (hw1Var.getParentActivity() != null) {
            if (hw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                ws1 ws1Var = hw1Var.a0;
                ca7 messageObject = td2Var.getMessageObject();
                ca7 messageObject2 = td2Var.getMessageObject();
                mr1 mr1Var = null;
                String str = tL_inlineButtonTypeUrl != null ? tL_inlineButtonTypeUrl.url : null;
                u11 u11Var = hw1Var.Cc;
                if (u11Var != null) {
                    u11Var.a(true);
                    hw1Var.Cc = null;
                }
                if (str == null || td2Var.getMessageObject() == null) {
                    hw1Var.Cc = null;
                } else {
                    mr1Var = new mr1(hw1Var, td2Var.getMessageObject().f1(), str, td2Var, (byte) 1);
                    hw1Var.Cc = mr1Var;
                }
                ws1Var.u0(keyboardButtonProto, messageObject, messageObject2, mr1Var);
            }
        }
    }

    @Override // nd2
    public final void I1(td2 td2Var) {
        ca7 messageObject = td2Var.getMessageObject();
        hw1 hw1Var = this.a;
        hw1Var.v5 = messageObject;
        hw1Var.D7();
    }

    @Override // nd2
    public final boolean J() {
        SparseArray[] sparseArrayArr = this.a.o6;
        return sparseArrayArr[1].size() + sparseArrayArr[0].size() > 0;
    }

    @Override // nd2
    public final ul8 J1() {
        return this.a.Za;
    }

    @Override // nd2
    public final void K0(td2 td2Var) {
        int i;
        int i2;
        is1 is1Var;
        ca7 primaryMessageObject = td2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.c3 = !primaryMessageObject.c3;
            primaryMessageObject.M1 = true;
            hw1 hw1Var = this.a;
            fs1 fs1Var = hw1Var.A0;
            if (fs1Var != null && (is1Var = hw1Var.C0) != null && is1Var.y < 0) {
                for (int childCount = fs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = hw1Var.A0.getChildAt(childCount);
                    hw1Var.A0.getClass();
                    i = RecyclerView.S(childAt);
                    if (i >= 0) {
                        if (!(childAt instanceof td2)) {
                            if (childAt instanceof mm1) {
                                i2 = hw1Var.i7(childAt);
                                break;
                            }
                        } else {
                            if (((td2) childAt).getCurrentMessagesGroup() == null) {
                                i2 = hw1Var.i7(childAt);
                                break;
                            }
                        }
                    }
                }
            }
            i = -1;
            i2 = 0;
            hw1Var.cd(primaryMessageObject, false);
            xl5 xl5Var = hw1Var.P1;
            if (xl5Var != null) {
                xl5Var.f(true);
            }
            if (i < 0 || td2Var.getCurrentMessagesGroup() != null) {
                return;
            }
            hw1Var.C0.g1(i, i2);
        }
    }

    @Override // nd2
    public final void K1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new im2(str2, str, false), 0, spannableString.length(), 33);
        am.g(spannableString);
        m41.b0(this.a).i(jh6.M0(2131751981, null)).j();
    }

    @Override // nd2
    public final void L(td2 td2Var, CharacterStyle characterStyle, boolean z) {
        z02 z02Var;
        hw1 hw1Var = this.a;
        if (!z && (z02Var = hw1Var.c4) != null) {
            z02Var.b(td2Var.getMessageObject(), characterStyle instanceof ngc ? "@" : (!(characterStyle instanceof URLSpan) || (characterStyle instanceof vr4)) ? null : ((URLSpan) characterStyle).getURL());
        }
        hw1Var.n6(characterStyle, z, td2Var.getMessageObject(), td2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[RETURN] */
    @Override // nd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L1(long j) {
        TLRPC.ChatFull N0;
        hw1 hw1Var = this.a;
        TLRPC.Chat chat = hw1Var.e;
        if (chat != null && !ve2.V(chat)) {
            li7 messagesController = hw1Var.getMessagesController();
            long j2 = hw1Var.e.id;
            if (j2 == j) {
                messagesController.getClass();
                return true;
            }
            vn6 vn6Var = (vn6) messagesController.s1.f(j2);
            if (vn6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
                for (int i = 0; i < N0.participants.participants.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                    if (chatParticipant.user_id == j) {
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            return true;
                        }
                    }
                }
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) vn6Var.f(j);
            if ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant instanceof TLRPC.TL_channelParticipantCreator)) {
            }
        }
        return false;
    }

    @Override // nd2
    public final boolean M() {
        hw1 hw1Var = this.a;
        return rjc.B(hw1Var.f) || rjc.D(hw1Var.f);
    }

    @Override // nd2
    public final void M1(td2 td2Var, cb8 cb8Var) {
        TLRPC.Message message;
        if (td2Var == null) {
            cb8Var.run();
            return;
        }
        ca7 messageObject = td2Var.getMessageObject();
        if (messageObject == null || ((messageObject.o4() && !messageObject.Z2()) || (message = messageObject.k) == null || message.rich_message == null)) {
            cb8Var.run();
        } else {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
        }
    }

    @Override // nd2
    public final int N() {
        return this.a.g4;
    }

    @Override // nd2
    public final void N0(td2 td2Var, float f, float f2) {
        this.a.Z5(td2Var, true, false, f, f2, false, false, false);
    }

    @Override // nd2
    public final void N1(td2 td2Var) {
        ca7 messageObject = td2Var.getMessageObject();
        if (messageObject == null || messageObject.D != 27) {
            return;
        }
        messageObject.a6();
        messageObject.M1 = true;
        td2Var.L1();
        td2Var.requestLayout();
        this.a.D0.M(messageObject, false, false);
    }

    @Override // nd2
    public final void O(td2 td2Var) {
        ca7 primaryMessageObject = td2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.cd(primaryMessageObject, false);
    }

    @Override // nd2
    public final String O0(td2 td2Var) {
        hw1 hw1Var;
        int i;
        if (td2Var.getMessageObject() == null || (i = (hw1Var = this.a).yc) == 0 || i != td2Var.getMessageObject().f1() || hw1Var.zc != 3) {
            return null;
        }
        return hw1Var.Bc;
    }

    @Override // nd2
    public final int P(td2 td2Var) {
        oo8 oo8Var;
        hw1 hw1Var = this.a;
        if (!hw1Var.Fd.f || (oo8Var = hw1Var.Od) == null || oo8Var.n != td2Var || oo8Var.a.getWidth() <= 0) {
            return 0;
        }
        return hw1Var.Od.a.getHeight();
    }

    @Override // nd2
    public final void P0(td2 td2Var) {
        float M;
        if (td2Var.getMessageObject().z3()) {
            T0();
            return;
        }
        hw1 hw1Var = this.a;
        if (hw1Var.A3 || hw1Var.A0 == null || hw1Var.getParentActivity() == null || hw1Var.fragmentView == null) {
            return;
        }
        if (hw1Var.J2 == null) {
            int indexOfChild = hw1Var.m1.indexOfChild(hw1Var.U);
            if (indexOfChild == -1) {
                return;
            }
            xl5 y4 = hw1Var.y4(250.0f, 3, indexOfChild + 1, false);
            hw1Var.J2 = y4;
            y4.u(jh6.M0(2131749059, null));
        }
        ca7 messageObject = td2Var.getMessageObject();
        if (messageObject != null) {
            TLRPC.User currentUser = td2Var.getCurrentUser();
            if (currentUser == null || currentUser.id != 0) {
                float M2 = am.M(22.0f);
                M = (messageObject.P3() || !td2Var.y9 || td2Var.j9 == null) ? M2 : am.M(20.0f) + M2;
            } else {
                M = (td2Var.getMeasuredHeight() - Math.max(0, td2Var.getBottom() - ((View) td2Var.getParent()).getMeasuredHeight())) - am.M(50.0f);
            }
            if (hw1Var.x7(td2Var, M) > am.M(80.0f)) {
                hw1Var.J2.x(hw1Var.w7(td2Var, td2Var.getForwardNameCenterX()), hw1Var.x7(td2Var, M) - am.M(4.0f), true);
            }
        }
    }

    @Override // nd2
    public final void Q(td2 td2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        hw1 hw1Var = this.a;
        if (hw1Var.getParentActivity() != null) {
            if (hw1Var.Aa == null) {
                h99 h99Var = new h99(hw1Var.getParentActivity());
                hw1Var.Aa = h99Var;
                hw1Var.m1.addView(h99Var, b1f.e(-1, -1, 48));
            }
            h99 h99Var2 = hw1Var.Aa;
            HashMap hashMap = h99Var2.a;
            ArrayList arrayList = h99Var2.c;
            arrayList.clear();
            int i = h99Var2.d;
            djc h = djc.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.W) {
                ArrayList arrayList2 = rx6.d0(i).j1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && li7.s1(i).X1(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = li7.s1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !fi3.B(j3)) {
                        if (fi3.D(dialog.id)) {
                            TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(dialog.id));
                            if (X1 != null && !rjc.v(X1) && !rjc.z(X1) && !rjc.C(X1.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-dialog.id));
                            if (M0 != null && !M0.forum && !ve2.r0(M0) && ((!M0.gigagroup || ve2.N(M0)) && (!ve2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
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
            String b = h99.b(td2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && fi3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                g99 g99Var = new g99(h99Var2, td2Var, arrayList5, new iz8(h99Var2, b, (byte) 23));
                g99Var.setBounds(0, 0, h99Var2.getMeasuredWidth(), h99Var2.getMeasuredHeight());
                g99Var.setCallback(h99Var2);
                if (hashMap.containsKey(b)) {
                    return;
                }
                hashMap.put(b, g99Var);
            }
        }
    }

    @Override // nd2
    public final qw1 R() {
        return this.a.Sc;
    }

    @Override // nd2
    public final boolean R1(ca7 ca7Var) {
        return !this.a.s.containsKey(ca7Var);
    }

    @Override // nd2
    public final void S(ca7 ca7Var) {
        this.a.s.put(ca7Var, Boolean.TRUE);
    }

    @Override // nd2
    public final boolean S0(td2 td2Var, TL_iv.PageBlock pageBlock) {
        ca7 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (td2Var != null && pageBlock != null) {
            hw1 hw1Var = this.a;
            if (hw1Var.getParentActivity() != null && (messageObject = td2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.y2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.y2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    qr9 qr9Var = (qr9) arrayList2.get(i);
                    if (qr9Var instanceof ds9) {
                        arrayList.add(((ds9) qr9Var).t0);
                    } else if (qr9Var instanceof ps9) {
                        arrayList.add(((ps9) qr9Var).t0);
                    } else if (qr9Var instanceof vr9) {
                        ArrayList arrayList3 = ((vr9) qr9Var).a0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((kr9) obj).b);
                        }
                    } else if (qr9Var instanceof hs9) {
                        ArrayList arrayList4 = ((hs9) qr9Var).a0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((kr9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.T1(null, hw1Var, null);
                    return r0.m1(null, null, null, null, null, null, null, indexOf, new yu1(hw1Var, arrayList), null, 0L, 0L, 0L, true, new xu1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override // nd2
    public final void T(td2 td2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        nr1 nr1Var;
        int i;
        jh7 jh7Var;
        ca7 messageObject = td2Var.getMessageObject();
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
                        TLRPC.TL_message P5 = hw1.P5(message);
                        if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                            P5.attachPath = tL_messageExtendedMedia.attachPath;
                        } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                            P5.attachPath = message.attachPath;
                        }
                        P5.media = tL_messageExtendedMedia.media;
                        P5.noforwards = true;
                        arrayList.add(new ca7(messageObject.K1, P5, false, true));
                    }
                }
                if (i2 <= -1 || arrayList.isEmpty()) {
                    return;
                }
                PhotoViewer r0 = PhotoViewer.r0();
                hw1 hw1Var = this.a;
                r0.T1(null, hw1Var, hw1Var.Ha);
                PhotoViewer.r0().n1(arrayList, i2, this.a.a(), 0L, 0L, this.a.kb);
                return;
            }
            return;
        }
        hw1 hw1Var2 = this.a;
        u11 u11Var = hw1Var2.Cc;
        if (u11Var != null) {
            u11Var.a(true);
            hw1Var2.Cc = null;
        }
        if (td2Var.getMessageObject() == null) {
            hw1Var2.Cc = null;
            nr1Var = null;
        } else {
            nr1Var = new nr1(hw1Var2, td2Var.getMessageObject().f1(), td2Var, b);
            hw1Var2.Cc = nr1Var;
        }
        i = ((e) this.a).currentAccount;
        o5b v = o5b.v(i, false);
        Objects.requireNonNull(nr1Var);
        jp1 jp1Var = new jp1(nr1Var, (byte) 10);
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        ewb F = o5b.F();
        if (messageObject == null || context == null) {
            jh7Var = null;
        } else {
            long B0 = ca7.B0(messageObject.k);
            int f1 = messageObject.f1();
            TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
            tL_inputInvoiceMessage.peer = li7.s1(v.a).j1(B0);
            tL_inputInvoiceMessage.msg_id = f1;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = fy0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
            jh7Var = new jh7(v, ConnectionsManager.getInstance(v.a).sendRequest(tL_payments_getPaymentForm, new jv0((Object) v, (Object) messageObject, (Object) tL_inputInvoiceMessage, (Object) jp1Var, (byte) 24)), (byte) 24);
        }
        if (jh7Var != null) {
            nr1Var.b = jh7Var;
            nr1Var.d();
        }
    }

    @Override // nd2
    public final void T0() {
        hw1 hw1Var = this.a;
        hw1Var.j6();
        UndoView undoView = hw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, hw1Var.l6, null);
    }

    @Override // nd2
    public final void T1(td2 td2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        a aVar;
        ca7 messageObject;
        if (chat == null) {
            return;
        }
        hw1 hw1Var = this.a;
        aVar = ((e) hw1Var).actionBar;
        if (aVar.C() || hw1Var.c8()) {
            hw1Var.Sa(td2Var, f, f2, true);
            return;
        }
        if (z || !chat.signature_profiles || (messageObject = td2Var.getMessageObject()) == null || ca7.B0(messageObject.k) == 1271266957) {
            i(td2Var, chat, i, z);
        } else {
            hw1Var.Fa(fi3.n(messageObject.k.from_id));
        }
    }

    @Override // nd2
    public final void U1(td2 td2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        hw1 hw1Var = this.a;
        hw1Var.getSendMessagesHelper().m0(true, td2Var.getMessageObject(), keyboardInlineButton, null, null, hw1Var);
    }

    @Override // nd2
    public final void V(td2 td2Var, TLRPC.User user, float f, float f2) {
        a aVar;
        hw1 hw1Var = this.a;
        aVar = ((e) hw1Var).actionBar;
        boolean z = true;
        if (aVar.C() || hw1Var.c8()) {
            hw1Var.Sa(td2Var, f, f2, true);
            return;
        }
        if (td2Var != null && td2Var.getMessageObject() != null && td2Var.getMessageObject().r4()) {
            u1(td2Var, 10);
            return;
        }
        if (!ve2.c0(hw1Var.e) && !hw1Var.k8()) {
            z = false;
        }
        m(user, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // nd2
    public final boolean V1(td2 td2Var, final TLRPC.User user) {
        char c;
        int i;
        gd0 b;
        int i2;
        at1 at1Var;
        zs1 zs1Var;
        final byte b2 = 0;
        if (!h()) {
            return false;
        }
        hw1 hw1Var = this.a;
        final byte b3 = 1;
        ?? r2 = (hw1Var.e == null || ((at1Var = hw1Var.d1) != null && at1Var.getVisibility() == 0) || ((zs1Var = hw1Var.T) != null && zs1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat = hw1Var.e;
        ?? r4 = (chat == null || !(hw1Var.s4 == 0 || hw1Var.x4) || (ve2.T(chat) && !hw1Var.e.megagroup)) ? 0 : 1;
        md0[] md0VarArr = new md0[r2 + 2 + r4];
        md0VarArr[0] = md0.d;
        md0VarArr[1] = md0.h;
        final byte b4 = 2;
        if (r2 != 0) {
            md0VarArr[2] = md0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            md0VarArr[c] = md0.r;
        }
        TLRPC.UserFull Y1 = hw1Var.getMessagesController().Y1(user.id);
        if (Y1 != null) {
            b = gd0.c(user, Y1, md0VarArr);
            if (!hl4.i(b)) {
                i2 = ((e) hw1Var).classGuid;
                b = gd0.b(user, i2, md0VarArr);
            }
        } else {
            i = ((e) hw1Var).classGuid;
            b = gd0.b(user, i, md0VarArr);
        }
        if (hl4.i(b)) {
            hl4.t().I((ViewGroup) hw1Var.fragmentView, hw1Var.Ha, b, new bf((Object) this, (Object) td2Var, (Object) user, (byte) 15));
            return true;
        }
        uz5 K = uz5.K(hw1Var, td2Var);
        K.b(R.drawable.msg_openprofile, jh6.M0(2131747444, null), new Runnable(this) { // from class: fv1
            public final /* synthetic */ rv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b2;
                TLRPC.User user2 = user;
                rv1 rv1Var = this.b;
                switch (b5) {
                    case 0:
                        rv1Var.m(user2, false);
                        break;
                    case 1:
                        rv1Var.c(user2);
                        break;
                    default:
                        rv1Var.a.Da(user2);
                        break;
                }
            }
        }, false);
        K.b(R.drawable.msg_discussion, jh6.M0(2131745251, null), new wo1(this, td2Var, user, (byte) 6), false);
        K.l(R.drawable.msg_mention, jh6.M0(2131748336, null), new Runnable(this) { // from class: fv1
            public final /* synthetic */ rv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b3;
                TLRPC.User user2 = user;
                rv1 rv1Var = this.b;
                switch (b5) {
                    case 0:
                        rv1Var.m(user2, false);
                        break;
                    case 1:
                        rv1Var.c(user2);
                        break;
                    default:
                        rv1Var.a.Da(user2);
                        break;
                }
            }
        }, r2);
        K.l(R.drawable.msg_search, jh6.M0(2131753744, null), new Runnable(this) { // from class: fv1
            public final /* synthetic */ rv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TLRPC.User user2 = user;
                rv1 rv1Var = this.b;
                switch (b5) {
                    case 0:
                        rv1Var.m(user2, false);
                        break;
                    case 1:
                        rv1Var.c(user2);
                        break;
                    default:
                        rv1Var.a.Da(user2);
                        break;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -am.M(48.0f));
        K.c0();
        return true;
    }

    @Override // nd2
    public final boolean W1(td2 td2Var) {
        ca7 messageObject = td2Var == null ? null : td2Var.getMessageObject();
        if (messageObject == null || messageObject.k == null) {
            return false;
        }
        hw1 hw1Var = this.a;
        return (hw1Var.g4 == 1 || hw1Var.a8() || messageObject.k.noforwards || messageObject.D == 29) ? false : true;
    }

    @Override // nd2
    public final void X(int i) {
        int i2;
        SpannableStringBuilder V2;
        int i3;
        byte b = 3;
        byte b2 = 2;
        byte b3 = 1;
        hw1 hw1Var = this.a;
        try {
            if (i == 0) {
                hw1Var.u5();
                st1 st1Var = hw1Var.O3;
                if (st1Var != null) {
                    st1Var.l(0L, 84, null, new av1(this, b3));
                    hw1Var.O3.performHapticFeedback(3, 2);
                    return;
                }
                return;
            }
            if (i == 1) {
                String x = jh6.x(hw1Var.getMessagesController().K3, true);
                if (hw1Var.getMessagesController().K3 > 0) {
                    i3 = ((e) hw1Var).currentAccount;
                    V2 = am.V2(jh6.G(abc.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) hw1Var).currentAccount;
                    V2 = am.V2(jh6.G(abc.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                m41.b0(hw1Var).G(R.raw.transcribe, 6, V2).k(true);
                hw1Var.fragmentView.performHapticFeedback(3, 2);
                return;
            }
            if (i == 2 || i == 3) {
                String x2 = jh6.x(hw1Var.getMessagesController().K3, true);
                m41 b0 = m41.b0(hw1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) am.V2(jh6.G(hw1Var.getMessagesController().J3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ").append(i == 2 ? am.Q2(jh6.M0(2131743542, null), -1, 0, new av1(this, b2), null) : hw1Var.getMessagesController().K3 <= 0 ? "" : am.Q2(jh6.a0(null, null, 2131743541, x2), -1, 0, new av1(this, b), null));
                b0.getClass();
                l31 l31Var = new l31(b0.X(), b0.c);
                l31Var.g(R.raw.transcribe, 36, 36, new String[0]);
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
                l31Var.b.setText(append);
                l31Var.b.setSingleLine(false);
                l31Var.b.setMaxLines(6);
                b0.b(l31Var, 7000).k(true);
                gy0.E.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override // nd2
    public final void X0(td2 td2Var) {
        hw1 hw1Var = this.a;
        if (!hw1Var.getMessagesController().h5()) {
            ce ceVar = new ce(3, null, hw1Var.getParentActivity());
            ceVar.r(200L);
            hw1Var.getMessagesController().R0(new qd(this, ceVar, td2Var, (byte) 11));
        } else {
            if (td2Var.getMessageObject() != null) {
                td2Var.getMessageObject().t2 = Boolean.FALSE;
            }
            td2Var.M3();
        }
    }

    @Override // nd2
    public final boolean Y() {
        return this.a.g4 == 0;
    }

    @Override // nd2
    public final void Y0(td2 td2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.p6(td2Var, reactionCount, z, f, f2);
    }

    @Override // nd2
    public final CharacterStyle Z(td2 td2Var) {
        hw1 hw1Var;
        int i;
        if (td2Var.getMessageObject() == null || (i = (hw1Var = this.a).yc) == 0 || i != td2Var.getMessageObject().f1() || hw1Var.zc != 1) {
            return null;
        }
        return hw1Var.Ac;
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        hw1 hw1Var = this.a;
        ws1 ws1Var = hw1Var.a0;
        if (ws1Var != null) {
            CharSequence fieldText = ws1Var.getFieldText();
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
            String K = ve2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                hw1Var.a0.setFieldText(spannableStringBuilder);
                am.g3(new av1(this, (byte) 6), 200L);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nd2
    public final void a2(td2 td2Var, float f, float f2) {
        ca7 messageObject = td2Var.getMessageObject();
        int i = messageObject.D;
        hw1 hw1Var = this.a;
        if (i != 16) {
            hw1Var.Z5(td2Var, true, false, f, f2, messageObject.J3(), false, false);
            return;
        }
        TLRPC.MessageAction messageAction = messageObject.k.action;
        int i2 = 0;
        if (!(messageAction instanceof TLRPC.TL_messageActionConferenceCall)) {
            TLRPC.User user = hw1Var.f;
            if (user != null) {
                boolean J4 = messageObject.J4();
                TLRPC.UserFull userFull = hw1Var.t8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                gtc.m(user, J4, i2, hw1Var.getParentActivity(), hw1Var.getMessagesController().Y1(hw1Var.f.id), hw1Var.getAccountInstance());
                return;
            }
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(Long.valueOf(hw1Var.a()));
        ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
        int size = arrayList.size();
        while (i2 < size) {
            TLRPC.Peer peer = arrayList.get(i2);
            i2++;
            hashSet.add(Long.valueOf(fi3.n(peer)));
        }
        TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
        tL_inputGroupCallInviteMessage.msg_id = messageObject.f1();
        ce ceVar = new ce(3, null, hw1Var.getParentActivity());
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallInviteMessage;
        getgroupcall.limit = hw1Var.getMessagesController().n4.G3.f();
        ceVar.setOnCancelListener(new pu0(this, hw1Var.getConnectionsManager().sendRequest(getgroupcall, new ro0((Object) this, (Object) ceVar, (Object) hashSet, (Object) tL_inputGroupCallInviteMessage, (Object) messageObject, (byte) 5)), (byte) 2));
        ceVar.r(600L);
    }

    @Override // nd2
    public final boolean b() {
        a aVar;
        a aVar2;
        boolean z;
        hw1 hw1Var = this.a;
        aVar = ((e) hw1Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) hw1Var).actionBar;
        if (aVar2.C() || hw1Var.c8()) {
            return false;
        }
        z = ((e) hw1Var).inPreviewMode;
        return !z;
    }

    @Override // nd2
    public final boolean b0() {
        boolean z;
        hw1 hw1Var = this.a;
        if (hw1Var.c8()) {
            return false;
        }
        z = ((e) hw1Var).inPreviewMode;
        return !z;
    }

    @Override // nd2
    public final void b1(td2 td2Var) {
        int i;
        sg2 sg2Var;
        x97 x97Var;
        int i2;
        hw1 hw1Var = this.a;
        h99 h99Var = hw1Var.Aa;
        if (h99Var != null) {
            HashMap hashMap = h99Var.a;
            g99 g99Var = (g99) hashMap.get(h99.b(td2Var));
            e41 e41Var = null;
            ca7 ca7Var = g99Var != null ? g99Var.F : null;
            g99 g99Var2 = (g99) hw1Var.Aa.a.get(h99.b(td2Var));
            long j = (g99Var2 == null || (i2 = g99Var2.S) == -1) ? 0L : g99Var2.x[i2].d;
            if (ca7Var != null && j != 0) {
                Activity parentActivity = hw1Var.getParentActivity();
                i = ((e) hw1Var).currentAccount;
                if (!ck.h(parentActivity, i, j, false)) {
                    ArrayList arrayList = (ca7Var.d1() == 0 || (x97Var = (x97) hw1Var.P6.f(ca7Var.d1())) == null) ? null : x97Var.d;
                    if (arrayList == null) {
                        arrayList = ah4.t(ca7Var);
                    }
                    boolean z = j == djc.h(djc.t0).n;
                    long j2 = j;
                    sg2 sg2Var2 = new sg2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        sg2Var2.run();
                        sg2Var = null;
                    } else {
                        sg2Var = sg2Var2;
                    }
                    e41Var = m41.v(hw1Var.getParentActivity(), hw1Var, null, 1, j2, 1, hw1Var.getThemedColor(jwb.uj), hw1Var.getThemedColor(jwb.wj), 5000, false, sg2Var);
                    e41Var.k = true;
                    e41Var.k(e41Var.e instanceof p31);
                }
            }
            g99 g99Var3 = (g99) hashMap.get(h99.b(td2Var));
            if (g99Var3 != null) {
                if (e41Var == null) {
                    g99Var3.S = -1;
                    g99Var3.d();
                    return;
                }
                i31 i31Var = e41Var.e;
                if (!(i31Var instanceof l31)) {
                    g99Var3.d();
                    return;
                }
                l31 l31Var = (l31) i31Var;
                g99Var3.X = l31Var;
                l31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = g99Var3.X.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new z(g99Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        hw1 hw1Var = this.a;
        ws1 ws1Var = hw1Var.a0;
        if (ws1Var != null) {
            CharSequence fieldText = ws1Var.getFieldText();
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
            String p = rjc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(ah4.o(rjc.k(user, false), " "));
                spannableString.setSpan(new ngc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            hw1Var.a0.setFieldText(spannableStringBuilder);
            am.g3(new av1(this, (byte) 7), 200L);
        }
    }

    @Override // nd2
    public final void c0(ca7 ca7Var) {
        if (ca7.L4(ca7Var.k)) {
            this.a.Fb(ca7Var, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(td2 td2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        ewb ewbVar;
        TLRPC.User currentUser = td2Var.getCurrentUser();
        hw1 hw1Var = this.a;
        hw1Var.getUserConfig().f();
        if (!am.F1(hw1Var.getParentActivity()) || (chat = hw1Var.e) == null || currentUser == null || ve2.V(chat)) {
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
                z = channelParticipant.promoted_by == hw1Var.getUserConfig().e();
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
                    z2 = channelParticipant2.promoted_by == hw1Var.getUserConfig().e();
                } else {
                    z2 = false;
                    z4 = false;
                }
                str2 = channelParticipant2.rank;
                z3 = z2;
                boolean z5 = z4;
                boolean z6 = b;
                Activity parentActivity = hw1Var.getParentActivity();
                i = ((e) hw1Var).currentAccount;
                long j = -hw1Var.e.id;
                ewbVar = ((e) hw1Var).resourceProvider;
                asb.b(parentActivity, i, j, currentUser, str2, z5, z6, z3, ewbVar);
            }
            if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                if (ve2.T(hw1Var.e)) {
                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                    hw1Var.getMessagesController();
                    tL_channels_getParticipant.channel = li7.i1(hw1Var.e);
                    tL_channels_getParticipant.participant = hw1Var.getMessagesController().j1(currentUser.id);
                    hw1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new sc(b), new og2((Object) this, (Object) td2Var, (byte) 7));
                    return;
                }
                return;
            }
            if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                z = false;
                b = 1;
            } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                z = ((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == hw1Var.getUserConfig().e();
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
        Activity parentActivity2 = hw1Var.getParentActivity();
        i = ((e) hw1Var).currentAccount;
        long j2 = -hw1Var.e.id;
        ewbVar = ((e) hw1Var).resourceProvider;
        asb.b(parentActivity2, i, j2, currentUser, str2, z52, z62, z3, ewbVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x010b, code lost:
    
        if (r1.noforwards == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0117, code lost:
    
        if (ve2.t0(r1) != false) goto L82;
     */
    @Override // nd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d1(td2 td2Var) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        int i;
        TLRPC.MessageFwdHeader messageFwdHeader;
        int i2;
        TLRPC.Message message2;
        int i3;
        TLRPC.Peer peer;
        x97 x97Var;
        int i4;
        hw1 hw1Var = this.a;
        if (hw1Var.getParentActivity() == null) {
            return;
        }
        r9c r9cVar = hw1Var.g2;
        boolean z = true;
        if (r9cVar != null && hw1Var.s4 == 0 && (td2Var.n6 || td2Var.o6)) {
            r9cVar.k(td2Var.getMessageObject().Z1(), true);
            return;
        }
        if (hw1Var.getMessagesController().x2()) {
            i4 = ((e) hw1Var).currentAccount;
            i5.b(i4);
            return;
        }
        ws1 ws1Var = hw1Var.a0;
        if (ws1Var != null) {
            ws1Var.V();
        }
        ca7 messageObject = td2Var.getMessageObject();
        int i5 = hw1Var.g4;
        if (i5 == 2) {
            hw1Var.p9.k(messageObject.f1());
            hw1Var.finishFragment();
            return;
        }
        if (i5 == 3 || ((i5 == 7 && hw1Var.d4 == 2) || !((!rjc.B(hw1Var.f) && !rjc.D(hw1Var.f)) || (messageFwdHeader = messageObject.k.fwd_from) == null || messageFwdHeader.saved_from_peer == null))) {
            if (rjc.B(hw1Var.f) && (messageReplyHeader = (message = messageObject.k).reply_to) != null && (i = messageReplyHeader.reply_to_top_id) != 0) {
                hw1Var.qa(messageReplyHeader.reply_to_peer_id.channel_id, null, i, 0L, -1, message.fwd_from.saved_from_msg_id, messageObject);
                return;
            } else if (hw1Var.g4 == 7 && hw1Var.d4 == 2) {
                hw1Var.va(messageObject);
                return;
            } else {
                hw1Var.wa(messageObject);
                return;
            }
        }
        ArrayList arrayList = (messageObject.d1() == 0 || (x97Var = (x97) hw1Var.P6.f(messageObject.d1())) == null) ? null : x97Var.d;
        if (arrayList == null) {
            arrayList = ah4.t(messageObject);
        }
        if (hw1Var.getMessagesController().l5()) {
            int i6 = messageObject.K1;
            if (!messageObject.r4() && (((message2 = messageObject.k) == null || !message2.noforwards) && (i3 = messageObject.D) != 17 && i3 != 12)) {
                long B0 = ca7.B0(message2);
                TLRPC.Chat M0 = li7.s1(i6).M0(Long.valueOf(-B0));
                if (M0 == null || !M0.noforwards) {
                    if (B0 >= 0 || !ve2.V(M0)) {
                        TLRPC.MessageFwdHeader messageFwdHeader2 = messageObject.k.fwd_from;
                        if (messageFwdHeader2 != null && (peer = messageFwdHeader2.from_id) != null && (messageFwdHeader2.flags & 4) != 0) {
                            long n = fi3.n(peer);
                            TLRPC.Chat M02 = li7.s1(i6).M0(Long.valueOf(-n));
                            if (n < 0) {
                                if (M02 != null) {
                                }
                                if (ve2.V(M02)) {
                                }
                            }
                        }
                    }
                    boolean z2 = z;
                    hw1Var.showDialog(new lv1(this, hw1Var.getParentActivity(), hw1Var, arrayList, ve2.T(hw1Var.e), z2, hw1Var.Ha, z2, messageObject));
                    Activity parentActivity = hw1Var.getParentActivity();
                    i2 = ((e) hw1Var).classGuid;
                    am.j3(parentActivity, i2);
                    hw1Var.fragmentView.requestLayout();
                }
            }
        }
        z = false;
        boolean z22 = z;
        hw1Var.showDialog(new lv1(this, hw1Var.getParentActivity(), hw1Var, arrayList, ve2.T(hw1Var.e), z22, hw1Var.Ha, z22, messageObject));
        Activity parentActivity2 = hw1Var.getParentActivity();
        i2 = ((e) hw1Var).classGuid;
        am.j3(parentActivity2, i2);
        hw1Var.fragmentView.requestLayout();
    }

    @Override // nd2
    public final void d2() {
        this.a.Q7();
    }

    public final void e(td2 td2Var, boolean z, boolean z2, boolean z3) {
        ca7 primaryMessageObject;
        int i;
        int i2;
        is1 is1Var;
        if (td2Var == null || (primaryMessageObject = td2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        hw1 hw1Var = this.a;
        fs1 fs1Var = hw1Var.A0;
        if (fs1Var != null && (is1Var = hw1Var.C0) != null && is1Var.y < 0) {
            for (int childCount = fs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = hw1Var.A0.getChildAt(childCount);
                hw1Var.A0.getClass();
                i = RecyclerView.S(childAt);
                if (i >= 0) {
                    if (!(childAt instanceof td2)) {
                        if (childAt instanceof mm1) {
                            i2 = hw1Var.i7(childAt);
                            break;
                        }
                    } else {
                        if (((td2) childAt).getCurrentMessagesGroup() == null) {
                            i2 = hw1Var.i7(childAt);
                            break;
                        }
                    }
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && td2Var.getCurrentMessagesGroup() == null) {
            is1 is1Var2 = hw1Var.C0;
            if (z3) {
                hw1Var.A0.getClass();
                is1Var2.h1(RecyclerView.S(td2Var), td2Var.getTop() - ((int) hw1Var.R9), false);
            } else {
                is1Var2.g1(i, i2);
            }
        }
        hw1Var.c1 = z2;
        hw1Var.cd(primaryMessageObject, false);
        hw1Var.c1 = false;
    }

    @Override // nd2
    public final void e2(td2 td2Var) {
        hw1 hw1Var = this.a;
        hw1Var.ab.k(td2Var, hw1Var, true);
        hw1Var.A0.N0(false);
    }

    @Override // nd2, jm1
    public final boolean f() {
        return false;
    }

    @Override // nd2
    public final void f0(String str) {
        hw1 hw1Var = this.a;
        at1 at1Var = hw1Var.d1;
        if (at1Var == null || at1Var.getVisibility() != 0) {
            zs1 zs1Var = hw1Var.T;
            if ((zs1Var == null || zs1Var.getVisibility() != 0) && hw1Var.a0 != null && str != null && str.length() > 0) {
                hw1Var.a0.setFieldText("@" + str + " ");
                hw1Var.a0.n1();
            }
        }
    }

    @Override // nd2
    public final void f1(td2 td2Var, ArrayList arrayList, int i, int i2, int i3) {
        ca7 messageObject = td2Var.getMessageObject();
        if (messageObject != null) {
            int a = eq8.a(messageObject);
            boolean a2 = h2e.a(a, 7);
            hw1 hw1Var = this.a;
            if (a2) {
                m41.b0(hw1Var).Q(R.raw.e_hand_2, 36, eq8.b(a, messageObject)).j();
                return;
            }
            if (i < 0 && !arrayList.isEmpty()) {
                hw1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                td2Var.b0(true);
                return;
            }
            if (hw1Var.getParentActivity() != null) {
                if (hw1Var.C2 == null) {
                    int indexOfChild = hw1Var.m1.indexOfChild(hw1Var.U);
                    if (indexOfChild == -1) {
                        return;
                    }
                    xl5 y4 = hw1Var.y4(250.0f, 3, indexOfChild + 1, false);
                    hw1Var.C2 = y4;
                    y4.v0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<sd2> pollButtons = td2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        sd2 sd2Var = pollButtons.get(i4);
                        float y = ((td2Var.getY() + sd2Var.b) - am.M(4.0f)) - hw1Var.R9;
                        hw1Var.F2 = am.M(13.3f) + sd2Var.a;
                        int A = j10.A(6.0f, sd2Var.b, i3);
                        hw1Var.G2 = A;
                        if (y > 0.0f) {
                            i2 = hw1Var.F2;
                            i3 = A;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        hw1Var.A0.A0(0, (int) f, null);
                        hw1Var.E2 = td2Var;
                        return;
                    }
                }
                hw1Var.sc(td2Var, i, i2, i3);
            }
        }
    }

    @Override // nd2
    public final void g() {
        org.telegram.messenger.a.t();
        boolean z = o21.a;
        org.telegram.messenger.a.q();
        v11.u(this.a.getParentActivity(), o21.g);
    }

    @Override // nd2
    public final void g0(td2 td2Var, int i) {
        boolean z = td2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        hw1 hw1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) td2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (hw1Var.l6 != j) {
                hw1Var.presentFragment(hw1.ha(j));
            } else {
                hw1Var.p1.e(false, false);
            }
        }
        if (td2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            hw1Var.presentFragment(ProfileActivity.b3(((TLRPC.TL_messageMediaGiveawayResults) td2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    public final boolean h() {
        hw1 hw1Var = this.a;
        if (rjc.D(hw1Var.f)) {
            return true;
        }
        TLRPC.Chat chat = hw1Var.e;
        if (chat != null) {
            return !ve2.T(chat) || hw1Var.e.megagroup;
        }
        return false;
    }

    @Override // nd2
    public final void h2(td2 td2Var, boolean z, boolean z2) {
        e(td2Var, z, true, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(td2 td2Var, TLRPC.Chat chat, int i, boolean z) {
        int i2;
        nr1 nr1Var;
        nr1 nr1Var2;
        qd4 qd4Var;
        hw1 hw1Var = this.a;
        TLRPC.Chat chat2 = hw1Var.e;
        if (chat2 != null) {
            long j = chat.id;
            long j2 = chat2.id;
            if (j == j2) {
                as1 as1Var = hw1Var.p1;
                if (as1Var != null && i == 0) {
                    as1Var.e(false, false);
                    return;
                } else {
                    if (td2Var.getMessageObject() != null) {
                        hw1Var.k(i, td2Var.getMessageObject().f1(), true, 0, false, 0);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            if (j == j2 && !hw1Var.k8()) {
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
        z02 z02Var = hw1Var.c4;
        if (z02Var != null) {
            ca7 messageObject = td2Var.getMessageObject();
            TLRPC.MessageFwdHeader messageFwdHeader = (messageObject == null || messageObject.f1() <= 0) ? null : messageObject.k.fwd_from;
            if (messageFwdHeader != null) {
                TLRPC.Peer peer = messageFwdHeader.from_id;
                if ((peer instanceof TLRPC.TL_peerChannel) && peer.channel_id == chat.id) {
                    int currentAccount = z02Var.r.getCurrentAccount();
                    String str = z02Var.y;
                    long B0 = ca7.B0(messageObject.k);
                    int f1 = messageObject.f1();
                    long j3 = chat.id;
                    int i3 = messageFwdHeader.channel_post;
                    int g = nd4.g(currentAccount);
                    long nextLong = Utilities.b.nextLong();
                    if (str.equals("saved")) {
                        qd4Var = null;
                    } else {
                        qd4Var = new qd4(-j3, 0L, i3, "open_channel", null, str, null, g, nextLong);
                        qd4Var.k = B0;
                        qd4Var.l = f1;
                    }
                    if (qd4Var != null) {
                        jj2 jj2Var = nd4.g;
                        ae aeVar = new ae(currentAccount, (Object) qd4Var, (byte) 25);
                        jj2Var.b = bundle;
                        jj2Var.c = aeVar;
                    }
                }
            }
        }
        if (z) {
            u11 u11Var = hw1Var.Cc;
            if (u11Var != null) {
                u11Var.a(true);
                hw1Var.Cc = null;
            }
            if (td2Var != null && td2Var.getMessageObject() != null) {
                nr1Var2 = new nr1(hw1Var, td2Var.getMessageObject().f1(), td2Var, (byte) 0);
                hw1Var.Cc = nr1Var2;
                if (hw1Var.getMessagesController().C(bundle, hw1Var, td2Var.getMessageObject(), nr1Var2)) {
                    return;
                }
                hw1 hw1Var2 = new hw1(bundle);
                if (nr1Var2 == null || i2 == 0) {
                    hw1Var.presentFragment(hw1Var2);
                    return;
                }
                nr1 nr1Var3 = nr1Var2;
                am.g3(new ad7((Object) this, (Object) nr1Var3, (Object) chat, i2, (Object) hw1Var2, (byte) 9), 5000L);
                nr1Var3.d();
                return;
            }
            nr1Var = null;
            hw1Var.Cc = null;
        } else {
            nr1Var = null;
        }
        nr1Var2 = nr1Var;
        if (hw1Var.getMessagesController().C(bundle, hw1Var, td2Var.getMessageObject(), nr1Var2)) {
        }
    }

    @Override // nd2
    public final void i0(td2 td2Var) {
        ca7 messageObject = td2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader == null || TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            return;
        }
        String N0 = jh6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
        if (TextUtils.isEmpty(N0)) {
            N0 = jh6.M0(2131746252, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
        ca7.d(spannableStringBuilder, false);
        x97 currentMessagesGroup = td2Var.getCurrentMessagesGroup();
        hw1 hw1Var = this.a;
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.e;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if ((((u97) arrayList.get(i)).l & 1) != 0) {
                    ca7 ca7Var = (ca7) currentMessagesGroup.d.get(i);
                    if (ca7Var != messageObject) {
                        int childCount = hw1Var.A0.getChildCount();
                        for (int i2 = 0; i2 < childCount; i2++) {
                            View childAt = hw1Var.A0.getChildAt(i2);
                            if (childAt instanceof td2) {
                                td2 td2Var2 = (td2) childAt;
                                if (ca7Var.T(td2Var2.getMessageObject())) {
                                    td2Var = td2Var2;
                                }
                            }
                        }
                        messageObject = ca7Var;
                    }
                } else {
                    i++;
                }
            }
        }
        hw1Var.nc(messageObject, spannableStringBuilder, 1);
        td2Var.L3(1, false, true);
    }

    @Override // nd2
    public final boolean i2(int i) {
        boolean z;
        iq5 iq5Var;
        iq5 iq5Var2;
        if (i != 16 && i != R.id.acc_action_small_button && i != R.id.acc_action_msg_options) {
            return false;
        }
        hw1 hw1Var = this.a;
        z = ((e) hw1Var).inPreviewMode;
        if (!z || !hw1Var.ma) {
            return !b();
        }
        iq5Var = ((e) hw1Var).parentLayout;
        if (iq5Var != null) {
            iq5Var2 = ((e) hw1Var).parentLayout;
            ((ActionBarLayout) iq5Var2).o();
        }
        return true;
    }

    public final void j(td2 td2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, td2Var.getMessageObject(), null)) {
                eVar.presentFragment(new hw1(bundle));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    @Override // nd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j0(td2 td2Var, boolean z) {
        ca7 messageObject;
        x97 currentMessagesGroup = td2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (ca7) arrayList.get(0);
                if (messageObject != null) {
                    hw1 hw1Var = this.a;
                    boolean z2 = !hw1Var.rd && messageObject.f1() == hw1Var.qd;
                    if (!z) {
                        return z2;
                    }
                    if (z2 && System.currentTimeMillis() - hw1Var.sd > 1000) {
                        return true;
                    }
                }
                return false;
            }
        }
        messageObject = td2Var.getMessageObject();
        if (messageObject != null) {
        }
        return false;
    }

    @Override // nd2
    public final void j1(td2 td2Var, float f, float f2) {
        g99 g99Var;
        h99 h99Var = this.a.Aa;
        if (h99Var == null || (g99Var = (g99) h99Var.a.get(h99.b(td2Var))) == null) {
            return;
        }
        d99[] d99VarArr = g99Var.x;
        RectF rectF = g99Var.r;
        if (g99Var.N) {
            float f3 = (f - rectF.left) + g99Var.V;
            float f4 = (f2 - rectF.top) + g99Var.W;
            int b = (((float) (-am.M(37.0f))) >= f4 || f4 >= rectF.height()) ? -1 : i2f.b((int) Math.floor((f3 - (am.M(9.0f) - (am.M(11.0f) / 2.0f))) / am.M(53.0f)), 0, d99VarArr.length - 1);
            if (g99Var.S != b) {
                g99Var.a.performHapticFeedback(3, 1);
                g99Var.S = b;
                int i = 0;
                while (i < d99VarArr.length) {
                    d99 d99Var = d99VarArr[i];
                    boolean z = b == i;
                    if (d99Var.p != z) {
                        ValueAnimator valueAnimator = d99Var.n;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        d99Var.p = z;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(d99Var.o, z ? 1.0f : 0.0f);
                        d99Var.n = ofFloat;
                        ofFloat.setDuration(180L);
                        d99Var.n.addUpdateListener(d99Var);
                        d99Var.n.setInterpolator(f99.a);
                        d99Var.n.start();
                    }
                    d99 d99Var2 = d99VarArr[i];
                    boolean z2 = b == i || b == -1;
                    if (d99Var2.m != z2) {
                        ValueAnimator valueAnimator2 = d99Var2.k;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        d99Var2.m = z2;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(d99Var2.l, z2 ? 1.0f : 0.0f);
                        d99Var2.k = ofFloat2;
                        ofFloat2.setDuration(180L);
                        d99Var2.k.addUpdateListener(d99Var2);
                        d99Var2.k.setInterpolator(f99.a);
                        d99Var2.k.start();
                    }
                    i++;
                }
            }
        }
    }

    @Override // nd2
    public final boolean j2(td2 td2Var, ca7 ca7Var) {
        long j;
        ViewGroup viewGroup;
        int i;
        y5a y5aVar;
        xl5 xl5Var;
        z02 z02Var;
        boolean z;
        long j2;
        z02 z02Var2;
        if (ca7Var.S4() || ca7Var.g4()) {
            z5a z5aVar = this.a.Ca;
            if (z5aVar == null || z5aVar.c0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!ca7Var.P3()) {
                            m41.b0(this.a).w(R.drawable.tooltip_sound, jh6.M0(2131743084, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.Ca = new z5a(this.a.getParentActivity());
                z5a z5aVar2 = this.a.Ca;
                on1 Fb = !ca7Var.P3() ? this.a.Fb(ca7Var, true) : null;
                sg2 Eb = !ca7Var.P3() ? this.a.Eb(ca7Var) : null;
                Activity activity = z5aVar2.a;
                x5a x5aVar = z5aVar2.c;
                z5aVar2.Y = Fb;
                z5aVar2.Z = Eb;
                y5a y5aVar2 = z5aVar2.O;
                if (y5aVar2 != null) {
                    x5aVar.removeView(y5aVar2);
                    z5aVar2.O = null;
                }
                z5aVar2.P = td2Var;
                ca7 messageObject = td2Var.getMessageObject();
                z5aVar2.N = messageObject;
                z5aVar2.T = messageObject != null && messageObject.h4();
                td2 td2Var2 = z5aVar2.P;
                z5aVar2.M = td2Var2 != null ? td2Var2.getResourcesProvider() : null;
                if (z5aVar2.P != null) {
                    z5aVar2.U = 0.0f;
                    z5aVar2.V = td2Var.h;
                    if (td2Var.getParent() instanceof View) {
                        View view = (View) td2Var.getParent();
                        z5aVar2.U = view.getY() + z5aVar2.U;
                        z5aVar2.V = view.getY() + z5aVar2.V;
                    }
                    int width = z5aVar2.P.getWidth();
                    int height = z5aVar2.P.getHeight();
                    if (z5aVar2.T) {
                        height = Math.min(am.M(360.0f), Math.min(width, am.q.y));
                    }
                    z5aVar2.L = height - z5aVar2.P.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / am.p);
                    j = 0;
                    int i2 = height;
                    viewGroup = x5aVar;
                    y5a y5aVar3 = new y5a(z5aVar2, z5aVar2.getContext(), djc.t0, z5aVar2.P.getResourcesProvider(), width, i2);
                    z5aVar2.O = y5aVar3;
                    z5aVar2.P.u0(y5aVar3);
                    z5aVar2.O.t0(z5aVar2.P);
                    z5aVar2.O.setDelegate(new rrf((byte) 25));
                    y5a y5aVar4 = z5aVar2.O;
                    ca7 ca7Var2 = z5aVar2.N;
                    x97 currentMessagesGroup = z5aVar2.P.getCurrentMessagesGroup();
                    td2 td2Var3 = z5aVar2.P;
                    y5aVar4.A3(ca7Var2, currentMessagesGroup, td2Var3.F, td2Var3.E, false, false);
                    if (!z5aVar2.T) {
                        w50 w50Var = new w50();
                        z5aVar2.W = w50Var;
                        y5a y5aVar5 = z5aVar2.O;
                        w50Var.i = y5aVar5;
                        y5aVar5.Nc = w50Var;
                        if (y5aVar5.getSeekBarWaveform() != null) {
                            o6a seekBarWaveform = z5aVar2.O.getSeekBarWaveform();
                            seekBarWaveform.L = z5aVar2.s;
                            td2 td2Var4 = seekBarWaveform.n;
                            if (td2Var4 != null) {
                                td2Var4.invalidate();
                            }
                        }
                    }
                    z5aVar2.I = false;
                    viewGroup.addView(z5aVar2.O, new FrameLayout.LayoutParams(z5aVar2.P.getWidth(), i2, 17));
                    i = ceil;
                } else {
                    j = 0;
                    viewGroup = x5aVar;
                    i = 360;
                }
                TextureView textureView = z5aVar2.Q;
                if (textureView != null) {
                    viewGroup.removeView(textureView);
                    z5aVar2.Q = null;
                }
                if (z5aVar2.T) {
                    z5aVar2.R = false;
                    TextureView textureView2 = new TextureView(activity);
                    z5aVar2.Q = textureView2;
                    viewGroup.addView(textureView2, 0, b1f.c(i, i));
                }
                tnc tncVar = MediaController.y().j0;
                if (tncVar != null) {
                    tncVar.f0();
                }
                tnc tncVar2 = z5aVar2.x;
                if (tncVar2 != null) {
                    tncVar2.f0();
                    z5aVar2.x.l0();
                    z5aVar2.x = null;
                }
                td2 td2Var5 = z5aVar2.P;
                if (td2Var5 != null && td2Var5.getMessageObject() != null) {
                    gf4.H(z5aVar2.P.getMessageObject().K1);
                    File K = gf4.K(z5aVar2.P.getMessageObject().F0());
                    if (K != null && !K.exists()) {
                        K = new File(K.getPath() + ".enc");
                    }
                    if (K == null || !K.exists()) {
                        gf4.H(z5aVar2.P.getMessageObject().K1);
                        K = gf4.O(z5aVar2.P.getMessageObject().k, false, true);
                        if (K != null && !K.exists()) {
                            K = new File(K.getPath() + ".enc");
                        }
                    }
                    if ((K == null || !K.exists()) && z5aVar2.P.getMessageObject().k.attachPath != null) {
                        K = new File(z5aVar2.P.getMessageObject().k.attachPath);
                    }
                    if (K != null && K.exists()) {
                        tnc tncVar3 = new tnc();
                        z5aVar2.x = tncVar3;
                        tncVar3.K = new q79(z5aVar2, (byte) 10);
                        if (z5aVar2.W != null) {
                            tncVar3.L = new tf8(z5aVar2, (byte) 18);
                        }
                        if (z5aVar2.T) {
                            tncVar3.z0(z5aVar2.Q);
                        }
                        z5aVar2.x.i0(Uri.fromFile(K), "other");
                        z5aVar2.x.g0();
                        mv3 mv3Var = z5aVar2.F;
                        if (mv3Var != null) {
                            mv3Var.s = z5aVar2.x;
                            mv3Var.a();
                        }
                    }
                    hw1 hw1Var = this.a;
                    hw1Var.showDialog(hw1Var.Ca);
                    return false;
                }
                xl5 xl5Var2 = z5aVar2.y;
                if (xl5Var2 != null) {
                    viewGroup.removeView(xl5Var2);
                    z5aVar2.y = null;
                }
                ca7 ca7Var3 = z5aVar2.N;
                boolean z2 = ca7Var3 != null && ca7Var3.P3();
                ca7 ca7Var4 = z5aVar2.N;
                if (ca7Var4 != null && ca7.B0(ca7Var4.k) != djc.h(z5aVar2.N.K1).e()) {
                    xl5 xl5Var3 = new xl5(activity, 3);
                    z5aVar2.y = xl5Var3;
                    xl5Var3.q(true);
                    if (z2) {
                        long B0 = ca7.B0(z5aVar2.N.k);
                        ca7 ca7Var5 = z5aVar2.N;
                        String str = "";
                        if (B0 > j) {
                            TLRPC.User X1 = li7.s1(ca7Var5.K1).X1(Long.valueOf(B0));
                            if (X1 != null) {
                                str = rjc.k(X1, true);
                            }
                        } else {
                            TLRPC.Chat M0 = li7.s1(ca7Var5.K1).M0(Long.valueOf(-B0));
                            if (M0 != null) {
                                str = M0.title;
                            }
                        }
                        z5aVar2.y.u(am.V2(jh6.a0(null, null, z5aVar2.T ? 2131743164 : 2131743085, str)));
                    } else {
                        z5aVar2.y.u(am.V2(jh6.M0(z5aVar2.T ? 2131743165 : 2131743086, null)));
                    }
                    z5aVar2.y.r(12.0f);
                    z5aVar2.y.setPadding(am.M((z2 || z5aVar2.P.F) ? 0.0f : 6.0f), 0, 0, 0);
                    boolean z3 = z5aVar2.T;
                    xl5 xl5Var4 = z5aVar2.y;
                    if (z3) {
                        xl5Var4.p(0.5f, 0.0f);
                        xl5Var = z5aVar2.y;
                        xl5Var.L = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        xl5Var4.p(0.0f, am.M(34.0f));
                        xl5Var = z5aVar2.y;
                        xl5Var.L = Layout.Alignment.ALIGN_NORMAL;
                    }
                    xl5Var.v(14.0f);
                    xl5 xl5Var5 = z5aVar2.y;
                    xl5Var5.h = xl5.a(xl5Var5.getText(), z5aVar2.y.getTextPaint());
                    boolean z4 = z5aVar2.T;
                    xl5 xl5Var6 = z5aVar2.y;
                    td2 td2Var6 = z5aVar2.P;
                    if (z4) {
                        viewGroup.addView(xl5Var6, b1f.d((int) ((td2Var6.getWidth() / am.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((z5aVar2.P.getHeight() + z5aVar2.L) / am.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        viewGroup.addView(xl5Var6, b1f.d((int) ((td2Var6.getWidth() / am.p) * 0.6f), 150.0f, 17, ((((z5aVar2.P.getWidth() * (-0.39999998f)) / 2.0f) + z5aVar2.P.getBoundsLeft()) / am.p) + 1.0f, ((-75.0f) - ((z5aVar2.P.getHeight() / am.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    z5aVar2.y.w();
                }
                TextView textView = z5aVar2.E;
                if (textView != null) {
                    viewGroup.removeView(textView);
                    z5aVar2.E = null;
                }
                TextView textView2 = new TextView(activity);
                z5aVar2.E = textView2;
                textView2.setTextColor(-1);
                z5aVar2.E.setTypeface(am.o());
                boolean o = jwb.I.o();
                TextView textView3 = z5aVar2.E;
                if (o) {
                    textView3.setBackground(jwb.i0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(jwb.i0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                z5aVar2.E.setPadding(am.M(12.0f), am.M(6.0f), am.M(12.0f), am.M(6.0f));
                n7f.a(z5aVar2.E);
                z5aVar2.E.setText(jh6.M0(z2 ? 2131743090 : 2131743087, null));
                z5aVar2.E.setOnClickListener(new v5a(z5aVar2, (byte) 1));
                viewGroup.addView(z5aVar2.E, b1f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (y5aVar = z5aVar2.O) != null && y5aVar.getMessageObject() != null && z5aVar2.O.getMessageObject().k != null) {
                    z5aVar2.O.getMessageObject().k.media_unread = false;
                    z5aVar2.O.invalidate();
                }
                hw1 hw1Var2 = this.a;
                hw1Var2.showDialog(hw1Var2.Ca);
                return false;
            }
        } else {
            if (ca7.R4(ca7Var.k) || ca7Var.h4()) {
                if (td2Var.I2()) {
                    float voiceHeaderTop = td2Var.getVoiceHeaderTop() + td2Var.getY();
                    hw1 hw1Var3 = this.a;
                    if (voiceHeaderTop >= hw1Var3.R9) {
                        hw1Var3.aa = ca7Var.f1();
                        this.a.ba = SystemClock.elapsedRealtime() + 1000;
                    }
                }
                boolean R = MediaController.y().R(ca7Var);
                if (!R) {
                    this.a.aa = 0;
                }
                MediaController.y().r0(R ? this.a.k6(ca7Var, false) : null, false);
                if (R && (z02Var = this.a.c4) != null) {
                    z02Var.a(ca7Var, "open_media", nd4.f(ca7Var), null, true);
                }
                return R;
            }
            if (ca7Var.J3()) {
                MediaController y = MediaController.y();
                ArrayList G = this.a.D0.G();
                hw1 hw1Var4 = this.a;
                long j3 = hw1Var4.d7;
                boolean z5 = !hw1Var4.D0.O;
                if (hw1Var4.x4) {
                    long c = hw1Var4.c();
                    z = z5;
                    j2 = c;
                } else {
                    z = z5;
                    j2 = 0;
                }
                boolean n0 = y.n0(G, ca7Var, j3, z, null, j2);
                if (n0 && (z02Var2 = this.a.c4) != null) {
                    z02Var2.a(ca7Var, "open_media", nd4.f(ca7Var), null, true);
                }
                return n0;
            }
        }
        return false;
    }

    @Override // nd2
    public final void k(td2 td2Var) {
        hw1 hw1Var = this.a;
        hw1Var.getNotificationCenter().k(ru7.q3, Long.valueOf(hw1Var.l6), td2Var);
    }

    @Override // nd2
    public final void k0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        hw1 hw1Var = this.a;
        if (hw1Var.b8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) npb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) npb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
        if (hw1Var.getParentActivity() != null) {
            if (hw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                if (tL_inlineButtonTypeCopy == null) {
                    if (tL_inlineButtonTypeUrl != null) {
                        hw1Var.pa(null, tL_inlineButtonTypeUrl.url, true, td2Var, td2Var.getMessageObject());
                        try {
                            td2Var.performHapticFeedback(0, 1);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                String str = tL_inlineButtonTypeCopy.copy_text;
                vy0 vy0Var = new vy0(1, (ewb) hw1Var.Ha, (Context) hw1Var.getParentActivity(), false);
                vy0Var.F();
                vy0Var.O = str;
                vy0Var.P = false;
                vy0Var.Q = true;
                CharSequence[] charSequenceArr = {jh6.M0(2131751726, null)};
                hi hiVar = new hi((Object) hw1Var, (Object) str, (byte) 3);
                vy0Var.L = charSequenceArr;
                vy0Var.K = hiVar;
                hw1Var.showDialog(vy0Var);
            }
        }
    }

    @Override // nd2
    public final void k1(td2 td2Var) {
        oo8 oo8Var = this.a.Od;
        if (oo8Var == null || oo8Var.n != td2Var) {
            return;
        }
        oo8Var.x.getClass();
    }

    @Override // nd2
    public final void k2() {
        hw1 hw1Var = this.a;
        if (!hw1Var.getUserConfig().p()) {
            m41.b0(hw1Var).Q(R.raw.star_premium_2, 36, am.Q2(jh6.H(',', "UnlockSimilarChannelsPremium", hw1Var.getMessagesController().n4.b2.f()), -1, 0, new av1(this, (byte) 4), null)).j();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", hw1Var.l6);
        bundle.putInt("start_from", 10);
        hw1Var.presentFragment(new zr6(bundle, hw1Var.p1.getSharedMediaPreloader()));
    }

    public final void l(TLRPC.Chat chat) {
        if (chat != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    @Override // nd2
    public final mub l2() {
        return this.a.w9;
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
                hw1 hw1Var = this.a;
                TLRPC.User user2 = hw1Var.f;
                if (user2 != null && user2.id == j && hw1Var.g4 == 0 && hw1Var.p1 != null) {
                    i3 = ((e) hw1Var).currentAccount;
                    if (zs0.g0(i3, user.id) != null) {
                        hw1Var.p1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) hw1Var).currentAccount;
                    zs0 g0 = zs0.g0(i, user.id);
                    if (g0 != null) {
                        hw1Var.presentFragment(g0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = hw1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.J3(i4);
                Activity parentActivity = hw1Var.getParentActivity();
                i2 = ((e) hw1Var).classGuid;
                am.j3(parentActivity, i2);
                hw1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override // nd2
    public final void m0(td2 td2Var, int i, int i2) {
        ca7 messageObject;
        TLRPC.TL_factCheck S0;
        String str;
        hw1 hw1Var = this.a;
        xl5 xl5Var = hw1Var.P1;
        if (xl5Var != null) {
            xl5Var.f(true);
        }
        if (hw1Var.getParentActivity() == null || (messageObject = td2Var.getMessageObject()) == null || (S0 = messageObject.S0()) == null || S0.country == null) {
            return;
        }
        try {
            str = new Locale("", S0.country).getDisplayCountry(jh6.D0().y);
        } catch (Exception e) {
            lf4.g(e, true);
            str = S0.country;
        }
        xl5 xl5Var2 = new xl5(hw1Var.getParentActivity(), 3);
        xl5Var2.q(true);
        xl5Var2.L = Layout.Alignment.ALIGN_NORMAL;
        xl5Var2.d = -1L;
        xl5Var2.U = true;
        xl5Var2.e = true;
        xl5Var2.r(12.0f);
        hw1Var.P1 = xl5Var2;
        xl5Var2.r0 = new ek1(this, xl5Var2, (byte) 23);
        xl5Var2.u(am.V2(jh6.a0(null, null, 2131750807, str)));
        hw1Var.P1.l(hw1Var.L);
        hw1Var.m1.addView(hw1Var.P1, b1f.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
        hw1Var.m1.post(new kr1((Object) this, (Object) td2Var, i2, i, (byte) 2));
    }

    @Override // nd2
    public final boolean m1() {
        hw1 hw1Var = this.a;
        return hw1Var.m1.getMeasuredWidth() > hw1Var.m1.getMeasuredHeight();
    }

    @Override // nd2
    public final void m2(td2 td2Var) {
        this.a.Ma(td2Var);
    }

    @Override // nd2
    public final void n(td2 td2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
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
        ewb ewbVar;
        ewb ewbVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        ca7 messageObject = td2Var.getMessageObject();
        TLRPC.MessageMedia n1 = ca7.n1(messageObject);
        if (messageMedia == null || messageObject == null || !(n1 instanceof TLRPC.TL_messageMediaPoll)) {
            return;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
        TLRPC.WebPage webPage = messageMedia.webpage;
        if (webPage != null) {
            x1(td2Var, webPage, webPage.url, messageMedia.safe);
            return;
        }
        TLRPC.GeoPoint geoPoint = messageMedia.geo;
        hw1 hw1Var = this.a;
        if (geoPoint != null) {
            if (am.K1(hw1Var)) {
                ov1 ov1Var = new ov1(3);
                ewbVar2 = ((e) hw1Var).resourceProvider;
                ov1Var.setResourceProvider(ewbVar2);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = hw1Var.getMessagesController().y1(hw1Var.a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                tL_messageMediaGeo.geo = messageMedia.geo;
                String str = messageMedia.address;
                if (str == null) {
                    str = (pollAnswer == null || (tL_textWithEntities = pollAnswer.text) == null) ? "" : tL_textWithEntities.text;
                }
                tL_messageMediaGeo.address = str;
                tL_message.media = tL_messageMediaGeo;
                ov1Var.V0 = false;
                ov1Var.H0(new ca7(djc.t0, tL_message, false, false));
                hw1Var.presentFragment(ov1Var);
                return;
            }
            return;
        }
        if (ca7.O2(messageMedia.document)) {
            vy2.e().m(hw1Var.getParentActivity());
            vy2.e().l(new pv1(this, tL_messageMediaPoll, pollAnswer, td2Var));
            vy2 e = vy2.e();
            TLRPC.Document document4 = messageMedia.document;
            int i9 = ca7.I2(document4) ? 2 : 0;
            ca7 messageObject2 = td2Var.getMessageObject();
            ewbVar = ((e) hw1Var).resourceProvider;
            e.j(document4, null, "", null, null, i9, false, messageObject2, ewbVar, ru7.d3);
            return;
        }
        if (ca7.K3(messageMedia.document)) {
            ca7 ca7Var = MediaController.y().v0;
            if (MediaController.y().I(messageObject) && ca7Var != null) {
                if (ca7Var.m0 == (i == -3)) {
                    if (MediaController.y().H()) {
                        MediaController.y().R(ca7Var);
                        return;
                    } else {
                        MediaController.y().Q(ca7Var, true);
                        return;
                    }
                }
            }
            TLRPC.Message message = messageObject.k;
            TLRPC.TL_message P5 = hw1.P5(message);
            P5.media = messageMedia;
            P5.attachPath = zo8.c(i, message);
            ArrayList arrayList = new ArrayList();
            i8 = ((e) hw1Var).currentAccount;
            ca7 ca7Var2 = new ca7(i8, P5, false, true);
            ca7Var2.m0 = i == -3;
            arrayList.add(ca7Var2);
            if (MediaController.y().I(messageObject)) {
                MediaController.y().l(false, true, false, false);
            }
            MediaController.y().n0(arrayList, ca7Var2, 0L, true, null, 0L);
            return;
        }
        TLRPC.Document document5 = messageMedia.document;
        if (document5 != null && !ca7.K4(document5)) {
            i6 = ((e) hw1Var).currentAccount;
            TLRPC.Document document6 = messageMedia.document;
            ig4 ig4Var = new ig4(i6, messageObject, document6, zo8.c(i, messageObject.k));
            if (ig4Var.g) {
                gf4.H(i6).g(document6);
                ig4Var.a();
                td2Var.Z();
                return;
            }
            if (!ig4Var.f) {
                gf4.H(i6).Z(document6, messageObject, 2, 0);
                ig4Var.a();
                td2Var.Z();
                return;
            }
            TLRPC.Message message2 = messageObject.k;
            TLRPC.TL_message P52 = hw1.P5(message2);
            P52.media = messageMedia;
            P52.attachPath = zo8.c(i, message2);
            i7 = ((e) hw1Var).currentAccount;
            qv1 qv1Var = new qv1(i7, P52, false, true);
            if (!ca7.y(messageMedia.document)) {
                try {
                    am.u2(qv1Var, hw1Var.getParentActivity(), hw1Var.Ha, false);
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    hw1Var.G4(qv1Var);
                    return;
                }
            }
            PhotoViewer.r0().T1(null, hw1Var, hw1Var.Ha);
            PhotoViewer r0 = PhotoViewer.r0();
            if (qv1Var.D != 0) {
                j = hw1Var.l6;
                j2 = hw1Var.d7;
                j3 = hw1Var.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            r0.l1(qv1Var, hw1Var, j, j2, j3, hw1Var.jb);
            return;
        }
        TLRPC.Message message3 = messageObject.k;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
        if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || ca7.K4(document3))) {
            i2 = messageMedia3 == messageMedia ? arrayList3.size() : -1;
            TLRPC.TL_message P53 = hw1.P5(message3);
            P53.media = messageMedia3;
            P53.attachPath = zo8.c(-2, message3);
            i5 = ((e) hw1Var).currentAccount;
            arrayList3.add(new hv1(i5, P53, false, true));
            arrayList2.add(-2);
        } else {
            i2 = -1;
        }
        if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || ca7.K4(document2))) {
            if (messageMedia2 == messageMedia) {
                i2 = arrayList3.size();
            }
            TLRPC.TL_message P54 = hw1.P5(message3);
            P54.media = messageMedia2;
            P54.attachPath = zo8.c(-3, message3);
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            P54.message = pollResults2.solution;
            P54.entities = pollResults2.solution_entities;
            i4 = ((e) hw1Var).currentAccount;
            arrayList3.add(new iv1(i4, P54, false, true));
            arrayList2.add(-3);
        }
        j1c.b(tL_messageMediaPoll.poll, hw1Var.getUserConfig().e());
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
        if (arrayList4 == null) {
            arrayList4 = poll.answers;
        }
        int i10 = i2;
        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
            TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
            TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
            if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || ca7.K4(document))) {
                if (pollAnswer2.unshuffled_index == i) {
                    i10 = arrayList3.size();
                }
                TLRPC.TL_message P55 = hw1.P5(message3);
                P55.media = messageMedia4;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                P55.message = tL_textWithEntities2.text;
                P55.entities = tL_textWithEntities2.entities;
                P55.attachPath = zo8.c(pollAnswer2.unshuffled_index, message3);
                i3 = ((e) hw1Var).currentAccount;
                arrayList3.add(new jv1(i3, P55, false, true));
                arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
            }
        }
        if (i10 <= -1 || arrayList3.isEmpty()) {
            return;
        }
        messageObject.s0 = arrayList2;
        PhotoViewer.r0().T1(null, hw1Var, hw1Var.Ha);
        PhotoViewer.r0().n1(arrayList3, i10, hw1Var.a(), 0L, 0L, hw1Var.kb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nd2
    public final boolean n0(td2 td2Var, TLRPC.Chat chat) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        gd0 gd0Var;
        int i6;
        int i7;
        at1 at1Var;
        zs1 zs1Var;
        if (!h()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(ve2.K(chat, false));
        hw1 hw1Var = this.a;
        byte b = 1;
        int i8 = (isEmpty || hw1Var.e == null || ((at1Var = hw1Var.d1) != null && at1Var.getVisibility() == 0) || ((zs1Var = hw1Var.T) != null && zs1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat2 = hw1Var.e;
        int i9 = (chat2 == null || !(hw1Var.s4 == 0 || hw1Var.x4) || (ve2.T(chat2) && !hw1Var.e.megagroup)) ? 0 : 1;
        TLRPC.Chat chat3 = hw1Var.e;
        int i10 = (chat3 == null || chat3.id != chat.id || hw1Var.k8()) ? 1 : 0;
        md0[] md0VarArr = new md0[i10 + 1 + i8 + i9];
        md0VarArr[0] = md0.d;
        if (i10 != 0) {
            md0VarArr[1] = chat.broadcast ? md0.e : md0.f;
            i = 2;
        } else {
            i = 1;
        }
        if (i8 != 0) {
            md0VarArr[i] = md0.n;
            i++;
        }
        if (i9 != 0) {
            md0VarArr[i] = md0.r;
        }
        TLRPC.ChatFull N0 = hw1Var.getMessagesController().N0(chat.id);
        if (N0 != null) {
            gd0Var = gd0.a(chat, N0, md0VarArr);
            i4 = i8;
            i5 = i9;
            i3 = i10;
            str = null;
        } else {
            i2 = ((e) hw1Var).classGuid;
            vs5 m = vs5.m(djc.t0, 0, chat);
            vs5 m2 = vs5.m(djc.t0, 1, chat);
            String str2 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            i3 = i10;
            i4 = i8;
            i5 = i9;
            str = null;
            gd0Var = new gd0(m, m2, null, str2, null, null, chatPhoto != null ? chatPhoto.strippedBitmap : null, chat, md0VarArr, new fd0(i2, ru7.V, chat));
        }
        if (hl4.i(gd0Var)) {
            hl4.t().I((ViewGroup) hw1Var.fragmentView, hw1Var.Ha, gd0Var, new bf((Object) this, (Object) chat, (Object) td2Var, (byte) 16));
            return true;
        }
        uz5 K = uz5.K(hw1Var, td2Var);
        K.b(R.drawable.msg_openprofile, jh6.M0(2131747444, str), new dv1(this, chat, b), false);
        if (chat.broadcast) {
            i6 = R.drawable.msg_channel;
            i7 = 2131747469;
        } else {
            i6 = R.drawable.msg_discussion;
            i7 = 2131747457;
        }
        K.l(i6, jh6.M0(i7, str), new wo1(this, td2Var, chat, (byte) 7), i3);
        K.l(R.drawable.msg_mention, jh6.M0(2131748336, str), new dv1(this, chat, (byte) 2), i4);
        K.l(R.drawable.msg_search, jh6.M0(2131753744, str), new dv1(this, chat, (byte) 3), i5);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -am.M(48.0f));
        K.c0();
        return true;
    }

    @Override // nd2
    public final boolean n1(ca7 ca7Var) {
        qu1 qu1Var;
        hw1 hw1Var = this.a;
        if (hw1Var.Jb != 0 && ca7Var.f1() == hw1Var.Jb && ca7.B0(ca7Var.k) == hw1Var.l6 && hw1Var.g4 == 0) {
            return true;
        }
        return (ca7.B0(ca7Var.k) == 1271266957 || ((qu1Var = hw1Var.D0) != null && qu1Var.O)) && hw1Var.g4 != 7;
    }

    @Override // nd2
    public final boolean o1(td2 td2Var, int i) {
        hw1 hw1Var = this.a;
        return hw1Var.yc != 0 && td2Var.getMessageObject() != null && hw1Var.yc == td2Var.getMessageObject().f1() && hw1Var.zc == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x0669, code lost:
    
        if (r0.exists() == false) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x072c, code lost:
    
        if (r2.startsWith("text/x-web-markdown") == false) goto L203;
     */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0772 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    @Override // nd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p0(td2 td2Var, float f, float f2, boolean z) {
        z02 z02Var;
        int i;
        ca7 ca7Var;
        boolean z2;
        ca7 ca7Var2;
        long j;
        long j2;
        long j3;
        File file;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        int i2;
        ca7 messageObject = td2Var.getMessageObject();
        int i3 = messageObject.D;
        TLRPC.Message message2 = messageObject.k;
        int i4 = 2;
        if (i3 == 23) {
            TLRPC.MessageMedia messageMedia2 = message2.media;
            TL_stories.StoryItem storyItem = messageMedia2.storyItem;
            if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                return;
            }
            storyItem.dialogId = fi3.n(messageMedia2.peer);
            storyItem.messageId = messageObject.f1();
            storyItem.messageType = 2;
            cfb.b(storyItem, this.a.f);
            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), messageObject.k.media.storyItem, ueb.a(this.a.A0));
            return;
        }
        byte b = 1;
        if (ca7.L4(message2)) {
            i2 = ((e) this.a).currentAccount;
            if (us3.q(i2).b(messageObject.k) == 1) {
                messageObject.P = true;
            }
        } else {
            messageObject.P = true;
        }
        if (messageObject.n4()) {
            this.a.Z5(td2Var, false, false, f, f2, true, false, false);
            return;
        }
        if (messageObject.o4()) {
            return;
        }
        byte b2 = 0;
        if (z && (message = messageObject.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && !TextUtils.isEmpty(webPage.url)) {
            String str = messageObject.k.media.webpage.url;
            am.K0(str, false);
            if (this.a.ua(str, td2Var, null, messageObject.f1(), 2)) {
                return;
            }
            u11 u11Var = this.a.Cc;
            if (u11Var != null) {
                u11Var.a(true);
            }
            this.a.Cc = td2Var.getMessageObject() != null ? new kv1(this, td2Var, b2) : null;
            v11.t(this.a.getParentActivity(), Uri.parse(str), true, false, false, this.a.Cc, null, false, true, false, false);
            return;
        }
        byte b3 = 5;
        byte b4 = 12;
        if (messageObject.U2()) {
            bv1 bv1Var = new bv1(this, messageObject, b2);
            TLRPC.MessageMedia o1 = ca7.o1(messageObject.k);
            TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) (TLRPC.TL_messageMediaDice.class.isInstance(o1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaDice.class.cast(o1) : null);
            if (tL_messageMediaDice == null || !TextUtils.equals("🎲", tL_messageMediaDice.emoticon)) {
                bv1Var.run();
                return;
            }
            li7 messagesController = this.a.getMessagesController();
            qd qdVar = new qd(this, messageObject, bv1Var, b4);
            TLRPC.EmojiGameInfo emojiGameInfo = messagesController.q5;
            if (emojiGameInfo != null) {
                qdVar.a(Boolean.valueOf(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo));
                return;
            }
            ArrayList arrayList = messagesController.p5;
            if (arrayList != null) {
                arrayList.add(qdVar);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            messagesController.p5 = arrayList2;
            arrayList2.add(qdVar);
            messagesController.getConnectionsManager().sendRequestTyped(new TLRPC.TL_messages_getEmojiGameInfo(), new sc(b2), new rd7(messagesController, b3));
            return;
        }
        if ((messageObject.H2() && (!messageObject.G2() || (this.a.ab.e.containsKey(ey3.p(ca7.U(messageObject.F0()))) && this.a.f != null))) || messageObject.W3()) {
            this.a.jb(td2Var);
            hw1 hw1Var = this.a;
            hw1Var.ab.k(td2Var, hw1Var, true);
            this.a.A0.N0(false);
            return;
        }
        byte b5 = 6;
        if (messageObject.o5()) {
            on1 Fb = this.a.Fb(messageObject, false);
            sg2 Eb = this.a.Eb(messageObject);
            td2Var.invalidate();
            final SecretMediaViewer d = SecretMediaViewer.d();
            final Activity parentActivity = this.a.getParentActivity();
            int i5 = djc.t0;
            d.a = i5;
            ImageReceiver imageReceiver = d.h;
            imageReceiver.d = i5;
            if (d.b != parentActivity) {
                d.b = parentActivity;
                d.f1 = new r2a(parentActivity, null);
                u76 u76Var = new u76((byte) 19, parentActivity, d);
                d.d = u76Var;
                u76Var.setBackgroundDrawable(d.k0);
                d.d.setFocusable(true);
                d.d.setFocusableInTouchMode(true);
                d.d.setClipChildren(false);
                d.d.setClipToPadding(false);
                d.e = new f6a(d, parentActivity);
                View view = new View(parentActivity);
                d.f = view;
                view.setBackgroundColor(2130706432);
                d.e.addView(d.f, b1f.e(-1, -2, 80));
                d.e.setFocusable(false);
                d.d.addView(d.e);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d.e.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.gravity = 51;
                d.e.setLayoutParams(layoutParams);
                d.e.setFitsSystemWindows(true);
                d.e.setOnApplyWindowInsetsListener(new mx0(d, (byte) 2));
                d.e.setSystemUiVisibility(1792);
                GestureDetector gestureDetector = new GestureDetector(d.e.getContext(), d);
                d.K0 = gestureDetector;
                gestureDetector.setOnDoubleTapListener(d);
                e30 e30Var = new e30(b5, parentActivity, d);
                d.G = e30Var;
                e30Var.setTitleColor(-1);
                d.G.setSubtitleColor(-1);
                d.G.setBackgroundColor(2130706432);
                d.G.setOccupyStatusBar(true);
                d.G.K(1090519039, false);
                d.G.L(-1, false);
                d.G.setBackButtonImage(R.drawable.ic_ab_back);
                d.G.setTitleRightMargin(am.M(70.0f));
                d.e.addView(d.G, b1f.c(-2.0f, -1));
                d.G.setActionBarMenuOnItemClick(new mv8(d, (byte) 12));
                xl5 xl5Var = new xl5(parentActivity, 1);
                d.r = xl5Var;
                xl5Var.o(1.0f, -26.0f);
                d.r.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
                d.e.addView(d.r, b1f.d(-1, 80.0f, 53, 0.0f, 48.0f, 0.0f, 0.0f));
                s5a s5aVar = new s5a(d, parentActivity);
                d.n = s5aVar;
                d.e.addView(s5aVar, b1f.d(ru7.D1, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
                uj9 uj9Var = new uj9(d, (byte) 5);
                d.T = new t5a(d, parentActivity);
                View view2 = new View(parentActivity);
                d.S = view2;
                view2.setBackgroundColor(2130706432);
                d.T.addView(d.S, b1f.e(-1, -1, ru7.D1));
                kua kuaVar = new kua(d.e.getContext());
                d.R = kuaVar;
                kuaVar.setTextColor(-1);
                d.R.setGravity(53);
                d.R.setTextSize(14);
                d.R.setImportantForAccessibility(2);
                d.T.addView(d.R, b1f.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
                ly8 ly8Var = new ly8((byte) 4, parentActivity, d);
                d.Q = ly8Var;
                boc bocVar = new boc(ly8Var);
                d.P = bocVar;
                bocVar.z = am.M(2.0f);
                boc bocVar2 = d.P;
                bocVar2.k = 872415231;
                bocVar2.l = 872415231;
                bocVar2.m = -1;
                bocVar2.n = -1;
                bocVar2.A = 1509949439;
                bocVar2.j = uj9Var;
                d.T.addView(d.Q);
                d.e.addView(d.T, b1f.e(-1, 48, 80));
                wi8 wi8Var = new wi8(null, new e83(), (byte) 1);
                d.X = wi8Var;
                wi8Var.j0 = true;
                wi8Var.h0 = false;
                lk8 lk8Var = new lk8(d.e.getContext());
                d.Y = lk8Var;
                lk8Var.setFactory(new ViewSwitcher.ViewFactory() { // from class: o5a
                    @Override // android.widget.ViewSwitcher.ViewFactory
                    public final View makeView() {
                        SecretMediaViewer secretMediaViewer = SecretMediaViewer.this;
                        return new kk8(parentActivity, secretMediaViewer.Z, secretMediaViewer.X, new yq0(secretMediaViewer, (byte) 3), new n5a());
                    }
                });
                d.Y.setVisibility(4);
                if (!d.v1) {
                    d.v1 = true;
                    d.Y.setLayerType(2, null);
                    d.Y.getCurrentView().setLayerType(2, null);
                    d.Y.getNextView().setLayerType(2, null);
                }
                ImageView imageView = new ImageView(parentActivity);
                d.U = imageView;
                imageView.setBackground(jwb.K(am.M(64.0f), 1711276032));
                dn8 dn8Var = new dn8(28);
                d.V = dn8Var;
                dn8Var.setCallback(d.U);
                d.U.setImageDrawable(d.V);
                d.U.setScaleType(ImageView.ScaleType.CENTER);
                d.U.setScaleX(0.6f);
                d.U.setScaleY(0.6f);
                d.U.setAlpha(0.0f);
                d.U.setPivotX(am.M(32.0f));
                d.U.setPivotY(am.M(32.0f));
                d.e.addView(d.U, b1f.e(64, 64, 17));
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
                d.c = layoutParams2;
                layoutParams2.height = -1;
                layoutParams2.format = -3;
                layoutParams2.width = -1;
                layoutParams2.gravity = 48;
                layoutParams2.type = 99;
                layoutParams2.flags = -2147409656;
                am.i2();
                imageReceiver.p0(d.e);
                imageReceiver.V0 = true;
                wub m = d.X.m(d.d.getContext());
                am.E2(m);
                d.e.addView(m);
                d.X.Q(d.e);
                d.X.i0 = true;
            }
            SecretMediaViewer.d().h(messageObject, this.a.jb, Fb, Eb);
            return;
        }
        if (ca7.I2(messageObject.F0()) && ca7.j1(messageObject.F0()) != null) {
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(ca7.j1(messageObject.F0()));
            hw1 hw1Var2 = this.a;
            w04 w04Var = new w04(hw1Var2, hw1Var2.getParentActivity(), this.a.Ha, arrayList3);
            boolean Y7 = this.a.Y7();
            w04Var.g0 = Y7;
            w04Var.h = Y7;
            this.a.showDialog(w04Var);
            return;
        }
        if (ca7.k1(messageObject.k) != null) {
            adb adbVar = new adb(this.a.getParentActivity(), this.a, ca7.k1(messageObject.k), null, (this.a.d1.getVisibility() == 0 || !((chat = this.a.e) == null || ve2.t(chat))) ? null : this.a.a0, this.a.Ha);
            boolean Y72 = this.a.Y7();
            adbVar.g0 = Y72;
            adbVar.h = Y72;
            this.a.showDialog(adbVar);
            return;
        }
        if (ca7.L4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.a5()) || ca7.u3(messageObject.k))) {
            if (messageObject.r4()) {
                if (ca7.u3(messageObject.k) || ca7.S3(messageObject.k)) {
                    this.a.Z9(messageObject, true, false);
                    if (messageObject.T0 != null) {
                        u11 u11Var2 = this.a.Cc;
                        if (u11Var2 != null) {
                            u11Var2.a(true);
                        }
                        this.a.Cc = td2Var.getMessageObject() == null ? null : new kv1(this, td2Var, b);
                        Activity parentActivity2 = this.a.getParentActivity();
                        Uri parse = Uri.parse(messageObject.T0);
                        hw1 hw1Var3 = this.a;
                        v11.t(parentActivity2, parse, true, false, false, hw1Var3.Cc, null, false, hw1Var3.getMessagesController().n4.K2.f, false, false);
                        return;
                    }
                    return;
                }
                if (ca7.L4(messageObject.k)) {
                    this.a.Z9(messageObject, true, false);
                }
            }
            if (messageObject.M0() > 0.0d && messageObject.h2() > 0 && !messageObject.j3) {
                messageObject.c0 = (float) (messageObject.h2() / messageObject.M0());
            }
            if (!this.a.xa(td2Var, messageObject) || (z02Var = this.a.c4) == null) {
                return;
            }
            z02Var.a(messageObject, "open_media", nd4.f(messageObject), null, false);
            return;
        }
        int i6 = messageObject.D;
        if (i6 == 3) {
            this.a.Fb(messageObject, true);
            try {
                String str2 = messageObject.k.attachPath;
                File file2 = (str2 == null || str2.length() == 0) ? null : new File(messageObject.k.attachPath);
                if (file2 == null || !file2.exists()) {
                    gf4 fileLoader = this.a.getFileLoader();
                    TLRPC.Message message3 = messageObject.k;
                    fileLoader.getClass();
                    file2 = gf4.O(message3, false, true);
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
                lf4.g(e, true);
                this.a.G4(messageObject);
                return;
            }
        }
        if (i6 == 4) {
            if (am.K1(this.a)) {
                boolean D3 = messageObject.D3();
                hw1 hw1Var4 = this.a;
                if (!D3) {
                    pi6 pi6Var = new pi6(hw1Var4.h != null ? 0 : 3);
                    pi6Var.M0 = this.a;
                    pi6Var.H0(messageObject);
                    this.a.presentFragment(pi6Var);
                    return;
                }
                TLRPC.Chat chat2 = hw1Var4.e;
                if (chat2 != null && !ve2.n(chat2) && !this.a.e.megagroup) {
                    i4 = 6;
                }
                pi6 pi6Var2 = new pi6(i4);
                pi6Var2.M0 = this.a;
                pi6Var2.H0(messageObject);
                this.a.presentFragment(pi6Var2);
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
                gf4 fileLoader2 = this.a.getFileLoader();
                TLRPC.Message message4 = messageObject.k;
                fileLoader2.getClass();
                File O = gf4.O(message4, false, true);
                if (O.exists()) {
                    file = O;
                }
            }
            iwb u = jwb.u(file, messageObject.J0(), null, true);
            hw1 hw1Var5 = this.a;
            if (u != null) {
                hw1Var5.presentFragment(new zyb(u));
                return;
            }
            hw1Var5.N4 = -1;
        }
        if (messageObject.x()) {
            PhotoViewer r0 = PhotoViewer.r0();
            hw1 hw1Var6 = this.a;
            r0.T1(null, hw1Var6, hw1Var6.Ha);
            PhotoViewer r02 = PhotoViewer.r0();
            hw1 hw1Var7 = this.a;
            if (messageObject.D != 0) {
                j = hw1Var7.l6;
                j2 = hw1Var7.d7;
                j3 = hw1Var7.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            ca7Var = messageObject;
            r02.l1(ca7Var, hw1Var7, j, j2, j3, this.a.jb);
            z2 = true;
        } else {
            ca7Var = messageObject;
            z2 = false;
        }
        Pattern pattern = yq6.a;
        String R0 = ca7Var.R0();
        if (!"md".equalsIgnoreCase(R0) && !"mkd".equalsIgnoreCase(R0) && !"mdwn".equalsIgnoreCase(R0) && !"mkdn".equalsIgnoreCase(R0) && !"mdown".equalsIgnoreCase(R0) && !"markdown".equalsIgnoreCase(R0)) {
            String u1 = ca7Var.u1();
            if (u1 != null) {
                String lowerCase = u1.toLowerCase();
                if (!lowerCase.startsWith("text/markdown")) {
                    if (!lowerCase.startsWith("text/x-markdown")) {
                    }
                }
            }
            if (!yq6.g(ca7Var)) {
                ca7Var2 = ca7Var;
                if (z2) {
                    try {
                        am.u2(ca7Var2, this.a.getParentActivity(), this.a.Ha, false);
                        return;
                    } catch (Exception e2) {
                        lf4.g(e2, true);
                        this.a.G4(ca7Var2);
                        return;
                    }
                }
                return;
            }
        }
        ca7Var2 = ca7Var;
        hw1 hw1Var8 = this.a;
        if (hw1Var8.getParentActivity() != null) {
            ce ceVar = new ce(3, hw1Var8.Ha, hw1Var8.getParentActivity());
            ceVar.setCanceledOnTouchOutside(false);
            boolean[] zArr = {false};
            ceVar.setOnCancelListener(new kp1(zArr, (byte) 0));
            ceVar.r(150L);
            new Thread(new bf7(hw1Var8, ca7Var2, ceVar, zArr, (byte) 29)).start();
        }
        z2 = true;
        if (z2) {
        }
    }

    @Override // nd2
    public final void p1(td2 td2Var, boolean z) {
        e(td2Var, z, false, false);
    }

    @Override // nd2
    public final void q() {
        this.a.Fc();
    }

    @Override // nd2
    public final void q0() {
        td2 td2Var;
        ca7 messageObject;
        en m;
        hw1 hw1Var = this.a;
        if (hw1Var.A3 || uma.v0 || hw1Var.A0 == null || hw1Var.getParentActivity() == null || hw1Var.fragmentView == null) {
            return;
        }
        xl5 xl5Var = hw1Var.I2;
        if (xl5Var == null) {
            int indexOfChild = hw1Var.m1.indexOfChild(hw1Var.U);
            if (indexOfChild == -1) {
                return;
            }
            xl5 y4 = hw1Var.y4(250.0f, 3, indexOfChild + 1, false);
            hw1Var.I2 = y4;
            y4.d = 10000L;
            y4.m(hw1Var.getParentActivity().getResources().getDrawable(R.drawable.tooltip_sound).mutate());
            hw1Var.I2.u(jh6.M0(2131753748, null));
        } else if (xl5Var.W) {
            return;
        }
        int childCount = hw1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = hw1Var.A0.getChildAt(i);
            if ((childAt instanceof td2) && (messageObject = (td2Var = (td2) childAt).getMessageObject()) != null && ca7.L4(messageObject.k) && (m = td2Var.getPhotoImage().m()) != null && m.o() >= 3000 && !hw1Var.I2.W) {
                ImageReceiver photoImage = td2Var.getPhotoImage();
                float x7 = hw1Var.x7(td2Var, photoImage.M0);
                float f = photoImage.O0;
                View view = (View) td2Var.getParent();
                float x72 = hw1Var.x7(td2Var, -td2Var.getTop());
                if (x7 <= am.M(80.0f)) {
                    continue;
                } else if ((x7 + f) - x72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                    hw1Var.jc = td2Var;
                    xl5 xl5Var2 = hw1Var.I2;
                    xl5Var2.r0 = new po1(hw1Var, (byte) 10);
                    xl5Var2.x(hw1Var.w7(td2Var, td2Var.getNoSoundIconCenterX()), x7, true);
                    uma.C(true);
                    return;
                }
            }
        }
    }

    @Override // nd2
    public final void q1(z97 z97Var) {
        StaticLayout staticLayout = z97Var.e;
        if (staticLayout == null || staticLayout.getText() == null) {
            return;
        }
        String charSequence = z97Var.e.getText().toString();
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new im2(z97Var.L, charSequence, false), 0, spannableString.length(), 33);
        am.g(spannableString);
        m41.b0(this.a).i(jh6.M0(2131751981, null)).j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x069a, code lost:
    
        if (r7.paid_reactions_available == false) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x06a0, code lost:
    
        if (r4.isEmpty() != false) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x06db, code lost:
    
        if (r5.f != null) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x06e3, code lost:
    
        if (ve2.p0(r5.e) == false) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x06e9, code lost:
    
        if (r4.isEmpty() != false) goto L185;
     */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0880  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x09c1 A[LOOP:3: B:262:0x09bf->B:263:0x09c1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0a25  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0a3f  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0acc  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x095e  */
    @Override // nd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r0(td2 td2Var, TLRPC.PollAnswer pollAnswer) {
        aq8 aq8Var;
        TLRPC.PollAnswer pollAnswer2;
        aq8 aq8Var2;
        hw1 hw1Var;
        xp8 xp8Var;
        xp8 xp8Var2;
        boolean z;
        tm0 tm0Var;
        boolean z2;
        uz5 uz5Var;
        aq8 aq8Var3;
        ca7 ca7Var;
        boolean z3;
        ArrayList arrayList;
        int i;
        hw1 hw1Var2;
        int size;
        int i2;
        ViewGroup viewGroup;
        aq8 aq8Var4;
        boolean z4;
        TLRPC.User user;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll;
        boolean z5;
        byte[] bArr;
        xp8 xp8Var3;
        TLRPC.PollAnswerVoters pollAnswerVoters;
        boolean z6;
        aq8 aq8Var5;
        ArrayList arrayList2;
        byte[] bArr2;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll2;
        hw1 hw1Var3;
        TLRPC.PollAnswer pollAnswer3;
        String str;
        boolean z7;
        hw1 hw1Var4;
        String str2;
        boolean z8;
        String str3;
        ArrayList<TLRPC.PollAnswerVoters> arrayList3;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll3;
        hw1 hw1Var5 = this.a;
        if (hw1Var5.getParentActivity() != null && hw1Var5.getParentActivity() != null) {
            xl5 xl5Var = hw1Var5.M1;
            if (xl5Var != null && xl5Var.W) {
                xl5Var.f(true);
            }
            fu1 fu1Var = hw1Var5.Q1;
            if (fu1Var != null && fu1Var.W) {
                fu1Var.f(true);
            }
            ca7 primaryMessageObject = td2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia n1 = ca7.n1(primaryMessageObject);
            if (primaryMessageObject != null && (n1 instanceof TLRPC.TL_messageMediaPoll)) {
                hw1Var5.v5 = primaryMessageObject;
                hw1Var5.w5 = null;
                aq8 aq8Var6 = new aq8(hw1Var5.getParentActivity(), hw1Var5.getResourceProvider());
                byte[] bArr3 = pollAnswer.option;
                aq8Var6.M = td2Var;
                aq8Var6.Q = bArr3;
                ca7 messageObject = td2Var.getMessageObject();
                aq8Var6.I = messageObject;
                aq8Var6.J = messageObject != null && messageObject.P3();
                td2 td2Var2 = aq8Var6.M;
                xp8 xp8Var4 = aq8Var6.d;
                if (td2Var2 != null) {
                    aq8Var6.N = hw1Var5.R9 - am.M(4.0f);
                    aq8Var6.O = td2Var.h;
                    if (td2Var.getParent() instanceof View) {
                        View view = (View) td2Var.getParent();
                        aq8Var6.N = view.getY() + aq8Var6.N;
                        aq8Var6.O = view.getY() + aq8Var6.O;
                    }
                    int width = aq8Var6.M.getWidth();
                    int height = aq8Var6.M.getHeight();
                    aq8Var6.M.getHeight();
                    yp8 yp8Var = new yp8(aq8Var6, aq8Var6.getContext(), djc.t0, aq8Var6.M.getResourcesProvider(), bArr3, width, height);
                    aq8Var = aq8Var6;
                    aq8Var.K = yp8Var;
                    aq8Var.M.s0(yp8Var);
                    aq8Var.K.t0(aq8Var.M);
                    aq8Var.K.setDelegate(new wff((byte) 23));
                    yp8 yp8Var2 = aq8Var.K;
                    ca7 ca7Var2 = aq8Var.I;
                    x97 currentMessagesGroup = aq8Var.M.getCurrentMessagesGroup();
                    td2 td2Var3 = aq8Var.M;
                    yp8Var2.A3(ca7Var2, currentMessagesGroup, td2Var3.F, td2Var3.E, td2Var3.G, false);
                    yp8 yp8Var3 = aq8Var.K;
                    yp8Var3.g6 = bArr3;
                    xp8Var4.addView(yp8Var3, new FrameLayout.LayoutParams(aq8Var.M.getWidth(), height, 51));
                    zp8 zp8Var = new zp8(aq8Var.getContext(), djc.t0, aq8Var.M.getResourcesProvider(), width, height, (byte) 0);
                    aq8Var.L = zp8Var;
                    aq8Var.M.u0(zp8Var);
                    aq8Var.M.s0(aq8Var.L);
                    aq8Var.L.t0(aq8Var.M);
                    aq8Var.L.setDelegate(new wcf((byte) 23));
                    zp8 zp8Var2 = aq8Var.L;
                    ca7 ca7Var3 = aq8Var.I;
                    x97 currentMessagesGroup2 = aq8Var.M.getCurrentMessagesGroup();
                    td2 td2Var4 = aq8Var.M;
                    zp8Var2.A3(ca7Var3, currentMessagesGroup2, td2Var4.F, td2Var4.E, td2Var4.G, false);
                    xp8Var4.addView(aq8Var.L, new FrameLayout.LayoutParams(aq8Var.M.getWidth(), height, 51));
                } else {
                    aq8Var = aq8Var6;
                }
                rs1 rs1Var = aq8Var.f;
                rs1Var.bringToFront();
                xp8 xp8Var5 = aq8Var.e;
                xp8Var5.bringToFront();
                aq8Var.n.bringToFront();
                rs1Var.u(false);
                Activity activity = aq8Var.a;
                View view2 = new View(activity);
                ewb ewbVar = aq8Var.b;
                uz5 J = uz5.J(xp8Var4, ewbVar, view2, true);
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll4 = (TLRPC.TL_messageMediaPoll) ca7.n1(aq8Var.I);
                aq8Var.W = ca7.W4(tL_messageMediaPoll4);
                int i3 = 0;
                while (true) {
                    if (i3 >= tL_messageMediaPoll4.poll.answers.size()) {
                        pollAnswer2 = null;
                        break;
                    }
                    if (Arrays.equals(tL_messageMediaPoll4.poll.answers.get(i3).option, bArr3)) {
                        pollAnswer2 = tL_messageMediaPoll4.poll.answers.get(i3);
                        break;
                    }
                    i3++;
                }
                tm0 tm0Var2 = aq8Var.H;
                if (pollAnswer2 != null) {
                    TLRPC.Poll poll = tL_messageMediaPoll4.poll;
                    boolean z9 = (poll.closed || poll.revoting_disabled) ? false : true;
                    boolean z10 = poll.multiple_choice;
                    ArrayList arrayList4 = new ArrayList();
                    TLRPC.PollResults pollResults = tL_messageMediaPoll4.results;
                    if (pollResults == null || (arrayList3 = pollResults.results) == null) {
                        tL_messageMediaPoll = tL_messageMediaPoll4;
                        z5 = z10;
                        bArr = bArr3;
                        xp8Var3 = xp8Var4;
                        pollAnswerVoters = null;
                        z6 = false;
                    } else {
                        int size2 = arrayList3.size();
                        z5 = z10;
                        int i4 = 0;
                        z6 = false;
                        TLRPC.PollAnswerVoters pollAnswerVoters2 = null;
                        while (i4 < size2) {
                            TLRPC.PollAnswerVoters pollAnswerVoters3 = arrayList3.get(i4);
                            int i5 = i4 + 1;
                            TLRPC.PollAnswerVoters pollAnswerVoters4 = pollAnswerVoters3;
                            xp8 xp8Var6 = xp8Var4;
                            boolean equals = Arrays.equals(pollAnswerVoters4.option, bArr3);
                            if (equals) {
                                pollAnswerVoters2 = pollAnswerVoters4;
                            }
                            byte[] bArr4 = bArr3;
                            if (pollAnswerVoters4.chosen) {
                                if (equals) {
                                    z6 = true;
                                }
                                ArrayList<TLRPC.PollAnswer> arrayList5 = tL_messageMediaPoll4.poll.answers;
                                int size3 = arrayList5.size();
                                tL_messageMediaPoll3 = tL_messageMediaPoll4;
                                int i6 = 0;
                                while (i6 < size3) {
                                    TLRPC.PollAnswer pollAnswer4 = arrayList5.get(i6);
                                    int i7 = i6 + 1;
                                    TLRPC.PollAnswer pollAnswer5 = pollAnswer4;
                                    ArrayList<TLRPC.PollAnswer> arrayList6 = arrayList5;
                                    int i8 = size3;
                                    if (Arrays.equals(pollAnswer5.option, pollAnswerVoters4.option)) {
                                        arrayList4.add(pollAnswer5);
                                    }
                                    arrayList5 = arrayList6;
                                    i6 = i7;
                                    size3 = i8;
                                }
                            } else {
                                tL_messageMediaPoll3 = tL_messageMediaPoll4;
                            }
                            xp8Var4 = xp8Var6;
                            i4 = i5;
                            bArr3 = bArr4;
                            tL_messageMediaPoll4 = tL_messageMediaPoll3;
                        }
                        tL_messageMediaPoll = tL_messageMediaPoll4;
                        bArr = bArr3;
                        xp8Var3 = xp8Var4;
                        pollAnswerVoters = pollAnswerVoters2;
                    }
                    if (pollAnswerVoters == null || pollAnswerVoters.voters <= 0 || !ca7.A(tL_messageMediaPoll)) {
                        aq8Var5 = aq8Var;
                        arrayList2 = arrayList4;
                        xp8Var = xp8Var3;
                        bArr2 = bArr;
                        tL_messageMediaPoll2 = tL_messageMediaPoll;
                    } else {
                        nd9 nd9Var = new nd9(hw1Var5.getCurrentAccount(), ewbVar, activity);
                        uz5 M = J.M();
                        M.W(jwb.r1(0.06f, jwb.w0(jwb.E8, ewbVar)));
                        jm0 k = o2e.k(ewbVar);
                        View view3 = M.I;
                        byte b = 0;
                        if (view3 != null) {
                            rm0 c = tm0Var2.c(view3, null, false);
                            c.q(k);
                            view3.setBackground(c);
                        }
                        M.b(R.drawable.ic_ab_back, jh6.M0(2131753742, null), new vo1(J, b), false);
                        M.k();
                        aq8Var5 = aq8Var;
                        arrayList2 = arrayList4;
                        xp8Var = xp8Var3;
                        byte[] bArr5 = bArr;
                        tL_messageMediaPoll2 = tL_messageMediaPoll;
                        View a = nd9Var.a(hw1Var5, ca7.B0(aq8Var.I.k), aq8Var.I.f1(), bArr5, pollAnswerVoters.voters, new t75(aq8Var, hw1Var5, (byte) 22));
                        hw1Var5 = hw1Var5;
                        bArr2 = bArr5;
                        M.q(a);
                        nd9Var.setMinimumHeight(am.M(48.0f));
                        nd9Var.setText(jh6.G(pollAnswerVoters.voters, "PollVotesCount", new Object[0]));
                        nd9Var.a.d(pollAnswerVoters.recent_voters, false);
                        nd9Var.setLayoutParams(b1f.o(-1, 48));
                        int i9 = jwb.I5;
                        pg0 Y = jwb.Y(jwb.x0(null, i9, false), 12, 0);
                        dxb M2 = hxb.M(i9);
                        nd9Var.setBackground(Y);
                        hxb.j(nd9Var, Y, null, M2, null);
                        nd9Var.setOnClickListener(new gx5(J, M, (byte) 27));
                        J.q(nd9Var);
                        J.k();
                    }
                    if (!z9) {
                        hw1Var3 = hw1Var5;
                        pollAnswer3 = pollAnswer2;
                        aq8Var2 = aq8Var5;
                        str = null;
                        z7 = false;
                    } else if (z6) {
                        str = null;
                        CharSequence M0 = jh6.M0(2131743398, null);
                        TLRPC.PollAnswer pollAnswer6 = pollAnswer2;
                        aq8Var2 = aq8Var5;
                        Runnable up8Var = new up8(aq8Var2, z5, hw1Var5, arrayList2, pollAnswer6);
                        hw1Var3 = hw1Var5;
                        pollAnswer3 = pollAnswer6;
                        z7 = false;
                        J.b(R.drawable.msg_unvote, M0, up8Var, false);
                    } else {
                        hw1Var3 = hw1Var5;
                        pollAnswer3 = pollAnswer2;
                        aq8Var2 = aq8Var5;
                        ArrayList arrayList7 = arrayList2;
                        str = null;
                        z7 = false;
                        if (eq8.a(aq8Var2.I) == 0) {
                            J.b(R.drawable.msg_select, jh6.M0(2131746814, null), new up8(aq8Var2, z5, pollAnswer3, hw1Var3, arrayList7), false);
                        }
                    }
                    if (hw1Var3.O4()) {
                        J.b(R.drawable.menu_reply, jh6.M0(2131746828, str), new p98((Object) aq8Var2, (Object) hw1Var3, (Object) pollAnswer3, (byte) 10), z7);
                    }
                    if (ca7.B0(aq8Var2.I.k) >= 0 || pollAnswer3.option == null) {
                        hw1Var4 = hw1Var3;
                        str2 = null;
                        z8 = false;
                    } else {
                        li7 s1 = li7.s1(aq8Var2.I.K1);
                        hw1Var4 = hw1Var3;
                        String q = fi3.q(s1.b2(ca7.B0(aq8Var2.I.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(s1.P2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            StringBuilder sb2 = new StringBuilder("c/");
                            str3 = "/";
                            sb2.append(-ca7.B0(aq8Var2.I.k));
                            q = sb2.toString();
                        } else {
                            str3 = "/";
                        }
                        sb.append(q);
                        sb.append(str3);
                        sb.append(aq8Var2.I.f1());
                        sb.append("?option=");
                        sb.append(new String(Base64.encode(pollAnswer3.option, 9)));
                        str2 = null;
                        z8 = false;
                        J.b(R.drawable.msg_link, jh6.M0(2131751721, null), new bk8(aq8Var2, sb.toString(), (byte) 3), false);
                    }
                    J.b(R.drawable.msg_copy, jh6.M0(2131751726, str2), new bk8(aq8Var2, pollAnswer3, (byte) 4), z8);
                    TLRPC.Peer peer = pollAnswer3.added_by;
                    if (peer != null) {
                        long n = fi3.n(peer);
                        long e = djc.h(aq8Var2.I.K1).e();
                        long currentTime = ConnectionsManager.getInstance(aq8Var2.I.K1).getCurrentTime();
                        long g = li7.s1(aq8Var2.I.K1).n4.X.g(TimeUnit.SECONDS) + pollAnswer3.date;
                        if (!ca7.m3(aq8Var2.I.k)) {
                            TLRPC.Poll poll2 = tL_messageMediaPoll2.poll;
                            if (!poll2.closed && (poll2.creator || (n == e && currentTime < g))) {
                                J.b(R.drawable.msg_delete, jh6.M0(2131751557, null), new bk8(aq8Var2, bArr2, (byte) 5), true);
                            }
                        }
                        J.k();
                        TLObject b2 = li7.s1(aq8Var2.I.K1).b2(n);
                        SpannableStringBuilder U2 = am.U2(jh6.V(null, null, 2131746839, fi3.t(b2), jh6.x(pollAnswer3.date, true)));
                        hw1Var = hw1Var4;
                        jv6 jv6Var = new jv6((Object) aq8Var2, n, (Object) hw1Var, (byte) 23);
                        Context context = J.e;
                        FrameLayout frameLayout = new FrameLayout(context);
                        int i10 = jwb.i6;
                        ewb ewbVar2 = J.d;
                        pg0 Y2 = jwb.Y(jwb.w0(i10, ewbVar2), 0, 12);
                        dxb M3 = hxb.M(i10);
                        frameLayout.setBackground(Y2);
                        hxb.j(frameLayout, Y2, null, M3, ewbVar2);
                        lf0 lf0Var = new lf0(context);
                        lf0Var.setRoundRadius(am.M(17.0f));
                        zc0 zc0Var = new zc0((ewb) null);
                        zc0Var.k(b2);
                        lf0Var.g(b2, zc0Var);
                        frameLayout.addView(lf0Var, b1f.d(34, 34.0f, 51, 13.0f, 11.0f, 0.0f, 11.0f));
                        TextView textView = new TextView(context);
                        hxb.X(textView, jwb.j5, ewbVar2);
                        textView.setTextSize(1, 14.0f);
                        textView.setText(U2);
                        textView.setMaxWidth(am.M(150.0f));
                        textView.setLineSpacing(am.M(3.0f), 1.0f);
                        frameLayout.addView(textView, b1f.d(-2, -2.0f, 55, 59.0f, 8.0f, 16.0f, 0.0f));
                        frameLayout.setOnClickListener(new gx5(J, jv6Var, (byte) 2));
                        J.r(frameLayout, b1f.o(-1, -2));
                    } else {
                        hw1Var = hw1Var4;
                    }
                } else {
                    aq8Var2 = aq8Var;
                    hw1Var = hw1Var5;
                    xp8Var = xp8Var4;
                }
                J.W(jwb.r1(0.06f, jwb.w0(jwb.E8, ewbVar)));
                J.T(tm0Var2, o2e.k(ewbVar), false);
                J.b0();
                ViewGroup viewGroup2 = J.H;
                aq8Var2.S = viewGroup2;
                viewGroup2.setPivotX(0.0f);
                aq8Var2.S.setPivotY(0.0f);
                xp8Var5.addView(aq8Var2.S, b1f.e(-2, -2, 51));
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                hw1Var.J6(primaryMessageObject, arrayList8, arrayList9, arrayList10);
                qm1 qm1Var = new qm1(hw1Var, (byte) 10);
                ca7 ca7Var4 = aq8Var2.I;
                ArrayList arrayList11 = hw1Var.getMediaDataController().n;
                boolean z11 = (hw1Var.z() || hw1Var.X7() || hw1Var.f != null || !ca7Var4.x2() || (ve2.T(hw1Var.e) && !hw1Var.e.megagroup) || ve2.p0(hw1Var.e) || arrayList11.isEmpty() || !ca7Var4.k.reactions.can_see_list || ca7Var4.l4()) ? false : true;
                if (ca7Var4.l3()) {
                    xp8Var2 = xp8Var5;
                    TLRPC.ChatFull N0 = hw1Var.getMessagesController().N0(-ca7Var4.a1());
                    if (N0 != null) {
                        if (!hw1Var.z()) {
                            if (hw1Var.g4 != 5) {
                                if (!hw1Var.X7()) {
                                    if (ca7Var4.d4()) {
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
                    xp8Var2 = xp8Var5;
                    if (!ca7Var4.l4() && hw1Var.g4 != 5 && !hw1Var.z() && !hw1Var.X7() && ca7Var4.d4()) {
                        if ((r7 = hw1Var.s8) != null) {
                        }
                    }
                    z = false;
                }
                boolean z12 = z;
                boolean z13 = (z11 || hw1Var.X7() || hw1Var.e == null || !ca7Var4.P3() || !ca7Var4.q4() || ca7Var4.Z2() || ca7Var4.o4() || ca7Var4.n4() || ca7Var4.k.media_unread || ca7Var4.F4() || ConnectionsManager.getInstance(hw1Var.getCurrentAccount()).getCurrentTime() - ca7Var4.k.date >= hw1Var.getMessagesController().n4.Y0.f() || (!ve2.n0(hw1Var.e) && ve2.T(hw1Var.e)) || (chatFull = hw1Var.s8) == null || chatFull.participants_count > hw1Var.getMessagesController().n4.X0.f() || (ca7Var4.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || hw1Var.g4 == 3 || !ca7Var4.z() || ve2.p0(hw1Var.e)) ? false : true;
                if (hw1Var.e == null || ca7Var4.O3() || !ve2.p0(hw1Var.e) || !ve2.A(hw1Var.getCurrentAccount(), hw1Var.e, 24)) {
                    tm0Var = tm0Var2;
                } else {
                    tm0Var = tm0Var2;
                    long j = hw1Var.e.linked_monoforum_id;
                    ca7Var4.a1();
                }
                if (!z11 && hw1Var.e == null && hw1Var.h == null && (user = hw1Var.f) != null && !rjc.D(user) && !rjc.B(hw1Var.f) && !rjc.u(hw1Var.f)) {
                    TLRPC.User user2 = hw1Var.f;
                    if (!user2.bot && !rjc.C(user2.id) && (((userFull = hw1Var.t8) == null || !userFull.read_dates_private) && !hw1Var.X7() && ca7Var4.P3() && ca7Var4.q4() && !ca7Var4.Z2() && !ca7Var4.o4() && !ca7Var4.n4() && !ca7Var4.k.media_unread && !ca7Var4.F4() && hw1Var.getConnectionsManager().getCurrentTime() - ca7Var4.k.date < hw1Var.getMessagesController().n4.Z0.f() && !(ca7Var4.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                        z2 = true;
                        TLRPC.User user3 = hw1Var.f;
                        boolean z14 = ((user3 == null && (rjc.B(user3) || rjc.u(hw1Var.f))) || hw1Var.X7() || !ca7Var4.Y2() || (ca7Var4.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                        uz5 J2 = uz5.J(xp8Var, hw1Var.getResourceProvider(), null, !z11 || z13);
                        if (z13) {
                            aq8 aq8Var7 = aq8Var2;
                            uz5Var = J2;
                            aq8Var3 = aq8Var7;
                            ca7Var = ca7Var4;
                            z3 = z12;
                            arrayList = arrayList10;
                            i = 24;
                            hw1Var2 = hw1Var;
                            if (z2) {
                                uz5Var.r(new hb7(aq8Var3.getContext(), 0, ca7Var, new sp8(aq8Var3, (byte) 1), aq8Var3.b), b1f.o(-1, 36));
                                uz5Var.k();
                            } else if (z14) {
                                uz5Var.r(new hb7(aq8Var3.getContext(), 1, ca7Var, new sp8(aq8Var3, (byte) 2), aq8Var3.b), b1f.o(-1, 36));
                                uz5Var.k();
                            }
                        } else {
                            nb7 nb7Var = new nb7(aq8Var2.getContext(), hw1Var.getCurrentAccount(), ca7Var4, hw1Var.e);
                            FrameLayout frameLayout2 = new FrameLayout(aq8Var2.getContext());
                            frameLayout2.addView(nb7Var, b1f.c(36.0f, -1));
                            uz5 M4 = J2.M();
                            c8 c8Var = new c8(0, aq8Var2.b, aq8Var2.getContext(), true, false);
                            c8Var.setItemHeight(44);
                            aq8 aq8Var8 = aq8Var2;
                            c8Var.k(jh6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
                            ca7Var = ca7Var4;
                            c8Var.getTextView().setPadding(jh6.a0 ? 0 : am.M(40.0f), 0, jh6.a0 ? am.M(40.0f) : 0, 0);
                            FrameLayout frameLayout3 = new FrameLayout(aq8Var8.getContext());
                            LinearLayout linearLayout = new LinearLayout(aq8Var8.getContext());
                            hxb.h(jwb.G8, ewbVar, linearLayout);
                            linearLayout.setOrientation(1);
                            hw1 hw1Var6 = hw1Var;
                            ye9 a2 = nb7Var.a();
                            frameLayout3.addView(c8Var);
                            linearLayout.addView(frameLayout3);
                            z3 = z12;
                            linearLayout.addView(new l8(aq8Var8.getContext(), ewbVar), b1f.o(-1, 8));
                            frameLayout3.setOnClickListener(new vp8(J2, (byte) 0));
                            arrayList = arrayList10;
                            i = 24;
                            wp8 wp8Var = new wp8(aq8Var8, nb7Var, hw1Var6, a2, linearLayout, J2, M4);
                            hw1Var2 = hw1Var6;
                            aq8Var3 = aq8Var8;
                            uz5Var = J2;
                            nb7Var.setOnClickListener(wp8Var);
                            linearLayout.addView(a2, b1f.o(-1, -2));
                            M4.q(linearLayout);
                            uz5Var.q(frameLayout2);
                            uz5Var.k();
                        }
                        size = arrayList8.size();
                        for (i2 = 0; i2 < size; i2++) {
                            uz5Var.b(((Integer) arrayList8.get(i2)).intValue(), (CharSequence) arrayList9.get(i2), new yb5((Object) aq8Var3, (Object) qm1Var, ((Integer) arrayList.get(i2)).intValue(), (byte) 28), false);
                        }
                        uz5Var.W(jwb.r1(0.06f, jwb.w0(jwb.E8, ewbVar)));
                        uz5Var.T(tm0Var, o2e.k(ewbVar), false);
                        uz5Var.b0();
                        ViewGroup viewGroup3 = uz5Var.H;
                        aq8Var3.U = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        aq8Var3.U.setPivotY(0.0f);
                        ViewGroup viewGroup4 = xp8Var2;
                        viewGroup4.addView(aq8Var3.U, b1f.e(-2, -2, 51));
                        viewGroup = aq8Var3.U;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new e68(aq8Var3, (byte) 12));
                            aq8Var3.U.setOnTouchListener(new c7(aq8Var3, (byte) 14));
                        }
                        if (z3) {
                            aq8Var4 = aq8Var3;
                            z4 = true;
                        } else {
                            aq8 aq8Var9 = aq8Var3;
                            hw1 hw1Var7 = hw1Var2;
                            ec9 ec9Var = new ec9((hw1Var2.getUserConfig().e() > hw1Var2.a() ? 1 : (hw1Var2.getUserConfig().e() == hw1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, hw1Var2.getCurrentAccount(), aq8Var3.b, aq8Var3.getContext(), hw1Var7);
                            ec9Var.a = true;
                            int M5 = am.M(4.0f) + (jh6.a0 ? 0 : i);
                            int M6 = am.M(4.0f);
                            int M7 = am.M(4.0f);
                            if (!jh6.a0) {
                                i = 0;
                            }
                            ec9Var.setPadding(M5, M6, M7 + i, am.M(22.0f));
                            aq8Var4 = aq8Var9;
                            ca7 ca7Var5 = ca7Var;
                            ec9Var.setDelegate(new mga(aq8Var4, hw1Var7, ca7Var5, ec9Var, (byte) 13));
                            aq8Var4.R = ec9Var;
                            viewGroup4.addView(ec9Var, b1f.e(-2, (int) ((ec9Var.getTopOffset() / am.p) + 52.0f + 22.0f), 51));
                            TLRPC.ChatFull chatFull2 = hw1Var7.s8;
                            z4 = true;
                            ec9Var.m(ca7Var5, chatFull2, true);
                            aq8Var4.R.setTransitionProgress(1.0f);
                        }
                        aq8Var4.e();
                        aq8Var4.f0 = new av1(this, (byte) 0);
                        aq8Var4.show();
                        return z4;
                    }
                }
                z2 = false;
                TLRPC.User user32 = hw1Var.f;
                if (user32 == null) {
                }
                uz5 J22 = uz5.J(xp8Var, hw1Var.getResourceProvider(), null, !z11 || z13);
                if (z13) {
                }
                size = arrayList8.size();
                while (i2 < size) {
                }
                uz5Var.W(jwb.r1(0.06f, jwb.w0(jwb.E8, ewbVar)));
                uz5Var.T(tm0Var, o2e.k(ewbVar), false);
                uz5Var.b0();
                ViewGroup viewGroup32 = uz5Var.H;
                aq8Var3.U = viewGroup32;
                viewGroup32.setPivotX(0.0f);
                aq8Var3.U.setPivotY(0.0f);
                ViewGroup viewGroup42 = xp8Var2;
                viewGroup42.addView(aq8Var3.U, b1f.e(-2, -2, 51));
                viewGroup = aq8Var3.U;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z3) {
                }
                aq8Var4.e();
                aq8Var4.f0 = new av1(this, (byte) 0);
                aq8Var4.show();
                return z4;
            }
        }
        return false;
    }

    @Override // nd2
    public final void s0(td2 td2Var, long j) {
        Bundle k = xz6.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, td2Var.getMessageObject(), null)) {
            eVar.presentFragment(new hw1(k));
        }
    }

    @Override // nd2
    public final String t(long j) {
        TLRPC.Peer peer;
        String C0;
        hw1 hw1Var = this.a;
        if (!rjc.w(hw1Var.f)) {
            TLRPC.Chat chat = hw1Var.e;
            if (chat != null && !ve2.V(chat) && (C0 = hw1Var.getMessagesController().C0(hw1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = hw1Var.r4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return jh6.M0(2131743596, null);
            }
        }
        return null;
    }

    @Override // nd2
    public final void u(td2 td2Var, float f, float f2) {
        hw1 hw1Var = this.a;
        hw1Var.Z5(td2Var, false, false, f, f2, true, false, false);
        hw1Var.A0.getClass();
        hw1Var.Hc(RecyclerView.S(td2Var));
    }

    @Override // nd2
    public final boolean u0(td2 td2Var) {
        int i;
        ca7 messageObject;
        TLRPC.Message message;
        if (td2Var == null) {
            return false;
        }
        hw1 hw1Var = this.a;
        if (hw1Var.getParentActivity() == null) {
            return false;
        }
        i = ((e) hw1Var).currentAccount;
        if (!li7.s1(i).E4() || (messageObject = td2Var.getMessageObject()) == null || (message = messageObject.k) == null || message.rich_message == null) {
            return false;
        }
        if (!messageObject.L2 || message.translatedRichMessage == null) {
            return messageObject.u(hw1Var.e);
        }
        return false;
    }

    @Override // nd2
    public final void u1(td2 td2Var, int i) {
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
        ca7 messageObject = td2Var.getMessageObject();
        File file = null;
        byte b = 1;
        if (i == 19) {
            u11 u11Var = this.a.Cc;
            if (u11Var != null) {
                u11Var.a(true);
            }
            this.a.Cc = td2Var.getMessageObject() != null ? new kv1(this, td2Var, (byte) 2) : null;
            hw1 hw1Var = this.a;
            final u11 u11Var2 = hw1Var.Cc;
            final Activity parentActivity = hw1Var.getParentActivity();
            final ewb resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            u11Var2.d();
            u11Var2.b = new do0(atomicBoolean, (byte) 0);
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
            final String b2 = ho0.b(messageObject);
            TLRPC.Chat M0 = li7.s1(djc.t0).M0(Long.valueOf(-messageObject.a1()));
            final boolean z = M0 != null && ve2.V(M0);
            final long j = messageObject.k.date * 1000;
            xo0.e(messageObject, new xkc(atomicBoolean, u11Var2, z, b2, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) { // from class: eo0
                public final /* synthetic */ AtomicBoolean a;
                public final /* synthetic */ u11 b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ String d;
                public final /* synthetic */ TLRPC.TL_messageMediaGiveaway e;
                public final /* synthetic */ Activity f;
                public final /* synthetic */ ewb g;

                {
                    this.e = tL_messageMediaGiveaway2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override // xkc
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
                    ewb ewbVar = this.g;
                    if (z2) {
                        ho0.d(z3, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, ewbVar);
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        ho0.e(z3, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, ewbVar);
                    }
                }
            }, new wn0(atomicBoolean, u11Var2, (byte) 0));
            return;
        }
        if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z2 = o21.a;
            org.telegram.messenger.a.q();
            v11.u(this.a.getParentActivity(), o21.g);
            return;
        }
        if (i == 84) {
            this.a.La(td2Var);
            return;
        }
        if (i == 80) {
            hw1 hw1Var2 = this.a;
            on onVar = mq8.H1;
            if (hw1Var2.getParentActivity() != null) {
                hw1Var2.showDialog(new mq8(hw1Var2.getContext(), hw1Var2.getCurrentAccount(), messageObject, hw1Var2.getResourceProvider()));
                return;
            }
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 == null || (webPage = messageMedia4.webpage) == null || webPage.cached_page == null) {
                return;
            }
            z02 z02Var = this.a.c4;
            if (z02Var != null) {
                String str = webPage.url;
                vd4 vd4Var = z02Var.n;
                long uptimeMillis = SystemClock.uptimeMillis();
                if (str == null || !str.equals(vd4Var.a) || uptimeMillis - vd4Var.b >= 1000) {
                    vd4Var.a = str;
                    vd4Var.b = uptimeMillis;
                    z02Var.a(messageObject, "open_iv", null, null, false);
                }
            }
            LaunchActivity launchActivity = LaunchActivity.I1;
            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(messageObject) == null) {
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
                user2 = li7.s1(i5).X1(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            hw1 hw1Var3 = this.a;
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
                hw1Var3.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File i1 = am.i1();
                    i1.mkdirs();
                    file = new File(i1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                hw1Var3.showDialog(new cf8(hw1Var3, null, user2, null, file, qe8.i(str2, false), str4, str5, hw1Var3.Ha));
                return;
            } catch (Exception e) {
                lf4.g(e, true);
                return;
            }
        }
        if (i == 30) {
            this.a.presentFragment(new hw1(xz6.k(messageObject.k.media.user_id, "user_id")));
            return;
        }
        if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = li7.s1(i4).X1(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.Z1)) {
                    f = messageObject.Z1.toString();
                } else if (TextUtils.isEmpty(user.phone)) {
                    String str6 = ca7.o1(messageObject.k).phone_number;
                    f = !TextUtils.isEmpty(str6) ? qe8.g().f(str6) : jh6.M0(2131747490, null);
                } else {
                    f = gwb.k(new StringBuilder("+"), user.phone, qe8.g());
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", f);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new gw2(bundle2));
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
            u11 u11Var3 = this.a.Cc;
            if (u11Var3 != null) {
                u11Var3.a(true);
            }
            this.a.Cc = td2Var.getMessageObject() != null ? new kv1(this, td2Var, (byte) 3) : null;
            if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                String group = matcher.group(1);
                i2 = ((e) this.a).currentAccount;
                if (rx6.d0(i2).q0(group) == null) {
                    this.a.Cc.d();
                    TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_inputStickerSetShortName.short_name = group;
                    tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                    i3 = ((e) this.a).currentAccount;
                    this.a.Cc.b = new ae((Object) this, ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getStickerSet, new ca1(b, this, z3)), (byte) 22);
                    return;
                }
            }
            v11.t(this.a.getParentActivity(), Uri.parse(webPage2.url), true, true, false, this.a.Cc, null, false, true, false, false);
            return;
        }
        if (messageObject.r4()) {
            this.a.Z9(messageObject, false, false);
            if (messageObject.T0 != null) {
                u11 u11Var4 = this.a.Cc;
                if (u11Var4 != null) {
                    u11Var4.a(true);
                }
                this.a.Cc = td2Var.getMessageObject() != null ? new kv1(this, td2Var, (byte) 4) : null;
                Activity parentActivity2 = this.a.getParentActivity();
                Uri parse = Uri.parse(messageObject.T0);
                hw1 hw1Var4 = this.a;
                v11.t(parentActivity2, parse, true, false, false, hw1Var4.Cc, null, false, hw1Var4.getMessagesController().n4.K2.f, false, false);
                return;
            }
            return;
        }
        TLRPC.WebPage X1 = messageObject.X1();
        if (X1 == null && (message = messageObject.k) != null && (messageMedia2 = message.media) != null) {
            X1 = messageMedia2.webpage;
        }
        TLRPC.WebPage webPage3 = X1;
        if (webPage3 != null) {
            if (webPage3.attributes != null) {
                for (int i6 = 0; i6 < webPage3.attributes.size(); i6++) {
                    if ((webPage3.attributes.get(i6) instanceof TLRPC.TL_webPageAttributeStory) && (storyItem = (tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) webPage3.attributes.get(i6)).storyItem) != null) {
                        storyItem.dialogId = fi3.n(tL_webPageAttributeStory.peer);
                        tL_webPageAttributeStory.storyItem.messageId = messageObject.f1();
                        tL_webPageAttributeStory.storyItem.messageType = 1;
                        this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, ueb.a(this.a.A0));
                        return;
                    }
                }
            }
            if (this.a.ua(webPage3.url, td2Var, null, messageObject.f1(), 2)) {
                return;
            }
            u11 u11Var5 = this.a.Cc;
            if (u11Var5 != null) {
                u11Var5.a(true);
            }
            this.a.Cc = td2Var.getMessageObject() != null ? new kv1(this, td2Var, b3) : null;
            v11.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.Cc, null, false, true, false, false);
        }
    }

    @Override // nd2
    public final int v0() {
        hw1 hw1Var = this.a;
        fs1 fs1Var = hw1Var.A0;
        if (fs1Var == null) {
            return 0;
        }
        return (fs1Var.getMeasuredHeight() - hw1Var.A0.getPaddingBottom()) - ((int) hw1Var.R9);
    }

    @Override // nd2
    public final void v1(td2 td2Var, boolean z, boolean z2) {
        e(td2Var, z, false, z2);
    }

    @Override // nd2
    public final void w1(ca7 ca7Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            hw1 hw1Var = this.a;
            tx3.D0(hw1Var, ca7Var, hw1Var.jb, str2, str3, str4, str, i, i2, -1, hw1Var.Y7());
        } catch (Throwable th) {
            lf4.g(th, true);
        }
    }

    @Override // nd2
    public final boolean x0(long j) {
        TLRPC.ChatFull N0;
        hw1 hw1Var = this.a;
        TLRPC.Chat chat = hw1Var.e;
        if (chat == null || ve2.V(chat)) {
            return false;
        }
        li7 messagesController = hw1Var.getMessagesController();
        long j2 = hw1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && M0 != null && M0.creator) {
            return true;
        }
        vn6 vn6Var = (vn6) messagesController.s1.f(j2);
        if (vn6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) vn6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override // nd2
    public final void x1(td2 td2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        boolean z2 = (z || !v11.j(str, false, false)) ? z : true;
        hw1 hw1Var = this.a;
        z02 z02Var = hw1Var.c4;
        if (z02Var != null) {
            z02Var.b(td2Var.getMessageObject(), str);
        }
        u11 u11Var = hw1Var.Cc;
        if (u11Var != null) {
            u11Var.a(true);
        }
        hw1Var.Cc = td2Var.getMessageObject() == null ? null : new nv1(this, td2Var);
        if (z2 || v11.g(parse, false, null)) {
            v11.t(hw1Var.getParentActivity(), parse, true, true, false, hw1Var.Cc, null, false, true, false, false);
        } else {
            ck.o0(hw1Var, str, true, true, true, !z2, hw1Var.Cc, webPage, hw1Var.Ha);
        }
    }

    @Override // nd2
    public final void y(td2 td2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        vs5 b;
        String str2;
        boolean isEmpty = TextUtils.isEmpty(str);
        hw1 hw1Var = this.a;
        if (!isEmpty) {
            v11.u(hw1Var.getParentActivity(), "https://" + hw1Var.getMessagesController().P2 + "/nft/" + str);
            return;
        }
        i = ((e) hw1Var).currentAccount;
        bt8 bt8Var = new bt8(hw1Var, i, user, null, null, hw1Var.Ha);
        td2Var.getLocationOnScreen(new int[2]);
        bt8Var.m2 = td2Var.getNameStatusX();
        bt8Var.n2 = td2Var.getNameStatusY();
        bt8Var.q2 = td2Var.getScaleX();
        bt8Var.o2 = td2Var.getLeft();
        bt8Var.p2 = td2Var.getTop();
        bt8Var.r2 = td2Var;
        int f = rjc.f(user);
        if (f < 7) {
            bt8Var.l2 = Integer.valueOf(hw1Var.getThemedColor(jwb.r8[f]));
        } else {
            i2 = ((e) hw1Var).currentAccount;
            bi7 bi7Var = li7.s1(i2).H3;
            ai7 d = bi7Var != null ? bi7Var.d(f) : null;
            bt8Var.l2 = d != null ? Integer.valueOf(d.f()) : null;
        }
        nm nmVar = td2Var.Fa;
        if (nmVar != null && (nmVar.f[0] instanceof pm)) {
            bt8Var.q2 *= 0.95f;
            if (document != null) {
                lf0 lf0Var = new lf0(hw1Var.getParentActivity());
                pob d2 = ur3.d(document.thumbs, jwb.m6, 0.2f, false);
                TLRPC.PhotoSize x = gf4.x(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = vs5.b(document);
                    if (d2 != null) {
                        d2.e = 512;
                        d2.f = 512;
                    }
                    str2 = "160_160_g";
                } else {
                    if (d2 != null && ca7.L2(document, false)) {
                        d2.e = 512;
                        d2.f = 512;
                    }
                    b = vs5.b(document);
                    str2 = "160_160";
                }
                vs5 vs5Var = b;
                String str3 = str2;
                lf0Var.setLayerNum(7);
                lf0Var.setRoundRadius(am.M(4.0f));
                lf0Var.k(vs5Var, str3, vs5.c(x, document), "140_140", d2, document);
                if (ca7.C4(document)) {
                    Integer num = bt8Var.l2;
                    lf0Var.setColorFilter(new PorterDuffColorFilter(num != null ? num.intValue() : hw1Var.getThemedColor(jwb.v6), PorterDuff.Mode.SRC_IN));
                    bt8Var.t2 = ca7.j1(document);
                } else {
                    bt8Var.t2 = ca7.j1(document);
                }
                bt8Var.s2 = lf0Var;
                bt8Var.v2 = true;
            }
        }
        hw1Var.showDialog(bt8Var);
    }

    @Override // nd2
    public final void y1(td2 td2Var) {
        ca7 messageObject = td2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override // nd2
    public final void z(td2 td2Var) {
        ca7 messageObject;
        if (td2Var == null || (messageObject = td2Var.getMessageObject()) == null || messageObject.k == null) {
            return;
        }
        int f1 = messageObject.f1();
        hw1 hw1Var = this.a;
        if (hw1Var.yc == f1 && hw1Var.zc == 7) {
            return;
        }
        TLRPC.InputPeer j1 = hw1Var.getMessagesController().j1(ca7.B0(messageObject.k));
        TL_iv.getRichMessage getrichmessage = new TL_iv.getRichMessage();
        getrichmessage.peer = j1;
        getrichmessage.id = f1;
        u11 u11Var = hw1Var.Cc;
        if (u11Var != null) {
            u11Var.a(true);
            hw1Var.Cc = null;
        }
        int[] iArr = new int[1];
        nr1 nr1Var = new nr1(hw1Var, f1, td2Var, (byte) 2);
        nr1Var.b = new ek1(hw1Var, iArr, (byte) 15);
        hw1Var.Cc = nr1Var;
        nr1Var.d();
        iArr[0] = hw1Var.getConnectionsManager().sendRequestTyped(getrichmessage, new sc((byte) 0), new yn1(hw1Var, nr1Var, iArr, td2Var, messageObject, (byte) 2));
    }

    @Override // nd2
    public final boolean z1() {
        hw1 hw1Var = this.a;
        return hw1Var.m1.getKeyboardHeight() + hw1Var.Ra >= am.M(20.0f);
    }
}
