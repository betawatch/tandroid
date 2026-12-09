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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class uv1 implements pd2 {
    public final /* synthetic */ kw1 a;

    public uv1(kw1 kw1Var) {
        this.a = kw1Var;
    }

    @Override // pd2
    public final void A1(vd2 vd2Var, qr0 qr0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        pa7 messageObject = vd2Var.getMessageObject();
        if (messageObject == null || (message = messageObject.k) == null) {
            return;
        }
        byte b = qr0Var.a;
        byte b2 = 4;
        kw1 kw1Var = this.a;
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    kw1Var.Y5(vd2Var, true, false, vd2Var.getLastTouchX(), vd2Var.getLastTouchY(), true, false, true);
                    return;
                } else {
                    if (b == 4) {
                        kw1Var.g2.k(messageObject.Z1(), true);
                        return;
                    }
                    return;
                }
            }
            if (message.suggested_post != null) {
                i = ((e) kw1Var).currentAccount;
                boolean A = we2.A(i, kw1Var.e, 24);
                if (A) {
                    i2 = ((e) kw1Var).currentAccount;
                    we2.A(i2, kw1Var.e, 5);
                }
                fh fhVar = new fh((Object) this, (Object) message, A, (Object) messageObject, (byte) 6);
                TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                kw1Var.s5(fhVar, ik.m(suggestedPost != null ? suggestedPost.price : null), !A);
                return;
            }
            return;
        }
        long n = gi3.n(message.from_id);
        y0 y0Var = new y0(this, message, (byte) 29);
        Pattern pattern = dk.a;
        Activity parentActivity = kw1Var.getParentActivity();
        byte b3 = 0;
        ie ieVar = new ie(0, null, parentActivity);
        String M0 = kh6.M0(2131743973, null);
        de deVar = ieVar.a;
        deVar.S = M0;
        deVar.U = bm.V2(kh6.a0(null, null, 2131743972, xi7.s1(njc.t0).A1(n, false)));
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        frameLayout.setClipChildren(false);
        EditText editText = new EditText(parentActivity);
        lxb.X(editText, nwb.G6, null);
        editText.setHint(kh6.M0(2131743971, null));
        lxb.D(editText, nwb.H6, null);
        editText.setTextSize(1, 16.0f);
        editText.setBackground(nwb.T(parentActivity));
        editText.setMaxLines(4);
        editText.setRawInputType(147457);
        editText.setImeOptions(6);
        editText.setFilters(new InputFilter[]{new uj(parentActivity)});
        editText.setPadding(kh6.a0 ? bm.M(24.0f) : 0, bm.M(8.0f), kh6.a0 ? 0 : bm.M(24.0f), bm.M(8.0f));
        editText.setSelection(editText.getText().toString().length());
        ieVar.n(frameLayout);
        ieVar.j(kh6.M0(2131751562, null), new o(y0Var, editText, b2));
        ieVar.g(kh6.M0(2131752563, null), null);
        deVar.O = new rf(editText, b3);
        frameLayout.addView(editText, k1f.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
        editText.requestFocus();
        bm.g3(new c1(editText, (byte) 13), 100L);
        kw1Var.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            lxb.X(textView, nwb.q7, null);
        }
    }

    @Override // pd2
    public final void B0(vd2 vd2Var, boolean z) {
        e(vd2Var, z, true, false);
    }

    @Override // pd2
    public final void B1() {
        iwb iwbVar;
        kw1 kw1Var = this.a;
        if (kw1Var.m1 == null || kw1Var.getParentActivity() == null) {
            return;
        }
        Context context = kw1Var.m1.getContext();
        iwbVar = ((e) kw1Var).resourceProvider;
        kj5.U0(context, kw1Var, iwbVar, null);
    }

    @Override // pd2
    public final boolean C1(bn bnVar) {
        TLRPC.InputStickerSet j1;
        int i;
        kw1 kw1Var = this.a;
        if (!kw1Var.getMessagesController().N3() && bnVar != null && !bnVar.standard) {
            long documentId = bnVar.getDocumentId();
            TLRPC.Document document = bnVar.document;
            if (document == null) {
                i = ((e) kw1Var).currentAccount;
                document = qm.e(i, documentId);
            }
            if (document != null && (j1 = pa7.j1(document)) != null) {
                dy6.d0(njc.t0).n0(j1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(j1);
                y04 y04Var = new y04(kw1Var, kw1Var.getParentActivity(), kw1Var.Da, arrayList);
                q04 q04Var = y04Var.l1;
                q04Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(q04Var);
                q04Var.w = imageReceiver;
                if (q04Var.d) {
                    imageReceiver.I();
                }
                q04Var.x = true;
                q04Var.y.e(true, 1.0f);
                q04Var.w.Z(ws5.b(document), "140_140", ws5.c(hf4.x(document.thumbs, 90, false, null, false), document), "140_140", vr3.d(document.thumbs, nwb.m6, 0.2f, true), 0L, null, null, 0);
                q04Var.w.m0(7);
                ImageReceiver imageReceiver2 = q04Var.w;
                imageReceiver2.v0 = true;
                imageReceiver2.u0 = true;
                imageReceiver2.M(1);
                ImageReceiver imageReceiver3 = q04Var.w;
                imageReceiver3.x0 = true;
                imageReceiver3.p0(q04Var);
                boolean X7 = kw1Var.X7();
                y04Var.g0 = X7;
                y04Var.h = X7;
                kw1Var.showDialog(y04Var);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x04fe, code lost:
    
        if (r9.paid_reactions_available == false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0504, code lost:
    
        if (r1.isEmpty() != false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x053e, code lost:
    
        if (r4.f != null) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0546, code lost:
    
        if (we2.p0(r4.e) == false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x054c, code lost:
    
        if (r1.isEmpty() != false) goto L161;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x06ce A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x06dd  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x081e A[LOOP:2: B:226:0x081c->B:227:0x081e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0880  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0899  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0922  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x07bd  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x04cf  */
    /* JADX WARN: Type inference failed for: r10v56 */
    /* JADX WARN: Type inference failed for: r10v57 */
    /* JADX WARN: Type inference failed for: r10v7, types: [boolean, byte] */
    @Override // pd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(vd2 vd2Var, TLRPC.TodoItem todoItem) {
        w1c w1cVar;
        TLRPC.TodoItem todoItem2;
        final int i;
        TLRPC.TodoCompletion todoCompletion;
        pa7 pa7Var;
        String str;
        boolean z;
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        final ?? r10;
        w1c w1cVar2;
        int i2;
        pa7 pa7Var2;
        boolean z2;
        w1c w1cVar3;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        pa7 pa7Var3;
        ArrayList arrayList;
        tm1 tm1Var;
        ArrayList arrayList2;
        wz5 wz5Var;
        z1c z1cVar;
        kw1 kw1Var;
        sm0 sm0Var;
        ArrayList arrayList3;
        int size;
        int i3;
        ViewGroup viewGroup;
        z1c z1cVar2;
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
        final kw1 kw1Var2 = this.a;
        if (kw1Var2.getParentActivity() != null && kw1Var2.getParentActivity() != null) {
            yl5 yl5Var = kw1Var2.M1;
            if (yl5Var != null && yl5Var.W) {
                yl5Var.f(true);
            }
            iu1 iu1Var = kw1Var2.Q1;
            if (iu1Var != null && iu1Var.W) {
                iu1Var.f(true);
            }
            pa7 primaryMessageObject = vd2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia n1 = pa7.n1(primaryMessageObject);
            if (primaryMessageObject != null && (n1 instanceof TLRPC.TL_messageMediaToDo)) {
                kw1Var2.v5 = primaryMessageObject;
                kw1Var2.w5 = null;
                final z1c z1cVar3 = new z1c(kw1Var2.getParentActivity(), kw1Var2.getResourceProvider());
                final int i4 = todoItem.id;
                z1cVar3.L = vd2Var;
                z1cVar3.P = i4;
                pa7 messageObject = vd2Var.getMessageObject();
                z1cVar3.H = messageObject;
                z1cVar3.I = messageObject != null && messageObject.P3();
                vd2 vd2Var2 = z1cVar3.L;
                w1c w1cVar4 = z1cVar3.c;
                if (vd2Var2 != null) {
                    z1cVar3.M = kw1Var2.R9 - bm.M(4.0f);
                    z1cVar3.N = vd2Var.h;
                    if (vd2Var.getParent() instanceof View) {
                        View view = (View) vd2Var.getParent();
                        z1cVar3.M = view.getY() + z1cVar3.M;
                        z1cVar3.N = view.getY() + z1cVar3.N;
                    }
                    int width = z1cVar3.L.getWidth();
                    int height = z1cVar3.L.getHeight();
                    z1cVar3.L.getHeight();
                    x1c x1cVar = new x1c(z1cVar3, z1cVar3.getContext(), njc.t0, z1cVar3.L.getResourcesProvider(), i4, width, height);
                    z1cVar3.J = x1cVar;
                    z1cVar3.L.q0(x1cVar);
                    z1cVar3.J.r0(z1cVar3.L);
                    z1cVar3.J.setDelegate(new y1c(z1cVar3));
                    x1c x1cVar2 = z1cVar3.J;
                    pa7 pa7Var4 = z1cVar3.H;
                    ka7 currentMessagesGroup = z1cVar3.L.getCurrentMessagesGroup();
                    vd2 vd2Var3 = z1cVar3.L;
                    x1cVar2.w3(pa7Var4, currentMessagesGroup, vd2Var3.F, vd2Var3.E, vd2Var3.G, false);
                    w1cVar4.addView(z1cVar3.J, new FrameLayout.LayoutParams(z1cVar3.L.getWidth(), height, 51));
                    jq8 jq8Var = new jq8(z1cVar3.getContext(), njc.t0, z1cVar3.L.getResourcesProvider(), width, height, (byte) 1);
                    z1cVar3.K = jq8Var;
                    z1cVar3.L.s0(jq8Var);
                    z1cVar3.L.q0(z1cVar3.K);
                    z1cVar3.K.r0(z1cVar3.L);
                    z1cVar3.K.setDelegate(new zrf((byte) 27));
                    jq8 jq8Var2 = z1cVar3.K;
                    pa7 pa7Var5 = z1cVar3.H;
                    ka7 currentMessagesGroup2 = z1cVar3.L.getCurrentMessagesGroup();
                    vd2 vd2Var4 = z1cVar3.L;
                    jq8Var2.w3(pa7Var5, currentMessagesGroup2, vd2Var4.F, vd2Var4.E, vd2Var4.G, false);
                    w1cVar4.addView(z1cVar3.K, new FrameLayout.LayoutParams(z1cVar3.L.getWidth(), height, 51));
                }
                ts1 ts1Var = z1cVar3.e;
                ts1Var.bringToFront();
                w1c w1cVar5 = z1cVar3.d;
                w1cVar5.bringToFront();
                z1cVar3.h.bringToFront();
                ts1Var.v(false);
                iwb iwbVar = z1cVar3.a;
                wz5 I = wz5.I(w1cVar4, iwbVar, null);
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo2 = (TLRPC.TL_messageMediaToDo) pa7.n1(z1cVar3.H);
                int i5 = 0;
                while (true) {
                    w1cVar = w1cVar4;
                    if (i5 >= tL_messageMediaToDo2.todo.list.size()) {
                        todoItem2 = null;
                        i = -1;
                        break;
                    }
                    if (tL_messageMediaToDo2.todo.list.get(i5).id == i4) {
                        todoItem2 = tL_messageMediaToDo2.todo.list.get(i5);
                        i = i5;
                        break;
                    }
                    i5++;
                    w1cVar4 = w1cVar;
                }
                int i6 = 0;
                while (true) {
                    if (i6 >= tL_messageMediaToDo2.completions.size()) {
                        todoCompletion = null;
                        break;
                    }
                    if (tL_messageMediaToDo2.completions.get(i6).id == i4) {
                        todoCompletion = tL_messageMediaToDo2.completions.get(i6);
                        break;
                    }
                    i6++;
                }
                if (!z1cVar3.H.q()) {
                    pa7Var = primaryMessageObject;
                    str = null;
                    z = false;
                } else if (todoCompletion != null) {
                    long j = todoCompletion.date * 1000;
                    try {
                        calendar = Calendar.getInstance();
                        pa7Var = primaryMessageObject;
                    } catch (Exception e) {
                        e = e;
                        pa7Var = primaryMessageObject;
                    }
                    try {
                        int i7 = calendar.get(6);
                        int i8 = calendar.get(1);
                        calendar.setTimeInMillis(j);
                        int i9 = calendar.get(6);
                        int i10 = calendar.get(1);
                        str3 = (i9 == i7 && i8 == i10) ? kh6.a0(null, null, 2131743667, kh6.D0().o0().format(new Date(j))) : (i9 + 1 == i7 && i8 == i10) ? kh6.a0(null, null, 2131743666, kh6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? kh6.a0(null, null, 2131743668, kh6.D0().p0().format(new Date(j)), kh6.D0().o0().format(new Date(j))) : kh6.a0(null, null, 2131743668, kh6.D0().B0().format(new Date(j)), kh6.D0().o0().format(new Date(j)));
                        b = 1;
                    } catch (Exception e2) {
                        e = e2;
                        b = 1;
                        mf4.g(e, true);
                        str3 = "LOC_ERR";
                        I.p(14, -1, str3);
                        I.k();
                        str = null;
                        z = false;
                        I.b(R.drawable.msg_cancel, kh6.M0(2131743638, null), new Runnable() { // from class: s1c
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                int i11 = i4;
                                kw1 kw1Var3 = kw1Var2;
                                z1c z1cVar4 = z1cVar3;
                                switch (b2) {
                                    case 0:
                                        xp8 xp8Var = new xp8(kw1Var3);
                                        xp8Var.s0(pa7.n1(z1cVar4.H), false, i11);
                                        xp8Var.f0 = new v7a(z1cVar4, kw1Var3, (byte) 13);
                                        kw1Var3.presentFragment(xp8Var);
                                        z1cVar4.b(false);
                                        break;
                                    case 1:
                                        if (kw1Var3.W7()) {
                                            Toast.makeText(z1cVar4.getContext(), kh6.M0(2131748228, null), 1).show();
                                        } else {
                                            x1c x1cVar3 = z1cVar4.J;
                                            x1cVar3.N3(x1cVar3.d2(i11), false);
                                        }
                                        z1cVar4.b(true);
                                        break;
                                    default:
                                        if (kw1Var3.W7()) {
                                            Toast.makeText(z1cVar4.getContext(), kh6.M0(2131748228, null), 1).show();
                                        } else {
                                            x1c x1cVar4 = z1cVar4.J;
                                            x1cVar4.N3(x1cVar4.d2(i11), false);
                                        }
                                        z1cVar4.b(true);
                                        break;
                                }
                            }
                        }, false);
                        byte b2 = 10;
                        byte b3 = 3;
                        if (todoItem2 == null) {
                        }
                        if (z1cVar3.H.u(kw1Var2.e)) {
                        }
                        w1cVar2 = w1cVar;
                        i2 = 51;
                        I.W(nwb.r1(0.06f, nwb.w0(nwb.E8, iwbVar)));
                        wm0 k = v2e.k(iwbVar);
                        sm0 sm0Var2 = z1cVar3.G;
                        I.T(sm0Var2, k, r10);
                        I.b0();
                        ViewGroup viewGroup2 = I.H;
                        z1cVar3.R = viewGroup2;
                        viewGroup2.setPivotX(0.0f);
                        z1cVar3.R.setPivotY(0.0f);
                        w1cVar5.addView(z1cVar3.R, k1f.e(-2, -2, i2));
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        kw1Var2.I6(pa7Var, arrayList4, arrayList5, arrayList6);
                        tm1 tm1Var2 = new tm1(kw1Var2, b2);
                        pa7Var2 = z1cVar3.H;
                        ArrayList arrayList7 = kw1Var2.getMediaDataController().n;
                        if (kw1Var2.z()) {
                        }
                        if (pa7Var2.l3()) {
                        }
                        if (!z2) {
                        }
                        if (kw1Var2.e != null) {
                        }
                        if (!z2) {
                        }
                        z5 = false;
                        TLRPC.User user3 = kw1Var2.f;
                        if (user3 == null) {
                        }
                        z6 = z3;
                        wz5 J = wz5.J(w1cVar2, kw1Var2.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList.size();
                        while (i3 < size) {
                        }
                        wz5Var.W(nwb.r1(0.06f, nwb.w0(nwb.E8, iwbVar)));
                        wz5Var.T(sm0Var, v2e.k(iwbVar), false);
                        wz5Var.b0();
                        ViewGroup viewGroup3 = wz5Var.H;
                        z1cVar.T = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        z1cVar.T.setPivotY(0.0f);
                        ViewGroup viewGroup4 = w1cVar3;
                        viewGroup4.addView(z1cVar.T, k1f.e(-2, -2, 51));
                        viewGroup = z1cVar.T;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        z1cVar2.e();
                        z1cVar2.d0 = new dv1(this, (byte) 5);
                        z1cVar2.show();
                        return z7;
                    }
                    I.p(14, -1, str3);
                    I.k();
                    str = null;
                    z = false;
                    I.b(R.drawable.msg_cancel, kh6.M0(2131743638, null), new Runnable() { // from class: s1c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b;
                            int i11 = i4;
                            kw1 kw1Var3 = kw1Var2;
                            z1c z1cVar4 = z1cVar3;
                            switch (b22) {
                                case 0:
                                    xp8 xp8Var = new xp8(kw1Var3);
                                    xp8Var.s0(pa7.n1(z1cVar4.H), false, i11);
                                    xp8Var.f0 = new v7a(z1cVar4, kw1Var3, (byte) 13);
                                    kw1Var3.presentFragment(xp8Var);
                                    z1cVar4.b(false);
                                    break;
                                case 1:
                                    if (kw1Var3.W7()) {
                                        Toast.makeText(z1cVar4.getContext(), kh6.M0(2131748228, null), 1).show();
                                    } else {
                                        x1c x1cVar3 = z1cVar4.J;
                                        x1cVar3.N3(x1cVar3.d2(i11), false);
                                    }
                                    z1cVar4.b(true);
                                    break;
                                default:
                                    if (kw1Var3.W7()) {
                                        Toast.makeText(z1cVar4.getContext(), kh6.M0(2131748228, null), 1).show();
                                    } else {
                                        x1c x1cVar4 = z1cVar4.J;
                                        x1cVar4.N3(x1cVar4.d2(i11), false);
                                    }
                                    z1cVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                } else {
                    pa7Var = primaryMessageObject;
                    str = null;
                    z = false;
                    final byte b4 = 2;
                    I.b(R.drawable.msg_select, kh6.M0(2131743675, null), new Runnable() { // from class: s1c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b4;
                            int i11 = i4;
                            kw1 kw1Var3 = kw1Var2;
                            z1c z1cVar4 = z1cVar3;
                            switch (b22) {
                                case 0:
                                    xp8 xp8Var = new xp8(kw1Var3);
                                    xp8Var.s0(pa7.n1(z1cVar4.H), false, i11);
                                    xp8Var.f0 = new v7a(z1cVar4, kw1Var3, (byte) 13);
                                    kw1Var3.presentFragment(xp8Var);
                                    z1cVar4.b(false);
                                    break;
                                case 1:
                                    if (kw1Var3.W7()) {
                                        Toast.makeText(z1cVar4.getContext(), kh6.M0(2131748228, null), 1).show();
                                    } else {
                                        x1c x1cVar3 = z1cVar4.J;
                                        x1cVar3.N3(x1cVar3.d2(i11), false);
                                    }
                                    z1cVar4.b(true);
                                    break;
                                default:
                                    if (kw1Var3.W7()) {
                                        Toast.makeText(z1cVar4.getContext(), kh6.M0(2131748228, null), 1).show();
                                    } else {
                                        x1c x1cVar4 = z1cVar4.J;
                                        x1cVar4.N3(x1cVar4.d2(i11), false);
                                    }
                                    z1cVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                }
                byte b22 = 10;
                byte b32 = 3;
                if (todoItem2 == null) {
                    I.b(R.drawable.menu_reply, kh6.M0(2131743659, str), new izb(z1cVar3, kw1Var2, todoItem2, b32), z);
                    if (pa7.B0(z1cVar3.H.k) < 0) {
                        xi7 s1 = xi7.s1(z1cVar3.H.K1);
                        String q = gi3.q(s1.b2(pa7.B0(z1cVar3.H.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(s1.P2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            StringBuilder sb2 = new StringBuilder("c/");
                            tL_messageMediaToDo = tL_messageMediaToDo2;
                            sb2.append(-pa7.B0(z1cVar3.H.k));
                            q = sb2.toString();
                        } else {
                            tL_messageMediaToDo = tL_messageMediaToDo2;
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(z1cVar3.H.f1());
                        sb.append("?task=");
                        sb.append(todoItem2.id);
                        String sb3 = sb.toString();
                        str2 = null;
                        z8 = false;
                        I.b(R.drawable.msg_link, kh6.M0(2131751720, null), new rqb((Object) z1cVar3, (Object) sb3, (byte) 9), false);
                    } else {
                        tL_messageMediaToDo = tL_messageMediaToDo2;
                        str2 = null;
                        z8 = false;
                    }
                    I.b(R.drawable.msg_copy, kh6.M0(2131751725, str2), new rqb(z1cVar3, todoItem2, b22), z8);
                    r10 = z8;
                } else {
                    tL_messageMediaToDo = tL_messageMediaToDo2;
                    r10 = z;
                }
                if (z1cVar3.H.u(kw1Var2.e)) {
                    I.b(R.drawable.msg_edit, kh6.M0(2131743662, null), new Runnable() { // from class: s1c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b222 = r10;
                            int i11 = i;
                            kw1 kw1Var3 = kw1Var2;
                            z1c z1cVar4 = z1cVar3;
                            switch (b222) {
                                case 0:
                                    xp8 xp8Var = new xp8(kw1Var3);
                                    xp8Var.s0(pa7.n1(z1cVar4.H), false, i11);
                                    xp8Var.f0 = new v7a(z1cVar4, kw1Var3, (byte) 13);
                                    kw1Var3.presentFragment(xp8Var);
                                    z1cVar4.b(false);
                                    break;
                                case 1:
                                    if (kw1Var3.W7()) {
                                        Toast.makeText(z1cVar4.getContext(), kh6.M0(2131748228, null), 1).show();
                                    } else {
                                        x1c x1cVar3 = z1cVar4.J;
                                        x1cVar3.N3(x1cVar3.d2(i11), false);
                                    }
                                    z1cVar4.b(true);
                                    break;
                                default:
                                    if (kw1Var3.W7()) {
                                        Toast.makeText(z1cVar4.getContext(), kh6.M0(2131748228, null), 1).show();
                                    } else {
                                        x1c x1cVar4 = z1cVar4.J;
                                        x1cVar4.N3(x1cVar4.d2(i11), false);
                                    }
                                    z1cVar4.b(true);
                                    break;
                            }
                        }
                    }, r10);
                    TLRPC.TL_messageMediaToDo tL_messageMediaToDo3 = tL_messageMediaToDo;
                    if (tL_messageMediaToDo3.todo.list.size() > 1) {
                        String M0 = kh6.M0(2131743663, null);
                        w1cVar2 = w1cVar;
                        i2 = 51;
                        wka wkaVar = new wka((Object) z1cVar3, (Object) tL_messageMediaToDo3, i4, (Object) kw1Var2, (byte) 14);
                        kw1Var2 = kw1Var2;
                        I.b(R.drawable.msg_delete, M0, wkaVar, r10);
                        I.W(nwb.r1(0.06f, nwb.w0(nwb.E8, iwbVar)));
                        wm0 k2 = v2e.k(iwbVar);
                        sm0 sm0Var22 = z1cVar3.G;
                        I.T(sm0Var22, k2, r10);
                        I.b0();
                        ViewGroup viewGroup22 = I.H;
                        z1cVar3.R = viewGroup22;
                        viewGroup22.setPivotX(0.0f);
                        z1cVar3.R.setPivotY(0.0f);
                        w1cVar5.addView(z1cVar3.R, k1f.e(-2, -2, i2));
                        ArrayList arrayList42 = new ArrayList();
                        ArrayList arrayList52 = new ArrayList();
                        ArrayList arrayList62 = new ArrayList();
                        kw1Var2.I6(pa7Var, arrayList42, arrayList52, arrayList62);
                        tm1 tm1Var22 = new tm1(kw1Var2, b22);
                        pa7Var2 = z1cVar3.H;
                        ArrayList arrayList72 = kw1Var2.getMediaDataController().n;
                        z2 = kw1Var2.z() && !kw1Var2.W7() && kw1Var2.f == null && pa7Var2.x2() && !((we2.T(kw1Var2.e) && !kw1Var2.e.megagroup) || we2.p0(kw1Var2.e) || arrayList72.isEmpty() || !pa7Var2.k.reactions.can_see_list || pa7Var2.l4());
                        if (pa7Var2.l3()) {
                            w1cVar3 = w1cVar5;
                            TLRPC.ChatFull N0 = kw1Var2.getMessagesController().N0(-pa7Var2.a1());
                            if (N0 != null) {
                                if (!kw1Var2.z()) {
                                    if (kw1Var2.g4 != 5) {
                                        if (!kw1Var2.W7()) {
                                            if (pa7Var2.d4()) {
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
                            w1cVar3 = w1cVar5;
                            if (!pa7Var2.l4() && kw1Var2.g4 != 5 && !kw1Var2.z() && !kw1Var2.W7() && pa7Var2.d4()) {
                                if ((r9 = kw1Var2.s8) != null) {
                                }
                            }
                            z3 = false;
                        }
                        z4 = (!z2 || kw1Var2.W7() || kw1Var2.e == null || !pa7Var2.P3() || !pa7Var2.q4() || pa7Var2.Z2() || pa7Var2.o4() || pa7Var2.n4() || pa7Var2.k.media_unread || pa7Var2.F4() || ConnectionsManager.getInstance(kw1Var2.getCurrentAccount()).getCurrentTime() - pa7Var2.k.date >= kw1Var2.getMessagesController().n4.Z0.f() || (!we2.n0(kw1Var2.e) && we2.T(kw1Var2.e)) || (chatFull = kw1Var2.s8) == null || chatFull.participants_count > kw1Var2.getMessagesController().n4.Y0.f() || (pa7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || kw1Var2.g4 == 3 || !pa7Var2.z() || we2.p0(kw1Var2.e)) ? false : true;
                        if (kw1Var2.e != null && !pa7Var2.O3() && we2.p0(kw1Var2.e) && we2.A(kw1Var2.getCurrentAccount(), kw1Var2.e, 24)) {
                            long j2 = kw1Var2.e.linked_monoforum_id;
                            pa7Var2.a1();
                        }
                        if (!z2 && kw1Var2.e == null && kw1Var2.h == null && (user = kw1Var2.f) != null && !bkc.D(user) && !bkc.B(kw1Var2.f) && !bkc.u(kw1Var2.f)) {
                            user2 = kw1Var2.f;
                            if (!user2.bot && !bkc.C(user2.id) && (((userFull = kw1Var2.t8) == null || !userFull.read_dates_private) && !kw1Var2.W7() && pa7Var2.P3() && pa7Var2.q4() && !pa7Var2.Z2() && !pa7Var2.o4() && !pa7Var2.n4() && !pa7Var2.k.media_unread && !pa7Var2.F4() && kw1Var2.getConnectionsManager().getCurrentTime() - pa7Var2.k.date < kw1Var2.getMessagesController().n4.a1.f() && !(pa7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                                z5 = true;
                                TLRPC.User user32 = kw1Var2.f;
                                boolean z9 = ((user32 == null && (bkc.B(user32) || bkc.u(kw1Var2.f))) || kw1Var2.W7() || !pa7Var2.Y2() || (pa7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                                z6 = z3;
                                wz5 J2 = wz5.J(w1cVar2, kw1Var2.getResourceProvider(), null, !z2 || z4);
                                if (z4) {
                                    zb7 zb7Var = new zb7(z1cVar3.getContext(), kw1Var2.getCurrentAccount(), pa7Var2, kw1Var2.e);
                                    FrameLayout frameLayout = new FrameLayout(z1cVar3.getContext());
                                    frameLayout.addView(zb7Var, k1f.c(36.0f, -1));
                                    wz5 M = J2.M();
                                    c8 c8Var = new c8(0, z1cVar3.a, z1cVar3.getContext(), true, false);
                                    c8Var.setItemHeight(44);
                                    pa7Var3 = pa7Var2;
                                    c8Var.k(kh6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                                    c8Var.getTextView().setPadding(kh6.a0 ? 0 : bm.M(40.0f), 0, kh6.a0 ? bm.M(40.0f) : 0, 0);
                                    FrameLayout frameLayout2 = new FrameLayout(z1cVar3.getContext());
                                    LinearLayout linearLayout = new LinearLayout(z1cVar3.getContext());
                                    lxb.h(nwb.G8, iwbVar, linearLayout);
                                    linearLayout.setOrientation(1);
                                    hf9 a = zb7Var.a();
                                    frameLayout2.addView(c8Var);
                                    linearLayout.addView(frameLayout2);
                                    linearLayout.addView(new l8(z1cVar3.getContext(), iwbVar), k1f.o(-1, 8));
                                    frameLayout2.setOnClickListener(new fq8(J2, (byte) 1));
                                    arrayList = arrayList42;
                                    arrayList2 = arrayList62;
                                    sm0Var = sm0Var22;
                                    arrayList3 = arrayList52;
                                    tm1Var = tm1Var22;
                                    kw1Var = kw1Var2;
                                    wz5Var = J2;
                                    z1cVar = z1cVar3;
                                    zb7Var.setOnClickListener(new v1c(z1cVar3, zb7Var, kw1Var, a, linearLayout, J2, M));
                                    linearLayout.addView(a, k1f.o(-1, -2));
                                    M.q(linearLayout);
                                    wz5Var.q(frameLayout);
                                    wz5Var.k();
                                } else {
                                    pa7Var3 = pa7Var2;
                                    arrayList = arrayList42;
                                    tm1Var = tm1Var22;
                                    arrayList2 = arrayList62;
                                    wz5Var = J2;
                                    boolean z10 = z9;
                                    z1cVar = z1cVar3;
                                    kw1Var = kw1Var2;
                                    sm0Var = sm0Var22;
                                    arrayList3 = arrayList52;
                                    if (z5) {
                                        wz5Var.r(new tb7(z1cVar.getContext(), 0, pa7Var3, new r1c(z1cVar, (byte) 0), z1cVar.a), k1f.o(-1, 36));
                                        wz5Var.k();
                                    } else if (z10) {
                                        wz5Var.r(new tb7(z1cVar.getContext(), 1, pa7Var3, new r1c(z1cVar, (byte) 2), z1cVar.a), k1f.o(-1, 36));
                                        wz5Var.k();
                                    }
                                }
                                size = arrayList.size();
                                for (i3 = 0; i3 < size; i3++) {
                                    wz5Var.b(((Integer) arrayList.get(i3)).intValue(), (CharSequence) arrayList3.get(i3), new u1c((Object) z1cVar, (Object) tm1Var, ((Integer) arrayList2.get(i3)).intValue(), (byte) 0), false);
                                }
                                wz5Var.W(nwb.r1(0.06f, nwb.w0(nwb.E8, iwbVar)));
                                wz5Var.T(sm0Var, v2e.k(iwbVar), false);
                                wz5Var.b0();
                                ViewGroup viewGroup32 = wz5Var.H;
                                z1cVar.T = viewGroup32;
                                viewGroup32.setPivotX(0.0f);
                                z1cVar.T.setPivotY(0.0f);
                                ViewGroup viewGroup42 = w1cVar3;
                                viewGroup42.addView(z1cVar.T, k1f.e(-2, -2, 51));
                                viewGroup = z1cVar.T;
                                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new j1c(z1cVar, (byte) 1));
                                    z1cVar.T.setOnTouchListener(new c7(z1cVar, (byte) 17));
                                }
                                if (z6) {
                                    kw1 kw1Var3 = kw1Var;
                                    nc9 nc9Var = new nc9((kw1Var.getUserConfig().e() > kw1Var.a() ? 1 : (kw1Var.getUserConfig().e() == kw1Var.a() ? 0 : -1)) == 0 ? 3 : 0, kw1Var.getCurrentAccount(), z1cVar.a, z1cVar.getContext(), kw1Var3);
                                    nc9Var.a = true;
                                    nc9Var.setPadding(bm.M(4.0f) + (kh6.a0 ? 0 : 24), bm.M(4.0f), bm.M(4.0f) + (kh6.a0 ? 24 : 0), bm.M(22.0f));
                                    z1cVar2 = z1cVar;
                                    pa7 pa7Var6 = pa7Var3;
                                    nc9Var.setDelegate(new uga(z1cVar2, kw1Var3, pa7Var6, nc9Var, (byte) 17));
                                    z1cVar2.Q = nc9Var;
                                    viewGroup42.addView(nc9Var, k1f.e(-2, (int) ((nc9Var.getTopOffset() / bm.p) + 52.0f + 22.0f), 51));
                                    z7 = true;
                                    nc9Var.m(pa7Var6, kw1Var3.s8, true);
                                    z1cVar2.Q.setTransitionProgress(1.0f);
                                } else {
                                    z1cVar2 = z1cVar;
                                    z7 = true;
                                }
                                z1cVar2.e();
                                z1cVar2.d0 = new dv1(this, (byte) 5);
                                z1cVar2.show();
                                return z7;
                            }
                        }
                        z5 = false;
                        TLRPC.User user322 = kw1Var2.f;
                        if (user322 == null) {
                        }
                        z6 = z3;
                        wz5 J22 = wz5.J(w1cVar2, kw1Var2.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList.size();
                        while (i3 < size) {
                        }
                        wz5Var.W(nwb.r1(0.06f, nwb.w0(nwb.E8, iwbVar)));
                        wz5Var.T(sm0Var, v2e.k(iwbVar), false);
                        wz5Var.b0();
                        ViewGroup viewGroup322 = wz5Var.H;
                        z1cVar.T = viewGroup322;
                        viewGroup322.setPivotX(0.0f);
                        z1cVar.T.setPivotY(0.0f);
                        ViewGroup viewGroup422 = w1cVar3;
                        viewGroup422.addView(z1cVar.T, k1f.e(-2, -2, 51));
                        viewGroup = z1cVar.T;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        z1cVar2.e();
                        z1cVar2.d0 = new dv1(this, (byte) 5);
                        z1cVar2.show();
                        return z7;
                    }
                }
                w1cVar2 = w1cVar;
                i2 = 51;
                I.W(nwb.r1(0.06f, nwb.w0(nwb.E8, iwbVar)));
                wm0 k22 = v2e.k(iwbVar);
                sm0 sm0Var222 = z1cVar3.G;
                I.T(sm0Var222, k22, r10);
                I.b0();
                ViewGroup viewGroup222 = I.H;
                z1cVar3.R = viewGroup222;
                viewGroup222.setPivotX(0.0f);
                z1cVar3.R.setPivotY(0.0f);
                w1cVar5.addView(z1cVar3.R, k1f.e(-2, -2, i2));
                ArrayList arrayList422 = new ArrayList();
                ArrayList arrayList522 = new ArrayList();
                ArrayList arrayList622 = new ArrayList();
                kw1Var2.I6(pa7Var, arrayList422, arrayList522, arrayList622);
                tm1 tm1Var222 = new tm1(kw1Var2, b22);
                pa7Var2 = z1cVar3.H;
                ArrayList arrayList722 = kw1Var2.getMediaDataController().n;
                if (kw1Var2.z()) {
                }
                if (pa7Var2.l3()) {
                }
                if (!z2) {
                }
                if (kw1Var2.e != null) {
                    long j22 = kw1Var2.e.linked_monoforum_id;
                    pa7Var2.a1();
                }
                if (!z2) {
                    user2 = kw1Var2.f;
                    if (!user2.bot) {
                        z5 = true;
                        TLRPC.User user3222 = kw1Var2.f;
                        if (user3222 == null) {
                        }
                        z6 = z3;
                        wz5 J222 = wz5.J(w1cVar2, kw1Var2.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList.size();
                        while (i3 < size) {
                        }
                        wz5Var.W(nwb.r1(0.06f, nwb.w0(nwb.E8, iwbVar)));
                        wz5Var.T(sm0Var, v2e.k(iwbVar), false);
                        wz5Var.b0();
                        ViewGroup viewGroup3222 = wz5Var.H;
                        z1cVar.T = viewGroup3222;
                        viewGroup3222.setPivotX(0.0f);
                        z1cVar.T.setPivotY(0.0f);
                        ViewGroup viewGroup4222 = w1cVar3;
                        viewGroup4222.addView(z1cVar.T, k1f.e(-2, -2, 51));
                        viewGroup = z1cVar.T;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        z1cVar2.e();
                        z1cVar2.d0 = new dv1(this, (byte) 5);
                        z1cVar2.show();
                        return z7;
                    }
                }
                z5 = false;
                TLRPC.User user32222 = kw1Var2.f;
                if (user32222 == null) {
                }
                z6 = z3;
                wz5 J2222 = wz5.J(w1cVar2, kw1Var2.getResourceProvider(), null, !z2 || z4);
                if (z4) {
                }
                size = arrayList.size();
                while (i3 < size) {
                }
                wz5Var.W(nwb.r1(0.06f, nwb.w0(nwb.E8, iwbVar)));
                wz5Var.T(sm0Var, v2e.k(iwbVar), false);
                wz5Var.b0();
                ViewGroup viewGroup32222 = wz5Var.H;
                z1cVar.T = viewGroup32222;
                viewGroup32222.setPivotX(0.0f);
                z1cVar.T.setPivotY(0.0f);
                ViewGroup viewGroup42222 = w1cVar3;
                viewGroup42222.addView(z1cVar.T, k1f.e(-2, -2, 51));
                viewGroup = z1cVar.T;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z6) {
                }
                z1cVar2.e();
                z1cVar2.d0 = new dv1(this, (byte) 5);
                z1cVar2.show();
                return z7;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // pd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D0(vd2 vd2Var) {
        pa7 messageObject;
        TLRPC.MessageReplies messageReplies;
        int i;
        long j;
        ka7 currentMessagesGroup = vd2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (pa7) arrayList.get(0);
                pa7 pa7Var = messageObject;
                messageReplies = pa7Var.k.replies;
                if (messageReplies == null) {
                    i = messageReplies.read_max_id;
                    j = messageReplies.channel_id;
                } else {
                    i = -1;
                    j = 0;
                }
                int i2 = i;
                long j2 = j;
                kw1 kw1Var = this.a;
                kw1Var.pa(kw1Var.e.id, pa7Var, pa7Var.f1(), j2, i2, 0, null);
            }
        }
        messageObject = vd2Var.getMessageObject();
        pa7 pa7Var2 = messageObject;
        messageReplies = pa7Var2.k.replies;
        if (messageReplies == null) {
        }
        int i22 = i;
        long j22 = j;
        kw1 kw1Var2 = this.a;
        kw1Var2.pa(kw1Var2.e.id, pa7Var2, pa7Var2.f1(), j22, i22, 0, null);
    }

    @Override // pd2
    public final void E(vd2 vd2Var, TLRPC.Document document, RectF rectF) {
        if (vd2Var == null || document == null) {
            return;
        }
        kw1 kw1Var = this.a;
        if (kw1Var.getParentLayout() == null || !X1(vd2Var)) {
            return;
        }
        boolean K3 = pa7.K3(document);
        vd2Var.setScrimBlockBounds(rectF);
        wz5 K = wz5.K(kw1Var, vd2Var);
        K.b(R.drawable.msg_download, kh6.M0(K3 ? 2131745575 : 2131745595, null), new yo1(this, vd2Var, document, (byte) 6), false);
        K.p = new fv1(vd2Var, rectF, (byte) 0);
        K.c0();
    }

    @Override // pd2
    public final void F(vd2 vd2Var) {
        pa7 messageObject = vd2Var.getMessageObject();
        messageObject.k.summarizedOpen = !r1.summarizedOpen;
        messageObject.h6(true);
        kw1 kw1Var = this.a;
        kw1Var.getMessagesStorage().a2(pa7.B0(messageObject.k), messageObject.k);
        kw1Var.getMessagesController().l4.h(messageObject, true, false);
        e(vd2Var, true, false, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x00ff, code lost:
    
        if (gi3.n(r5) != r8.l6) goto L77;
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
    @Override // pd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G(vd2 vd2Var, int i, float f, float f2, boolean z) {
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
        pa7 pa7Var;
        TLRPC.MessageReplyHeader messageReplyHeader6;
        TLRPC.MessageReplyHeader messageReplyHeader7;
        TLRPC.Message message3;
        TL_stories.StoryItem storyItem;
        a aVar;
        boolean b = b();
        kw1 kw1Var = this.a;
        if (!b && !z) {
            aVar = ((e) kw1Var).actionBar;
            if ((aVar.C() || kw1Var.b8()) && !kw1Var.w9.y(vd2Var.getMessageObject())) {
                kw1Var.Ra(vd2Var, f, f2, !vd2Var.C2(f));
                return;
            }
            return;
        }
        if (bkc.B(kw1Var.f)) {
            c1(vd2Var);
            return;
        }
        pa7 messageObject = vd2Var.getMessageObject();
        if (messageObject != null) {
            if (messageObject.f4() && (storyItem = (message3 = messageObject.k).replyStory) != null) {
                if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    lu2.u(null, 2131744193, m41.b0(kw1Var), R.raw.story_bomb1, 36);
                    return;
                }
                storyItem.dialogId = gi3.n(message3.reply_to.peer);
                storyItem.messageId = messageObject.f1();
                storyItem.messageType = 3;
                hfb.b(storyItem, kw1Var.f);
                kw1Var.getOrCreateStoryViewer().J(kw1Var.getParentActivity(), storyItem, zeb.a(kw1Var.A0));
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
                long j2 = kw1Var.l6;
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
                                    j2 = gi3.n(peer2);
                                }
                                j = Long.MAX_VALUE;
                            } else {
                                TLRPC.Peer peer3 = messageFwdHeader.saved_from_peer;
                                if (peer3 != null) {
                                    j2 = gi3.n(peer3);
                                }
                                j = Long.MAX_VALUE;
                            }
                        }
                    } else {
                        if (!(peer instanceof TLRPC.TL_peerUser)) {
                            long n = gi3.n(peer);
                            z2 = true;
                            j = n;
                            str3 = str2;
                            M0 = j >= 0 ? kw1Var.getMessagesController().M0(Long.valueOf(-j)) : null;
                            if (j != Long.MAX_VALUE) {
                                boolean z3 = z2;
                                if (j == kw1Var.l6 || M0 == null || we2.t0(M0) || (!M0.left && !M0.kicked)) {
                                    if (((j == kw1Var.l6 && (!we2.c0(kw1Var.e) || !z3)) || j == Long.MAX_VALUE) && (kw1Var.g4 != 3 || ((pa7Var = messageObject.C) != null && pa7Var.Q1() == kw1Var.c()))) {
                                        int i2 = kw1Var.g4;
                                        if (i2 == 2 || i2 == 1) {
                                            kw1Var.p9.p(i);
                                            kw1Var.finishFragment();
                                            return;
                                        }
                                        if (bArr != 0) {
                                            kw1Var.k8 = bArr;
                                        } else if (num != null) {
                                            kw1Var.j8 = num;
                                        } else {
                                            TLRPC.Message message5 = messageObject.k;
                                            if (message5 != null && (messageReplyHeader5 = message5.reply_to) != null && messageReplyHeader5.quote) {
                                                kw1Var.g8 = true;
                                                kw1Var.i8 = messageReplyHeader5.quote_text;
                                                kw1Var.l8 = r9;
                                                kw1Var.f8 = true;
                                            }
                                        }
                                        md7 md7Var = new md7((Object) this, i, (Object) messageObject, (Object) num, (Object) bArr, (byte) 10);
                                        if (!kw1Var.D0.O) {
                                            md7Var.run();
                                            return;
                                        }
                                        kw1Var.G3 = false;
                                        kw1Var.Lb(false, true, false);
                                        kw1Var.pd(kw1Var.getMediaDataController().e0(), kw1Var.getMediaDataController().f1, kw1Var.getMediaDataController().k0());
                                        bm.g3(md7Var, 80L);
                                        return;
                                    }
                                    Integer num2 = num;
                                    byte[] bArr3 = bArr;
                                    if (LaunchActivity.H1 != null) {
                                        u11 u11Var = kw1Var.yc;
                                        if (u11Var != null) {
                                            u11Var.a(false);
                                            kw1Var.yc = null;
                                        }
                                        LaunchActivity launchActivity = LaunchActivity.H1;
                                        final su suVar = new su(this, messageObject, vd2Var);
                                        kw1Var.yc = suVar;
                                        int f1 = messageObject.f1();
                                        ArrayList arrayList = launchActivity.e0;
                                        if (j < 0 && (M02 = xi7.s1(launchActivity.P).M0(Long.valueOf(-j))) != null && we2.c0(M02)) {
                                            suVar.d();
                                            final byte b2 = 0;
                                            launchActivity.l0(j, Integer.valueOf(i), str3, num2, bArr3, new Runnable() { // from class: i66
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b3 = b2;
                                                    su suVar2 = suVar;
                                                    switch (b3) {
                                                        case 0:
                                                            String str5 = LaunchActivity.C1;
                                                            suVar2.c(false);
                                                            break;
                                                        default:
                                                            String str6 = LaunchActivity.C1;
                                                            suVar2.c(false);
                                                            break;
                                                    }
                                                }
                                            }, f1, r9);
                                            return;
                                        }
                                        String str5 = str3;
                                        int i3 = r9;
                                        suVar.d();
                                        Bundle bundle = new Bundle();
                                        if (j >= 0) {
                                            bundle.putLong("user_id", j);
                                        } else {
                                            long j3 = -j;
                                            TLRPC.Chat M03 = xi7.s1(launchActivity.P).M0(Long.valueOf(j3));
                                            if (M03 != null && M03.forum) {
                                                final byte b3 = 1;
                                                launchActivity.l0(j, Integer.valueOf(i), str5, num2, bArr3, new Runnable() { // from class: i66
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        byte b32 = b3;
                                                        su suVar2 = suVar;
                                                        switch (b32) {
                                                            case 0:
                                                                String str52 = LaunchActivity.C1;
                                                                suVar2.c(false);
                                                                break;
                                                            default:
                                                                String str6 = LaunchActivity.C1;
                                                                suVar2.c(false);
                                                                break;
                                                        }
                                                    }
                                                }, f1, i3);
                                                return;
                                            }
                                            bundle.putLong("chat_id", j3);
                                        }
                                        bundle.putInt("message_id", i);
                                        e eVar = !arrayList.isEmpty() ? (e) k10.g(1, arrayList) : null;
                                        if (eVar == null || xi7.s1(launchActivity.P).C(bundle, eVar, null, null)) {
                                            bm.f3(new v56(launchActivity, bundle, bArr3, i, num2, str5, i3, j, suVar, eVar));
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
                                m41.b0(kw1Var).Q(R.raw.error, 36, kh6.M0((message6 == null && (messageReplyHeader3 = message6.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? we2.T(M0) ? 2131746098 : 2131746099 : 2131746097 : (M0 == null && M0.megagroup) ? 2131745920 : !we2.T(M0) ? 2131745921 : 2131745922, null)).k(true);
                            } else {
                                messageObject.d1 = true;
                                kw1Var.ad(messageObject, true);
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
                    m41.b0(kw1Var).Q(R.raw.error, 36, kh6.M0((message62 == null && (messageReplyHeader3 = message62.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? we2.T(M0) ? 2131746098 : 2131746099 : 2131746097 : (M0 == null && M0.megagroup) ? 2131745920 : !we2.T(M0) ? 2131745921 : 2131745922, null)).k(true);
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
                m41.b0(kw1Var).Q(R.raw.error, 36, kh6.M0((message622 == null && (messageReplyHeader3 = message622.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? we2.T(M0) ? 2131746098 : 2131746099 : 2131746097 : (M0 == null && M0.megagroup) ? 2131745920 : !we2.T(M0) ? 2131745921 : 2131745922, null)).k(true);
            }
            num = Integer.valueOf(messageReplyHeader7.todo_item_id);
            str = null;
            str2 = str;
            bArr = str;
            long j22 = kw1Var.l6;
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
            m41.b0(kw1Var).Q(R.raw.error, 36, kh6.M0((message6222 == null && (messageReplyHeader3 = message6222.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? we2.T(M0) ? 2131746098 : 2131746099 : 2131746097 : (M0 == null && M0.megagroup) ? 2131745920 : !we2.T(M0) ? 2131745921 : 2131745922, null)).k(true);
        }
    }

    @Override // pd2
    public final void G1(vd2 vd2Var, TLObject tLObject, boolean z) {
        jq5 jq5Var;
        int i;
        int i2;
        jq5 jq5Var2;
        kw1 kw1Var = this.a;
        if (kw1Var.getParentActivity() == null || tLObject == null) {
            return;
        }
        jq5Var = ((e) kw1Var).parentLayout;
        if (jq5Var != null) {
            jq5Var2 = ((e) kw1Var).parentLayout;
            if (((ActionBarLayout) jq5Var2).w()) {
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
            if (we2.V(z2 ? (TLRPC.Chat) tLObject : null)) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                i = ((e) kw1Var).currentAccount;
                long j = -chat.id;
                long j2 = chat.min ? 0L : chat.access_hash;
                i2 = ((e) kw1Var).currentAccount;
                rd4 rd4Var = new rd4(j, j2, 0, "open_channel", null, "channel_rec", null, od4.g(i2), Utilities.b.nextLong());
                String i3 = od4.i(i);
                if (i3 != null) {
                    od4.e.postRunnable(new hd4(i3, rd4Var, b));
                }
            }
            kw1Var.presentFragment(new kw1(bundle));
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, kw1Var.getResourceProvider(), kw1Var.getParentActivity());
        lxb.h(nwb.G8, kw1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        c8 c8Var = new c8(kw1Var.getParentActivity(), false, false);
        c8Var.k(kh6.M0(2131747477, null), R.drawable.msg_channel, null);
        c8Var.setMinimumWidth(dv7.p2);
        c8Var.setOnClickListener(new u81(this, (byte) 10));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        c8 c8Var2 = new c8(kw1Var.getParentActivity(), false, false);
        c8Var2.k(kh6.M0(2131746328, null), R.drawable.msg_addbot, null);
        c8Var2.setMinimumWidth(dv7.p2);
        c8Var2.setOnClickListener(new c0(this, (TLRPC.Chat) tLObject, vd2Var, (byte) 19));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
        kw1 kw1Var2 = new kw1(bundle);
        kw1Var2.ia = true;
        kw1Var.presentFragmentAsPreviewWithMenu(kw1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
        kw1Var.p5();
    }

    @Override // pd2
    public final boolean H0(vd2 vd2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        int i;
        int i2;
        boolean m3 = pa7.m3(vd2Var.getMessageObject().k);
        kw1 kw1Var = this.a;
        if (m3) {
            TLRPC.Message message = vd2Var.getMessageObject().k;
            long n = gi3.n(message != null ? message.from_id : null);
            m41 b0 = m41.b0(kw1Var);
            i2 = ((e) kw1Var).currentAccount;
            b0.Q(R.raw.passcode_lock_close, 36, bm.V2(kh6.a0(null, null, 2131743673, gi3.k(i2, n)))).k(true);
            return false;
        }
        if (!vd2Var.getMessageObject().q()) {
            TLRPC.Message message2 = vd2Var.getMessageObject().k;
            long n2 = gi3.n(message2 != null ? message2.from_id : null);
            m41 b02 = m41.b0(kw1Var);
            i = ((e) kw1Var).currentAccount;
            b02.Q(R.raw.passcode_lock_close, 36, bm.V2(kh6.a0(null, null, 2131743674, gi3.k(i, n2)))).k(true);
            return false;
        }
        if (!kw1Var.getUserConfig().p()) {
            m41.b0(kw1Var).Q(R.raw.star_premium_2, 36, bm.Q2(kh6.M0(2131743650, null), -1, 2, new dv1(this, (byte) 9), null)).k(true);
            return false;
        }
        final long M = we2.M(kw1Var.e, kw1Var.s8, true);
        final qfa sendMessagesHelper = kw1Var.getSendMessagesHelper();
        final pa7 messageObject = vd2Var.getMessageObject();
        sendMessagesHelper.getClass();
        if (messageObject == null) {
            return true;
        }
        final int hash = Objects.hash(Long.valueOf(pa7.B0(messageObject.k)), Integer.valueOf(messageObject.f1()), Integer.valueOf(todoItem.id));
        sendMessagesHelper.I.put(Integer.valueOf(hash), Boolean.valueOf(z));
        TLRPC.TL_messages_toggleTodoCompleted tL_messages_toggleTodoCompleted = new TLRPC.TL_messages_toggleTodoCompleted();
        tL_messages_toggleTodoCompleted.msg_id = messageObject.f1();
        tL_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().j1(pa7.B0(messageObject.k));
        if (z) {
            tL_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
        } else {
            tL_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
        }
        sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_toggleTodoCompleted, new RequestDelegate() { // from class: bfa
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                qfa qfaVar = qfa.this;
                final boolean z2 = z;
                if (tL_error == null) {
                    final ml7 messagesStorage = qfaVar.getMessagesStorage();
                    pa7 pa7Var = messageObject;
                    final long B0 = pa7.B0(pa7Var.k);
                    final int f1 = pa7Var.f1();
                    final int i3 = todoItem.id;
                    final long e = messagesStorage.getUserConfig().e();
                    final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                    dr3 dr3Var = messagesStorage.a;
                    final long j = M;
                    dr3Var.b(new Runnable() { // from class: rk7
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
                            ml7 ml7Var = ml7.this;
                            long j2 = B0;
                            int i4 = f1;
                            long j3 = e;
                            long j4 = j;
                            int i5 = i3;
                            boolean z3 = z2;
                            int i6 = currentTime;
                            SQLiteCursor sQLiteCursor3 = null;
                            try {
                                sQLiteCursor = ml7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
                                try {
                                    if (sQLiteCursor.next() && (byteBufferValue2 = sQLiteCursor.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), true);
                                        TLdeserialize.readAttachPath(byteBufferValue2, j3);
                                        byteBufferValue2.reuse();
                                        sQLiteCursor.dispose();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                                            pa7.a6(ml7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia, i5, z3, i6);
                                            sQLitePreparedStatement = ml7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                                            try {
                                                sQLitePreparedStatement.requery();
                                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                                pa7.r5(TLdeserialize);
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
                                                    mf4.g(e, true);
                                                    if (sQLiteCursor != null) {
                                                        sQLiteCursor.dispose();
                                                        sQLiteCursor = null;
                                                    }
                                                    if (sQLitePreparedStatement2 != null) {
                                                        sQLitePreparedStatement2.dispose();
                                                        sQLitePreparedStatement3 = null;
                                                        if (ml7Var.u0(5, j2)) {
                                                        }
                                                    } else {
                                                        sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                                        if (ml7Var.u0(5, j2)) {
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
                                if (ml7Var.u0(5, j2)) {
                                    try {
                                        sQLiteCursor2 = sQLiteCursor;
                                        try {
                                            queryFinalized = ml7Var.b.queryFinalized("SELECT data FROM messages_topics WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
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
                                            mf4.g(e, true);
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
                                            pa7.a6(ml7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia2, i5, z3, i6);
                                            queryFinalized.dispose();
                                            try {
                                                SQLitePreparedStatement executeFast = ml7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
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
                                                        mf4.g(e, true);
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
                    qfaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                }
                bm.f3(new c94((Object) qfaVar, hash, z2, (byte) 3));
            }
        });
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v9, types: [org.telegram.tgnet.TLRPC$ChatParticipant] */
    /* JADX WARN: Type inference failed for: r8v0, types: [uv1] */
    @Override // pd2
    public final void H1(vd2 vd2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull N0;
        TLRPC.User currentUser = vd2Var.getCurrentUser();
        kw1 kw1Var = this.a;
        if (!bm.F1(kw1Var.getParentActivity()) || (chat = kw1Var.e) == null || currentUser == null || we2.V(chat)) {
            return;
        }
        xi7 messagesController = kw1Var.getMessagesController();
        long j = kw1Var.e.id;
        long j2 = currentUser.id;
        wn6 wn6Var = (wn6) messagesController.s1.f(j);
        if (wn6Var == null && (N0 = messagesController.N0(j)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j2) {
                    break;
                }
            }
        }
        chatParticipant = (TLObject) wn6Var.f(j2);
        d(vd2Var, chatParticipant);
    }

    @Override // pd2
    public final boolean J() {
        SparseArray[] sparseArrayArr = this.a.o6;
        return sparseArrayArr[1].size() + sparseArrayArr[0].size() > 0;
    }

    @Override // pd2
    public final void J0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        kw1 kw1Var = this.a;
        if (kw1Var.a8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) rpb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (kw1Var.getParentActivity() != null) {
            if (kw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || rpb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                ys1 ys1Var = kw1Var.a0;
                pa7 messageObject = vd2Var.getMessageObject();
                pa7 messageObject2 = vd2Var.getMessageObject();
                or1 or1Var = null;
                String str = tL_inlineButtonTypeUrl != null ? tL_inlineButtonTypeUrl.url : null;
                u11 u11Var = kw1Var.yc;
                if (u11Var != null) {
                    u11Var.a(true);
                    kw1Var.yc = null;
                }
                if (str == null || vd2Var.getMessageObject() == null) {
                    kw1Var.yc = null;
                } else {
                    or1Var = new or1(kw1Var, vd2Var.getMessageObject().f1(), str, vd2Var, (byte) 1);
                    kw1Var.yc = or1Var;
                }
                ys1Var.u0(keyboardButtonProto, messageObject, messageObject2, or1Var);
            }
        }
    }

    @Override // pd2
    public final void J1(vd2 vd2Var) {
        pa7 messageObject = vd2Var.getMessageObject();
        kw1 kw1Var = this.a;
        kw1Var.v5 = messageObject;
        kw1Var.C7();
    }

    @Override // pd2
    public final void K0(vd2 vd2Var) {
        int i;
        int i2;
        ks1 ks1Var;
        pa7 primaryMessageObject = vd2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.c3 = !primaryMessageObject.c3;
            primaryMessageObject.M1 = true;
            kw1 kw1Var = this.a;
            hs1 hs1Var = kw1Var.A0;
            if (hs1Var != null && (ks1Var = kw1Var.C0) != null && ks1Var.y < 0) {
                for (int childCount = hs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = kw1Var.A0.getChildAt(childCount);
                    kw1Var.A0.getClass();
                    i = RecyclerView.S(childAt);
                    if (i >= 0) {
                        if (!(childAt instanceof vd2)) {
                            if (childAt instanceof pm1) {
                                i2 = kw1Var.h7(childAt);
                                break;
                            }
                        } else {
                            if (((vd2) childAt).getCurrentMessagesGroup() == null) {
                                i2 = kw1Var.h7(childAt);
                                break;
                            }
                        }
                    }
                }
            }
            i = -1;
            i2 = 0;
            kw1Var.bd(primaryMessageObject, false);
            yl5 yl5Var = kw1Var.P1;
            if (yl5Var != null) {
                yl5Var.f(true);
            }
            if (i < 0 || vd2Var.getCurrentMessagesGroup() != null) {
                return;
            }
            kw1Var.C0.g1(i, i2);
        }
    }

    @Override // pd2
    public final em8 K1() {
        return this.a.Va;
    }

    @Override // pd2
    public final void L(vd2 vd2Var, CharacterStyle characterStyle, boolean z) {
        c12 c12Var;
        kw1 kw1Var = this.a;
        if (!z && (c12Var = kw1Var.c4) != null) {
            c12Var.b(vd2Var.getMessageObject(), characterStyle instanceof zgc ? "@" : (!(characterStyle instanceof URLSpan) || (characterStyle instanceof xr4)) ? null : ((URLSpan) characterStyle).getURL());
        }
        kw1Var.m6(characterStyle, z, vd2Var.getMessageObject(), vd2Var);
    }

    @Override // pd2
    public final void L1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new im2(str2, str, false), 0, spannableString.length(), 33);
        bm.g(spannableString);
        m41.b0(this.a).i(kh6.M0(2131751980, null)).j();
    }

    @Override // pd2
    public final boolean M() {
        kw1 kw1Var = this.a;
        return bkc.B(kw1Var.f) || bkc.D(kw1Var.f);
    }

    @Override // pd2
    public final void M0(vd2 vd2Var, float f, float f2) {
        this.a.Y5(vd2Var, true, false, f, f2, false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[RETURN] */
    @Override // pd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean M1(long j) {
        TLRPC.ChatFull N0;
        kw1 kw1Var = this.a;
        TLRPC.Chat chat = kw1Var.e;
        if (chat != null && !we2.V(chat)) {
            xi7 messagesController = kw1Var.getMessagesController();
            long j2 = kw1Var.e.id;
            if (j2 == j) {
                messagesController.getClass();
                return true;
            }
            wn6 wn6Var = (wn6) messagesController.s1.f(j2);
            if (wn6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
                for (int i = 0; i < N0.participants.participants.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                    if (chatParticipant.user_id == j) {
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            return true;
                        }
                    }
                }
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) wn6Var.f(j);
            if ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant instanceof TLRPC.TL_channelParticipantCreator)) {
            }
        }
        return false;
    }

    @Override // pd2
    public final int N() {
        return this.a.g4;
    }

    @Override // pd2
    public final String N0(vd2 vd2Var) {
        kw1 kw1Var;
        int i;
        if (vd2Var.getMessageObject() == null || (i = (kw1Var = this.a).uc) == 0 || i != vd2Var.getMessageObject().f1() || kw1Var.vc != 3) {
            return null;
        }
        return kw1Var.xc;
    }

    @Override // pd2
    public final void N1(vd2 vd2Var, lb8 lb8Var) {
        TLRPC.Message message;
        if (vd2Var == null) {
            lb8Var.run();
            return;
        }
        pa7 messageObject = vd2Var.getMessageObject();
        if (messageObject == null || ((messageObject.o4() && !messageObject.Z2()) || (message = messageObject.k) == null || message.rich_message == null)) {
            lb8Var.run();
        } else {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
        }
    }

    @Override // pd2
    public final void O(vd2 vd2Var) {
        pa7 primaryMessageObject = vd2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.bd(primaryMessageObject, false);
    }

    @Override // pd2
    public final void O0(vd2 vd2Var) {
        float M;
        if (vd2Var.getMessageObject().z3()) {
            S0();
            return;
        }
        kw1 kw1Var = this.a;
        if (kw1Var.A3 || kw1Var.A0 == null || kw1Var.getParentActivity() == null || kw1Var.fragmentView == null) {
            return;
        }
        if (kw1Var.J2 == null) {
            int indexOfChild = kw1Var.m1.indexOfChild(kw1Var.U);
            if (indexOfChild == -1) {
                return;
            }
            yl5 x4 = kw1Var.x4(250.0f, 3, indexOfChild + 1, false);
            kw1Var.J2 = x4;
            x4.u(kh6.M0(2131749067, null));
        }
        pa7 messageObject = vd2Var.getMessageObject();
        if (messageObject != null) {
            TLRPC.User currentUser = vd2Var.getCurrentUser();
            if (currentUser == null || currentUser.id != 0) {
                float M2 = bm.M(22.0f);
                M = (messageObject.P3() || !vd2Var.y9 || vd2Var.j9 == null) ? M2 : bm.M(20.0f) + M2;
            } else {
                M = (vd2Var.getMeasuredHeight() - Math.max(0, vd2Var.getBottom() - ((View) vd2Var.getParent()).getMeasuredHeight())) - bm.M(50.0f);
            }
            if (kw1Var.w7(vd2Var, M) > bm.M(80.0f)) {
                kw1Var.J2.x(kw1Var.v7(vd2Var, vd2Var.getForwardNameCenterX()), kw1Var.w7(vd2Var, M) - bm.M(4.0f), true);
            }
        }
    }

    @Override // pd2
    public final void O1(vd2 vd2Var) {
        pa7 messageObject = vd2Var.getMessageObject();
        if (messageObject == null || messageObject.D != 27) {
            return;
        }
        messageObject.Z5();
        messageObject.M1 = true;
        vd2Var.I1();
        vd2Var.requestLayout();
        this.a.D0.M(messageObject, false, false);
    }

    @Override // pd2
    public final int P(vd2 vd2Var) {
        yo8 yo8Var;
        kw1 kw1Var = this.a;
        if (!kw1Var.Bd.f || (yo8Var = kw1Var.Kd) == null || yo8Var.n != vd2Var || yo8Var.a.getWidth() <= 0) {
            return 0;
        }
        return kw1Var.Kd.a.getHeight();
    }

    @Override // pd2
    public final void Q(vd2 vd2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        kw1 kw1Var = this.a;
        if (kw1Var.getParentActivity() != null) {
            if (kw1Var.wa == null) {
                q99 q99Var = new q99(kw1Var.getParentActivity());
                kw1Var.wa = q99Var;
                kw1Var.m1.addView(q99Var, k1f.e(-1, -1, 48));
            }
            q99 q99Var2 = kw1Var.wa;
            HashMap hashMap = q99Var2.a;
            ArrayList arrayList = q99Var2.c;
            arrayList.clear();
            int i = q99Var2.d;
            njc h = njc.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.W) {
                ArrayList arrayList2 = dy6.d0(i).j1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && xi7.s1(i).X1(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = xi7.s1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !gi3.B(j3)) {
                        if (gi3.D(dialog.id)) {
                            TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(dialog.id));
                            if (X1 != null && !bkc.v(X1) && !bkc.z(X1) && !bkc.C(X1.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-dialog.id));
                            if (M0 != null && !M0.forum && !we2.r0(M0) && ((!M0.gigagroup || we2.N(M0)) && (!we2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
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
            String b = q99.b(vd2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && gi3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                p99 p99Var = new p99(q99Var2, vd2Var, arrayList5, new rz8(q99Var2, b, (byte) 23));
                p99Var.setBounds(0, 0, q99Var2.getMeasuredWidth(), q99Var2.getMeasuredHeight());
                p99Var.setCallback(q99Var2);
                if (hashMap.containsKey(b)) {
                    return;
                }
                hashMap.put(b, p99Var);
            }
        }
    }

    @Override // pd2
    public final tw1 R() {
        return this.a.Oc;
    }

    @Override // pd2
    public final boolean R0(vd2 vd2Var, TL_iv.PageBlock pageBlock) {
        pa7 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (vd2Var != null && pageBlock != null) {
            kw1 kw1Var = this.a;
            if (kw1Var.getParentActivity() != null && (messageObject = vd2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.y2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.y2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    xr9 xr9Var = (xr9) arrayList2.get(i);
                    if (xr9Var instanceof ks9) {
                        arrayList.add(((ks9) xr9Var).t0);
                    } else if (xr9Var instanceof ws9) {
                        arrayList.add(((ws9) xr9Var).t0);
                    } else if (xr9Var instanceof cs9) {
                        ArrayList arrayList3 = ((cs9) xr9Var).a0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((rr9) obj).b);
                        }
                    } else if (xr9Var instanceof os9) {
                        ArrayList arrayList4 = ((os9) xr9Var).a0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((rr9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.T1(null, kw1Var, null);
                    return r0.m1(null, null, null, null, null, null, null, indexOf, new bv1(kw1Var, arrayList), null, 0L, 0L, 0L, true, new av1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override // pd2
    public final void S(pa7 pa7Var) {
        this.a.s.put(pa7Var, Boolean.TRUE);
    }

    @Override // pd2
    public final void S0() {
        kw1 kw1Var = this.a;
        kw1Var.i6();
        UndoView undoView = kw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, kw1Var.l6, null);
    }

    @Override // pd2
    public final boolean S1(pa7 pa7Var) {
        return !this.a.s.containsKey(pa7Var);
    }

    @Override // pd2
    public final void T(vd2 vd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        pr1 pr1Var;
        int i;
        xh7 xh7Var;
        pa7 messageObject = vd2Var.getMessageObject();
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
                        TLRPC.TL_message O5 = kw1.O5(message);
                        if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                            O5.attachPath = tL_messageExtendedMedia.attachPath;
                        } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                            O5.attachPath = message.attachPath;
                        }
                        O5.media = tL_messageExtendedMedia.media;
                        O5.noforwards = true;
                        arrayList.add(new pa7(messageObject.K1, O5, false, true));
                    }
                }
                if (i2 <= -1 || arrayList.isEmpty()) {
                    return;
                }
                PhotoViewer r0 = PhotoViewer.r0();
                kw1 kw1Var = this.a;
                r0.T1(null, kw1Var, kw1Var.Da);
                PhotoViewer.r0().n1(arrayList, i2, this.a.a(), 0L, 0L, this.a.gb);
                return;
            }
            return;
        }
        kw1 kw1Var2 = this.a;
        u11 u11Var = kw1Var2.yc;
        if (u11Var != null) {
            u11Var.a(true);
            kw1Var2.yc = null;
        }
        if (vd2Var.getMessageObject() == null) {
            kw1Var2.yc = null;
            pr1Var = null;
        } else {
            pr1Var = new pr1(kw1Var2, vd2Var.getMessageObject().f1(), vd2Var, b);
            kw1Var2.yc = pr1Var;
        }
        i = ((e) this.a).currentAccount;
        s5b v = s5b.v(i, false);
        Objects.requireNonNull(pr1Var);
        wj1 wj1Var = new wj1(pr1Var, (byte) 12);
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        iwb F = s5b.F();
        if (messageObject == null || context == null) {
            xh7Var = null;
        } else {
            long B0 = pa7.B0(messageObject.k);
            int f1 = messageObject.f1();
            TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
            tL_inputInvoiceMessage.peer = xi7.s1(v.a).j1(B0);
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
            xh7Var = new xh7(v, ConnectionsManager.getInstance(v.a).sendRequest(tL_payments_getPaymentForm, new jv0((Object) v, (Object) messageObject, (Object) tL_inputInvoiceMessage, (Object) wj1Var, (byte) 25)), (byte) 24);
        }
        if (xh7Var != null) {
            pr1Var.b = xh7Var;
            pr1Var.d();
        }
    }

    @Override // pd2
    public final void U1(vd2 vd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        a aVar;
        pa7 messageObject;
        if (chat == null) {
            return;
        }
        kw1 kw1Var = this.a;
        aVar = ((e) kw1Var).actionBar;
        if (aVar.C() || kw1Var.b8()) {
            kw1Var.Ra(vd2Var, f, f2, true);
            return;
        }
        if (z || !chat.signature_profiles || (messageObject = vd2Var.getMessageObject()) == null || pa7.B0(messageObject.k) == 1271266957) {
            i(vd2Var, chat, i, z);
        } else {
            kw1Var.Ea(gi3.n(messageObject.k.from_id));
        }
    }

    @Override // pd2
    public final void V(vd2 vd2Var, TLRPC.User user, float f, float f2) {
        a aVar;
        kw1 kw1Var = this.a;
        aVar = ((e) kw1Var).actionBar;
        boolean z = true;
        if (aVar.C() || kw1Var.b8()) {
            kw1Var.Ra(vd2Var, f, f2, true);
            return;
        }
        if (vd2Var != null && vd2Var.getMessageObject() != null && vd2Var.getMessageObject().r4()) {
            t1(vd2Var, 10);
            return;
        }
        if (!we2.c0(kw1Var.e) && !kw1Var.j8()) {
            z = false;
        }
        n(user, z);
    }

    @Override // pd2
    public final void V1(vd2 vd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        kw1 kw1Var = this.a;
        kw1Var.getSendMessagesHelper().m0(true, vd2Var.getMessageObject(), keyboardInlineButton, null, null, kw1Var);
    }

    @Override // pd2
    public final void W0(vd2 vd2Var) {
        kw1 kw1Var = this.a;
        if (!kw1Var.getMessagesController().h5()) {
            de deVar = new de(3, null, kw1Var.getParentActivity());
            deVar.r(200L);
            kw1Var.getMessagesController().R0(new rd(this, deVar, vd2Var, (byte) 11));
        } else {
            if (vd2Var.getMessageObject() != null) {
                vd2Var.getMessageObject().t2 = Boolean.FALSE;
            }
            vd2Var.I3();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // pd2
    public final boolean W1(vd2 vd2Var, final TLRPC.User user) {
        char c;
        int i;
        gd0 b;
        int i2;
        ct1 ct1Var;
        bt1 bt1Var;
        final byte b2 = 0;
        if (!h()) {
            return false;
        }
        kw1 kw1Var = this.a;
        final byte b3 = 1;
        ?? r2 = (kw1Var.e == null || ((ct1Var = kw1Var.d1) != null && ct1Var.getVisibility() == 0) || ((bt1Var = kw1Var.T) != null && bt1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat = kw1Var.e;
        ?? r4 = (chat == null || !(kw1Var.s4 == 0 || kw1Var.x4) || (we2.T(chat) && !kw1Var.e.megagroup)) ? 0 : 1;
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
        TLRPC.UserFull Y1 = kw1Var.getMessagesController().Y1(user.id);
        if (Y1 != null) {
            b = gd0.c(user, Y1, md0VarArr);
            if (!hl4.i(b)) {
                i2 = ((e) kw1Var).classGuid;
                b = gd0.b(user, i2, md0VarArr);
            }
        } else {
            i = ((e) kw1Var).classGuid;
            b = gd0.b(user, i, md0VarArr);
        }
        if (hl4.i(b)) {
            hl4.r().J((ViewGroup) kw1Var.fragmentView, kw1Var.Da, b, new cf((Object) this, (Object) vd2Var, (Object) user, (byte) 15));
            return true;
        }
        wz5 K = wz5.K(kw1Var, vd2Var);
        K.b(R.drawable.msg_openprofile, kh6.M0(2131747452, null), new Runnable(this) { // from class: iv1
            public final /* synthetic */ uv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b2;
                TLRPC.User user2 = user;
                uv1 uv1Var = this.b;
                switch (b5) {
                    case 0:
                        uv1Var.n(user2, false);
                        break;
                    case 1:
                        uv1Var.c(user2);
                        break;
                    default:
                        uv1Var.a.Ca(user2);
                        break;
                }
            }
        }, false);
        K.b(R.drawable.msg_discussion, kh6.M0(2131745265, null), new yo1(this, vd2Var, user, (byte) 7), false);
        K.l(R.drawable.msg_mention, kh6.M0(2131748344, null), new Runnable(this) { // from class: iv1
            public final /* synthetic */ uv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b3;
                TLRPC.User user2 = user;
                uv1 uv1Var = this.b;
                switch (b5) {
                    case 0:
                        uv1Var.n(user2, false);
                        break;
                    case 1:
                        uv1Var.c(user2);
                        break;
                    default:
                        uv1Var.a.Ca(user2);
                        break;
                }
            }
        }, r2);
        K.l(R.drawable.msg_search, kh6.M0(2131753743, null), new Runnable(this) { // from class: iv1
            public final /* synthetic */ uv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TLRPC.User user2 = user;
                uv1 uv1Var = this.b;
                switch (b5) {
                    case 0:
                        uv1Var.n(user2, false);
                        break;
                    case 1:
                        uv1Var.c(user2);
                        break;
                    default:
                        uv1Var.a.Ca(user2);
                        break;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -bm.M(48.0f));
        K.c0();
        return true;
    }

    @Override // pd2
    public final void X(int i) {
        int i2;
        SpannableStringBuilder V2;
        int i3;
        byte b = 3;
        byte b2 = 2;
        byte b3 = 1;
        kw1 kw1Var = this.a;
        try {
            if (i == 0) {
                kw1Var.t5();
                vt1 vt1Var = kw1Var.O3;
                if (vt1Var != null) {
                    vt1Var.l(0L, 84, null, new dv1(this, b3));
                    kw1Var.O3.performHapticFeedback(3, 2);
                    return;
                }
                return;
            }
            if (i == 1) {
                String x = kh6.x(kw1Var.getMessagesController().K3, true);
                if (kw1Var.getMessagesController().K3 > 0) {
                    i3 = ((e) kw1Var).currentAccount;
                    V2 = bm.V2(kh6.G(gbc.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) kw1Var).currentAccount;
                    V2 = bm.V2(kh6.G(gbc.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                m41.b0(kw1Var).G(R.raw.transcribe, 6, V2).k(true);
                kw1Var.fragmentView.performHapticFeedback(3, 2);
                return;
            }
            if (i == 2 || i == 3) {
                String x2 = kh6.x(kw1Var.getMessagesController().K3, true);
                m41 b0 = m41.b0(kw1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) bm.V2(kh6.G(kw1Var.getMessagesController().J3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ").append(i == 2 ? bm.Q2(kh6.M0(2131743556, null), -1, 0, new dv1(this, b2), null) : kw1Var.getMessagesController().K3 <= 0 ? "" : bm.Q2(kh6.a0(null, null, 2131743555, x2), -1, 0, new dv1(this, b), null));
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

    @Override // pd2
    public final void X0(vd2 vd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.o6(vd2Var, reactionCount, z, f, f2);
    }

    @Override // pd2
    public final boolean X1(vd2 vd2Var) {
        pa7 messageObject = vd2Var == null ? null : vd2Var.getMessageObject();
        if (messageObject == null || messageObject.k == null) {
            return false;
        }
        kw1 kw1Var = this.a;
        return (kw1Var.g4 == 1 || kw1Var.Z7() || messageObject.k.noforwards || messageObject.D == 29) ? false : true;
    }

    @Override // pd2
    public final boolean Y() {
        return this.a.g4 == 0;
    }

    @Override // pd2
    public final CharacterStyle Z(vd2 vd2Var) {
        kw1 kw1Var;
        int i;
        if (vd2Var.getMessageObject() == null || (i = (kw1Var = this.a).uc) == 0 || i != vd2Var.getMessageObject().f1() || kw1Var.vc != 1) {
            return null;
        }
        return kw1Var.wc;
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        kw1 kw1Var = this.a;
        ys1 ys1Var = kw1Var.a0;
        if (ys1Var != null) {
            CharSequence fieldText = ys1Var.getFieldText();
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
            String K = we2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                kw1Var.a0.setFieldText(spannableStringBuilder);
                bm.g3(new dv1(this, (byte) 6), 200L);
            }
        }
    }

    @Override // pd2
    public final void a1(vd2 vd2Var) {
        int i;
        tg2 tg2Var;
        ka7 ka7Var;
        int i2;
        kw1 kw1Var = this.a;
        q99 q99Var = kw1Var.wa;
        if (q99Var != null) {
            HashMap hashMap = q99Var.a;
            p99 p99Var = (p99) hashMap.get(q99.b(vd2Var));
            e41 e41Var = null;
            pa7 pa7Var = p99Var != null ? p99Var.F : null;
            p99 p99Var2 = (p99) kw1Var.wa.a.get(q99.b(vd2Var));
            long j = (p99Var2 == null || (i2 = p99Var2.S) == -1) ? 0L : p99Var2.x[i2].d;
            if (pa7Var != null && j != 0) {
                Activity parentActivity = kw1Var.getParentActivity();
                i = ((e) kw1Var).currentAccount;
                if (!dk.h(parentActivity, i, j, false)) {
                    ArrayList arrayList = (pa7Var.d1() == 0 || (ka7Var = (ka7) kw1Var.P6.f(pa7Var.d1())) == null) ? null : ka7Var.d;
                    if (arrayList == null) {
                        arrayList = bh4.t(pa7Var);
                    }
                    boolean z = j == njc.h(njc.t0).n;
                    long j2 = j;
                    tg2 tg2Var2 = new tg2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        tg2Var2.run();
                        tg2Var = null;
                    } else {
                        tg2Var = tg2Var2;
                    }
                    e41Var = m41.v(kw1Var.getParentActivity(), kw1Var, null, 1, j2, 1, kw1Var.getThemedColor(nwb.uj), kw1Var.getThemedColor(nwb.wj), 5000, false, tg2Var);
                    e41Var.k = true;
                    e41Var.k(e41Var.e instanceof p31);
                }
            }
            p99 p99Var3 = (p99) hashMap.get(q99.b(vd2Var));
            if (p99Var3 != null) {
                if (e41Var == null) {
                    p99Var3.S = -1;
                    p99Var3.d();
                    return;
                }
                i31 i31Var = e41Var.e;
                if (!(i31Var instanceof l31)) {
                    p99Var3.d();
                    return;
                }
                l31 l31Var = (l31) i31Var;
                p99Var3.X = l31Var;
                l31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = p99Var3.X.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new z(p99Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override // pd2
    public final boolean b() {
        a aVar;
        a aVar2;
        boolean z;
        kw1 kw1Var = this.a;
        aVar = ((e) kw1Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) kw1Var).actionBar;
        if (aVar2.C() || kw1Var.b8()) {
            return false;
        }
        z = ((e) kw1Var).inPreviewMode;
        return !z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pd2
    public final void b2(vd2 vd2Var, float f, float f2) {
        pa7 messageObject = vd2Var.getMessageObject();
        int i = messageObject.D;
        kw1 kw1Var = this.a;
        if (i != 16) {
            kw1Var.Y5(vd2Var, true, false, f, f2, messageObject.J3(), false, false);
            return;
        }
        TLRPC.MessageAction messageAction = messageObject.k.action;
        int i2 = 0;
        if (!(messageAction instanceof TLRPC.TL_messageActionConferenceCall)) {
            TLRPC.User user = kw1Var.f;
            if (user != null) {
                boolean J4 = messageObject.J4();
                TLRPC.UserFull userFull = kw1Var.t8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                ptc.m(user, J4, i2, kw1Var.getParentActivity(), kw1Var.getMessagesController().Y1(kw1Var.f.id), kw1Var.getAccountInstance());
                return;
            }
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(Long.valueOf(kw1Var.a()));
        ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
        int size = arrayList.size();
        while (i2 < size) {
            TLRPC.Peer peer = arrayList.get(i2);
            i2++;
            hashSet.add(Long.valueOf(gi3.n(peer)));
        }
        TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
        tL_inputGroupCallInviteMessage.msg_id = messageObject.f1();
        de deVar = new de(3, null, kw1Var.getParentActivity());
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallInviteMessage;
        getgroupcall.limit = kw1Var.getMessagesController().n4.H3.f();
        deVar.setOnCancelListener(new pu0(this, kw1Var.getConnectionsManager().sendRequest(getgroupcall, new qo0((Object) this, (Object) deVar, (Object) hashSet, (Object) tL_inputGroupCallInviteMessage, (Object) messageObject, (byte) 5)), (byte) 2));
        deVar.r(600L);
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        kw1 kw1Var = this.a;
        ys1 ys1Var = kw1Var.a0;
        if (ys1Var != null) {
            CharSequence fieldText = ys1Var.getFieldText();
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
            String p = bkc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(bh4.o(bkc.k(user, false), " "));
                spannableString.setSpan(new zgc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            kw1Var.a0.setFieldText(spannableStringBuilder);
            bm.g3(new dv1(this, (byte) 7), 200L);
        }
    }

    @Override // pd2
    public final boolean c0() {
        boolean z;
        kw1 kw1Var = this.a;
        if (kw1Var.b8()) {
            return false;
        }
        z = ((e) kw1Var).inPreviewMode;
        return !z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x010b, code lost:
    
        if (r1.noforwards == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0117, code lost:
    
        if (we2.t0(r1) != false) goto L82;
     */
    @Override // pd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c1(vd2 vd2Var) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        int i;
        TLRPC.MessageFwdHeader messageFwdHeader;
        int i2;
        TLRPC.Message message2;
        int i3;
        TLRPC.Peer peer;
        ka7 ka7Var;
        int i4;
        kw1 kw1Var = this.a;
        if (kw1Var.getParentActivity() == null) {
            return;
        }
        x9c x9cVar = kw1Var.g2;
        boolean z = true;
        if (x9cVar != null && kw1Var.s4 == 0 && (vd2Var.n6 || vd2Var.o6)) {
            x9cVar.k(vd2Var.getMessageObject().Z1(), true);
            return;
        }
        if (kw1Var.getMessagesController().x2()) {
            i4 = ((e) kw1Var).currentAccount;
            i5.b(i4);
            return;
        }
        ys1 ys1Var = kw1Var.a0;
        if (ys1Var != null) {
            ys1Var.V();
        }
        pa7 messageObject = vd2Var.getMessageObject();
        int i5 = kw1Var.g4;
        if (i5 == 2) {
            kw1Var.p9.p(messageObject.f1());
            kw1Var.finishFragment();
            return;
        }
        if (i5 == 3 || ((i5 == 7 && kw1Var.d4 == 2) || !((!bkc.B(kw1Var.f) && !bkc.D(kw1Var.f)) || (messageFwdHeader = messageObject.k.fwd_from) == null || messageFwdHeader.saved_from_peer == null))) {
            if (bkc.B(kw1Var.f) && (messageReplyHeader = (message = messageObject.k).reply_to) != null && (i = messageReplyHeader.reply_to_top_id) != 0) {
                kw1Var.pa(messageReplyHeader.reply_to_peer_id.channel_id, null, i, 0L, -1, message.fwd_from.saved_from_msg_id, messageObject);
                return;
            } else if (kw1Var.g4 == 7 && kw1Var.d4 == 2) {
                kw1Var.ua(messageObject);
                return;
            } else {
                kw1Var.va(messageObject);
                return;
            }
        }
        ArrayList arrayList = (messageObject.d1() == 0 || (ka7Var = (ka7) kw1Var.P6.f(messageObject.d1())) == null) ? null : ka7Var.d;
        if (arrayList == null) {
            arrayList = bh4.t(messageObject);
        }
        if (kw1Var.getMessagesController().l5()) {
            int i6 = messageObject.K1;
            if (!messageObject.r4() && (((message2 = messageObject.k) == null || !message2.noforwards) && (i3 = messageObject.D) != 17 && i3 != 12)) {
                long B0 = pa7.B0(message2);
                TLRPC.Chat M0 = xi7.s1(i6).M0(Long.valueOf(-B0));
                if (M0 == null || !M0.noforwards) {
                    if (B0 >= 0 || !we2.V(M0)) {
                        TLRPC.MessageFwdHeader messageFwdHeader2 = messageObject.k.fwd_from;
                        if (messageFwdHeader2 != null && (peer = messageFwdHeader2.from_id) != null && (messageFwdHeader2.flags & 4) != 0) {
                            long n = gi3.n(peer);
                            TLRPC.Chat M02 = xi7.s1(i6).M0(Long.valueOf(-n));
                            if (n < 0) {
                                if (M02 != null) {
                                }
                                if (we2.V(M02)) {
                                }
                            }
                        }
                    }
                    boolean z2 = z;
                    kw1Var.showDialog(new ov1(this, kw1Var.getParentActivity(), kw1Var, arrayList, we2.T(kw1Var.e), z2, kw1Var.Da, z2, messageObject));
                    Activity parentActivity = kw1Var.getParentActivity();
                    i2 = ((e) kw1Var).classGuid;
                    bm.j3(parentActivity, i2);
                    kw1Var.fragmentView.requestLayout();
                }
            }
        }
        z = false;
        boolean z22 = z;
        kw1Var.showDialog(new ov1(this, kw1Var.getParentActivity(), kw1Var, arrayList, we2.T(kw1Var.e), z22, kw1Var.Da, z22, messageObject));
        Activity parentActivity2 = kw1Var.getParentActivity();
        i2 = ((e) kw1Var).classGuid;
        bm.j3(parentActivity2, i2);
        kw1Var.fragmentView.requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(vd2 vd2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        iwb iwbVar;
        TLRPC.User currentUser = vd2Var.getCurrentUser();
        kw1 kw1Var = this.a;
        kw1Var.getUserConfig().f();
        if (!bm.F1(kw1Var.getParentActivity()) || (chat = kw1Var.e) == null || currentUser == null || we2.V(chat)) {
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
                z = channelParticipant.promoted_by == kw1Var.getUserConfig().e();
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
                    z2 = channelParticipant2.promoted_by == kw1Var.getUserConfig().e();
                } else {
                    z2 = false;
                    z4 = false;
                }
                str2 = channelParticipant2.rank;
                z3 = z2;
                boolean z5 = z4;
                boolean z6 = b;
                Activity parentActivity = kw1Var.getParentActivity();
                i = ((e) kw1Var).currentAccount;
                long j = -kw1Var.e.id;
                iwbVar = ((e) kw1Var).resourceProvider;
                esb.b(parentActivity, i, j, currentUser, str2, z5, z6, z3, iwbVar);
            }
            if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                if (we2.T(kw1Var.e)) {
                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                    kw1Var.getMessagesController();
                    tL_channels_getParticipant.channel = xi7.i1(kw1Var.e);
                    tL_channels_getParticipant.participant = kw1Var.getMessagesController().j1(currentUser.id);
                    kw1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new tc(b), new pg2((Object) this, (Object) vd2Var, (byte) 7));
                    return;
                }
                return;
            }
            if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                z = false;
                b = 1;
            } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                z = ((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == kw1Var.getUserConfig().e();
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
        Activity parentActivity2 = kw1Var.getParentActivity();
        i = ((e) kw1Var).currentAccount;
        long j2 = -kw1Var.e.id;
        iwbVar = ((e) kw1Var).resourceProvider;
        esb.b(parentActivity2, i, j2, currentUser, str2, z52, z62, z3, iwbVar);
    }

    @Override // pd2
    public final void d0(pa7 pa7Var) {
        if (pa7.L4(pa7Var.k)) {
            this.a.Eb(pa7Var, true);
        }
    }

    public final void e(vd2 vd2Var, boolean z, boolean z2, boolean z3) {
        pa7 primaryMessageObject;
        int i;
        int i2;
        ks1 ks1Var;
        if (vd2Var == null || (primaryMessageObject = vd2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        kw1 kw1Var = this.a;
        hs1 hs1Var = kw1Var.A0;
        if (hs1Var != null && (ks1Var = kw1Var.C0) != null && ks1Var.y < 0) {
            for (int childCount = hs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = kw1Var.A0.getChildAt(childCount);
                kw1Var.A0.getClass();
                i = RecyclerView.S(childAt);
                if (i >= 0) {
                    if (!(childAt instanceof vd2)) {
                        if (childAt instanceof pm1) {
                            i2 = kw1Var.h7(childAt);
                            break;
                        }
                    } else {
                        if (((vd2) childAt).getCurrentMessagesGroup() == null) {
                            i2 = kw1Var.h7(childAt);
                            break;
                        }
                    }
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && vd2Var.getCurrentMessagesGroup() == null) {
            ks1 ks1Var2 = kw1Var.C0;
            if (z3) {
                kw1Var.A0.getClass();
                ks1Var2.h1(RecyclerView.S(vd2Var), vd2Var.getTop() - ((int) kw1Var.R9), false);
            } else {
                ks1Var2.g1(i, i2);
            }
        }
        kw1Var.c1 = z2;
        kw1Var.bd(primaryMessageObject, false);
        kw1Var.c1 = false;
    }

    @Override // pd2
    public final void e1(vd2 vd2Var, ArrayList arrayList, int i, int i2, int i3) {
        pa7 messageObject = vd2Var.getMessageObject();
        if (messageObject != null) {
            int a = oq8.a(messageObject);
            boolean a2 = o2e.a(a, 7);
            kw1 kw1Var = this.a;
            if (a2) {
                m41.b0(kw1Var).Q(R.raw.e_hand_2, 36, oq8.b(a, messageObject)).j();
                return;
            }
            if (i < 0 && !arrayList.isEmpty()) {
                kw1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                vd2Var.Z(true);
                return;
            }
            if (kw1Var.getParentActivity() != null) {
                if (kw1Var.C2 == null) {
                    int indexOfChild = kw1Var.m1.indexOfChild(kw1Var.U);
                    if (indexOfChild == -1) {
                        return;
                    }
                    yl5 x4 = kw1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    kw1Var.C2 = x4;
                    x4.v0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<ud2> pollButtons = vd2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        ud2 ud2Var = pollButtons.get(i4);
                        float y = ((vd2Var.getY() + ud2Var.b) - bm.M(4.0f)) - kw1Var.R9;
                        kw1Var.F2 = bm.M(13.3f) + ud2Var.a;
                        int A = k10.A(6.0f, ud2Var.b, i3);
                        kw1Var.G2 = A;
                        if (y > 0.0f) {
                            i2 = kw1Var.F2;
                            i3 = A;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        kw1Var.A0.A0(0, (int) f, null);
                        kw1Var.E2 = vd2Var;
                        return;
                    }
                }
                kw1Var.rc(vd2Var, i, i2, i3);
            }
        }
    }

    @Override // pd2
    public final void e2() {
        this.a.P7();
    }

    @Override // pd2
    public final boolean f() {
        return false;
    }

    @Override // pd2
    public final void f2(vd2 vd2Var) {
        kw1 kw1Var = this.a;
        kw1Var.Wa.k(vd2Var, kw1Var, true);
        kw1Var.A0.N0(false);
    }

    @Override // pd2
    public final void g() {
        org.telegram.messenger.a.t();
        boolean z = o21.a;
        org.telegram.messenger.a.q();
        v11.u(this.a.getParentActivity(), o21.g);
    }

    @Override // pd2
    public final void g0(String str) {
        kw1 kw1Var = this.a;
        ct1 ct1Var = kw1Var.d1;
        if (ct1Var == null || ct1Var.getVisibility() != 0) {
            bt1 bt1Var = kw1Var.T;
            if ((bt1Var == null || bt1Var.getVisibility() != 0) && kw1Var.a0 != null && str != null && str.length() > 0) {
                kw1Var.a0.setFieldText("@" + str + " ");
                kw1Var.a0.n1();
            }
        }
    }

    public final boolean h() {
        kw1 kw1Var = this.a;
        if (bkc.D(kw1Var.f)) {
            return true;
        }
        TLRPC.Chat chat = kw1Var.e;
        if (chat != null) {
            return !we2.T(chat) || kw1Var.e.megagroup;
        }
        return false;
    }

    @Override // pd2
    public final void h0(vd2 vd2Var, int i) {
        boolean z = vd2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        kw1 kw1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) vd2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (kw1Var.l6 != j) {
                kw1Var.presentFragment(kw1.ga(j));
            } else {
                kw1Var.p1.e(false, false);
            }
        }
        if (vd2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            kw1Var.presentFragment(ProfileActivity.a3(((TLRPC.TL_messageMediaGiveawayResults) vd2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(vd2 vd2Var, TLRPC.Chat chat, int i, boolean z) {
        int i2;
        pr1 pr1Var;
        pr1 pr1Var2;
        rd4 rd4Var;
        kw1 kw1Var = this.a;
        TLRPC.Chat chat2 = kw1Var.e;
        if (chat2 != null) {
            long j = chat.id;
            long j2 = chat2.id;
            if (j == j2) {
                cs1 cs1Var = kw1Var.p1;
                if (cs1Var != null && i == 0) {
                    cs1Var.e(false, false);
                    return;
                } else {
                    if (vd2Var.getMessageObject() != null) {
                        kw1Var.k(i, vd2Var.getMessageObject().f1(), true, 0, false, 0);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            if (j == j2 && !kw1Var.j8()) {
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
        c12 c12Var = kw1Var.c4;
        if (c12Var != null) {
            pa7 messageObject = vd2Var.getMessageObject();
            TLRPC.MessageFwdHeader messageFwdHeader = (messageObject == null || messageObject.f1() <= 0) ? null : messageObject.k.fwd_from;
            if (messageFwdHeader != null) {
                TLRPC.Peer peer = messageFwdHeader.from_id;
                if ((peer instanceof TLRPC.TL_peerChannel) && peer.channel_id == chat.id) {
                    int currentAccount = c12Var.r.getCurrentAccount();
                    String str = c12Var.y;
                    long B0 = pa7.B0(messageObject.k);
                    int f1 = messageObject.f1();
                    long j3 = chat.id;
                    int i3 = messageFwdHeader.channel_post;
                    int g = od4.g(currentAccount);
                    long nextLong = Utilities.b.nextLong();
                    if (str.equals("saved")) {
                        rd4Var = null;
                    } else {
                        rd4Var = new rd4(-j3, 0L, i3, "open_channel", null, str, null, g, nextLong);
                        rd4Var.k = B0;
                        rd4Var.l = f1;
                    }
                    if (rd4Var != null) {
                        jj2 jj2Var = od4.g;
                        be beVar = new be(currentAccount, (Object) rd4Var, (byte) 25);
                        jj2Var.b = bundle;
                        jj2Var.c = beVar;
                    }
                }
            }
        }
        if (z) {
            u11 u11Var = kw1Var.yc;
            if (u11Var != null) {
                u11Var.a(true);
                kw1Var.yc = null;
            }
            if (vd2Var != null && vd2Var.getMessageObject() != null) {
                pr1Var2 = new pr1(kw1Var, vd2Var.getMessageObject().f1(), vd2Var, (byte) 0);
                kw1Var.yc = pr1Var2;
                if (kw1Var.getMessagesController().C(bundle, kw1Var, vd2Var.getMessageObject(), pr1Var2)) {
                    return;
                }
                kw1 kw1Var2 = new kw1(bundle);
                if (pr1Var2 == null || i2 == 0) {
                    kw1Var.presentFragment(kw1Var2);
                    return;
                }
                pr1 pr1Var3 = pr1Var2;
                bm.g3(new md7((Object) this, (Object) pr1Var3, (Object) chat, i2, (Object) kw1Var2, (byte) 9), 5000L);
                pr1Var3.d();
                return;
            }
            pr1Var = null;
            kw1Var.yc = null;
        } else {
            pr1Var = null;
        }
        pr1Var2 = pr1Var;
        if (kw1Var.getMessagesController().C(bundle, kw1Var, vd2Var.getMessageObject(), pr1Var2)) {
        }
    }

    @Override // pd2
    public final void i1(vd2 vd2Var, float f, float f2) {
        p99 p99Var;
        q99 q99Var = this.a.wa;
        if (q99Var == null || (p99Var = (p99) q99Var.a.get(q99.b(vd2Var))) == null) {
            return;
        }
        m99[] m99VarArr = p99Var.x;
        RectF rectF = p99Var.r;
        if (p99Var.N) {
            float f3 = (f - rectF.left) + p99Var.V;
            float f4 = (f2 - rectF.top) + p99Var.W;
            int b = (((float) (-bm.M(37.0f))) >= f4 || f4 >= rectF.height()) ? -1 : r2f.b((int) Math.floor((f3 - (bm.M(9.0f) - (bm.M(11.0f) / 2.0f))) / bm.M(53.0f)), 0, m99VarArr.length - 1);
            if (p99Var.S != b) {
                p99Var.a.performHapticFeedback(3, 1);
                p99Var.S = b;
                int i = 0;
                while (i < m99VarArr.length) {
                    m99 m99Var = m99VarArr[i];
                    boolean z = b == i;
                    if (m99Var.p != z) {
                        ValueAnimator valueAnimator = m99Var.n;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        m99Var.p = z;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(m99Var.o, z ? 1.0f : 0.0f);
                        m99Var.n = ofFloat;
                        ofFloat.setDuration(180L);
                        m99Var.n.addUpdateListener(m99Var);
                        m99Var.n.setInterpolator(o99.a);
                        m99Var.n.start();
                    }
                    m99 m99Var2 = m99VarArr[i];
                    boolean z2 = b == i || b == -1;
                    if (m99Var2.m != z2) {
                        ValueAnimator valueAnimator2 = m99Var2.k;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        m99Var2.m = z2;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(m99Var2.l, z2 ? 1.0f : 0.0f);
                        m99Var2.k = ofFloat2;
                        ofFloat2.setDuration(180L);
                        m99Var2.k.addUpdateListener(m99Var2);
                        m99Var2.k.setInterpolator(o99.a);
                        m99Var2.k.start();
                    }
                    i++;
                }
            }
        }
    }

    @Override // pd2
    public final void i2(vd2 vd2Var, boolean z, boolean z2) {
        e(vd2Var, z, true, z2);
    }

    public final void j(vd2 vd2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, vd2Var.getMessageObject(), null)) {
                eVar.presentFragment(new kw1(bundle));
            }
        }
    }

    @Override // pd2
    public final void j0(vd2 vd2Var) {
        pa7 messageObject = vd2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader == null || TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            return;
        }
        String N0 = kh6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
        if (TextUtils.isEmpty(N0)) {
            N0 = kh6.M0(2131746260, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
        pa7.d(spannableStringBuilder, false);
        ka7 currentMessagesGroup = vd2Var.getCurrentMessagesGroup();
        kw1 kw1Var = this.a;
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.e;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if ((((ha7) arrayList.get(i)).l & 1) != 0) {
                    pa7 pa7Var = (pa7) currentMessagesGroup.d.get(i);
                    if (pa7Var != messageObject) {
                        int childCount = kw1Var.A0.getChildCount();
                        for (int i2 = 0; i2 < childCount; i2++) {
                            View childAt = kw1Var.A0.getChildAt(i2);
                            if (childAt instanceof vd2) {
                                vd2 vd2Var2 = (vd2) childAt;
                                if (pa7Var.T(vd2Var2.getMessageObject())) {
                                    vd2Var = vd2Var2;
                                }
                            }
                        }
                        messageObject = pa7Var;
                    }
                } else {
                    i++;
                }
            }
        }
        kw1Var.mc(messageObject, spannableStringBuilder, 1);
        vd2Var.H3(1, false, true);
    }

    @Override // pd2
    public final void j1(vd2 vd2Var) {
        yo8 yo8Var = this.a.Kd;
        if (yo8Var == null || yo8Var.n != vd2Var) {
            return;
        }
        yo8Var.x.getClass();
    }

    @Override // pd2
    public final boolean j2(int i) {
        boolean z;
        jq5 jq5Var;
        jq5 jq5Var2;
        if (i != 16 && i != R.id.acc_action_small_button && i != R.id.acc_action_msg_options) {
            return false;
        }
        kw1 kw1Var = this.a;
        z = ((e) kw1Var).inPreviewMode;
        if (!z || !kw1Var.ia) {
            return !b();
        }
        jq5Var = ((e) kw1Var).parentLayout;
        if (jq5Var != null) {
            jq5Var2 = ((e) kw1Var).parentLayout;
            ((ActionBarLayout) jq5Var2).p();
        }
        return true;
    }

    @Override // pd2
    public final void k(vd2 vd2Var) {
        kw1 kw1Var = this.a;
        kw1Var.getNotificationCenter().k(dv7.q3, Long.valueOf(kw1Var.l6), vd2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    @Override // pd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k0(vd2 vd2Var, boolean z) {
        pa7 messageObject;
        ka7 currentMessagesGroup = vd2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (pa7) arrayList.get(0);
                if (messageObject != null) {
                    kw1 kw1Var = this.a;
                    boolean z2 = !kw1Var.nd && messageObject.f1() == kw1Var.md;
                    if (!z) {
                        return z2;
                    }
                    if (z2 && System.currentTimeMillis() - kw1Var.od > 1000) {
                        return true;
                    }
                }
                return false;
            }
        }
        messageObject = vd2Var.getMessageObject();
        if (messageObject != null) {
        }
        return false;
    }

    @Override // pd2
    public final boolean k2(vd2 vd2Var, pa7 pa7Var) {
        long j;
        ViewGroup viewGroup;
        int i;
        g6a g6aVar;
        yl5 yl5Var;
        c12 c12Var;
        boolean z;
        long j2;
        c12 c12Var2;
        if (pa7Var.S4() || pa7Var.g4()) {
            h6a h6aVar = this.a.ya;
            if (h6aVar == null || h6aVar.c0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!pa7Var.P3()) {
                            m41.b0(this.a).w(R.drawable.tooltip_sound, kh6.M0(2131743098, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.ya = new h6a(this.a.getParentActivity());
                h6a h6aVar2 = this.a.ya;
                rn1 Eb = !pa7Var.P3() ? this.a.Eb(pa7Var, true) : null;
                tg2 Db = !pa7Var.P3() ? this.a.Db(pa7Var) : null;
                Activity activity = h6aVar2.a;
                f6a f6aVar = h6aVar2.c;
                h6aVar2.Y = Eb;
                h6aVar2.Z = Db;
                g6a g6aVar2 = h6aVar2.O;
                if (g6aVar2 != null) {
                    f6aVar.removeView(g6aVar2);
                    h6aVar2.O = null;
                }
                h6aVar2.P = vd2Var;
                pa7 messageObject = vd2Var.getMessageObject();
                h6aVar2.N = messageObject;
                h6aVar2.T = messageObject != null && messageObject.h4();
                vd2 vd2Var2 = h6aVar2.P;
                h6aVar2.M = vd2Var2 != null ? vd2Var2.getResourcesProvider() : null;
                if (h6aVar2.P != null) {
                    h6aVar2.U = 0.0f;
                    h6aVar2.V = vd2Var.h;
                    if (vd2Var.getParent() instanceof View) {
                        View view = (View) vd2Var.getParent();
                        h6aVar2.U = view.getY() + h6aVar2.U;
                        h6aVar2.V = view.getY() + h6aVar2.V;
                    }
                    int width = h6aVar2.P.getWidth();
                    int height = h6aVar2.P.getHeight();
                    if (h6aVar2.T) {
                        height = Math.min(bm.M(360.0f), Math.min(width, bm.q.y));
                    }
                    h6aVar2.L = height - h6aVar2.P.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / bm.p);
                    j = 0;
                    int i2 = height;
                    viewGroup = f6aVar;
                    g6a g6aVar3 = new g6a(h6aVar2, h6aVar2.getContext(), njc.t0, h6aVar2.P.getResourcesProvider(), width, i2);
                    h6aVar2.O = g6aVar3;
                    h6aVar2.P.s0(g6aVar3);
                    h6aVar2.O.r0(h6aVar2.P);
                    h6aVar2.O.setDelegate(new zrf((byte) 25));
                    g6a g6aVar4 = h6aVar2.O;
                    pa7 pa7Var2 = h6aVar2.N;
                    ka7 currentMessagesGroup = h6aVar2.P.getCurrentMessagesGroup();
                    vd2 vd2Var3 = h6aVar2.P;
                    g6aVar4.w3(pa7Var2, currentMessagesGroup, vd2Var3.F, vd2Var3.E, false, false);
                    if (!h6aVar2.T) {
                        w50 w50Var = new w50();
                        h6aVar2.W = w50Var;
                        g6a g6aVar5 = h6aVar2.O;
                        w50Var.i = g6aVar5;
                        g6aVar5.Kc = w50Var;
                        if (g6aVar5.getSeekBarWaveform() != null) {
                            u6a seekBarWaveform = h6aVar2.O.getSeekBarWaveform();
                            seekBarWaveform.L = h6aVar2.s;
                            vd2 vd2Var4 = seekBarWaveform.n;
                            if (vd2Var4 != null) {
                                vd2Var4.invalidate();
                            }
                        }
                    }
                    h6aVar2.I = false;
                    viewGroup.addView(h6aVar2.O, new FrameLayout.LayoutParams(h6aVar2.P.getWidth(), i2, 17));
                    i = ceil;
                } else {
                    j = 0;
                    viewGroup = f6aVar;
                    i = 360;
                }
                TextureView textureView = h6aVar2.Q;
                if (textureView != null) {
                    viewGroup.removeView(textureView);
                    h6aVar2.Q = null;
                }
                if (h6aVar2.T) {
                    h6aVar2.R = false;
                    TextureView textureView2 = new TextureView(activity);
                    h6aVar2.Q = textureView2;
                    viewGroup.addView(textureView2, 0, k1f.c(i, i));
                }
                doc docVar = MediaController.z().j0;
                if (docVar != null) {
                    docVar.f0();
                }
                doc docVar2 = h6aVar2.x;
                if (docVar2 != null) {
                    docVar2.f0();
                    h6aVar2.x.l0();
                    h6aVar2.x = null;
                }
                vd2 vd2Var5 = h6aVar2.P;
                if (vd2Var5 != null && vd2Var5.getMessageObject() != null) {
                    hf4.H(h6aVar2.P.getMessageObject().K1);
                    File K = hf4.K(h6aVar2.P.getMessageObject().F0());
                    if (K != null && !K.exists()) {
                        K = new File(K.getPath() + ".enc");
                    }
                    if (K == null || !K.exists()) {
                        hf4.H(h6aVar2.P.getMessageObject().K1);
                        K = hf4.O(h6aVar2.P.getMessageObject().k, false, true);
                        if (K != null && !K.exists()) {
                            K = new File(K.getPath() + ".enc");
                        }
                    }
                    if ((K == null || !K.exists()) && h6aVar2.P.getMessageObject().k.attachPath != null) {
                        K = new File(h6aVar2.P.getMessageObject().k.attachPath);
                    }
                    if (K != null && K.exists()) {
                        doc docVar3 = new doc();
                        h6aVar2.x = docVar3;
                        docVar3.K = new sm9((Object) h6aVar2, (byte) 6);
                        if (h6aVar2.W != null) {
                            docVar3.L = new wl8((Object) h6aVar2, (byte) 15);
                        }
                        if (h6aVar2.T) {
                            docVar3.z0(h6aVar2.Q);
                        }
                        h6aVar2.x.i0(Uri.fromFile(K), "other");
                        h6aVar2.x.g0();
                        ov3 ov3Var = h6aVar2.F;
                        if (ov3Var != null) {
                            ov3Var.s = h6aVar2.x;
                            ov3Var.a();
                        }
                    }
                    kw1 kw1Var = this.a;
                    kw1Var.showDialog(kw1Var.ya);
                    return false;
                }
                yl5 yl5Var2 = h6aVar2.y;
                if (yl5Var2 != null) {
                    viewGroup.removeView(yl5Var2);
                    h6aVar2.y = null;
                }
                pa7 pa7Var3 = h6aVar2.N;
                boolean z2 = pa7Var3 != null && pa7Var3.P3();
                pa7 pa7Var4 = h6aVar2.N;
                if (pa7Var4 != null && pa7.B0(pa7Var4.k) != njc.h(h6aVar2.N.K1).e()) {
                    yl5 yl5Var3 = new yl5(activity, 3);
                    h6aVar2.y = yl5Var3;
                    yl5Var3.q(true);
                    if (z2) {
                        long B0 = pa7.B0(h6aVar2.N.k);
                        pa7 pa7Var5 = h6aVar2.N;
                        String str = "";
                        if (B0 > j) {
                            TLRPC.User X1 = xi7.s1(pa7Var5.K1).X1(Long.valueOf(B0));
                            if (X1 != null) {
                                str = bkc.k(X1, true);
                            }
                        } else {
                            TLRPC.Chat M0 = xi7.s1(pa7Var5.K1).M0(Long.valueOf(-B0));
                            if (M0 != null) {
                                str = M0.title;
                            }
                        }
                        h6aVar2.y.u(bm.V2(kh6.a0(null, null, h6aVar2.T ? 2131743178 : 2131743099, str)));
                    } else {
                        h6aVar2.y.u(bm.V2(kh6.M0(h6aVar2.T ? 2131743179 : 2131743100, null)));
                    }
                    h6aVar2.y.r(12.0f);
                    h6aVar2.y.setPadding(bm.M((z2 || h6aVar2.P.F) ? 0.0f : 6.0f), 0, 0, 0);
                    boolean z3 = h6aVar2.T;
                    yl5 yl5Var4 = h6aVar2.y;
                    if (z3) {
                        yl5Var4.p(0.5f, 0.0f);
                        yl5Var = h6aVar2.y;
                        yl5Var.L = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        yl5Var4.p(0.0f, bm.M(34.0f));
                        yl5Var = h6aVar2.y;
                        yl5Var.L = Layout.Alignment.ALIGN_NORMAL;
                    }
                    yl5Var.v(14.0f);
                    yl5 yl5Var5 = h6aVar2.y;
                    yl5Var5.h = yl5.a(yl5Var5.getText(), h6aVar2.y.getTextPaint());
                    boolean z4 = h6aVar2.T;
                    yl5 yl5Var6 = h6aVar2.y;
                    vd2 vd2Var6 = h6aVar2.P;
                    if (z4) {
                        viewGroup.addView(yl5Var6, k1f.d((int) ((vd2Var6.getWidth() / bm.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((h6aVar2.P.getHeight() + h6aVar2.L) / bm.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        viewGroup.addView(yl5Var6, k1f.d((int) ((vd2Var6.getWidth() / bm.p) * 0.6f), 150.0f, 17, ((((h6aVar2.P.getWidth() * (-0.39999998f)) / 2.0f) + h6aVar2.P.getBoundsLeft()) / bm.p) + 1.0f, ((-75.0f) - ((h6aVar2.P.getHeight() / bm.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    h6aVar2.y.w();
                }
                TextView textView = h6aVar2.E;
                if (textView != null) {
                    viewGroup.removeView(textView);
                    h6aVar2.E = null;
                }
                TextView textView2 = new TextView(activity);
                h6aVar2.E = textView2;
                textView2.setTextColor(-1);
                h6aVar2.E.setTypeface(bm.o());
                boolean o = nwb.I.o();
                TextView textView3 = h6aVar2.E;
                if (o) {
                    textView3.setBackground(nwb.i0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(nwb.i0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                h6aVar2.E.setPadding(bm.M(12.0f), bm.M(6.0f), bm.M(12.0f), bm.M(6.0f));
                w7f.a(h6aVar2.E);
                h6aVar2.E.setText(kh6.M0(z2 ? 2131743104 : 2131743101, null));
                h6aVar2.E.setOnClickListener(new d6a(h6aVar2, (byte) 1));
                viewGroup.addView(h6aVar2.E, k1f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (g6aVar = h6aVar2.O) != null && g6aVar.getMessageObject() != null && h6aVar2.O.getMessageObject().k != null) {
                    h6aVar2.O.getMessageObject().k.media_unread = false;
                    h6aVar2.O.invalidate();
                }
                kw1 kw1Var2 = this.a;
                kw1Var2.showDialog(kw1Var2.ya);
                return false;
            }
        } else {
            if (pa7.R4(pa7Var.k) || pa7Var.h4()) {
                boolean V = MediaController.z().V(pa7Var);
                MediaController.z().u0(V ? this.a.j6(pa7Var, false) : null, false);
                if (V && (c12Var = this.a.c4) != null) {
                    c12Var.a(pa7Var, "open_media", od4.f(pa7Var), null, true);
                }
                return V;
            }
            if (pa7Var.J3()) {
                MediaController z5 = MediaController.z();
                ArrayList G = this.a.D0.G();
                kw1 kw1Var3 = this.a;
                long j3 = kw1Var3.d7;
                boolean z6 = !kw1Var3.D0.O;
                if (kw1Var3.x4) {
                    long c = kw1Var3.c();
                    z = z6;
                    j2 = c;
                } else {
                    z = z6;
                    j2 = 0;
                }
                boolean q0 = z5.q0(G, pa7Var, j3, z, null, j2);
                if (q0 && (c12Var2 = this.a.c4) != null) {
                    c12Var2.a(pa7Var, "open_media", od4.f(pa7Var), null, true);
                }
                return q0;
            }
        }
        return false;
    }

    public final void l(TLRPC.Chat chat) {
        if (chat != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    @Override // pd2
    public final void l0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        kw1 kw1Var = this.a;
        if (kw1Var.a8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) rpb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) rpb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
        if (kw1Var.getParentActivity() != null) {
            if (kw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                if (tL_inlineButtonTypeCopy == null) {
                    if (tL_inlineButtonTypeUrl != null) {
                        kw1Var.oa(null, tL_inlineButtonTypeUrl.url, true, vd2Var, vd2Var.getMessageObject());
                        try {
                            vd2Var.performHapticFeedback(0, 1);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                String str = tL_inlineButtonTypeCopy.copy_text;
                vy0 vy0Var = new vy0(1, (iwb) kw1Var.Da, (Context) kw1Var.getParentActivity(), false);
                vy0Var.G();
                vy0Var.O = str;
                vy0Var.P = false;
                vy0Var.Q = true;
                CharSequence[] charSequenceArr = {kh6.M0(2131751725, null)};
                ii iiVar = new ii((Object) kw1Var, (Object) str, (byte) 3);
                vy0Var.L = charSequenceArr;
                vy0Var.K = iiVar;
                kw1Var.showDialog(vy0Var);
            }
        }
    }

    @Override // pd2
    public final boolean l1() {
        kw1 kw1Var = this.a;
        return kw1Var.m1.getMeasuredWidth() > kw1Var.m1.getMeasuredHeight();
    }

    @Override // pd2
    public final void l2() {
        kw1 kw1Var = this.a;
        if (!kw1Var.getUserConfig().p()) {
            m41.b0(kw1Var).Q(R.raw.star_premium_2, 36, bm.Q2(kh6.H(',', "UnlockSimilarChannelsPremium", kw1Var.getMessagesController().n4.c2.f()), -1, 0, new dv1(this, (byte) 4), null)).j();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", kw1Var.l6);
        bundle.putInt("start_from", 10);
        kw1Var.presentFragment(new as6(bundle, kw1Var.p1.getSharedMediaPreloader()));
    }

    @Override // pd2
    public final void m(vd2 vd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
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
        iwb iwbVar;
        iwb iwbVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        pa7 messageObject = vd2Var.getMessageObject();
        TLRPC.MessageMedia n1 = pa7.n1(messageObject);
        if (messageMedia == null || messageObject == null || !(n1 instanceof TLRPC.TL_messageMediaPoll)) {
            return;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
        TLRPC.WebPage webPage = messageMedia.webpage;
        if (webPage != null) {
            w1(vd2Var, webPage, webPage.url, messageMedia.safe);
            return;
        }
        TLRPC.GeoPoint geoPoint = messageMedia.geo;
        kw1 kw1Var = this.a;
        if (geoPoint != null) {
            if (bm.K1(kw1Var)) {
                rv1 rv1Var = new rv1(3);
                iwbVar2 = ((e) kw1Var).resourceProvider;
                rv1Var.setResourceProvider(iwbVar2);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = kw1Var.getMessagesController().y1(kw1Var.a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                tL_messageMediaGeo.geo = messageMedia.geo;
                String str = messageMedia.address;
                if (str == null) {
                    str = (pollAnswer == null || (tL_textWithEntities = pollAnswer.text) == null) ? "" : tL_textWithEntities.text;
                }
                tL_messageMediaGeo.address = str;
                tL_message.media = tL_messageMediaGeo;
                rv1Var.V0 = false;
                rv1Var.G0(new pa7(njc.t0, tL_message, false, false));
                kw1Var.presentFragment(rv1Var);
                return;
            }
            return;
        }
        if (pa7.O2(messageMedia.document)) {
            yy2.e().m(kw1Var.getParentActivity());
            yy2.e().l(new sv1(this, tL_messageMediaPoll, pollAnswer, vd2Var));
            yy2 e = yy2.e();
            TLRPC.Document document4 = messageMedia.document;
            int i9 = pa7.I2(document4) ? 2 : 0;
            pa7 messageObject2 = vd2Var.getMessageObject();
            iwbVar = ((e) kw1Var).resourceProvider;
            e.j(document4, null, "", null, null, i9, false, messageObject2, iwbVar, dv7.d3);
            return;
        }
        if (pa7.K3(messageMedia.document)) {
            pa7 pa7Var = MediaController.z().v0;
            if (MediaController.z().H(messageObject) && pa7Var != null) {
                if (pa7Var.m0 == (i == -3)) {
                    if (MediaController.z().G()) {
                        MediaController.z().V(pa7Var);
                        return;
                    } else {
                        MediaController.z().U(pa7Var, true);
                        return;
                    }
                }
            }
            TLRPC.Message message = messageObject.k;
            TLRPC.TL_message O5 = kw1.O5(message);
            O5.media = messageMedia;
            O5.attachPath = jp8.c(i, message);
            ArrayList arrayList = new ArrayList();
            i8 = ((e) kw1Var).currentAccount;
            pa7 pa7Var2 = new pa7(i8, O5, false, true);
            pa7Var2.m0 = i == -3;
            arrayList.add(pa7Var2);
            if (MediaController.z().H(messageObject)) {
                MediaController.z().m(false, true, false, false);
            }
            MediaController.z().q0(arrayList, pa7Var2, 0L, true, null, 0L);
            return;
        }
        TLRPC.Document document5 = messageMedia.document;
        if (document5 != null && !pa7.K4(document5)) {
            i6 = ((e) kw1Var).currentAccount;
            TLRPC.Document document6 = messageMedia.document;
            jg4 jg4Var = new jg4(i6, messageObject, document6, jp8.c(i, messageObject.k));
            if (jg4Var.g) {
                hf4.H(i6).g(document6);
                jg4Var.a();
                vd2Var.Y();
                return;
            }
            if (!jg4Var.f) {
                hf4.H(i6).Z(document6, messageObject, 2, 0);
                jg4Var.a();
                vd2Var.Y();
                return;
            }
            TLRPC.Message message2 = messageObject.k;
            TLRPC.TL_message O52 = kw1.O5(message2);
            O52.media = messageMedia;
            O52.attachPath = jp8.c(i, message2);
            i7 = ((e) kw1Var).currentAccount;
            tv1 tv1Var = new tv1(i7, O52, false, true);
            if (!pa7.y(messageMedia.document)) {
                try {
                    bm.u2(tv1Var, kw1Var.getParentActivity(), kw1Var.Da, false);
                    return;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    kw1Var.F4(tv1Var);
                    return;
                }
            }
            PhotoViewer.r0().T1(null, kw1Var, kw1Var.Da);
            PhotoViewer r0 = PhotoViewer.r0();
            if (tv1Var.D != 0) {
                j = kw1Var.l6;
                j2 = kw1Var.d7;
                j3 = kw1Var.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            r0.l1(tv1Var, kw1Var, j, j2, j3, kw1Var.fb);
            return;
        }
        TLRPC.Message message3 = messageObject.k;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
        if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || pa7.K4(document3))) {
            i2 = messageMedia3 == messageMedia ? arrayList3.size() : -1;
            TLRPC.TL_message O53 = kw1.O5(message3);
            O53.media = messageMedia3;
            O53.attachPath = jp8.c(-2, message3);
            i5 = ((e) kw1Var).currentAccount;
            arrayList3.add(new kv1(i5, O53, false, true));
            arrayList2.add(-2);
        } else {
            i2 = -1;
        }
        if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || pa7.K4(document2))) {
            if (messageMedia2 == messageMedia) {
                i2 = arrayList3.size();
            }
            TLRPC.TL_message O54 = kw1.O5(message3);
            O54.media = messageMedia2;
            O54.attachPath = jp8.c(-3, message3);
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            O54.message = pollResults2.solution;
            O54.entities = pollResults2.solution_entities;
            i4 = ((e) kw1Var).currentAccount;
            arrayList3.add(new lv1(i4, O54, false, true));
            arrayList2.add(-3);
        }
        p1c.b(tL_messageMediaPoll.poll, kw1Var.getUserConfig().e());
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
        if (arrayList4 == null) {
            arrayList4 = poll.answers;
        }
        int i10 = i2;
        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
            TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
            TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
            if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || pa7.K4(document))) {
                if (pollAnswer2.unshuffled_index == i) {
                    i10 = arrayList3.size();
                }
                TLRPC.TL_message O55 = kw1.O5(message3);
                O55.media = messageMedia4;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                O55.message = tL_textWithEntities2.text;
                O55.entities = tL_textWithEntities2.entities;
                O55.attachPath = jp8.c(pollAnswer2.unshuffled_index, message3);
                i3 = ((e) kw1Var).currentAccount;
                arrayList3.add(new mv1(i3, O55, false, true));
                arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
            }
        }
        if (i10 <= -1 || arrayList3.isEmpty()) {
            return;
        }
        messageObject.s0 = arrayList2;
        PhotoViewer.r0().T1(null, kw1Var, kw1Var.Da);
        PhotoViewer.r0().n1(arrayList3, i10, kw1Var.a(), 0L, 0L, kw1Var.gb);
    }

    @Override // pd2
    public final boolean m1(pa7 pa7Var) {
        tu1 tu1Var;
        kw1 kw1Var = this.a;
        if (kw1Var.Fb != 0 && pa7Var.f1() == kw1Var.Fb && pa7.B0(pa7Var.k) == kw1Var.l6 && kw1Var.g4 == 0) {
            return true;
        }
        return (pa7.B0(pa7Var.k) == 1271266957 || ((tu1Var = kw1Var.D0) != null && tu1Var.O)) && kw1Var.g4 != 7;
    }

    @Override // pd2
    public final qub m2() {
        return this.a.w9;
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
                kw1 kw1Var = this.a;
                TLRPC.User user2 = kw1Var.f;
                if (user2 != null && user2.id == j && kw1Var.g4 == 0 && kw1Var.p1 != null) {
                    i3 = ((e) kw1Var).currentAccount;
                    if (zs0.f0(i3, user.id) != null) {
                        kw1Var.p1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) kw1Var).currentAccount;
                    zs0 f0 = zs0.f0(i, user.id);
                    if (f0 != null) {
                        kw1Var.presentFragment(f0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = kw1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.I3(i4);
                Activity parentActivity = kw1Var.getParentActivity();
                i2 = ((e) kw1Var).classGuid;
                bm.j3(parentActivity, i2);
                kw1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override // pd2
    public final void n0(vd2 vd2Var, int i, int i2) {
        pa7 messageObject;
        TLRPC.TL_factCheck S0;
        String str;
        kw1 kw1Var = this.a;
        yl5 yl5Var = kw1Var.P1;
        if (yl5Var != null) {
            yl5Var.f(true);
        }
        if (kw1Var.getParentActivity() == null || (messageObject = vd2Var.getMessageObject()) == null || (S0 = messageObject.S0()) == null || S0.country == null) {
            return;
        }
        try {
            str = new Locale("", S0.country).getDisplayCountry(kh6.D0().y);
        } catch (Exception e) {
            mf4.g(e, true);
            str = S0.country;
        }
        yl5 yl5Var2 = new yl5(kw1Var.getParentActivity(), 3);
        yl5Var2.q(true);
        yl5Var2.L = Layout.Alignment.ALIGN_NORMAL;
        yl5Var2.d = -1L;
        yl5Var2.U = true;
        yl5Var2.e = true;
        yl5Var2.r(12.0f);
        kw1Var.P1 = yl5Var2;
        yl5Var2.r0 = new hk1(this, yl5Var2, (byte) 23);
        yl5Var2.u(bm.V2(kh6.a0(null, null, 2131750806, str)));
        kw1Var.P1.l(kw1Var.L);
        kw1Var.m1.addView(kw1Var.P1, k1f.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
        kw1Var.m1.post(new mr1((Object) this, (Object) vd2Var, i2, i, (byte) 2));
    }

    @Override // pd2
    public final boolean n1(vd2 vd2Var, int i) {
        kw1 kw1Var = this.a;
        return kw1Var.uc != 0 && vd2Var.getMessageObject() != null && kw1Var.uc == vd2Var.getMessageObject().f1() && kw1Var.vc == i;
    }

    @Override // pd2
    public final void n2(vd2 vd2Var) {
        this.a.La(vd2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pd2
    public final boolean o0(vd2 vd2Var, TLRPC.Chat chat) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        gd0 gd0Var;
        int i6;
        int i7;
        ct1 ct1Var;
        bt1 bt1Var;
        if (!h()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(we2.K(chat, false));
        kw1 kw1Var = this.a;
        byte b = 1;
        int i8 = (isEmpty || kw1Var.e == null || ((ct1Var = kw1Var.d1) != null && ct1Var.getVisibility() == 0) || ((bt1Var = kw1Var.T) != null && bt1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat2 = kw1Var.e;
        int i9 = (chat2 == null || !(kw1Var.s4 == 0 || kw1Var.x4) || (we2.T(chat2) && !kw1Var.e.megagroup)) ? 0 : 1;
        TLRPC.Chat chat3 = kw1Var.e;
        int i10 = (chat3 == null || chat3.id != chat.id || kw1Var.j8()) ? 1 : 0;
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
        TLRPC.ChatFull N0 = kw1Var.getMessagesController().N0(chat.id);
        if (N0 != null) {
            gd0Var = gd0.a(chat, N0, md0VarArr);
            i4 = i8;
            i5 = i9;
            i3 = i10;
            str = null;
        } else {
            i2 = ((e) kw1Var).classGuid;
            ws5 m = ws5.m(njc.t0, 0, chat);
            ws5 m2 = ws5.m(njc.t0, 1, chat);
            String str2 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            i3 = i10;
            i4 = i8;
            i5 = i9;
            str = null;
            gd0Var = new gd0(m, m2, null, str2, null, null, chatPhoto != null ? chatPhoto.strippedBitmap : null, chat, md0VarArr, new fd0(i2, dv7.V, chat));
        }
        if (hl4.i(gd0Var)) {
            hl4.r().J((ViewGroup) kw1Var.fragmentView, kw1Var.Da, gd0Var, new cf((Object) this, (Object) chat, (Object) vd2Var, (byte) 16));
            return true;
        }
        wz5 K = wz5.K(kw1Var, vd2Var);
        K.b(R.drawable.msg_openprofile, kh6.M0(2131747452, str), new gv1(this, chat, b), false);
        if (chat.broadcast) {
            i6 = R.drawable.msg_channel;
            i7 = 2131747477;
        } else {
            i6 = R.drawable.msg_discussion;
            i7 = 2131747465;
        }
        K.l(i6, kh6.M0(i7, str), new yo1(this, vd2Var, chat, (byte) 8), i3);
        K.l(R.drawable.msg_mention, kh6.M0(2131748344, str), new gv1(this, chat, (byte) 2), i4);
        K.l(R.drawable.msg_search, kh6.M0(2131753743, str), new gv1(this, chat, (byte) 3), i5);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -bm.M(48.0f));
        K.c0();
        return true;
    }

    @Override // pd2
    public final void o1(vd2 vd2Var, boolean z) {
        e(vd2Var, z, false, false);
    }

    @Override // pd2
    public final void p1(ma7 ma7Var) {
        StaticLayout staticLayout = ma7Var.e;
        if (staticLayout == null || staticLayout.getText() == null) {
            return;
        }
        String charSequence = ma7Var.e.getText().toString();
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new im2(ma7Var.L, charSequence, false), 0, spannableString.length(), 33);
        bm.g(spannableString);
        m41.b0(this.a).i(kh6.M0(2131751980, null)).j();
    }

    @Override // pd2
    public final void q() {
        this.a.Ec();
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x0669, code lost:
    
        if (r0.exists() == false) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x072c, code lost:
    
        if (r2.startsWith("text/x-web-markdown") == false) goto L203;
     */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0772 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    @Override // pd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q0(vd2 vd2Var, float f, float f2, boolean z) {
        c12 c12Var;
        int i;
        pa7 pa7Var;
        boolean z2;
        pa7 pa7Var2;
        long j;
        long j2;
        long j3;
        File file;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        int i2;
        pa7 messageObject = vd2Var.getMessageObject();
        int i3 = messageObject.D;
        TLRPC.Message message2 = messageObject.k;
        int i4 = 2;
        if (i3 == 23) {
            TLRPC.MessageMedia messageMedia2 = message2.media;
            TL_stories.StoryItem storyItem = messageMedia2.storyItem;
            if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                return;
            }
            storyItem.dialogId = gi3.n(messageMedia2.peer);
            storyItem.messageId = messageObject.f1();
            storyItem.messageType = 2;
            hfb.b(storyItem, this.a.f);
            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), messageObject.k.media.storyItem, zeb.a(this.a.A0));
            return;
        }
        byte b = 1;
        if (pa7.L4(message2)) {
            i2 = ((e) this.a).currentAccount;
            if (ws3.q(i2).b(messageObject.k) == 1) {
                messageObject.P = true;
            }
        } else {
            messageObject.P = true;
        }
        if (messageObject.n4()) {
            this.a.Y5(vd2Var, false, false, f, f2, true, false, false);
            return;
        }
        if (messageObject.o4()) {
            return;
        }
        byte b2 = 0;
        if (z && (message = messageObject.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && !TextUtils.isEmpty(webPage.url)) {
            String str = messageObject.k.media.webpage.url;
            bm.K0(str, false);
            if (this.a.ta(str, vd2Var, null, messageObject.f1(), 2)) {
                return;
            }
            u11 u11Var = this.a.yc;
            if (u11Var != null) {
                u11Var.a(true);
            }
            this.a.yc = vd2Var.getMessageObject() != null ? new nv1(this, vd2Var, b2) : null;
            v11.t(this.a.getParentActivity(), Uri.parse(str), true, false, false, this.a.yc, null, false, true, false, false);
            return;
        }
        byte b3 = 5;
        byte b4 = 12;
        if (messageObject.U2()) {
            ev1 ev1Var = new ev1(this, messageObject, b2);
            TLRPC.MessageMedia o1 = pa7.o1(messageObject.k);
            TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) (TLRPC.TL_messageMediaDice.class.isInstance(o1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaDice.class.cast(o1) : null);
            if (tL_messageMediaDice == null || !TextUtils.equals("🎲", tL_messageMediaDice.emoticon)) {
                ev1Var.run();
                return;
            }
            xi7 messagesController = this.a.getMessagesController();
            rd rdVar = new rd(this, messageObject, ev1Var, b4);
            TLRPC.EmojiGameInfo emojiGameInfo = messagesController.q5;
            if (emojiGameInfo != null) {
                rdVar.a(Boolean.valueOf(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo));
                return;
            }
            ArrayList arrayList = messagesController.p5;
            if (arrayList != null) {
                arrayList.add(rdVar);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            messagesController.p5 = arrayList2;
            arrayList2.add(rdVar);
            messagesController.getConnectionsManager().sendRequestTyped(new TLRPC.TL_messages_getEmojiGameInfo(), new tc(b2), new de7(messagesController, b3));
            return;
        }
        if ((messageObject.H2() && (!messageObject.G2() || (this.a.Wa.e.containsKey(hy3.p(pa7.U(messageObject.F0()))) && this.a.f != null))) || messageObject.W3()) {
            this.a.ib(vd2Var);
            kw1 kw1Var = this.a;
            kw1Var.Wa.k(vd2Var, kw1Var, true);
            this.a.A0.N0(false);
            return;
        }
        byte b5 = 6;
        if (messageObject.n5()) {
            rn1 Eb = this.a.Eb(messageObject, false);
            tg2 Db = this.a.Db(messageObject);
            vd2Var.invalidate();
            final SecretMediaViewer d = SecretMediaViewer.d();
            final Activity parentActivity = this.a.getParentActivity();
            int i5 = njc.t0;
            d.a = i5;
            ImageReceiver imageReceiver = d.h;
            imageReceiver.d = i5;
            if (d.b != parentActivity) {
                d.b = parentActivity;
                d.f1 = new a3a(parentActivity, null);
                i46 i46Var = new i46((byte) 20, parentActivity, d);
                d.d = i46Var;
                i46Var.setBackgroundDrawable(d.k0);
                d.d.setFocusable(true);
                d.d.setFocusableInTouchMode(true);
                d.d.setClipChildren(false);
                d.d.setClipToPadding(false);
                d.e = new pu(d, parentActivity);
                View view = new View(parentActivity);
                d.f = view;
                view.setBackgroundColor(2130706432);
                d.e.addView(d.f, k1f.e(-1, -2, 80));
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
                f30 f30Var = new f30(b5, parentActivity, d);
                d.G = f30Var;
                f30Var.setTitleColor(-1);
                d.G.setSubtitleColor(-1);
                d.G.setBackgroundColor(2130706432);
                d.G.setOccupyStatusBar(true);
                d.G.K(1090519039, false);
                d.G.L(-1, false);
                d.G.setBackButtonImage(R.drawable.ic_ab_back);
                d.G.setTitleRightMargin(bm.M(70.0f));
                d.e.addView(d.G, k1f.c(-2.0f, -1));
                d.G.setActionBarMenuOnItemClick(new vv8(d, (byte) 12));
                yl5 yl5Var = new yl5(parentActivity, 1);
                d.r = yl5Var;
                yl5Var.o(1.0f, -26.0f);
                d.r.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                d.e.addView(d.r, k1f.d(-1, 80.0f, 53, 0.0f, 48.0f, 0.0f, 0.0f));
                a6a a6aVar = new a6a(d, parentActivity);
                d.n = a6aVar;
                d.e.addView(a6aVar, k1f.d(dv7.D1, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
                dk9 dk9Var = new dk9(d, (byte) 5);
                d.T = new b6a(d, parentActivity);
                View view2 = new View(parentActivity);
                d.S = view2;
                view2.setBackgroundColor(2130706432);
                d.T.addView(d.S, k1f.e(-1, -1, dv7.D1));
                qua quaVar = new qua(d.e.getContext());
                d.R = quaVar;
                quaVar.setTextColor(-1);
                d.R.setGravity(53);
                d.R.setTextSize(14);
                d.R.setImportantForAccessibility(2);
                d.T.addView(d.R, k1f.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
                uy8 uy8Var = new uy8((byte) 4, parentActivity, d);
                d.Q = uy8Var;
                loc locVar = new loc(uy8Var);
                d.P = locVar;
                locVar.z = bm.M(2.0f);
                loc locVar2 = d.P;
                locVar2.k = 872415231;
                locVar2.l = 872415231;
                locVar2.m = -1;
                locVar2.n = -1;
                locVar2.A = 1509949439;
                locVar2.j = dk9Var;
                d.T.addView(d.Q);
                d.e.addView(d.T, k1f.e(-1, 48, 80));
                fj8 fj8Var = new fj8(null, new g83(), (byte) 1);
                d.X = fj8Var;
                fj8Var.j0 = true;
                fj8Var.h0 = false;
                vk8 vk8Var = new vk8(d.e.getContext());
                d.Y = vk8Var;
                vk8Var.setFactory(new ViewSwitcher.ViewFactory() { // from class: w5a
                    @Override // android.widget.ViewSwitcher.ViewFactory
                    public final View makeView() {
                        SecretMediaViewer secretMediaViewer = SecretMediaViewer.this;
                        return new uk8(parentActivity, secretMediaViewer.Z, secretMediaViewer.X, new xq0(secretMediaViewer, (byte) 3), new v5a());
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
                imageView.setBackground(nwb.K(bm.M(64.0f), 1711276032));
                nn8 nn8Var = new nn8(28);
                d.V = nn8Var;
                nn8Var.setCallback(d.U);
                d.U.setImageDrawable(d.V);
                d.U.setScaleType(ImageView.ScaleType.CENTER);
                d.U.setScaleX(0.6f);
                d.U.setScaleY(0.6f);
                d.U.setAlpha(0.0f);
                d.U.setPivotX(bm.M(32.0f));
                d.U.setPivotY(bm.M(32.0f));
                d.e.addView(d.U, k1f.e(64, 64, 17));
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
                d.c = layoutParams2;
                layoutParams2.height = -1;
                layoutParams2.format = -3;
                layoutParams2.width = -1;
                layoutParams2.gravity = 48;
                layoutParams2.type = 99;
                layoutParams2.flags = -2147409656;
                bm.i2();
                imageReceiver.p0(d.e);
                imageReceiver.V0 = true;
                avb m = d.X.m(d.d.getContext());
                bm.E2(m);
                d.e.addView(m);
                d.X.Q(d.e);
                d.X.i0 = true;
            }
            SecretMediaViewer.d().h(messageObject, this.a.fb, Eb, Db);
            return;
        }
        if (pa7.I2(messageObject.F0()) && pa7.j1(messageObject.F0()) != null) {
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(pa7.j1(messageObject.F0()));
            kw1 kw1Var2 = this.a;
            y04 y04Var = new y04(kw1Var2, kw1Var2.getParentActivity(), this.a.Da, arrayList3);
            boolean X7 = this.a.X7();
            y04Var.g0 = X7;
            y04Var.h = X7;
            this.a.showDialog(y04Var);
            return;
        }
        if (pa7.k1(messageObject.k) != null) {
            fdb fdbVar = new fdb(this.a.getParentActivity(), this.a, pa7.k1(messageObject.k), null, (this.a.d1.getVisibility() == 0 || !((chat = this.a.e) == null || we2.t(chat))) ? null : this.a.a0, this.a.Da);
            boolean X72 = this.a.X7();
            fdbVar.g0 = X72;
            fdbVar.h = X72;
            this.a.showDialog(fdbVar);
            return;
        }
        if (pa7.L4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.a5()) || pa7.u3(messageObject.k))) {
            if (messageObject.r4()) {
                if (pa7.u3(messageObject.k) || pa7.S3(messageObject.k)) {
                    this.a.Y9(messageObject, true, false);
                    if (messageObject.T0 != null) {
                        u11 u11Var2 = this.a.yc;
                        if (u11Var2 != null) {
                            u11Var2.a(true);
                        }
                        this.a.yc = vd2Var.getMessageObject() == null ? null : new nv1(this, vd2Var, b);
                        Activity parentActivity2 = this.a.getParentActivity();
                        Uri parse = Uri.parse(messageObject.T0);
                        kw1 kw1Var3 = this.a;
                        v11.t(parentActivity2, parse, true, false, false, kw1Var3.yc, null, false, kw1Var3.getMessagesController().n4.L2.f, false, false);
                        return;
                    }
                    return;
                }
                if (pa7.L4(messageObject.k)) {
                    this.a.Y9(messageObject, true, false);
                }
            }
            if (messageObject.M0() > 0.0d && messageObject.h2() > 0 && !messageObject.j3) {
                messageObject.c0 = (float) (messageObject.h2() / messageObject.M0());
            }
            if (!this.a.wa(vd2Var, messageObject) || (c12Var = this.a.c4) == null) {
                return;
            }
            c12Var.a(messageObject, "open_media", od4.f(messageObject), null, false);
            return;
        }
        int i6 = messageObject.D;
        if (i6 == 3) {
            this.a.Eb(messageObject, true);
            try {
                String str2 = messageObject.k.attachPath;
                File file2 = (str2 == null || str2.length() == 0) ? null : new File(messageObject.k.attachPath);
                if (file2 == null || !file2.exists()) {
                    hf4 fileLoader = this.a.getFileLoader();
                    TLRPC.Message message3 = messageObject.k;
                    fileLoader.getClass();
                    file2 = hf4.O(message3, false, true);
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
                mf4.g(e, true);
                this.a.F4(messageObject);
                return;
            }
        }
        if (i6 == 4) {
            if (bm.K1(this.a)) {
                boolean D3 = messageObject.D3();
                kw1 kw1Var4 = this.a;
                if (!D3) {
                    qi6 qi6Var = new qi6(kw1Var4.h != null ? 0 : 3);
                    qi6Var.M0 = this.a;
                    qi6Var.G0(messageObject);
                    this.a.presentFragment(qi6Var);
                    return;
                }
                TLRPC.Chat chat2 = kw1Var4.e;
                if (chat2 != null && !we2.n(chat2) && !this.a.e.megagroup) {
                    i4 = 6;
                }
                qi6 qi6Var2 = new qi6(i4);
                qi6Var2.M0 = this.a;
                qi6Var2.G0(messageObject);
                this.a.presentFragment(qi6Var2);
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
                hf4 fileLoader2 = this.a.getFileLoader();
                TLRPC.Message message4 = messageObject.k;
                fileLoader2.getClass();
                File O = hf4.O(message4, false, true);
                if (O.exists()) {
                    file = O;
                }
            }
            mwb u = nwb.u(file, messageObject.J0(), null, true);
            kw1 kw1Var5 = this.a;
            if (u != null) {
                kw1Var5.presentFragment(new dzb(u));
                return;
            }
            kw1Var5.N4 = -1;
        }
        if (messageObject.x()) {
            PhotoViewer r0 = PhotoViewer.r0();
            kw1 kw1Var6 = this.a;
            r0.T1(null, kw1Var6, kw1Var6.Da);
            PhotoViewer r02 = PhotoViewer.r0();
            kw1 kw1Var7 = this.a;
            if (messageObject.D != 0) {
                j = kw1Var7.l6;
                j2 = kw1Var7.d7;
                j3 = kw1Var7.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            pa7Var = messageObject;
            r02.l1(pa7Var, kw1Var7, j, j2, j3, this.a.fb);
            z2 = true;
        } else {
            pa7Var = messageObject;
            z2 = false;
        }
        Pattern pattern = zq6.a;
        String R0 = pa7Var.R0();
        if (!"md".equalsIgnoreCase(R0) && !"mkd".equalsIgnoreCase(R0) && !"mdwn".equalsIgnoreCase(R0) && !"mkdn".equalsIgnoreCase(R0) && !"mdown".equalsIgnoreCase(R0) && !"markdown".equalsIgnoreCase(R0)) {
            String u1 = pa7Var.u1();
            if (u1 != null) {
                String lowerCase = u1.toLowerCase();
                if (!lowerCase.startsWith("text/markdown")) {
                    if (!lowerCase.startsWith("text/x-markdown")) {
                    }
                }
            }
            if (!zq6.g(pa7Var)) {
                pa7Var2 = pa7Var;
                if (z2) {
                    try {
                        bm.u2(pa7Var2, this.a.getParentActivity(), this.a.Da, false);
                        return;
                    } catch (Exception e2) {
                        mf4.g(e2, true);
                        this.a.F4(pa7Var2);
                        return;
                    }
                }
                return;
            }
        }
        pa7Var2 = pa7Var;
        kw1 kw1Var8 = this.a;
        if (kw1Var8.getParentActivity() != null) {
            de deVar = new de(3, kw1Var8.Da, kw1Var8.getParentActivity());
            deVar.setCanceledOnTouchOutside(false);
            boolean[] zArr = {false};
            deVar.setOnCancelListener(new mp1(zArr, (byte) 0));
            deVar.r(150L);
            new Thread(new nf7(kw1Var8, pa7Var2, deVar, zArr, (byte) 29)).start();
        }
        z2 = true;
        if (z2) {
        }
    }

    @Override // pd2
    public final void r0() {
        vd2 vd2Var;
        pa7 messageObject;
        fn m;
        kw1 kw1Var = this.a;
        if (kw1Var.A3 || bna.v0 || kw1Var.A0 == null || kw1Var.getParentActivity() == null || kw1Var.fragmentView == null) {
            return;
        }
        yl5 yl5Var = kw1Var.I2;
        if (yl5Var == null) {
            int indexOfChild = kw1Var.m1.indexOfChild(kw1Var.U);
            if (indexOfChild == -1) {
                return;
            }
            yl5 x4 = kw1Var.x4(250.0f, 3, indexOfChild + 1, false);
            kw1Var.I2 = x4;
            x4.d = 10000L;
            x4.m(kw1Var.getParentActivity().getResources().getDrawable(R.drawable.tooltip_sound).mutate());
            kw1Var.I2.u(kh6.M0(2131753747, null));
        } else if (yl5Var.W) {
            return;
        }
        int childCount = kw1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = kw1Var.A0.getChildAt(i);
            if ((childAt instanceof vd2) && (messageObject = (vd2Var = (vd2) childAt).getMessageObject()) != null && pa7.L4(messageObject.k) && (m = vd2Var.getPhotoImage().m()) != null && m.o() >= 3000 && !kw1Var.I2.W) {
                ImageReceiver photoImage = vd2Var.getPhotoImage();
                float w7 = kw1Var.w7(vd2Var, photoImage.M0);
                float f = photoImage.O0;
                View view = (View) vd2Var.getParent();
                float w72 = kw1Var.w7(vd2Var, -vd2Var.getTop());
                if (w7 <= bm.M(80.0f)) {
                    continue;
                } else if ((w7 + f) - w72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                    kw1Var.fc = vd2Var;
                    yl5 yl5Var2 = kw1Var.I2;
                    yl5Var2.r0 = new so1(kw1Var, (byte) 10);
                    yl5Var2.x(kw1Var.v7(vd2Var, vd2Var.getNoSoundIconCenterX()), w7, true);
                    bna.C(true);
                    return;
                }
            }
        }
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
    
        if (we2.p0(r5.e) == false) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x06e9, code lost:
    
        if (r4.isEmpty() != false) goto L185;
     */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0880  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x09c3 A[LOOP:3: B:262:0x09c1->B:263:0x09c3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0a27  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0a41  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0ace  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x095e  */
    @Override // pd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s0(vd2 vd2Var, TLRPC.PollAnswer pollAnswer) {
        kq8 kq8Var;
        TLRPC.PollAnswer pollAnswer2;
        kq8 kq8Var2;
        kw1 kw1Var;
        hq8 hq8Var;
        hq8 hq8Var2;
        boolean z;
        sm0 sm0Var;
        boolean z2;
        wz5 wz5Var;
        kq8 kq8Var3;
        pa7 pa7Var;
        kw1 kw1Var2;
        boolean z3;
        ArrayList arrayList;
        int i;
        int size;
        int i2;
        ViewGroup viewGroup;
        kq8 kq8Var4;
        boolean z4;
        TLRPC.User user;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll;
        boolean z5;
        byte[] bArr;
        hq8 hq8Var3;
        TLRPC.PollAnswerVoters pollAnswerVoters;
        boolean z6;
        kq8 kq8Var5;
        ArrayList arrayList2;
        byte[] bArr2;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll2;
        kw1 kw1Var3;
        TLRPC.PollAnswer pollAnswer3;
        String str;
        boolean z7;
        kw1 kw1Var4;
        String str2;
        boolean z8;
        String str3;
        ArrayList<TLRPC.PollAnswerVoters> arrayList3;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll3;
        kw1 kw1Var5 = this.a;
        if (kw1Var5.getParentActivity() != null && kw1Var5.getParentActivity() != null) {
            yl5 yl5Var = kw1Var5.M1;
            if (yl5Var != null && yl5Var.W) {
                yl5Var.f(true);
            }
            iu1 iu1Var = kw1Var5.Q1;
            if (iu1Var != null && iu1Var.W) {
                iu1Var.f(true);
            }
            pa7 primaryMessageObject = vd2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia n1 = pa7.n1(primaryMessageObject);
            if (primaryMessageObject != null && (n1 instanceof TLRPC.TL_messageMediaPoll)) {
                kw1Var5.v5 = primaryMessageObject;
                kw1Var5.w5 = null;
                kq8 kq8Var6 = new kq8(kw1Var5.getParentActivity(), kw1Var5.getResourceProvider());
                byte[] bArr3 = pollAnswer.option;
                kq8Var6.M = vd2Var;
                kq8Var6.Q = bArr3;
                pa7 messageObject = vd2Var.getMessageObject();
                kq8Var6.I = messageObject;
                kq8Var6.J = messageObject != null && messageObject.P3();
                vd2 vd2Var2 = kq8Var6.M;
                hq8 hq8Var4 = kq8Var6.d;
                if (vd2Var2 != null) {
                    kq8Var6.N = kw1Var5.R9 - bm.M(4.0f);
                    kq8Var6.O = vd2Var.h;
                    if (vd2Var.getParent() instanceof View) {
                        View view = (View) vd2Var.getParent();
                        kq8Var6.N = view.getY() + kq8Var6.N;
                        kq8Var6.O = view.getY() + kq8Var6.O;
                    }
                    int width = kq8Var6.M.getWidth();
                    int height = kq8Var6.M.getHeight();
                    kq8Var6.M.getHeight();
                    iq8 iq8Var = new iq8(kq8Var6, kq8Var6.getContext(), njc.t0, kq8Var6.M.getResourcesProvider(), bArr3, width, height);
                    kq8Var = kq8Var6;
                    kq8Var.K = iq8Var;
                    kq8Var.M.q0(iq8Var);
                    kq8Var.K.r0(kq8Var.M);
                    kq8Var.K.setDelegate(new egf((byte) 23));
                    iq8 iq8Var2 = kq8Var.K;
                    pa7 pa7Var2 = kq8Var.I;
                    ka7 currentMessagesGroup = kq8Var.M.getCurrentMessagesGroup();
                    vd2 vd2Var3 = kq8Var.M;
                    iq8Var2.w3(pa7Var2, currentMessagesGroup, vd2Var3.F, vd2Var3.E, vd2Var3.G, false);
                    iq8 iq8Var3 = kq8Var.K;
                    iq8Var3.g6 = bArr3;
                    hq8Var4.addView(iq8Var3, new FrameLayout.LayoutParams(kq8Var.M.getWidth(), height, 51));
                    jq8 jq8Var = new jq8(kq8Var.getContext(), njc.t0, kq8Var.M.getResourcesProvider(), width, height, (byte) 0);
                    kq8Var.L = jq8Var;
                    kq8Var.M.s0(jq8Var);
                    kq8Var.M.q0(kq8Var.L);
                    kq8Var.L.r0(kq8Var.M);
                    kq8Var.L.setDelegate(new edf((byte) 23));
                    jq8 jq8Var2 = kq8Var.L;
                    pa7 pa7Var3 = kq8Var.I;
                    ka7 currentMessagesGroup2 = kq8Var.M.getCurrentMessagesGroup();
                    vd2 vd2Var4 = kq8Var.M;
                    jq8Var2.w3(pa7Var3, currentMessagesGroup2, vd2Var4.F, vd2Var4.E, vd2Var4.G, false);
                    hq8Var4.addView(kq8Var.L, new FrameLayout.LayoutParams(kq8Var.M.getWidth(), height, 51));
                } else {
                    kq8Var = kq8Var6;
                }
                ts1 ts1Var = kq8Var.f;
                ts1Var.bringToFront();
                hq8 hq8Var5 = kq8Var.e;
                hq8Var5.bringToFront();
                kq8Var.n.bringToFront();
                ts1Var.v(false);
                Activity activity = kq8Var.a;
                View view2 = new View(activity);
                iwb iwbVar = kq8Var.b;
                wz5 J = wz5.J(hq8Var4, iwbVar, view2, true);
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll4 = (TLRPC.TL_messageMediaPoll) pa7.n1(kq8Var.I);
                kq8Var.W = pa7.W4(tL_messageMediaPoll4);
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
                sm0 sm0Var2 = kq8Var.H;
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
                        hq8Var3 = hq8Var4;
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
                            hq8 hq8Var6 = hq8Var4;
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
                            hq8Var4 = hq8Var6;
                            i4 = i5;
                            bArr3 = bArr4;
                            tL_messageMediaPoll4 = tL_messageMediaPoll3;
                        }
                        tL_messageMediaPoll = tL_messageMediaPoll4;
                        bArr = bArr3;
                        hq8Var3 = hq8Var4;
                        pollAnswerVoters = pollAnswerVoters2;
                    }
                    if (pollAnswerVoters == null || pollAnswerVoters.voters <= 0 || !pa7.A(tL_messageMediaPoll)) {
                        kq8Var5 = kq8Var;
                        arrayList2 = arrayList4;
                        hq8Var = hq8Var3;
                        bArr2 = bArr;
                        tL_messageMediaPoll2 = tL_messageMediaPoll;
                    } else {
                        wd9 wd9Var = new wd9(kw1Var5.getCurrentAccount(), iwbVar, activity);
                        wz5 M = J.M();
                        M.W(nwb.r1(0.06f, nwb.w0(nwb.E8, iwbVar)));
                        im0 k = v2e.k(iwbVar);
                        View view3 = M.I;
                        byte b = 0;
                        if (view3 != null) {
                            qm0 c = sm0Var2.c(view3, null, false);
                            c.q(k);
                            view3.setBackground(c);
                        }
                        M.b(R.drawable.ic_ab_back, kh6.M0(2131753741, null), new zo1(J, b), false);
                        M.k();
                        kq8Var5 = kq8Var;
                        arrayList2 = arrayList4;
                        hq8Var = hq8Var3;
                        byte[] bArr5 = bArr;
                        tL_messageMediaPoll2 = tL_messageMediaPoll;
                        View a = wd9Var.a(kw1Var5, pa7.B0(kq8Var.I.k), kq8Var.I.f1(), bArr5, pollAnswerVoters.voters, new u75(kq8Var, kw1Var5, (byte) 21));
                        kw1Var5 = kw1Var5;
                        bArr2 = bArr5;
                        M.q(a);
                        wd9Var.setMinimumHeight(bm.M(48.0f));
                        wd9Var.setText(kh6.G(pollAnswerVoters.voters, "PollVotesCount", new Object[0]));
                        wd9Var.a.d(pollAnswerVoters.recent_voters, false);
                        wd9Var.setLayoutParams(k1f.o(-1, 48));
                        int i9 = nwb.I5;
                        pg0 Y = nwb.Y(nwb.x0(null, i9, false), 12, 0);
                        hxb M2 = lxb.M(i9);
                        wd9Var.setBackground(Y);
                        lxb.j(wd9Var, Y, null, M2, null);
                        wd9Var.setOnClickListener(new ix5(J, M, (byte) 27));
                        J.q(wd9Var);
                        J.k();
                    }
                    if (!z9) {
                        kw1Var3 = kw1Var5;
                        pollAnswer3 = pollAnswer2;
                        kq8Var2 = kq8Var5;
                        str = null;
                        z7 = false;
                    } else if (z6) {
                        str = null;
                        CharSequence M0 = kh6.M0(2131743412, null);
                        TLRPC.PollAnswer pollAnswer6 = pollAnswer2;
                        kq8Var2 = kq8Var5;
                        Runnable eq8Var = new eq8(kq8Var2, z5, kw1Var5, arrayList2, pollAnswer6);
                        kw1Var3 = kw1Var5;
                        pollAnswer3 = pollAnswer6;
                        z7 = false;
                        J.b(R.drawable.msg_unvote, M0, eq8Var, false);
                    } else {
                        kw1Var3 = kw1Var5;
                        pollAnswer3 = pollAnswer2;
                        kq8Var2 = kq8Var5;
                        ArrayList arrayList7 = arrayList2;
                        str = null;
                        z7 = false;
                        if (oq8.a(kq8Var2.I) == 0) {
                            J.b(R.drawable.msg_select, kh6.M0(2131746822, null), new eq8(kq8Var2, z5, pollAnswer3, kw1Var3, arrayList7), false);
                        }
                    }
                    if (kw1Var3.N4()) {
                        J.b(R.drawable.menu_reply, kh6.M0(2131746836, str), new wd8((Object) kq8Var2, (Object) kw1Var3, (Object) pollAnswer3, (byte) 8), z7);
                    }
                    if (pa7.B0(kq8Var2.I.k) >= 0 || pollAnswer3.option == null) {
                        kw1Var4 = kw1Var3;
                        str2 = null;
                        z8 = false;
                    } else {
                        xi7 s1 = xi7.s1(kq8Var2.I.K1);
                        kw1Var4 = kw1Var3;
                        String q = gi3.q(s1.b2(pa7.B0(kq8Var2.I.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(s1.P2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            StringBuilder sb2 = new StringBuilder("c/");
                            str3 = "/";
                            sb2.append(-pa7.B0(kq8Var2.I.k));
                            q = sb2.toString();
                        } else {
                            str3 = "/";
                        }
                        sb.append(q);
                        sb.append(str3);
                        sb.append(kq8Var2.I.f1());
                        sb.append("?option=");
                        sb.append(new String(Base64.encode(pollAnswer3.option, 9)));
                        str2 = null;
                        z8 = false;
                        J.b(R.drawable.msg_link, kh6.M0(2131751720, null), new kk8(kq8Var2, sb.toString(), (byte) 3), false);
                    }
                    J.b(R.drawable.msg_copy, kh6.M0(2131751725, str2), new kk8(kq8Var2, pollAnswer3, (byte) 4), z8);
                    TLRPC.Peer peer = pollAnswer3.added_by;
                    if (peer != null) {
                        long n = gi3.n(peer);
                        long e = njc.h(kq8Var2.I.K1).e();
                        long currentTime = ConnectionsManager.getInstance(kq8Var2.I.K1).getCurrentTime();
                        long g = xi7.s1(kq8Var2.I.K1).n4.X.g(TimeUnit.SECONDS) + pollAnswer3.date;
                        if (!pa7.m3(kq8Var2.I.k)) {
                            TLRPC.Poll poll2 = tL_messageMediaPoll2.poll;
                            if (!poll2.closed && (poll2.creator || (n == e && currentTime < g))) {
                                J.b(R.drawable.msg_delete, kh6.M0(2131751556, null), new kk8(kq8Var2, bArr2, (byte) 5), true);
                            }
                        }
                        J.k();
                        TLObject b2 = xi7.s1(kq8Var2.I.K1).b2(n);
                        SpannableStringBuilder U2 = bm.U2(kh6.V(null, null, 2131746847, gi3.t(b2), kh6.x(pollAnswer3.date, true)));
                        kw1Var = kw1Var4;
                        vv6 vv6Var = new vv6((Object) kq8Var2, n, (Object) kw1Var, (byte) 23);
                        Context context = J.e;
                        FrameLayout frameLayout = new FrameLayout(context);
                        int i10 = nwb.i6;
                        iwb iwbVar2 = J.d;
                        pg0 Y2 = nwb.Y(nwb.w0(i10, iwbVar2), 0, 12);
                        hxb M3 = lxb.M(i10);
                        frameLayout.setBackground(Y2);
                        lxb.j(frameLayout, Y2, null, M3, iwbVar2);
                        lf0 lf0Var = new lf0(context);
                        lf0Var.setRoundRadius(bm.M(17.0f));
                        zc0 zc0Var = new zc0((iwb) null);
                        zc0Var.k(b2);
                        lf0Var.g(b2, zc0Var);
                        frameLayout.addView(lf0Var, k1f.d(34, 34.0f, 51, 13.0f, 11.0f, 0.0f, 11.0f));
                        TextView textView = new TextView(context);
                        lxb.X(textView, nwb.j5, iwbVar2);
                        textView.setTextSize(1, 14.0f);
                        textView.setText(U2);
                        textView.setMaxWidth(bm.M(150.0f));
                        textView.setLineSpacing(bm.M(3.0f), 1.0f);
                        frameLayout.addView(textView, k1f.d(-2, -2.0f, 55, 59.0f, 8.0f, 16.0f, 0.0f));
                        frameLayout.setOnClickListener(new ix5(J, vv6Var, (byte) 2));
                        J.r(frameLayout, k1f.o(-1, -2));
                    } else {
                        kw1Var = kw1Var4;
                    }
                } else {
                    kq8Var2 = kq8Var;
                    kw1Var = kw1Var5;
                    hq8Var = hq8Var4;
                }
                J.W(nwb.r1(0.06f, nwb.w0(nwb.E8, iwbVar)));
                J.T(sm0Var2, v2e.k(iwbVar), false);
                J.b0();
                ViewGroup viewGroup2 = J.H;
                kq8Var2.S = viewGroup2;
                viewGroup2.setPivotX(0.0f);
                kq8Var2.S.setPivotY(0.0f);
                hq8Var5.addView(kq8Var2.S, k1f.e(-2, -2, 51));
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                kw1Var.I6(primaryMessageObject, arrayList8, arrayList9, arrayList10);
                tm1 tm1Var = new tm1(kw1Var, (byte) 10);
                pa7 pa7Var4 = kq8Var2.I;
                ArrayList arrayList11 = kw1Var.getMediaDataController().n;
                boolean z11 = (kw1Var.z() || kw1Var.W7() || kw1Var.f != null || !pa7Var4.x2() || (we2.T(kw1Var.e) && !kw1Var.e.megagroup) || we2.p0(kw1Var.e) || arrayList11.isEmpty() || !pa7Var4.k.reactions.can_see_list || pa7Var4.l4()) ? false : true;
                if (pa7Var4.l3()) {
                    hq8Var2 = hq8Var5;
                    TLRPC.ChatFull N0 = kw1Var.getMessagesController().N0(-pa7Var4.a1());
                    if (N0 != null) {
                        if (!kw1Var.z()) {
                            if (kw1Var.g4 != 5) {
                                if (!kw1Var.W7()) {
                                    if (pa7Var4.d4()) {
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
                    hq8Var2 = hq8Var5;
                    if (!pa7Var4.l4() && kw1Var.g4 != 5 && !kw1Var.z() && !kw1Var.W7() && pa7Var4.d4()) {
                        if ((r7 = kw1Var.s8) != null) {
                        }
                    }
                    z = false;
                }
                boolean z12 = z;
                boolean z13 = (z11 || kw1Var.W7() || kw1Var.e == null || !pa7Var4.P3() || !pa7Var4.q4() || pa7Var4.Z2() || pa7Var4.o4() || pa7Var4.n4() || pa7Var4.k.media_unread || pa7Var4.F4() || ConnectionsManager.getInstance(kw1Var.getCurrentAccount()).getCurrentTime() - pa7Var4.k.date >= kw1Var.getMessagesController().n4.Z0.f() || (!we2.n0(kw1Var.e) && we2.T(kw1Var.e)) || (chatFull = kw1Var.s8) == null || chatFull.participants_count > kw1Var.getMessagesController().n4.Y0.f() || (pa7Var4.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || kw1Var.g4 == 3 || !pa7Var4.z() || we2.p0(kw1Var.e)) ? false : true;
                if (kw1Var.e == null || pa7Var4.O3() || !we2.p0(kw1Var.e) || !we2.A(kw1Var.getCurrentAccount(), kw1Var.e, 24)) {
                    sm0Var = sm0Var2;
                } else {
                    sm0Var = sm0Var2;
                    long j = kw1Var.e.linked_monoforum_id;
                    pa7Var4.a1();
                }
                if (!z11 && kw1Var.e == null && kw1Var.h == null && (user = kw1Var.f) != null && !bkc.D(user) && !bkc.B(kw1Var.f) && !bkc.u(kw1Var.f)) {
                    TLRPC.User user2 = kw1Var.f;
                    if (!user2.bot && !bkc.C(user2.id) && (((userFull = kw1Var.t8) == null || !userFull.read_dates_private) && !kw1Var.W7() && pa7Var4.P3() && pa7Var4.q4() && !pa7Var4.Z2() && !pa7Var4.o4() && !pa7Var4.n4() && !pa7Var4.k.media_unread && !pa7Var4.F4() && kw1Var.getConnectionsManager().getCurrentTime() - pa7Var4.k.date < kw1Var.getMessagesController().n4.a1.f() && !(pa7Var4.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                        z2 = true;
                        TLRPC.User user3 = kw1Var.f;
                        boolean z14 = ((user3 == null && (bkc.B(user3) || bkc.u(kw1Var.f))) || kw1Var.W7() || !pa7Var4.Y2() || (pa7Var4.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                        wz5 J2 = wz5.J(hq8Var, kw1Var.getResourceProvider(), null, !z11 || z13);
                        if (z13) {
                            kq8 kq8Var7 = kq8Var2;
                            wz5Var = J2;
                            kq8Var3 = kq8Var7;
                            pa7Var = pa7Var4;
                            kw1Var2 = kw1Var;
                            z3 = z12;
                            arrayList = arrayList10;
                            i = 24;
                            if (z2) {
                                wz5Var.r(new tb7(kq8Var3.getContext(), 0, pa7Var, new cq8(kq8Var3, (byte) 1), kq8Var3.b), k1f.o(-1, 36));
                                wz5Var.k();
                            } else if (z14) {
                                wz5Var.r(new tb7(kq8Var3.getContext(), 1, pa7Var, new cq8(kq8Var3, (byte) 2), kq8Var3.b), k1f.o(-1, 36));
                                wz5Var.k();
                            }
                        } else {
                            zb7 zb7Var = new zb7(kq8Var2.getContext(), kw1Var.getCurrentAccount(), pa7Var4, kw1Var.e);
                            FrameLayout frameLayout2 = new FrameLayout(kq8Var2.getContext());
                            frameLayout2.addView(zb7Var, k1f.c(36.0f, -1));
                            wz5 M4 = J2.M();
                            c8 c8Var = new c8(0, kq8Var2.b, kq8Var2.getContext(), true, false);
                            c8Var.setItemHeight(44);
                            kq8 kq8Var8 = kq8Var2;
                            c8Var.k(kh6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                            pa7Var = pa7Var4;
                            c8Var.getTextView().setPadding(kh6.a0 ? 0 : bm.M(40.0f), 0, kh6.a0 ? bm.M(40.0f) : 0, 0);
                            FrameLayout frameLayout3 = new FrameLayout(kq8Var8.getContext());
                            LinearLayout linearLayout = new LinearLayout(kq8Var8.getContext());
                            lxb.h(nwb.G8, iwbVar, linearLayout);
                            linearLayout.setOrientation(1);
                            kw1 kw1Var6 = kw1Var;
                            hf9 a2 = zb7Var.a();
                            frameLayout3.addView(c8Var);
                            linearLayout.addView(frameLayout3);
                            z3 = z12;
                            linearLayout.addView(new l8(kq8Var8.getContext(), iwbVar), k1f.o(-1, 8));
                            frameLayout3.setOnClickListener(new fq8(J2, (byte) 0));
                            arrayList = arrayList10;
                            i = 24;
                            gq8 gq8Var = new gq8(kq8Var8, zb7Var, kw1Var6, a2, linearLayout, J2, M4);
                            kw1Var2 = kw1Var6;
                            kq8Var3 = kq8Var8;
                            wz5Var = J2;
                            zb7Var.setOnClickListener(gq8Var);
                            linearLayout.addView(a2, k1f.o(-1, -2));
                            M4.q(linearLayout);
                            wz5Var.q(frameLayout2);
                            wz5Var.k();
                        }
                        size = arrayList8.size();
                        for (i2 = 0; i2 < size; i2++) {
                            wz5Var.b(((Integer) arrayList8.get(i2)).intValue(), (CharSequence) arrayList9.get(i2), new yb5((Object) kq8Var3, (Object) tm1Var, ((Integer) arrayList.get(i2)).intValue(), (byte) 28), false);
                        }
                        wz5Var.W(nwb.r1(0.06f, nwb.w0(nwb.E8, iwbVar)));
                        wz5Var.T(sm0Var, v2e.k(iwbVar), false);
                        wz5Var.b0();
                        ViewGroup viewGroup3 = wz5Var.H;
                        kq8Var3.U = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        kq8Var3.U.setPivotY(0.0f);
                        ViewGroup viewGroup4 = hq8Var2;
                        viewGroup4.addView(kq8Var3.U, k1f.e(-2, -2, 51));
                        viewGroup = kq8Var3.U;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new p68(kq8Var3, (byte) 12));
                            kq8Var3.U.setOnTouchListener(new c7(kq8Var3, (byte) 14));
                        }
                        if (z3) {
                            kq8Var4 = kq8Var3;
                            z4 = true;
                        } else {
                            kq8 kq8Var9 = kq8Var3;
                            kw1 kw1Var7 = kw1Var2;
                            nc9 nc9Var = new nc9((kw1Var2.getUserConfig().e() > kw1Var2.a() ? 1 : (kw1Var2.getUserConfig().e() == kw1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, kw1Var2.getCurrentAccount(), kq8Var3.b, kq8Var3.getContext(), kw1Var7);
                            nc9Var.a = true;
                            int M5 = bm.M(4.0f) + (kh6.a0 ? 0 : i);
                            int M6 = bm.M(4.0f);
                            int M7 = bm.M(4.0f);
                            if (!kh6.a0) {
                                i = 0;
                            }
                            nc9Var.setPadding(M5, M6, M7 + i, bm.M(22.0f));
                            kq8Var4 = kq8Var9;
                            pa7 pa7Var5 = pa7Var;
                            nc9Var.setDelegate(new uga(kq8Var4, kw1Var7, pa7Var5, nc9Var, (byte) 13));
                            kq8Var4.R = nc9Var;
                            viewGroup4.addView(nc9Var, k1f.e(-2, (int) ((nc9Var.getTopOffset() / bm.p) + 52.0f + 22.0f), 51));
                            TLRPC.ChatFull chatFull2 = kw1Var7.s8;
                            z4 = true;
                            nc9Var.m(pa7Var5, chatFull2, true);
                            kq8Var4.R.setTransitionProgress(1.0f);
                        }
                        kq8Var4.e();
                        kq8Var4.f0 = new dv1(this, (byte) 0);
                        kq8Var4.show();
                        return z4;
                    }
                }
                z2 = false;
                TLRPC.User user32 = kw1Var.f;
                if (user32 == null) {
                }
                wz5 J22 = wz5.J(hq8Var, kw1Var.getResourceProvider(), null, !z11 || z13);
                if (z13) {
                }
                size = arrayList8.size();
                while (i2 < size) {
                }
                wz5Var.W(nwb.r1(0.06f, nwb.w0(nwb.E8, iwbVar)));
                wz5Var.T(sm0Var, v2e.k(iwbVar), false);
                wz5Var.b0();
                ViewGroup viewGroup32 = wz5Var.H;
                kq8Var3.U = viewGroup32;
                viewGroup32.setPivotX(0.0f);
                kq8Var3.U.setPivotY(0.0f);
                ViewGroup viewGroup42 = hq8Var2;
                viewGroup42.addView(kq8Var3.U, k1f.e(-2, -2, 51));
                viewGroup = kq8Var3.U;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z3) {
                }
                kq8Var4.e();
                kq8Var4.f0 = new dv1(this, (byte) 0);
                kq8Var4.show();
                return z4;
            }
        }
        return false;
    }

    @Override // pd2
    public final String t(long j) {
        TLRPC.Peer peer;
        String C0;
        kw1 kw1Var = this.a;
        if (!bkc.w(kw1Var.f)) {
            TLRPC.Chat chat = kw1Var.e;
            if (chat != null && !we2.V(chat) && (C0 = kw1Var.getMessagesController().C0(kw1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = kw1Var.r4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return kh6.M0(2131743610, null);
            }
        }
        return null;
    }

    @Override // pd2
    public final void t1(vd2 vd2Var, int i) {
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
        pa7 messageObject = vd2Var.getMessageObject();
        File file = null;
        byte b = 1;
        if (i == 19) {
            u11 u11Var = this.a.yc;
            if (u11Var != null) {
                u11Var.a(true);
            }
            this.a.yc = vd2Var.getMessageObject() != null ? new nv1(this, vd2Var, (byte) 2) : null;
            kw1 kw1Var = this.a;
            final u11 u11Var2 = kw1Var.yc;
            final Activity parentActivity = kw1Var.getParentActivity();
            final iwb resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            u11Var2.d();
            u11Var2.b = new co0(atomicBoolean, (byte) 0);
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
            final String b2 = go0.b(messageObject);
            TLRPC.Chat M0 = xi7.s1(njc.t0).M0(Long.valueOf(-messageObject.a1()));
            final boolean z = M0 != null && we2.V(M0);
            final long j = messageObject.k.date * 1000;
            wo0.e(messageObject, new glc(atomicBoolean, u11Var2, z, b2, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) { // from class: do0
                public final /* synthetic */ AtomicBoolean a;
                public final /* synthetic */ u11 b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ String d;
                public final /* synthetic */ TLRPC.TL_messageMediaGiveaway e;
                public final /* synthetic */ Activity f;
                public final /* synthetic */ iwb g;

                {
                    this.e = tL_messageMediaGiveaway2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override // glc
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
                    iwb iwbVar = this.g;
                    if (z2) {
                        go0.d(z3, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, iwbVar);
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        go0.e(z3, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, iwbVar);
                    }
                }
            }, new vn0(atomicBoolean, u11Var2, (byte) 0));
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
            this.a.Ka(vd2Var);
            return;
        }
        if (i == 80) {
            kw1 kw1Var2 = this.a;
            pn pnVar = wq8.H1;
            if (kw1Var2.getParentActivity() != null) {
                kw1Var2.showDialog(new wq8(kw1Var2.getContext(), kw1Var2.getCurrentAccount(), messageObject, kw1Var2.getResourceProvider()));
                return;
            }
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 == null || (webPage = messageMedia4.webpage) == null || webPage.cached_page == null) {
                return;
            }
            c12 c12Var = this.a.c4;
            if (c12Var != null) {
                String str = webPage.url;
                wd4 wd4Var = c12Var.n;
                long uptimeMillis = SystemClock.uptimeMillis();
                if (str == null || !str.equals(wd4Var.a) || uptimeMillis - wd4Var.b >= 1000) {
                    wd4Var.a = str;
                    wd4Var.b = uptimeMillis;
                    c12Var.a(messageObject, "open_iv", null, null, false);
                }
            }
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(messageObject) == null) {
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
                user2 = xi7.s1(i5).X1(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            kw1 kw1Var3 = this.a;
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
                kw1Var3.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File i1 = bm.i1();
                    i1.mkdirs();
                    file = new File(i1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                kw1Var3.showDialog(new lf8(kw1Var3, null, user2, null, file, ze8.i(str2, false), str4, str5, kw1Var3.Da));
                return;
            } catch (Exception e) {
                mf4.g(e, true);
                return;
            }
        }
        if (i == 30) {
            this.a.presentFragment(new kw1(j07.k(messageObject.k.media.user_id, "user_id")));
            return;
        }
        if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = xi7.s1(i4).X1(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.Z1)) {
                    f = messageObject.Z1.toString();
                } else if (TextUtils.isEmpty(user.phone)) {
                    String str6 = pa7.o1(messageObject.k).phone_number;
                    f = !TextUtils.isEmpty(str6) ? ze8.g().f(str6) : kh6.M0(2131747498, null);
                } else {
                    f = kwb.k(new StringBuilder("+"), user.phone, ze8.g());
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", f);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new iw2(bundle2));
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
            u11 u11Var3 = this.a.yc;
            if (u11Var3 != null) {
                u11Var3.a(true);
            }
            this.a.yc = vd2Var.getMessageObject() != null ? new nv1(this, vd2Var, (byte) 3) : null;
            if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                String group = matcher.group(1);
                i2 = ((e) this.a).currentAccount;
                if (dy6.d0(i2).q0(group) == null) {
                    this.a.yc.d();
                    TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_inputStickerSetShortName.short_name = group;
                    tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                    i3 = ((e) this.a).currentAccount;
                    this.a.yc.b = new be((Object) this, ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getStickerSet, new ca1(b, this, z3)), (byte) 22);
                    return;
                }
            }
            v11.t(this.a.getParentActivity(), Uri.parse(webPage2.url), true, true, false, this.a.yc, null, false, true, false, false);
            return;
        }
        if (messageObject.r4()) {
            this.a.Y9(messageObject, false, false);
            if (messageObject.T0 != null) {
                u11 u11Var4 = this.a.yc;
                if (u11Var4 != null) {
                    u11Var4.a(true);
                }
                this.a.yc = vd2Var.getMessageObject() != null ? new nv1(this, vd2Var, (byte) 4) : null;
                Activity parentActivity2 = this.a.getParentActivity();
                Uri parse = Uri.parse(messageObject.T0);
                kw1 kw1Var4 = this.a;
                v11.t(parentActivity2, parse, true, false, false, kw1Var4.yc, null, false, kw1Var4.getMessagesController().n4.L2.f, false, false);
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
                        storyItem.dialogId = gi3.n(tL_webPageAttributeStory.peer);
                        tL_webPageAttributeStory.storyItem.messageId = messageObject.f1();
                        tL_webPageAttributeStory.storyItem.messageType = 1;
                        this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, zeb.a(this.a.A0));
                        return;
                    }
                }
            }
            if (this.a.ta(webPage3.url, vd2Var, null, messageObject.f1(), 2)) {
                return;
            }
            u11 u11Var5 = this.a.yc;
            if (u11Var5 != null) {
                u11Var5.a(true);
            }
            this.a.yc = vd2Var.getMessageObject() != null ? new nv1(this, vd2Var, b3) : null;
            v11.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.yc, null, false, true, false, false);
        }
    }

    @Override // pd2
    public final void u(vd2 vd2Var, float f, float f2) {
        kw1 kw1Var = this.a;
        kw1Var.Y5(vd2Var, false, false, f, f2, true, false, false);
        kw1Var.A0.getClass();
        kw1Var.Gc(RecyclerView.S(vd2Var));
    }

    @Override // pd2
    public final void u0(vd2 vd2Var, long j) {
        Bundle k = j07.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, vd2Var.getMessageObject(), null)) {
            eVar.presentFragment(new kw1(k));
        }
    }

    @Override // pd2
    public final void u1(vd2 vd2Var, boolean z, boolean z2) {
        e(vd2Var, z, false, z2);
    }

    @Override // pd2
    public final void v1(pa7 pa7Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            kw1 kw1Var = this.a;
            wx3.D0(kw1Var, pa7Var, kw1Var.fb, str2, str3, str4, str, i, i2, -1, kw1Var.X7());
        } catch (Throwable th) {
            mf4.g(th, true);
        }
    }

    @Override // pd2
    public final boolean w0(vd2 vd2Var) {
        int i;
        pa7 messageObject;
        TLRPC.Message message;
        if (vd2Var == null) {
            return false;
        }
        kw1 kw1Var = this.a;
        if (kw1Var.getParentActivity() == null) {
            return false;
        }
        i = ((e) kw1Var).currentAccount;
        if (!xi7.s1(i).E4() || (messageObject = vd2Var.getMessageObject()) == null || (message = messageObject.k) == null || message.rich_message == null) {
            return false;
        }
        if (!messageObject.L2 || message.translatedRichMessage == null) {
            return messageObject.u(kw1Var.e);
        }
        return false;
    }

    @Override // pd2
    public final void w1(vd2 vd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        boolean z2 = (z || !v11.j(str, false, false)) ? z : true;
        kw1 kw1Var = this.a;
        c12 c12Var = kw1Var.c4;
        if (c12Var != null) {
            c12Var.b(vd2Var.getMessageObject(), str);
        }
        u11 u11Var = kw1Var.yc;
        if (u11Var != null) {
            u11Var.a(true);
        }
        kw1Var.yc = vd2Var.getMessageObject() == null ? null : new qv1(this, vd2Var);
        if (z2 || v11.g(parse, false, null)) {
            v11.t(kw1Var.getParentActivity(), parse, true, true, false, kw1Var.yc, null, false, true, false, false);
        } else {
            dk.o0(kw1Var, str, true, true, true, !z2, kw1Var.yc, webPage, kw1Var.Da);
        }
    }

    @Override // pd2
    public final void x1(vd2 vd2Var) {
        pa7 messageObject = vd2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override // pd2
    public final void y(vd2 vd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        ws5 b;
        String str2;
        boolean isEmpty = TextUtils.isEmpty(str);
        kw1 kw1Var = this.a;
        if (!isEmpty) {
            v11.u(kw1Var.getParentActivity(), "https://" + kw1Var.getMessagesController().P2 + "/nft/" + str);
            return;
        }
        i = ((e) kw1Var).currentAccount;
        lt8 lt8Var = new lt8(kw1Var, i, user, null, null, kw1Var.Da);
        vd2Var.getLocationOnScreen(new int[2]);
        lt8Var.m2 = vd2Var.getNameStatusX();
        lt8Var.n2 = vd2Var.getNameStatusY();
        lt8Var.q2 = vd2Var.getScaleX();
        lt8Var.o2 = vd2Var.getLeft();
        lt8Var.p2 = vd2Var.getTop();
        lt8Var.r2 = vd2Var;
        int f = bkc.f(user);
        if (f < 7) {
            lt8Var.l2 = Integer.valueOf(kw1Var.getThemedColor(nwb.r8[f]));
        } else {
            i2 = ((e) kw1Var).currentAccount;
            oi7 oi7Var = xi7.s1(i2).H3;
            ni7 d = oi7Var != null ? oi7Var.d(f) : null;
            lt8Var.l2 = d != null ? Integer.valueOf(d.f()) : null;
        }
        om omVar = vd2Var.Fa;
        if (omVar != null && (omVar.f[0] instanceof qm)) {
            lt8Var.q2 *= 0.95f;
            if (document != null) {
                lf0 lf0Var = new lf0(kw1Var.getParentActivity());
                tob d2 = vr3.d(document.thumbs, nwb.m6, 0.2f, false);
                TLRPC.PhotoSize x = hf4.x(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = ws5.b(document);
                    if (d2 != null) {
                        d2.e = 512;
                        d2.f = 512;
                    }
                    str2 = "160_160_g";
                } else {
                    if (d2 != null && pa7.L2(document, false)) {
                        d2.e = 512;
                        d2.f = 512;
                    }
                    b = ws5.b(document);
                    str2 = "160_160";
                }
                ws5 ws5Var = b;
                String str3 = str2;
                lf0Var.setLayerNum(7);
                lf0Var.setRoundRadius(bm.M(4.0f));
                lf0Var.k(ws5Var, str3, ws5.c(x, document), "140_140", d2, document);
                if (pa7.C4(document)) {
                    Integer num = lt8Var.l2;
                    lf0Var.setColorFilter(new PorterDuffColorFilter(num != null ? num.intValue() : kw1Var.getThemedColor(nwb.v6), PorterDuff.Mode.SRC_IN));
                    lt8Var.t2 = pa7.j1(document);
                } else {
                    lt8Var.t2 = pa7.j1(document);
                }
                lt8Var.s2 = lf0Var;
                lt8Var.v2 = true;
            }
        }
        kw1Var.showDialog(lt8Var);
    }

    @Override // pd2
    public final boolean y0(long j) {
        TLRPC.ChatFull N0;
        kw1 kw1Var = this.a;
        TLRPC.Chat chat = kw1Var.e;
        if (chat == null || we2.V(chat)) {
            return false;
        }
        xi7 messagesController = kw1Var.getMessagesController();
        long j2 = kw1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && M0 != null && M0.creator) {
            return true;
        }
        wn6 wn6Var = (wn6) messagesController.s1.f(j2);
        if (wn6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) wn6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override // pd2
    public final boolean y1() {
        kw1 kw1Var = this.a;
        return kw1Var.m1.getKeyboardHeight() + kw1Var.Na >= bm.M(20.0f);
    }

    @Override // pd2
    public final void z(vd2 vd2Var) {
        pa7 messageObject;
        if (vd2Var == null || (messageObject = vd2Var.getMessageObject()) == null || messageObject.k == null) {
            return;
        }
        int f1 = messageObject.f1();
        kw1 kw1Var = this.a;
        if (kw1Var.uc == f1 && kw1Var.vc == 7) {
            return;
        }
        TLRPC.InputPeer j1 = kw1Var.getMessagesController().j1(pa7.B0(messageObject.k));
        TL_iv.getRichMessage getrichmessage = new TL_iv.getRichMessage();
        getrichmessage.peer = j1;
        getrichmessage.id = f1;
        u11 u11Var = kw1Var.yc;
        if (u11Var != null) {
            u11Var.a(true);
            kw1Var.yc = null;
        }
        int[] iArr = new int[1];
        pr1 pr1Var = new pr1(kw1Var, f1, vd2Var, (byte) 2);
        pr1Var.b = new hk1(kw1Var, iArr, (byte) 15);
        kw1Var.yc = pr1Var;
        pr1Var.d();
        iArr[0] = kw1Var.getConnectionsManager().sendRequestTyped(getrichmessage, new tc((byte) 0), new bo1(kw1Var, pr1Var, iArr, vd2Var, messageObject, (byte) 2));
    }
}
