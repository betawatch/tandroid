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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lv1 implements fd2 {
    public final /* synthetic */ bw1 a;

    public lv1(bw1 bw1Var) {
        this.a = bw1Var;
    }

    @Override // fd2
    public final void A(ld2 ld2Var) {
        e97 messageObject;
        if (ld2Var == null || (messageObject = ld2Var.getMessageObject()) == null || messageObject.k == null) {
            return;
        }
        int f1 = messageObject.f1();
        bw1 bw1Var = this.a;
        if (bw1Var.uc == f1 && bw1Var.vc == 7) {
            return;
        }
        TLRPC.InputPeer j1 = bw1Var.getMessagesController().j1(e97.B0(messageObject.k));
        TL_iv.getRichMessage getrichmessage = new TL_iv.getRichMessage();
        getrichmessage.peer = j1;
        getrichmessage.id = f1;
        k11 k11Var = bw1Var.yc;
        if (k11Var != null) {
            k11Var.a(true);
            bw1Var.yc = null;
        }
        int[] iArr = new int[1];
        er1 er1Var = new er1(bw1Var, f1, ld2Var, (byte) 2);
        er1Var.b = new kk1(bw1Var, iArr, (byte) 14);
        bw1Var.yc = er1Var;
        er1Var.d();
        iArr[0] = bw1Var.getConnectionsManager().sendRequestTyped(getrichmessage, new qc((byte) 0), new qn1(bw1Var, er1Var, iArr, ld2Var, messageObject, (byte) 2));
    }

    @Override // fd2
    public final void A1() {
        hvb hvbVar;
        bw1 bw1Var = this.a;
        if (bw1Var.m1 == null || bw1Var.getParentActivity() == null) {
            return;
        }
        Context context = bw1Var.m1.getContext();
        hvbVar = ((e) bw1Var).resourceProvider;
        ai5.U0(context, bw1Var, hvbVar, null);
    }

    @Override // fd2
    public final void B0(ld2 ld2Var, boolean z) {
        f(ld2Var, z, true, false);
    }

    @Override // fd2
    public final boolean B1(pm pmVar) {
        TLRPC.InputStickerSet j1;
        int i;
        bw1 bw1Var = this.a;
        if (!bw1Var.getMessagesController().N3() && pmVar != null && !pmVar.standard) {
            long documentId = pmVar.getDocumentId();
            TLRPC.Document document = pmVar.document;
            if (document == null) {
                i = ((e) bw1Var).currentAccount;
                document = em.e(i, documentId);
            }
            if (document != null && (j1 = e97.j1(document)) != null) {
                sw6.d0(nic.t0).n0(j1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(j1);
                p04 p04Var = new p04(bw1Var, bw1Var.getParentActivity(), bw1Var.Da, arrayList);
                h04 h04Var = p04Var.l1;
                h04Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(h04Var);
                h04Var.w = imageReceiver;
                if (h04Var.d) {
                    imageReceiver.I();
                }
                h04Var.x = true;
                h04Var.y.e(true, 1.0f);
                h04Var.w.Z(lr5.b(document), "140_140", lr5.c(ze4.x(document.thumbs, 90, false, null, false), document), "140_140", nr3.d(document.thumbs, lvb.m6, 0.2f, true), 0L, null, null, 0);
                h04Var.w.m0(7);
                ImageReceiver imageReceiver2 = h04Var.w;
                imageReceiver2.v0 = true;
                imageReceiver2.u0 = true;
                imageReceiver2.M(1);
                ImageReceiver imageReceiver3 = h04Var.w;
                imageReceiver3.x0 = true;
                imageReceiver3.p0(h04Var);
                boolean X7 = bw1Var.X7();
                p04Var.g0 = X7;
                p04Var.h = X7;
                bw1Var.showDialog(p04Var);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // fd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D0(ld2 ld2Var) {
        e97 messageObject;
        TLRPC.MessageReplies messageReplies;
        int i;
        long j;
        z87 currentMessagesGroup = ld2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (e97) arrayList.get(0);
                e97 e97Var = messageObject;
                messageReplies = e97Var.k.replies;
                if (messageReplies == null) {
                    i = messageReplies.read_max_id;
                    j = messageReplies.channel_id;
                } else {
                    i = -1;
                    j = 0;
                }
                int i2 = i;
                long j2 = j;
                bw1 bw1Var = this.a;
                bw1Var.pa(bw1Var.e.id, e97Var, e97Var.f1(), j2, i2, 0, null);
            }
        }
        messageObject = ld2Var.getMessageObject();
        e97 e97Var2 = messageObject;
        messageReplies = e97Var2.k.replies;
        if (messageReplies == null) {
        }
        int i22 = i;
        long j22 = j;
        bw1 bw1Var2 = this.a;
        bw1Var2.pa(bw1Var2.e.id, e97Var2, e97Var2.f1(), j22, i22, 0, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x04f2, code lost:
    
        if (r0.paid_reactions_available == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x04f8, code lost:
    
        if (r10.isEmpty() != false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0532, code lost:
    
        if (r6.f != null) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x053a, code lost:
    
        if (ne2.p0(r6.e) == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x0540, code lost:
    
        if (r10.isEmpty() != false) goto L159;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x06c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0818 A[LOOP:2: B:227:0x0816->B:228:0x0818, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0880  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0899  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0925  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x07b4  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x04c3  */
    /* JADX WARN: Type inference failed for: r10v43 */
    /* JADX WARN: Type inference failed for: r10v44, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r10v48 */
    /* JADX WARN: Type inference failed for: r10v60 */
    /* JADX WARN: Type inference failed for: r10v61 */
    /* JADX WARN: Type inference failed for: r10v7, types: [boolean, byte] */
    @Override // fd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean E(ld2 ld2Var, TLRPC.TodoItem todoItem) {
        v0c v0cVar;
        TLRPC.TodoItem todoItem2;
        final int i;
        TLRPC.TodoCompletion todoCompletion;
        e97 e97Var;
        String str;
        boolean z;
        bw1 bw1Var;
        v0c v0cVar2;
        int i2;
        e97 e97Var2;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        boolean z4;
        boolean z5;
        im1 im1Var;
        ny5 ny5Var;
        y0c y0cVar;
        boolean z6;
        ArrayList arrayList2;
        bw1 bw1Var2;
        ArrayList arrayList3;
        jm0 jm0Var;
        e97 e97Var3;
        int size;
        int i3;
        ViewGroup viewGroup;
        y0c y0cVar2;
        boolean z7;
        TLRPC.User user;
        TLRPC.User user2;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        String str2;
        ?? r10;
        final byte b;
        String str3;
        Calendar calendar;
        final bw1 bw1Var3 = this.a;
        if (bw1Var3.getParentActivity() != null && bw1Var3.getParentActivity() != null) {
            ok5 ok5Var = bw1Var3.M1;
            if (ok5Var != null && ok5Var.W) {
                ok5Var.f(true);
            }
            zt1 zt1Var = bw1Var3.Q1;
            if (zt1Var != null && zt1Var.W) {
                zt1Var.f(true);
            }
            e97 primaryMessageObject = ld2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia n1 = e97.n1(primaryMessageObject);
            if (primaryMessageObject != null && (n1 instanceof TLRPC.TL_messageMediaToDo)) {
                bw1Var3.v5 = primaryMessageObject;
                bw1Var3.w5 = null;
                final y0c y0cVar3 = new y0c(bw1Var3.getParentActivity(), bw1Var3.getResourceProvider());
                final int i4 = todoItem.id;
                y0cVar3.L = ld2Var;
                y0cVar3.P = i4;
                e97 messageObject = ld2Var.getMessageObject();
                y0cVar3.H = messageObject;
                y0cVar3.I = messageObject != null && messageObject.P3();
                ld2 ld2Var2 = y0cVar3.L;
                v0c v0cVar3 = y0cVar3.c;
                if (ld2Var2 != null) {
                    y0cVar3.M = bw1Var3.R9 - pl.M(4.0f);
                    y0cVar3.N = ld2Var.n;
                    if (ld2Var.getParent() instanceof View) {
                        View view = (View) ld2Var.getParent();
                        y0cVar3.M = view.getY() + y0cVar3.M;
                        y0cVar3.N = view.getY() + y0cVar3.N;
                    }
                    int width = y0cVar3.L.getWidth();
                    int height = y0cVar3.L.getHeight();
                    y0cVar3.L.getHeight();
                    w0c w0cVar = new w0c(y0cVar3, y0cVar3.getContext(), nic.t0, y0cVar3.L.getResourcesProvider(), i4, width, height);
                    y0cVar3.J = w0cVar;
                    y0cVar3.L.r0(w0cVar);
                    y0cVar3.J.s0(y0cVar3.L);
                    y0cVar3.J.setDelegate(new x0c(y0cVar3));
                    w0c w0cVar2 = y0cVar3.J;
                    e97 e97Var4 = y0cVar3.H;
                    z87 currentMessagesGroup = y0cVar3.L.getCurrentMessagesGroup();
                    ld2 ld2Var3 = y0cVar3.L;
                    w0cVar2.z3(e97Var4, currentMessagesGroup, ld2Var3.G, ld2Var3.F, ld2Var3.H, false);
                    v0cVar3.addView(y0cVar3.J, new FrameLayout.LayoutParams(y0cVar3.L.getWidth(), height, 51));
                    wo8 wo8Var = new wo8(y0cVar3.getContext(), nic.t0, y0cVar3.L.getResourcesProvider(), width, height, (byte) 1);
                    y0cVar3.K = wo8Var;
                    y0cVar3.L.t0(wo8Var);
                    y0cVar3.L.r0(y0cVar3.K);
                    y0cVar3.K.s0(y0cVar3.L);
                    y0cVar3.K.setDelegate(new arf((byte) 27));
                    wo8 wo8Var2 = y0cVar3.K;
                    e97 e97Var5 = y0cVar3.H;
                    z87 currentMessagesGroup2 = y0cVar3.L.getCurrentMessagesGroup();
                    ld2 ld2Var4 = y0cVar3.L;
                    wo8Var2.z3(e97Var5, currentMessagesGroup2, ld2Var4.G, ld2Var4.F, ld2Var4.H, false);
                    v0cVar3.addView(y0cVar3.K, new FrameLayout.LayoutParams(y0cVar3.L.getWidth(), height, 51));
                }
                is1 is1Var = y0cVar3.e;
                is1Var.bringToFront();
                v0c v0cVar4 = y0cVar3.d;
                v0cVar4.bringToFront();
                y0cVar3.h.bringToFront();
                is1Var.v(false);
                hvb hvbVar = y0cVar3.a;
                ny5 I = ny5.I(v0cVar3, hvbVar, null);
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) e97.n1(y0cVar3.H);
                int i5 = 0;
                while (true) {
                    v0cVar = v0cVar3;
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
                    v0cVar3 = v0cVar;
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
                if (!y0cVar3.H.q()) {
                    e97Var = primaryMessageObject;
                    str = null;
                    z = false;
                } else if (todoCompletion != null) {
                    long j = todoCompletion.date * 1000;
                    try {
                        calendar = Calendar.getInstance();
                        e97Var = primaryMessageObject;
                    } catch (Exception e) {
                        e = e;
                        e97Var = primaryMessageObject;
                    }
                    try {
                        int i7 = calendar.get(6);
                        int i8 = calendar.get(1);
                        calendar.setTimeInMillis(j);
                        int i9 = calendar.get(6);
                        int i10 = calendar.get(1);
                        str3 = (i9 == i7 && i8 == i10) ? ag6.a0(null, null, 2131743675, ag6.D0().o0().format(new Date(j))) : (i9 + 1 == i7 && i8 == i10) ? ag6.a0(null, null, 2131743674, ag6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? ag6.a0(null, null, 2131743676, ag6.D0().p0().format(new Date(j)), ag6.D0().o0().format(new Date(j))) : ag6.a0(null, null, 2131743676, ag6.D0().B0().format(new Date(j)), ag6.D0().o0().format(new Date(j)));
                        b = 1;
                    } catch (Exception e2) {
                        e = e2;
                        b = 1;
                        ef4.g(e, true);
                        str3 = "LOC_ERR";
                        I.p(14, -1, str3);
                        I.k();
                        str = null;
                        z = false;
                        I.b(R.drawable.msg_cancel, ag6.M0(2131743646, null), new Runnable() { // from class: r0c
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                int i11 = i4;
                                bw1 bw1Var4 = bw1Var3;
                                y0c y0cVar4 = y0cVar3;
                                switch (b2) {
                                    case 0:
                                        jo8 jo8Var = new jo8(bw1Var4);
                                        jo8Var.s0(e97.n1(y0cVar4.H), false, i11);
                                        jo8Var.f0 = new q3a(y0cVar4, bw1Var4, (byte) 13);
                                        bw1Var4.presentFragment(jo8Var);
                                        y0cVar4.b(false);
                                        break;
                                    case 1:
                                        if (bw1Var4.W7()) {
                                            Toast.makeText(y0cVar4.getContext(), ag6.M0(2131748236, null), 1).show();
                                        } else {
                                            w0c w0cVar3 = y0cVar4.J;
                                            w0cVar3.Q3(w0cVar3.e2(i11), false);
                                        }
                                        y0cVar4.b(true);
                                        break;
                                    default:
                                        if (bw1Var4.W7()) {
                                            Toast.makeText(y0cVar4.getContext(), ag6.M0(2131748236, null), 1).show();
                                        } else {
                                            w0c w0cVar4 = y0cVar4.J;
                                            w0cVar4.Q3(w0cVar4.e2(i11), false);
                                        }
                                        y0cVar4.b(true);
                                        break;
                                }
                            }
                        }, false);
                        byte b2 = 3;
                        final ?? r102 = z;
                        if (todoItem2 != null) {
                        }
                        if (y0cVar3.H.u(bw1Var3.e)) {
                        }
                        bw1Var = bw1Var3;
                        v0cVar2 = v0cVar;
                        i2 = 51;
                        I.W(lvb.p1(0.06f, lvb.v0(lvb.E8, hvbVar)));
                        mm0 k = x1e.k(hvbVar);
                        jm0 jm0Var2 = y0cVar3.G;
                        I.T(jm0Var2, k, r102);
                        I.b0();
                        ViewGroup viewGroup2 = I.G;
                        y0cVar3.R = viewGroup2;
                        viewGroup2.setPivotX(0.0f);
                        y0cVar3.R.setPivotY(0.0f);
                        v0cVar4.addView(y0cVar3.R, j0f.e(-2, -2, i2));
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        bw1Var.I6(e97Var, arrayList4, arrayList5, arrayList6);
                        im1 im1Var2 = new im1(bw1Var, (byte) 10);
                        e97Var2 = y0cVar3.H;
                        ArrayList arrayList7 = bw1Var.getMediaDataController().n;
                        if (bw1Var.y()) {
                        }
                        if (e97Var2.l3()) {
                        }
                        if (!z2) {
                        }
                        if (bw1Var.e != null) {
                        }
                        if (!z2) {
                        }
                        z4 = false;
                        TLRPC.User user3 = bw1Var.f;
                        if (user3 == null) {
                        }
                        z5 = r1;
                        ny5 J = ny5.J(v0cVar2, bw1Var.getResourceProvider(), null, !z2 || r1);
                        if (z5) {
                        }
                        size = arrayList.size();
                        i3 = 0;
                        while (i3 < size) {
                        }
                        ny5Var.W(lvb.p1(0.06f, lvb.v0(lvb.E8, hvbVar)));
                        ny5Var.T(jm0Var, x1e.k(hvbVar), false);
                        ny5Var.b0();
                        ViewGroup viewGroup3 = ny5Var.G;
                        y0cVar.T = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        y0cVar.T.setPivotY(0.0f);
                        v0cVar4.addView(y0cVar.T, j0f.e(-2, -2, 51));
                        viewGroup = y0cVar.T;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        y0cVar2.e();
                        y0cVar2.d0 = new uu1(this, (byte) 5);
                        y0cVar2.show();
                        return z7;
                    }
                    I.p(14, -1, str3);
                    I.k();
                    str = null;
                    z = false;
                    I.b(R.drawable.msg_cancel, ag6.M0(2131743646, null), new Runnable() { // from class: r0c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b;
                            int i11 = i4;
                            bw1 bw1Var4 = bw1Var3;
                            y0c y0cVar4 = y0cVar3;
                            switch (b22) {
                                case 0:
                                    jo8 jo8Var = new jo8(bw1Var4);
                                    jo8Var.s0(e97.n1(y0cVar4.H), false, i11);
                                    jo8Var.f0 = new q3a(y0cVar4, bw1Var4, (byte) 13);
                                    bw1Var4.presentFragment(jo8Var);
                                    y0cVar4.b(false);
                                    break;
                                case 1:
                                    if (bw1Var4.W7()) {
                                        Toast.makeText(y0cVar4.getContext(), ag6.M0(2131748236, null), 1).show();
                                    } else {
                                        w0c w0cVar3 = y0cVar4.J;
                                        w0cVar3.Q3(w0cVar3.e2(i11), false);
                                    }
                                    y0cVar4.b(true);
                                    break;
                                default:
                                    if (bw1Var4.W7()) {
                                        Toast.makeText(y0cVar4.getContext(), ag6.M0(2131748236, null), 1).show();
                                    } else {
                                        w0c w0cVar4 = y0cVar4.J;
                                        w0cVar4.Q3(w0cVar4.e2(i11), false);
                                    }
                                    y0cVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                } else {
                    e97Var = primaryMessageObject;
                    str = null;
                    z = false;
                    final byte b3 = 2;
                    I.b(R.drawable.msg_select, ag6.M0(2131743683, null), new Runnable() { // from class: r0c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b3;
                            int i11 = i4;
                            bw1 bw1Var4 = bw1Var3;
                            y0c y0cVar4 = y0cVar3;
                            switch (b22) {
                                case 0:
                                    jo8 jo8Var = new jo8(bw1Var4);
                                    jo8Var.s0(e97.n1(y0cVar4.H), false, i11);
                                    jo8Var.f0 = new q3a(y0cVar4, bw1Var4, (byte) 13);
                                    bw1Var4.presentFragment(jo8Var);
                                    y0cVar4.b(false);
                                    break;
                                case 1:
                                    if (bw1Var4.W7()) {
                                        Toast.makeText(y0cVar4.getContext(), ag6.M0(2131748236, null), 1).show();
                                    } else {
                                        w0c w0cVar3 = y0cVar4.J;
                                        w0cVar3.Q3(w0cVar3.e2(i11), false);
                                    }
                                    y0cVar4.b(true);
                                    break;
                                default:
                                    if (bw1Var4.W7()) {
                                        Toast.makeText(y0cVar4.getContext(), ag6.M0(2131748236, null), 1).show();
                                    } else {
                                        w0c w0cVar4 = y0cVar4.J;
                                        w0cVar4.Q3(w0cVar4.e2(i11), false);
                                    }
                                    y0cVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                }
                byte b22 = 3;
                final ?? r1022 = z;
                if (todoItem2 != null) {
                    I.b(R.drawable.menu_reply, ag6.M0(2131743667, str), new hyb(y0cVar3, bw1Var3, todoItem2, b22), z);
                    if (e97.B0(y0cVar3.H.k) < 0) {
                        kh7 s1 = kh7.s1(y0cVar3.H.K1);
                        String q = uh3.q(s1.b2(e97.B0(y0cVar3.H.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(s1.P2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-e97.B0(y0cVar3.H.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(y0cVar3.H.f1());
                        sb.append("?task=");
                        sb.append(todoItem2.id);
                        String sb2 = sb.toString();
                        str2 = null;
                        r10 = 0;
                        I.b(R.drawable.msg_link, ag6.M0(2131751719, null), new xdb(y0cVar3, sb2, (byte) 29), false);
                    } else {
                        str2 = null;
                        r10 = 0;
                    }
                    I.b(R.drawable.msg_copy, ag6.M0(2131751724, str2), new q0c(y0cVar3, todoItem2, (byte) r10), r10);
                    r1022 = r10;
                }
                if (y0cVar3.H.u(bw1Var3.e)) {
                    I.b(R.drawable.msg_edit, ag6.M0(2131743670, null), new Runnable() { // from class: r0c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b222 = r1022;
                            int i11 = i;
                            bw1 bw1Var4 = bw1Var3;
                            y0c y0cVar4 = y0cVar3;
                            switch (b222) {
                                case 0:
                                    jo8 jo8Var = new jo8(bw1Var4);
                                    jo8Var.s0(e97.n1(y0cVar4.H), false, i11);
                                    jo8Var.f0 = new q3a(y0cVar4, bw1Var4, (byte) 13);
                                    bw1Var4.presentFragment(jo8Var);
                                    y0cVar4.b(false);
                                    break;
                                case 1:
                                    if (bw1Var4.W7()) {
                                        Toast.makeText(y0cVar4.getContext(), ag6.M0(2131748236, null), 1).show();
                                    } else {
                                        w0c w0cVar3 = y0cVar4.J;
                                        w0cVar3.Q3(w0cVar3.e2(i11), false);
                                    }
                                    y0cVar4.b(true);
                                    break;
                                default:
                                    if (bw1Var4.W7()) {
                                        Toast.makeText(y0cVar4.getContext(), ag6.M0(2131748236, null), 1).show();
                                    } else {
                                        w0c w0cVar4 = y0cVar4.J;
                                        w0cVar4.Q3(w0cVar4.e2(i11), false);
                                    }
                                    y0cVar4.b(true);
                                    break;
                            }
                        }
                    }, r1022);
                    if (tL_messageMediaToDo.todo.list.size() > 1) {
                        bw1Var = bw1Var3;
                        v0cVar2 = v0cVar;
                        i2 = 51;
                        I.b(R.drawable.msg_delete, ag6.M0(2131743671, null), new ama((Object) y0cVar3, (Object) tL_messageMediaToDo, i4, (Object) bw1Var, (byte) 12), r1022);
                        I.W(lvb.p1(0.06f, lvb.v0(lvb.E8, hvbVar)));
                        mm0 k2 = x1e.k(hvbVar);
                        jm0 jm0Var22 = y0cVar3.G;
                        I.T(jm0Var22, k2, r1022);
                        I.b0();
                        ViewGroup viewGroup22 = I.G;
                        y0cVar3.R = viewGroup22;
                        viewGroup22.setPivotX(0.0f);
                        y0cVar3.R.setPivotY(0.0f);
                        v0cVar4.addView(y0cVar3.R, j0f.e(-2, -2, i2));
                        ArrayList arrayList42 = new ArrayList();
                        ArrayList arrayList52 = new ArrayList();
                        ArrayList arrayList62 = new ArrayList();
                        bw1Var.I6(e97Var, arrayList42, arrayList52, arrayList62);
                        im1 im1Var22 = new im1(bw1Var, (byte) 10);
                        e97Var2 = y0cVar3.H;
                        ArrayList arrayList72 = bw1Var.getMediaDataController().n;
                        z2 = bw1Var.y() && !bw1Var.W7() && bw1Var.f == null && e97Var2.x2() && !((ne2.T(bw1Var.e) && !bw1Var.e.megagroup) || ne2.p0(bw1Var.e) || arrayList72.isEmpty() || !e97Var2.k.reactions.can_see_list || e97Var2.l4());
                        if (e97Var2.l3()) {
                            arrayList = arrayList42;
                            TLRPC.ChatFull N0 = bw1Var.getMessagesController().N0(-e97Var2.a1());
                            if (N0 != null) {
                                if (!bw1Var.y()) {
                                    if (bw1Var.g4 != 5) {
                                        if (!bw1Var.W7()) {
                                            if (e97Var2.d4()) {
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
                            arrayList = arrayList42;
                            if (!e97Var2.l4() && bw1Var.g4 != 5 && !bw1Var.y() && !bw1Var.W7() && e97Var2.d4()) {
                                if ((r0 = bw1Var.s8) != null) {
                                }
                            }
                            z3 = false;
                        }
                        boolean z8 = (!z2 || bw1Var.W7() || bw1Var.e == null || !e97Var2.P3() || !e97Var2.q4() || e97Var2.Z2() || e97Var2.o4() || e97Var2.n4() || e97Var2.k.media_unread || e97Var2.F4() || ConnectionsManager.getInstance(bw1Var.getCurrentAccount()).getCurrentTime() - e97Var2.k.date >= bw1Var.getMessagesController().n4.Z0.f() || (!ne2.n0(bw1Var.e) && ne2.T(bw1Var.e)) || (chatFull = bw1Var.s8) == null || chatFull.participants_count > bw1Var.getMessagesController().n4.Y0.f() || (e97Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || bw1Var.g4 == 3 || !e97Var2.z() || ne2.p0(bw1Var.e)) ? false : true;
                        if (bw1Var.e != null && !e97Var2.O3() && ne2.p0(bw1Var.e) && ne2.A(bw1Var.getCurrentAccount(), bw1Var.e, 24)) {
                            long j2 = bw1Var.e.linked_monoforum_id;
                            e97Var2.a1();
                        }
                        if (!z2 && bw1Var.e == null && bw1Var.h == null && (user = bw1Var.f) != null && !bjc.D(user) && !bjc.B(bw1Var.f) && !bjc.u(bw1Var.f)) {
                            user2 = bw1Var.f;
                            if (!user2.bot && !bjc.C(user2.id) && (((userFull = bw1Var.t8) == null || !userFull.read_dates_private) && !bw1Var.W7() && e97Var2.P3() && e97Var2.q4() && !e97Var2.Z2() && !e97Var2.o4() && !e97Var2.n4() && !e97Var2.k.media_unread && !e97Var2.F4() && bw1Var.getConnectionsManager().getCurrentTime() - e97Var2.k.date < bw1Var.getMessagesController().n4.a1.f() && !(e97Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                                z4 = true;
                                TLRPC.User user32 = bw1Var.f;
                                boolean z9 = ((user32 == null && (bjc.B(user32) || bjc.u(bw1Var.f))) || bw1Var.W7() || !e97Var2.Y2() || (e97Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                                z5 = z8;
                                ny5 J2 = ny5.J(v0cVar2, bw1Var.getResourceProvider(), null, !z2 || z8);
                                if (z5) {
                                    oa7 oa7Var = new oa7(y0cVar3.getContext(), bw1Var.getCurrentAccount(), e97Var2, bw1Var.e);
                                    FrameLayout frameLayout = new FrameLayout(y0cVar3.getContext());
                                    frameLayout.addView(oa7Var, j0f.c(36.0f, -1));
                                    ny5 M = J2.M();
                                    b8 b8Var = new b8(0, y0cVar3.a, y0cVar3.getContext(), true, false);
                                    b8Var.setItemHeight(44);
                                    z6 = z3;
                                    b8Var.j(ag6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                                    b8Var.getTextView().setPadding(ag6.a0 ? 0 : pl.M(40.0f), 0, ag6.a0 ? pl.M(40.0f) : 0, 0);
                                    FrameLayout frameLayout2 = new FrameLayout(y0cVar3.getContext());
                                    LinearLayout linearLayout = new LinearLayout(y0cVar3.getContext());
                                    jwb.h(lvb.G8, hvbVar, linearLayout);
                                    linearLayout.setOrientation(1);
                                    bw1Var2 = bw1Var;
                                    td9 a = oa7Var.a();
                                    frameLayout2.addView(b8Var);
                                    linearLayout.addView(frameLayout2);
                                    linearLayout.addView(new k8(y0cVar3.getContext(), hvbVar), j0f.o(-1, 8));
                                    frameLayout2.setOnClickListener(new so8(J2, (byte) 1));
                                    arrayList2 = arrayList52;
                                    u0c u0cVar = new u0c(y0cVar3, oa7Var, bw1Var2, a, linearLayout, J2, M);
                                    ny5Var = J2;
                                    y0cVar = y0cVar3;
                                    oa7Var.setOnClickListener(u0cVar);
                                    linearLayout.addView(a, j0f.o(-1, -2));
                                    M.q(linearLayout);
                                    ny5Var.q(frameLayout);
                                    ny5Var.k();
                                    e97Var3 = e97Var2;
                                    arrayList3 = arrayList62;
                                    jm0Var = jm0Var22;
                                    im1Var = im1Var22;
                                } else {
                                    im1Var = im1Var22;
                                    ny5Var = J2;
                                    y0cVar = y0cVar3;
                                    z6 = z3;
                                    arrayList2 = arrayList52;
                                    bw1Var2 = bw1Var;
                                    arrayList3 = arrayList62;
                                    jm0Var = jm0Var22;
                                    if (z4) {
                                        e97Var3 = e97Var2;
                                        ny5Var.r(new ia7(y0cVar.getContext(), 0, e97Var3, new p0c(y0cVar, (byte) 0), y0cVar.a), j0f.o(-1, 36));
                                        ny5Var.k();
                                    } else {
                                        e97Var3 = e97Var2;
                                        if (z9) {
                                            ny5Var.r(new ia7(y0cVar.getContext(), 1, e97Var3, new p0c(y0cVar, (byte) 2), y0cVar.a), j0f.o(-1, 36));
                                            ny5Var.k();
                                        }
                                    }
                                }
                                size = arrayList.size();
                                i3 = 0;
                                while (i3 < size) {
                                    ny5Var.b(((Integer) arrayList.get(i3)).intValue(), (CharSequence) arrayList2.get(i3), new a69((Object) y0cVar, (Object) im1Var, ((Integer) arrayList3.get(i3)).intValue(), (byte) 28), false);
                                    i3++;
                                    arrayList2 = arrayList2;
                                }
                                ny5Var.W(lvb.p1(0.06f, lvb.v0(lvb.E8, hvbVar)));
                                ny5Var.T(jm0Var, x1e.k(hvbVar), false);
                                ny5Var.b0();
                                ViewGroup viewGroup32 = ny5Var.G;
                                y0cVar.T = viewGroup32;
                                viewGroup32.setPivotX(0.0f);
                                y0cVar.T.setPivotY(0.0f);
                                v0cVar4.addView(y0cVar.T, j0f.e(-2, -2, 51));
                                viewGroup = y0cVar.T;
                                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new t0c(y0cVar, (byte) 0));
                                    y0cVar.T.setOnTouchListener(new b7(y0cVar, (byte) 17));
                                }
                                if (z6) {
                                    bw1 bw1Var4 = bw1Var2;
                                    za9 za9Var = new za9((bw1Var2.getUserConfig().e() > bw1Var2.a() ? 1 : (bw1Var2.getUserConfig().e() == bw1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, bw1Var2.getCurrentAccount(), y0cVar.a, y0cVar.getContext(), bw1Var4);
                                    za9Var.a = true;
                                    za9Var.setPadding(pl.M(4.0f) + (ag6.a0 ? 0 : 24), pl.M(4.0f), pl.M(4.0f) + (ag6.a0 ? 24 : 0), pl.M(22.0f));
                                    y0cVar2 = y0cVar;
                                    e97 e97Var6 = e97Var3;
                                    za9Var.setDelegate(new s6d(y0cVar2, bw1Var4, e97Var6, za9Var, false, (byte) 16));
                                    y0cVar2.Q = za9Var;
                                    v0cVar4.addView(za9Var, j0f.e(-2, (int) ((za9Var.getTopOffset() / pl.p) + 52.0f + 22.0f), 51));
                                    z7 = true;
                                    za9Var.m(e97Var6, bw1Var4.s8, true);
                                    y0cVar2.Q.setTransitionProgress(1.0f);
                                } else {
                                    y0cVar2 = y0cVar;
                                    z7 = true;
                                }
                                y0cVar2.e();
                                y0cVar2.d0 = new uu1(this, (byte) 5);
                                y0cVar2.show();
                                return z7;
                            }
                        }
                        z4 = false;
                        TLRPC.User user322 = bw1Var.f;
                        if (user322 == null) {
                        }
                        z5 = z8;
                        ny5 J22 = ny5.J(v0cVar2, bw1Var.getResourceProvider(), null, !z2 || z8);
                        if (z5) {
                        }
                        size = arrayList.size();
                        i3 = 0;
                        while (i3 < size) {
                        }
                        ny5Var.W(lvb.p1(0.06f, lvb.v0(lvb.E8, hvbVar)));
                        ny5Var.T(jm0Var, x1e.k(hvbVar), false);
                        ny5Var.b0();
                        ViewGroup viewGroup322 = ny5Var.G;
                        y0cVar.T = viewGroup322;
                        viewGroup322.setPivotX(0.0f);
                        y0cVar.T.setPivotY(0.0f);
                        v0cVar4.addView(y0cVar.T, j0f.e(-2, -2, 51));
                        viewGroup = y0cVar.T;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        y0cVar2.e();
                        y0cVar2.d0 = new uu1(this, (byte) 5);
                        y0cVar2.show();
                        return z7;
                    }
                }
                bw1Var = bw1Var3;
                v0cVar2 = v0cVar;
                i2 = 51;
                I.W(lvb.p1(0.06f, lvb.v0(lvb.E8, hvbVar)));
                mm0 k22 = x1e.k(hvbVar);
                jm0 jm0Var222 = y0cVar3.G;
                I.T(jm0Var222, k22, r1022);
                I.b0();
                ViewGroup viewGroup222 = I.G;
                y0cVar3.R = viewGroup222;
                viewGroup222.setPivotX(0.0f);
                y0cVar3.R.setPivotY(0.0f);
                v0cVar4.addView(y0cVar3.R, j0f.e(-2, -2, i2));
                ArrayList arrayList422 = new ArrayList();
                ArrayList arrayList522 = new ArrayList();
                ArrayList arrayList622 = new ArrayList();
                bw1Var.I6(e97Var, arrayList422, arrayList522, arrayList622);
                im1 im1Var222 = new im1(bw1Var, (byte) 10);
                e97Var2 = y0cVar3.H;
                ArrayList arrayList722 = bw1Var.getMediaDataController().n;
                if (bw1Var.y()) {
                }
                if (e97Var2.l3()) {
                }
                if (!z2) {
                }
                if (bw1Var.e != null) {
                    long j22 = bw1Var.e.linked_monoforum_id;
                    e97Var2.a1();
                }
                if (!z2) {
                    user2 = bw1Var.f;
                    if (!user2.bot) {
                        z4 = true;
                        TLRPC.User user3222 = bw1Var.f;
                        if (user3222 == null) {
                        }
                        z5 = z8;
                        ny5 J222 = ny5.J(v0cVar2, bw1Var.getResourceProvider(), null, !z2 || z8);
                        if (z5) {
                        }
                        size = arrayList.size();
                        i3 = 0;
                        while (i3 < size) {
                        }
                        ny5Var.W(lvb.p1(0.06f, lvb.v0(lvb.E8, hvbVar)));
                        ny5Var.T(jm0Var, x1e.k(hvbVar), false);
                        ny5Var.b0();
                        ViewGroup viewGroup3222 = ny5Var.G;
                        y0cVar.T = viewGroup3222;
                        viewGroup3222.setPivotX(0.0f);
                        y0cVar.T.setPivotY(0.0f);
                        v0cVar4.addView(y0cVar.T, j0f.e(-2, -2, 51));
                        viewGroup = y0cVar.T;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        y0cVar2.e();
                        y0cVar2.d0 = new uu1(this, (byte) 5);
                        y0cVar2.show();
                        return z7;
                    }
                }
                z4 = false;
                TLRPC.User user32222 = bw1Var.f;
                if (user32222 == null) {
                }
                z5 = z8;
                ny5 J2222 = ny5.J(v0cVar2, bw1Var.getResourceProvider(), null, !z2 || z8);
                if (z5) {
                }
                size = arrayList.size();
                i3 = 0;
                while (i3 < size) {
                }
                ny5Var.W(lvb.p1(0.06f, lvb.v0(lvb.E8, hvbVar)));
                ny5Var.T(jm0Var, x1e.k(hvbVar), false);
                ny5Var.b0();
                ViewGroup viewGroup32222 = ny5Var.G;
                y0cVar.T = viewGroup32222;
                viewGroup32222.setPivotX(0.0f);
                y0cVar.T.setPivotY(0.0f);
                v0cVar4.addView(y0cVar.T, j0f.e(-2, -2, 51));
                viewGroup = y0cVar.T;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z6) {
                }
                y0cVar2.e();
                y0cVar2.d0 = new uu1(this, (byte) 5);
                y0cVar2.show();
                return z7;
            }
        }
        return false;
    }

    @Override // fd2
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
        if (ld2Var == null || document == null) {
            return;
        }
        bw1 bw1Var = this.a;
        if (bw1Var.getParentLayout() == null || !X1(ld2Var)) {
            return;
        }
        boolean K3 = e97.K3(document);
        ld2Var.setScrimBlockBounds(rectF);
        ny5 K = ny5.K(bw1Var, ld2Var);
        K.b(R.drawable.msg_download, ag6.M0(K3 ? 2131745583 : 2131745603, null), new no1(this, ld2Var, document, (byte) 6), false);
        K.p = new wu1(ld2Var, rectF, (byte) 0);
        K.c0();
    }

    @Override // fd2
    public final void G(ld2 ld2Var) {
        e97 messageObject = ld2Var.getMessageObject();
        messageObject.k.summarizedOpen = !r1.summarizedOpen;
        messageObject.h6(true);
        bw1 bw1Var = this.a;
        bw1Var.getMessagesStorage().a2(e97.B0(messageObject.k), messageObject.k);
        bw1Var.getMessagesController().l4.h(messageObject, true, false);
        f(ld2Var, true, false, true);
    }

    @Override // fd2
    public final void G1(ld2 ld2Var, TLObject tLObject, boolean z) {
        zo5 zo5Var;
        int i;
        int i2;
        zo5 zo5Var2;
        bw1 bw1Var = this.a;
        if (bw1Var.getParentActivity() == null || tLObject == null) {
            return;
        }
        zo5Var = ((e) bw1Var).parentLayout;
        if (zo5Var != null) {
            zo5Var2 = ((e) bw1Var).parentLayout;
            if (((ActionBarLayout) zo5Var2).w()) {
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
            if (ne2.V(z2 ? (TLRPC.Chat) tLObject : null)) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                i = ((e) bw1Var).currentAccount;
                long j = -chat.id;
                long j2 = chat.min ? 0L : chat.access_hash;
                i2 = ((e) bw1Var).currentAccount;
                jd4 jd4Var = new jd4(j, j2, 0, "open_channel", null, "channel_rec", null, gd4.g(i2), Utilities.b.nextLong());
                String i3 = gd4.i(i);
                if (i3 != null) {
                    gd4.e.postRunnable(new zc4(i3, jd4Var, b));
                }
            }
            bw1Var.presentFragment(new bw1(bundle));
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, bw1Var.getResourceProvider(), bw1Var.getParentActivity());
        jwb.h(lvb.G8, bw1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        b8 b8Var = new b8(bw1Var.getParentActivity(), false, false);
        b8Var.j(ag6.M0(2131747485, null), R.drawable.msg_channel, null);
        b8Var.setMinimumWidth(rt7.p2);
        b8Var.setOnClickListener(new s91(this, (byte) 9));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(b8Var);
        b8 b8Var2 = new b8(bw1Var.getParentActivity(), false, false);
        b8Var2.j(ag6.M0(2131746336, null), R.drawable.msg_addbot, null);
        b8Var2.setMinimumWidth(rt7.p2);
        b8Var2.setOnClickListener(new c0(this, (TLRPC.Chat) tLObject, ld2Var, (byte) 19));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(b8Var2);
        bw1 bw1Var2 = new bw1(bundle);
        bw1Var2.ia = true;
        bw1Var.presentFragmentAsPreviewWithMenu(bw1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
        bw1Var.p5();
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x00ff, code lost:
    
        if (uh3.n(r5) != r8.l6) goto L77;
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
    @Override // fd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(ld2 ld2Var, int i, float f, float f2, boolean z) {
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
        e97 e97Var;
        TLRPC.MessageReplyHeader messageReplyHeader6;
        TLRPC.MessageReplyHeader messageReplyHeader7;
        TLRPC.Message message3;
        TL_stories.StoryItem storyItem;
        a aVar;
        boolean b = b();
        bw1 bw1Var = this.a;
        if (!b && !z) {
            aVar = ((e) bw1Var).actionBar;
            if ((aVar.C() || bw1Var.b8()) && !bw1Var.w9.y(ld2Var.getMessageObject())) {
                bw1Var.Ra(ld2Var, f, f2, !ld2Var.E2(f));
                return;
            }
            return;
        }
        if (bjc.B(bw1Var.f)) {
            Z0(ld2Var);
            return;
        }
        e97 messageObject = ld2Var.getMessageObject();
        if (messageObject != null) {
            if (messageObject.f4() && (storyItem = (message3 = messageObject.k).replyStory) != null) {
                if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    zt2.u(null, 2131744201, c41.b0(bw1Var), R.raw.story_bomb1, 36);
                    return;
                }
                storyItem.dialogId = uh3.n(message3.reply_to.peer);
                storyItem.messageId = messageObject.f1();
                storyItem.messageType = 3;
                deb.b(storyItem, bw1Var.f);
                bw1Var.getOrCreateStoryViewer().J(bw1Var.getParentActivity(), storyItem, udb.a(bw1Var.A0));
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
                long j2 = bw1Var.l6;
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
                                    j2 = uh3.n(peer2);
                                }
                                j = Long.MAX_VALUE;
                            } else {
                                TLRPC.Peer peer3 = messageFwdHeader.saved_from_peer;
                                if (peer3 != null) {
                                    j2 = uh3.n(peer3);
                                }
                                j = Long.MAX_VALUE;
                            }
                        }
                    } else {
                        if (!(peer instanceof TLRPC.TL_peerUser)) {
                            long n = uh3.n(peer);
                            z2 = true;
                            j = n;
                            str3 = str2;
                            M0 = j >= 0 ? bw1Var.getMessagesController().M0(Long.valueOf(-j)) : null;
                            if (j != Long.MAX_VALUE) {
                                boolean z3 = z2;
                                if (j == bw1Var.l6 || M0 == null || ne2.t0(M0) || (!M0.left && !M0.kicked)) {
                                    if (((j == bw1Var.l6 && (!ne2.c0(bw1Var.e) || !z3)) || j == Long.MAX_VALUE) && (bw1Var.g4 != 3 || ((e97Var = messageObject.C) != null && e97Var.Q1() == bw1Var.c()))) {
                                        int i2 = bw1Var.g4;
                                        if (i2 == 2 || i2 == 1) {
                                            bw1Var.p9.l(i);
                                            bw1Var.finishFragment();
                                            return;
                                        }
                                        if (bArr != 0) {
                                            bw1Var.k8 = bArr;
                                        } else if (num != null) {
                                            bw1Var.j8 = num;
                                        } else {
                                            TLRPC.Message message5 = messageObject.k;
                                            if (message5 != null && (messageReplyHeader5 = message5.reply_to) != null && messageReplyHeader5.quote) {
                                                bw1Var.g8 = true;
                                                bw1Var.i8 = messageReplyHeader5.quote_text;
                                                bw1Var.l8 = r9;
                                                bw1Var.f8 = true;
                                            }
                                        }
                                        zb7 zb7Var = new zb7((Object) this, i, (Object) messageObject, (Object) num, (Object) bArr, (byte) 10);
                                        if (!bw1Var.D0.O) {
                                            zb7Var.run();
                                            return;
                                        }
                                        bw1Var.G3 = false;
                                        bw1Var.Lb(false, true, false);
                                        bw1Var.od(bw1Var.getMediaDataController().e0(), bw1Var.getMediaDataController().f1, bw1Var.getMediaDataController().k0());
                                        pl.f3(zb7Var, 80L);
                                        return;
                                    }
                                    Integer num2 = num;
                                    byte[] bArr3 = bArr;
                                    if (LaunchActivity.H1 != null) {
                                        k11 k11Var = bw1Var.yc;
                                        if (k11Var != null) {
                                            k11Var.a(false);
                                            bw1Var.yc = null;
                                        }
                                        LaunchActivity launchActivity = LaunchActivity.H1;
                                        final iu iuVar = new iu(this, messageObject, ld2Var);
                                        bw1Var.yc = iuVar;
                                        int f1 = messageObject.f1();
                                        ArrayList arrayList = launchActivity.e0;
                                        if (j < 0 && (M02 = kh7.s1(launchActivity.P).M0(Long.valueOf(-j))) != null && ne2.c0(M02)) {
                                            iuVar.d();
                                            final byte b2 = 0;
                                            launchActivity.l0(j, Integer.valueOf(i), str3, num2, bArr3, new Runnable() { // from class: x46
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b3 = b2;
                                                    iu iuVar2 = iuVar;
                                                    switch (b3) {
                                                        case 0:
                                                            String str5 = LaunchActivity.C1;
                                                            iuVar2.c(false);
                                                            break;
                                                        default:
                                                            String str6 = LaunchActivity.C1;
                                                            iuVar2.c(false);
                                                            break;
                                                    }
                                                }
                                            }, f1, r9);
                                            return;
                                        }
                                        String str5 = str3;
                                        int i3 = r9;
                                        iuVar.d();
                                        Bundle bundle = new Bundle();
                                        if (j >= 0) {
                                            bundle.putLong("user_id", j);
                                        } else {
                                            long j3 = -j;
                                            TLRPC.Chat M03 = kh7.s1(launchActivity.P).M0(Long.valueOf(j3));
                                            if (M03 != null && M03.forum) {
                                                final byte b3 = 1;
                                                launchActivity.l0(j, Integer.valueOf(i), str5, num2, bArr3, new Runnable() { // from class: x46
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        byte b32 = b3;
                                                        iu iuVar2 = iuVar;
                                                        switch (b32) {
                                                            case 0:
                                                                String str52 = LaunchActivity.C1;
                                                                iuVar2.c(false);
                                                                break;
                                                            default:
                                                                String str6 = LaunchActivity.C1;
                                                                iuVar2.c(false);
                                                                break;
                                                        }
                                                    }
                                                }, f1, i3);
                                                return;
                                            }
                                            bundle.putLong("chat_id", j3);
                                        }
                                        bundle.putInt("message_id", i);
                                        e eVar = !arrayList.isEmpty() ? (e) a10.g(1, arrayList) : null;
                                        if (eVar == null || kh7.s1(launchActivity.P).C(bundle, eVar, null, null)) {
                                            pl.e3(new k46(launchActivity, bundle, bArr3, i, num2, str5, i3, j, iuVar, eVar));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            message2 = messageObject.k;
                            if (message2 != null || (messageReplyHeader4 = message2.reply_to) == null || TextUtils.isEmpty(messageReplyHeader4.quote_text) || !messageObject.c1 || messageObject.d1 || messageObject.Q5()) {
                                TLRPC.Message message6 = messageObject.k;
                                c41.b0(bw1Var).Q(R.raw.error, 36, ag6.M0((message6 == null && (messageReplyHeader3 = message6.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? ne2.T(M0) ? 2131746106 : 2131746107 : 2131746105 : (M0 == null && M0.megagroup) ? 2131745928 : !ne2.T(M0) ? 2131745929 : 2131745930, null)).k(true);
                            } else {
                                messageObject.d1 = true;
                                bw1Var.Zc(messageObject, true);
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
                    c41.b0(bw1Var).Q(R.raw.error, 36, ag6.M0((message62 == null && (messageReplyHeader3 = message62.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? ne2.T(M0) ? 2131746106 : 2131746107 : 2131746105 : (M0 == null && M0.megagroup) ? 2131745928 : !ne2.T(M0) ? 2131745929 : 2131745930, null)).k(true);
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
                c41.b0(bw1Var).Q(R.raw.error, 36, ag6.M0((message622 == null && (messageReplyHeader3 = message622.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? ne2.T(M0) ? 2131746106 : 2131746107 : 2131746105 : (M0 == null && M0.megagroup) ? 2131745928 : !ne2.T(M0) ? 2131745929 : 2131745930, null)).k(true);
            }
            num = Integer.valueOf(messageReplyHeader7.todo_item_id);
            str = null;
            str2 = str;
            bArr = str;
            long j22 = bw1Var.l6;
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
            c41.b0(bw1Var).Q(R.raw.error, 36, ag6.M0((message6222 == null && (messageReplyHeader3 = message6222.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? ne2.T(M0) ? 2131746106 : 2131746107 : 2131746105 : (M0 == null && M0.megagroup) ? 2131745928 : !ne2.T(M0) ? 2131745929 : 2131745930, null)).k(true);
        }
    }

    @Override // fd2
    public final boolean H0(ld2 ld2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        int i;
        int i2;
        boolean m3 = e97.m3(ld2Var.getMessageObject().k);
        bw1 bw1Var = this.a;
        if (m3) {
            TLRPC.Message message = ld2Var.getMessageObject().k;
            long n = uh3.n(message != null ? message.from_id : null);
            c41 b0 = c41.b0(bw1Var);
            i2 = ((e) bw1Var).currentAccount;
            b0.Q(R.raw.passcode_lock_close, 36, pl.U2(ag6.a0(null, null, 2131743681, uh3.k(i2, n)))).k(true);
            return false;
        }
        if (!ld2Var.getMessageObject().q()) {
            TLRPC.Message message2 = ld2Var.getMessageObject().k;
            long n2 = uh3.n(message2 != null ? message2.from_id : null);
            c41 b02 = c41.b0(bw1Var);
            i = ((e) bw1Var).currentAccount;
            b02.Q(R.raw.passcode_lock_close, 36, pl.U2(ag6.a0(null, null, 2131743682, uh3.k(i, n2)))).k(true);
            return false;
        }
        if (!bw1Var.getUserConfig().p()) {
            c41.b0(bw1Var).Q(R.raw.star_premium_2, 36, pl.P2(ag6.M0(2131743658, null), -1, 2, new uu1(this, (byte) 9), null)).k(true);
            return false;
        }
        final long M = ne2.M(bw1Var.e, bw1Var.s8, true);
        final kea sendMessagesHelper = bw1Var.getSendMessagesHelper();
        final e97 messageObject = ld2Var.getMessageObject();
        sendMessagesHelper.getClass();
        if (messageObject == null) {
            return true;
        }
        final int hash = Objects.hash(Long.valueOf(e97.B0(messageObject.k)), Integer.valueOf(messageObject.f1()), Integer.valueOf(todoItem.id));
        sendMessagesHelper.I.put(Integer.valueOf(hash), Boolean.valueOf(z));
        TLRPC.TL_messages_toggleTodoCompleted tL_messages_toggleTodoCompleted = new TLRPC.TL_messages_toggleTodoCompleted();
        tL_messages_toggleTodoCompleted.msg_id = messageObject.f1();
        tL_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().j1(e97.B0(messageObject.k));
        if (z) {
            tL_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
        } else {
            tL_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
        }
        sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_toggleTodoCompleted, new RequestDelegate() { // from class: vda
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                kea keaVar = kea.this;
                final boolean z2 = z;
                if (tL_error == null) {
                    final ak7 messagesStorage = keaVar.getMessagesStorage();
                    e97 e97Var = messageObject;
                    final long B0 = e97.B0(e97Var.k);
                    final int f1 = e97Var.f1();
                    final int i3 = todoItem.id;
                    final long e = messagesStorage.getUserConfig().e();
                    final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                    vq3 vq3Var = messagesStorage.a;
                    final long j = M;
                    vq3Var.b(new Runnable() { // from class: fj7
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
                            ak7 ak7Var = ak7.this;
                            long j2 = B0;
                            int i4 = f1;
                            long j3 = e;
                            long j4 = j;
                            int i5 = i3;
                            boolean z3 = z2;
                            int i6 = currentTime;
                            SQLiteCursor sQLiteCursor3 = null;
                            try {
                                sQLiteCursor = ak7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
                                try {
                                    if (sQLiteCursor.next() && (byteBufferValue2 = sQLiteCursor.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), true);
                                        TLdeserialize.readAttachPath(byteBufferValue2, j3);
                                        byteBufferValue2.reuse();
                                        sQLiteCursor.dispose();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                                            e97.a6(ak7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia, i5, z3, i6);
                                            sQLitePreparedStatement = ak7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                                            try {
                                                sQLitePreparedStatement.requery();
                                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                                e97.r5(TLdeserialize);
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
                                                    ef4.g(e, true);
                                                    if (sQLiteCursor != null) {
                                                        sQLiteCursor.dispose();
                                                        sQLiteCursor = null;
                                                    }
                                                    if (sQLitePreparedStatement2 != null) {
                                                        sQLitePreparedStatement2.dispose();
                                                        sQLitePreparedStatement3 = null;
                                                        if (ak7Var.u0(5, j2)) {
                                                        }
                                                    } else {
                                                        sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                                        if (ak7Var.u0(5, j2)) {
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
                                if (ak7Var.u0(5, j2)) {
                                    try {
                                        sQLiteCursor2 = sQLiteCursor;
                                        try {
                                            queryFinalized = ak7Var.b.queryFinalized("SELECT data FROM messages_topics WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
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
                                            ef4.g(e, true);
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
                                            e97.a6(ak7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia2, i5, z3, i6);
                                            queryFinalized.dispose();
                                            try {
                                                SQLitePreparedStatement executeFast = ak7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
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
                                                        ef4.g(e, true);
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
                    keaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                }
                pl.e3(new u84((Object) keaVar, hash, z2, (byte) 3));
            }
        });
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v9, types: [org.telegram.tgnet.TLRPC$ChatParticipant] */
    /* JADX WARN: Type inference failed for: r8v0, types: [lv1] */
    @Override // fd2
    public final void H1(ld2 ld2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull N0;
        TLRPC.User currentUser = ld2Var.getCurrentUser();
        bw1 bw1Var = this.a;
        if (!pl.E1(bw1Var.getParentActivity()) || (chat = bw1Var.e) == null || currentUser == null || ne2.V(chat)) {
            return;
        }
        kh7 messagesController = bw1Var.getMessagesController();
        long j = bw1Var.e.id;
        long j2 = currentUser.id;
        lm6 lm6Var = (lm6) messagesController.s1.f(j);
        if (lm6Var == null && (N0 = messagesController.N0(j)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j2) {
                    break;
                }
            }
        }
        chatParticipant = (TLObject) lm6Var.f(j2);
        e(ld2Var, chatParticipant);
    }

    @Override // fd2
    public final void J0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        bw1 bw1Var = this.a;
        if (bw1Var.a8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) nob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (bw1Var.getParentActivity() != null) {
            if (bw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                ns1 ns1Var = bw1Var.a0;
                e97 messageObject = ld2Var.getMessageObject();
                e97 messageObject2 = ld2Var.getMessageObject();
                dr1 dr1Var = null;
                String str = tL_inlineButtonTypeUrl != null ? tL_inlineButtonTypeUrl.url : null;
                k11 k11Var = bw1Var.yc;
                if (k11Var != null) {
                    k11Var.a(true);
                    bw1Var.yc = null;
                }
                if (str == null || ld2Var.getMessageObject() == null) {
                    bw1Var.yc = null;
                } else {
                    dr1Var = new dr1(bw1Var, ld2Var.getMessageObject().f1(), str, ld2Var, (byte) 1);
                    bw1Var.yc = dr1Var;
                }
                ns1Var.u0(keyboardButtonProto, messageObject, messageObject2, dr1Var);
            }
        }
    }

    @Override // fd2
    public final void J1(ld2 ld2Var) {
        e97 messageObject = ld2Var.getMessageObject();
        bw1 bw1Var = this.a;
        bw1Var.v5 = messageObject;
        bw1Var.C7();
    }

    @Override // fd2
    public final boolean K() {
        SparseArray[] sparseArrayArr = this.a.o6;
        return sparseArrayArr[1].size() + sparseArrayArr[0].size() > 0;
    }

    @Override // fd2
    public final void K0(ld2 ld2Var) {
        int i;
        int i2;
        zr1 zr1Var;
        e97 primaryMessageObject = ld2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.c3 = !primaryMessageObject.c3;
            primaryMessageObject.M1 = true;
            bw1 bw1Var = this.a;
            wr1 wr1Var = bw1Var.A0;
            if (wr1Var != null && (zr1Var = bw1Var.C0) != null && zr1Var.y < 0) {
                for (int childCount = wr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = bw1Var.A0.getChildAt(childCount);
                    bw1Var.A0.getClass();
                    i = RecyclerView.S(childAt);
                    if (i >= 0) {
                        if (!(childAt instanceof ld2)) {
                            if (childAt instanceof em1) {
                                i2 = bw1Var.h7(childAt);
                                break;
                            }
                        } else {
                            if (((ld2) childAt).getCurrentMessagesGroup() == null) {
                                i2 = bw1Var.h7(childAt);
                                break;
                            }
                        }
                    }
                }
            }
            i = -1;
            i2 = 0;
            bw1Var.ad(primaryMessageObject, false);
            ok5 ok5Var = bw1Var.P1;
            if (ok5Var != null) {
                ok5Var.f(true);
            }
            if (i < 0 || ld2Var.getCurrentMessagesGroup() != null) {
                return;
            }
            bw1Var.C0.g1(i, i2);
        }
    }

    @Override // fd2
    public final qk8 K1() {
        return this.a.Va;
    }

    @Override // fd2
    public final void L0(ld2 ld2Var, float f, float f2) {
        this.a.Y5(ld2Var, true, false, f, f2, false, false, false);
    }

    @Override // fd2
    public final void L1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new zl2(str2, str, false), 0, spannableString.length(), 33);
        pl.g(spannableString);
        c41.b0(this.a).i(ag6.M0(2131751979, null)).j();
    }

    @Override // fd2
    public final void M(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
        t02 t02Var;
        bw1 bw1Var = this.a;
        if (!z && (t02Var = bw1Var.c4) != null) {
            t02Var.b(ld2Var.getMessageObject(), characterStyle instanceof yfc ? "@" : (!(characterStyle instanceof URLSpan) || (characterStyle instanceof pr4)) ? null : ((URLSpan) characterStyle).getURL());
        }
        bw1Var.m6(characterStyle, z, ld2Var.getMessageObject(), ld2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[RETURN] */
    @Override // fd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean M1(long j) {
        TLRPC.ChatFull N0;
        bw1 bw1Var = this.a;
        TLRPC.Chat chat = bw1Var.e;
        if (chat != null && !ne2.V(chat)) {
            kh7 messagesController = bw1Var.getMessagesController();
            long j2 = bw1Var.e.id;
            if (j2 == j) {
                messagesController.getClass();
                return true;
            }
            lm6 lm6Var = (lm6) messagesController.s1.f(j2);
            if (lm6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
                for (int i = 0; i < N0.participants.participants.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                    if (chatParticipant.user_id == j) {
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            return true;
                        }
                    }
                }
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) lm6Var.f(j);
            if ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant instanceof TLRPC.TL_channelParticipantCreator)) {
            }
        }
        return false;
    }

    @Override // fd2
    public final boolean N() {
        bw1 bw1Var = this.a;
        return bjc.B(bw1Var.f) || bjc.D(bw1Var.f);
    }

    @Override // fd2
    public final String N0(ld2 ld2Var) {
        bw1 bw1Var;
        int i;
        if (ld2Var.getMessageObject() == null || (i = (bw1Var = this.a).uc) == 0 || i != ld2Var.getMessageObject().f1() || bw1Var.vc != 3) {
            return null;
        }
        return bw1Var.xc;
    }

    @Override // fd2
    public final void N1(ld2 ld2Var, z98 z98Var) {
        TLRPC.Message message;
        if (ld2Var == null) {
            z98Var.run();
            return;
        }
        e97 messageObject = ld2Var.getMessageObject();
        if (messageObject == null || ((messageObject.o4() && !messageObject.Z2()) || (message = messageObject.k) == null || message.rich_message == null)) {
            z98Var.run();
        } else {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
        }
    }

    @Override // fd2
    public final int O() {
        return this.a.g4;
    }

    @Override // fd2
    public final void O0(ld2 ld2Var) {
        float M;
        if (ld2Var.getMessageObject().z3()) {
            R0();
            return;
        }
        bw1 bw1Var = this.a;
        if (bw1Var.A3 || bw1Var.A0 == null || bw1Var.getParentActivity() == null || bw1Var.fragmentView == null) {
            return;
        }
        if (bw1Var.J2 == null) {
            int indexOfChild = bw1Var.m1.indexOfChild(bw1Var.U);
            if (indexOfChild == -1) {
                return;
            }
            ok5 x4 = bw1Var.x4(250.0f, 3, indexOfChild + 1, false);
            bw1Var.J2 = x4;
            x4.u(ag6.M0(2131749075, null));
        }
        e97 messageObject = ld2Var.getMessageObject();
        if (messageObject != null) {
            TLRPC.User currentUser = ld2Var.getCurrentUser();
            if (currentUser == null || currentUser.id != 0) {
                float M2 = pl.M(22.0f);
                M = (messageObject.P3() || !ld2Var.z9 || ld2Var.k9 == null) ? M2 : pl.M(20.0f) + M2;
            } else {
                M = (ld2Var.getMeasuredHeight() - Math.max(0, ld2Var.getBottom() - ((View) ld2Var.getParent()).getMeasuredHeight())) - pl.M(50.0f);
            }
            if (bw1Var.w7(ld2Var, M) > pl.M(80.0f)) {
                bw1Var.J2.x(bw1Var.v7(ld2Var, ld2Var.getForwardNameCenterX()), bw1Var.w7(ld2Var, M) - pl.M(4.0f), true);
            }
        }
    }

    @Override // fd2
    public final void O1(ld2 ld2Var) {
        e97 messageObject = ld2Var.getMessageObject();
        if (messageObject == null || messageObject.D != 27) {
            return;
        }
        messageObject.Z5();
        messageObject.M1 = true;
        ld2Var.J1();
        ld2Var.requestLayout();
        this.a.D0.M(messageObject, false, false);
    }

    @Override // fd2
    public final void P(ld2 ld2Var) {
        e97 primaryMessageObject = ld2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.ad(primaryMessageObject, false);
    }

    @Override // fd2
    public final int Q(ld2 ld2Var) {
        kn8 kn8Var;
        bw1 bw1Var = this.a;
        if (!bw1Var.Bd.f || (kn8Var = bw1Var.Kd) == null || kn8Var.n != ld2Var || kn8Var.a.getWidth() <= 0) {
            return 0;
        }
        return bw1Var.Kd.a.getHeight();
    }

    @Override // fd2
    public final boolean Q0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        e97 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (ld2Var != null && pageBlock != null) {
            bw1 bw1Var = this.a;
            if (bw1Var.getParentActivity() != null && (messageObject = ld2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.y2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.y2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    rq9 rq9Var = (rq9) arrayList2.get(i);
                    if (rq9Var instanceof er9) {
                        arrayList.add(((er9) rq9Var).t0);
                    } else if (rq9Var instanceof qr9) {
                        arrayList.add(((qr9) rq9Var).t0);
                    } else if (rq9Var instanceof wq9) {
                        ArrayList arrayList3 = ((wq9) rq9Var).a0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((lq9) obj).b);
                        }
                    } else if (rq9Var instanceof ir9) {
                        ArrayList arrayList4 = ((ir9) rq9Var).a0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((lq9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.T1(null, bw1Var, null);
                    return r0.m1(null, null, null, null, null, null, null, indexOf, new su1(bw1Var, arrayList), null, 0L, 0L, 0L, true, new ru1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override // fd2
    public final void R(ld2 ld2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        bw1 bw1Var = this.a;
        if (bw1Var.getParentActivity() != null) {
            if (bw1Var.wa == null) {
                c89 c89Var = new c89(bw1Var.getParentActivity());
                bw1Var.wa = c89Var;
                bw1Var.m1.addView(c89Var, j0f.e(-1, -1, 48));
            }
            c89 c89Var2 = bw1Var.wa;
            HashMap hashMap = c89Var2.a;
            ArrayList arrayList = c89Var2.c;
            arrayList.clear();
            int i = c89Var2.d;
            nic h = nic.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.W) {
                ArrayList arrayList2 = sw6.d0(i).j1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && kh7.s1(i).X1(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = kh7.s1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !uh3.B(j3)) {
                        if (uh3.D(dialog.id)) {
                            TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(dialog.id));
                            if (X1 != null && !bjc.v(X1) && !bjc.z(X1) && !bjc.C(X1.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(-dialog.id));
                            if (M0 != null && !M0.forum && !ne2.r0(M0) && ((!M0.gigagroup || ne2.N(M0)) && (!ne2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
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
            String b = c89.b(ld2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && uh3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                b89 b89Var = new b89(c89Var2, ld2Var, arrayList5, new qy8(c89Var2, b, (byte) 20));
                b89Var.setBounds(0, 0, c89Var2.getMeasuredWidth(), c89Var2.getMeasuredHeight());
                b89Var.setCallback(c89Var2);
                if (hashMap.containsKey(b)) {
                    return;
                }
                hashMap.put(b, b89Var);
            }
        }
    }

    @Override // fd2
    public final void R0() {
        bw1 bw1Var = this.a;
        bw1Var.i6();
        UndoView undoView = bw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, bw1Var.l6, null);
    }

    @Override // fd2
    public final kw1 S() {
        return this.a.Oc;
    }

    @Override // fd2
    public final boolean S1(e97 e97Var) {
        return !this.a.s.containsKey(e97Var);
    }

    @Override // fd2
    public final void T(e97 e97Var) {
        this.a.s.put(e97Var, Boolean.TRUE);
    }

    @Override // fd2
    public final void T0(ld2 ld2Var) {
        bw1 bw1Var = this.a;
        if (!bw1Var.getMessagesController().h5()) {
            qd qdVar = new qd(3, null, bw1Var.getParentActivity());
            qdVar.q(200L);
            bw1Var.getMessagesController().R0(new tt(this, qdVar, ld2Var, (byte) 10));
        } else {
            if (ld2Var.getMessageObject() != null) {
                ld2Var.getMessageObject().t2 = Boolean.FALSE;
            }
            ld2Var.L3();
        }
    }

    @Override // fd2
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        er1 er1Var;
        int i;
        yi7 yi7Var;
        e97 messageObject = ld2Var.getMessageObject();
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
                        TLRPC.TL_message O5 = bw1.O5(message);
                        if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                            O5.attachPath = tL_messageExtendedMedia.attachPath;
                        } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                            O5.attachPath = message.attachPath;
                        }
                        O5.media = tL_messageExtendedMedia.media;
                        O5.noforwards = true;
                        arrayList.add(new e97(messageObject.K1, O5, false, true));
                    }
                }
                if (i2 <= -1 || arrayList.isEmpty()) {
                    return;
                }
                PhotoViewer r0 = PhotoViewer.r0();
                bw1 bw1Var = this.a;
                r0.T1(null, bw1Var, bw1Var.Da);
                PhotoViewer.r0().n1(arrayList, i2, this.a.a(), 0L, 0L, this.a.gb);
                return;
            }
            return;
        }
        bw1 bw1Var2 = this.a;
        k11 k11Var = bw1Var2.yc;
        if (k11Var != null) {
            k11Var.a(true);
            bw1Var2.yc = null;
        }
        if (ld2Var.getMessageObject() == null) {
            bw1Var2.yc = null;
            er1Var = null;
        } else {
            er1Var = new er1(bw1Var2, ld2Var.getMessageObject().f1(), ld2Var, b);
            bw1Var2.yc = er1Var;
        }
        i = ((e) this.a).currentAccount;
        o4b v = o4b.v(i, false);
        Objects.requireNonNull(er1Var);
        bp1 bp1Var = new bp1(er1Var, (byte) 10);
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        hvb F = o4b.F();
        if (messageObject == null || context == null) {
            yi7Var = null;
        } else {
            long B0 = e97.B0(messageObject.k);
            int f1 = messageObject.f1();
            TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
            tL_inputInvoiceMessage.peer = kh7.s1(v.a).j1(B0);
            tL_inputInvoiceMessage.msg_id = f1;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = vx0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
            yi7Var = new yi7(v, ConnectionsManager.getInstance(v.a).sendRequest(tL_payments_getPaymentForm, new zu0((Object) v, (Object) messageObject, (Object) tL_inputInvoiceMessage, (Object) bp1Var, (byte) 23)), (byte) 23);
        }
        if (yi7Var != null) {
            er1Var.b = yi7Var;
            er1Var.d();
        }
    }

    @Override // fd2
    public final void U0(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.o6(ld2Var, reactionCount, z, f, f2);
    }

    @Override // fd2
    public final void U1(ld2 ld2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        a aVar;
        e97 messageObject;
        if (chat == null) {
            return;
        }
        bw1 bw1Var = this.a;
        aVar = ((e) bw1Var).actionBar;
        if (aVar.C() || bw1Var.b8()) {
            bw1Var.Ra(ld2Var, f, f2, true);
            return;
        }
        if (z || !chat.signature_profiles || (messageObject = ld2Var.getMessageObject()) == null || e97.B0(messageObject.k) == 1271266957) {
            j(ld2Var, chat, i, z);
        } else {
            bw1Var.Ea(uh3.n(messageObject.k.from_id));
        }
    }

    @Override // fd2
    public final void V1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        bw1 bw1Var = this.a;
        bw1Var.getSendMessagesHelper().m0(true, ld2Var.getMessageObject(), keyboardInlineButton, null, null, bw1Var);
    }

    @Override // fd2
    public final void W(ld2 ld2Var, TLRPC.User user, float f, float f2) {
        a aVar;
        bw1 bw1Var = this.a;
        aVar = ((e) bw1Var).actionBar;
        boolean z = true;
        if (aVar.C() || bw1Var.b8()) {
            bw1Var.Ra(ld2Var, f, f2, true);
            return;
        }
        if (ld2Var != null && ld2Var.getMessageObject() != null && ld2Var.getMessageObject().r4()) {
            r1(ld2Var, 10);
            return;
        }
        if (!ne2.c0(bw1Var.e) && !bw1Var.j8()) {
            z = false;
        }
        n(user, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // fd2
    public final boolean W1(ld2 ld2Var, final TLRPC.User user) {
        char c;
        int i;
        wc0 b;
        int i2;
        rs1 rs1Var;
        qs1 qs1Var;
        final byte b2 = 0;
        if (!i()) {
            return false;
        }
        bw1 bw1Var = this.a;
        final byte b3 = 1;
        ?? r2 = (bw1Var.e == null || ((rs1Var = bw1Var.d1) != null && rs1Var.getVisibility() == 0) || ((qs1Var = bw1Var.T) != null && qs1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat = bw1Var.e;
        ?? r4 = (chat == null || !(bw1Var.s4 == 0 || bw1Var.x4) || (ne2.T(chat) && !bw1Var.e.megagroup)) ? 0 : 1;
        cd0[] cd0VarArr = new cd0[r2 + 2 + r4];
        cd0VarArr[0] = cd0.d;
        cd0VarArr[1] = cd0.h;
        final byte b4 = 2;
        if (r2 != 0) {
            cd0VarArr[2] = cd0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            cd0VarArr[c] = cd0.r;
        }
        TLRPC.UserFull Y1 = bw1Var.getMessagesController().Y1(user.id);
        if (Y1 != null) {
            b = wc0.c(user, Y1, cd0VarArr);
            if (!bl4.i(b)) {
                i2 = ((e) bw1Var).classGuid;
                b = wc0.b(user, i2, cd0VarArr);
            }
        } else {
            i = ((e) bw1Var).classGuid;
            b = wc0.b(user, i, cd0VarArr);
        }
        if (bl4.i(b)) {
            bl4.t().J((ViewGroup) bw1Var.fragmentView, bw1Var.Da, b, new qe((Object) this, (Object) ld2Var, (Object) user, (byte) 15));
            return true;
        }
        ny5 K = ny5.K(bw1Var, ld2Var);
        K.b(R.drawable.msg_openprofile, ag6.M0(2131747460, null), new Runnable(this) { // from class: zu1
            public final /* synthetic */ lv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b2;
                TLRPC.User user2 = user;
                lv1 lv1Var = this.b;
                switch (b5) {
                    case 0:
                        lv1Var.n(user2, false);
                        break;
                    case 1:
                        lv1Var.c(user2);
                        break;
                    default:
                        lv1Var.a.Ca(user2);
                        break;
                }
            }
        }, false);
        K.b(R.drawable.msg_discussion, ag6.M0(2131745273, null), new no1(this, ld2Var, user, (byte) 7), false);
        K.l(R.drawable.msg_mention, ag6.M0(2131748352, null), new Runnable(this) { // from class: zu1
            public final /* synthetic */ lv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b3;
                TLRPC.User user2 = user;
                lv1 lv1Var = this.b;
                switch (b5) {
                    case 0:
                        lv1Var.n(user2, false);
                        break;
                    case 1:
                        lv1Var.c(user2);
                        break;
                    default:
                        lv1Var.a.Ca(user2);
                        break;
                }
            }
        }, r2);
        K.l(R.drawable.msg_search, ag6.M0(2131753743, null), new Runnable(this) { // from class: zu1
            public final /* synthetic */ lv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TLRPC.User user2 = user;
                lv1 lv1Var = this.b;
                switch (b5) {
                    case 0:
                        lv1Var.n(user2, false);
                        break;
                    case 1:
                        lv1Var.c(user2);
                        break;
                    default:
                        lv1Var.a.Ca(user2);
                        break;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.n0 = true;
        K.d0(0.0f, -pl.M(48.0f));
        K.c0();
        return true;
    }

    @Override // fd2
    public final void X0(ld2 ld2Var) {
        int i;
        kg2 kg2Var;
        z87 z87Var;
        int i2;
        bw1 bw1Var = this.a;
        c89 c89Var = bw1Var.wa;
        if (c89Var != null) {
            HashMap hashMap = c89Var.a;
            b89 b89Var = (b89) hashMap.get(c89.b(ld2Var));
            u31 u31Var = null;
            e97 e97Var = b89Var != null ? b89Var.F : null;
            b89 b89Var2 = (b89) bw1Var.wa.a.get(c89.b(ld2Var));
            long j = (b89Var2 == null || (i2 = b89Var2.S) == -1) ? 0L : b89Var2.x[i2].d;
            if (e97Var != null && j != 0) {
                Activity parentActivity = bw1Var.getParentActivity();
                i = ((e) bw1Var).currentAccount;
                if (!rj.h(parentActivity, i, j, false)) {
                    ArrayList arrayList = (e97Var.d1() == 0 || (z87Var = (z87) bw1Var.P6.f(e97Var.d1())) == null) ? null : z87Var.d;
                    if (arrayList == null) {
                        arrayList = tg4.u(e97Var);
                    }
                    boolean z = j == nic.h(nic.t0).n;
                    long j2 = j;
                    kg2 kg2Var2 = new kg2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        kg2Var2.run();
                        kg2Var = null;
                    } else {
                        kg2Var = kg2Var2;
                    }
                    u31Var = c41.v(bw1Var.getParentActivity(), bw1Var, null, 1, j2, 1, bw1Var.getThemedColor(lvb.wj), bw1Var.getThemedColor(lvb.yj), 5000, false, kg2Var);
                    u31Var.k = true;
                    u31Var.k(u31Var.e instanceof f31);
                }
            }
            b89 b89Var3 = (b89) hashMap.get(c89.b(ld2Var));
            if (b89Var3 != null) {
                if (u31Var == null) {
                    b89Var3.S = -1;
                    b89Var3.d();
                    return;
                }
                y21 y21Var = u31Var.e;
                if (!(y21Var instanceof b31)) {
                    b89Var3.d();
                    return;
                }
                b31 b31Var = (b31) y21Var;
                b89Var3.X = b31Var;
                b31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = b89Var3.X.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new z(b89Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override // fd2
    public final boolean X1(ld2 ld2Var) {
        e97 messageObject = ld2Var == null ? null : ld2Var.getMessageObject();
        if (messageObject == null || messageObject.k == null) {
            return false;
        }
        bw1 bw1Var = this.a;
        return (bw1Var.g4 == 1 || bw1Var.Z7() || messageObject.k.noforwards || messageObject.D == 29) ? false : true;
    }

    @Override // fd2
    public final void Y(int i) {
        int i2;
        SpannableStringBuilder U2;
        int i3;
        byte b = 3;
        byte b2 = 2;
        byte b3 = 1;
        bw1 bw1Var = this.a;
        try {
            if (i == 0) {
                bw1Var.t5();
                mt1 mt1Var = bw1Var.O3;
                if (mt1Var != null) {
                    mt1Var.l(0L, 84, null, new uu1(this, b3));
                    bw1Var.O3.performHapticFeedback(3, 2);
                    return;
                }
                return;
            }
            if (i == 1) {
                String x = ag6.x(bw1Var.getMessagesController().K3, true);
                if (bw1Var.getMessagesController().K3 > 0) {
                    i3 = ((e) bw1Var).currentAccount;
                    U2 = pl.U2(ag6.G(gac.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) bw1Var).currentAccount;
                    U2 = pl.U2(ag6.G(gac.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                c41.b0(bw1Var).G(R.raw.transcribe, 6, U2).k(true);
                bw1Var.fragmentView.performHapticFeedback(3, 2);
                return;
            }
            if (i == 2 || i == 3) {
                String x2 = ag6.x(bw1Var.getMessagesController().K3, true);
                c41 b0 = c41.b0(bw1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) pl.U2(ag6.G(bw1Var.getMessagesController().J3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ").append(i == 2 ? pl.P2(ag6.M0(2131743564, null), -1, 0, new uu1(this, b2), null) : bw1Var.getMessagesController().K3 <= 0 ? "" : pl.P2(ag6.a0(null, null, 2131743563, x2), -1, 0, new uu1(this, b), null));
                b0.getClass();
                b31 b31Var = new b31(b0.X(), b0.c);
                b31Var.g(R.raw.transcribe, 36, 36, new String[0]);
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
                b31Var.b.setText(append);
                b31Var.b.setSingleLine(false);
                b31Var.b.setMaxLines(6);
                b0.b(b31Var, 7000).k(true);
                wx0.E.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override // fd2
    public final boolean Z() {
        return this.a.g4 == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x010b, code lost:
    
        if (r1.noforwards == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0117, code lost:
    
        if (ne2.t0(r1) != false) goto L82;
     */
    @Override // fd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z0(ld2 ld2Var) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        int i;
        TLRPC.MessageFwdHeader messageFwdHeader;
        int i2;
        TLRPC.Message message2;
        int i3;
        TLRPC.Peer peer;
        z87 z87Var;
        int i4;
        bw1 bw1Var = this.a;
        if (bw1Var.getParentActivity() == null) {
            return;
        }
        x8c x8cVar = bw1Var.g2;
        boolean z = true;
        if (x8cVar != null && bw1Var.s4 == 0 && (ld2Var.o6 || ld2Var.p6)) {
            x8cVar.k(ld2Var.getMessageObject().Z1(), true);
            return;
        }
        if (bw1Var.getMessagesController().x2()) {
            i4 = ((e) bw1Var).currentAccount;
            i5.b(i4);
            return;
        }
        ns1 ns1Var = bw1Var.a0;
        if (ns1Var != null) {
            ns1Var.V();
        }
        e97 messageObject = ld2Var.getMessageObject();
        int i5 = bw1Var.g4;
        if (i5 == 2) {
            bw1Var.p9.l(messageObject.f1());
            bw1Var.finishFragment();
            return;
        }
        if (i5 == 3 || ((i5 == 7 && bw1Var.d4 == 2) || !((!bjc.B(bw1Var.f) && !bjc.D(bw1Var.f)) || (messageFwdHeader = messageObject.k.fwd_from) == null || messageFwdHeader.saved_from_peer == null))) {
            if (bjc.B(bw1Var.f) && (messageReplyHeader = (message = messageObject.k).reply_to) != null && (i = messageReplyHeader.reply_to_top_id) != 0) {
                bw1Var.pa(messageReplyHeader.reply_to_peer_id.channel_id, null, i, 0L, -1, message.fwd_from.saved_from_msg_id, messageObject);
                return;
            } else if (bw1Var.g4 == 7 && bw1Var.d4 == 2) {
                bw1Var.ua(messageObject);
                return;
            } else {
                bw1Var.va(messageObject);
                return;
            }
        }
        ArrayList arrayList = (messageObject.d1() == 0 || (z87Var = (z87) bw1Var.P6.f(messageObject.d1())) == null) ? null : z87Var.d;
        if (arrayList == null) {
            arrayList = tg4.u(messageObject);
        }
        if (bw1Var.getMessagesController().l5()) {
            int i6 = messageObject.K1;
            if (!messageObject.r4() && (((message2 = messageObject.k) == null || !message2.noforwards) && (i3 = messageObject.D) != 17 && i3 != 12)) {
                long B0 = e97.B0(message2);
                TLRPC.Chat M0 = kh7.s1(i6).M0(Long.valueOf(-B0));
                if (M0 == null || !M0.noforwards) {
                    if (B0 >= 0 || !ne2.V(M0)) {
                        TLRPC.MessageFwdHeader messageFwdHeader2 = messageObject.k.fwd_from;
                        if (messageFwdHeader2 != null && (peer = messageFwdHeader2.from_id) != null && (messageFwdHeader2.flags & 4) != 0) {
                            long n = uh3.n(peer);
                            TLRPC.Chat M02 = kh7.s1(i6).M0(Long.valueOf(-n));
                            if (n < 0) {
                                if (M02 != null) {
                                }
                                if (ne2.V(M02)) {
                                }
                            }
                        }
                    }
                    boolean z2 = z;
                    bw1Var.showDialog(new fv1(this, bw1Var.getParentActivity(), bw1Var, arrayList, ne2.T(bw1Var.e), z2, bw1Var.Da, z2, messageObject));
                    Activity parentActivity = bw1Var.getParentActivity();
                    i2 = ((e) bw1Var).classGuid;
                    pl.i3(parentActivity, i2);
                    bw1Var.fragmentView.requestLayout();
                }
            }
        }
        z = false;
        boolean z22 = z;
        bw1Var.showDialog(new fv1(this, bw1Var.getParentActivity(), bw1Var, arrayList, ne2.T(bw1Var.e), z22, bw1Var.Da, z22, messageObject));
        Activity parentActivity2 = bw1Var.getParentActivity();
        i2 = ((e) bw1Var).classGuid;
        pl.i3(parentActivity2, i2);
        bw1Var.fragmentView.requestLayout();
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        bw1 bw1Var = this.a;
        ns1 ns1Var = bw1Var.a0;
        if (ns1Var != null) {
            CharSequence fieldText = ns1Var.getFieldText();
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
            String K = ne2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                bw1Var.a0.setFieldText(spannableStringBuilder);
                pl.f3(new uu1(this, (byte) 6), 200L);
            }
        }
    }

    @Override // fd2
    public final CharacterStyle a0(ld2 ld2Var) {
        bw1 bw1Var;
        int i;
        if (ld2Var.getMessageObject() == null || (i = (bw1Var = this.a).uc) == 0 || i != ld2Var.getMessageObject().f1() || bw1Var.vc != 1) {
            return null;
        }
        return bw1Var.wc;
    }

    @Override // fd2
    public final boolean b() {
        a aVar;
        a aVar2;
        boolean z;
        bw1 bw1Var = this.a;
        aVar = ((e) bw1Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) bw1Var).actionBar;
        if (aVar2.C() || bw1Var.b8()) {
            return false;
        }
        z = ((e) bw1Var).inPreviewMode;
        return !z;
    }

    @Override // fd2
    public final void b1(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
        e97 messageObject = ld2Var.getMessageObject();
        if (messageObject != null) {
            int a = bp8.a(messageObject);
            boolean a2 = q1e.a(a, 7);
            bw1 bw1Var = this.a;
            if (a2) {
                c41.b0(bw1Var).Q(R.raw.e_hand_2, 36, bp8.b(a, messageObject)).j();
                return;
            }
            if (i < 0 && !arrayList.isEmpty()) {
                bw1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                ld2Var.a0(true);
                return;
            }
            if (bw1Var.getParentActivity() != null) {
                if (bw1Var.C2 == null) {
                    int indexOfChild = bw1Var.m1.indexOfChild(bw1Var.U);
                    if (indexOfChild == -1) {
                        return;
                    }
                    ok5 x4 = bw1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    bw1Var.C2 = x4;
                    x4.v0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<kd2> pollButtons = ld2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        kd2 kd2Var = pollButtons.get(i4);
                        float y = ((ld2Var.getY() + kd2Var.b) - pl.M(4.0f)) - bw1Var.R9;
                        bw1Var.F2 = pl.M(13.3f) + kd2Var.a;
                        int A = a10.A(6.0f, kd2Var.b, i3);
                        bw1Var.G2 = A;
                        if (y > 0.0f) {
                            i2 = bw1Var.F2;
                            i3 = A;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        bw1Var.A0.A0(0, (int) f, null);
                        bw1Var.E2 = ld2Var;
                        return;
                    }
                }
                bw1Var.qc(ld2Var, i, i2, i3);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fd2
    public final void b2(ld2 ld2Var, float f, float f2) {
        e97 messageObject = ld2Var.getMessageObject();
        int i = messageObject.D;
        bw1 bw1Var = this.a;
        if (i != 16) {
            bw1Var.Y5(ld2Var, true, false, f, f2, messageObject.J3(), false, false);
            return;
        }
        TLRPC.MessageAction messageAction = messageObject.k.action;
        int i2 = 0;
        if (!(messageAction instanceof TLRPC.TL_messageActionConferenceCall)) {
            TLRPC.User user = bw1Var.f;
            if (user != null) {
                boolean J4 = messageObject.J4();
                TLRPC.UserFull userFull = bw1Var.t8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                psc.m(user, J4, i2, bw1Var.getParentActivity(), bw1Var.getMessagesController().Y1(bw1Var.f.id), bw1Var.getAccountInstance());
                return;
            }
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(Long.valueOf(bw1Var.a()));
        ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
        int size = arrayList.size();
        while (i2 < size) {
            TLRPC.Peer peer = arrayList.get(i2);
            i2++;
            hashSet.add(Long.valueOf(uh3.n(peer)));
        }
        TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
        tL_inputGroupCallInviteMessage.msg_id = messageObject.f1();
        qd qdVar = new qd(3, null, bw1Var.getParentActivity());
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallInviteMessage;
        getgroupcall.limit = bw1Var.getMessagesController().n4.H3.f();
        qdVar.setOnCancelListener(new fu0(this, bw1Var.getConnectionsManager().sendRequest(getgroupcall, new go0((Object) this, (Object) qdVar, (Object) hashSet, (Object) tL_inputGroupCallInviteMessage, (Object) messageObject, (byte) 5)), (byte) 2));
        qdVar.q(600L);
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        bw1 bw1Var = this.a;
        ns1 ns1Var = bw1Var.a0;
        if (ns1Var != null) {
            CharSequence fieldText = ns1Var.getFieldText();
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
            String p = bjc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(tg4.p(bjc.k(user, false), " "));
                spannableString.setSpan(new yfc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            bw1Var.a0.setFieldText(spannableStringBuilder);
            pl.f3(new uu1(this, (byte) 7), 200L);
        }
    }

    @Override // fd2
    public final boolean c0() {
        boolean z;
        bw1 bw1Var = this.a;
        if (bw1Var.b8()) {
            return false;
        }
        z = ((e) bw1Var).inPreviewMode;
        return !z;
    }

    @Override // fd2
    public final void d() {
        this.a.m1.getClass();
    }

    @Override // fd2
    public final void d0(e97 e97Var) {
        if (e97.L4(e97Var.k)) {
            this.a.Eb(e97Var, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(ld2 ld2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        hvb hvbVar;
        TLRPC.User currentUser = ld2Var.getCurrentUser();
        bw1 bw1Var = this.a;
        bw1Var.getUserConfig().f();
        if (!pl.E1(bw1Var.getParentActivity()) || (chat = bw1Var.e) == null || currentUser == null || ne2.V(chat)) {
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
                z = channelParticipant.promoted_by == bw1Var.getUserConfig().e();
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
                    z2 = channelParticipant2.promoted_by == bw1Var.getUserConfig().e();
                } else {
                    z2 = false;
                    z4 = false;
                }
                str2 = channelParticipant2.rank;
                z3 = z2;
                boolean z5 = z4;
                boolean z6 = b;
                Activity parentActivity = bw1Var.getParentActivity();
                i = ((e) bw1Var).currentAccount;
                long j = -bw1Var.e.id;
                hvbVar = ((e) bw1Var).resourceProvider;
                crb.b(parentActivity, i, j, currentUser, str2, z5, z6, z3, hvbVar);
            }
            if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                if (ne2.T(bw1Var.e)) {
                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                    bw1Var.getMessagesController();
                    tL_channels_getParticipant.channel = kh7.i1(bw1Var.e);
                    tL_channels_getParticipant.participant = bw1Var.getMessagesController().j1(currentUser.id);
                    bw1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new qc(b), new gg2((Object) this, (Object) ld2Var, (byte) 7));
                    return;
                }
                return;
            }
            if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                z = false;
                b = 1;
            } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                z = ((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == bw1Var.getUserConfig().e();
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
        Activity parentActivity2 = bw1Var.getParentActivity();
        i = ((e) bw1Var).currentAccount;
        long j2 = -bw1Var.e.id;
        hvbVar = ((e) bw1Var).resourceProvider;
        crb.b(parentActivity2, i, j2, currentUser, str2, z52, z62, z3, hvbVar);
    }

    @Override // fd2
    public final void e2() {
        this.a.P7();
    }

    public final void f(ld2 ld2Var, boolean z, boolean z2, boolean z3) {
        e97 primaryMessageObject;
        int i;
        int i2;
        zr1 zr1Var;
        if (ld2Var == null || (primaryMessageObject = ld2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        bw1 bw1Var = this.a;
        wr1 wr1Var = bw1Var.A0;
        if (wr1Var != null && (zr1Var = bw1Var.C0) != null && zr1Var.y < 0) {
            for (int childCount = wr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = bw1Var.A0.getChildAt(childCount);
                bw1Var.A0.getClass();
                i = RecyclerView.S(childAt);
                if (i >= 0) {
                    if (!(childAt instanceof ld2)) {
                        if (childAt instanceof em1) {
                            i2 = bw1Var.h7(childAt);
                            break;
                        }
                    } else {
                        if (((ld2) childAt).getCurrentMessagesGroup() == null) {
                            i2 = bw1Var.h7(childAt);
                            break;
                        }
                    }
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && ld2Var.getCurrentMessagesGroup() == null) {
            zr1 zr1Var2 = bw1Var.C0;
            if (z3) {
                bw1Var.A0.getClass();
                zr1Var2.h1(RecyclerView.S(ld2Var), ld2Var.getTop() - ((int) bw1Var.R9), false);
            } else {
                zr1Var2.g1(i, i2);
            }
        }
        bw1Var.c1 = z2;
        bw1Var.ad(primaryMessageObject, false);
        bw1Var.c1 = false;
    }

    @Override // fd2
    public final boolean g() {
        return false;
    }

    @Override // fd2
    public final void g0(String str) {
        bw1 bw1Var = this.a;
        rs1 rs1Var = bw1Var.d1;
        if (rs1Var == null || rs1Var.getVisibility() != 0) {
            qs1 qs1Var = bw1Var.T;
            if ((qs1Var == null || qs1Var.getVisibility() != 0) && bw1Var.a0 != null && str != null && str.length() > 0) {
                bw1Var.a0.setFieldText("@" + str + " ");
                bw1Var.a0.n1();
            }
        }
    }

    @Override // fd2
    public final void g1(ld2 ld2Var, float f, float f2) {
        b89 b89Var;
        c89 c89Var = this.a.wa;
        if (c89Var == null || (b89Var = (b89) c89Var.a.get(c89.b(ld2Var))) == null) {
            return;
        }
        y79[] y79VarArr = b89Var.x;
        RectF rectF = b89Var.r;
        if (b89Var.N) {
            float f3 = (f - rectF.left) + b89Var.V;
            float f4 = (f2 - rectF.top) + b89Var.W;
            int b = (((float) (-pl.M(37.0f))) >= f4 || f4 >= rectF.height()) ? -1 : p1f.b((int) Math.floor((f3 - (pl.M(9.0f) - (pl.M(11.0f) / 2.0f))) / pl.M(53.0f)), 0, y79VarArr.length - 1);
            if (b89Var.S != b) {
                b89Var.a.performHapticFeedback(3, 1);
                b89Var.S = b;
                int i = 0;
                while (i < y79VarArr.length) {
                    y79 y79Var = y79VarArr[i];
                    boolean z = b == i;
                    if (y79Var.p != z) {
                        ValueAnimator valueAnimator = y79Var.n;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        y79Var.p = z;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(y79Var.o, z ? 1.0f : 0.0f);
                        y79Var.n = ofFloat;
                        ofFloat.setDuration(180L);
                        y79Var.n.addUpdateListener(y79Var);
                        y79Var.n.setInterpolator(a89.a);
                        y79Var.n.start();
                    }
                    y79 y79Var2 = y79VarArr[i];
                    boolean z2 = b == i || b == -1;
                    if (y79Var2.m != z2) {
                        ValueAnimator valueAnimator2 = y79Var2.k;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        y79Var2.m = z2;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(y79Var2.l, z2 ? 1.0f : 0.0f);
                        y79Var2.k = ofFloat2;
                        ofFloat2.setDuration(180L);
                        y79Var2.k.addUpdateListener(y79Var2);
                        y79Var2.k.setInterpolator(a89.a);
                        y79Var2.k.start();
                    }
                    i++;
                }
            }
        }
    }

    @Override // fd2
    public final void g2(ld2 ld2Var) {
        bw1 bw1Var = this.a;
        bw1Var.Wa.k(ld2Var, bw1Var, true);
        bw1Var.A0.M0(false);
    }

    @Override // fd2
    public final void h() {
        org.telegram.messenger.a.t();
        boolean z = e21.a;
        org.telegram.messenger.a.q();
        l11.u(this.a.getParentActivity(), e21.g);
    }

    @Override // fd2
    public final void h0(ld2 ld2Var, int i) {
        boolean z = ld2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        bw1 bw1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) ld2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (bw1Var.l6 != j) {
                bw1Var.presentFragment(bw1.ga(j));
            } else {
                bw1Var.p1.e(false, false);
            }
        }
        if (ld2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            bw1Var.presentFragment(ProfileActivity.Q2(((TLRPC.TL_messageMediaGiveawayResults) ld2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    public final boolean i() {
        bw1 bw1Var = this.a;
        if (bjc.D(bw1Var.f)) {
            return true;
        }
        TLRPC.Chat chat = bw1Var.e;
        if (chat != null) {
            return !ne2.T(chat) || bw1Var.e.megagroup;
        }
        return false;
    }

    @Override // fd2
    public final void i1(ld2 ld2Var) {
        kn8 kn8Var = this.a.Kd;
        if (kn8Var == null || kn8Var.n != ld2Var) {
            return;
        }
        kn8Var.x.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(ld2 ld2Var, TLRPC.Chat chat, int i, boolean z) {
        int i2;
        er1 er1Var;
        er1 er1Var2;
        jd4 jd4Var;
        bw1 bw1Var = this.a;
        TLRPC.Chat chat2 = bw1Var.e;
        if (chat2 != null) {
            long j = chat.id;
            long j2 = chat2.id;
            if (j == j2) {
                rr1 rr1Var = bw1Var.p1;
                if (rr1Var != null && i == 0) {
                    rr1Var.e(false, false);
                    return;
                } else {
                    if (ld2Var.getMessageObject() != null) {
                        bw1Var.k(i, ld2Var.getMessageObject().f1(), true, 0, false, 0);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            if (j == j2 && !bw1Var.j8()) {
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
        t02 t02Var = bw1Var.c4;
        if (t02Var != null) {
            e97 messageObject = ld2Var.getMessageObject();
            TLRPC.MessageFwdHeader messageFwdHeader = (messageObject == null || messageObject.f1() <= 0) ? null : messageObject.k.fwd_from;
            if (messageFwdHeader != null) {
                TLRPC.Peer peer = messageFwdHeader.from_id;
                if ((peer instanceof TLRPC.TL_peerChannel) && peer.channel_id == chat.id) {
                    int currentAccount = t02Var.r.getCurrentAccount();
                    String str = t02Var.y;
                    long B0 = e97.B0(messageObject.k);
                    int f1 = messageObject.f1();
                    long j3 = chat.id;
                    int i3 = messageFwdHeader.channel_post;
                    int g = gd4.g(currentAccount);
                    long nextLong = Utilities.b.nextLong();
                    if (str.equals("saved")) {
                        jd4Var = null;
                    } else {
                        jd4Var = new jd4(-j3, 0L, i3, "open_channel", null, str, null, g, nextLong);
                        jd4Var.k = B0;
                        jd4Var.l = f1;
                    }
                    if (jd4Var != null) {
                        aj2 aj2Var = gd4.g;
                        he heVar = new he(currentAccount, (Object) jd4Var, (byte) 24);
                        aj2Var.b = bundle;
                        aj2Var.c = heVar;
                    }
                }
            }
        }
        if (z) {
            k11 k11Var = bw1Var.yc;
            if (k11Var != null) {
                k11Var.a(true);
                bw1Var.yc = null;
            }
            if (ld2Var != null && ld2Var.getMessageObject() != null) {
                er1Var2 = new er1(bw1Var, ld2Var.getMessageObject().f1(), ld2Var, (byte) 0);
                bw1Var.yc = er1Var2;
                if (bw1Var.getMessagesController().C(bundle, bw1Var, ld2Var.getMessageObject(), er1Var2)) {
                    return;
                }
                bw1 bw1Var2 = new bw1(bundle);
                if (er1Var2 == null || i2 == 0) {
                    bw1Var.presentFragment(bw1Var2);
                    return;
                }
                er1 er1Var3 = er1Var2;
                pl.f3(new zb7((Object) this, (Object) er1Var3, (Object) chat, i2, (Object) bw1Var2, (byte) 9), 5000L);
                er1Var3.d();
                return;
            }
            er1Var = null;
            bw1Var.yc = null;
        } else {
            er1Var = null;
        }
        er1Var2 = er1Var;
        if (bw1Var.getMessagesController().C(bundle, bw1Var, ld2Var.getMessageObject(), er1Var2)) {
        }
    }

    @Override // fd2
    public final void j0(ld2 ld2Var) {
        e97 messageObject = ld2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader == null || TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            return;
        }
        String N0 = ag6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
        if (TextUtils.isEmpty(N0)) {
            N0 = ag6.M0(2131746268, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
        e97.d(spannableStringBuilder, false);
        z87 currentMessagesGroup = ld2Var.getCurrentMessagesGroup();
        bw1 bw1Var = this.a;
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.e;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if ((((w87) arrayList.get(i)).l & 1) != 0) {
                    e97 e97Var = (e97) currentMessagesGroup.d.get(i);
                    if (e97Var != messageObject) {
                        int childCount = bw1Var.A0.getChildCount();
                        for (int i2 = 0; i2 < childCount; i2++) {
                            View childAt = bw1Var.A0.getChildAt(i2);
                            if (childAt instanceof ld2) {
                                ld2 ld2Var2 = (ld2) childAt;
                                if (e97Var.T(ld2Var2.getMessageObject())) {
                                    ld2Var = ld2Var2;
                                }
                            }
                        }
                        messageObject = e97Var;
                    }
                } else {
                    i++;
                }
            }
        }
        bw1Var.lc(messageObject, spannableStringBuilder, 1);
        ld2Var.K3(1, false, true);
    }

    @Override // fd2
    public final boolean j1() {
        bw1 bw1Var = this.a;
        return bw1Var.m1.getMeasuredWidth() > bw1Var.m1.getMeasuredHeight();
    }

    @Override // fd2
    public final void j2(ld2 ld2Var, boolean z, boolean z2) {
        f(ld2Var, z, true, z2);
    }

    public final void k(ld2 ld2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, ld2Var.getMessageObject(), null)) {
                eVar.presentFragment(new bw1(bundle));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    @Override // fd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k0(ld2 ld2Var, boolean z) {
        e97 messageObject;
        z87 currentMessagesGroup = ld2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (e97) arrayList.get(0);
                if (messageObject != null) {
                    bw1 bw1Var = this.a;
                    boolean z2 = !bw1Var.nd && messageObject.f1() == bw1Var.md;
                    if (!z) {
                        return z2;
                    }
                    if (z2 && System.currentTimeMillis() - bw1Var.od > 1000) {
                        return true;
                    }
                }
                return false;
            }
        }
        messageObject = ld2Var.getMessageObject();
        if (messageObject != null) {
        }
        return false;
    }

    @Override // fd2
    public final boolean k1(e97 e97Var) {
        ku1 ku1Var;
        bw1 bw1Var = this.a;
        if (bw1Var.Fb != 0 && e97Var.f1() == bw1Var.Fb && e97.B0(e97Var.k) == bw1Var.l6 && bw1Var.g4 == 0) {
            return true;
        }
        return (e97.B0(e97Var.k) == 1271266957 || ((ku1Var = bw1Var.D0) != null && ku1Var.O)) && bw1Var.g4 != 7;
    }

    @Override // fd2
    public final boolean k2(int i) {
        boolean z;
        zo5 zo5Var;
        zo5 zo5Var2;
        if (i != 16 && i != R.id.acc_action_small_button && i != R.id.acc_action_msg_options) {
            return false;
        }
        bw1 bw1Var = this.a;
        z = ((e) bw1Var).inPreviewMode;
        if (!z || !bw1Var.ia) {
            return !b();
        }
        zo5Var = ((e) bw1Var).parentLayout;
        if (zo5Var != null) {
            zo5Var2 = ((e) bw1Var).parentLayout;
            ((ActionBarLayout) zo5Var2).p();
        }
        return true;
    }

    @Override // fd2
    public final void l(ld2 ld2Var) {
        bw1 bw1Var = this.a;
        bw1Var.getNotificationCenter().k(rt7.q3, Long.valueOf(bw1Var.l6), ld2Var);
    }

    @Override // fd2
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        bw1 bw1Var = this.a;
        if (bw1Var.a8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) nob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) nob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
        if (bw1Var.getParentActivity() != null) {
            if (bw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                if (tL_inlineButtonTypeCopy == null) {
                    if (tL_inlineButtonTypeUrl != null) {
                        bw1Var.oa(null, tL_inlineButtonTypeUrl.url, true, ld2Var, ld2Var.getMessageObject());
                        try {
                            ld2Var.performHapticFeedback(0, 1);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                String str = tL_inlineButtonTypeCopy.copy_text;
                ly0 ly0Var = new ly0(1, (hvb) bw1Var.Da, (Context) bw1Var.getParentActivity(), false);
                ly0Var.F();
                ly0Var.O = str;
                ly0Var.P = false;
                ly0Var.Q = true;
                CharSequence[] charSequenceArr = {ag6.M0(2131751724, null)};
                wh whVar = new wh((Object) bw1Var, (Object) str, (byte) 3);
                ly0Var.L = charSequenceArr;
                ly0Var.K = whVar;
                bw1Var.showDialog(ly0Var);
            }
        }
    }

    @Override // fd2
    public final boolean l1(ld2 ld2Var, int i) {
        bw1 bw1Var = this.a;
        return bw1Var.uc != 0 && ld2Var.getMessageObject() != null && bw1Var.uc == ld2Var.getMessageObject().f1() && bw1Var.vc == i;
    }

    @Override // fd2
    public final boolean l2(ld2 ld2Var, e97 e97Var) {
        long j;
        ViewGroup viewGroup;
        int i;
        c5a c5aVar;
        ok5 ok5Var;
        t02 t02Var;
        boolean z;
        long j2;
        t02 t02Var2;
        if (e97Var.S4() || e97Var.g4()) {
            d5a d5aVar = this.a.ya;
            if (d5aVar == null || d5aVar.c0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!e97Var.P3()) {
                            c41.b0(this.a).w(R.drawable.tooltip_sound, ag6.M0(2131743106, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.ya = new d5a(this.a.getParentActivity());
                d5a d5aVar2 = this.a.ya;
                gn1 Eb = !e97Var.P3() ? this.a.Eb(e97Var, true) : null;
                kg2 Db = !e97Var.P3() ? this.a.Db(e97Var) : null;
                Activity activity = d5aVar2.a;
                b5a b5aVar = d5aVar2.c;
                d5aVar2.Y = Eb;
                d5aVar2.Z = Db;
                c5a c5aVar2 = d5aVar2.O;
                if (c5aVar2 != null) {
                    b5aVar.removeView(c5aVar2);
                    d5aVar2.O = null;
                }
                d5aVar2.P = ld2Var;
                e97 messageObject = ld2Var.getMessageObject();
                d5aVar2.N = messageObject;
                d5aVar2.T = messageObject != null && messageObject.h4();
                ld2 ld2Var2 = d5aVar2.P;
                d5aVar2.M = ld2Var2 != null ? ld2Var2.getResourcesProvider() : null;
                if (d5aVar2.P != null) {
                    d5aVar2.U = 0.0f;
                    d5aVar2.V = ld2Var.n;
                    if (ld2Var.getParent() instanceof View) {
                        View view = (View) ld2Var.getParent();
                        d5aVar2.U = view.getY() + d5aVar2.U;
                        d5aVar2.V = view.getY() + d5aVar2.V;
                    }
                    int width = d5aVar2.P.getWidth();
                    int height = d5aVar2.P.getHeight();
                    if (d5aVar2.T) {
                        height = Math.min(pl.M(360.0f), Math.min(width, pl.q.y));
                    }
                    d5aVar2.L = height - d5aVar2.P.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / pl.p);
                    j = 0;
                    int i2 = height;
                    viewGroup = b5aVar;
                    c5a c5aVar3 = new c5a(d5aVar2, d5aVar2.getContext(), nic.t0, d5aVar2.P.getResourcesProvider(), width, i2);
                    d5aVar2.O = c5aVar3;
                    d5aVar2.P.t0(c5aVar3);
                    d5aVar2.O.s0(d5aVar2.P);
                    d5aVar2.O.setDelegate(new arf((byte) 25));
                    c5a c5aVar4 = d5aVar2.O;
                    e97 e97Var2 = d5aVar2.N;
                    z87 currentMessagesGroup = d5aVar2.P.getCurrentMessagesGroup();
                    ld2 ld2Var3 = d5aVar2.P;
                    c5aVar4.z3(e97Var2, currentMessagesGroup, ld2Var3.G, ld2Var3.F, false, false);
                    if (!d5aVar2.T) {
                        m50 m50Var = new m50();
                        d5aVar2.W = m50Var;
                        c5a c5aVar5 = d5aVar2.O;
                        m50Var.i = c5aVar5;
                        c5aVar5.Mc = m50Var;
                        if (c5aVar5.getSeekBarWaveform() != null) {
                            q5a seekBarWaveform = d5aVar2.O.getSeekBarWaveform();
                            seekBarWaveform.L = d5aVar2.s;
                            ld2 ld2Var4 = seekBarWaveform.n;
                            if (ld2Var4 != null) {
                                ld2Var4.invalidate();
                            }
                        }
                    }
                    d5aVar2.I = false;
                    viewGroup.addView(d5aVar2.O, new FrameLayout.LayoutParams(d5aVar2.P.getWidth(), i2, 17));
                    i = ceil;
                } else {
                    j = 0;
                    viewGroup = b5aVar;
                    i = 360;
                }
                TextureView textureView = d5aVar2.Q;
                if (textureView != null) {
                    viewGroup.removeView(textureView);
                    d5aVar2.Q = null;
                }
                if (d5aVar2.T) {
                    d5aVar2.R = false;
                    TextureView textureView2 = new TextureView(activity);
                    d5aVar2.Q = textureView2;
                    viewGroup.addView(textureView2, 0, j0f.c(i, i));
                }
                bnc bncVar = MediaController.z().j0;
                if (bncVar != null) {
                    bncVar.f0();
                }
                bnc bncVar2 = d5aVar2.x;
                if (bncVar2 != null) {
                    bncVar2.f0();
                    d5aVar2.x.l0();
                    d5aVar2.x = null;
                }
                ld2 ld2Var5 = d5aVar2.P;
                if (ld2Var5 != null && ld2Var5.getMessageObject() != null) {
                    ze4.H(d5aVar2.P.getMessageObject().K1);
                    File K = ze4.K(d5aVar2.P.getMessageObject().F0());
                    if (K != null && !K.exists()) {
                        K = new File(K.getPath() + ".enc");
                    }
                    if (K == null || !K.exists()) {
                        ze4.H(d5aVar2.P.getMessageObject().K1);
                        K = ze4.O(d5aVar2.P.getMessageObject().k, false, true);
                        if (K != null && !K.exists()) {
                            K = new File(K.getPath() + ".enc");
                        }
                    }
                    if ((K == null || !K.exists()) && d5aVar2.P.getMessageObject().k.attachPath != null) {
                        K = new File(d5aVar2.P.getMessageObject().k.attachPath);
                    }
                    if (K != null && K.exists()) {
                        bnc bncVar3 = new bnc();
                        d5aVar2.x = bncVar3;
                        bncVar3.K = new vp8(d5aVar2, (byte) 14);
                        if (d5aVar2.W != null) {
                            bncVar3.L = new e59((Object) d5aVar2, (byte) 11);
                        }
                        if (d5aVar2.T) {
                            bncVar3.z0(d5aVar2.Q);
                        }
                        d5aVar2.x.i0(Uri.fromFile(K), "other");
                        d5aVar2.x.g0();
                        gv3 gv3Var = d5aVar2.F;
                        if (gv3Var != null) {
                            gv3Var.s = d5aVar2.x;
                            gv3Var.a();
                        }
                    }
                    bw1 bw1Var = this.a;
                    bw1Var.showDialog(bw1Var.ya);
                    return false;
                }
                ok5 ok5Var2 = d5aVar2.y;
                if (ok5Var2 != null) {
                    viewGroup.removeView(ok5Var2);
                    d5aVar2.y = null;
                }
                e97 e97Var3 = d5aVar2.N;
                boolean z2 = e97Var3 != null && e97Var3.P3();
                e97 e97Var4 = d5aVar2.N;
                if (e97Var4 != null && e97.B0(e97Var4.k) != nic.h(d5aVar2.N.K1).e()) {
                    ok5 ok5Var3 = new ok5(activity, 3);
                    d5aVar2.y = ok5Var3;
                    ok5Var3.q(true);
                    if (z2) {
                        long B0 = e97.B0(d5aVar2.N.k);
                        e97 e97Var5 = d5aVar2.N;
                        String str = "";
                        if (B0 > j) {
                            TLRPC.User X1 = kh7.s1(e97Var5.K1).X1(Long.valueOf(B0));
                            if (X1 != null) {
                                str = bjc.k(X1, true);
                            }
                        } else {
                            TLRPC.Chat M0 = kh7.s1(e97Var5.K1).M0(Long.valueOf(-B0));
                            if (M0 != null) {
                                str = M0.title;
                            }
                        }
                        d5aVar2.y.u(pl.U2(ag6.a0(null, null, d5aVar2.T ? 2131743186 : 2131743107, str)));
                    } else {
                        d5aVar2.y.u(pl.U2(ag6.M0(d5aVar2.T ? 2131743187 : 2131743108, null)));
                    }
                    d5aVar2.y.r(12.0f);
                    d5aVar2.y.setPadding(pl.M((z2 || d5aVar2.P.G) ? 0.0f : 6.0f), 0, 0, 0);
                    boolean z3 = d5aVar2.T;
                    ok5 ok5Var4 = d5aVar2.y;
                    if (z3) {
                        ok5Var4.p(0.5f, 0.0f);
                        ok5Var = d5aVar2.y;
                        ok5Var.L = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        ok5Var4.p(0.0f, pl.M(34.0f));
                        ok5Var = d5aVar2.y;
                        ok5Var.L = Layout.Alignment.ALIGN_NORMAL;
                    }
                    ok5Var.v(14.0f);
                    ok5 ok5Var5 = d5aVar2.y;
                    ok5Var5.h = ok5.a(ok5Var5.getText(), d5aVar2.y.getTextPaint());
                    boolean z4 = d5aVar2.T;
                    ok5 ok5Var6 = d5aVar2.y;
                    ld2 ld2Var6 = d5aVar2.P;
                    if (z4) {
                        viewGroup.addView(ok5Var6, j0f.d((int) ((ld2Var6.getWidth() / pl.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((d5aVar2.P.getHeight() + d5aVar2.L) / pl.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        viewGroup.addView(ok5Var6, j0f.d((int) ((ld2Var6.getWidth() / pl.p) * 0.6f), 150.0f, 17, ((((d5aVar2.P.getWidth() * (-0.39999998f)) / 2.0f) + d5aVar2.P.getBoundsLeft()) / pl.p) + 1.0f, ((-75.0f) - ((d5aVar2.P.getHeight() / pl.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    d5aVar2.y.w();
                }
                TextView textView = d5aVar2.E;
                if (textView != null) {
                    viewGroup.removeView(textView);
                    d5aVar2.E = null;
                }
                TextView textView2 = new TextView(activity);
                d5aVar2.E = textView2;
                textView2.setTextColor(-1);
                d5aVar2.E.setTypeface(pl.o());
                boolean o = lvb.I.o();
                TextView textView3 = d5aVar2.E;
                if (o) {
                    textView3.setBackground(lvb.i0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(lvb.i0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                d5aVar2.E.setPadding(pl.M(12.0f), pl.M(6.0f), pl.M(12.0f), pl.M(6.0f));
                x6f.a(d5aVar2.E);
                d5aVar2.E.setText(ag6.M0(z2 ? 2131743112 : 2131743109, null));
                d5aVar2.E.setOnClickListener(new z4a(d5aVar2, (byte) 1));
                viewGroup.addView(d5aVar2.E, j0f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (c5aVar = d5aVar2.O) != null && c5aVar.getMessageObject() != null && d5aVar2.O.getMessageObject().k != null) {
                    d5aVar2.O.getMessageObject().k.media_unread = false;
                    d5aVar2.O.invalidate();
                }
                bw1 bw1Var2 = this.a;
                bw1Var2.showDialog(bw1Var2.ya);
                return false;
            }
        } else {
            if (e97.R4(e97Var.k) || e97Var.h4()) {
                boolean V = MediaController.z().V(e97Var);
                MediaController.z().u0(V ? this.a.j6(e97Var, false) : null, false);
                if (V && (t02Var = this.a.c4) != null) {
                    t02Var.a(e97Var, "open_media", gd4.f(e97Var), null, true);
                }
                return V;
            }
            if (e97Var.J3()) {
                MediaController z5 = MediaController.z();
                ArrayList G = this.a.D0.G();
                bw1 bw1Var3 = this.a;
                long j3 = bw1Var3.d7;
                boolean z6 = !bw1Var3.D0.O;
                if (bw1Var3.x4) {
                    long c = bw1Var3.c();
                    z = z6;
                    j2 = c;
                } else {
                    z = z6;
                    j2 = 0;
                }
                boolean q0 = z5.q0(G, e97Var, j3, z, null, j2);
                if (q0 && (t02Var2 = this.a.c4) != null) {
                    t02Var2.a(e97Var, "open_media", gd4.f(e97Var), null, true);
                }
                return q0;
            }
        }
        return false;
    }

    public final void m(TLRPC.Chat chat) {
        if (chat != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    @Override // fd2
    public final void m1(ld2 ld2Var, boolean z) {
        f(ld2Var, z, false, false);
    }

    @Override // fd2
    public final void m2() {
        bw1 bw1Var = this.a;
        if (!bw1Var.getUserConfig().p()) {
            c41.b0(bw1Var).Q(R.raw.star_premium_2, 36, pl.P2(ag6.H(',', "UnlockSimilarChannelsPremium", bw1Var.getMessagesController().n4.c2.f()), -1, 0, new uu1(this, (byte) 4), null)).j();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", bw1Var.l6);
        bundle.putInt("start_from", 10);
        bw1Var.presentFragment(new pq6(bundle, bw1Var.p1.getSharedMediaPreloader()));
    }

    public final void n(TLRPC.User user, boolean z) {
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
                bw1 bw1Var = this.a;
                TLRPC.User user2 = bw1Var.f;
                if (user2 != null && user2.id == j && bw1Var.g4 == 0 && bw1Var.p1 != null) {
                    i3 = ((e) bw1Var).currentAccount;
                    if (ps0.f0(i3, user.id) != null) {
                        bw1Var.p1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) bw1Var).currentAccount;
                    ps0 f0 = ps0.f0(i, user.id);
                    if (f0 != null) {
                        bw1Var.presentFragment(f0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = bw1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.y3(i4);
                Activity parentActivity = bw1Var.getParentActivity();
                i2 = ((e) bw1Var).classGuid;
                pl.i3(parentActivity, i2);
                bw1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override // fd2
    public final void n0(ld2 ld2Var, int i, int i2) {
        e97 messageObject;
        TLRPC.TL_factCheck S0;
        String str;
        bw1 bw1Var = this.a;
        ok5 ok5Var = bw1Var.P1;
        if (ok5Var != null) {
            ok5Var.f(true);
        }
        if (bw1Var.getParentActivity() == null || (messageObject = ld2Var.getMessageObject()) == null || (S0 = messageObject.S0()) == null || S0.country == null) {
            return;
        }
        try {
            str = new Locale("", S0.country).getDisplayCountry(ag6.D0().y);
        } catch (Exception e) {
            ef4.g(e, true);
            str = S0.country;
        }
        ok5 ok5Var2 = new ok5(bw1Var.getParentActivity(), 3);
        ok5Var2.q(true);
        ok5Var2.L = Layout.Alignment.ALIGN_NORMAL;
        ok5Var2.d = -1L;
        ok5Var2.U = true;
        ok5Var2.e = true;
        ok5Var2.r(12.0f);
        bw1Var.P1 = ok5Var2;
        ok5Var2.r0 = new kk1(this, ok5Var2, (byte) 22);
        ok5Var2.u(pl.U2(ag6.a0(null, null, 2131750805, str)));
        bw1Var.P1.l(bw1Var.L);
        bw1Var.m1.addView(bw1Var.P1, j0f.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
        bw1Var.m1.post(new br1((Object) this, (Object) ld2Var, i2, i, (byte) 2));
    }

    @Override // fd2
    public final ntb n2() {
        return this.a.w9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fd2
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        wc0 wc0Var;
        int i6;
        int i7;
        rs1 rs1Var;
        qs1 qs1Var;
        if (!i()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(ne2.K(chat, false));
        bw1 bw1Var = this.a;
        byte b = 1;
        int i8 = (isEmpty || bw1Var.e == null || ((rs1Var = bw1Var.d1) != null && rs1Var.getVisibility() == 0) || ((qs1Var = bw1Var.T) != null && qs1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat2 = bw1Var.e;
        int i9 = (chat2 == null || !(bw1Var.s4 == 0 || bw1Var.x4) || (ne2.T(chat2) && !bw1Var.e.megagroup)) ? 0 : 1;
        TLRPC.Chat chat3 = bw1Var.e;
        int i10 = (chat3 == null || chat3.id != chat.id || bw1Var.j8()) ? 1 : 0;
        cd0[] cd0VarArr = new cd0[i10 + 1 + i8 + i9];
        cd0VarArr[0] = cd0.d;
        if (i10 != 0) {
            cd0VarArr[1] = chat.broadcast ? cd0.e : cd0.f;
            i = 2;
        } else {
            i = 1;
        }
        if (i8 != 0) {
            cd0VarArr[i] = cd0.n;
            i++;
        }
        if (i9 != 0) {
            cd0VarArr[i] = cd0.r;
        }
        TLRPC.ChatFull N0 = bw1Var.getMessagesController().N0(chat.id);
        if (N0 != null) {
            wc0Var = wc0.a(chat, N0, cd0VarArr);
            i4 = i8;
            i5 = i9;
            i3 = i10;
            str = null;
        } else {
            i2 = ((e) bw1Var).classGuid;
            lr5 m = lr5.m(nic.t0, 0, chat);
            lr5 m2 = lr5.m(nic.t0, 1, chat);
            String str2 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            i3 = i10;
            i4 = i8;
            i5 = i9;
            str = null;
            wc0Var = new wc0(m, m2, null, str2, null, null, chatPhoto != null ? chatPhoto.strippedBitmap : null, chat, cd0VarArr, new vc0(i2, rt7.V, chat));
        }
        if (bl4.i(wc0Var)) {
            bl4.t().J((ViewGroup) bw1Var.fragmentView, bw1Var.Da, wc0Var, new qe((Object) this, (Object) chat, (Object) ld2Var, (byte) 16));
            return true;
        }
        ny5 K = ny5.K(bw1Var, ld2Var);
        K.b(R.drawable.msg_openprofile, ag6.M0(2131747460, str), new xu1(this, chat, b), false);
        if (chat.broadcast) {
            i6 = R.drawable.msg_channel;
            i7 = 2131747485;
        } else {
            i6 = R.drawable.msg_discussion;
            i7 = 2131747473;
        }
        K.l(i6, ag6.M0(i7, str), new no1(this, ld2Var, chat, (byte) 8), i3);
        K.l(R.drawable.msg_mention, ag6.M0(2131748352, str), new xu1(this, chat, (byte) 2), i4);
        K.l(R.drawable.msg_search, ag6.M0(2131753743, str), new xu1(this, chat, (byte) 3), i5);
        K.t = false;
        K.i = (byte) 3;
        K.n0 = true;
        K.d0(0.0f, -pl.M(48.0f));
        K.c0();
        return true;
    }

    @Override // fd2
    public final void o1(b97 b97Var) {
        StaticLayout staticLayout = b97Var.e;
        if (staticLayout == null || staticLayout.getText() == null) {
            return;
        }
        String charSequence = b97Var.e.getText().toString();
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new zl2(b97Var.L, charSequence, false), 0, spannableString.length(), 33);
        pl.g(spannableString);
        c41.b0(this.a).i(ag6.M0(2131751979, null)).j();
    }

    @Override // fd2
    public final void o2(ld2 ld2Var) {
        this.a.La(ld2Var);
    }

    @Override // fd2
    public final void p(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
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
        hvb hvbVar;
        hvb hvbVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        e97 messageObject = ld2Var.getMessageObject();
        TLRPC.MessageMedia n1 = e97.n1(messageObject);
        if (messageMedia == null || messageObject == null || !(n1 instanceof TLRPC.TL_messageMediaPoll)) {
            return;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
        TLRPC.WebPage webPage = messageMedia.webpage;
        if (webPage != null) {
            v1(ld2Var, webPage, webPage.url, messageMedia.safe);
            return;
        }
        TLRPC.GeoPoint geoPoint = messageMedia.geo;
        bw1 bw1Var = this.a;
        if (geoPoint != null) {
            if (pl.J1(bw1Var)) {
                iv1 iv1Var = new iv1(3);
                hvbVar2 = ((e) bw1Var).resourceProvider;
                iv1Var.setResourceProvider(hvbVar2);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = bw1Var.getMessagesController().y1(bw1Var.a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                tL_messageMediaGeo.geo = messageMedia.geo;
                String str = messageMedia.address;
                if (str == null) {
                    str = (pollAnswer == null || (tL_textWithEntities = pollAnswer.text) == null) ? "" : tL_textWithEntities.text;
                }
                tL_messageMediaGeo.address = str;
                tL_message.media = tL_messageMediaGeo;
                iv1Var.V0 = false;
                iv1Var.G0(new e97(nic.t0, tL_message, false, false));
                bw1Var.presentFragment(iv1Var);
                return;
            }
            return;
        }
        if (e97.O2(messageMedia.document)) {
            oy2.e().m(bw1Var.getParentActivity());
            oy2.e().l(new jv1(this, tL_messageMediaPoll, pollAnswer, ld2Var));
            oy2 e = oy2.e();
            TLRPC.Document document4 = messageMedia.document;
            int i9 = e97.I2(document4) ? 2 : 0;
            e97 messageObject2 = ld2Var.getMessageObject();
            hvbVar = ((e) bw1Var).resourceProvider;
            e.j(document4, null, "", null, null, i9, false, messageObject2, hvbVar, rt7.d3);
            return;
        }
        if (e97.K3(messageMedia.document)) {
            e97 e97Var = MediaController.z().v0;
            if (MediaController.z().H(messageObject) && e97Var != null) {
                if (e97Var.m0 == (i == -3)) {
                    if (MediaController.z().G()) {
                        MediaController.z().V(e97Var);
                        return;
                    } else {
                        MediaController.z().U(e97Var, true);
                        return;
                    }
                }
            }
            TLRPC.Message message = messageObject.k;
            TLRPC.TL_message O5 = bw1.O5(message);
            O5.media = messageMedia;
            O5.attachPath = vn8.c(i, message);
            ArrayList arrayList = new ArrayList();
            i8 = ((e) bw1Var).currentAccount;
            e97 e97Var2 = new e97(i8, O5, false, true);
            e97Var2.m0 = i == -3;
            arrayList.add(e97Var2);
            if (MediaController.z().H(messageObject)) {
                MediaController.z().m(false, true, false, false);
            }
            MediaController.z().q0(arrayList, e97Var2, 0L, true, null, 0L);
            return;
        }
        TLRPC.Document document5 = messageMedia.document;
        if (document5 != null && !e97.K4(document5)) {
            i6 = ((e) bw1Var).currentAccount;
            TLRPC.Document document6 = messageMedia.document;
            bg4 bg4Var = new bg4(i6, messageObject, document6, vn8.c(i, messageObject.k));
            if (bg4Var.g) {
                ze4.H(i6).g(document6);
                bg4Var.a();
                ld2Var.Z();
                return;
            }
            if (!bg4Var.f) {
                ze4.H(i6).Z(document6, messageObject, 2, 0);
                bg4Var.a();
                ld2Var.Z();
                return;
            }
            TLRPC.Message message2 = messageObject.k;
            TLRPC.TL_message O52 = bw1.O5(message2);
            O52.media = messageMedia;
            O52.attachPath = vn8.c(i, message2);
            i7 = ((e) bw1Var).currentAccount;
            kv1 kv1Var = new kv1(i7, O52, false, true);
            if (!e97.y(messageMedia.document)) {
                try {
                    pl.t2(kv1Var, bw1Var.getParentActivity(), bw1Var.Da, false);
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    bw1Var.F4(kv1Var);
                    return;
                }
            }
            PhotoViewer.r0().T1(null, bw1Var, bw1Var.Da);
            PhotoViewer r0 = PhotoViewer.r0();
            if (kv1Var.D != 0) {
                j = bw1Var.l6;
                j2 = bw1Var.d7;
                j3 = bw1Var.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            r0.l1(kv1Var, bw1Var, j, j2, j3, bw1Var.fb);
            return;
        }
        TLRPC.Message message3 = messageObject.k;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
        if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || e97.K4(document3))) {
            i2 = messageMedia3 == messageMedia ? arrayList3.size() : -1;
            TLRPC.TL_message O53 = bw1.O5(message3);
            O53.media = messageMedia3;
            O53.attachPath = vn8.c(-2, message3);
            i5 = ((e) bw1Var).currentAccount;
            arrayList3.add(new bv1(i5, O53, false, true));
            arrayList2.add(-2);
        } else {
            i2 = -1;
        }
        if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || e97.K4(document2))) {
            if (messageMedia2 == messageMedia) {
                i2 = arrayList3.size();
            }
            TLRPC.TL_message O54 = bw1.O5(message3);
            O54.media = messageMedia2;
            O54.attachPath = vn8.c(-3, message3);
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            O54.message = pollResults2.solution;
            O54.entities = pollResults2.solution_entities;
            i4 = ((e) bw1Var).currentAccount;
            arrayList3.add(new cv1(i4, O54, false, true));
            arrayList2.add(-3);
        }
        n0c.b(tL_messageMediaPoll.poll, bw1Var.getUserConfig().e());
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
        if (arrayList4 == null) {
            arrayList4 = poll.answers;
        }
        int i10 = i2;
        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
            TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
            TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
            if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || e97.K4(document))) {
                if (pollAnswer2.unshuffled_index == i) {
                    i10 = arrayList3.size();
                }
                TLRPC.TL_message O55 = bw1.O5(message3);
                O55.media = messageMedia4;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                O55.message = tL_textWithEntities2.text;
                O55.entities = tL_textWithEntities2.entities;
                O55.attachPath = vn8.c(pollAnswer2.unshuffled_index, message3);
                i3 = ((e) bw1Var).currentAccount;
                arrayList3.add(new dv1(i3, O55, false, true));
                arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
            }
        }
        if (i10 <= -1 || arrayList3.isEmpty()) {
            return;
        }
        messageObject.s0 = arrayList2;
        PhotoViewer.r0().T1(null, bw1Var, bw1Var.Da);
        PhotoViewer.r0().n1(arrayList3, i10, bw1Var.a(), 0L, 0L, bw1Var.gb);
    }

    /* JADX WARN: Code restructure failed: missing block: B:172:0x066b, code lost:
    
        if (r0.exists() == false) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x072e, code lost:
    
        if (r2.startsWith("text/x-web-markdown") == false) goto L204;
     */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0775 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:220:? A[RETURN, SYNTHETIC] */
    @Override // fd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q0(ld2 ld2Var, float f, float f2, boolean z) {
        t02 t02Var;
        int i;
        e97 e97Var;
        boolean z2;
        e97 e97Var2;
        long j;
        long j2;
        long j3;
        File file;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        int i2;
        e97 messageObject = ld2Var.getMessageObject();
        int i3 = messageObject.D;
        TLRPC.Message message2 = messageObject.k;
        int i4 = 2;
        if (i3 == 23) {
            TLRPC.MessageMedia messageMedia2 = message2.media;
            TL_stories.StoryItem storyItem = messageMedia2.storyItem;
            if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                return;
            }
            storyItem.dialogId = uh3.n(messageMedia2.peer);
            storyItem.messageId = messageObject.f1();
            storyItem.messageType = 2;
            deb.b(storyItem, this.a.f);
            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), messageObject.k.media.storyItem, udb.a(this.a.A0));
            return;
        }
        byte b = 1;
        if (e97.L4(message2)) {
            i2 = ((e) this.a).currentAccount;
            if (os3.q(i2).b(messageObject.k) == 1) {
                messageObject.P = true;
            }
        } else {
            messageObject.P = true;
        }
        if (messageObject.n4()) {
            this.a.Y5(ld2Var, false, false, f, f2, true, false, false);
            return;
        }
        if (messageObject.o4()) {
            return;
        }
        byte b2 = 0;
        if (z && (message = messageObject.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && !TextUtils.isEmpty(webPage.url)) {
            String str = messageObject.k.media.webpage.url;
            pl.K0(str, false);
            if (this.a.ta(str, ld2Var, null, messageObject.f1(), 2)) {
                return;
            }
            k11 k11Var = this.a.yc;
            if (k11Var != null) {
                k11Var.a(true);
            }
            this.a.yc = ld2Var.getMessageObject() != null ? new ev1(this, ld2Var, b2) : null;
            l11.t(this.a.getParentActivity(), Uri.parse(str), true, false, false, this.a.yc, null, false, true, false, false);
            return;
        }
        if (messageObject.U2()) {
            vu1 vu1Var = new vu1(this, messageObject, b2);
            TLRPC.MessageMedia o1 = e97.o1(messageObject.k);
            TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) (TLRPC.TL_messageMediaDice.class.isInstance(o1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaDice.class.cast(o1) : null);
            if (tL_messageMediaDice == null || !TextUtils.equals("🎲", tL_messageMediaDice.emoticon)) {
                vu1Var.run();
                return;
            }
            kh7 messagesController = this.a.getMessagesController();
            tt ttVar = new tt(this, messageObject, vu1Var, (byte) 11);
            TLRPC.EmojiGameInfo emojiGameInfo = messagesController.o5;
            if (emojiGameInfo != null) {
                ttVar.a(Boolean.valueOf(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo));
                return;
            }
            ArrayList arrayList = messagesController.n5;
            if (arrayList != null) {
                arrayList.add(ttVar);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            messagesController.n5 = arrayList2;
            arrayList2.add(ttVar);
            messagesController.getConnectionsManager().sendRequestTyped(new TLRPC.TL_messages_getEmojiGameInfo(), new qc(b2), new rc7(messagesController, (byte) 5));
            return;
        }
        if ((messageObject.H2() && (!messageObject.G2() || (this.a.Wa.e.containsKey(yx3.p(e97.U(messageObject.F0()))) && this.a.f != null))) || messageObject.W3()) {
            this.a.ib(ld2Var);
            bw1 bw1Var = this.a;
            bw1Var.Wa.k(ld2Var, bw1Var, true);
            this.a.A0.M0(false);
            return;
        }
        byte b3 = 6;
        if (messageObject.n5()) {
            gn1 Eb = this.a.Eb(messageObject, false);
            kg2 Db = this.a.Db(messageObject);
            ld2Var.invalidate();
            final SecretMediaViewer d = SecretMediaViewer.d();
            final Activity parentActivity = this.a.getParentActivity();
            int i5 = nic.t0;
            d.a = i5;
            ImageReceiver imageReceiver = d.h;
            imageReceiver.d = i5;
            if (d.b != parentActivity) {
                d.b = parentActivity;
                d.f1 = new u1a(parentActivity, null);
                k66 k66Var = new k66((byte) 19, parentActivity, d);
                d.d = k66Var;
                k66Var.setBackgroundDrawable(d.k0);
                d.d.setFocusable(true);
                d.d.setFocusableInTouchMode(true);
                d.d.setClipChildren(false);
                d.d.setClipToPadding(false);
                d.e = new fu(d, parentActivity);
                View view = new View(parentActivity);
                d.f = view;
                view.setBackgroundColor(2130706432);
                d.e.addView(d.f, j0f.e(-1, -2, 80));
                d.e.setFocusable(false);
                d.d.addView(d.e);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d.e.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.gravity = 51;
                d.e.setLayoutParams(layoutParams);
                d.e.setFitsSystemWindows(true);
                d.e.setOnApplyWindowInsetsListener(new cx0(d, (byte) 2));
                d.e.setSystemUiVisibility(1792);
                GestureDetector gestureDetector = new GestureDetector(d.e.getContext(), d);
                d.K0 = gestureDetector;
                gestureDetector.setOnDoubleTapListener(d);
                v20 v20Var = new v20(b3, parentActivity, d);
                d.G = v20Var;
                v20Var.setTitleColor(-1);
                d.G.setSubtitleColor(-1);
                d.G.setBackgroundColor(2130706432);
                d.G.setOccupyStatusBar(true);
                d.G.K(1090519039, false);
                d.G.L(-1, false);
                d.G.setBackButtonImage(R.drawable.ic_ab_back);
                d.G.setTitleRightMargin(pl.M(70.0f));
                d.e.addView(d.G, j0f.c(-2.0f, -1));
                d.G.setActionBarMenuOnItemClick(new ku8(d, (byte) 12));
                ok5 ok5Var = new ok5(parentActivity, 1);
                d.r = ok5Var;
                ok5Var.o(1.0f, -26.0f);
                d.r.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
                d.e.addView(d.r, j0f.d(-1, 80.0f, 53, 0.0f, 48.0f, 0.0f, 0.0f));
                w4a w4aVar = new w4a(d, parentActivity);
                d.n = w4aVar;
                d.e.addView(w4aVar, j0f.d(rt7.D1, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
                mc9 mc9Var = new mc9(d, (byte) 7);
                d.T = new x4a(d, parentActivity);
                View view2 = new View(parentActivity);
                d.S = view2;
                view2.setBackgroundColor(2130706432);
                d.T.addView(d.S, j0f.e(-1, -1, rt7.D1));
                gta gtaVar = new gta(d.e.getContext());
                d.R = gtaVar;
                gtaVar.setTextColor(-1);
                d.R.setGravity(53);
                d.R.setTextSize(14);
                d.R.setImportantForAccessibility(2);
                d.T.addView(d.R, j0f.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
                fx8 fx8Var = new fx8((byte) 3, parentActivity, d);
                d.Q = fx8Var;
                jnc jncVar = new jnc(fx8Var);
                d.P = jncVar;
                jncVar.z = pl.M(2.0f);
                jnc jncVar2 = d.P;
                jncVar2.k = 872415231;
                jncVar2.l = 872415231;
                jncVar2.m = -1;
                jncVar2.n = -1;
                jncVar2.A = 1509949439;
                jncVar2.j = mc9Var;
                d.T.addView(d.Q);
                d.e.addView(d.T, j0f.e(-1, 48, 80));
                th8 th8Var = new th8(null, new w73(), (byte) 1);
                d.X = th8Var;
                th8Var.j0 = true;
                th8Var.h0 = false;
                gj8 gj8Var = new gj8(d.e.getContext());
                d.Y = gj8Var;
                gj8Var.setFactory(new ViewSwitcher.ViewFactory() { // from class: s4a
                    @Override // android.widget.ViewSwitcher.ViewFactory
                    public final View makeView() {
                        SecretMediaViewer secretMediaViewer = SecretMediaViewer.this;
                        return new fj8(parentActivity, secretMediaViewer.Z, secretMediaViewer.X, new nq0(secretMediaViewer, (byte) 3), new r4a());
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
                imageView.setBackground(lvb.K(pl.M(64.0f), 1711276032));
                zl8 zl8Var = new zl8(28);
                d.V = zl8Var;
                zl8Var.setCallback(d.U);
                d.U.setImageDrawable(d.V);
                d.U.setScaleType(ImageView.ScaleType.CENTER);
                d.U.setScaleX(0.6f);
                d.U.setScaleY(0.6f);
                d.U.setAlpha(0.0f);
                d.U.setPivotX(pl.M(32.0f));
                d.U.setPivotY(pl.M(32.0f));
                d.e.addView(d.U, j0f.e(64, 64, 17));
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
                d.c = layoutParams2;
                layoutParams2.height = -1;
                layoutParams2.format = -3;
                layoutParams2.width = -1;
                layoutParams2.gravity = 48;
                layoutParams2.type = 99;
                layoutParams2.flags = -2147409656;
                pl.h2();
                imageReceiver.p0(d.e);
                imageReceiver.V0 = true;
                xtb m = d.X.m(d.d.getContext());
                pl.D2(m);
                d.e.addView(m);
                d.X.Q(d.e);
                d.X.i0 = true;
            }
            SecretMediaViewer.d().h(messageObject, this.a.fb, Eb, Db);
            return;
        }
        if (e97.I2(messageObject.F0()) && e97.j1(messageObject.F0()) != null) {
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(e97.j1(messageObject.F0()));
            bw1 bw1Var2 = this.a;
            p04 p04Var = new p04(bw1Var2, bw1Var2.getParentActivity(), this.a.Da, arrayList3);
            boolean X7 = this.a.X7();
            p04Var.g0 = X7;
            p04Var.h = X7;
            this.a.showDialog(p04Var);
            return;
        }
        if (e97.k1(messageObject.k) != null) {
            zbb zbbVar = new zbb(this.a.getParentActivity(), this.a, e97.k1(messageObject.k), null, (this.a.d1.getVisibility() == 0 || !((chat = this.a.e) == null || ne2.t(chat))) ? null : this.a.a0, this.a.Da);
            boolean X72 = this.a.X7();
            zbbVar.g0 = X72;
            zbbVar.h = X72;
            this.a.showDialog(zbbVar);
            return;
        }
        if (e97.L4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.a5()) || e97.u3(messageObject.k))) {
            if (messageObject.r4()) {
                if (e97.u3(messageObject.k) || e97.S3(messageObject.k)) {
                    this.a.Y9(messageObject, true, false);
                    if (messageObject.T0 != null) {
                        k11 k11Var2 = this.a.yc;
                        if (k11Var2 != null) {
                            k11Var2.a(true);
                        }
                        this.a.yc = ld2Var.getMessageObject() != null ? new ev1(this, ld2Var, b) : null;
                        Activity parentActivity2 = this.a.getParentActivity();
                        Uri parse = Uri.parse(messageObject.T0);
                        bw1 bw1Var3 = this.a;
                        l11.t(parentActivity2, parse, true, false, false, bw1Var3.yc, null, false, bw1Var3.getMessagesController().n4.L2.f, false, false);
                        return;
                    }
                    return;
                }
                if (e97.L4(messageObject.k)) {
                    this.a.Y9(messageObject, true, false);
                }
            }
            if (messageObject.M0() > 0.0d && messageObject.h2() > 0 && !messageObject.j3) {
                messageObject.c0 = (float) (messageObject.h2() / messageObject.M0());
            }
            if (!this.a.wa(ld2Var, messageObject) || (t02Var = this.a.c4) == null) {
                return;
            }
            t02Var.a(messageObject, "open_media", gd4.f(messageObject), null, false);
            return;
        }
        int i6 = messageObject.D;
        if (i6 == 3) {
            this.a.Eb(messageObject, true);
            try {
                String str2 = messageObject.k.attachPath;
                File file2 = (str2 == null || str2.length() == 0) ? null : new File(messageObject.k.attachPath);
                if (file2 == null || !file2.exists()) {
                    ze4 fileLoader = this.a.getFileLoader();
                    TLRPC.Message message3 = messageObject.k;
                    fileLoader.getClass();
                    file2 = ze4.O(message3, false, true);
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
                ef4.g(e, true);
                this.a.F4(messageObject);
                return;
            }
        }
        if (i6 == 4) {
            if (pl.J1(this.a)) {
                boolean D3 = messageObject.D3();
                bw1 bw1Var4 = this.a;
                if (!D3) {
                    gh6 gh6Var = new gh6(bw1Var4.h == null ? 3 : 0);
                    gh6Var.M0 = this.a;
                    gh6Var.G0(messageObject);
                    this.a.presentFragment(gh6Var);
                    return;
                }
                TLRPC.Chat chat2 = bw1Var4.e;
                if (chat2 != null && !ne2.n(chat2) && !this.a.e.megagroup) {
                    i4 = 6;
                }
                gh6 gh6Var2 = new gh6(i4);
                gh6Var2.M0 = this.a;
                gh6Var2.G0(messageObject);
                this.a.presentFragment(gh6Var2);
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
                ze4 fileLoader2 = this.a.getFileLoader();
                TLRPC.Message message4 = messageObject.k;
                fileLoader2.getClass();
                File O = ze4.O(message4, false, true);
                if (O.exists()) {
                    file = O;
                }
            }
            kvb u = lvb.u(file, messageObject.J0(), null, true);
            bw1 bw1Var5 = this.a;
            if (u != null) {
                bw1Var5.presentFragment(new cyb(u));
                return;
            }
            bw1Var5.N4 = -1;
        }
        if (messageObject.x()) {
            PhotoViewer r0 = PhotoViewer.r0();
            bw1 bw1Var6 = this.a;
            r0.T1(null, bw1Var6, bw1Var6.Da);
            PhotoViewer r02 = PhotoViewer.r0();
            bw1 bw1Var7 = this.a;
            if (messageObject.D != 0) {
                j = bw1Var7.l6;
                j2 = bw1Var7.d7;
                j3 = bw1Var7.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            e97Var = messageObject;
            r02.l1(e97Var, bw1Var7, j, j2, j3, this.a.fb);
            z2 = true;
        } else {
            e97Var = messageObject;
            z2 = false;
        }
        Pattern pattern = mp6.a;
        String R0 = e97Var.R0();
        if (!"md".equalsIgnoreCase(R0) && !"mkd".equalsIgnoreCase(R0) && !"mdwn".equalsIgnoreCase(R0) && !"mkdn".equalsIgnoreCase(R0) && !"mdown".equalsIgnoreCase(R0) && !"markdown".equalsIgnoreCase(R0)) {
            String u1 = e97Var.u1();
            if (u1 != null) {
                String lowerCase = u1.toLowerCase();
                if (!lowerCase.startsWith("text/markdown")) {
                    if (!lowerCase.startsWith("text/x-markdown")) {
                    }
                }
            }
            if (!mp6.g(e97Var)) {
                e97Var2 = e97Var;
                if (z2) {
                    try {
                        pl.t2(e97Var2, this.a.getParentActivity(), this.a.Da, false);
                        return;
                    } catch (Exception e2) {
                        ef4.g(e2, true);
                        this.a.F4(e97Var2);
                        return;
                    }
                }
                return;
            }
        }
        e97Var2 = e97Var;
        bw1 bw1Var8 = this.a;
        if (bw1Var8.getParentActivity() != null) {
            qd qdVar = new qd(3, bw1Var8.Da, bw1Var8.getParentActivity());
            qdVar.setCanceledOnTouchOutside(false);
            boolean[] zArr = {false};
            qdVar.setOnCancelListener(new cp1(zArr, (byte) 0));
            qdVar.q(150L);
            new Thread(new ed7(bw1Var8, e97Var2, qdVar, zArr, (byte) 29)).start();
        }
        z2 = true;
        if (z2) {
        }
    }

    @Override // fd2
    public final void r() {
        this.a.Dc();
    }

    @Override // fd2
    public final void r0() {
        ld2 ld2Var;
        e97 messageObject;
        tm m;
        bw1 bw1Var = this.a;
        if (bw1Var.A3 || tla.v0 || bw1Var.A0 == null || bw1Var.getParentActivity() == null || bw1Var.fragmentView == null) {
            return;
        }
        ok5 ok5Var = bw1Var.I2;
        if (ok5Var == null) {
            int indexOfChild = bw1Var.m1.indexOfChild(bw1Var.U);
            if (indexOfChild == -1) {
                return;
            }
            ok5 x4 = bw1Var.x4(250.0f, 3, indexOfChild + 1, false);
            bw1Var.I2 = x4;
            x4.d = 10000L;
            x4.m(bw1Var.getParentActivity().getResources().getDrawable(R.drawable.tooltip_sound).mutate());
            bw1Var.I2.u(ag6.M0(2131753747, null));
        } else if (ok5Var.W) {
            return;
        }
        int childCount = bw1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = bw1Var.A0.getChildAt(i);
            if ((childAt instanceof ld2) && (messageObject = (ld2Var = (ld2) childAt).getMessageObject()) != null && e97.L4(messageObject.k) && (m = ld2Var.getPhotoImage().m()) != null && m.o() >= 3000 && !bw1Var.I2.W) {
                ImageReceiver photoImage = ld2Var.getPhotoImage();
                float w7 = bw1Var.w7(ld2Var, photoImage.M0);
                float f = photoImage.O0;
                View view = (View) ld2Var.getParent();
                float w72 = bw1Var.w7(ld2Var, -ld2Var.getTop());
                if (w7 <= pl.M(80.0f)) {
                    continue;
                } else if ((w7 + f) - w72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                    bw1Var.fc = ld2Var;
                    ok5 ok5Var2 = bw1Var.I2;
                    ok5Var2.r0 = new ho1(bw1Var, (byte) 10);
                    ok5Var2.x(bw1Var.v7(ld2Var, ld2Var.getNoSoundIconCenterX()), w7, true);
                    tla.C(true);
                    return;
                }
            }
        }
    }

    @Override // fd2
    public final void r1(ld2 ld2Var, int i) {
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
        e97 messageObject = ld2Var.getMessageObject();
        File file = null;
        byte b = 1;
        if (i == 19) {
            k11 k11Var = this.a.yc;
            if (k11Var != null) {
                k11Var.a(true);
            }
            this.a.yc = ld2Var.getMessageObject() != null ? new ev1(this, ld2Var, (byte) 2) : null;
            bw1 bw1Var = this.a;
            final k11 k11Var2 = bw1Var.yc;
            final Activity parentActivity = bw1Var.getParentActivity();
            final hvb resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            k11Var2.d();
            k11Var2.b = new sn0(atomicBoolean, (byte) 0);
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
            final String b2 = wn0.b(messageObject);
            TLRPC.Chat M0 = kh7.s1(nic.t0).M0(Long.valueOf(-messageObject.a1()));
            final boolean z = M0 != null && ne2.V(M0);
            final long j = messageObject.k.date * 1000;
            mo0.e(messageObject, new fkc(atomicBoolean, k11Var2, z, b2, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) { // from class: tn0
                public final /* synthetic */ AtomicBoolean a;
                public final /* synthetic */ k11 b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ String d;
                public final /* synthetic */ TLRPC.TL_messageMediaGiveaway e;
                public final /* synthetic */ Activity f;
                public final /* synthetic */ hvb g;

                {
                    this.e = tL_messageMediaGiveaway2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override // fkc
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
                    hvb hvbVar = this.g;
                    if (z2) {
                        wn0.d(z3, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, hvbVar);
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        wn0.e(z3, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, hvbVar);
                    }
                }
            }, new ln0(atomicBoolean, k11Var2, (byte) 0));
            return;
        }
        byte b3 = 21;
        if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z2 = e21.a;
            org.telegram.messenger.a.q();
            l11.u(this.a.getParentActivity(), e21.g);
            return;
        }
        if (i == 84) {
            this.a.Ka(ld2Var);
            return;
        }
        if (i == 80) {
            bw1 bw1Var2 = this.a;
            dn dnVar = jp8.H1;
            if (bw1Var2.getParentActivity() != null) {
                bw1Var2.showDialog(new jp8(bw1Var2.getContext(), bw1Var2.getCurrentAccount(), messageObject, bw1Var2.getResourceProvider()));
                return;
            }
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 == null || (webPage = messageMedia4.webpage) == null || webPage.cached_page == null) {
                return;
            }
            t02 t02Var = this.a.c4;
            if (t02Var != null) {
                String str = webPage.url;
                od4 od4Var = t02Var.n;
                long uptimeMillis = SystemClock.uptimeMillis();
                if (str == null || !str.equals(od4Var.a) || uptimeMillis - od4Var.b >= 1000) {
                    od4Var.a = str;
                    od4Var.b = uptimeMillis;
                    t02Var.a(messageObject, "open_iv", null, null, false);
                }
            }
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(messageObject) == null) {
                this.a.createArticleViewer(false).L(messageObject, null, null, null);
                return;
            }
            return;
        }
        byte b4 = 5;
        if (i == 5) {
            long j2 = messageObject.k.media.user_id;
            if (j2 != 0) {
                i5 = ((e) this.a).currentAccount;
                user2 = kh7.s1(i5).X1(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            bw1 bw1Var3 = this.a;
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
                bw1Var3.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File h1 = pl.h1();
                    h1.mkdirs();
                    file = new File(h1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                bw1Var3.showDialog(new zd8(bw1Var3, null, user2, null, file, nd8.i(str2, false), str4, str5, bw1Var3.Da));
                return;
            } catch (Exception e) {
                ef4.g(e, true);
                return;
            }
        }
        if (i == 30) {
            this.a.presentFragment(new bw1(wx6.k(messageObject.k.media.user_id, "user_id")));
            return;
        }
        if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = kh7.s1(i4).X1(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.Z1)) {
                    f = messageObject.Z1.toString();
                } else if (TextUtils.isEmpty(user.phone)) {
                    String str6 = e97.o1(messageObject.k).phone_number;
                    f = !TextUtils.isEmpty(str6) ? nd8.g().f(str6) : ag6.M0(2131747506, null);
                } else {
                    f = wub.l(new StringBuilder("+"), user.phone, nd8.g());
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", f);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new yv2(bundle2));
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
            k11 k11Var3 = this.a.yc;
            if (k11Var3 != null) {
                k11Var3.a(true);
            }
            this.a.yc = ld2Var.getMessageObject() != null ? new ev1(this, ld2Var, (byte) 3) : null;
            if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                String group = matcher.group(1);
                i2 = ((e) this.a).currentAccount;
                if (sw6.d0(i2).q0(group) == null) {
                    this.a.yc.d();
                    TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_inputStickerSetShortName.short_name = group;
                    tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                    i3 = ((e) this.a).currentAccount;
                    this.a.yc.b = new he(this, ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getStickerSet, new r91(b, this, z3)), b3);
                    return;
                }
            }
            l11.t(this.a.getParentActivity(), Uri.parse(webPage2.url), true, true, false, this.a.yc, null, false, true, false, false);
            return;
        }
        if (messageObject.r4()) {
            this.a.Y9(messageObject, false, false);
            if (messageObject.T0 != null) {
                k11 k11Var4 = this.a.yc;
                if (k11Var4 != null) {
                    k11Var4.a(true);
                }
                this.a.yc = ld2Var.getMessageObject() != null ? new ev1(this, ld2Var, (byte) 4) : null;
                Activity parentActivity2 = this.a.getParentActivity();
                Uri parse = Uri.parse(messageObject.T0);
                bw1 bw1Var4 = this.a;
                l11.t(parentActivity2, parse, true, false, false, bw1Var4.yc, null, false, bw1Var4.getMessagesController().n4.L2.f, false, false);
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
                        storyItem.dialogId = uh3.n(tL_webPageAttributeStory.peer);
                        tL_webPageAttributeStory.storyItem.messageId = messageObject.f1();
                        tL_webPageAttributeStory.storyItem.messageType = 1;
                        this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, udb.a(this.a.A0));
                        return;
                    }
                }
            }
            if (this.a.ta(webPage3.url, ld2Var, null, messageObject.f1(), 2)) {
                return;
            }
            k11 k11Var5 = this.a.yc;
            if (k11Var5 != null) {
                k11Var5.a(true);
            }
            this.a.yc = ld2Var.getMessageObject() != null ? new ev1(this, ld2Var, b4) : null;
            l11.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.yc, null, false, true, false, false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x0699, code lost:
    
        if (r8.paid_reactions_available == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x069f, code lost:
    
        if (r6.isEmpty() != false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x06d9, code lost:
    
        if (r5.f != null) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x06e1, code lost:
    
        if (ne2.p0(r5.e) == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x06e7, code lost:
    
        if (r6.isEmpty() != false) goto L183;
     */
    /* JADX WARN: Removed duplicated region for block: B:253:0x087b  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x09b7 A[LOOP:3: B:262:0x09b5->B:263:0x09b7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0a21  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0a3b  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0ac7  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0958  */
    @Override // fd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        xo8 xo8Var;
        TLRPC.PollAnswer pollAnswer2;
        xo8 xo8Var2;
        bw1 bw1Var;
        uo8 uo8Var;
        e97 e97Var;
        uo8 uo8Var2;
        boolean z;
        boolean z2;
        im1 im1Var;
        e97 e97Var2;
        bw1 bw1Var2;
        ny5 ny5Var;
        ArrayList arrayList;
        xo8 xo8Var3;
        int size;
        int i;
        ViewGroup viewGroup;
        xo8 xo8Var4;
        boolean z3;
        TLRPC.User user;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll;
        boolean z4;
        byte[] bArr;
        uo8 uo8Var3;
        TLRPC.PollAnswerVoters pollAnswerVoters;
        boolean z5;
        xo8 xo8Var5;
        ArrayList arrayList2;
        byte[] bArr2;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll2;
        TLRPC.PollAnswer pollAnswer3;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll3;
        String str;
        boolean z6;
        ArrayList<TLRPC.PollAnswerVoters> arrayList3;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll4;
        bw1 bw1Var3 = this.a;
        if (bw1Var3.getParentActivity() != null && bw1Var3.getParentActivity() != null) {
            ok5 ok5Var = bw1Var3.M1;
            if (ok5Var != null && ok5Var.W) {
                ok5Var.f(true);
            }
            zt1 zt1Var = bw1Var3.Q1;
            if (zt1Var != null && zt1Var.W) {
                zt1Var.f(true);
            }
            e97 primaryMessageObject = ld2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia n1 = e97.n1(primaryMessageObject);
            if (primaryMessageObject != null && (n1 instanceof TLRPC.TL_messageMediaPoll)) {
                bw1Var3.v5 = primaryMessageObject;
                bw1Var3.w5 = null;
                xo8 xo8Var6 = new xo8(bw1Var3.getParentActivity(), bw1Var3.getResourceProvider());
                byte[] bArr3 = pollAnswer.option;
                xo8Var6.M = ld2Var;
                xo8Var6.Q = bArr3;
                e97 messageObject = ld2Var.getMessageObject();
                xo8Var6.I = messageObject;
                xo8Var6.J = messageObject != null && messageObject.P3();
                ld2 ld2Var2 = xo8Var6.M;
                uo8 uo8Var4 = xo8Var6.d;
                if (ld2Var2 != null) {
                    xo8Var6.N = bw1Var3.R9 - pl.M(4.0f);
                    xo8Var6.O = ld2Var.n;
                    if (ld2Var.getParent() instanceof View) {
                        View view = (View) ld2Var.getParent();
                        xo8Var6.N = view.getY() + xo8Var6.N;
                        xo8Var6.O = view.getY() + xo8Var6.O;
                    }
                    int width = xo8Var6.M.getWidth();
                    int height = xo8Var6.M.getHeight();
                    xo8Var6.M.getHeight();
                    vo8 vo8Var = new vo8(xo8Var6, xo8Var6.getContext(), nic.t0, xo8Var6.M.getResourcesProvider(), bArr3, width, height);
                    xo8Var = xo8Var6;
                    xo8Var.K = vo8Var;
                    xo8Var.M.r0(vo8Var);
                    xo8Var.K.s0(xo8Var.M);
                    xo8Var.K.setDelegate(new fff((byte) 23));
                    vo8 vo8Var2 = xo8Var.K;
                    e97 e97Var3 = xo8Var.I;
                    z87 currentMessagesGroup = xo8Var.M.getCurrentMessagesGroup();
                    ld2 ld2Var3 = xo8Var.M;
                    vo8Var2.z3(e97Var3, currentMessagesGroup, ld2Var3.G, ld2Var3.F, ld2Var3.H, false);
                    vo8 vo8Var3 = xo8Var.K;
                    vo8Var3.h6 = bArr3;
                    uo8Var4.addView(vo8Var3, new FrameLayout.LayoutParams(xo8Var.M.getWidth(), height, 51));
                    wo8 wo8Var = new wo8(xo8Var.getContext(), nic.t0, xo8Var.M.getResourcesProvider(), width, height, (byte) 0);
                    xo8Var.L = wo8Var;
                    xo8Var.M.t0(wo8Var);
                    xo8Var.M.r0(xo8Var.L);
                    xo8Var.L.s0(xo8Var.M);
                    xo8Var.L.setDelegate(new fcf((byte) 23));
                    wo8 wo8Var2 = xo8Var.L;
                    e97 e97Var4 = xo8Var.I;
                    z87 currentMessagesGroup2 = xo8Var.M.getCurrentMessagesGroup();
                    ld2 ld2Var4 = xo8Var.M;
                    wo8Var2.z3(e97Var4, currentMessagesGroup2, ld2Var4.G, ld2Var4.F, ld2Var4.H, false);
                    uo8Var4.addView(xo8Var.L, new FrameLayout.LayoutParams(xo8Var.M.getWidth(), height, 51));
                } else {
                    xo8Var = xo8Var6;
                }
                is1 is1Var = xo8Var.f;
                is1Var.bringToFront();
                uo8 uo8Var5 = xo8Var.e;
                uo8Var5.bringToFront();
                xo8Var.n.bringToFront();
                is1Var.v(false);
                Activity activity = xo8Var.a;
                View view2 = new View(activity);
                hvb hvbVar = xo8Var.b;
                ny5 J = ny5.J(uo8Var4, hvbVar, view2, true);
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll5 = (TLRPC.TL_messageMediaPoll) e97.n1(xo8Var.I);
                xo8Var.W = e97.W4(tL_messageMediaPoll5);
                int i2 = 0;
                while (true) {
                    if (i2 >= tL_messageMediaPoll5.poll.answers.size()) {
                        pollAnswer2 = null;
                        break;
                    }
                    if (Arrays.equals(tL_messageMediaPoll5.poll.answers.get(i2).option, bArr3)) {
                        pollAnswer2 = tL_messageMediaPoll5.poll.answers.get(i2);
                        break;
                    }
                    i2++;
                }
                jm0 jm0Var = xo8Var.H;
                if (pollAnswer2 != null) {
                    TLRPC.Poll poll = tL_messageMediaPoll5.poll;
                    boolean z7 = (poll.closed || poll.revoting_disabled) ? false : true;
                    boolean z8 = poll.multiple_choice;
                    ArrayList arrayList4 = new ArrayList();
                    TLRPC.PollResults pollResults = tL_messageMediaPoll5.results;
                    if (pollResults == null || (arrayList3 = pollResults.results) == null) {
                        tL_messageMediaPoll = tL_messageMediaPoll5;
                        z4 = z8;
                        bArr = bArr3;
                        uo8Var3 = uo8Var4;
                        pollAnswerVoters = null;
                        z5 = false;
                    } else {
                        int size2 = arrayList3.size();
                        z4 = z8;
                        int i3 = 0;
                        z5 = false;
                        TLRPC.PollAnswerVoters pollAnswerVoters2 = null;
                        uo8 uo8Var6 = uo8Var4;
                        while (i3 < size2) {
                            TLRPC.PollAnswerVoters pollAnswerVoters3 = arrayList3.get(i3);
                            int i4 = i3 + 1;
                            TLRPC.PollAnswerVoters pollAnswerVoters4 = pollAnswerVoters3;
                            uo8 uo8Var7 = uo8Var6;
                            boolean equals = Arrays.equals(pollAnswerVoters4.option, bArr3);
                            if (equals) {
                                pollAnswerVoters2 = pollAnswerVoters4;
                            }
                            byte[] bArr4 = bArr3;
                            if (pollAnswerVoters4.chosen) {
                                if (equals) {
                                    z5 = true;
                                }
                                ArrayList<TLRPC.PollAnswer> arrayList5 = tL_messageMediaPoll5.poll.answers;
                                int size3 = arrayList5.size();
                                tL_messageMediaPoll4 = tL_messageMediaPoll5;
                                int i5 = 0;
                                while (i5 < size3) {
                                    TLRPC.PollAnswer pollAnswer4 = arrayList5.get(i5);
                                    int i6 = i5 + 1;
                                    TLRPC.PollAnswer pollAnswer5 = pollAnswer4;
                                    ArrayList<TLRPC.PollAnswer> arrayList6 = arrayList5;
                                    int i7 = size3;
                                    if (Arrays.equals(pollAnswer5.option, pollAnswerVoters4.option)) {
                                        arrayList4.add(pollAnswer5);
                                    }
                                    arrayList5 = arrayList6;
                                    i5 = i6;
                                    size3 = i7;
                                }
                            } else {
                                tL_messageMediaPoll4 = tL_messageMediaPoll5;
                            }
                            uo8Var6 = uo8Var7;
                            i3 = i4;
                            bArr3 = bArr4;
                            tL_messageMediaPoll5 = tL_messageMediaPoll4;
                        }
                        tL_messageMediaPoll = tL_messageMediaPoll5;
                        bArr = bArr3;
                        uo8Var3 = uo8Var6;
                        pollAnswerVoters = pollAnswerVoters2;
                    }
                    if (pollAnswerVoters == null || pollAnswerVoters.voters <= 0 || !e97.A(tL_messageMediaPoll)) {
                        xo8Var5 = xo8Var;
                        arrayList2 = arrayList4;
                        e97Var = primaryMessageObject;
                        uo8Var = uo8Var3;
                        bArr2 = bArr;
                        tL_messageMediaPoll2 = tL_messageMediaPoll;
                    } else {
                        ic9 ic9Var = new ic9(bw1Var3.getCurrentAccount(), hvbVar, activity);
                        ny5 M = J.M();
                        M.W(lvb.p1(0.06f, lvb.v0(lvb.E8, hvbVar)));
                        zl0 k = x1e.k(hvbVar);
                        View view3 = M.H;
                        byte b = 0;
                        if (view3 != null) {
                            hm0 c = jm0Var.c(view3, null, false);
                            c.q(k);
                            view3.setBackground(c);
                        }
                        M.b(R.drawable.ic_ab_back, ag6.M0(2131753741, null), new oo1(J, b), false);
                        M.k();
                        xo8Var5 = xo8Var;
                        e97Var = primaryMessageObject;
                        arrayList2 = arrayList4;
                        uo8Var = uo8Var3;
                        byte[] bArr5 = bArr;
                        tL_messageMediaPoll2 = tL_messageMediaPoll;
                        View a = ic9Var.a(bw1Var3, e97.B0(xo8Var.I.k), xo8Var.I.f1(), bArr5, pollAnswerVoters.voters, new d75(xo8Var, bw1Var3, (byte) 20));
                        bw1Var3 = bw1Var3;
                        bArr2 = bArr5;
                        M.q(a);
                        ic9Var.setMinimumHeight(pl.M(48.0f));
                        ic9Var.setText(ag6.G(pollAnswerVoters.voters, "PollVotesCount", new Object[0]));
                        ic9Var.a.d(pollAnswerVoters.recent_voters, false);
                        ic9Var.setLayoutParams(j0f.o(-1, 48));
                        int i8 = lvb.I5;
                        fg0 Y = lvb.Y(lvb.w0(null, i8, false), 12, 0);
                        fwb M2 = jwb.M(i8);
                        ic9Var.setBackground(Y);
                        jwb.j(ic9Var, Y, null, M2, null);
                        ic9Var.setOnClickListener(new cy5(J, M, (byte) 25));
                        J.q(ic9Var);
                        J.k();
                    }
                    if (!z7) {
                        xo8Var2 = xo8Var5;
                        bw1Var = bw1Var3;
                        pollAnswer3 = pollAnswer2;
                    } else if (z5) {
                        CharSequence M0 = ag6.M0(2131743420, null);
                        xo8Var2 = xo8Var5;
                        TLRPC.PollAnswer pollAnswer6 = pollAnswer2;
                        Runnable qo8Var = new qo8(xo8Var2, z4, bw1Var3, arrayList2, pollAnswer6);
                        bw1Var = bw1Var3;
                        pollAnswer3 = pollAnswer6;
                        J.b(R.drawable.msg_unvote, M0, qo8Var, false);
                    } else {
                        xo8Var2 = xo8Var5;
                        bw1Var = bw1Var3;
                        pollAnswer3 = pollAnswer2;
                        boolean z9 = z4;
                        if (bp8.a(xo8Var2.I) == 0) {
                            J.b(R.drawable.msg_select, ag6.M0(2131746830, null), new qo8(xo8Var2, z9, pollAnswer3, bw1Var, arrayList2), false);
                        }
                    }
                    byte b2 = 9;
                    if (bw1Var.N4()) {
                        J.b(R.drawable.menu_reply, ag6.M0(2131746844, null), new bc8(xo8Var2, bw1Var, pollAnswer3, b2), false);
                    }
                    if (e97.B0(xo8Var2.I.k) >= 0 || pollAnswer3.option == null) {
                        tL_messageMediaPoll3 = tL_messageMediaPoll2;
                        str = null;
                        z6 = false;
                    } else {
                        kh7 s1 = kh7.s1(xo8Var2.I.K1);
                        tL_messageMediaPoll3 = tL_messageMediaPoll2;
                        String q = uh3.q(s1.b2(e97.B0(xo8Var2.I.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(s1.P2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-e97.B0(xo8Var2.I.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(xo8Var2.I.f1());
                        sb.append("?option=");
                        sb.append(new String(Base64.encode(pollAnswer3.option, 9)));
                        str = null;
                        z6 = false;
                        J.b(R.drawable.msg_link, ag6.M0(2131751719, null), new ro8(xo8Var2, sb.toString(), false ? 1 : 0), false);
                    }
                    J.b(R.drawable.msg_copy, ag6.M0(2131751724, str), new ro8(xo8Var2, pollAnswer3, (byte) 1), z6);
                    TLRPC.Peer peer = pollAnswer3.added_by;
                    if (peer != null) {
                        long n = uh3.n(peer);
                        long e = nic.h(xo8Var2.I.K1).e();
                        bw1 bw1Var4 = bw1Var;
                        long currentTime = ConnectionsManager.getInstance(xo8Var2.I.K1).getCurrentTime();
                        long g = kh7.s1(xo8Var2.I.K1).n4.X.g(TimeUnit.SECONDS) + pollAnswer3.date;
                        if (!e97.m3(xo8Var2.I.k)) {
                            TLRPC.Poll poll2 = tL_messageMediaPoll3.poll;
                            if (!poll2.closed && (poll2.creator || (n == e && currentTime < g))) {
                                J.b(R.drawable.msg_delete, ag6.M0(2131751555, null), new ro8(xo8Var2, bArr2, (byte) 2), true);
                            }
                        }
                        J.k();
                        TLObject b22 = kh7.s1(xo8Var2.I.K1).b2(n);
                        SpannableStringBuilder T2 = pl.T2(ag6.V(null, null, 2131746855, uh3.t(b22), ag6.x(pollAnswer3.date, true)));
                        bw1Var = bw1Var4;
                        ku6 ku6Var = new ku6((Object) xo8Var2, n, (Object) bw1Var, (byte) 23);
                        Context context = J.e;
                        FrameLayout frameLayout = new FrameLayout(context);
                        int i9 = lvb.i6;
                        hvb hvbVar2 = J.d;
                        fg0 Y2 = lvb.Y(lvb.v0(i9, hvbVar2), 0, 12);
                        fwb M3 = jwb.M(i9);
                        frameLayout.setBackground(Y2);
                        jwb.j(frameLayout, Y2, null, M3, hvbVar2);
                        bf0 bf0Var = new bf0(context);
                        bf0Var.setRoundRadius(pl.M(17.0f));
                        pc0 pc0Var = new pc0((hvb) null);
                        pc0Var.k(b22);
                        bf0Var.g(b22, pc0Var);
                        frameLayout.addView(bf0Var, j0f.d(34, 34.0f, 51, 13.0f, 11.0f, 0.0f, 11.0f));
                        TextView textView = new TextView(context);
                        jwb.X(textView, lvb.j5, hvbVar2);
                        textView.setTextSize(1, 14.0f);
                        textView.setText(T2);
                        textView.setMaxWidth(pl.M(150.0f));
                        textView.setLineSpacing(pl.M(3.0f), 1.0f);
                        frameLayout.addView(textView, j0f.d(-2, -2.0f, 55, 59.0f, 8.0f, 16.0f, 0.0f));
                        frameLayout.setOnClickListener(new cy5(J, ku6Var, (byte) 0));
                        J.r(frameLayout, j0f.o(-1, -2));
                    }
                } else {
                    xo8Var2 = xo8Var;
                    bw1Var = bw1Var3;
                    uo8Var = uo8Var4;
                    e97Var = primaryMessageObject;
                }
                J.W(lvb.p1(0.06f, lvb.v0(lvb.E8, hvbVar)));
                J.T(jm0Var, x1e.k(hvbVar), false);
                J.b0();
                ViewGroup viewGroup2 = J.G;
                xo8Var2.S = viewGroup2;
                viewGroup2.setPivotX(0.0f);
                xo8Var2.S.setPivotY(0.0f);
                uo8Var5.addView(xo8Var2.S, j0f.e(-2, -2, 51));
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                bw1Var.I6(e97Var, arrayList7, arrayList8, arrayList9);
                im1 im1Var2 = new im1(bw1Var, (byte) 10);
                e97 e97Var5 = xo8Var2.I;
                ArrayList arrayList10 = bw1Var.getMediaDataController().n;
                boolean z10 = (bw1Var.y() || bw1Var.W7() || bw1Var.f != null || !e97Var5.x2() || (ne2.T(bw1Var.e) && !bw1Var.e.megagroup) || ne2.p0(bw1Var.e) || arrayList10.isEmpty() || !e97Var5.k.reactions.can_see_list || e97Var5.l4()) ? false : true;
                if (e97Var5.l3()) {
                    uo8Var2 = uo8Var5;
                    TLRPC.ChatFull N0 = bw1Var.getMessagesController().N0(-e97Var5.a1());
                    if (N0 != null) {
                        if (!bw1Var.y()) {
                            if (bw1Var.g4 != 5) {
                                if (!bw1Var.W7()) {
                                    if (e97Var5.d4()) {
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
                    uo8Var2 = uo8Var5;
                    if (!e97Var5.l4() && bw1Var.g4 != 5 && !bw1Var.y() && !bw1Var.W7() && e97Var5.d4()) {
                        if ((r8 = bw1Var.s8) != null) {
                        }
                    }
                    z = false;
                }
                boolean z11 = z;
                boolean z12 = (z10 || bw1Var.W7() || bw1Var.e == null || !e97Var5.P3() || !e97Var5.q4() || e97Var5.Z2() || e97Var5.o4() || e97Var5.n4() || e97Var5.k.media_unread || e97Var5.F4() || ConnectionsManager.getInstance(bw1Var.getCurrentAccount()).getCurrentTime() - e97Var5.k.date >= bw1Var.getMessagesController().n4.Z0.f() || (!ne2.n0(bw1Var.e) && ne2.T(bw1Var.e)) || (chatFull = bw1Var.s8) == null || chatFull.participants_count > bw1Var.getMessagesController().n4.Y0.f() || (e97Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || bw1Var.g4 == 3 || !e97Var5.z() || ne2.p0(bw1Var.e)) ? false : true;
                if (bw1Var.e != null && !e97Var5.O3() && ne2.p0(bw1Var.e) && ne2.A(bw1Var.getCurrentAccount(), bw1Var.e, 24)) {
                    long j = bw1Var.e.linked_monoforum_id;
                    e97Var5.a1();
                }
                if (!z10 && bw1Var.e == null && bw1Var.h == null && (user = bw1Var.f) != null && !bjc.D(user) && !bjc.B(bw1Var.f) && !bjc.u(bw1Var.f)) {
                    TLRPC.User user2 = bw1Var.f;
                    if (!user2.bot && !bjc.C(user2.id) && (((userFull = bw1Var.t8) == null || !userFull.read_dates_private) && !bw1Var.W7() && e97Var5.P3() && e97Var5.q4() && !e97Var5.Z2() && !e97Var5.o4() && !e97Var5.n4() && !e97Var5.k.media_unread && !e97Var5.F4() && bw1Var.getConnectionsManager().getCurrentTime() - e97Var5.k.date < bw1Var.getMessagesController().n4.a1.f() && !(e97Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                        z2 = true;
                        TLRPC.User user3 = bw1Var.f;
                        boolean z13 = ((user3 == null && (bjc.B(user3) || bjc.u(bw1Var.f))) || bw1Var.W7() || !e97Var5.Y2() || (e97Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                        ny5 J2 = ny5.J(uo8Var, bw1Var.getResourceProvider(), null, !z10 || z12);
                        if (z12) {
                            im1Var = im1Var2;
                            e97Var2 = e97Var5;
                            bw1Var2 = bw1Var;
                            ny5Var = J2;
                            arrayList = arrayList9;
                            xo8Var3 = xo8Var2;
                            if (z2) {
                                ny5Var.r(new ia7(xo8Var3.getContext(), 0, e97Var2, new oo8(xo8Var3, (byte) 1), xo8Var3.b), j0f.o(-1, 36));
                                ny5Var.k();
                            } else if (z13) {
                                ny5Var.r(new ia7(xo8Var3.getContext(), 1, e97Var2, new oo8(xo8Var3, (byte) 2), xo8Var3.b), j0f.o(-1, 36));
                                ny5Var.k();
                            }
                        } else {
                            oa7 oa7Var = new oa7(xo8Var2.getContext(), bw1Var.getCurrentAccount(), e97Var5, bw1Var.e);
                            FrameLayout frameLayout2 = new FrameLayout(xo8Var2.getContext());
                            frameLayout2.addView(oa7Var, j0f.c(36.0f, -1));
                            ny5 M4 = J2.M();
                            b8 b8Var = new b8(0, xo8Var2.b, xo8Var2.getContext(), true, false);
                            b8Var.setItemHeight(44);
                            b8Var.j(ag6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                            xo8 xo8Var7 = xo8Var2;
                            b8Var.getTextView().setPadding(ag6.a0 ? 0 : pl.M(40.0f), 0, ag6.a0 ? pl.M(40.0f) : 0, 0);
                            FrameLayout frameLayout3 = new FrameLayout(xo8Var7.getContext());
                            LinearLayout linearLayout = new LinearLayout(xo8Var7.getContext());
                            jwb.h(lvb.G8, hvbVar, linearLayout);
                            linearLayout.setOrientation(1);
                            e97Var2 = e97Var5;
                            bw1Var2 = bw1Var;
                            td9 a2 = oa7Var.a();
                            frameLayout3.addView(b8Var);
                            linearLayout.addView(frameLayout3);
                            linearLayout.addView(new k8(xo8Var7.getContext(), hvbVar), j0f.o(-1, 8));
                            frameLayout3.setOnClickListener(new so8(J2, (byte) 0));
                            im1Var = im1Var2;
                            arrayList = arrayList9;
                            to8 to8Var = new to8(xo8Var7, oa7Var, bw1Var2, a2, linearLayout, J2, M4);
                            ny5Var = J2;
                            xo8Var3 = xo8Var7;
                            oa7Var.setOnClickListener(to8Var);
                            linearLayout.addView(a2, j0f.o(-1, -2));
                            M4.q(linearLayout);
                            ny5Var.q(frameLayout2);
                            ny5Var.k();
                        }
                        size = arrayList7.size();
                        i = 0;
                        while (i < size) {
                            ny5Var.b(((Integer) arrayList7.get(i)).intValue(), (CharSequence) arrayList8.get(i), new na5((Object) xo8Var3, (Object) im1Var, ((Integer) arrayList.get(i)).intValue(), (byte) 26), false);
                            i++;
                            arrayList7 = arrayList7;
                        }
                        ny5Var.W(lvb.p1(0.06f, lvb.v0(lvb.E8, hvbVar)));
                        ny5Var.T(jm0Var, x1e.k(hvbVar), false);
                        ny5Var.b0();
                        ViewGroup viewGroup3 = ny5Var.G;
                        xo8Var3.U = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        xo8Var3.U.setPivotY(0.0f);
                        ViewGroup viewGroup4 = uo8Var2;
                        viewGroup4.addView(xo8Var3.U, j0f.e(-2, -2, 51));
                        viewGroup = xo8Var3.U;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new r58(xo8Var3, (byte) 11));
                            xo8Var3.U.setOnTouchListener(new b7(xo8Var3, (byte) 14));
                        }
                        if (z11) {
                            xo8Var4 = xo8Var3;
                            z3 = true;
                        } else {
                            bw1 bw1Var5 = bw1Var2;
                            za9 za9Var = new za9((bw1Var2.getUserConfig().e() > bw1Var2.a() ? 1 : (bw1Var2.getUserConfig().e() == bw1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, bw1Var2.getCurrentAccount(), xo8Var3.b, xo8Var3.getContext(), bw1Var5);
                            za9Var.a = true;
                            za9Var.setPadding(pl.M(4.0f) + (ag6.a0 ? 0 : 24), pl.M(4.0f), pl.M(4.0f) + (ag6.a0 ? 24 : 0), pl.M(22.0f));
                            xo8Var4 = xo8Var3;
                            e97 e97Var6 = e97Var2;
                            za9Var.setDelegate(new s6d(xo8Var4, bw1Var5, e97Var6, za9Var, false, (byte) 12));
                            xo8Var4.R = za9Var;
                            viewGroup4.addView(za9Var, j0f.e(-2, (int) ((za9Var.getTopOffset() / pl.p) + 52.0f + 22.0f), 51));
                            TLRPC.ChatFull chatFull2 = bw1Var5.s8;
                            z3 = true;
                            za9Var.m(e97Var6, chatFull2, true);
                            xo8Var4.R.setTransitionProgress(1.0f);
                        }
                        xo8Var4.e();
                        xo8Var4.f0 = new uu1(this, (byte) 0);
                        xo8Var4.show();
                        return z3;
                    }
                }
                z2 = false;
                TLRPC.User user32 = bw1Var.f;
                if (user32 == null) {
                }
                ny5 J22 = ny5.J(uo8Var, bw1Var.getResourceProvider(), null, !z10 || z12);
                if (z12) {
                }
                size = arrayList7.size();
                i = 0;
                while (i < size) {
                }
                ny5Var.W(lvb.p1(0.06f, lvb.v0(lvb.E8, hvbVar)));
                ny5Var.T(jm0Var, x1e.k(hvbVar), false);
                ny5Var.b0();
                ViewGroup viewGroup32 = ny5Var.G;
                xo8Var3.U = viewGroup32;
                viewGroup32.setPivotX(0.0f);
                xo8Var3.U.setPivotY(0.0f);
                ViewGroup viewGroup42 = uo8Var2;
                viewGroup42.addView(xo8Var3.U, j0f.e(-2, -2, 51));
                viewGroup = xo8Var3.U;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z11) {
                }
                xo8Var4.e();
                xo8Var4.f0 = new uu1(this, (byte) 0);
                xo8Var4.show();
                return z3;
            }
        }
        return false;
    }

    @Override // fd2
    public final void s1(ld2 ld2Var, boolean z, boolean z2) {
        f(ld2Var, z, false, z2);
    }

    @Override // fd2
    public final String t(long j) {
        TLRPC.Peer peer;
        String C0;
        bw1 bw1Var = this.a;
        if (!bjc.w(bw1Var.f)) {
            TLRPC.Chat chat = bw1Var.e;
            if (chat != null && !ne2.V(chat) && (C0 = bw1Var.getMessagesController().C0(bw1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = bw1Var.r4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return ag6.M0(2131743618, null);
            }
        }
        return null;
    }

    @Override // fd2
    public final void t0(ld2 ld2Var, long j) {
        Bundle k = wx6.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, ld2Var.getMessageObject(), null)) {
            eVar.presentFragment(new bw1(k));
        }
    }

    @Override // fd2
    public final void u(ld2 ld2Var, float f, float f2) {
        bw1 bw1Var = this.a;
        bw1Var.Y5(ld2Var, false, false, f, f2, true, false, false);
        bw1Var.A0.getClass();
        bw1Var.Fc(RecyclerView.S(ld2Var));
    }

    @Override // fd2
    public final void u1(e97 e97Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            bw1 bw1Var = this.a;
            nx3.D0(bw1Var, e97Var, bw1Var.fb, str2, str3, str4, str, i, i2, -1, bw1Var.X7());
        } catch (Throwable th) {
            ef4.g(th, true);
        }
    }

    @Override // fd2
    public final boolean v0(ld2 ld2Var) {
        int i;
        e97 messageObject;
        TLRPC.Message message;
        if (ld2Var == null) {
            return false;
        }
        bw1 bw1Var = this.a;
        if (bw1Var.getParentActivity() == null) {
            return false;
        }
        i = ((e) bw1Var).currentAccount;
        if (!kh7.s1(i).E4() || (messageObject = ld2Var.getMessageObject()) == null || (message = messageObject.k) == null || message.rich_message == null) {
            return false;
        }
        if (!messageObject.L2 || message.translatedRichMessage == null) {
            return messageObject.u(bw1Var.e);
        }
        return false;
    }

    @Override // fd2
    public final void v1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        boolean z2 = (z || !l11.j(str, false, false)) ? z : true;
        bw1 bw1Var = this.a;
        t02 t02Var = bw1Var.c4;
        if (t02Var != null) {
            t02Var.b(ld2Var.getMessageObject(), str);
        }
        k11 k11Var = bw1Var.yc;
        if (k11Var != null) {
            k11Var.a(true);
        }
        bw1Var.yc = ld2Var.getMessageObject() == null ? null : new hv1(this, ld2Var);
        if (z2 || l11.g(parse, false, null)) {
            l11.t(bw1Var.getParentActivity(), parse, true, true, false, bw1Var.yc, null, false, true, false, false);
        } else {
            rj.o0(bw1Var, str, true, true, true, !z2, bw1Var.yc, webPage, bw1Var.Da);
        }
    }

    @Override // fd2
    public final void w1(ld2 ld2Var) {
        e97 messageObject = ld2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override // fd2
    public final boolean x1() {
        bw1 bw1Var = this.a;
        return bw1Var.m1.getKeyboardHeight() + bw1Var.Na >= pl.M(20.0f);
    }

    @Override // fd2
    public final boolean y0(long j) {
        TLRPC.ChatFull N0;
        bw1 bw1Var = this.a;
        TLRPC.Chat chat = bw1Var.e;
        if (chat == null || ne2.V(chat)) {
            return false;
        }
        kh7 messagesController = bw1Var.getMessagesController();
        long j2 = bw1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && M0 != null && M0.creator) {
            return true;
        }
        lm6 lm6Var = (lm6) messagesController.s1.f(j2);
        if (lm6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) lm6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override // fd2
    public final void z(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        lr5 b;
        String str2;
        boolean isEmpty = TextUtils.isEmpty(str);
        bw1 bw1Var = this.a;
        if (!isEmpty) {
            l11.u(bw1Var.getParentActivity(), "https://" + bw1Var.getMessagesController().P2 + "/nft/" + str);
            return;
        }
        i = ((e) bw1Var).currentAccount;
        zr8 zr8Var = new zr8(bw1Var, i, user, null, null, bw1Var.Da);
        ld2Var.getLocationOnScreen(new int[2]);
        zr8Var.m2 = ld2Var.getNameStatusX();
        zr8Var.n2 = ld2Var.getNameStatusY();
        zr8Var.q2 = ld2Var.getScaleX();
        zr8Var.o2 = ld2Var.getLeft();
        zr8Var.p2 = ld2Var.getTop();
        zr8Var.r2 = ld2Var;
        int f = bjc.f(user);
        if (f < 7) {
            zr8Var.l2 = Integer.valueOf(bw1Var.getThemedColor(lvb.r8[f]));
        } else {
            i2 = ((e) bw1Var).currentAccount;
            bh7 bh7Var = kh7.s1(i2).H3;
            ah7 d = bh7Var != null ? bh7Var.d(f) : null;
            zr8Var.l2 = d != null ? Integer.valueOf(d.f()) : null;
        }
        cm cmVar = ld2Var.Ga;
        if (cmVar != null && (cmVar.f[0] instanceof em)) {
            zr8Var.q2 *= 0.95f;
            if (document != null) {
                bf0 bf0Var = new bf0(bw1Var.getParentActivity());
                pnb d2 = nr3.d(document.thumbs, lvb.m6, 0.2f, false);
                TLRPC.PhotoSize x = ze4.x(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = lr5.b(document);
                    if (d2 != null) {
                        d2.e = 512;
                        d2.f = 512;
                    }
                    str2 = "160_160_g";
                } else {
                    if (d2 != null && e97.L2(document, false)) {
                        d2.e = 512;
                        d2.f = 512;
                    }
                    b = lr5.b(document);
                    str2 = "160_160";
                }
                lr5 lr5Var = b;
                String str3 = str2;
                bf0Var.setLayerNum(7);
                bf0Var.setRoundRadius(pl.M(4.0f));
                bf0Var.k(lr5Var, str3, lr5.c(x, document), "140_140", d2, document);
                if (e97.C4(document)) {
                    Integer num = zr8Var.l2;
                    bf0Var.setColorFilter(new PorterDuffColorFilter(num != null ? num.intValue() : bw1Var.getThemedColor(lvb.v6), PorterDuff.Mode.SRC_IN));
                    zr8Var.t2 = e97.j1(document);
                } else {
                    zr8Var.t2 = e97.j1(document);
                }
                zr8Var.s2 = bf0Var;
                zr8Var.v2 = true;
            }
        }
        bw1Var.showDialog(zr8Var);
    }

    @Override // fd2
    public final void z1(ld2 ld2Var, gr0 gr0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        e97 messageObject = ld2Var.getMessageObject();
        if (messageObject == null || (message = messageObject.k) == null) {
            return;
        }
        byte b = gr0Var.a;
        byte b2 = 4;
        bw1 bw1Var = this.a;
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    bw1Var.Y5(ld2Var, true, false, ld2Var.getLastTouchX(), ld2Var.getLastTouchY(), true, false, true);
                    return;
                } else {
                    if (b == 4) {
                        bw1Var.g2.k(messageObject.Z1(), true);
                        return;
                    }
                    return;
                }
            }
            if (message.suggested_post != null) {
                i = ((e) bw1Var).currentAccount;
                boolean A = ne2.A(i, bw1Var.e, 24);
                if (A) {
                    i2 = ((e) bw1Var).currentAccount;
                    ne2.A(i2, bw1Var.e, 5);
                }
                tg tgVar = new tg((Object) this, (Object) message, A, (Object) messageObject, (byte) 6);
                TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                bw1Var.s5(tgVar, wj.m(suggestedPost != null ? suggestedPost.price : null), !A);
                return;
            }
            return;
        }
        long n = uh3.n(message.from_id);
        y0 y0Var = new y0(this, message, (byte) 28);
        Pattern pattern = rj.a;
        Activity parentActivity = bw1Var.getParentActivity();
        byte b3 = 0;
        vd vdVar = new vd(0, null, parentActivity);
        String M0 = ag6.M0(2131743981, null);
        qd qdVar = vdVar.a;
        qdVar.S = M0;
        qdVar.U = pl.U2(ag6.a0(null, null, 2131743980, kh7.s1(nic.t0).A1(n, false)));
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        frameLayout.setClipChildren(false);
        EditText editText = new EditText(parentActivity);
        jwb.X(editText, lvb.G6, null);
        editText.setHint(ag6.M0(2131743979, null));
        jwb.D(editText, lvb.H6, null);
        editText.setTextSize(1, 16.0f);
        editText.setBackground(lvb.T(parentActivity));
        editText.setMaxLines(4);
        editText.setRawInputType(147457);
        editText.setImeOptions(6);
        editText.setFilters(new InputFilter[]{new ij(parentActivity)});
        editText.setPadding(ag6.a0 ? pl.M(24.0f) : 0, pl.M(8.0f), ag6.a0 ? 0 : pl.M(24.0f), pl.M(8.0f));
        editText.setSelection(editText.getText().toString().length());
        vdVar.n(frameLayout);
        vdVar.j(ag6.M0(2131751561, null), new o(y0Var, editText, b2));
        vdVar.g(ag6.M0(2131752562, null), null);
        qdVar.O = new ef(editText, b3);
        frameLayout.addView(editText, j0f.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
        editText.requestFocus();
        pl.f3(new c1(editText, (byte) 11), 100L);
        bw1Var.showDialog(qdVar);
        TextView textView = (TextView) qdVar.c(-1);
        if (textView != null) {
            jwb.X(textView, lvb.q7, null);
        }
    }
}
