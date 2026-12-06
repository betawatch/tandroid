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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qv1 implements kd2 {
    public final /* synthetic */ gw1 a;

    public qv1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override // kd2
    public final void A(qd2 qd2Var) {
        k97 messageObject;
        if (qd2Var == null || (messageObject = qd2Var.getMessageObject()) == null || messageObject.k == null) {
            return;
        }
        int f1 = messageObject.f1();
        gw1 gw1Var = this.a;
        if (gw1Var.uc == f1 && gw1Var.vc == 7) {
            return;
        }
        TLRPC.InputPeer j1 = gw1Var.getMessagesController().j1(k97.B0(messageObject.k));
        TL_iv.getRichMessage getrichmessage = new TL_iv.getRichMessage();
        getrichmessage.peer = j1;
        getrichmessage.id = f1;
        p11 p11Var = gw1Var.yc;
        if (p11Var != null) {
            p11Var.a(true);
            gw1Var.yc = null;
        }
        int[] iArr = new int[1];
        kr1 kr1Var = new kr1(gw1Var, f1, qd2Var, (byte) 2);
        kr1Var.b = new qk1(gw1Var, iArr, (byte) 14);
        gw1Var.yc = kr1Var;
        kr1Var.d();
        iArr[0] = gw1Var.getConnectionsManager().sendRequestTyped(getrichmessage, new sc((byte) 0), new wn1(gw1Var, kr1Var, iArr, qd2Var, messageObject, (byte) 2));
    }

    @Override // kd2
    public final void A1(qd2 qd2Var, lr0 lr0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        k97 messageObject = qd2Var.getMessageObject();
        if (messageObject == null || (message = messageObject.k) == null) {
            return;
        }
        byte b = lr0Var.a;
        byte b2 = 4;
        gw1 gw1Var = this.a;
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    gw1Var.Y5(qd2Var, true, false, qd2Var.getLastTouchX(), qd2Var.getLastTouchY(), true, false, true);
                    return;
                } else {
                    if (b == 4) {
                        gw1Var.g2.k(messageObject.Z1(), true);
                        return;
                    }
                    return;
                }
            }
            if (message.suggested_post != null) {
                i = ((e) gw1Var).currentAccount;
                boolean A = se2.A(i, gw1Var.e, 24);
                if (A) {
                    i2 = ((e) gw1Var).currentAccount;
                    se2.A(i2, gw1Var.e, 5);
                }
                zg zgVar = new zg((Object) this, (Object) message, A, (Object) messageObject, (byte) 6);
                TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                gw1Var.s5(zgVar, ck.m(suggestedPost != null ? suggestedPost.price : null), !A);
                return;
            }
            return;
        }
        long n = ai3.n(message.from_id);
        y0 y0Var = new y0(this, message, (byte) 28);
        Pattern pattern = xj.a;
        Activity parentActivity = gw1Var.getParentActivity();
        byte b3 = 0;
        be beVar = new be(0, null, parentActivity);
        String M0 = fg6.M0(2131743982, null);
        wd wdVar = beVar.a;
        wdVar.S = M0;
        wdVar.U = ul.U2(fg6.a0(null, null, 2131743981, qh7.s1(uic.t0).A1(n, false)));
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        frameLayout.setClipChildren(false);
        EditText editText = new EditText(parentActivity);
        qwb.X(editText, svb.G6, null);
        editText.setHint(fg6.M0(2131743980, null));
        qwb.D(editText, svb.H6, null);
        editText.setTextSize(1, 16.0f);
        editText.setBackground(svb.T(parentActivity));
        editText.setMaxLines(4);
        editText.setRawInputType(147457);
        editText.setImeOptions(6);
        editText.setFilters(new InputFilter[]{new oj(parentActivity)});
        editText.setPadding(fg6.a0 ? ul.M(24.0f) : 0, ul.M(8.0f), fg6.a0 ? 0 : ul.M(24.0f), ul.M(8.0f));
        editText.setSelection(editText.getText().toString().length());
        beVar.n(frameLayout);
        beVar.j(fg6.M0(2131751562, null), new o(y0Var, editText, b2));
        beVar.g(fg6.M0(2131752563, null), null);
        wdVar.O = new lf(editText, b3);
        frameLayout.addView(editText, n0f.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
        editText.requestFocus();
        ul.f3(new c1(editText, (byte) 11), 100L);
        gw1Var.showDialog(wdVar);
        TextView textView = (TextView) wdVar.f(-1);
        if (textView != null) {
            qwb.X(textView, svb.q7, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // kd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0(qd2 qd2Var) {
        k97 messageObject;
        TLRPC.MessageReplies messageReplies;
        int i;
        long j;
        f97 currentMessagesGroup = qd2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (k97) arrayList.get(0);
                k97 k97Var = messageObject;
                messageReplies = k97Var.k.replies;
                if (messageReplies == null) {
                    i = messageReplies.read_max_id;
                    j = messageReplies.channel_id;
                } else {
                    i = -1;
                    j = 0;
                }
                int i2 = i;
                long j2 = j;
                gw1 gw1Var = this.a;
                gw1Var.pa(gw1Var.e.id, k97Var, k97Var.f1(), j2, i2, 0, null);
            }
        }
        messageObject = qd2Var.getMessageObject();
        k97 k97Var2 = messageObject;
        messageReplies = k97Var2.k.replies;
        if (messageReplies == null) {
        }
        int i22 = i;
        long j22 = j;
        gw1 gw1Var2 = this.a;
        gw1Var2.pa(gw1Var2.e.id, k97Var2, k97Var2.f1(), j22, i22, 0, null);
    }

    @Override // kd2
    public final void B1() {
        nvb nvbVar;
        gw1 gw1Var = this.a;
        if (gw1Var.m1 == null || gw1Var.getParentActivity() == null) {
            return;
        }
        Context context = gw1Var.m1.getContext();
        nvbVar = ((e) gw1Var).resourceProvider;
        gi5.U0(context, gw1Var, nvbVar, null);
    }

    @Override // kd2
    public final boolean C1(um umVar) {
        TLRPC.InputStickerSet j1;
        int i;
        gw1 gw1Var = this.a;
        if (!gw1Var.getMessagesController().N3() && umVar != null && !umVar.standard) {
            long documentId = umVar.getDocumentId();
            TLRPC.Document document = umVar.document;
            if (document == null) {
                i = ((e) gw1Var).currentAccount;
                document = jm.e(i, documentId);
            }
            if (document != null && (j1 = k97.j1(document)) != null) {
                yw6.d0(uic.t0).n0(j1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(j1);
                t04 t04Var = new t04(gw1Var, gw1Var.getParentActivity(), gw1Var.Da, arrayList);
                l04 l04Var = t04Var.l1;
                l04Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(l04Var);
                l04Var.w = imageReceiver;
                if (l04Var.d) {
                    imageReceiver.I();
                }
                l04Var.x = true;
                l04Var.y.e(true, 1.0f);
                l04Var.w.Z(sr5.b(document), "140_140", sr5.c(df4.x(document.thumbs, 90, false, null, false), document), "140_140", sr3.d(document.thumbs, svb.m6, 0.2f, true), 0L, null, null, 0);
                l04Var.w.m0(7);
                ImageReceiver imageReceiver2 = l04Var.w;
                imageReceiver2.v0 = true;
                imageReceiver2.u0 = true;
                imageReceiver2.M(1);
                ImageReceiver imageReceiver3 = l04Var.w;
                imageReceiver3.x0 = true;
                imageReceiver3.p0(l04Var);
                boolean X7 = gw1Var.X7();
                t04Var.g0 = X7;
                t04Var.h = X7;
                gw1Var.showDialog(t04Var);
                return true;
            }
        }
        return false;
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
    
        if (se2.p0(r6.e) == false) goto L159;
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
    @Override // kd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean E(qd2 qd2Var, TLRPC.TodoItem todoItem) {
        c1c c1cVar;
        TLRPC.TodoItem todoItem2;
        final int i;
        TLRPC.TodoCompletion todoCompletion;
        k97 k97Var;
        String str;
        boolean z;
        gw1 gw1Var;
        c1c c1cVar2;
        int i2;
        k97 k97Var2;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        boolean z4;
        boolean z5;
        om1 om1Var;
        sy5 sy5Var;
        f1c f1cVar;
        boolean z6;
        ArrayList arrayList2;
        gw1 gw1Var2;
        ArrayList arrayList3;
        nm0 nm0Var;
        k97 k97Var3;
        int size;
        int i3;
        ViewGroup viewGroup;
        f1c f1cVar2;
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
        final gw1 gw1Var3 = this.a;
        if (gw1Var3.getParentActivity() != null && gw1Var3.getParentActivity() != null) {
            uk5 uk5Var = gw1Var3.M1;
            if (uk5Var != null && uk5Var.W) {
                uk5Var.f(true);
            }
            eu1 eu1Var = gw1Var3.Q1;
            if (eu1Var != null && eu1Var.W) {
                eu1Var.f(true);
            }
            k97 primaryMessageObject = qd2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia n1 = k97.n1(primaryMessageObject);
            if (primaryMessageObject != null && (n1 instanceof TLRPC.TL_messageMediaToDo)) {
                gw1Var3.v5 = primaryMessageObject;
                gw1Var3.w5 = null;
                final f1c f1cVar3 = new f1c(gw1Var3.getParentActivity(), gw1Var3.getResourceProvider());
                final int i4 = todoItem.id;
                f1cVar3.L = qd2Var;
                f1cVar3.P = i4;
                k97 messageObject = qd2Var.getMessageObject();
                f1cVar3.H = messageObject;
                f1cVar3.I = messageObject != null && messageObject.P3();
                qd2 qd2Var2 = f1cVar3.L;
                c1c c1cVar3 = f1cVar3.c;
                if (qd2Var2 != null) {
                    f1cVar3.M = gw1Var3.R9 - ul.M(4.0f);
                    f1cVar3.N = qd2Var.h;
                    if (qd2Var.getParent() instanceof View) {
                        View view = (View) qd2Var.getParent();
                        f1cVar3.M = view.getY() + f1cVar3.M;
                        f1cVar3.N = view.getY() + f1cVar3.N;
                    }
                    int width = f1cVar3.L.getWidth();
                    int height = f1cVar3.L.getHeight();
                    f1cVar3.L.getHeight();
                    d1c d1cVar = new d1c(f1cVar3, f1cVar3.getContext(), uic.t0, f1cVar3.L.getResourcesProvider(), i4, width, height);
                    f1cVar3.J = d1cVar;
                    f1cVar3.L.r0(d1cVar);
                    f1cVar3.J.s0(f1cVar3.L);
                    f1cVar3.J.setDelegate(new e1c(f1cVar3));
                    d1c d1cVar2 = f1cVar3.J;
                    k97 k97Var4 = f1cVar3.H;
                    f97 currentMessagesGroup = f1cVar3.L.getCurrentMessagesGroup();
                    qd2 qd2Var3 = f1cVar3.L;
                    d1cVar2.w3(k97Var4, currentMessagesGroup, qd2Var3.F, qd2Var3.E, qd2Var3.G, false);
                    c1cVar3.addView(f1cVar3.J, new FrameLayout.LayoutParams(f1cVar3.L.getWidth(), height, 51));
                    ep8 ep8Var = new ep8(f1cVar3.getContext(), uic.t0, f1cVar3.L.getResourcesProvider(), width, height, (byte) 1);
                    f1cVar3.K = ep8Var;
                    f1cVar3.L.t0(ep8Var);
                    f1cVar3.L.r0(f1cVar3.K);
                    f1cVar3.K.s0(f1cVar3.L);
                    f1cVar3.K.setDelegate(new grf((byte) 27));
                    ep8 ep8Var2 = f1cVar3.K;
                    k97 k97Var5 = f1cVar3.H;
                    f97 currentMessagesGroup2 = f1cVar3.L.getCurrentMessagesGroup();
                    qd2 qd2Var4 = f1cVar3.L;
                    ep8Var2.w3(k97Var5, currentMessagesGroup2, qd2Var4.F, qd2Var4.E, qd2Var4.G, false);
                    c1cVar3.addView(f1cVar3.K, new FrameLayout.LayoutParams(f1cVar3.L.getWidth(), height, 51));
                }
                os1 os1Var = f1cVar3.e;
                os1Var.bringToFront();
                c1c c1cVar4 = f1cVar3.d;
                c1cVar4.bringToFront();
                f1cVar3.h.bringToFront();
                os1Var.w(false);
                nvb nvbVar = f1cVar3.a;
                sy5 I = sy5.I(c1cVar3, nvbVar, null);
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) k97.n1(f1cVar3.H);
                int i5 = 0;
                while (true) {
                    c1cVar = c1cVar3;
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
                    c1cVar3 = c1cVar;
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
                if (!f1cVar3.H.q()) {
                    k97Var = primaryMessageObject;
                    str = null;
                    z = false;
                } else if (todoCompletion != null) {
                    long j = todoCompletion.date * 1000;
                    try {
                        calendar = Calendar.getInstance();
                        k97Var = primaryMessageObject;
                    } catch (Exception e) {
                        e = e;
                        k97Var = primaryMessageObject;
                    }
                    try {
                        int i7 = calendar.get(6);
                        int i8 = calendar.get(1);
                        calendar.setTimeInMillis(j);
                        int i9 = calendar.get(6);
                        int i10 = calendar.get(1);
                        str3 = (i9 == i7 && i8 == i10) ? fg6.a0(null, null, 2131743676, fg6.D0().o0().format(new Date(j))) : (i9 + 1 == i7 && i8 == i10) ? fg6.a0(null, null, 2131743675, fg6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? fg6.a0(null, null, 2131743677, fg6.D0().p0().format(new Date(j)), fg6.D0().o0().format(new Date(j))) : fg6.a0(null, null, 2131743677, fg6.D0().B0().format(new Date(j)), fg6.D0().o0().format(new Date(j)));
                        b = 1;
                    } catch (Exception e2) {
                        e = e2;
                        b = 1;
                        if4.g(e, true);
                        str3 = "LOC_ERR";
                        I.p(14, -1, str3);
                        I.k();
                        str = null;
                        z = false;
                        I.b(R.drawable.msg_cancel, fg6.M0(2131743647, null), new Runnable() { // from class: y0c
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                int i11 = i4;
                                gw1 gw1Var4 = gw1Var3;
                                f1c f1cVar4 = f1cVar3;
                                switch (b2) {
                                    case 0:
                                        qo8 qo8Var = new qo8(gw1Var4);
                                        qo8Var.s0(k97.n1(f1cVar4.H), false, i11);
                                        qo8Var.f0 = new b7a(f1cVar4, gw1Var4, (byte) 13);
                                        gw1Var4.presentFragment(qo8Var);
                                        f1cVar4.b(false);
                                        break;
                                    case 1:
                                        if (gw1Var4.W7()) {
                                            Toast.makeText(f1cVar4.getContext(), fg6.M0(2131748237, null), 1).show();
                                        } else {
                                            d1c d1cVar3 = f1cVar4.J;
                                            d1cVar3.N3(d1cVar3.d2(i11), false);
                                        }
                                        f1cVar4.b(true);
                                        break;
                                    default:
                                        if (gw1Var4.W7()) {
                                            Toast.makeText(f1cVar4.getContext(), fg6.M0(2131748237, null), 1).show();
                                        } else {
                                            d1c d1cVar4 = f1cVar4.J;
                                            d1cVar4.N3(d1cVar4.d2(i11), false);
                                        }
                                        f1cVar4.b(true);
                                        break;
                                }
                            }
                        }, false);
                        byte b2 = 3;
                        final ?? r102 = z;
                        if (todoItem2 != null) {
                        }
                        if (f1cVar3.H.u(gw1Var3.e)) {
                        }
                        gw1Var = gw1Var3;
                        c1cVar2 = c1cVar;
                        i2 = 51;
                        I.W(svb.r1(0.06f, svb.w0(svb.E8, nvbVar)));
                        rm0 k = c2e.k(nvbVar);
                        nm0 nm0Var2 = f1cVar3.G;
                        I.T(nm0Var2, k, r102);
                        I.b0();
                        ViewGroup viewGroup2 = I.H;
                        f1cVar3.R = viewGroup2;
                        viewGroup2.setPivotX(0.0f);
                        f1cVar3.R.setPivotY(0.0f);
                        c1cVar4.addView(f1cVar3.R, n0f.e(-2, -2, i2));
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        gw1Var.I6(k97Var, arrayList4, arrayList5, arrayList6);
                        om1 om1Var2 = new om1(gw1Var, (byte) 10);
                        k97Var2 = f1cVar3.H;
                        ArrayList arrayList7 = gw1Var.getMediaDataController().n;
                        if (gw1Var.z()) {
                        }
                        if (k97Var2.l3()) {
                        }
                        if (!z2) {
                        }
                        if (gw1Var.e != null) {
                        }
                        if (!z2) {
                        }
                        z4 = false;
                        TLRPC.User user3 = gw1Var.f;
                        if (user3 == null) {
                        }
                        z5 = r1;
                        sy5 J = sy5.J(c1cVar2, gw1Var.getResourceProvider(), null, !z2 || r1);
                        if (z5) {
                        }
                        size = arrayList.size();
                        i3 = 0;
                        while (i3 < size) {
                        }
                        sy5Var.W(svb.r1(0.06f, svb.w0(svb.E8, nvbVar)));
                        sy5Var.T(nm0Var, c2e.k(nvbVar), false);
                        sy5Var.b0();
                        ViewGroup viewGroup3 = sy5Var.H;
                        f1cVar.T = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        f1cVar.T.setPivotY(0.0f);
                        c1cVar4.addView(f1cVar.T, n0f.e(-2, -2, 51));
                        viewGroup = f1cVar.T;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        f1cVar2.e();
                        f1cVar2.d0 = new zu1(this, (byte) 5);
                        f1cVar2.show();
                        return z7;
                    }
                    I.p(14, -1, str3);
                    I.k();
                    str = null;
                    z = false;
                    I.b(R.drawable.msg_cancel, fg6.M0(2131743647, null), new Runnable() { // from class: y0c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b;
                            int i11 = i4;
                            gw1 gw1Var4 = gw1Var3;
                            f1c f1cVar4 = f1cVar3;
                            switch (b22) {
                                case 0:
                                    qo8 qo8Var = new qo8(gw1Var4);
                                    qo8Var.s0(k97.n1(f1cVar4.H), false, i11);
                                    qo8Var.f0 = new b7a(f1cVar4, gw1Var4, (byte) 13);
                                    gw1Var4.presentFragment(qo8Var);
                                    f1cVar4.b(false);
                                    break;
                                case 1:
                                    if (gw1Var4.W7()) {
                                        Toast.makeText(f1cVar4.getContext(), fg6.M0(2131748237, null), 1).show();
                                    } else {
                                        d1c d1cVar3 = f1cVar4.J;
                                        d1cVar3.N3(d1cVar3.d2(i11), false);
                                    }
                                    f1cVar4.b(true);
                                    break;
                                default:
                                    if (gw1Var4.W7()) {
                                        Toast.makeText(f1cVar4.getContext(), fg6.M0(2131748237, null), 1).show();
                                    } else {
                                        d1c d1cVar4 = f1cVar4.J;
                                        d1cVar4.N3(d1cVar4.d2(i11), false);
                                    }
                                    f1cVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                } else {
                    k97Var = primaryMessageObject;
                    str = null;
                    z = false;
                    final byte b3 = 2;
                    I.b(R.drawable.msg_select, fg6.M0(2131743684, null), new Runnable() { // from class: y0c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b3;
                            int i11 = i4;
                            gw1 gw1Var4 = gw1Var3;
                            f1c f1cVar4 = f1cVar3;
                            switch (b22) {
                                case 0:
                                    qo8 qo8Var = new qo8(gw1Var4);
                                    qo8Var.s0(k97.n1(f1cVar4.H), false, i11);
                                    qo8Var.f0 = new b7a(f1cVar4, gw1Var4, (byte) 13);
                                    gw1Var4.presentFragment(qo8Var);
                                    f1cVar4.b(false);
                                    break;
                                case 1:
                                    if (gw1Var4.W7()) {
                                        Toast.makeText(f1cVar4.getContext(), fg6.M0(2131748237, null), 1).show();
                                    } else {
                                        d1c d1cVar3 = f1cVar4.J;
                                        d1cVar3.N3(d1cVar3.d2(i11), false);
                                    }
                                    f1cVar4.b(true);
                                    break;
                                default:
                                    if (gw1Var4.W7()) {
                                        Toast.makeText(f1cVar4.getContext(), fg6.M0(2131748237, null), 1).show();
                                    } else {
                                        d1c d1cVar4 = f1cVar4.J;
                                        d1cVar4.N3(d1cVar4.d2(i11), false);
                                    }
                                    f1cVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                }
                byte b22 = 3;
                final ?? r1022 = z;
                if (todoItem2 != null) {
                    I.b(R.drawable.menu_reply, fg6.M0(2131743668, str), new oyb(f1cVar3, gw1Var3, todoItem2, b22), z);
                    if (k97.B0(f1cVar3.H.k) < 0) {
                        qh7 s1 = qh7.s1(f1cVar3.H.K1);
                        String q = ai3.q(s1.b2(k97.B0(f1cVar3.H.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(s1.P2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-k97.B0(f1cVar3.H.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(f1cVar3.H.f1());
                        sb.append("?task=");
                        sb.append(todoItem2.id);
                        String sb2 = sb.toString();
                        str2 = null;
                        r10 = 0;
                        I.b(R.drawable.msg_link, fg6.M0(2131751720, null), new geb(f1cVar3, sb2, (byte) 29), false);
                    } else {
                        str2 = null;
                        r10 = 0;
                    }
                    I.b(R.drawable.msg_copy, fg6.M0(2131751725, str2), new x0c(f1cVar3, todoItem2, (byte) r10), r10);
                    r1022 = r10;
                }
                if (f1cVar3.H.u(gw1Var3.e)) {
                    I.b(R.drawable.msg_edit, fg6.M0(2131743671, null), new Runnable() { // from class: y0c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b222 = r1022;
                            int i11 = i;
                            gw1 gw1Var4 = gw1Var3;
                            f1c f1cVar4 = f1cVar3;
                            switch (b222) {
                                case 0:
                                    qo8 qo8Var = new qo8(gw1Var4);
                                    qo8Var.s0(k97.n1(f1cVar4.H), false, i11);
                                    qo8Var.f0 = new b7a(f1cVar4, gw1Var4, (byte) 13);
                                    gw1Var4.presentFragment(qo8Var);
                                    f1cVar4.b(false);
                                    break;
                                case 1:
                                    if (gw1Var4.W7()) {
                                        Toast.makeText(f1cVar4.getContext(), fg6.M0(2131748237, null), 1).show();
                                    } else {
                                        d1c d1cVar3 = f1cVar4.J;
                                        d1cVar3.N3(d1cVar3.d2(i11), false);
                                    }
                                    f1cVar4.b(true);
                                    break;
                                default:
                                    if (gw1Var4.W7()) {
                                        Toast.makeText(f1cVar4.getContext(), fg6.M0(2131748237, null), 1).show();
                                    } else {
                                        d1c d1cVar4 = f1cVar4.J;
                                        d1cVar4.N3(d1cVar4.d2(i11), false);
                                    }
                                    f1cVar4.b(true);
                                    break;
                            }
                        }
                    }, r1022);
                    if (tL_messageMediaToDo.todo.list.size() > 1) {
                        gw1Var = gw1Var3;
                        c1cVar2 = c1cVar;
                        i2 = 51;
                        I.b(R.drawable.msg_delete, fg6.M0(2131743672, null), new xla((Object) f1cVar3, (Object) tL_messageMediaToDo, i4, (Object) gw1Var, (byte) 13), r1022);
                        I.W(svb.r1(0.06f, svb.w0(svb.E8, nvbVar)));
                        rm0 k2 = c2e.k(nvbVar);
                        nm0 nm0Var22 = f1cVar3.G;
                        I.T(nm0Var22, k2, r1022);
                        I.b0();
                        ViewGroup viewGroup22 = I.H;
                        f1cVar3.R = viewGroup22;
                        viewGroup22.setPivotX(0.0f);
                        f1cVar3.R.setPivotY(0.0f);
                        c1cVar4.addView(f1cVar3.R, n0f.e(-2, -2, i2));
                        ArrayList arrayList42 = new ArrayList();
                        ArrayList arrayList52 = new ArrayList();
                        ArrayList arrayList62 = new ArrayList();
                        gw1Var.I6(k97Var, arrayList42, arrayList52, arrayList62);
                        om1 om1Var22 = new om1(gw1Var, (byte) 10);
                        k97Var2 = f1cVar3.H;
                        ArrayList arrayList72 = gw1Var.getMediaDataController().n;
                        z2 = gw1Var.z() && !gw1Var.W7() && gw1Var.f == null && k97Var2.x2() && !((se2.T(gw1Var.e) && !gw1Var.e.megagroup) || se2.p0(gw1Var.e) || arrayList72.isEmpty() || !k97Var2.k.reactions.can_see_list || k97Var2.l4());
                        if (k97Var2.l3()) {
                            arrayList = arrayList42;
                            TLRPC.ChatFull N0 = gw1Var.getMessagesController().N0(-k97Var2.a1());
                            if (N0 != null) {
                                if (!gw1Var.z()) {
                                    if (gw1Var.g4 != 5) {
                                        if (!gw1Var.W7()) {
                                            if (k97Var2.d4()) {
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
                            if (!k97Var2.l4() && gw1Var.g4 != 5 && !gw1Var.z() && !gw1Var.W7() && k97Var2.d4()) {
                                if ((r0 = gw1Var.s8) != null) {
                                }
                            }
                            z3 = false;
                        }
                        boolean z8 = (!z2 || gw1Var.W7() || gw1Var.e == null || !k97Var2.P3() || !k97Var2.q4() || k97Var2.Z2() || k97Var2.o4() || k97Var2.n4() || k97Var2.k.media_unread || k97Var2.F4() || ConnectionsManager.getInstance(gw1Var.getCurrentAccount()).getCurrentTime() - k97Var2.k.date >= gw1Var.getMessagesController().n4.Z0.f() || (!se2.n0(gw1Var.e) && se2.T(gw1Var.e)) || (chatFull = gw1Var.s8) == null || chatFull.participants_count > gw1Var.getMessagesController().n4.Y0.f() || (k97Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || gw1Var.g4 == 3 || !k97Var2.z() || se2.p0(gw1Var.e)) ? false : true;
                        if (gw1Var.e != null && !k97Var2.O3() && se2.p0(gw1Var.e) && se2.A(gw1Var.getCurrentAccount(), gw1Var.e, 24)) {
                            long j2 = gw1Var.e.linked_monoforum_id;
                            k97Var2.a1();
                        }
                        if (!z2 && gw1Var.e == null && gw1Var.h == null && (user = gw1Var.f) != null && !ijc.D(user) && !ijc.B(gw1Var.f) && !ijc.u(gw1Var.f)) {
                            user2 = gw1Var.f;
                            if (!user2.bot && !ijc.C(user2.id) && (((userFull = gw1Var.t8) == null || !userFull.read_dates_private) && !gw1Var.W7() && k97Var2.P3() && k97Var2.q4() && !k97Var2.Z2() && !k97Var2.o4() && !k97Var2.n4() && !k97Var2.k.media_unread && !k97Var2.F4() && gw1Var.getConnectionsManager().getCurrentTime() - k97Var2.k.date < gw1Var.getMessagesController().n4.a1.f() && !(k97Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                                z4 = true;
                                TLRPC.User user32 = gw1Var.f;
                                boolean z9 = ((user32 == null && (ijc.B(user32) || ijc.u(gw1Var.f))) || gw1Var.W7() || !k97Var2.Y2() || (k97Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                                z5 = z8;
                                sy5 J2 = sy5.J(c1cVar2, gw1Var.getResourceProvider(), null, !z2 || z8);
                                if (z5) {
                                    ua7 ua7Var = new ua7(f1cVar3.getContext(), gw1Var.getCurrentAccount(), k97Var2, gw1Var.e);
                                    FrameLayout frameLayout = new FrameLayout(f1cVar3.getContext());
                                    frameLayout.addView(ua7Var, n0f.c(36.0f, -1));
                                    sy5 M = J2.M();
                                    c8 c8Var = new c8(0, f1cVar3.a, f1cVar3.getContext(), true, false);
                                    c8Var.setItemHeight(44);
                                    z6 = z3;
                                    c8Var.k(fg6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                                    c8Var.getTextView().setPadding(fg6.a0 ? 0 : ul.M(40.0f), 0, fg6.a0 ? ul.M(40.0f) : 0, 0);
                                    FrameLayout frameLayout2 = new FrameLayout(f1cVar3.getContext());
                                    LinearLayout linearLayout = new LinearLayout(f1cVar3.getContext());
                                    qwb.h(svb.G8, nvbVar, linearLayout);
                                    linearLayout.setOrientation(1);
                                    gw1Var2 = gw1Var;
                                    ce9 a = ua7Var.a();
                                    frameLayout2.addView(c8Var);
                                    linearLayout.addView(frameLayout2);
                                    linearLayout.addView(new l8(f1cVar3.getContext(), nvbVar), n0f.o(-1, 8));
                                    frameLayout2.setOnClickListener(new zo8(J2, (byte) 1));
                                    arrayList2 = arrayList52;
                                    b1c b1cVar = new b1c(f1cVar3, ua7Var, gw1Var2, a, linearLayout, J2, M);
                                    sy5Var = J2;
                                    f1cVar = f1cVar3;
                                    ua7Var.setOnClickListener(b1cVar);
                                    linearLayout.addView(a, n0f.o(-1, -2));
                                    M.q(linearLayout);
                                    sy5Var.q(frameLayout);
                                    sy5Var.k();
                                    k97Var3 = k97Var2;
                                    arrayList3 = arrayList62;
                                    nm0Var = nm0Var22;
                                    om1Var = om1Var22;
                                } else {
                                    om1Var = om1Var22;
                                    sy5Var = J2;
                                    f1cVar = f1cVar3;
                                    z6 = z3;
                                    arrayList2 = arrayList52;
                                    gw1Var2 = gw1Var;
                                    arrayList3 = arrayList62;
                                    nm0Var = nm0Var22;
                                    if (z4) {
                                        k97Var3 = k97Var2;
                                        sy5Var.r(new oa7(f1cVar.getContext(), 0, k97Var3, new w0c(f1cVar, (byte) 0), f1cVar.a), n0f.o(-1, 36));
                                        sy5Var.k();
                                    } else {
                                        k97Var3 = k97Var2;
                                        if (z9) {
                                            sy5Var.r(new oa7(f1cVar.getContext(), 1, k97Var3, new w0c(f1cVar, (byte) 2), f1cVar.a), n0f.o(-1, 36));
                                            sy5Var.k();
                                        }
                                    }
                                }
                                size = arrayList.size();
                                i3 = 0;
                                while (i3 < size) {
                                    sy5Var.b(((Integer) arrayList.get(i3)).intValue(), (CharSequence) arrayList2.get(i3), new j69((Object) f1cVar, (Object) om1Var, ((Integer) arrayList3.get(i3)).intValue(), (byte) 28), false);
                                    i3++;
                                    arrayList2 = arrayList2;
                                }
                                sy5Var.W(svb.r1(0.06f, svb.w0(svb.E8, nvbVar)));
                                sy5Var.T(nm0Var, c2e.k(nvbVar), false);
                                sy5Var.b0();
                                ViewGroup viewGroup32 = sy5Var.H;
                                f1cVar.T = viewGroup32;
                                viewGroup32.setPivotX(0.0f);
                                f1cVar.T.setPivotY(0.0f);
                                c1cVar4.addView(f1cVar.T, n0f.e(-2, -2, 51));
                                viewGroup = f1cVar.T;
                                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new a1c(f1cVar, (byte) 0));
                                    f1cVar.T.setOnTouchListener(new c7(f1cVar, (byte) 17));
                                }
                                if (z6) {
                                    gw1 gw1Var4 = gw1Var2;
                                    ib9 ib9Var = new ib9((gw1Var2.getUserConfig().e() > gw1Var2.a() ? 1 : (gw1Var2.getUserConfig().e() == gw1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, gw1Var2.getCurrentAccount(), f1cVar.a, f1cVar.getContext(), gw1Var4);
                                    ib9Var.a = true;
                                    ib9Var.setPadding(ul.M(4.0f) + (fg6.a0 ? 0 : 24), ul.M(4.0f), ul.M(4.0f) + (fg6.a0 ? 24 : 0), ul.M(22.0f));
                                    f1cVar2 = f1cVar;
                                    k97 k97Var6 = k97Var3;
                                    ib9Var.setDelegate(new z6d(f1cVar2, gw1Var4, k97Var6, ib9Var, false, (byte) 16));
                                    f1cVar2.Q = ib9Var;
                                    c1cVar4.addView(ib9Var, n0f.e(-2, (int) ((ib9Var.getTopOffset() / ul.p) + 52.0f + 22.0f), 51));
                                    z7 = true;
                                    ib9Var.m(k97Var6, gw1Var4.s8, true);
                                    f1cVar2.Q.setTransitionProgress(1.0f);
                                } else {
                                    f1cVar2 = f1cVar;
                                    z7 = true;
                                }
                                f1cVar2.e();
                                f1cVar2.d0 = new zu1(this, (byte) 5);
                                f1cVar2.show();
                                return z7;
                            }
                        }
                        z4 = false;
                        TLRPC.User user322 = gw1Var.f;
                        if (user322 == null) {
                        }
                        z5 = z8;
                        sy5 J22 = sy5.J(c1cVar2, gw1Var.getResourceProvider(), null, !z2 || z8);
                        if (z5) {
                        }
                        size = arrayList.size();
                        i3 = 0;
                        while (i3 < size) {
                        }
                        sy5Var.W(svb.r1(0.06f, svb.w0(svb.E8, nvbVar)));
                        sy5Var.T(nm0Var, c2e.k(nvbVar), false);
                        sy5Var.b0();
                        ViewGroup viewGroup322 = sy5Var.H;
                        f1cVar.T = viewGroup322;
                        viewGroup322.setPivotX(0.0f);
                        f1cVar.T.setPivotY(0.0f);
                        c1cVar4.addView(f1cVar.T, n0f.e(-2, -2, 51));
                        viewGroup = f1cVar.T;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        f1cVar2.e();
                        f1cVar2.d0 = new zu1(this, (byte) 5);
                        f1cVar2.show();
                        return z7;
                    }
                }
                gw1Var = gw1Var3;
                c1cVar2 = c1cVar;
                i2 = 51;
                I.W(svb.r1(0.06f, svb.w0(svb.E8, nvbVar)));
                rm0 k22 = c2e.k(nvbVar);
                nm0 nm0Var222 = f1cVar3.G;
                I.T(nm0Var222, k22, r1022);
                I.b0();
                ViewGroup viewGroup222 = I.H;
                f1cVar3.R = viewGroup222;
                viewGroup222.setPivotX(0.0f);
                f1cVar3.R.setPivotY(0.0f);
                c1cVar4.addView(f1cVar3.R, n0f.e(-2, -2, i2));
                ArrayList arrayList422 = new ArrayList();
                ArrayList arrayList522 = new ArrayList();
                ArrayList arrayList622 = new ArrayList();
                gw1Var.I6(k97Var, arrayList422, arrayList522, arrayList622);
                om1 om1Var222 = new om1(gw1Var, (byte) 10);
                k97Var2 = f1cVar3.H;
                ArrayList arrayList722 = gw1Var.getMediaDataController().n;
                if (gw1Var.z()) {
                }
                if (k97Var2.l3()) {
                }
                if (!z2) {
                }
                if (gw1Var.e != null) {
                    long j22 = gw1Var.e.linked_monoforum_id;
                    k97Var2.a1();
                }
                if (!z2) {
                    user2 = gw1Var.f;
                    if (!user2.bot) {
                        z4 = true;
                        TLRPC.User user3222 = gw1Var.f;
                        if (user3222 == null) {
                        }
                        z5 = z8;
                        sy5 J222 = sy5.J(c1cVar2, gw1Var.getResourceProvider(), null, !z2 || z8);
                        if (z5) {
                        }
                        size = arrayList.size();
                        i3 = 0;
                        while (i3 < size) {
                        }
                        sy5Var.W(svb.r1(0.06f, svb.w0(svb.E8, nvbVar)));
                        sy5Var.T(nm0Var, c2e.k(nvbVar), false);
                        sy5Var.b0();
                        ViewGroup viewGroup3222 = sy5Var.H;
                        f1cVar.T = viewGroup3222;
                        viewGroup3222.setPivotX(0.0f);
                        f1cVar.T.setPivotY(0.0f);
                        c1cVar4.addView(f1cVar.T, n0f.e(-2, -2, 51));
                        viewGroup = f1cVar.T;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        f1cVar2.e();
                        f1cVar2.d0 = new zu1(this, (byte) 5);
                        f1cVar2.show();
                        return z7;
                    }
                }
                z4 = false;
                TLRPC.User user32222 = gw1Var.f;
                if (user32222 == null) {
                }
                z5 = z8;
                sy5 J2222 = sy5.J(c1cVar2, gw1Var.getResourceProvider(), null, !z2 || z8);
                if (z5) {
                }
                size = arrayList.size();
                i3 = 0;
                while (i3 < size) {
                }
                sy5Var.W(svb.r1(0.06f, svb.w0(svb.E8, nvbVar)));
                sy5Var.T(nm0Var, c2e.k(nvbVar), false);
                sy5Var.b0();
                ViewGroup viewGroup32222 = sy5Var.H;
                f1cVar.T = viewGroup32222;
                viewGroup32222.setPivotX(0.0f);
                f1cVar.T.setPivotY(0.0f);
                c1cVar4.addView(f1cVar.T, n0f.e(-2, -2, 51));
                viewGroup = f1cVar.T;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z6) {
                }
                f1cVar2.e();
                f1cVar2.d0 = new zu1(this, (byte) 5);
                f1cVar2.show();
                return z7;
            }
        }
        return false;
    }

    @Override // kd2
    public final void E1(qd2 qd2Var, TLObject tLObject, boolean z) {
        fp5 fp5Var;
        int i;
        int i2;
        fp5 fp5Var2;
        gw1 gw1Var = this.a;
        if (gw1Var.getParentActivity() == null || tLObject == null) {
            return;
        }
        fp5Var = ((e) gw1Var).parentLayout;
        if (fp5Var != null) {
            fp5Var2 = ((e) gw1Var).parentLayout;
            if (((ActionBarLayout) fp5Var2).w()) {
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
            if (se2.V(z2 ? (TLRPC.Chat) tLObject : null)) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                i = ((e) gw1Var).currentAccount;
                long j = -chat.id;
                long j2 = chat.min ? 0L : chat.access_hash;
                i2 = ((e) gw1Var).currentAccount;
                nd4 nd4Var = new nd4(j, j2, 0, "open_channel", null, "channel_rec", null, kd4.g(i2), Utilities.b.nextLong());
                String i3 = kd4.i(i);
                if (i3 != null) {
                    kd4.e.postRunnable(new dd4(i3, nd4Var, b));
                }
            }
            gw1Var.presentFragment(new gw1(bundle));
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, gw1Var.getResourceProvider(), gw1Var.getParentActivity());
        qwb.h(svb.G8, gw1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        c8 c8Var = new c8(gw1Var.getParentActivity(), false, false);
        c8Var.k(fg6.M0(2131747486, null), R.drawable.msg_channel, null);
        c8Var.setMinimumWidth(yt7.p2);
        c8Var.setOnClickListener(new x91(this, (byte) 9));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        c8 c8Var2 = new c8(gw1Var.getParentActivity(), false, false);
        c8Var2.k(fg6.M0(2131746337, null), R.drawable.msg_addbot, null);
        c8Var2.setMinimumWidth(yt7.p2);
        c8Var2.setOnClickListener(new c0(this, (TLRPC.Chat) tLObject, qd2Var, (byte) 19));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
        gw1 gw1Var2 = new gw1(bundle);
        gw1Var2.ia = true;
        gw1Var.presentFragmentAsPreviewWithMenu(gw1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
        gw1Var.p5();
    }

    @Override // kd2
    public final void F(qd2 qd2Var, TLRPC.Document document, RectF rectF) {
        if (qd2Var == null || document == null) {
            return;
        }
        gw1 gw1Var = this.a;
        if (gw1Var.getParentLayout() == null || !V1(qd2Var)) {
            return;
        }
        boolean K3 = k97.K3(document);
        qd2Var.setScrimBlockBounds(rectF);
        sy5 K = sy5.K(gw1Var, qd2Var);
        K.b(R.drawable.msg_download, fg6.M0(K3 ? 2131745584 : 2131745604, null), new to1(this, qd2Var, document, (byte) 6), false);
        K.p = new bv1(qd2Var, rectF, (byte) 0);
        K.c0();
    }

    @Override // kd2
    public final boolean F0(qd2 qd2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        int i;
        int i2;
        boolean m3 = k97.m3(qd2Var.getMessageObject().k);
        gw1 gw1Var = this.a;
        if (m3) {
            TLRPC.Message message = qd2Var.getMessageObject().k;
            long n = ai3.n(message != null ? message.from_id : null);
            h41 b0 = h41.b0(gw1Var);
            i2 = ((e) gw1Var).currentAccount;
            b0.Q(R.raw.passcode_lock_close, 36, ul.U2(fg6.a0(null, null, 2131743682, ai3.k(i2, n)))).k(true);
            return false;
        }
        if (!qd2Var.getMessageObject().q()) {
            TLRPC.Message message2 = qd2Var.getMessageObject().k;
            long n2 = ai3.n(message2 != null ? message2.from_id : null);
            h41 b02 = h41.b0(gw1Var);
            i = ((e) gw1Var).currentAccount;
            b02.Q(R.raw.passcode_lock_close, 36, ul.U2(fg6.a0(null, null, 2131743683, ai3.k(i, n2)))).k(true);
            return false;
        }
        if (!gw1Var.getUserConfig().p()) {
            h41.b0(gw1Var).Q(R.raw.star_premium_2, 36, ul.P2(fg6.M0(2131743659, null), -1, 2, new zu1(this, (byte) 9), null)).k(true);
            return false;
        }
        final long M = se2.M(gw1Var.e, gw1Var.s8, true);
        final vea sendMessagesHelper = gw1Var.getSendMessagesHelper();
        final k97 messageObject = qd2Var.getMessageObject();
        sendMessagesHelper.getClass();
        if (messageObject == null) {
            return true;
        }
        final int hash = Objects.hash(Long.valueOf(k97.B0(messageObject.k)), Integer.valueOf(messageObject.f1()), Integer.valueOf(todoItem.id));
        sendMessagesHelper.I.put(Integer.valueOf(hash), Boolean.valueOf(z));
        TLRPC.TL_messages_toggleTodoCompleted tL_messages_toggleTodoCompleted = new TLRPC.TL_messages_toggleTodoCompleted();
        tL_messages_toggleTodoCompleted.msg_id = messageObject.f1();
        tL_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().j1(k97.B0(messageObject.k));
        if (z) {
            tL_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
        } else {
            tL_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
        }
        sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_toggleTodoCompleted, new RequestDelegate() { // from class: gea
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                vea veaVar = vea.this;
                final boolean z2 = z;
                if (tL_error == null) {
                    final gk7 messagesStorage = veaVar.getMessagesStorage();
                    k97 k97Var = messageObject;
                    final long B0 = k97.B0(k97Var.k);
                    final int f1 = k97Var.f1();
                    final int i3 = todoItem.id;
                    final long e = messagesStorage.getUserConfig().e();
                    final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                    ar3 ar3Var = messagesStorage.a;
                    final long j = M;
                    ar3Var.b(new Runnable() { // from class: lj7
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
                            gk7 gk7Var = gk7.this;
                            long j2 = B0;
                            int i4 = f1;
                            long j3 = e;
                            long j4 = j;
                            int i5 = i3;
                            boolean z3 = z2;
                            int i6 = currentTime;
                            SQLiteCursor sQLiteCursor3 = null;
                            try {
                                sQLiteCursor = gk7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
                                try {
                                    if (sQLiteCursor.next() && (byteBufferValue2 = sQLiteCursor.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), true);
                                        TLdeserialize.readAttachPath(byteBufferValue2, j3);
                                        byteBufferValue2.reuse();
                                        sQLiteCursor.dispose();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                                            k97.a6(gk7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia, i5, z3, i6);
                                            sQLitePreparedStatement = gk7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                                            try {
                                                sQLitePreparedStatement.requery();
                                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                                k97.r5(TLdeserialize);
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
                                                    if4.g(e, true);
                                                    if (sQLiteCursor != null) {
                                                        sQLiteCursor.dispose();
                                                        sQLiteCursor = null;
                                                    }
                                                    if (sQLitePreparedStatement2 != null) {
                                                        sQLitePreparedStatement2.dispose();
                                                        sQLitePreparedStatement3 = null;
                                                        if (gk7Var.u0(5, j2)) {
                                                        }
                                                    } else {
                                                        sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                                        if (gk7Var.u0(5, j2)) {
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
                                if (gk7Var.u0(5, j2)) {
                                    try {
                                        sQLiteCursor2 = sQLiteCursor;
                                        try {
                                            queryFinalized = gk7Var.b.queryFinalized("SELECT data FROM messages_topics WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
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
                                            if4.g(e, true);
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
                                            k97.a6(gk7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia2, i5, z3, i6);
                                            queryFinalized.dispose();
                                            try {
                                                SQLitePreparedStatement executeFast = gk7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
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
                                                        if4.g(e, true);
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
                    veaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                }
                ul.e3(new y84((Object) veaVar, hash, z2, (byte) 3));
            }
        });
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v9, types: [org.telegram.tgnet.TLRPC$ChatParticipant] */
    /* JADX WARN: Type inference failed for: r8v0, types: [qv1] */
    @Override // kd2
    public final void F1(qd2 qd2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull N0;
        TLRPC.User currentUser = qd2Var.getCurrentUser();
        gw1 gw1Var = this.a;
        if (!ul.E1(gw1Var.getParentActivity()) || (chat = gw1Var.e) == null || currentUser == null || se2.V(chat)) {
            return;
        }
        qh7 messagesController = gw1Var.getMessagesController();
        long j = gw1Var.e.id;
        long j2 = currentUser.id;
        qm6 qm6Var = (qm6) messagesController.s1.f(j);
        if (qm6Var == null && (N0 = messagesController.N0(j)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j2) {
                    break;
                }
            }
        }
        chatParticipant = (TLObject) qm6Var.f(j2);
        d(qd2Var, chatParticipant);
    }

    @Override // kd2
    public final void G(qd2 qd2Var) {
        k97 messageObject = qd2Var.getMessageObject();
        messageObject.k.summarizedOpen = !r1.summarizedOpen;
        messageObject.h6(true);
        gw1 gw1Var = this.a;
        gw1Var.getMessagesStorage().a2(k97.B0(messageObject.k), messageObject.k);
        gw1Var.getMessagesController().l4.h(messageObject, true, false);
        e(qd2Var, true, false, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x00ff, code lost:
    
        if (ai3.n(r5) != r8.l6) goto L77;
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
    @Override // kd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(qd2 qd2Var, int i, float f, float f2, boolean z) {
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
        k97 k97Var;
        TLRPC.MessageReplyHeader messageReplyHeader6;
        TLRPC.MessageReplyHeader messageReplyHeader7;
        TLRPC.Message message3;
        TL_stories.StoryItem storyItem;
        a aVar;
        boolean b = b();
        gw1 gw1Var = this.a;
        if (!b && !z) {
            aVar = ((e) gw1Var).actionBar;
            if ((aVar.C() || gw1Var.b8()) && !gw1Var.w9.y(qd2Var.getMessageObject())) {
                gw1Var.Ra(qd2Var, f, f2, !qd2Var.C2(f));
                return;
            }
            return;
        }
        if (ijc.B(gw1Var.f)) {
            c1(qd2Var);
            return;
        }
        k97 messageObject = qd2Var.getMessageObject();
        if (messageObject != null) {
            if (messageObject.f4() && (storyItem = (message3 = messageObject.k).replyStory) != null) {
                if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    gu2.u(null, 2131744202, h41.b0(gw1Var), R.raw.story_bomb1, 36);
                    return;
                }
                storyItem.dialogId = ai3.n(message3.reply_to.peer);
                storyItem.messageId = messageObject.f1();
                storyItem.messageType = 3;
                meb.b(storyItem, gw1Var.f);
                gw1Var.getOrCreateStoryViewer().J(gw1Var.getParentActivity(), storyItem, deb.a(gw1Var.A0));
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
                long j2 = gw1Var.l6;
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
                                    j2 = ai3.n(peer2);
                                }
                                j = Long.MAX_VALUE;
                            } else {
                                TLRPC.Peer peer3 = messageFwdHeader.saved_from_peer;
                                if (peer3 != null) {
                                    j2 = ai3.n(peer3);
                                }
                                j = Long.MAX_VALUE;
                            }
                        }
                    } else {
                        if (!(peer instanceof TLRPC.TL_peerUser)) {
                            long n = ai3.n(peer);
                            z2 = true;
                            j = n;
                            str3 = str2;
                            M0 = j >= 0 ? gw1Var.getMessagesController().M0(Long.valueOf(-j)) : null;
                            if (j != Long.MAX_VALUE) {
                                boolean z3 = z2;
                                if (j == gw1Var.l6 || M0 == null || se2.t0(M0) || (!M0.left && !M0.kicked)) {
                                    if (((j == gw1Var.l6 && (!se2.c0(gw1Var.e) || !z3)) || j == Long.MAX_VALUE) && (gw1Var.g4 != 3 || ((k97Var = messageObject.C) != null && k97Var.Q1() == gw1Var.c()))) {
                                        int i2 = gw1Var.g4;
                                        if (i2 == 2 || i2 == 1) {
                                            gw1Var.p9.o(i);
                                            gw1Var.finishFragment();
                                            return;
                                        }
                                        if (bArr != 0) {
                                            gw1Var.k8 = bArr;
                                        } else if (num != null) {
                                            gw1Var.j8 = num;
                                        } else {
                                            TLRPC.Message message5 = messageObject.k;
                                            if (message5 != null && (messageReplyHeader5 = message5.reply_to) != null && messageReplyHeader5.quote) {
                                                gw1Var.g8 = true;
                                                gw1Var.i8 = messageReplyHeader5.quote_text;
                                                gw1Var.l8 = r9;
                                                gw1Var.f8 = true;
                                            }
                                        }
                                        hc7 hc7Var = new hc7((Object) this, i, (Object) messageObject, (Object) num, (Object) bArr, (byte) 10);
                                        if (!gw1Var.D0.O) {
                                            hc7Var.run();
                                            return;
                                        }
                                        gw1Var.G3 = false;
                                        gw1Var.Lb(false, true, false);
                                        gw1Var.pd(gw1Var.getMediaDataController().e0(), gw1Var.getMediaDataController().f1, gw1Var.getMediaDataController().k0());
                                        ul.f3(hc7Var, 80L);
                                        return;
                                    }
                                    Integer num2 = num;
                                    byte[] bArr3 = bArr;
                                    if (LaunchActivity.H1 != null) {
                                        p11 p11Var = gw1Var.yc;
                                        if (p11Var != null) {
                                            p11Var.a(false);
                                            gw1Var.yc = null;
                                        }
                                        LaunchActivity launchActivity = LaunchActivity.H1;
                                        final nu nuVar = new nu(this, messageObject, qd2Var);
                                        gw1Var.yc = nuVar;
                                        int f1 = messageObject.f1();
                                        ArrayList arrayList = launchActivity.e0;
                                        if (j < 0 && (M02 = qh7.s1(launchActivity.P).M0(Long.valueOf(-j))) != null && se2.c0(M02)) {
                                            nuVar.d();
                                            final byte b2 = 0;
                                            launchActivity.l0(j, Integer.valueOf(i), str3, num2, bArr3, new Runnable() { // from class: c56
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b3 = b2;
                                                    nu nuVar2 = nuVar;
                                                    switch (b3) {
                                                        case 0:
                                                            String str5 = LaunchActivity.C1;
                                                            nuVar2.c(false);
                                                            break;
                                                        default:
                                                            String str6 = LaunchActivity.C1;
                                                            nuVar2.c(false);
                                                            break;
                                                    }
                                                }
                                            }, f1, r9);
                                            return;
                                        }
                                        String str5 = str3;
                                        int i3 = r9;
                                        nuVar.d();
                                        Bundle bundle = new Bundle();
                                        if (j >= 0) {
                                            bundle.putLong("user_id", j);
                                        } else {
                                            long j3 = -j;
                                            TLRPC.Chat M03 = qh7.s1(launchActivity.P).M0(Long.valueOf(j3));
                                            if (M03 != null && M03.forum) {
                                                final byte b3 = 1;
                                                launchActivity.l0(j, Integer.valueOf(i), str5, num2, bArr3, new Runnable() { // from class: c56
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        byte b32 = b3;
                                                        nu nuVar2 = nuVar;
                                                        switch (b32) {
                                                            case 0:
                                                                String str52 = LaunchActivity.C1;
                                                                nuVar2.c(false);
                                                                break;
                                                            default:
                                                                String str6 = LaunchActivity.C1;
                                                                nuVar2.c(false);
                                                                break;
                                                        }
                                                    }
                                                }, f1, i3);
                                                return;
                                            }
                                            bundle.putLong("chat_id", j3);
                                        }
                                        bundle.putInt("message_id", i);
                                        e eVar = !arrayList.isEmpty() ? (e) f10.g(1, arrayList) : null;
                                        if (eVar == null || qh7.s1(launchActivity.P).C(bundle, eVar, null, null)) {
                                            ul.e3(new p46(launchActivity, bundle, bArr3, i, num2, str5, i3, j, nuVar, eVar));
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
                                h41.b0(gw1Var).Q(R.raw.error, 36, fg6.M0((message6 == null && (messageReplyHeader3 = message6.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? se2.T(M0) ? 2131746107 : 2131746108 : 2131746106 : (M0 == null && M0.megagroup) ? 2131745929 : !se2.T(M0) ? 2131745930 : 2131745931, null)).k(true);
                            } else {
                                messageObject.d1 = true;
                                gw1Var.ad(messageObject, true);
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
                    h41.b0(gw1Var).Q(R.raw.error, 36, fg6.M0((message62 == null && (messageReplyHeader3 = message62.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? se2.T(M0) ? 2131746107 : 2131746108 : 2131746106 : (M0 == null && M0.megagroup) ? 2131745929 : !se2.T(M0) ? 2131745930 : 2131745931, null)).k(true);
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
                h41.b0(gw1Var).Q(R.raw.error, 36, fg6.M0((message622 == null && (messageReplyHeader3 = message622.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? se2.T(M0) ? 2131746107 : 2131746108 : 2131746106 : (M0 == null && M0.megagroup) ? 2131745929 : !se2.T(M0) ? 2131745930 : 2131745931, null)).k(true);
            }
            num = Integer.valueOf(messageReplyHeader7.todo_item_id);
            str = null;
            str2 = str;
            bArr = str;
            long j22 = gw1Var.l6;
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
            h41.b0(gw1Var).Q(R.raw.error, 36, fg6.M0((message6222 == null && (messageReplyHeader3 = message6222.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? se2.T(M0) ? 2131746107 : 2131746108 : 2131746106 : (M0 == null && M0.megagroup) ? 2131745929 : !se2.T(M0) ? 2131745930 : 2131745931, null)).k(true);
        }
    }

    @Override // kd2
    public final void H0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        gw1 gw1Var = this.a;
        if (gw1Var.a8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) vob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (gw1Var.getParentActivity() != null) {
            if (gw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                ts1 ts1Var = gw1Var.a0;
                k97 messageObject = qd2Var.getMessageObject();
                k97 messageObject2 = qd2Var.getMessageObject();
                jr1 jr1Var = null;
                String str = tL_inlineButtonTypeUrl != null ? tL_inlineButtonTypeUrl.url : null;
                p11 p11Var = gw1Var.yc;
                if (p11Var != null) {
                    p11Var.a(true);
                    gw1Var.yc = null;
                }
                if (str == null || qd2Var.getMessageObject() == null) {
                    gw1Var.yc = null;
                } else {
                    jr1Var = new jr1(gw1Var, qd2Var.getMessageObject().f1(), str, qd2Var, (byte) 1);
                    gw1Var.yc = jr1Var;
                }
                ts1Var.u0(keyboardButtonProto, messageObject, messageObject2, jr1Var);
            }
        }
    }

    @Override // kd2
    public final void H1(qd2 qd2Var) {
        k97 messageObject = qd2Var.getMessageObject();
        gw1 gw1Var = this.a;
        gw1Var.v5 = messageObject;
        gw1Var.C7();
    }

    @Override // kd2
    public final xk8 I1() {
        return this.a.Va;
    }

    @Override // kd2
    public final boolean J() {
        SparseArray[] sparseArrayArr = this.a.o6;
        return sparseArrayArr[1].size() + sparseArrayArr[0].size() > 0;
    }

    @Override // kd2
    public final void J0(qd2 qd2Var) {
        int i;
        int i2;
        fs1 fs1Var;
        k97 primaryMessageObject = qd2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.c3 = !primaryMessageObject.c3;
            primaryMessageObject.M1 = true;
            gw1 gw1Var = this.a;
            cs1 cs1Var = gw1Var.A0;
            if (cs1Var != null && (fs1Var = gw1Var.C0) != null && fs1Var.y < 0) {
                for (int childCount = cs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = gw1Var.A0.getChildAt(childCount);
                    gw1Var.A0.getClass();
                    i = RecyclerView.S(childAt);
                    if (i >= 0) {
                        if (!(childAt instanceof qd2)) {
                            if (childAt instanceof km1) {
                                i2 = gw1Var.h7(childAt);
                                break;
                            }
                        } else {
                            if (((qd2) childAt).getCurrentMessagesGroup() == null) {
                                i2 = gw1Var.h7(childAt);
                                break;
                            }
                        }
                    }
                }
            }
            i = -1;
            i2 = 0;
            gw1Var.bd(primaryMessageObject, false);
            uk5 uk5Var = gw1Var.P1;
            if (uk5Var != null) {
                uk5Var.f(true);
            }
            if (i < 0 || qd2Var.getCurrentMessagesGroup() != null) {
                return;
            }
            gw1Var.C0.g1(i, i2);
        }
    }

    @Override // kd2
    public final void J1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new em2(str2, str, false), 0, spannableString.length(), 33);
        ul.g(spannableString);
        h41.b0(this.a).i(fg6.M0(2131751980, null)).j();
    }

    @Override // kd2
    public final void K(qd2 qd2Var, CharacterStyle characterStyle, boolean z) {
        y02 y02Var;
        gw1 gw1Var = this.a;
        if (!z && (y02Var = gw1Var.c4) != null) {
            y02Var.b(qd2Var.getMessageObject(), characterStyle instanceof fgc ? "@" : (!(characterStyle instanceof URLSpan) || (characterStyle instanceof rr4)) ? null : ((URLSpan) characterStyle).getURL());
        }
        gw1Var.m6(characterStyle, z, qd2Var.getMessageObject(), qd2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[RETURN] */
    @Override // kd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean K1(long j) {
        TLRPC.ChatFull N0;
        gw1 gw1Var = this.a;
        TLRPC.Chat chat = gw1Var.e;
        if (chat != null && !se2.V(chat)) {
            qh7 messagesController = gw1Var.getMessagesController();
            long j2 = gw1Var.e.id;
            if (j2 == j) {
                messagesController.getClass();
                return true;
            }
            qm6 qm6Var = (qm6) messagesController.s1.f(j2);
            if (qm6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
                for (int i = 0; i < N0.participants.participants.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                    if (chatParticipant.user_id == j) {
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            return true;
                        }
                    }
                }
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) qm6Var.f(j);
            if ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant instanceof TLRPC.TL_channelParticipantCreator)) {
            }
        }
        return false;
    }

    @Override // kd2
    public final boolean L() {
        gw1 gw1Var = this.a;
        return ijc.B(gw1Var.f) || ijc.D(gw1Var.f);
    }

    @Override // kd2
    public final void L1(qd2 qd2Var, ga8 ga8Var) {
        TLRPC.Message message;
        if (qd2Var == null) {
            ga8Var.run();
            return;
        }
        k97 messageObject = qd2Var.getMessageObject();
        if (messageObject == null || ((messageObject.o4() && !messageObject.Z2()) || (message = messageObject.k) == null || message.rich_message == null)) {
            ga8Var.run();
        } else {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
        }
    }

    @Override // kd2
    public final int M() {
        return this.a.g4;
    }

    @Override // kd2
    public final void M0(qd2 qd2Var, float f, float f2) {
        this.a.Y5(qd2Var, true, false, f, f2, false, false, false);
    }

    @Override // kd2
    public final void M1(qd2 qd2Var) {
        k97 messageObject = qd2Var.getMessageObject();
        if (messageObject == null || messageObject.D != 27) {
            return;
        }
        messageObject.Z5();
        messageObject.M1 = true;
        qd2Var.I1();
        qd2Var.requestLayout();
        this.a.D0.M(messageObject, false, false);
    }

    @Override // kd2
    public final void N(qd2 qd2Var) {
        k97 primaryMessageObject = qd2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.bd(primaryMessageObject, false);
    }

    @Override // kd2
    public final String N0(qd2 qd2Var) {
        gw1 gw1Var;
        int i;
        if (qd2Var.getMessageObject() == null || (i = (gw1Var = this.a).uc) == 0 || i != qd2Var.getMessageObject().f1() || gw1Var.vc != 3) {
            return null;
        }
        return gw1Var.xc;
    }

    @Override // kd2
    public final int O(qd2 qd2Var) {
        rn8 rn8Var;
        gw1 gw1Var = this.a;
        if (!gw1Var.Bd.f || (rn8Var = gw1Var.Kd) == null || rn8Var.n != qd2Var || rn8Var.a.getWidth() <= 0) {
            return 0;
        }
        return gw1Var.Kd.a.getHeight();
    }

    @Override // kd2
    public final void O0(qd2 qd2Var) {
        float M;
        if (qd2Var.getMessageObject().z3()) {
            S0();
            return;
        }
        gw1 gw1Var = this.a;
        if (gw1Var.A3 || gw1Var.A0 == null || gw1Var.getParentActivity() == null || gw1Var.fragmentView == null) {
            return;
        }
        if (gw1Var.J2 == null) {
            int indexOfChild = gw1Var.m1.indexOfChild(gw1Var.U);
            if (indexOfChild == -1) {
                return;
            }
            uk5 x4 = gw1Var.x4(250.0f, 3, indexOfChild + 1, false);
            gw1Var.J2 = x4;
            x4.u(fg6.M0(2131749076, null));
        }
        k97 messageObject = qd2Var.getMessageObject();
        if (messageObject != null) {
            TLRPC.User currentUser = qd2Var.getCurrentUser();
            if (currentUser == null || currentUser.id != 0) {
                float M2 = ul.M(22.0f);
                M = (messageObject.P3() || !qd2Var.y9 || qd2Var.j9 == null) ? M2 : ul.M(20.0f) + M2;
            } else {
                M = (qd2Var.getMeasuredHeight() - Math.max(0, qd2Var.getBottom() - ((View) qd2Var.getParent()).getMeasuredHeight())) - ul.M(50.0f);
            }
            if (gw1Var.w7(qd2Var, M) > ul.M(80.0f)) {
                gw1Var.J2.x(gw1Var.v7(qd2Var, qd2Var.getForwardNameCenterX()), gw1Var.w7(qd2Var, M) - ul.M(4.0f), true);
            }
        }
    }

    @Override // kd2
    public final void P(qd2 qd2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        gw1 gw1Var = this.a;
        if (gw1Var.getParentActivity() != null) {
            if (gw1Var.wa == null) {
                l89 l89Var = new l89(gw1Var.getParentActivity());
                gw1Var.wa = l89Var;
                gw1Var.m1.addView(l89Var, n0f.e(-1, -1, 48));
            }
            l89 l89Var2 = gw1Var.wa;
            HashMap hashMap = l89Var2.a;
            ArrayList arrayList = l89Var2.c;
            arrayList.clear();
            int i = l89Var2.d;
            uic h = uic.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.W) {
                ArrayList arrayList2 = yw6.d0(i).j1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && qh7.s1(i).X1(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = qh7.s1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !ai3.B(j3)) {
                        if (ai3.D(dialog.id)) {
                            TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(dialog.id));
                            if (X1 != null && !ijc.v(X1) && !ijc.z(X1) && !ijc.C(X1.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-dialog.id));
                            if (M0 != null && !M0.forum && !se2.r0(M0) && ((!M0.gigagroup || se2.N(M0)) && (!se2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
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
            String b = l89.b(qd2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && ai3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                k89 k89Var = new k89(l89Var2, qd2Var, arrayList5, new zy8(l89Var2, b, (byte) 20));
                k89Var.setBounds(0, 0, l89Var2.getMeasuredWidth(), l89Var2.getMeasuredHeight());
                k89Var.setCallback(l89Var2);
                if (hashMap.containsKey(b)) {
                    return;
                }
                hashMap.put(b, k89Var);
            }
        }
    }

    @Override // kd2
    public final boolean Q1(k97 k97Var) {
        return !this.a.s.containsKey(k97Var);
    }

    @Override // kd2
    public final pw1 R() {
        return this.a.Oc;
    }

    @Override // kd2
    public final boolean R0(qd2 qd2Var, TL_iv.PageBlock pageBlock) {
        k97 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (qd2Var != null && pageBlock != null) {
            gw1 gw1Var = this.a;
            if (gw1Var.getParentActivity() != null && (messageObject = qd2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.y2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.y2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    cr9 cr9Var = (cr9) arrayList2.get(i);
                    if (cr9Var instanceof pr9) {
                        arrayList.add(((pr9) cr9Var).t0);
                    } else if (cr9Var instanceof bs9) {
                        arrayList.add(((bs9) cr9Var).t0);
                    } else if (cr9Var instanceof hr9) {
                        ArrayList arrayList3 = ((hr9) cr9Var).a0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((wq9) obj).b);
                        }
                    } else if (cr9Var instanceof tr9) {
                        ArrayList arrayList4 = ((tr9) cr9Var).a0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((wq9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.T1(null, gw1Var, null);
                    return r0.m1(null, null, null, null, null, null, null, indexOf, new xu1(gw1Var, arrayList), null, 0L, 0L, 0L, true, new wu1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override // kd2
    public final void S(k97 k97Var) {
        this.a.s.put(k97Var, Boolean.TRUE);
    }

    @Override // kd2
    public final void S0() {
        gw1 gw1Var = this.a;
        gw1Var.i6();
        UndoView undoView = gw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, gw1Var.l6, null);
    }

    @Override // kd2
    public final void S1(qd2 qd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        a aVar;
        k97 messageObject;
        if (chat == null) {
            return;
        }
        gw1 gw1Var = this.a;
        aVar = ((e) gw1Var).actionBar;
        if (aVar.C() || gw1Var.b8()) {
            gw1Var.Ra(qd2Var, f, f2, true);
            return;
        }
        if (z || !chat.signature_profiles || (messageObject = qd2Var.getMessageObject()) == null || k97.B0(messageObject.k) == 1271266957) {
            i(qd2Var, chat, i, z);
        } else {
            gw1Var.Ea(ai3.n(messageObject.k.from_id));
        }
    }

    @Override // kd2
    public final void T(qd2 qd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        kr1 kr1Var;
        int i;
        ej7 ej7Var;
        k97 messageObject = qd2Var.getMessageObject();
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
                        TLRPC.TL_message O5 = gw1.O5(message);
                        if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                            O5.attachPath = tL_messageExtendedMedia.attachPath;
                        } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                            O5.attachPath = message.attachPath;
                        }
                        O5.media = tL_messageExtendedMedia.media;
                        O5.noforwards = true;
                        arrayList.add(new k97(messageObject.K1, O5, false, true));
                    }
                }
                if (i2 <= -1 || arrayList.isEmpty()) {
                    return;
                }
                PhotoViewer r0 = PhotoViewer.r0();
                gw1 gw1Var = this.a;
                r0.T1(null, gw1Var, gw1Var.Da);
                PhotoViewer.r0().n1(arrayList, i2, this.a.a(), 0L, 0L, this.a.gb);
                return;
            }
            return;
        }
        gw1 gw1Var2 = this.a;
        p11 p11Var = gw1Var2.yc;
        if (p11Var != null) {
            p11Var.a(true);
            gw1Var2.yc = null;
        }
        if (qd2Var.getMessageObject() == null) {
            gw1Var2.yc = null;
            kr1Var = null;
        } else {
            kr1Var = new kr1(gw1Var2, qd2Var.getMessageObject().f1(), qd2Var, b);
            gw1Var2.yc = kr1Var;
        }
        i = ((e) this.a).currentAccount;
        x4b v = x4b.v(i, false);
        Objects.requireNonNull(kr1Var);
        hp1 hp1Var = new hp1(kr1Var, (byte) 10);
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        nvb F = x4b.F();
        if (messageObject == null || context == null) {
            ej7Var = null;
        } else {
            long B0 = k97.B0(messageObject.k);
            int f1 = messageObject.f1();
            TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
            tL_inputInvoiceMessage.peer = qh7.s1(v.a).j1(B0);
            tL_inputInvoiceMessage.msg_id = f1;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = ay0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
            ej7Var = new ej7(v, ConnectionsManager.getInstance(v.a).sendRequest(tL_payments_getPaymentForm, new ev0((Object) v, (Object) messageObject, (Object) tL_inputInvoiceMessage, (Object) hp1Var, (byte) 23)), (byte) 23);
        }
        if (ej7Var != null) {
            kr1Var.b = ej7Var;
            kr1Var.d();
        }
    }

    @Override // kd2
    public final void T1(qd2 qd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        gw1 gw1Var = this.a;
        gw1Var.getSendMessagesHelper().m0(true, qd2Var.getMessageObject(), keyboardInlineButton, null, null, gw1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // kd2
    public final boolean U1(qd2 qd2Var, final TLRPC.User user) {
        char c;
        int i;
        bd0 b;
        int i2;
        xs1 xs1Var;
        ws1 ws1Var;
        final byte b2 = 0;
        if (!h()) {
            return false;
        }
        gw1 gw1Var = this.a;
        final byte b3 = 1;
        ?? r2 = (gw1Var.e == null || ((xs1Var = gw1Var.d1) != null && xs1Var.getVisibility() == 0) || ((ws1Var = gw1Var.T) != null && ws1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat = gw1Var.e;
        ?? r4 = (chat == null || !(gw1Var.s4 == 0 || gw1Var.x4) || (se2.T(chat) && !gw1Var.e.megagroup)) ? 0 : 1;
        hd0[] hd0VarArr = new hd0[r2 + 2 + r4];
        hd0VarArr[0] = hd0.d;
        hd0VarArr[1] = hd0.h;
        final byte b4 = 2;
        if (r2 != 0) {
            hd0VarArr[2] = hd0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            hd0VarArr[c] = hd0.r;
        }
        TLRPC.UserFull Y1 = gw1Var.getMessagesController().Y1(user.id);
        if (Y1 != null) {
            b = bd0.c(user, Y1, hd0VarArr);
            if (!dl4.i(b)) {
                i2 = ((e) gw1Var).classGuid;
                b = bd0.b(user, i2, hd0VarArr);
            }
        } else {
            i = ((e) gw1Var).classGuid;
            b = bd0.b(user, i, hd0VarArr);
        }
        if (dl4.i(b)) {
            dl4.t().J((ViewGroup) gw1Var.fragmentView, gw1Var.Da, b, new we((Object) this, (Object) qd2Var, (Object) user, (byte) 15));
            return true;
        }
        sy5 K = sy5.K(gw1Var, qd2Var);
        K.b(R.drawable.msg_openprofile, fg6.M0(2131747461, null), new Runnable(this) { // from class: ev1
            public final /* synthetic */ qv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b2;
                TLRPC.User user2 = user;
                qv1 qv1Var = this.b;
                switch (b5) {
                    case 0:
                        qv1Var.n(user2, false);
                        break;
                    case 1:
                        qv1Var.c(user2);
                        break;
                    default:
                        qv1Var.a.Ca(user2);
                        break;
                }
            }
        }, false);
        K.b(R.drawable.msg_discussion, fg6.M0(2131745274, null), new to1(this, qd2Var, user, (byte) 7), false);
        K.l(R.drawable.msg_mention, fg6.M0(2131748353, null), new Runnable(this) { // from class: ev1
            public final /* synthetic */ qv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b3;
                TLRPC.User user2 = user;
                qv1 qv1Var = this.b;
                switch (b5) {
                    case 0:
                        qv1Var.n(user2, false);
                        break;
                    case 1:
                        qv1Var.c(user2);
                        break;
                    default:
                        qv1Var.a.Ca(user2);
                        break;
                }
            }
        }, r2);
        K.l(R.drawable.msg_search, fg6.M0(2131753743, null), new Runnable(this) { // from class: ev1
            public final /* synthetic */ qv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TLRPC.User user2 = user;
                qv1 qv1Var = this.b;
                switch (b5) {
                    case 0:
                        qv1Var.n(user2, false);
                        break;
                    case 1:
                        qv1Var.c(user2);
                        break;
                    default:
                        qv1Var.a.Ca(user2);
                        break;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -ul.M(48.0f));
        K.c0();
        return true;
    }

    @Override // kd2
    public final void V(qd2 qd2Var, TLRPC.User user, float f, float f2) {
        a aVar;
        gw1 gw1Var = this.a;
        aVar = ((e) gw1Var).actionBar;
        boolean z = true;
        if (aVar.C() || gw1Var.b8()) {
            gw1Var.Ra(qd2Var, f, f2, true);
            return;
        }
        if (qd2Var != null && qd2Var.getMessageObject() != null && qd2Var.getMessageObject().r4()) {
            t1(qd2Var, 10);
            return;
        }
        if (!se2.c0(gw1Var.e) && !gw1Var.j8()) {
            z = false;
        }
        n(user, z);
    }

    @Override // kd2
    public final boolean V1(qd2 qd2Var) {
        k97 messageObject = qd2Var == null ? null : qd2Var.getMessageObject();
        if (messageObject == null || messageObject.k == null) {
            return false;
        }
        gw1 gw1Var = this.a;
        return (gw1Var.g4 == 1 || gw1Var.Z7() || messageObject.k.noforwards || messageObject.D == 29) ? false : true;
    }

    @Override // kd2
    public final void W0(qd2 qd2Var) {
        gw1 gw1Var = this.a;
        if (!gw1Var.getMessagesController().h5()) {
            wd wdVar = new wd(3, null, gw1Var.getParentActivity());
            wdVar.t(200L);
            gw1Var.getMessagesController().R0(new yt(this, wdVar, qd2Var, (byte) 10));
        } else {
            if (qd2Var.getMessageObject() != null) {
                qd2Var.getMessageObject().t2 = Boolean.FALSE;
            }
            qd2Var.I3();
        }
    }

    @Override // kd2
    public final void X(int i) {
        int i2;
        SpannableStringBuilder U2;
        int i3;
        byte b = 3;
        byte b2 = 2;
        byte b3 = 1;
        gw1 gw1Var = this.a;
        try {
            if (i == 0) {
                gw1Var.t5();
                rt1 rt1Var = gw1Var.O3;
                if (rt1Var != null) {
                    rt1Var.l(0L, 84, null, new zu1(this, b3));
                    gw1Var.O3.performHapticFeedback(3, 2);
                    return;
                }
                return;
            }
            if (i == 1) {
                String x = fg6.x(gw1Var.getMessagesController().K3, true);
                if (gw1Var.getMessagesController().K3 > 0) {
                    i3 = ((e) gw1Var).currentAccount;
                    U2 = ul.U2(fg6.G(mac.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) gw1Var).currentAccount;
                    U2 = ul.U2(fg6.G(mac.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                h41.b0(gw1Var).G(R.raw.transcribe, 6, U2).k(true);
                gw1Var.fragmentView.performHapticFeedback(3, 2);
                return;
            }
            if (i == 2 || i == 3) {
                String x2 = fg6.x(gw1Var.getMessagesController().K3, true);
                h41 b0 = h41.b0(gw1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) ul.U2(fg6.G(gw1Var.getMessagesController().J3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ").append(i == 2 ? ul.P2(fg6.M0(2131743565, null), -1, 0, new zu1(this, b2), null) : gw1Var.getMessagesController().K3 <= 0 ? "" : ul.P2(fg6.a0(null, null, 2131743564, x2), -1, 0, new zu1(this, b), null));
                b0.getClass();
                g31 g31Var = new g31(b0.X(), b0.c);
                g31Var.g(R.raw.transcribe, 36, 36, new String[0]);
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
                g31Var.b.setText(append);
                g31Var.b.setSingleLine(false);
                g31Var.b.setMaxLines(6);
                b0.b(g31Var, 7000).k(true);
                by0.E.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override // kd2
    public final void X0(qd2 qd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.o6(qd2Var, reactionCount, z, f, f2);
    }

    @Override // kd2
    public final boolean Y() {
        return this.a.g4 == 0;
    }

    @Override // kd2
    public final CharacterStyle Z(qd2 qd2Var) {
        gw1 gw1Var;
        int i;
        if (qd2Var.getMessageObject() == null || (i = (gw1Var = this.a).uc) == 0 || i != qd2Var.getMessageObject().f1() || gw1Var.vc != 1) {
            return null;
        }
        return gw1Var.wc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kd2
    public final void Z1(qd2 qd2Var, float f, float f2) {
        k97 messageObject = qd2Var.getMessageObject();
        int i = messageObject.D;
        gw1 gw1Var = this.a;
        if (i != 16) {
            gw1Var.Y5(qd2Var, true, false, f, f2, messageObject.J3(), false, false);
            return;
        }
        TLRPC.MessageAction messageAction = messageObject.k.action;
        int i2 = 0;
        if (!(messageAction instanceof TLRPC.TL_messageActionConferenceCall)) {
            TLRPC.User user = gw1Var.f;
            if (user != null) {
                boolean J4 = messageObject.J4();
                TLRPC.UserFull userFull = gw1Var.t8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                xsc.m(user, J4, i2, gw1Var.getParentActivity(), gw1Var.getMessagesController().Y1(gw1Var.f.id), gw1Var.getAccountInstance());
                return;
            }
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(Long.valueOf(gw1Var.a()));
        ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
        int size = arrayList.size();
        while (i2 < size) {
            TLRPC.Peer peer = arrayList.get(i2);
            i2++;
            hashSet.add(Long.valueOf(ai3.n(peer)));
        }
        TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
        tL_inputGroupCallInviteMessage.msg_id = messageObject.f1();
        wd wdVar = new wd(3, null, gw1Var.getParentActivity());
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallInviteMessage;
        getgroupcall.limit = gw1Var.getMessagesController().n4.H3.f();
        wdVar.setOnCancelListener(new ku0(this, gw1Var.getConnectionsManager().sendRequest(getgroupcall, new lo0((Object) this, (Object) wdVar, (Object) hashSet, (Object) tL_inputGroupCallInviteMessage, (Object) messageObject, (byte) 5)), (byte) 2));
        wdVar.t(600L);
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        gw1 gw1Var = this.a;
        ts1 ts1Var = gw1Var.a0;
        if (ts1Var != null) {
            CharSequence fieldText = ts1Var.getFieldText();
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
            String K = se2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                gw1Var.a0.setFieldText(spannableStringBuilder);
                ul.f3(new zu1(this, (byte) 6), 200L);
            }
        }
    }

    @Override // kd2
    public final void a1(qd2 qd2Var) {
        int i;
        pg2 pg2Var;
        f97 f97Var;
        int i2;
        gw1 gw1Var = this.a;
        l89 l89Var = gw1Var.wa;
        if (l89Var != null) {
            HashMap hashMap = l89Var.a;
            k89 k89Var = (k89) hashMap.get(l89.b(qd2Var));
            z31 z31Var = null;
            k97 k97Var = k89Var != null ? k89Var.F : null;
            k89 k89Var2 = (k89) gw1Var.wa.a.get(l89.b(qd2Var));
            long j = (k89Var2 == null || (i2 = k89Var2.S) == -1) ? 0L : k89Var2.x[i2].d;
            if (k97Var != null && j != 0) {
                Activity parentActivity = gw1Var.getParentActivity();
                i = ((e) gw1Var).currentAccount;
                if (!xj.h(parentActivity, i, j, false)) {
                    ArrayList arrayList = (k97Var.d1() == 0 || (f97Var = (f97) gw1Var.P6.f(k97Var.d1())) == null) ? null : f97Var.d;
                    if (arrayList == null) {
                        arrayList = xg4.t(k97Var);
                    }
                    boolean z = j == uic.h(uic.t0).n;
                    long j2 = j;
                    pg2 pg2Var2 = new pg2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        pg2Var2.run();
                        pg2Var = null;
                    } else {
                        pg2Var = pg2Var2;
                    }
                    z31Var = h41.v(gw1Var.getParentActivity(), gw1Var, null, 1, j2, 1, gw1Var.getThemedColor(svb.uj), gw1Var.getThemedColor(svb.wj), 5000, false, pg2Var);
                    z31Var.k = true;
                    z31Var.k(z31Var.e instanceof k31);
                }
            }
            k89 k89Var3 = (k89) hashMap.get(l89.b(qd2Var));
            if (k89Var3 != null) {
                if (z31Var == null) {
                    k89Var3.S = -1;
                    k89Var3.d();
                    return;
                }
                d31 d31Var = z31Var.e;
                if (!(d31Var instanceof g31)) {
                    k89Var3.d();
                    return;
                }
                g31 g31Var = (g31) d31Var;
                k89Var3.X = g31Var;
                g31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = k89Var3.X.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new z(k89Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override // kd2
    public final boolean b() {
        a aVar;
        a aVar2;
        boolean z;
        gw1 gw1Var = this.a;
        aVar = ((e) gw1Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) gw1Var).actionBar;
        if (aVar2.C() || gw1Var.b8()) {
            return false;
        }
        z = ((e) gw1Var).inPreviewMode;
        return !z;
    }

    @Override // kd2
    public final boolean b0() {
        boolean z;
        gw1 gw1Var = this.a;
        if (gw1Var.b8()) {
            return false;
        }
        z = ((e) gw1Var).inPreviewMode;
        return !z;
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        gw1 gw1Var = this.a;
        ts1 ts1Var = gw1Var.a0;
        if (ts1Var != null) {
            CharSequence fieldText = ts1Var.getFieldText();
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
            String p = ijc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(xg4.o(ijc.k(user, false), " "));
                spannableString.setSpan(new fgc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            gw1Var.a0.setFieldText(spannableStringBuilder);
            ul.f3(new zu1(this, (byte) 7), 200L);
        }
    }

    @Override // kd2
    public final void c0(k97 k97Var) {
        if (k97.L4(k97Var.k)) {
            this.a.Eb(k97Var, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x010b, code lost:
    
        if (r1.noforwards == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0117, code lost:
    
        if (se2.t0(r1) != false) goto L82;
     */
    @Override // kd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c1(qd2 qd2Var) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        int i;
        TLRPC.MessageFwdHeader messageFwdHeader;
        int i2;
        TLRPC.Message message2;
        int i3;
        TLRPC.Peer peer;
        f97 f97Var;
        int i4;
        gw1 gw1Var = this.a;
        if (gw1Var.getParentActivity() == null) {
            return;
        }
        d9c d9cVar = gw1Var.g2;
        boolean z = true;
        if (d9cVar != null && gw1Var.s4 == 0 && (qd2Var.n6 || qd2Var.o6)) {
            d9cVar.k(qd2Var.getMessageObject().Z1(), true);
            return;
        }
        if (gw1Var.getMessagesController().x2()) {
            i4 = ((e) gw1Var).currentAccount;
            i5.b(i4);
            return;
        }
        ts1 ts1Var = gw1Var.a0;
        if (ts1Var != null) {
            ts1Var.V();
        }
        k97 messageObject = qd2Var.getMessageObject();
        int i5 = gw1Var.g4;
        if (i5 == 2) {
            gw1Var.p9.o(messageObject.f1());
            gw1Var.finishFragment();
            return;
        }
        if (i5 == 3 || ((i5 == 7 && gw1Var.d4 == 2) || !((!ijc.B(gw1Var.f) && !ijc.D(gw1Var.f)) || (messageFwdHeader = messageObject.k.fwd_from) == null || messageFwdHeader.saved_from_peer == null))) {
            if (ijc.B(gw1Var.f) && (messageReplyHeader = (message = messageObject.k).reply_to) != null && (i = messageReplyHeader.reply_to_top_id) != 0) {
                gw1Var.pa(messageReplyHeader.reply_to_peer_id.channel_id, null, i, 0L, -1, message.fwd_from.saved_from_msg_id, messageObject);
                return;
            } else if (gw1Var.g4 == 7 && gw1Var.d4 == 2) {
                gw1Var.ua(messageObject);
                return;
            } else {
                gw1Var.va(messageObject);
                return;
            }
        }
        ArrayList arrayList = (messageObject.d1() == 0 || (f97Var = (f97) gw1Var.P6.f(messageObject.d1())) == null) ? null : f97Var.d;
        if (arrayList == null) {
            arrayList = xg4.t(messageObject);
        }
        if (gw1Var.getMessagesController().l5()) {
            int i6 = messageObject.K1;
            if (!messageObject.r4() && (((message2 = messageObject.k) == null || !message2.noforwards) && (i3 = messageObject.D) != 17 && i3 != 12)) {
                long B0 = k97.B0(message2);
                TLRPC.Chat M0 = qh7.s1(i6).M0(Long.valueOf(-B0));
                if (M0 == null || !M0.noforwards) {
                    if (B0 >= 0 || !se2.V(M0)) {
                        TLRPC.MessageFwdHeader messageFwdHeader2 = messageObject.k.fwd_from;
                        if (messageFwdHeader2 != null && (peer = messageFwdHeader2.from_id) != null && (messageFwdHeader2.flags & 4) != 0) {
                            long n = ai3.n(peer);
                            TLRPC.Chat M02 = qh7.s1(i6).M0(Long.valueOf(-n));
                            if (n < 0) {
                                if (M02 != null) {
                                }
                                if (se2.V(M02)) {
                                }
                            }
                        }
                    }
                    boolean z2 = z;
                    gw1Var.showDialog(new kv1(this, gw1Var.getParentActivity(), gw1Var, arrayList, se2.T(gw1Var.e), z2, gw1Var.Da, z2, messageObject));
                    Activity parentActivity = gw1Var.getParentActivity();
                    i2 = ((e) gw1Var).classGuid;
                    ul.i3(parentActivity, i2);
                    gw1Var.fragmentView.requestLayout();
                }
            }
        }
        z = false;
        boolean z22 = z;
        gw1Var.showDialog(new kv1(this, gw1Var.getParentActivity(), gw1Var, arrayList, se2.T(gw1Var.e), z22, gw1Var.Da, z22, messageObject));
        Activity parentActivity2 = gw1Var.getParentActivity();
        i2 = ((e) gw1Var).classGuid;
        ul.i3(parentActivity2, i2);
        gw1Var.fragmentView.requestLayout();
    }

    @Override // kd2
    public final void c2() {
        this.a.P7();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(qd2 qd2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        nvb nvbVar;
        TLRPC.User currentUser = qd2Var.getCurrentUser();
        gw1 gw1Var = this.a;
        gw1Var.getUserConfig().f();
        if (!ul.E1(gw1Var.getParentActivity()) || (chat = gw1Var.e) == null || currentUser == null || se2.V(chat)) {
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
                z = channelParticipant.promoted_by == gw1Var.getUserConfig().e();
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
                    z2 = channelParticipant2.promoted_by == gw1Var.getUserConfig().e();
                } else {
                    z2 = false;
                    z4 = false;
                }
                str2 = channelParticipant2.rank;
                z3 = z2;
                boolean z5 = z4;
                boolean z6 = b;
                Activity parentActivity = gw1Var.getParentActivity();
                i = ((e) gw1Var).currentAccount;
                long j = -gw1Var.e.id;
                nvbVar = ((e) gw1Var).resourceProvider;
                jrb.b(parentActivity, i, j, currentUser, str2, z5, z6, z3, nvbVar);
            }
            if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                if (se2.T(gw1Var.e)) {
                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                    gw1Var.getMessagesController();
                    tL_channels_getParticipant.channel = qh7.i1(gw1Var.e);
                    tL_channels_getParticipant.participant = gw1Var.getMessagesController().j1(currentUser.id);
                    gw1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new sc(b), new lg2((Object) this, (Object) qd2Var, (byte) 7));
                    return;
                }
                return;
            }
            if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                z = false;
                b = 1;
            } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                z = ((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == gw1Var.getUserConfig().e();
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
        Activity parentActivity2 = gw1Var.getParentActivity();
        i = ((e) gw1Var).currentAccount;
        long j2 = -gw1Var.e.id;
        nvbVar = ((e) gw1Var).resourceProvider;
        jrb.b(parentActivity2, i, j2, currentUser, str2, z52, z62, z3, nvbVar);
    }

    @Override // kd2
    public final void d2(qd2 qd2Var) {
        gw1 gw1Var = this.a;
        gw1Var.Wa.k(qd2Var, gw1Var, true);
        gw1Var.A0.N0(false);
    }

    public final void e(qd2 qd2Var, boolean z, boolean z2, boolean z3) {
        k97 primaryMessageObject;
        int i;
        int i2;
        fs1 fs1Var;
        if (qd2Var == null || (primaryMessageObject = qd2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        gw1 gw1Var = this.a;
        cs1 cs1Var = gw1Var.A0;
        if (cs1Var != null && (fs1Var = gw1Var.C0) != null && fs1Var.y < 0) {
            for (int childCount = cs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = gw1Var.A0.getChildAt(childCount);
                gw1Var.A0.getClass();
                i = RecyclerView.S(childAt);
                if (i >= 0) {
                    if (!(childAt instanceof qd2)) {
                        if (childAt instanceof km1) {
                            i2 = gw1Var.h7(childAt);
                            break;
                        }
                    } else {
                        if (((qd2) childAt).getCurrentMessagesGroup() == null) {
                            i2 = gw1Var.h7(childAt);
                            break;
                        }
                    }
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && qd2Var.getCurrentMessagesGroup() == null) {
            fs1 fs1Var2 = gw1Var.C0;
            if (z3) {
                gw1Var.A0.getClass();
                fs1Var2.h1(RecyclerView.S(qd2Var), qd2Var.getTop() - ((int) gw1Var.R9), false);
            } else {
                fs1Var2.g1(i, i2);
            }
        }
        gw1Var.c1 = z2;
        gw1Var.bd(primaryMessageObject, false);
        gw1Var.c1 = false;
    }

    @Override // kd2
    public final void e1(qd2 qd2Var, ArrayList arrayList, int i, int i2, int i3) {
        k97 messageObject = qd2Var.getMessageObject();
        if (messageObject != null) {
            int a = jp8.a(messageObject);
            boolean a2 = v1e.a(a, 7);
            gw1 gw1Var = this.a;
            if (a2) {
                h41.b0(gw1Var).Q(R.raw.e_hand_2, 36, jp8.b(a, messageObject)).j();
                return;
            }
            if (i < 0 && !arrayList.isEmpty()) {
                gw1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                qd2Var.b0(true);
                return;
            }
            if (gw1Var.getParentActivity() != null) {
                if (gw1Var.C2 == null) {
                    int indexOfChild = gw1Var.m1.indexOfChild(gw1Var.U);
                    if (indexOfChild == -1) {
                        return;
                    }
                    uk5 x4 = gw1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    gw1Var.C2 = x4;
                    x4.v0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<pd2> pollButtons = qd2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        pd2 pd2Var = pollButtons.get(i4);
                        float y = ((qd2Var.getY() + pd2Var.b) - ul.M(4.0f)) - gw1Var.R9;
                        gw1Var.F2 = ul.M(13.3f) + pd2Var.a;
                        int A = f10.A(6.0f, pd2Var.b, i3);
                        gw1Var.G2 = A;
                        if (y > 0.0f) {
                            i2 = gw1Var.F2;
                            i3 = A;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        gw1Var.A0.A0(0, (int) f, null);
                        gw1Var.E2 = qd2Var;
                        return;
                    }
                }
                gw1Var.rc(qd2Var, i, i2, i3);
            }
        }
    }

    @Override // kd2
    public final boolean f() {
        return false;
    }

    @Override // kd2
    public final void f0(String str) {
        gw1 gw1Var = this.a;
        xs1 xs1Var = gw1Var.d1;
        if (xs1Var == null || xs1Var.getVisibility() != 0) {
            ws1 ws1Var = gw1Var.T;
            if ((ws1Var == null || ws1Var.getVisibility() != 0) && gw1Var.a0 != null && str != null && str.length() > 0) {
                gw1Var.a0.setFieldText("@" + str + " ");
                gw1Var.a0.n1();
            }
        }
    }

    @Override // kd2
    public final void g() {
        org.telegram.messenger.a.t();
        boolean z = j21.a;
        org.telegram.messenger.a.q();
        q11.u(this.a.getParentActivity(), j21.g);
    }

    @Override // kd2
    public final void g0(qd2 qd2Var, int i) {
        boolean z = qd2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        gw1 gw1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) qd2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (gw1Var.l6 != j) {
                gw1Var.presentFragment(gw1.ga(j));
            } else {
                gw1Var.p1.e(false, false);
            }
        }
        if (qd2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            gw1Var.presentFragment(ProfileActivity.a3(((TLRPC.TL_messageMediaGiveawayResults) qd2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override // kd2
    public final void g2(qd2 qd2Var, boolean z, boolean z2) {
        e(qd2Var, z, true, z2);
    }

    public final boolean h() {
        gw1 gw1Var = this.a;
        if (ijc.D(gw1Var.f)) {
            return true;
        }
        TLRPC.Chat chat = gw1Var.e;
        if (chat != null) {
            return !se2.T(chat) || gw1Var.e.megagroup;
        }
        return false;
    }

    @Override // kd2
    public final boolean h2(int i) {
        boolean z;
        fp5 fp5Var;
        fp5 fp5Var2;
        if (i != 16 && i != R.id.acc_action_small_button && i != R.id.acc_action_msg_options) {
            return false;
        }
        gw1 gw1Var = this.a;
        z = ((e) gw1Var).inPreviewMode;
        if (!z || !gw1Var.ia) {
            return !b();
        }
        fp5Var = ((e) gw1Var).parentLayout;
        if (fp5Var != null) {
            fp5Var2 = ((e) gw1Var).parentLayout;
            ((ActionBarLayout) fp5Var2).p();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(qd2 qd2Var, TLRPC.Chat chat, int i, boolean z) {
        int i2;
        kr1 kr1Var;
        kr1 kr1Var2;
        nd4 nd4Var;
        gw1 gw1Var = this.a;
        TLRPC.Chat chat2 = gw1Var.e;
        if (chat2 != null) {
            long j = chat.id;
            long j2 = chat2.id;
            if (j == j2) {
                xr1 xr1Var = gw1Var.p1;
                if (xr1Var != null && i == 0) {
                    xr1Var.e(false, false);
                    return;
                } else {
                    if (qd2Var.getMessageObject() != null) {
                        gw1Var.k(i, qd2Var.getMessageObject().f1(), true, 0, false, 0);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            if (j == j2 && !gw1Var.j8()) {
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
        y02 y02Var = gw1Var.c4;
        if (y02Var != null) {
            k97 messageObject = qd2Var.getMessageObject();
            TLRPC.MessageFwdHeader messageFwdHeader = (messageObject == null || messageObject.f1() <= 0) ? null : messageObject.k.fwd_from;
            if (messageFwdHeader != null) {
                TLRPC.Peer peer = messageFwdHeader.from_id;
                if ((peer instanceof TLRPC.TL_peerChannel) && peer.channel_id == chat.id) {
                    int currentAccount = y02Var.r.getCurrentAccount();
                    String str = y02Var.y;
                    long B0 = k97.B0(messageObject.k);
                    int f1 = messageObject.f1();
                    long j3 = chat.id;
                    int i3 = messageFwdHeader.channel_post;
                    int g = kd4.g(currentAccount);
                    long nextLong = Utilities.b.nextLong();
                    if (str.equals("saved")) {
                        nd4Var = null;
                    } else {
                        nd4Var = new nd4(-j3, 0L, i3, "open_channel", null, str, null, g, nextLong);
                        nd4Var.k = B0;
                        nd4Var.l = f1;
                    }
                    if (nd4Var != null) {
                        fj2 fj2Var = kd4.g;
                        ne neVar = new ne(currentAccount, (Object) nd4Var, (byte) 24);
                        fj2Var.b = bundle;
                        fj2Var.c = neVar;
                    }
                }
            }
        }
        if (z) {
            p11 p11Var = gw1Var.yc;
            if (p11Var != null) {
                p11Var.a(true);
                gw1Var.yc = null;
            }
            if (qd2Var != null && qd2Var.getMessageObject() != null) {
                kr1Var2 = new kr1(gw1Var, qd2Var.getMessageObject().f1(), qd2Var, (byte) 0);
                gw1Var.yc = kr1Var2;
                if (gw1Var.getMessagesController().C(bundle, gw1Var, qd2Var.getMessageObject(), kr1Var2)) {
                    return;
                }
                gw1 gw1Var2 = new gw1(bundle);
                if (kr1Var2 == null || i2 == 0) {
                    gw1Var.presentFragment(gw1Var2);
                    return;
                }
                kr1 kr1Var3 = kr1Var2;
                ul.f3(new hc7((Object) this, (Object) kr1Var3, (Object) chat, i2, (Object) gw1Var2, (byte) 9), 5000L);
                kr1Var3.d();
                return;
            }
            kr1Var = null;
            gw1Var.yc = null;
        } else {
            kr1Var = null;
        }
        kr1Var2 = kr1Var;
        if (gw1Var.getMessagesController().C(bundle, gw1Var, qd2Var.getMessageObject(), kr1Var2)) {
        }
    }

    @Override // kd2
    public final void i0(qd2 qd2Var) {
        k97 messageObject = qd2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader == null || TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            return;
        }
        String N0 = fg6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
        if (TextUtils.isEmpty(N0)) {
            N0 = fg6.M0(2131746269, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
        k97.d(spannableStringBuilder, false);
        f97 currentMessagesGroup = qd2Var.getCurrentMessagesGroup();
        gw1 gw1Var = this.a;
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.e;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if ((((c97) arrayList.get(i)).l & 1) != 0) {
                    k97 k97Var = (k97) currentMessagesGroup.d.get(i);
                    if (k97Var != messageObject) {
                        int childCount = gw1Var.A0.getChildCount();
                        for (int i2 = 0; i2 < childCount; i2++) {
                            View childAt = gw1Var.A0.getChildAt(i2);
                            if (childAt instanceof qd2) {
                                qd2 qd2Var2 = (qd2) childAt;
                                if (k97Var.T(qd2Var2.getMessageObject())) {
                                    qd2Var = qd2Var2;
                                }
                            }
                        }
                        messageObject = k97Var;
                    }
                } else {
                    i++;
                }
            }
        }
        gw1Var.mc(messageObject, spannableStringBuilder, 1);
        qd2Var.H3(1, false, true);
    }

    @Override // kd2
    public final void i1(qd2 qd2Var, float f, float f2) {
        k89 k89Var;
        l89 l89Var = this.a.wa;
        if (l89Var == null || (k89Var = (k89) l89Var.a.get(l89.b(qd2Var))) == null) {
            return;
        }
        h89[] h89VarArr = k89Var.x;
        RectF rectF = k89Var.r;
        if (k89Var.N) {
            float f3 = (f - rectF.left) + k89Var.V;
            float f4 = (f2 - rectF.top) + k89Var.W;
            int b = (((float) (-ul.M(37.0f))) >= f4 || f4 >= rectF.height()) ? -1 : t1f.b((int) Math.floor((f3 - (ul.M(9.0f) - (ul.M(11.0f) / 2.0f))) / ul.M(53.0f)), 0, h89VarArr.length - 1);
            if (k89Var.S != b) {
                k89Var.a.performHapticFeedback(3, 1);
                k89Var.S = b;
                int i = 0;
                while (i < h89VarArr.length) {
                    h89 h89Var = h89VarArr[i];
                    boolean z = b == i;
                    if (h89Var.p != z) {
                        ValueAnimator valueAnimator = h89Var.n;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        h89Var.p = z;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(h89Var.o, z ? 1.0f : 0.0f);
                        h89Var.n = ofFloat;
                        ofFloat.setDuration(180L);
                        h89Var.n.addUpdateListener(h89Var);
                        h89Var.n.setInterpolator(j89.a);
                        h89Var.n.start();
                    }
                    h89 h89Var2 = h89VarArr[i];
                    boolean z2 = b == i || b == -1;
                    if (h89Var2.m != z2) {
                        ValueAnimator valueAnimator2 = h89Var2.k;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        h89Var2.m = z2;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(h89Var2.l, z2 ? 1.0f : 0.0f);
                        h89Var2.k = ofFloat2;
                        ofFloat2.setDuration(180L);
                        h89Var2.k.addUpdateListener(h89Var2);
                        h89Var2.k.setInterpolator(j89.a);
                        h89Var2.k.start();
                    }
                    i++;
                }
            }
        }
    }

    @Override // kd2
    public final boolean i2(qd2 qd2Var, k97 k97Var) {
        long j;
        ViewGroup viewGroup;
        int i;
        m5a m5aVar;
        uk5 uk5Var;
        y02 y02Var;
        boolean z;
        long j2;
        y02 y02Var2;
        if (k97Var.S4() || k97Var.g4()) {
            n5a n5aVar = this.a.ya;
            if (n5aVar == null || n5aVar.c0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!k97Var.P3()) {
                            h41.b0(this.a).w(R.drawable.tooltip_sound, fg6.M0(2131743107, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.ya = new n5a(this.a.getParentActivity());
                n5a n5aVar2 = this.a.ya;
                mn1 Eb = !k97Var.P3() ? this.a.Eb(k97Var, true) : null;
                pg2 Db = !k97Var.P3() ? this.a.Db(k97Var) : null;
                Activity activity = n5aVar2.a;
                l5a l5aVar = n5aVar2.c;
                n5aVar2.Y = Eb;
                n5aVar2.Z = Db;
                m5a m5aVar2 = n5aVar2.O;
                if (m5aVar2 != null) {
                    l5aVar.removeView(m5aVar2);
                    n5aVar2.O = null;
                }
                n5aVar2.P = qd2Var;
                k97 messageObject = qd2Var.getMessageObject();
                n5aVar2.N = messageObject;
                n5aVar2.T = messageObject != null && messageObject.h4();
                qd2 qd2Var2 = n5aVar2.P;
                n5aVar2.M = qd2Var2 != null ? qd2Var2.getResourcesProvider() : null;
                if (n5aVar2.P != null) {
                    n5aVar2.U = 0.0f;
                    n5aVar2.V = qd2Var.h;
                    if (qd2Var.getParent() instanceof View) {
                        View view = (View) qd2Var.getParent();
                        n5aVar2.U = view.getY() + n5aVar2.U;
                        n5aVar2.V = view.getY() + n5aVar2.V;
                    }
                    int width = n5aVar2.P.getWidth();
                    int height = n5aVar2.P.getHeight();
                    if (n5aVar2.T) {
                        height = Math.min(ul.M(360.0f), Math.min(width, ul.q.y));
                    }
                    n5aVar2.L = height - n5aVar2.P.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / ul.p);
                    j = 0;
                    int i2 = height;
                    viewGroup = l5aVar;
                    m5a m5aVar3 = new m5a(n5aVar2, n5aVar2.getContext(), uic.t0, n5aVar2.P.getResourcesProvider(), width, i2);
                    n5aVar2.O = m5aVar3;
                    n5aVar2.P.t0(m5aVar3);
                    n5aVar2.O.s0(n5aVar2.P);
                    n5aVar2.O.setDelegate(new grf((byte) 25));
                    m5a m5aVar4 = n5aVar2.O;
                    k97 k97Var2 = n5aVar2.N;
                    f97 currentMessagesGroup = n5aVar2.P.getCurrentMessagesGroup();
                    qd2 qd2Var3 = n5aVar2.P;
                    m5aVar4.w3(k97Var2, currentMessagesGroup, qd2Var3.F, qd2Var3.E, false, false);
                    if (!n5aVar2.T) {
                        r50 r50Var = new r50();
                        n5aVar2.W = r50Var;
                        m5a m5aVar5 = n5aVar2.O;
                        r50Var.i = m5aVar5;
                        m5aVar5.Kc = r50Var;
                        if (m5aVar5.getSeekBarWaveform() != null) {
                            a6a seekBarWaveform = n5aVar2.O.getSeekBarWaveform();
                            seekBarWaveform.L = n5aVar2.s;
                            qd2 qd2Var4 = seekBarWaveform.n;
                            if (qd2Var4 != null) {
                                qd2Var4.invalidate();
                            }
                        }
                    }
                    n5aVar2.I = false;
                    viewGroup.addView(n5aVar2.O, new FrameLayout.LayoutParams(n5aVar2.P.getWidth(), i2, 17));
                    i = ceil;
                } else {
                    j = 0;
                    viewGroup = l5aVar;
                    i = 360;
                }
                TextureView textureView = n5aVar2.Q;
                if (textureView != null) {
                    viewGroup.removeView(textureView);
                    n5aVar2.Q = null;
                }
                if (n5aVar2.T) {
                    n5aVar2.R = false;
                    TextureView textureView2 = new TextureView(activity);
                    n5aVar2.Q = textureView2;
                    viewGroup.addView(textureView2, 0, n0f.c(i, i));
                }
                inc incVar = MediaController.z().j0;
                if (incVar != null) {
                    incVar.f0();
                }
                inc incVar2 = n5aVar2.x;
                if (incVar2 != null) {
                    incVar2.f0();
                    n5aVar2.x.l0();
                    n5aVar2.x = null;
                }
                qd2 qd2Var5 = n5aVar2.P;
                if (qd2Var5 != null && qd2Var5.getMessageObject() != null) {
                    df4.H(n5aVar2.P.getMessageObject().K1);
                    File K = df4.K(n5aVar2.P.getMessageObject().F0());
                    if (K != null && !K.exists()) {
                        K = new File(K.getPath() + ".enc");
                    }
                    if (K == null || !K.exists()) {
                        df4.H(n5aVar2.P.getMessageObject().K1);
                        K = df4.O(n5aVar2.P.getMessageObject().k, false, true);
                        if (K != null && !K.exists()) {
                            K = new File(K.getPath() + ".enc");
                        }
                    }
                    if ((K == null || !K.exists()) && n5aVar2.P.getMessageObject().k.attachPath != null) {
                        K = new File(n5aVar2.P.getMessageObject().k.attachPath);
                    }
                    if (K != null && K.exists()) {
                        inc incVar3 = new inc();
                        n5aVar2.x = incVar3;
                        incVar3.K = new cp8(n5aVar2, (byte) 13);
                        if (n5aVar2.W != null) {
                            incVar3.L = new n59((Object) n5aVar2, (byte) 11);
                        }
                        if (n5aVar2.T) {
                            incVar3.z0(n5aVar2.Q);
                        }
                        n5aVar2.x.i0(Uri.fromFile(K), "other");
                        n5aVar2.x.g0();
                        kv3 kv3Var = n5aVar2.F;
                        if (kv3Var != null) {
                            kv3Var.s = n5aVar2.x;
                            kv3Var.a();
                        }
                    }
                    gw1 gw1Var = this.a;
                    gw1Var.showDialog(gw1Var.ya);
                    return false;
                }
                uk5 uk5Var2 = n5aVar2.y;
                if (uk5Var2 != null) {
                    viewGroup.removeView(uk5Var2);
                    n5aVar2.y = null;
                }
                k97 k97Var3 = n5aVar2.N;
                boolean z2 = k97Var3 != null && k97Var3.P3();
                k97 k97Var4 = n5aVar2.N;
                if (k97Var4 != null && k97.B0(k97Var4.k) != uic.h(n5aVar2.N.K1).e()) {
                    uk5 uk5Var3 = new uk5(activity, 3);
                    n5aVar2.y = uk5Var3;
                    uk5Var3.q(true);
                    if (z2) {
                        long B0 = k97.B0(n5aVar2.N.k);
                        k97 k97Var5 = n5aVar2.N;
                        String str = "";
                        if (B0 > j) {
                            TLRPC.User X1 = qh7.s1(k97Var5.K1).X1(Long.valueOf(B0));
                            if (X1 != null) {
                                str = ijc.k(X1, true);
                            }
                        } else {
                            TLRPC.Chat M0 = qh7.s1(k97Var5.K1).M0(Long.valueOf(-B0));
                            if (M0 != null) {
                                str = M0.title;
                            }
                        }
                        n5aVar2.y.u(ul.U2(fg6.a0(null, null, n5aVar2.T ? 2131743187 : 2131743108, str)));
                    } else {
                        n5aVar2.y.u(ul.U2(fg6.M0(n5aVar2.T ? 2131743188 : 2131743109, null)));
                    }
                    n5aVar2.y.r(12.0f);
                    n5aVar2.y.setPadding(ul.M((z2 || n5aVar2.P.F) ? 0.0f : 6.0f), 0, 0, 0);
                    boolean z3 = n5aVar2.T;
                    uk5 uk5Var4 = n5aVar2.y;
                    if (z3) {
                        uk5Var4.p(0.5f, 0.0f);
                        uk5Var = n5aVar2.y;
                        uk5Var.L = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        uk5Var4.p(0.0f, ul.M(34.0f));
                        uk5Var = n5aVar2.y;
                        uk5Var.L = Layout.Alignment.ALIGN_NORMAL;
                    }
                    uk5Var.v(14.0f);
                    uk5 uk5Var5 = n5aVar2.y;
                    uk5Var5.h = uk5.a(uk5Var5.getText(), n5aVar2.y.getTextPaint());
                    boolean z4 = n5aVar2.T;
                    uk5 uk5Var6 = n5aVar2.y;
                    qd2 qd2Var6 = n5aVar2.P;
                    if (z4) {
                        viewGroup.addView(uk5Var6, n0f.d((int) ((qd2Var6.getWidth() / ul.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((n5aVar2.P.getHeight() + n5aVar2.L) / ul.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        viewGroup.addView(uk5Var6, n0f.d((int) ((qd2Var6.getWidth() / ul.p) * 0.6f), 150.0f, 17, ((((n5aVar2.P.getWidth() * (-0.39999998f)) / 2.0f) + n5aVar2.P.getBoundsLeft()) / ul.p) + 1.0f, ((-75.0f) - ((n5aVar2.P.getHeight() / ul.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    n5aVar2.y.w();
                }
                TextView textView = n5aVar2.E;
                if (textView != null) {
                    viewGroup.removeView(textView);
                    n5aVar2.E = null;
                }
                TextView textView2 = new TextView(activity);
                n5aVar2.E = textView2;
                textView2.setTextColor(-1);
                n5aVar2.E.setTypeface(ul.o());
                boolean o = svb.I.o();
                TextView textView3 = n5aVar2.E;
                if (o) {
                    textView3.setBackground(svb.i0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(svb.i0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                n5aVar2.E.setPadding(ul.M(12.0f), ul.M(6.0f), ul.M(12.0f), ul.M(6.0f));
                b7f.a(n5aVar2.E);
                n5aVar2.E.setText(fg6.M0(z2 ? 2131743113 : 2131743110, null));
                n5aVar2.E.setOnClickListener(new j5a(n5aVar2, (byte) 1));
                viewGroup.addView(n5aVar2.E, n0f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (m5aVar = n5aVar2.O) != null && m5aVar.getMessageObject() != null && n5aVar2.O.getMessageObject().k != null) {
                    n5aVar2.O.getMessageObject().k.media_unread = false;
                    n5aVar2.O.invalidate();
                }
                gw1 gw1Var2 = this.a;
                gw1Var2.showDialog(gw1Var2.ya);
                return false;
            }
        } else {
            if (k97.R4(k97Var.k) || k97Var.h4()) {
                boolean V = MediaController.z().V(k97Var);
                MediaController.z().u0(V ? this.a.j6(k97Var, false) : null, false);
                if (V && (y02Var = this.a.c4) != null) {
                    y02Var.a(k97Var, "open_media", kd4.f(k97Var), null, true);
                }
                return V;
            }
            if (k97Var.J3()) {
                MediaController z5 = MediaController.z();
                ArrayList G = this.a.D0.G();
                gw1 gw1Var3 = this.a;
                long j3 = gw1Var3.d7;
                boolean z6 = !gw1Var3.D0.O;
                if (gw1Var3.x4) {
                    long c = gw1Var3.c();
                    z = z6;
                    j2 = c;
                } else {
                    z = z6;
                    j2 = 0;
                }
                boolean q0 = z5.q0(G, k97Var, j3, z, null, j2);
                if (q0 && (y02Var2 = this.a.c4) != null) {
                    y02Var2.a(k97Var, "open_media", kd4.f(k97Var), null, true);
                }
                return q0;
            }
        }
        return false;
    }

    public final void j(qd2 qd2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, qd2Var.getMessageObject(), null)) {
                eVar.presentFragment(new gw1(bundle));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    @Override // kd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j0(qd2 qd2Var, boolean z) {
        k97 messageObject;
        f97 currentMessagesGroup = qd2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (k97) arrayList.get(0);
                if (messageObject != null) {
                    gw1 gw1Var = this.a;
                    boolean z2 = !gw1Var.nd && messageObject.f1() == gw1Var.md;
                    if (!z) {
                        return z2;
                    }
                    if (z2 && System.currentTimeMillis() - gw1Var.od > 1000) {
                        return true;
                    }
                }
                return false;
            }
        }
        messageObject = qd2Var.getMessageObject();
        if (messageObject != null) {
        }
        return false;
    }

    @Override // kd2
    public final void j1(qd2 qd2Var) {
        rn8 rn8Var = this.a.Kd;
        if (rn8Var == null || rn8Var.n != qd2Var) {
            return;
        }
        rn8Var.x.getClass();
    }

    @Override // kd2
    public final void j2() {
        gw1 gw1Var = this.a;
        if (!gw1Var.getUserConfig().p()) {
            h41.b0(gw1Var).Q(R.raw.star_premium_2, 36, ul.P2(fg6.H(',', "UnlockSimilarChannelsPremium", gw1Var.getMessagesController().n4.c2.f()), -1, 0, new zu1(this, (byte) 4), null)).j();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", gw1Var.l6);
        bundle.putInt("start_from", 10);
        gw1Var.presentFragment(new vq6(bundle, gw1Var.p1.getSharedMediaPreloader()));
    }

    @Override // kd2
    public final void k(qd2 qd2Var) {
        gw1 gw1Var = this.a;
        gw1Var.getNotificationCenter().k(yt7.q3, Long.valueOf(gw1Var.l6), qd2Var);
    }

    @Override // kd2
    public final void k0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        gw1 gw1Var = this.a;
        if (gw1Var.a8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) vob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) vob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
        if (gw1Var.getParentActivity() != null) {
            if (gw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                if (tL_inlineButtonTypeCopy == null) {
                    if (tL_inlineButtonTypeUrl != null) {
                        gw1Var.oa(null, tL_inlineButtonTypeUrl.url, true, qd2Var, qd2Var.getMessageObject());
                        try {
                            qd2Var.performHapticFeedback(0, 1);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                String str = tL_inlineButtonTypeCopy.copy_text;
                qy0 qy0Var = new qy0(1, (nvb) gw1Var.Da, (Context) gw1Var.getParentActivity(), false);
                qy0Var.F();
                qy0Var.O = str;
                qy0Var.P = false;
                qy0Var.Q = true;
                CharSequence[] charSequenceArr = {fg6.M0(2131751725, null)};
                ci ciVar = new ci((Object) gw1Var, (Object) str, (byte) 3);
                qy0Var.L = charSequenceArr;
                qy0Var.K = ciVar;
                gw1Var.showDialog(qy0Var);
            }
        }
    }

    @Override // kd2
    public final utb k2() {
        return this.a.w9;
    }

    public final void l(TLRPC.Chat chat) {
        if (chat != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    @Override // kd2
    public final boolean l1() {
        gw1 gw1Var = this.a;
        return gw1Var.m1.getMeasuredWidth() > gw1Var.m1.getMeasuredHeight();
    }

    @Override // kd2
    public final void l2(qd2 qd2Var) {
        this.a.La(qd2Var);
    }

    @Override // kd2
    public final void m(qd2 qd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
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
        nvb nvbVar;
        nvb nvbVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        k97 messageObject = qd2Var.getMessageObject();
        TLRPC.MessageMedia n1 = k97.n1(messageObject);
        if (messageMedia == null || messageObject == null || !(n1 instanceof TLRPC.TL_messageMediaPoll)) {
            return;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
        TLRPC.WebPage webPage = messageMedia.webpage;
        if (webPage != null) {
            w1(qd2Var, webPage, webPage.url, messageMedia.safe);
            return;
        }
        TLRPC.GeoPoint geoPoint = messageMedia.geo;
        gw1 gw1Var = this.a;
        if (geoPoint != null) {
            if (ul.J1(gw1Var)) {
                nv1 nv1Var = new nv1(3);
                nvbVar2 = ((e) gw1Var).resourceProvider;
                nv1Var.setResourceProvider(nvbVar2);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = gw1Var.getMessagesController().y1(gw1Var.a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                tL_messageMediaGeo.geo = messageMedia.geo;
                String str = messageMedia.address;
                if (str == null) {
                    str = (pollAnswer == null || (tL_textWithEntities = pollAnswer.text) == null) ? "" : tL_textWithEntities.text;
                }
                tL_messageMediaGeo.address = str;
                tL_message.media = tL_messageMediaGeo;
                nv1Var.V0 = false;
                nv1Var.G0(new k97(uic.t0, tL_message, false, false));
                gw1Var.presentFragment(nv1Var);
                return;
            }
            return;
        }
        if (k97.O2(messageMedia.document)) {
            ty2.e().m(gw1Var.getParentActivity());
            ty2.e().l(new ov1(this, tL_messageMediaPoll, pollAnswer, qd2Var));
            ty2 e = ty2.e();
            TLRPC.Document document4 = messageMedia.document;
            int i9 = k97.I2(document4) ? 2 : 0;
            k97 messageObject2 = qd2Var.getMessageObject();
            nvbVar = ((e) gw1Var).resourceProvider;
            e.j(document4, null, "", null, null, i9, false, messageObject2, nvbVar, yt7.d3);
            return;
        }
        if (k97.K3(messageMedia.document)) {
            k97 k97Var = MediaController.z().v0;
            if (MediaController.z().H(messageObject) && k97Var != null) {
                if (k97Var.m0 == (i == -3)) {
                    if (MediaController.z().G()) {
                        MediaController.z().V(k97Var);
                        return;
                    } else {
                        MediaController.z().U(k97Var, true);
                        return;
                    }
                }
            }
            TLRPC.Message message = messageObject.k;
            TLRPC.TL_message O5 = gw1.O5(message);
            O5.media = messageMedia;
            O5.attachPath = co8.c(i, message);
            ArrayList arrayList = new ArrayList();
            i8 = ((e) gw1Var).currentAccount;
            k97 k97Var2 = new k97(i8, O5, false, true);
            k97Var2.m0 = i == -3;
            arrayList.add(k97Var2);
            if (MediaController.z().H(messageObject)) {
                MediaController.z().m(false, true, false, false);
            }
            MediaController.z().q0(arrayList, k97Var2, 0L, true, null, 0L);
            return;
        }
        TLRPC.Document document5 = messageMedia.document;
        if (document5 != null && !k97.K4(document5)) {
            i6 = ((e) gw1Var).currentAccount;
            TLRPC.Document document6 = messageMedia.document;
            fg4 fg4Var = new fg4(i6, messageObject, document6, co8.c(i, messageObject.k));
            if (fg4Var.g) {
                df4.H(i6).g(document6);
                fg4Var.a();
                qd2Var.a0();
                return;
            }
            if (!fg4Var.f) {
                df4.H(i6).Z(document6, messageObject, 2, 0);
                fg4Var.a();
                qd2Var.a0();
                return;
            }
            TLRPC.Message message2 = messageObject.k;
            TLRPC.TL_message O52 = gw1.O5(message2);
            O52.media = messageMedia;
            O52.attachPath = co8.c(i, message2);
            i7 = ((e) gw1Var).currentAccount;
            pv1 pv1Var = new pv1(i7, O52, false, true);
            if (!k97.y(messageMedia.document)) {
                try {
                    ul.t2(pv1Var, gw1Var.getParentActivity(), gw1Var.Da, false);
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    gw1Var.F4(pv1Var);
                    return;
                }
            }
            PhotoViewer.r0().T1(null, gw1Var, gw1Var.Da);
            PhotoViewer r0 = PhotoViewer.r0();
            if (pv1Var.D != 0) {
                j = gw1Var.l6;
                j2 = gw1Var.d7;
                j3 = gw1Var.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            r0.l1(pv1Var, gw1Var, j, j2, j3, gw1Var.fb);
            return;
        }
        TLRPC.Message message3 = messageObject.k;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
        if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || k97.K4(document3))) {
            i2 = messageMedia3 == messageMedia ? arrayList3.size() : -1;
            TLRPC.TL_message O53 = gw1.O5(message3);
            O53.media = messageMedia3;
            O53.attachPath = co8.c(-2, message3);
            i5 = ((e) gw1Var).currentAccount;
            arrayList3.add(new gv1(i5, O53, false, true));
            arrayList2.add(-2);
        } else {
            i2 = -1;
        }
        if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || k97.K4(document2))) {
            if (messageMedia2 == messageMedia) {
                i2 = arrayList3.size();
            }
            TLRPC.TL_message O54 = gw1.O5(message3);
            O54.media = messageMedia2;
            O54.attachPath = co8.c(-3, message3);
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            O54.message = pollResults2.solution;
            O54.entities = pollResults2.solution_entities;
            i4 = ((e) gw1Var).currentAccount;
            arrayList3.add(new hv1(i4, O54, false, true));
            arrayList2.add(-3);
        }
        u0c.b(tL_messageMediaPoll.poll, gw1Var.getUserConfig().e());
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
        if (arrayList4 == null) {
            arrayList4 = poll.answers;
        }
        int i10 = i2;
        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
            TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
            TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
            if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || k97.K4(document))) {
                if (pollAnswer2.unshuffled_index == i) {
                    i10 = arrayList3.size();
                }
                TLRPC.TL_message O55 = gw1.O5(message3);
                O55.media = messageMedia4;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                O55.message = tL_textWithEntities2.text;
                O55.entities = tL_textWithEntities2.entities;
                O55.attachPath = co8.c(pollAnswer2.unshuffled_index, message3);
                i3 = ((e) gw1Var).currentAccount;
                arrayList3.add(new iv1(i3, O55, false, true));
                arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
            }
        }
        if (i10 <= -1 || arrayList3.isEmpty()) {
            return;
        }
        messageObject.s0 = arrayList2;
        PhotoViewer.r0().T1(null, gw1Var, gw1Var.Da);
        PhotoViewer.r0().n1(arrayList3, i10, gw1Var.a(), 0L, 0L, gw1Var.gb);
    }

    @Override // kd2
    public final void m0(qd2 qd2Var, int i, int i2) {
        k97 messageObject;
        TLRPC.TL_factCheck S0;
        String str;
        gw1 gw1Var = this.a;
        uk5 uk5Var = gw1Var.P1;
        if (uk5Var != null) {
            uk5Var.f(true);
        }
        if (gw1Var.getParentActivity() == null || (messageObject = qd2Var.getMessageObject()) == null || (S0 = messageObject.S0()) == null || S0.country == null) {
            return;
        }
        try {
            str = new Locale("", S0.country).getDisplayCountry(fg6.D0().y);
        } catch (Exception e) {
            if4.g(e, true);
            str = S0.country;
        }
        uk5 uk5Var2 = new uk5(gw1Var.getParentActivity(), 3);
        uk5Var2.q(true);
        uk5Var2.L = Layout.Alignment.ALIGN_NORMAL;
        uk5Var2.d = -1L;
        uk5Var2.U = true;
        uk5Var2.e = true;
        uk5Var2.r(12.0f);
        gw1Var.P1 = uk5Var2;
        uk5Var2.r0 = new qk1(this, uk5Var2, (byte) 22);
        uk5Var2.u(ul.U2(fg6.a0(null, null, 2131750806, str)));
        gw1Var.P1.l(gw1Var.L);
        gw1Var.m1.addView(gw1Var.P1, n0f.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
        gw1Var.m1.post(new hr1((Object) this, (Object) qd2Var, i2, i, (byte) 2));
    }

    @Override // kd2
    public final boolean m1(k97 k97Var) {
        pu1 pu1Var;
        gw1 gw1Var = this.a;
        if (gw1Var.Fb != 0 && k97Var.f1() == gw1Var.Fb && k97.B0(k97Var.k) == gw1Var.l6 && gw1Var.g4 == 0) {
            return true;
        }
        return (k97.B0(k97Var.k) == 1271266957 || ((pu1Var = gw1Var.D0) != null && pu1Var.O)) && gw1Var.g4 != 7;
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
                gw1 gw1Var = this.a;
                TLRPC.User user2 = gw1Var.f;
                if (user2 != null && user2.id == j && gw1Var.g4 == 0 && gw1Var.p1 != null) {
                    i3 = ((e) gw1Var).currentAccount;
                    if (us0.f0(i3, user.id) != null) {
                        gw1Var.p1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) gw1Var).currentAccount;
                    us0 f0 = us0.f0(i, user.id);
                    if (f0 != null) {
                        gw1Var.presentFragment(f0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = gw1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.I3(i4);
                Activity parentActivity = gw1Var.getParentActivity();
                i2 = ((e) gw1Var).classGuid;
                ul.i3(parentActivity, i2);
                gw1Var.presentFragment(profileActivity);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kd2
    public final boolean n0(qd2 qd2Var, TLRPC.Chat chat) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        bd0 bd0Var;
        int i6;
        int i7;
        xs1 xs1Var;
        ws1 ws1Var;
        if (!h()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(se2.K(chat, false));
        gw1 gw1Var = this.a;
        byte b = 1;
        int i8 = (isEmpty || gw1Var.e == null || ((xs1Var = gw1Var.d1) != null && xs1Var.getVisibility() == 0) || ((ws1Var = gw1Var.T) != null && ws1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat2 = gw1Var.e;
        int i9 = (chat2 == null || !(gw1Var.s4 == 0 || gw1Var.x4) || (se2.T(chat2) && !gw1Var.e.megagroup)) ? 0 : 1;
        TLRPC.Chat chat3 = gw1Var.e;
        int i10 = (chat3 == null || chat3.id != chat.id || gw1Var.j8()) ? 1 : 0;
        hd0[] hd0VarArr = new hd0[i10 + 1 + i8 + i9];
        hd0VarArr[0] = hd0.d;
        if (i10 != 0) {
            hd0VarArr[1] = chat.broadcast ? hd0.e : hd0.f;
            i = 2;
        } else {
            i = 1;
        }
        if (i8 != 0) {
            hd0VarArr[i] = hd0.n;
            i++;
        }
        if (i9 != 0) {
            hd0VarArr[i] = hd0.r;
        }
        TLRPC.ChatFull N0 = gw1Var.getMessagesController().N0(chat.id);
        if (N0 != null) {
            bd0Var = bd0.a(chat, N0, hd0VarArr);
            i4 = i8;
            i5 = i9;
            i3 = i10;
            str = null;
        } else {
            i2 = ((e) gw1Var).classGuid;
            sr5 m = sr5.m(uic.t0, 0, chat);
            sr5 m2 = sr5.m(uic.t0, 1, chat);
            String str2 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            i3 = i10;
            i4 = i8;
            i5 = i9;
            str = null;
            bd0Var = new bd0(m, m2, null, str2, null, null, chatPhoto != null ? chatPhoto.strippedBitmap : null, chat, hd0VarArr, new ad0(i2, yt7.V, chat));
        }
        if (dl4.i(bd0Var)) {
            dl4.t().J((ViewGroup) gw1Var.fragmentView, gw1Var.Da, bd0Var, new we((Object) this, (Object) chat, (Object) qd2Var, (byte) 16));
            return true;
        }
        sy5 K = sy5.K(gw1Var, qd2Var);
        K.b(R.drawable.msg_openprofile, fg6.M0(2131747461, str), new cv1(this, chat, b), false);
        if (chat.broadcast) {
            i6 = R.drawable.msg_channel;
            i7 = 2131747486;
        } else {
            i6 = R.drawable.msg_discussion;
            i7 = 2131747474;
        }
        K.l(i6, fg6.M0(i7, str), new to1(this, qd2Var, chat, (byte) 8), i3);
        K.l(R.drawable.msg_mention, fg6.M0(2131748353, str), new cv1(this, chat, (byte) 2), i4);
        K.l(R.drawable.msg_search, fg6.M0(2131753743, str), new cv1(this, chat, (byte) 3), i5);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -ul.M(48.0f));
        K.c0();
        return true;
    }

    @Override // kd2
    public final boolean n1(qd2 qd2Var, int i) {
        gw1 gw1Var = this.a;
        return gw1Var.uc != 0 && qd2Var.getMessageObject() != null && gw1Var.uc == qd2Var.getMessageObject().f1() && gw1Var.vc == i;
    }

    @Override // kd2
    public final void o1(qd2 qd2Var, boolean z) {
        e(qd2Var, z, false, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x066d, code lost:
    
        if (r0.exists() == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0733, code lost:
    
        if (r2.startsWith("text/x-web-markdown") == false) goto L208;
     */
    /* JADX WARN: Removed duplicated region for block: B:216:0x077a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    @Override // kd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p0(qd2 qd2Var, float f, float f2, boolean z) {
        y02 y02Var;
        int i;
        k97 k97Var;
        boolean z2;
        k97 k97Var2;
        long j;
        long j2;
        long j3;
        File file;
        boolean z3;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        int i2;
        k97 messageObject = qd2Var.getMessageObject();
        int i3 = messageObject.D;
        TLRPC.Message message2 = messageObject.k;
        int i4 = 2;
        if (i3 == 23) {
            TLRPC.MessageMedia messageMedia2 = message2.media;
            TL_stories.StoryItem storyItem = messageMedia2.storyItem;
            if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                return;
            }
            storyItem.dialogId = ai3.n(messageMedia2.peer);
            storyItem.messageId = messageObject.f1();
            storyItem.messageType = 2;
            meb.b(storyItem, this.a.f);
            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), messageObject.k.media.storyItem, deb.a(this.a.A0));
            return;
        }
        if (k97.L4(message2)) {
            i2 = ((e) this.a).currentAccount;
            if (ss3.q(i2).b(messageObject.k) == 1) {
                messageObject.P = true;
            }
        } else {
            messageObject.P = true;
        }
        if (messageObject.n4()) {
            this.a.Y5(qd2Var, false, false, f, f2, true, false, false);
            return;
        }
        if (messageObject.o4()) {
            return;
        }
        byte b = 0;
        if (z && (message = messageObject.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && !TextUtils.isEmpty(webPage.url)) {
            String str = messageObject.k.media.webpage.url;
            ul.K0(str, false);
            if (this.a.ta(str, qd2Var, null, messageObject.f1(), 2)) {
                return;
            }
            p11 p11Var = this.a.yc;
            if (p11Var != null) {
                p11Var.a(true);
            }
            this.a.yc = qd2Var.getMessageObject() != null ? new jv1(this, qd2Var, b) : null;
            q11.t(this.a.getParentActivity(), Uri.parse(str), true, false, false, this.a.yc, null, false, true, false, false);
            return;
        }
        if (messageObject.U2()) {
            av1 av1Var = new av1(this, messageObject, b);
            TLRPC.MessageMedia o1 = k97.o1(messageObject.k);
            TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) (TLRPC.TL_messageMediaDice.class.isInstance(o1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaDice.class.cast(o1) : null);
            if (tL_messageMediaDice == null || !TextUtils.equals("🎲", tL_messageMediaDice.emoticon)) {
                av1Var.run();
                return;
            }
            qh7 messagesController = this.a.getMessagesController();
            yt ytVar = new yt(this, messageObject, av1Var, (byte) 11);
            TLRPC.EmojiGameInfo emojiGameInfo = messagesController.q5;
            if (emojiGameInfo != null) {
                ytVar.a(Boolean.valueOf(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo));
                return;
            }
            ArrayList arrayList = messagesController.p5;
            if (arrayList != null) {
                arrayList.add(ytVar);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            messagesController.p5 = arrayList2;
            arrayList2.add(ytVar);
            messagesController.getConnectionsManager().sendRequestTyped(new TLRPC.TL_messages_getEmojiGameInfo(), new sc(b), new yc7(messagesController, (byte) 5));
            return;
        }
        if ((messageObject.H2() && (!messageObject.G2() || (this.a.Wa.e.containsKey(cy3.p(k97.U(messageObject.F0()))) && this.a.f != null))) || messageObject.W3()) {
            this.a.ib(qd2Var);
            gw1 gw1Var = this.a;
            gw1Var.Wa.k(qd2Var, gw1Var, true);
            this.a.A0.N0(false);
            return;
        }
        byte b2 = 6;
        if (messageObject.n5()) {
            mn1 Eb = this.a.Eb(messageObject, false);
            pg2 Db = this.a.Db(messageObject);
            qd2Var.invalidate();
            final SecretMediaViewer d = SecretMediaViewer.d();
            final Activity parentActivity = this.a.getParentActivity();
            int i5 = uic.t0;
            d.a = i5;
            ImageReceiver imageReceiver = d.h;
            imageReceiver.d = i5;
            if (d.b != parentActivity) {
                d.b = parentActivity;
                d.f1 = new f2a(parentActivity, null);
                p66 p66Var = new p66((byte) 19, parentActivity, d);
                d.d = p66Var;
                p66Var.setBackgroundDrawable(d.k0);
                d.d.setFocusable(true);
                d.d.setFocusableInTouchMode(true);
                d.d.setClipChildren(false);
                d.d.setClipToPadding(false);
                d.e = new ku(d, parentActivity);
                View view = new View(parentActivity);
                d.f = view;
                view.setBackgroundColor(2130706432);
                d.e.addView(d.f, n0f.e(-1, -2, 80));
                d.e.setFocusable(false);
                d.d.addView(d.e);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d.e.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.gravity = 51;
                d.e.setLayoutParams(layoutParams);
                d.e.setFitsSystemWindows(true);
                d.e.setOnApplyWindowInsetsListener(new hx0(d, (byte) 2));
                d.e.setSystemUiVisibility(1792);
                GestureDetector gestureDetector = new GestureDetector(d.e.getContext(), d);
                d.K0 = gestureDetector;
                gestureDetector.setOnDoubleTapListener(d);
                a30 a30Var = new a30(b2, parentActivity, d);
                d.G = a30Var;
                a30Var.setTitleColor(-1);
                d.G.setSubtitleColor(-1);
                d.G.setBackgroundColor(2130706432);
                d.G.setOccupyStatusBar(true);
                d.G.K(1090519039, false);
                d.G.L(-1, false);
                d.G.setBackButtonImage(R.drawable.ic_ab_back);
                d.G.setTitleRightMargin(ul.M(70.0f));
                d.e.addView(d.G, n0f.c(-2.0f, -1));
                d.G.setActionBarMenuOnItemClick(new qu8(d, (byte) 12));
                uk5 uk5Var = new uk5(parentActivity, 1);
                d.r = uk5Var;
                uk5Var.o(1.0f, -26.0f);
                d.r.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
                d.e.addView(d.r, n0f.d(-1, 80.0f, 53, 0.0f, 48.0f, 0.0f, 0.0f));
                g5a g5aVar = new g5a(d, parentActivity);
                d.n = g5aVar;
                d.e.addView(g5aVar, n0f.d(yt7.D1, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
                sg9 sg9Var = new sg9(d, (byte) 6);
                d.T = new h5a(d, parentActivity);
                View view2 = new View(parentActivity);
                d.S = view2;
                view2.setBackgroundColor(2130706432);
                d.T.addView(d.S, n0f.e(-1, -1, yt7.D1));
                tta ttaVar = new tta(d.e.getContext());
                d.R = ttaVar;
                ttaVar.setTextColor(-1);
                d.R.setGravity(53);
                d.R.setTextSize(14);
                d.R.setImportantForAccessibility(2);
                d.T.addView(d.R, n0f.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
                ox8 ox8Var = new ox8((byte) 4, parentActivity, d);
                d.Q = ox8Var;
                qnc qncVar = new qnc(ox8Var);
                d.P = qncVar;
                qncVar.z = ul.M(2.0f);
                qnc qncVar2 = d.P;
                qncVar2.k = 872415231;
                qncVar2.l = 872415231;
                qncVar2.m = -1;
                qncVar2.n = -1;
                qncVar2.A = 1509949439;
                qncVar2.j = sg9Var;
                d.T.addView(d.Q);
                d.e.addView(d.T, n0f.e(-1, 48, 80));
                ai8 ai8Var = new ai8(null, new b83(), (byte) 1);
                d.X = ai8Var;
                ai8Var.j0 = true;
                ai8Var.h0 = false;
                oj8 oj8Var = new oj8(d.e.getContext());
                d.Y = oj8Var;
                oj8Var.setFactory(new ViewSwitcher.ViewFactory() { // from class: c5a
                    @Override // android.widget.ViewSwitcher.ViewFactory
                    public final View makeView() {
                        SecretMediaViewer secretMediaViewer = SecretMediaViewer.this;
                        return new nj8(parentActivity, secretMediaViewer.Z, secretMediaViewer.X, new sq0(secretMediaViewer, (byte) 3), new b5a());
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
                imageView.setBackground(svb.K(ul.M(64.0f), 1711276032));
                gm8 gm8Var = new gm8(28);
                d.V = gm8Var;
                gm8Var.setCallback(d.U);
                d.U.setImageDrawable(d.V);
                d.U.setScaleType(ImageView.ScaleType.CENTER);
                d.U.setScaleX(0.6f);
                d.U.setScaleY(0.6f);
                d.U.setAlpha(0.0f);
                d.U.setPivotX(ul.M(32.0f));
                d.U.setPivotY(ul.M(32.0f));
                d.e.addView(d.U, n0f.e(64, 64, 17));
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
                d.c = layoutParams2;
                layoutParams2.height = -1;
                layoutParams2.format = -3;
                layoutParams2.width = -1;
                layoutParams2.gravity = 48;
                layoutParams2.type = 99;
                layoutParams2.flags = -2147409656;
                ul.h2();
                imageReceiver.p0(d.e);
                imageReceiver.V0 = true;
                eub m = d.X.m(d.d.getContext());
                ul.D2(m);
                d.e.addView(m);
                d.X.Q(d.e);
                d.X.i0 = true;
            }
            SecretMediaViewer.d().h(messageObject, this.a.fb, Eb, Db);
            return;
        }
        if (k97.I2(messageObject.F0()) && k97.j1(messageObject.F0()) != null) {
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(k97.j1(messageObject.F0()));
            gw1 gw1Var2 = this.a;
            t04 t04Var = new t04(gw1Var2, gw1Var2.getParentActivity(), this.a.Da, arrayList3);
            boolean X7 = this.a.X7();
            t04Var.g0 = X7;
            t04Var.h = X7;
            this.a.showDialog(t04Var);
            return;
        }
        if (k97.k1(messageObject.k) != null) {
            icb icbVar = new icb(this.a.getParentActivity(), this.a, k97.k1(messageObject.k), null, (this.a.d1.getVisibility() == 0 || !((chat = this.a.e) == null || se2.t(chat))) ? null : this.a.a0, this.a.Da);
            boolean X72 = this.a.X7();
            icbVar.g0 = X72;
            icbVar.h = X72;
            this.a.showDialog(icbVar);
            return;
        }
        if (k97.L4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.a5()) || k97.u3(messageObject.k))) {
            if (messageObject.r4()) {
                if (k97.u3(messageObject.k) || k97.S3(messageObject.k)) {
                    byte b3 = 1;
                    this.a.Y9(messageObject, true, false);
                    if (messageObject.T0 != null) {
                        p11 p11Var2 = this.a.yc;
                        if (p11Var2 != null) {
                            p11Var2.a(true);
                        }
                        this.a.yc = qd2Var.getMessageObject() != null ? new jv1(this, qd2Var, b3) : null;
                        Activity parentActivity2 = this.a.getParentActivity();
                        Uri parse = Uri.parse(messageObject.T0);
                        gw1 gw1Var3 = this.a;
                        q11.t(parentActivity2, parse, true, false, false, gw1Var3.yc, null, false, gw1Var3.getMessagesController().n4.L2.f, false, false);
                        return;
                    }
                    return;
                }
                if (k97.L4(messageObject.k)) {
                    this.a.Y9(messageObject, true, false);
                }
            }
            if (messageObject.M0() > 0.0d && messageObject.h2() > 0 && !messageObject.j3) {
                messageObject.c0 = (float) (messageObject.h2() / messageObject.M0());
            }
            if (!this.a.wa(qd2Var, messageObject) || (y02Var = this.a.c4) == null) {
                return;
            }
            y02Var.a(messageObject, "open_media", kd4.f(messageObject), null, false);
            return;
        }
        int i6 = messageObject.D;
        if (i6 == 3) {
            this.a.Eb(messageObject, true);
            try {
                String str2 = messageObject.k.attachPath;
                File file2 = (str2 == null || str2.length() == 0) ? null : new File(messageObject.k.attachPath);
                if (file2 == null || !file2.exists()) {
                    df4 fileLoader = this.a.getFileLoader();
                    TLRPC.Message message3 = messageObject.k;
                    fileLoader.getClass();
                    file2 = df4.O(message3, false, true);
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
                if4.g(e, true);
                this.a.F4(messageObject);
                return;
            }
        }
        if (i6 == 4) {
            if (ul.J1(this.a)) {
                boolean D3 = messageObject.D3();
                gw1 gw1Var4 = this.a;
                if (!D3) {
                    lh6 lh6Var = new lh6(gw1Var4.h == null ? 3 : 0);
                    lh6Var.M0 = this.a;
                    lh6Var.G0(messageObject);
                    this.a.presentFragment(lh6Var);
                    return;
                }
                TLRPC.Chat chat2 = gw1Var4.e;
                if (chat2 != null && !se2.n(chat2) && !this.a.e.megagroup) {
                    i4 = 6;
                }
                lh6 lh6Var2 = new lh6(i4);
                lh6Var2.M0 = this.a;
                lh6Var2.G0(messageObject);
                this.a.presentFragment(lh6Var2);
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
                df4 fileLoader2 = this.a.getFileLoader();
                TLRPC.Message message4 = messageObject.k;
                fileLoader2.getClass();
                z3 = true;
                File O = df4.O(message4, false, true);
                if (O.exists()) {
                    file = O;
                }
            } else {
                z3 = true;
            }
            rvb u = svb.u(file, messageObject.J0(), null, z3);
            gw1 gw1Var5 = this.a;
            if (u != null) {
                gw1Var5.presentFragment(new jyb(u));
                return;
            }
            gw1Var5.N4 = -1;
        }
        if (messageObject.x()) {
            PhotoViewer r0 = PhotoViewer.r0();
            gw1 gw1Var6 = this.a;
            r0.T1(null, gw1Var6, gw1Var6.Da);
            PhotoViewer r02 = PhotoViewer.r0();
            gw1 gw1Var7 = this.a;
            if (messageObject.D != 0) {
                j = gw1Var7.l6;
                j2 = gw1Var7.d7;
                j3 = gw1Var7.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            k97Var = messageObject;
            r02.l1(k97Var, gw1Var7, j, j2, j3, this.a.fb);
            z2 = true;
        } else {
            k97Var = messageObject;
            z2 = false;
        }
        Pattern pattern = sp6.a;
        String R0 = k97Var.R0();
        if (!"md".equalsIgnoreCase(R0) && !"mkd".equalsIgnoreCase(R0) && !"mdwn".equalsIgnoreCase(R0) && !"mkdn".equalsIgnoreCase(R0) && !"mdown".equalsIgnoreCase(R0) && !"markdown".equalsIgnoreCase(R0)) {
            String u1 = k97Var.u1();
            if (u1 != null) {
                String lowerCase = u1.toLowerCase();
                if (!lowerCase.startsWith("text/markdown")) {
                    if (!lowerCase.startsWith("text/x-markdown")) {
                    }
                }
            }
            if (!sp6.g(k97Var)) {
                k97Var2 = k97Var;
                if (z2) {
                    try {
                        ul.t2(k97Var2, this.a.getParentActivity(), this.a.Da, false);
                        return;
                    } catch (Exception e2) {
                        if4.g(e2, true);
                        this.a.F4(k97Var2);
                        return;
                    }
                }
                return;
            }
        }
        k97Var2 = k97Var;
        gw1 gw1Var8 = this.a;
        if (gw1Var8.getParentActivity() != null) {
            wd wdVar = new wd(3, gw1Var8.Da, gw1Var8.getParentActivity());
            wdVar.setCanceledOnTouchOutside(false);
            boolean[] zArr = {false};
            wdVar.setOnCancelListener(new ip1(zArr, (byte) 0));
            wdVar.t(150L);
            new Thread(new ie7(gw1Var8, k97Var2, wdVar, zArr, (byte) 29)).start();
        }
        z2 = true;
        if (z2) {
        }
    }

    @Override // kd2
    public final void p1(h97 h97Var) {
        StaticLayout staticLayout = h97Var.e;
        if (staticLayout == null || staticLayout.getText() == null) {
            return;
        }
        String charSequence = h97Var.e.getText().toString();
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new em2(h97Var.L, charSequence, false), 0, spannableString.length(), 33);
        ul.g(spannableString);
        h41.b0(this.a).i(fg6.M0(2131751980, null)).j();
    }

    @Override // kd2
    public final void q() {
        this.a.Ec();
    }

    @Override // kd2
    public final void q0() {
        qd2 qd2Var;
        k97 messageObject;
        ym m;
        gw1 gw1Var = this.a;
        if (gw1Var.A3 || fma.v0 || gw1Var.A0 == null || gw1Var.getParentActivity() == null || gw1Var.fragmentView == null) {
            return;
        }
        uk5 uk5Var = gw1Var.I2;
        if (uk5Var == null) {
            int indexOfChild = gw1Var.m1.indexOfChild(gw1Var.U);
            if (indexOfChild == -1) {
                return;
            }
            uk5 x4 = gw1Var.x4(250.0f, 3, indexOfChild + 1, false);
            gw1Var.I2 = x4;
            x4.d = 10000L;
            x4.m(gw1Var.getParentActivity().getResources().getDrawable(R.drawable.tooltip_sound).mutate());
            gw1Var.I2.u(fg6.M0(2131753747, null));
        } else if (uk5Var.W) {
            return;
        }
        int childCount = gw1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = gw1Var.A0.getChildAt(i);
            if ((childAt instanceof qd2) && (messageObject = (qd2Var = (qd2) childAt).getMessageObject()) != null && k97.L4(messageObject.k) && (m = qd2Var.getPhotoImage().m()) != null && m.o() >= 3000 && !gw1Var.I2.W) {
                ImageReceiver photoImage = qd2Var.getPhotoImage();
                float w7 = gw1Var.w7(qd2Var, photoImage.M0);
                float f = photoImage.O0;
                View view = (View) qd2Var.getParent();
                float w72 = gw1Var.w7(qd2Var, -qd2Var.getTop());
                if (w7 <= ul.M(80.0f)) {
                    continue;
                } else if ((w7 + f) - w72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                    gw1Var.fc = qd2Var;
                    uk5 uk5Var2 = gw1Var.I2;
                    uk5Var2.r0 = new no1(gw1Var, (byte) 10);
                    uk5Var2.x(gw1Var.v7(qd2Var, qd2Var.getNoSoundIconCenterX()), w7, true);
                    fma.C(true);
                    return;
                }
            }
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
    
        if (se2.p0(r5.e) == false) goto L183;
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
    @Override // kd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r0(qd2 qd2Var, TLRPC.PollAnswer pollAnswer) {
        fp8 fp8Var;
        TLRPC.PollAnswer pollAnswer2;
        fp8 fp8Var2;
        gw1 gw1Var;
        bp8 bp8Var;
        k97 k97Var;
        bp8 bp8Var2;
        boolean z;
        boolean z2;
        om1 om1Var;
        k97 k97Var2;
        gw1 gw1Var2;
        sy5 sy5Var;
        ArrayList arrayList;
        fp8 fp8Var3;
        int size;
        int i;
        ViewGroup viewGroup;
        fp8 fp8Var4;
        boolean z3;
        TLRPC.User user;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll;
        boolean z4;
        byte[] bArr;
        bp8 bp8Var3;
        TLRPC.PollAnswerVoters pollAnswerVoters;
        boolean z5;
        fp8 fp8Var5;
        ArrayList arrayList2;
        byte[] bArr2;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll2;
        TLRPC.PollAnswer pollAnswer3;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll3;
        String str;
        boolean z6;
        ArrayList<TLRPC.PollAnswerVoters> arrayList3;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll4;
        gw1 gw1Var3 = this.a;
        if (gw1Var3.getParentActivity() != null && gw1Var3.getParentActivity() != null) {
            uk5 uk5Var = gw1Var3.M1;
            if (uk5Var != null && uk5Var.W) {
                uk5Var.f(true);
            }
            eu1 eu1Var = gw1Var3.Q1;
            if (eu1Var != null && eu1Var.W) {
                eu1Var.f(true);
            }
            k97 primaryMessageObject = qd2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia n1 = k97.n1(primaryMessageObject);
            if (primaryMessageObject != null && (n1 instanceof TLRPC.TL_messageMediaPoll)) {
                gw1Var3.v5 = primaryMessageObject;
                gw1Var3.w5 = null;
                fp8 fp8Var6 = new fp8(gw1Var3.getParentActivity(), gw1Var3.getResourceProvider());
                byte[] bArr3 = pollAnswer.option;
                fp8Var6.M = qd2Var;
                fp8Var6.Q = bArr3;
                k97 messageObject = qd2Var.getMessageObject();
                fp8Var6.I = messageObject;
                fp8Var6.J = messageObject != null && messageObject.P3();
                qd2 qd2Var2 = fp8Var6.M;
                bp8 bp8Var4 = fp8Var6.d;
                if (qd2Var2 != null) {
                    fp8Var6.N = gw1Var3.R9 - ul.M(4.0f);
                    fp8Var6.O = qd2Var.h;
                    if (qd2Var.getParent() instanceof View) {
                        View view = (View) qd2Var.getParent();
                        fp8Var6.N = view.getY() + fp8Var6.N;
                        fp8Var6.O = view.getY() + fp8Var6.O;
                    }
                    int width = fp8Var6.M.getWidth();
                    int height = fp8Var6.M.getHeight();
                    fp8Var6.M.getHeight();
                    dp8 dp8Var = new dp8(fp8Var6, fp8Var6.getContext(), uic.t0, fp8Var6.M.getResourcesProvider(), bArr3, width, height);
                    fp8Var = fp8Var6;
                    fp8Var.K = dp8Var;
                    fp8Var.M.r0(dp8Var);
                    fp8Var.K.s0(fp8Var.M);
                    fp8Var.K.setDelegate(new lff((byte) 23));
                    dp8 dp8Var2 = fp8Var.K;
                    k97 k97Var3 = fp8Var.I;
                    f97 currentMessagesGroup = fp8Var.M.getCurrentMessagesGroup();
                    qd2 qd2Var3 = fp8Var.M;
                    dp8Var2.w3(k97Var3, currentMessagesGroup, qd2Var3.F, qd2Var3.E, qd2Var3.G, false);
                    dp8 dp8Var3 = fp8Var.K;
                    dp8Var3.g6 = bArr3;
                    bp8Var4.addView(dp8Var3, new FrameLayout.LayoutParams(fp8Var.M.getWidth(), height, 51));
                    ep8 ep8Var = new ep8(fp8Var.getContext(), uic.t0, fp8Var.M.getResourcesProvider(), width, height, (byte) 0);
                    fp8Var.L = ep8Var;
                    fp8Var.M.t0(ep8Var);
                    fp8Var.M.r0(fp8Var.L);
                    fp8Var.L.s0(fp8Var.M);
                    fp8Var.L.setDelegate(new lcf((byte) 23));
                    ep8 ep8Var2 = fp8Var.L;
                    k97 k97Var4 = fp8Var.I;
                    f97 currentMessagesGroup2 = fp8Var.M.getCurrentMessagesGroup();
                    qd2 qd2Var4 = fp8Var.M;
                    ep8Var2.w3(k97Var4, currentMessagesGroup2, qd2Var4.F, qd2Var4.E, qd2Var4.G, false);
                    bp8Var4.addView(fp8Var.L, new FrameLayout.LayoutParams(fp8Var.M.getWidth(), height, 51));
                } else {
                    fp8Var = fp8Var6;
                }
                os1 os1Var = fp8Var.f;
                os1Var.bringToFront();
                bp8 bp8Var5 = fp8Var.e;
                bp8Var5.bringToFront();
                fp8Var.n.bringToFront();
                os1Var.w(false);
                Activity activity = fp8Var.a;
                View view2 = new View(activity);
                nvb nvbVar = fp8Var.b;
                sy5 J = sy5.J(bp8Var4, nvbVar, view2, true);
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll5 = (TLRPC.TL_messageMediaPoll) k97.n1(fp8Var.I);
                fp8Var.W = k97.W4(tL_messageMediaPoll5);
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
                nm0 nm0Var = fp8Var.H;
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
                        bp8Var3 = bp8Var4;
                        pollAnswerVoters = null;
                        z5 = false;
                    } else {
                        int size2 = arrayList3.size();
                        z4 = z8;
                        int i3 = 0;
                        z5 = false;
                        TLRPC.PollAnswerVoters pollAnswerVoters2 = null;
                        bp8 bp8Var6 = bp8Var4;
                        while (i3 < size2) {
                            TLRPC.PollAnswerVoters pollAnswerVoters3 = arrayList3.get(i3);
                            int i4 = i3 + 1;
                            TLRPC.PollAnswerVoters pollAnswerVoters4 = pollAnswerVoters3;
                            bp8 bp8Var7 = bp8Var6;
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
                            bp8Var6 = bp8Var7;
                            i3 = i4;
                            bArr3 = bArr4;
                            tL_messageMediaPoll5 = tL_messageMediaPoll4;
                        }
                        tL_messageMediaPoll = tL_messageMediaPoll5;
                        bArr = bArr3;
                        bp8Var3 = bp8Var6;
                        pollAnswerVoters = pollAnswerVoters2;
                    }
                    if (pollAnswerVoters == null || pollAnswerVoters.voters <= 0 || !k97.A(tL_messageMediaPoll)) {
                        fp8Var5 = fp8Var;
                        arrayList2 = arrayList4;
                        k97Var = primaryMessageObject;
                        bp8Var = bp8Var3;
                        bArr2 = bArr;
                        tL_messageMediaPoll2 = tL_messageMediaPoll;
                    } else {
                        rc9 rc9Var = new rc9(gw1Var3.getCurrentAccount(), nvbVar, activity);
                        sy5 M = J.M();
                        M.W(svb.r1(0.06f, svb.w0(svb.E8, nvbVar)));
                        dm0 k = c2e.k(nvbVar);
                        View view3 = M.I;
                        byte b = 0;
                        if (view3 != null) {
                            lm0 c = nm0Var.c(view3, null, false);
                            c.q(k);
                            view3.setBackground(c);
                        }
                        M.b(R.drawable.ic_ab_back, fg6.M0(2131753741, null), new uo1(J, b), false);
                        M.k();
                        fp8Var5 = fp8Var;
                        k97Var = primaryMessageObject;
                        arrayList2 = arrayList4;
                        bp8Var = bp8Var3;
                        byte[] bArr5 = bArr;
                        tL_messageMediaPoll2 = tL_messageMediaPoll;
                        View a = rc9Var.a(gw1Var3, k97.B0(fp8Var.I.k), fp8Var.I.f1(), bArr5, pollAnswerVoters.voters, new j75(fp8Var, gw1Var3, (byte) 20));
                        gw1Var3 = gw1Var3;
                        bArr2 = bArr5;
                        M.q(a);
                        rc9Var.setMinimumHeight(ul.M(48.0f));
                        rc9Var.setText(fg6.G(pollAnswerVoters.voters, "PollVotesCount", new Object[0]));
                        rc9Var.a.d(pollAnswerVoters.recent_voters, false);
                        rc9Var.setLayoutParams(n0f.o(-1, 48));
                        int i8 = svb.I5;
                        kg0 Y = svb.Y(svb.x0(null, i8, false), 12, 0);
                        mwb M2 = qwb.M(i8);
                        rc9Var.setBackground(Y);
                        qwb.j(rc9Var, Y, null, M2, null);
                        rc9Var.setOnClickListener(new hy5(J, M, (byte) 25));
                        J.q(rc9Var);
                        J.k();
                    }
                    if (!z7) {
                        fp8Var2 = fp8Var5;
                        gw1Var = gw1Var3;
                        pollAnswer3 = pollAnswer2;
                    } else if (z5) {
                        CharSequence M0 = fg6.M0(2131743421, null);
                        fp8Var2 = fp8Var5;
                        TLRPC.PollAnswer pollAnswer6 = pollAnswer2;
                        Runnable xo8Var = new xo8(fp8Var2, z4, gw1Var3, arrayList2, pollAnswer6);
                        gw1Var = gw1Var3;
                        pollAnswer3 = pollAnswer6;
                        J.b(R.drawable.msg_unvote, M0, xo8Var, false);
                    } else {
                        fp8Var2 = fp8Var5;
                        gw1Var = gw1Var3;
                        pollAnswer3 = pollAnswer2;
                        boolean z9 = z4;
                        if (jp8.a(fp8Var2.I) == 0) {
                            J.b(R.drawable.msg_select, fg6.M0(2131746831, null), new xo8(fp8Var2, z9, pollAnswer3, gw1Var, arrayList2), false);
                        }
                    }
                    byte b2 = 9;
                    if (gw1Var.N4()) {
                        J.b(R.drawable.menu_reply, fg6.M0(2131746845, null), new ic8(fp8Var2, gw1Var, pollAnswer3, b2), false);
                    }
                    if (k97.B0(fp8Var2.I.k) >= 0 || pollAnswer3.option == null) {
                        tL_messageMediaPoll3 = tL_messageMediaPoll2;
                        str = null;
                        z6 = false;
                    } else {
                        qh7 s1 = qh7.s1(fp8Var2.I.K1);
                        tL_messageMediaPoll3 = tL_messageMediaPoll2;
                        String q = ai3.q(s1.b2(k97.B0(fp8Var2.I.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(s1.P2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-k97.B0(fp8Var2.I.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(fp8Var2.I.f1());
                        sb.append("?option=");
                        sb.append(new String(Base64.encode(pollAnswer3.option, 9)));
                        str = null;
                        z6 = false;
                        J.b(R.drawable.msg_link, fg6.M0(2131751720, null), new yo8(fp8Var2, sb.toString(), false ? 1 : 0), false);
                    }
                    J.b(R.drawable.msg_copy, fg6.M0(2131751725, str), new yo8(fp8Var2, pollAnswer3, (byte) 1), z6);
                    TLRPC.Peer peer = pollAnswer3.added_by;
                    if (peer != null) {
                        long n = ai3.n(peer);
                        long e = uic.h(fp8Var2.I.K1).e();
                        gw1 gw1Var4 = gw1Var;
                        long currentTime = ConnectionsManager.getInstance(fp8Var2.I.K1).getCurrentTime();
                        long g = qh7.s1(fp8Var2.I.K1).n4.X.g(TimeUnit.SECONDS) + pollAnswer3.date;
                        if (!k97.m3(fp8Var2.I.k)) {
                            TLRPC.Poll poll2 = tL_messageMediaPoll3.poll;
                            if (!poll2.closed && (poll2.creator || (n == e && currentTime < g))) {
                                J.b(R.drawable.msg_delete, fg6.M0(2131751556, null), new yo8(fp8Var2, bArr2, (byte) 2), true);
                            }
                        }
                        J.k();
                        TLObject b22 = qh7.s1(fp8Var2.I.K1).b2(n);
                        SpannableStringBuilder T2 = ul.T2(fg6.V(null, null, 2131746856, ai3.t(b22), fg6.x(pollAnswer3.date, true)));
                        gw1Var = gw1Var4;
                        qu6 qu6Var = new qu6((Object) fp8Var2, n, (Object) gw1Var, (byte) 23);
                        Context context = J.e;
                        FrameLayout frameLayout = new FrameLayout(context);
                        int i9 = svb.i6;
                        nvb nvbVar2 = J.d;
                        kg0 Y2 = svb.Y(svb.w0(i9, nvbVar2), 0, 12);
                        mwb M3 = qwb.M(i9);
                        frameLayout.setBackground(Y2);
                        qwb.j(frameLayout, Y2, null, M3, nvbVar2);
                        gf0 gf0Var = new gf0(context);
                        gf0Var.setRoundRadius(ul.M(17.0f));
                        uc0 uc0Var = new uc0((nvb) null);
                        uc0Var.k(b22);
                        gf0Var.g(b22, uc0Var);
                        frameLayout.addView(gf0Var, n0f.d(34, 34.0f, 51, 13.0f, 11.0f, 0.0f, 11.0f));
                        TextView textView = new TextView(context);
                        qwb.X(textView, svb.j5, nvbVar2);
                        textView.setTextSize(1, 14.0f);
                        textView.setText(T2);
                        textView.setMaxWidth(ul.M(150.0f));
                        textView.setLineSpacing(ul.M(3.0f), 1.0f);
                        frameLayout.addView(textView, n0f.d(-2, -2.0f, 55, 59.0f, 8.0f, 16.0f, 0.0f));
                        frameLayout.setOnClickListener(new hy5(J, qu6Var, (byte) 0));
                        J.r(frameLayout, n0f.o(-1, -2));
                    }
                } else {
                    fp8Var2 = fp8Var;
                    gw1Var = gw1Var3;
                    bp8Var = bp8Var4;
                    k97Var = primaryMessageObject;
                }
                J.W(svb.r1(0.06f, svb.w0(svb.E8, nvbVar)));
                J.T(nm0Var, c2e.k(nvbVar), false);
                J.b0();
                ViewGroup viewGroup2 = J.H;
                fp8Var2.S = viewGroup2;
                viewGroup2.setPivotX(0.0f);
                fp8Var2.S.setPivotY(0.0f);
                bp8Var5.addView(fp8Var2.S, n0f.e(-2, -2, 51));
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                gw1Var.I6(k97Var, arrayList7, arrayList8, arrayList9);
                om1 om1Var2 = new om1(gw1Var, (byte) 10);
                k97 k97Var5 = fp8Var2.I;
                ArrayList arrayList10 = gw1Var.getMediaDataController().n;
                boolean z10 = (gw1Var.z() || gw1Var.W7() || gw1Var.f != null || !k97Var5.x2() || (se2.T(gw1Var.e) && !gw1Var.e.megagroup) || se2.p0(gw1Var.e) || arrayList10.isEmpty() || !k97Var5.k.reactions.can_see_list || k97Var5.l4()) ? false : true;
                if (k97Var5.l3()) {
                    bp8Var2 = bp8Var5;
                    TLRPC.ChatFull N0 = gw1Var.getMessagesController().N0(-k97Var5.a1());
                    if (N0 != null) {
                        if (!gw1Var.z()) {
                            if (gw1Var.g4 != 5) {
                                if (!gw1Var.W7()) {
                                    if (k97Var5.d4()) {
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
                    bp8Var2 = bp8Var5;
                    if (!k97Var5.l4() && gw1Var.g4 != 5 && !gw1Var.z() && !gw1Var.W7() && k97Var5.d4()) {
                        if ((r8 = gw1Var.s8) != null) {
                        }
                    }
                    z = false;
                }
                boolean z11 = z;
                boolean z12 = (z10 || gw1Var.W7() || gw1Var.e == null || !k97Var5.P3() || !k97Var5.q4() || k97Var5.Z2() || k97Var5.o4() || k97Var5.n4() || k97Var5.k.media_unread || k97Var5.F4() || ConnectionsManager.getInstance(gw1Var.getCurrentAccount()).getCurrentTime() - k97Var5.k.date >= gw1Var.getMessagesController().n4.Z0.f() || (!se2.n0(gw1Var.e) && se2.T(gw1Var.e)) || (chatFull = gw1Var.s8) == null || chatFull.participants_count > gw1Var.getMessagesController().n4.Y0.f() || (k97Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || gw1Var.g4 == 3 || !k97Var5.z() || se2.p0(gw1Var.e)) ? false : true;
                if (gw1Var.e != null && !k97Var5.O3() && se2.p0(gw1Var.e) && se2.A(gw1Var.getCurrentAccount(), gw1Var.e, 24)) {
                    long j = gw1Var.e.linked_monoforum_id;
                    k97Var5.a1();
                }
                if (!z10 && gw1Var.e == null && gw1Var.h == null && (user = gw1Var.f) != null && !ijc.D(user) && !ijc.B(gw1Var.f) && !ijc.u(gw1Var.f)) {
                    TLRPC.User user2 = gw1Var.f;
                    if (!user2.bot && !ijc.C(user2.id) && (((userFull = gw1Var.t8) == null || !userFull.read_dates_private) && !gw1Var.W7() && k97Var5.P3() && k97Var5.q4() && !k97Var5.Z2() && !k97Var5.o4() && !k97Var5.n4() && !k97Var5.k.media_unread && !k97Var5.F4() && gw1Var.getConnectionsManager().getCurrentTime() - k97Var5.k.date < gw1Var.getMessagesController().n4.a1.f() && !(k97Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                        z2 = true;
                        TLRPC.User user3 = gw1Var.f;
                        boolean z13 = ((user3 == null && (ijc.B(user3) || ijc.u(gw1Var.f))) || gw1Var.W7() || !k97Var5.Y2() || (k97Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                        sy5 J2 = sy5.J(bp8Var, gw1Var.getResourceProvider(), null, !z10 || z12);
                        if (z12) {
                            om1Var = om1Var2;
                            k97Var2 = k97Var5;
                            gw1Var2 = gw1Var;
                            sy5Var = J2;
                            arrayList = arrayList9;
                            fp8Var3 = fp8Var2;
                            if (z2) {
                                sy5Var.r(new oa7(fp8Var3.getContext(), 0, k97Var2, new vo8(fp8Var3, (byte) 1), fp8Var3.b), n0f.o(-1, 36));
                                sy5Var.k();
                            } else if (z13) {
                                sy5Var.r(new oa7(fp8Var3.getContext(), 1, k97Var2, new vo8(fp8Var3, (byte) 2), fp8Var3.b), n0f.o(-1, 36));
                                sy5Var.k();
                            }
                        } else {
                            ua7 ua7Var = new ua7(fp8Var2.getContext(), gw1Var.getCurrentAccount(), k97Var5, gw1Var.e);
                            FrameLayout frameLayout2 = new FrameLayout(fp8Var2.getContext());
                            frameLayout2.addView(ua7Var, n0f.c(36.0f, -1));
                            sy5 M4 = J2.M();
                            c8 c8Var = new c8(0, fp8Var2.b, fp8Var2.getContext(), true, false);
                            c8Var.setItemHeight(44);
                            c8Var.k(fg6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                            fp8 fp8Var7 = fp8Var2;
                            c8Var.getTextView().setPadding(fg6.a0 ? 0 : ul.M(40.0f), 0, fg6.a0 ? ul.M(40.0f) : 0, 0);
                            FrameLayout frameLayout3 = new FrameLayout(fp8Var7.getContext());
                            LinearLayout linearLayout = new LinearLayout(fp8Var7.getContext());
                            qwb.h(svb.G8, nvbVar, linearLayout);
                            linearLayout.setOrientation(1);
                            k97Var2 = k97Var5;
                            gw1Var2 = gw1Var;
                            ce9 a2 = ua7Var.a();
                            frameLayout3.addView(c8Var);
                            linearLayout.addView(frameLayout3);
                            linearLayout.addView(new l8(fp8Var7.getContext(), nvbVar), n0f.o(-1, 8));
                            frameLayout3.setOnClickListener(new zo8(J2, (byte) 0));
                            om1Var = om1Var2;
                            arrayList = arrayList9;
                            ap8 ap8Var = new ap8(fp8Var7, ua7Var, gw1Var2, a2, linearLayout, J2, M4);
                            sy5Var = J2;
                            fp8Var3 = fp8Var7;
                            ua7Var.setOnClickListener(ap8Var);
                            linearLayout.addView(a2, n0f.o(-1, -2));
                            M4.q(linearLayout);
                            sy5Var.q(frameLayout2);
                            sy5Var.k();
                        }
                        size = arrayList7.size();
                        i = 0;
                        while (i < size) {
                            sy5Var.b(((Integer) arrayList7.get(i)).intValue(), (CharSequence) arrayList8.get(i), new ta5((Object) fp8Var3, (Object) om1Var, ((Integer) arrayList.get(i)).intValue(), (byte) 26), false);
                            i++;
                            arrayList7 = arrayList7;
                        }
                        sy5Var.W(svb.r1(0.06f, svb.w0(svb.E8, nvbVar)));
                        sy5Var.T(nm0Var, c2e.k(nvbVar), false);
                        sy5Var.b0();
                        ViewGroup viewGroup3 = sy5Var.H;
                        fp8Var3.U = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        fp8Var3.U.setPivotY(0.0f);
                        ViewGroup viewGroup4 = bp8Var2;
                        viewGroup4.addView(fp8Var3.U, n0f.e(-2, -2, 51));
                        viewGroup = fp8Var3.U;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new z58(fp8Var3, (byte) 11));
                            fp8Var3.U.setOnTouchListener(new c7(fp8Var3, (byte) 14));
                        }
                        if (z11) {
                            fp8Var4 = fp8Var3;
                            z3 = true;
                        } else {
                            gw1 gw1Var5 = gw1Var2;
                            ib9 ib9Var = new ib9((gw1Var2.getUserConfig().e() > gw1Var2.a() ? 1 : (gw1Var2.getUserConfig().e() == gw1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, gw1Var2.getCurrentAccount(), fp8Var3.b, fp8Var3.getContext(), gw1Var5);
                            ib9Var.a = true;
                            ib9Var.setPadding(ul.M(4.0f) + (fg6.a0 ? 0 : 24), ul.M(4.0f), ul.M(4.0f) + (fg6.a0 ? 24 : 0), ul.M(22.0f));
                            fp8Var4 = fp8Var3;
                            k97 k97Var6 = k97Var2;
                            ib9Var.setDelegate(new z6d(fp8Var4, gw1Var5, k97Var6, ib9Var, false, (byte) 12));
                            fp8Var4.R = ib9Var;
                            viewGroup4.addView(ib9Var, n0f.e(-2, (int) ((ib9Var.getTopOffset() / ul.p) + 52.0f + 22.0f), 51));
                            TLRPC.ChatFull chatFull2 = gw1Var5.s8;
                            z3 = true;
                            ib9Var.m(k97Var6, chatFull2, true);
                            fp8Var4.R.setTransitionProgress(1.0f);
                        }
                        fp8Var4.e();
                        fp8Var4.f0 = new zu1(this, (byte) 0);
                        fp8Var4.show();
                        return z3;
                    }
                }
                z2 = false;
                TLRPC.User user32 = gw1Var.f;
                if (user32 == null) {
                }
                sy5 J22 = sy5.J(bp8Var, gw1Var.getResourceProvider(), null, !z10 || z12);
                if (z12) {
                }
                size = arrayList7.size();
                i = 0;
                while (i < size) {
                }
                sy5Var.W(svb.r1(0.06f, svb.w0(svb.E8, nvbVar)));
                sy5Var.T(nm0Var, c2e.k(nvbVar), false);
                sy5Var.b0();
                ViewGroup viewGroup32 = sy5Var.H;
                fp8Var3.U = viewGroup32;
                viewGroup32.setPivotX(0.0f);
                fp8Var3.U.setPivotY(0.0f);
                ViewGroup viewGroup42 = bp8Var2;
                viewGroup42.addView(fp8Var3.U, n0f.e(-2, -2, 51));
                viewGroup = fp8Var3.U;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z11) {
                }
                fp8Var4.e();
                fp8Var4.f0 = new zu1(this, (byte) 0);
                fp8Var4.show();
                return z3;
            }
        }
        return false;
    }

    @Override // kd2
    public final String t(long j) {
        TLRPC.Peer peer;
        String C0;
        gw1 gw1Var = this.a;
        if (!ijc.w(gw1Var.f)) {
            TLRPC.Chat chat = gw1Var.e;
            if (chat != null && !se2.V(chat) && (C0 = gw1Var.getMessagesController().C0(gw1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = gw1Var.r4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return fg6.M0(2131743619, null);
            }
        }
        return null;
    }

    @Override // kd2
    public final void t0(qd2 qd2Var, long j) {
        Bundle k = ez6.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, qd2Var.getMessageObject(), null)) {
            eVar.presentFragment(new gw1(k));
        }
    }

    @Override // kd2
    public final void t1(qd2 qd2Var, int i) {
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
        k97 messageObject = qd2Var.getMessageObject();
        File file = null;
        byte b = 1;
        if (i == 19) {
            p11 p11Var = this.a.yc;
            if (p11Var != null) {
                p11Var.a(true);
            }
            this.a.yc = qd2Var.getMessageObject() != null ? new jv1(this, qd2Var, (byte) 2) : null;
            gw1 gw1Var = this.a;
            final p11 p11Var2 = gw1Var.yc;
            final Activity parentActivity = gw1Var.getParentActivity();
            final nvb resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            p11Var2.d();
            p11Var2.b = new xn0(atomicBoolean, (byte) 0);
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
            final String b2 = bo0.b(messageObject);
            TLRPC.Chat M0 = qh7.s1(uic.t0).M0(Long.valueOf(-messageObject.a1()));
            final boolean z = M0 != null && se2.V(M0);
            final long j = messageObject.k.date * 1000;
            ro0.e(messageObject, new mkc(atomicBoolean, p11Var2, z, b2, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) { // from class: yn0
                public final /* synthetic */ AtomicBoolean a;
                public final /* synthetic */ p11 b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ String d;
                public final /* synthetic */ TLRPC.TL_messageMediaGiveaway e;
                public final /* synthetic */ Activity f;
                public final /* synthetic */ nvb g;

                {
                    this.e = tL_messageMediaGiveaway2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override // mkc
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
                    nvb nvbVar = this.g;
                    if (z2) {
                        bo0.d(z3, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, nvbVar);
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        bo0.e(z3, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, nvbVar);
                    }
                }
            }, new qn0(atomicBoolean, p11Var2, (byte) 0));
            return;
        }
        byte b3 = 21;
        if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z2 = j21.a;
            org.telegram.messenger.a.q();
            q11.u(this.a.getParentActivity(), j21.g);
            return;
        }
        if (i == 84) {
            this.a.Ka(qd2Var);
            return;
        }
        if (i == 80) {
            gw1 gw1Var2 = this.a;
            in inVar = rp8.H1;
            if (gw1Var2.getParentActivity() != null) {
                gw1Var2.showDialog(new rp8(gw1Var2.getContext(), gw1Var2.getCurrentAccount(), messageObject, gw1Var2.getResourceProvider()));
                return;
            }
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 == null || (webPage = messageMedia4.webpage) == null || webPage.cached_page == null) {
                return;
            }
            y02 y02Var = this.a.c4;
            if (y02Var != null) {
                String str = webPage.url;
                sd4 sd4Var = y02Var.n;
                long uptimeMillis = SystemClock.uptimeMillis();
                if (str == null || !str.equals(sd4Var.a) || uptimeMillis - sd4Var.b >= 1000) {
                    sd4Var.a = str;
                    sd4Var.b = uptimeMillis;
                    y02Var.a(messageObject, "open_iv", null, null, false);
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
                user2 = qh7.s1(i5).X1(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            gw1 gw1Var3 = this.a;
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
                gw1Var3.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File h1 = ul.h1();
                    h1.mkdirs();
                    file = new File(h1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                gw1Var3.showDialog(new ge8(gw1Var3, null, user2, null, file, ud8.i(str2, false), str4, str5, gw1Var3.Da));
                return;
            } catch (Exception e) {
                if4.g(e, true);
                return;
            }
        }
        if (i == 30) {
            this.a.presentFragment(new gw1(ez6.k(messageObject.k.media.user_id, "user_id")));
            return;
        }
        if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = qh7.s1(i4).X1(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.Z1)) {
                    f = messageObject.Z1.toString();
                } else if (TextUtils.isEmpty(user.phone)) {
                    String str6 = k97.o1(messageObject.k).phone_number;
                    f = !TextUtils.isEmpty(str6) ? ud8.g().f(str6) : fg6.M0(2131747507, null);
                } else {
                    f = pvb.k(new StringBuilder("+"), user.phone, ud8.g());
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", f);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new dw2(bundle2));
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
            p11 p11Var3 = this.a.yc;
            if (p11Var3 != null) {
                p11Var3.a(true);
            }
            this.a.yc = qd2Var.getMessageObject() != null ? new jv1(this, qd2Var, (byte) 3) : null;
            if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                String group = matcher.group(1);
                i2 = ((e) this.a).currentAccount;
                if (yw6.d0(i2).q0(group) == null) {
                    this.a.yc.d();
                    TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_inputStickerSetShortName.short_name = group;
                    tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                    i3 = ((e) this.a).currentAccount;
                    this.a.yc.b = new ne(this, ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getStickerSet, new w91(b, this, z3)), b3);
                    return;
                }
            }
            q11.t(this.a.getParentActivity(), Uri.parse(webPage2.url), true, true, false, this.a.yc, null, false, true, false, false);
            return;
        }
        if (messageObject.r4()) {
            this.a.Y9(messageObject, false, false);
            if (messageObject.T0 != null) {
                p11 p11Var4 = this.a.yc;
                if (p11Var4 != null) {
                    p11Var4.a(true);
                }
                this.a.yc = qd2Var.getMessageObject() != null ? new jv1(this, qd2Var, (byte) 4) : null;
                Activity parentActivity2 = this.a.getParentActivity();
                Uri parse = Uri.parse(messageObject.T0);
                gw1 gw1Var4 = this.a;
                q11.t(parentActivity2, parse, true, false, false, gw1Var4.yc, null, false, gw1Var4.getMessagesController().n4.L2.f, false, false);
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
                        storyItem.dialogId = ai3.n(tL_webPageAttributeStory.peer);
                        tL_webPageAttributeStory.storyItem.messageId = messageObject.f1();
                        tL_webPageAttributeStory.storyItem.messageType = 1;
                        this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, deb.a(this.a.A0));
                        return;
                    }
                }
            }
            if (this.a.ta(webPage3.url, qd2Var, null, messageObject.f1(), 2)) {
                return;
            }
            p11 p11Var5 = this.a.yc;
            if (p11Var5 != null) {
                p11Var5.a(true);
            }
            this.a.yc = qd2Var.getMessageObject() != null ? new jv1(this, qd2Var, b4) : null;
            q11.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.yc, null, false, true, false, false);
        }
    }

    @Override // kd2
    public final void u(qd2 qd2Var, float f, float f2) {
        gw1 gw1Var = this.a;
        gw1Var.Y5(qd2Var, false, false, f, f2, true, false, false);
        gw1Var.A0.getClass();
        gw1Var.Gc(RecyclerView.S(qd2Var));
    }

    @Override // kd2
    public final void u1(qd2 qd2Var, boolean z, boolean z2) {
        e(qd2Var, z, false, z2);
    }

    @Override // kd2
    public final boolean v0(qd2 qd2Var) {
        int i;
        k97 messageObject;
        TLRPC.Message message;
        if (qd2Var == null) {
            return false;
        }
        gw1 gw1Var = this.a;
        if (gw1Var.getParentActivity() == null) {
            return false;
        }
        i = ((e) gw1Var).currentAccount;
        if (!qh7.s1(i).E4() || (messageObject = qd2Var.getMessageObject()) == null || (message = messageObject.k) == null || message.rich_message == null) {
            return false;
        }
        if (!messageObject.L2 || message.translatedRichMessage == null) {
            return messageObject.u(gw1Var.e);
        }
        return false;
    }

    @Override // kd2
    public final void v1(k97 k97Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            gw1 gw1Var = this.a;
            rx3.D0(gw1Var, k97Var, gw1Var.fb, str2, str3, str4, str, i, i2, -1, gw1Var.X7());
        } catch (Throwable th) {
            if4.g(th, true);
        }
    }

    @Override // kd2
    public final void w1(qd2 qd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        boolean z2 = (z || !q11.j(str, false, false)) ? z : true;
        gw1 gw1Var = this.a;
        y02 y02Var = gw1Var.c4;
        if (y02Var != null) {
            y02Var.b(qd2Var.getMessageObject(), str);
        }
        p11 p11Var = gw1Var.yc;
        if (p11Var != null) {
            p11Var.a(true);
        }
        gw1Var.yc = qd2Var.getMessageObject() == null ? null : new mv1(this, qd2Var);
        if (z2 || q11.g(parse, false, null)) {
            q11.t(gw1Var.getParentActivity(), parse, true, true, false, gw1Var.yc, null, false, true, false, false);
        } else {
            xj.o0(gw1Var, str, true, true, true, !z2, gw1Var.yc, webPage, gw1Var.Da);
        }
    }

    @Override // kd2
    public final boolean x0(long j) {
        TLRPC.ChatFull N0;
        gw1 gw1Var = this.a;
        TLRPC.Chat chat = gw1Var.e;
        if (chat == null || se2.V(chat)) {
            return false;
        }
        qh7 messagesController = gw1Var.getMessagesController();
        long j2 = gw1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && M0 != null && M0.creator) {
            return true;
        }
        qm6 qm6Var = (qm6) messagesController.s1.f(j2);
        if (qm6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) qm6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override // kd2
    public final void x1(qd2 qd2Var) {
        k97 messageObject = qd2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override // kd2
    public final boolean y1() {
        gw1 gw1Var = this.a;
        return gw1Var.m1.getKeyboardHeight() + gw1Var.Na >= ul.M(20.0f);
    }

    @Override // kd2
    public final void z(qd2 qd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        sr5 b;
        String str2;
        boolean isEmpty = TextUtils.isEmpty(str);
        gw1 gw1Var = this.a;
        if (!isEmpty) {
            q11.u(gw1Var.getParentActivity(), "https://" + gw1Var.getMessagesController().P2 + "/nft/" + str);
            return;
        }
        i = ((e) gw1Var).currentAccount;
        gs8 gs8Var = new gs8(gw1Var, i, user, null, null, gw1Var.Da);
        qd2Var.getLocationOnScreen(new int[2]);
        gs8Var.m2 = qd2Var.getNameStatusX();
        gs8Var.n2 = qd2Var.getNameStatusY();
        gs8Var.q2 = qd2Var.getScaleX();
        gs8Var.o2 = qd2Var.getLeft();
        gs8Var.p2 = qd2Var.getTop();
        gs8Var.r2 = qd2Var;
        int f = ijc.f(user);
        if (f < 7) {
            gs8Var.l2 = Integer.valueOf(gw1Var.getThemedColor(svb.r8[f]));
        } else {
            i2 = ((e) gw1Var).currentAccount;
            hh7 hh7Var = qh7.s1(i2).H3;
            gh7 d = hh7Var != null ? hh7Var.d(f) : null;
            gs8Var.l2 = d != null ? Integer.valueOf(d.f()) : null;
        }
        hm hmVar = qd2Var.Fa;
        if (hmVar != null && (hmVar.f[0] instanceof jm)) {
            gs8Var.q2 *= 0.95f;
            if (document != null) {
                gf0 gf0Var = new gf0(gw1Var.getParentActivity());
                xnb d2 = sr3.d(document.thumbs, svb.m6, 0.2f, false);
                TLRPC.PhotoSize x = df4.x(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = sr5.b(document);
                    if (d2 != null) {
                        d2.e = 512;
                        d2.f = 512;
                    }
                    str2 = "160_160_g";
                } else {
                    if (d2 != null && k97.L2(document, false)) {
                        d2.e = 512;
                        d2.f = 512;
                    }
                    b = sr5.b(document);
                    str2 = "160_160";
                }
                sr5 sr5Var = b;
                String str3 = str2;
                gf0Var.setLayerNum(7);
                gf0Var.setRoundRadius(ul.M(4.0f));
                gf0Var.k(sr5Var, str3, sr5.c(x, document), "140_140", d2, document);
                if (k97.C4(document)) {
                    Integer num = gs8Var.l2;
                    gf0Var.setColorFilter(new PorterDuffColorFilter(num != null ? num.intValue() : gw1Var.getThemedColor(svb.v6), PorterDuff.Mode.SRC_IN));
                    gs8Var.t2 = k97.j1(document);
                } else {
                    gs8Var.t2 = k97.j1(document);
                }
                gs8Var.s2 = gf0Var;
                gs8Var.v2 = true;
            }
        }
        gw1Var.showDialog(gs8Var);
    }

    @Override // kd2
    public final void z0(qd2 qd2Var, boolean z) {
        e(qd2Var, z, true, false);
    }
}
