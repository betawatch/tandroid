// default package

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import j$.util.Collection;
import j$.util.stream.Collectors;
import java.io.File;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.LongFunction;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_account_getAuthorizationForm;
import org.telegram.tlgen.TLMethod_account_saveSecureValue;
import org.telegram.tlgen.TLMethod_channels_createChannel;
import org.telegram.tlgen.TLMethod_channels_editAdmin;
import org.telegram.tlgen.TLMethod_channels_editBanned;
import org.telegram.tlgen.TLMethod_channels_getParticipant;
import org.telegram.tlgen.TLMethod_channels_inviteToChannel;
import org.telegram.tlgen.TLMethod_channels_joinChannel;
import org.telegram.tlgen.TLMethod_ephemeral_deleteMessage;
import org.telegram.tlgen.TLMethod_ephemeral_deleteWelcomeMessage;
import org.telegram.tlgen.TLMethod_ephemeral_sendMessage;
import org.telegram.tlgen.TLMethod_messages_addChatUser;
import org.telegram.tlgen.TLMethod_messages_checkHistoryImport;
import org.telegram.tlgen.TLMethod_messages_checkHistoryImportPeer;
import org.telegram.tlgen.TLMethod_messages_createChat;
import org.telegram.tlgen.TLMethod_messages_editChatAdmin;
import org.telegram.tlgen.TLMethod_messages_editChatDefaultBannedRights;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_forwardMessages;
import org.telegram.tlgen.TLMethod_messages_getFutureChatCreatorAfterLeave;
import org.telegram.tlgen.TLMethod_messages_initHistoryImport;
import org.telegram.tlgen.TLMethod_messages_migrateChat;
import org.telegram.tlgen.TLMethod_messages_sendInlineBotResult;
import org.telegram.tlgen.TLMethod_messages_sendMultiMedia;
import org.telegram.tlgen.TLMethod_messages_sendScheduledMessages;
import org.telegram.tlgen.TLMethod_messages_startBot;
import org.telegram.tlgen.TLMethod_messages_startHistoryImport;
import org.telegram.tlgen.TLMethod_phone_inviteToGroupCall;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class el {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static ef A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder W2 = cn.W2(xo6.M0(2131746866, null));
        ef efVar = alertDialog$Builder.a;
        efVar.X = W2;
        int i = l8c.F5;
        alertDialog$Builder.l(R.raw.permission_request_location, 72, l8c.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(xo6.M0(2131746862, null), new kg(activity, (byte) 0));
        alertDialog$Builder.g(xo6.M0(2131751695, null), null);
        return efVar;
    }

    public static ef B(Activity activity, boolean z, TLRPC.User user, xs7 xs7Var, h8c h8cVar) {
        int[] iArr = new int[1];
        String[] strArr = {xo6.M0(2131745170, null), xo6.M0(2131745169, null), xo6.M0(2131745168, null), xo6.M0(2131745167, null)};
        LinearLayout m = rl4.m(activity, 1);
        m.setPadding(0, 0, 0, cn.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(xo6.M0(2131748480, null));
        } else if (user != null) {
            textView.setText(xo6.a0(null, null, 2131748477, uwc.k(user, true)));
        } else {
            textView.setText(xo6.M0(2131748478, null));
        }
        n9c.X(textView, l8c.d5, h8cVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((xo6.a0 ? 5 : 3) | 48);
        m.addView(textView, mgf.t(-2, -2, (xo6.a0 ? 5 : 3) | 48, 24, z ? 4 : 0, 24, 8));
        int i = 0;
        while (i < 4) {
            dk9 dk9Var = new dk9(activity, h8cVar);
            dk9Var.d = (byte) 42;
            dk9Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
            dk9Var.setTag(Integer.valueOf(i));
            a(dk9Var, l8c.a7, l8c.y5, h8cVar);
            dk9Var.b(strArr[i], iArr[0] == i);
            m.addView(dk9Var);
            dk9Var.setOnClickListener(new ih(iArr, m));
            i++;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, activity);
        ef efVar = alertDialog$Builder.a;
        if (z) {
            efVar.V = xo6.M0(2131748479, null);
        } else {
            int i2 = l8c.F5;
            int f = h8cVar != null ? h8cVar.f(i2) : l8c.v0(null, i2, false);
            efVar.f0 = new nxa(activity, 0);
            efVar.g0 = f;
            efVar.h0 = -1;
            if (h8cVar == null) {
                alertDialog$Builder.m(i2, null);
            }
        }
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(xo6.M0(2131745012, null), new n(iArr, xs7Var, (byte) 7));
        alertDialog$Builder.h(xo6.M0(2131752532, null), null);
        return efVar;
    }

    public static i01 C(final long j, final long j2, final h8c h8cVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        i01 j3 = j19.j(eVar.getParentActivity(), false, 1, h8cVar);
        j3.R = xo6.M0(2131747486, null);
        j3.S = true;
        CharSequence[] charSequenceArr = {xo6.a0("MuteFor", null, 2131747943, xo6.G(1, "Hours", new Object[0])), xo6.a0("MuteFor", null, 2131747943, xo6.G(8, "Hours", new Object[0])), xo6.a0("MuteFor", null, 2131747943, xo6.G(2, "Days", new Object[0])), xo6.M0(2131747944, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: oi
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                int i2;
                if (i == 0) {
                    i2 = 0;
                } else {
                    int i3 = 1;
                    if (i != 1) {
                        i3 = 2;
                        if (i != 2) {
                            i3 = 3;
                        }
                    }
                    i2 = i3;
                }
                h58.n(hwc.w0).T(j, i2, j2);
                e eVar2 = eVar;
                if (d61.a(eVar2)) {
                    d61.z(eVar2, i2, 0, h8cVar).j();
                }
            }
        };
        j3.O = charSequenceArr;
        j3.N = onClickListener;
        return j3;
    }

    public static void D(Context context, h8c h8cVar, cl clVar) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (context == null) {
            return;
        }
        int i = l8c.d5;
        if (h8cVar != null) {
            v0 = h8cVar.f(i);
            v02 = h8cVar.f(l8c.b5);
            h8cVar.f(l8c.sj);
            h8cVar.f(l8c.wj);
            h8cVar.f(l8c.y8);
            h8cVar.f(l8c.A8);
            h8cVar.f(l8c.c6);
            v03 = h8cVar.f(l8c.Bi);
            v04 = h8cVar.f(l8c.xi);
            v05 = h8cVar.f(l8c.zi);
        } else {
            v0 = l8c.v0(null, i, false);
            v02 = l8c.v0(null, l8c.b5, false);
            l8c.v0(null, l8c.sj, false);
            l8c.v0(null, l8c.wj, false);
            l8c.v0(null, l8c.y8, false);
            l8c.v0(null, l8c.A8, false);
            l8c.v0(null, l8c.c6, false);
            v03 = l8c.v0(null, l8c.Bi, false);
            v04 = l8c.v0(null, l8c.xi, false);
            v05 = l8c.v0(null, l8c.zi, false);
        }
        int i2 = v04;
        int i3 = v05;
        fxd fxdVar = new fxd(context, h8cVar);
        Object obj = fxdVar.b;
        ((i01) obj).x0 = false;
        int[] iArr = {30, 60, j38.E1, j38.J2, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        rk rkVar = new rk(context, h8cVar, iArr);
        rkVar.setMinValue(0);
        rkVar.setMaxValue(20);
        rkVar.setTextColor(v0);
        rkVar.setValue(0);
        byte b = 1;
        rkVar.setFormatter(new ki(iArr, b));
        mk mkVar = new mk(context, rkVar, b);
        mkVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        mkVar.addView(frameLayout, mgf.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(xo6.M0(2131747941, null));
        textView.setTextColor(v0);
        ax2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, mgf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        mkVar.addView(linearLayout, mgf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        ac acVar = new ac(context, (byte) 6);
        linearLayout.addView(rkVar, mgf.l(1.0f, 0, j38.s4));
        rkVar.setOnValueChangedListener(new wh((byte) 19));
        acVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(cn.o());
        int M = cn.M(8.0f);
        acVar.setBackgroundDrawable(l8c.h0(M, M, M, M, i2, i3, i3));
        acVar.setText(xo6.M0(2131753820, null));
        mkVar.addView(acVar, mgf.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new xh((Object) iArr, (Object) rkVar, (Object) clVar, (Object) fxdVar, (byte) 2));
        i01 i01Var = (i01) obj;
        i01Var.Q = mkVar;
        i01Var.show();
        i01Var.o0(v02);
        i01Var.F(v02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        ef efVar = alertDialog$Builder.a;
        efVar.V = str;
        HashMap hashMap = new HashMap();
        int i = l8c.F5;
        hashMap.put("info1", Integer.valueOf(l8c.v0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(l8c.v0(null, i, false)));
        alertDialog$Builder.l(R.raw.not_available, 52, l8c.v0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        efVar.a0 = true;
        alertDialog$Builder.j(xo6.M0(2131751964, null), null);
        efVar.X = str2;
        return alertDialog$Builder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ef F(Activity activity, long j, final long j2, int i, final Runnable runnable, h8c h8cVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = pq7.v1(hwc.w0).c4;
        final int[] iArr = new int[1];
        if (j3 != 0) {
            i3 = 0;
            int i5 = sharedPreferences.getInt("priority_" + j3, 3);
            iArr[0] = i5;
            if (i5 == 3) {
                iArr[0] = 0;
            } else if (i5 == 4) {
                iArr[0] = 1;
            } else if (i5 == 5) {
                iArr[0] = 2;
            } else if (i5 == 0) {
                iArr[0] = 3;
            } else {
                iArr[0] = 4;
            }
            charSequenceArr = new String[]{xo6.M0(2131747442, null), xo6.M0(2131747444, null), xo6.M0(2131747443, null), xo6.M0(2131747445, null), xo6.M0(2131747441, null)};
            i2 = 1;
        } else {
            i2 = 1;
            i3 = 0;
            if (i4 == 1) {
                iArr[0] = sharedPreferences.getInt("priority_messages", 1);
            } else if (i4 == 0) {
                iArr[0] = sharedPreferences.getInt("priority_group", 1);
            } else if (i4 == 2) {
                iArr[0] = sharedPreferences.getInt("priority_channel", 1);
            } else if (i4 == 3) {
                iArr[0] = sharedPreferences.getInt("priority_stories", 1);
            } else if (i4 == 4 || i4 == 5) {
                iArr[0] = sharedPreferences.getInt("priority_react", 1);
            }
            int i6 = iArr[0];
            if (i6 == 4) {
                iArr[0] = 0;
            } else if (i6 == 5) {
                iArr[0] = 1;
            } else {
                c = 2;
                if (i6 == 0) {
                    iArr[0] = 2;
                } else {
                    iArr[0] = 3;
                }
                CharSequence[] charSequenceArr2 = new String[4];
                charSequenceArr2[0] = xo6.M0(2131747444, null);
                charSequenceArr2[1] = xo6.M0(2131747443, null);
                charSequenceArr2[c] = xo6.M0(2131747445, null);
                charSequenceArr2[3] = xo6.M0(2131747441, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = xo6.M0(2131747444, null);
            charSequenceArr22[1] = xo6.M0(2131747443, null);
            charSequenceArr22[c] = xo6.M0(2131747445, null);
            charSequenceArr22[3] = xo6.M0(2131747441, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout m = rl4.m(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, h8cVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            dk9 dk9Var = new dk9(activity, h8cVar);
            dk9Var.setPadding(cn.M(4.0f), i7, cn.M(4.0f), i7);
            dk9Var.setTag(Integer.valueOf(i8));
            a(dk9Var, l8c.a7, l8c.y5, h8cVar);
            dk9Var.b(charSequenceArr[i8], iArr[i7] == i8 ? 1 : i7);
            m.addView(dk9Var);
            dk9Var.setOnClickListener(new View.OnClickListener() { // from class: th
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i9 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = pq7.v1(hwc.w0).c4.edit();
                    long j4 = j3;
                    if (j4 != 0) {
                        int i10 = iArr2[0];
                        if (i10 == 0) {
                            i9 = 3;
                        } else if (i10 == 1) {
                            i9 = 4;
                        } else if (i10 == 2) {
                            i9 = 5;
                        } else if (i10 != 3) {
                            i9 = 1;
                        }
                        edit.putInt("priority_" + j4, i9);
                        h58.n(hwc.w0).f(j4, j2);
                    } else {
                        int i11 = iArr2[0];
                        int i12 = i11 == 0 ? 4 : i11 == 1 ? 5 : i11 == 2 ? 0 : 1;
                        int i13 = i4;
                        SharedPreferences sharedPreferences2 = sharedPreferences;
                        if (i13 == 1) {
                            edit.putInt("priority_messages", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_messages", 1);
                        } else if (i13 == 0) {
                            edit.putInt("priority_group", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_group", 1);
                        } else if (i13 == 2) {
                            edit.putInt("priority_channel", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_channel", 1);
                        } else if (i13 == 3) {
                            edit.putInt("priority_stories", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_stories", 1);
                        } else if (i13 == 4 || i13 == 5) {
                            edit.putInt("priority_react", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_react", 1);
                        }
                        h58.n(hwc.w0).g(i13);
                    }
                    edit.commit();
                    alertDialog$Builder.a.M0.run();
                    runnable.run();
                }
            });
            i8++;
            j3 = j;
            i4 = i;
            i7 = i7;
        }
        String M0 = xo6.M0(2131747468, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(xo6.M0(2131752532, null), null);
        return efVar;
    }

    public static void G(int i, long j, cb3 cb3Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            ii iiVar = new ii(i, j, cb3Var, context, photo);
            i01 i01Var = new i01(1, (h8c) cb3Var, context, true);
            i01Var.E();
            i01Var.R = xo6.M0(2131745771, null);
            i01Var.S = true;
            CharSequence[] charSequenceArr = {xo6.M0(2131745780, null), xo6.M0(2131745786, null), xo6.M0(2131745779, null), xo6.M0(2131745788, null), xo6.M0(2131745785, null), xo6.M0(2131745783, null), xo6.M0(2131745782, null), xo6.M0(2131745784, null)};
            int[] iArr = {R.drawable.msg_clearcache, R.drawable.msg_report_fake, R.drawable.msg_report_violence, R.drawable.msg_block2, R.drawable.msg_report_drugs, R.drawable.msg_report_personal, R.drawable.msg_report_xxx, R.drawable.msg_report_other};
            ji jiVar = new ji(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, cb3Var, iiVar, (byte) 0);
            i01Var.O = charSequenceArr;
            i01Var.P = iArr;
            i01Var.N = jiVar;
            i01Var.show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, vj] */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v9 */
    /* JADX WARN: Type inference failed for: r2v20, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v10, types: [android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, android.widget.TextView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v7, types: [android.view.View] */
    public static fxd H(final Context context, final long j, long j2, int i, boolean z, final cl clVar, Runnable runnable, bl blVar, h8c h8cVar) {
        ?? r22;
        Context context2;
        ViewGroup viewGroup;
        Object obj;
        long j3;
        FrameLayout frameLayout;
        char c;
        ?? r8;
        ViewGroup viewGroup2;
        boolean[] zArr;
        t7 t7Var;
        Calendar calendar;
        int[] iArr;
        String[] strArr;
        om7 om7Var;
        int[] iArr2;
        final yj yjVar;
        t7 t7Var2;
        int i2;
        yj9 yj9Var;
        int i3;
        String[] strArr2;
        vj9 vj9Var;
        om7 om7Var2;
        ?? r4;
        int i4;
        final i01 i01Var;
        TLRPC.User a2;
        TLRPC.UserStatus userStatus;
        boolean z2;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = hwc.h(hwc.w0).e();
        final fxd fxdVar = new fxd(context, h8cVar);
        Object obj2 = fxdVar.b;
        ((i01) obj2).x0 = false;
        final h68 h68Var = new h68(context, h8cVar);
        int i5 = blVar.a;
        int i6 = blVar.c;
        int i7 = blVar.b;
        h68Var.setTextColor(i5);
        h68Var.setTextOffset(cn.M(10.0f));
        h68Var.setItemCount(5);
        final yj yjVar2 = new yj(context, h8cVar);
        yjVar2.setWrapSelectorWheel(true);
        yjVar2.setAllItemsCount(24);
        yjVar2.setItemCount(5);
        yjVar2.setTextColor(i5);
        yjVar2.setTextOffset(-cn.M(10.0f));
        final zj zjVar = new zj(context, h8cVar);
        zjVar.setWrapSelectorWheel(true);
        zjVar.setAllItemsCount(60);
        zjVar.setItemCount(5);
        zjVar.setTextColor(i5);
        zjVar.setTextOffset(-cn.M(34.0f));
        ?? frameLayout2 = new FrameLayout(context);
        ?? vjVar = new vj(context, h68Var, yjVar2, zjVar, (byte) 1);
        vjVar.setClipToPadding(false);
        vjVar.setClipChildren(false);
        vjVar.setOrientation(1);
        frameLayout2.addView(vjVar, mgf.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, mgf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        ViewGroup frameLayout4 = new FrameLayout(context);
        vjVar.addView(frameLayout4, mgf.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        if (j == e) {
            r22 = 0;
            textView.setText(xo6.M0(2131745067, null));
        } else {
            r22 = 0;
            textView.setText(xo6.M0(2131745418, null));
        }
        textView.setTextColor(i5);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        frameLayout4.addView(textView, mgf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 12));
        boolean[] zArr2 = new boolean[1];
        zArr2[r22] = true;
        if (!km3.D(j) || j == e || (a2 = pq7.v1(hwc.w0).a2(Long.valueOf(j))) == null || a2.bot || (userStatus = a2.status) == null || userStatus.expires <= 0) {
            context2 = context;
            viewGroup = frameLayout2;
            obj = obj2;
            j3 = e;
            frameLayout = frameLayout3;
            c = 2;
            r8 = vjVar;
            viewGroup2 = frameLayout4;
            zArr = zArr2;
            t7Var = null;
        } else {
            String k = uwc.k(a2, true);
            if (k.length() > 10) {
                z2 = r22;
                k = k.substring(z2 ? 1 : 0, 10).concat("…");
            } else {
                z2 = r22;
            }
            String str = k;
            viewGroup = frameLayout2;
            obj = obj2;
            frameLayout = frameLayout3;
            r8 = vjVar;
            c = 2;
            zArr = zArr2;
            j3 = e;
            viewGroup2 = frameLayout4;
            t7Var = new t7(context, null, 0, blVar.a, false, h8cVar);
            context2 = context;
            t7Var.setLongClickEnabled(z2);
            t7Var.setSubMenuOpenSide(2);
            t7Var.setIcon(R.drawable.ic_ab_other);
            t7Var.setBackground(l8c.d0(i6, 1, -1));
            viewGroup2.addView(t7Var, mgf.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            t7Var.g(1, xo6.a0(null, null, 2131745409, str));
            t7Var.setContentDescription(xo6.M0(2131754834, null));
        }
        byte b = 13;
        if (t7Var != null) {
            t7Var.setOnClickListener(new s(t7Var, blVar, b));
            t7Var.setDelegate(new eg((Object) clVar, (Object) zArr, (Object) fxdVar, (byte) 0));
        }
        yj9 yj9Var2 = new yj9(context2);
        vj9 vj9Var2 = new vj9(R.raw.notify_toggle, cn.M(24.0f), cn.M(24.0f), true, null);
        vj9Var2.F(true);
        vj9Var2.h = true;
        vj9Var2.start();
        vj9Var2.I(40);
        vj9Var2.L(40);
        yj9Var2.setScaleType(ImageView.ScaleType.CENTER);
        yj9Var2.setAnimation(vj9Var2);
        yj9Var2.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
        yj9Var2.setBackground(l8c.d0(i6, 1, -1));
        viewGroup2.addView(yj9Var2, mgf.d(40, 40.0f, 53, 0.0f, 8.0f, (t7Var != null ? 42 : 0) + 8, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        r8.addView(linearLayout, mgf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        char c2 = c;
        final ac acVar = new ac(context2, (byte) 1);
        linearLayout.addView(h68Var, mgf.l(0.5f, 0, j38.s4));
        h68Var.setMinValue(0);
        h68Var.setMaxValue(365);
        h68Var.setWrapSelectorWheel(false);
        h68Var.setFormatter(new te3((byte) 19));
        Object obj3 = obj;
        final boolean[] zArr3 = zArr;
        final long j4 = j3;
        f68 f68Var = new f68() { // from class: tg
            @Override // f68
            public final void g(h68 h68Var2, int i8) {
                el.g(ac.this, null, 0L, 0L, j4 == j ? 1 : 0, h68Var, yjVar2, zjVar);
            }
        };
        h68Var.setOnValueChangedListener(f68Var);
        yjVar2.setMinValue(0);
        yjVar2.setMaxValue(23);
        t7 t7Var3 = t7Var;
        linearLayout.addView(yjVar2, mgf.l(0.2f, 0, j38.s4));
        yjVar2.setFormatter(new te3((byte) 21));
        yjVar2.setOnValueChangedListener(f68Var);
        zjVar.setMinValue(0);
        zjVar.setMaxValue(59);
        zjVar.setValue(0);
        zjVar.setFormatter(new te3((byte) 22));
        linearLayout.addView(zjVar, mgf.l(0.3f, 0, j38.s4));
        zjVar.setOnValueChangedListener(f68Var);
        if (j2 <= 0 || j2 == 2147483646) {
            calendar = calendar2;
        } else {
            long j5 = 1000 * j2;
            calendar = calendar2;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j5 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j5);
            if (timeInMillis >= 0) {
                zjVar.setValue(calendar.get(12));
                yjVar2.setValue(calendar.get(11));
                h68Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr4 = {true};
        g(acVar, null, 0L, 0L, j4 == j ? 1 : 0, h68Var, yjVar2, zjVar);
        if (ConnectionsManager.getInstance(hwc.w0).isTestBackend()) {
            iArr = new int[10];
            iArr[0] = 0;
            iArr[1] = 60;
            iArr[c2] = 300;
            iArr[3] = 86400;
            iArr[4] = 604800;
            iArr[5] = 1209600;
            iArr[6] = 2592000;
            iArr[7] = 7862400;
            iArr[8] = 15724800;
            iArr[9] = 31536000;
            strArr = new String[10];
            strArr[0] = xo6.M0(2131748136, null);
            strArr[1] = "Every minute";
            strArr[c2] = "Every 5 minutes";
            strArr[3] = xo6.M0(2131748138, null);
            strArr[4] = xo6.M0(2131748135, null);
            strArr[5] = xo6.M0(2131748139, null);
            strArr[6] = xo6.M0(2131748137, null);
            strArr[7] = xo6.M0(2131748141, null);
            strArr[8] = xo6.M0(2131748140, null);
            strArr[9] = xo6.M0(2131748134, null);
            om7Var = null;
        } else {
            iArr = new int[8];
            iArr[0] = 0;
            iArr[1] = 86400;
            iArr[c2] = 604800;
            iArr[3] = 1209600;
            iArr[4] = 2592000;
            iArr[5] = 7862400;
            iArr[6] = 15724800;
            iArr[7] = 31536000;
            strArr = new String[8];
            om7Var = null;
            strArr[0] = xo6.M0(2131748136, null);
            strArr[1] = xo6.M0(2131748138, null);
            strArr[c2] = xo6.M0(2131748135, null);
            strArr[3] = xo6.M0(2131748139, null);
            strArr[4] = xo6.M0(2131748137, null);
            strArr[5] = xo6.M0(2131748141, null);
            strArr[6] = xo6.M0(2131748140, null);
            strArr[7] = xo6.M0(2131748134, null);
        }
        String[] strArr3 = strArr;
        if (z) {
            iArr2 = iArr;
            yjVar = yjVar2;
            t7Var2 = t7Var3;
            i2 = i7;
            yj9Var = yj9Var2;
            i3 = 0;
            strArr2 = strArr3;
            vj9Var = vj9Var2;
            om7Var2 = om7Var;
            r4 = om7Var2;
        } else {
            ?? frameLayout5 = new FrameLayout(context2);
            i2 = i7;
            int s = l8c.s(i2, l8c.q1(0.075f, i5));
            int[] iArr4 = iArr;
            int q1 = l8c.q1(0.1f, i5);
            ?? textView2 = new TextView(context2);
            strArr2 = strArr3;
            textView2.setTextSize(1, 13.0f);
            textView2.setTextColor(i5);
            textView2.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
            int M = cn.M(14.0f);
            int s2 = l8c.s(s, q1);
            textView2.setBackground(l8c.h0(M, M, M, M, s, s2, s2));
            textView2.setGravity(17);
            yjVar = yjVar2;
            i3 = 0;
            t7Var2 = t7Var3;
            yj9Var = yj9Var2;
            vj9Var = vj9Var2;
            om7Var2 = new om7(iArr4, iArr3, strArr2, textView2, (byte) 6);
            iArr2 = iArr4;
            om7Var2.run();
            frameLayout5.addView(textView2, mgf.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            r8.addView(frameLayout5, mgf.o(-1, -2));
            om7Var = textView2;
            r4 = frameLayout5;
        }
        acVar.setPadding(cn.M(34.0f), i3, cn.M(34.0f), i3);
        acVar.setGravity(17);
        acVar.setTextColor(blVar.g);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(cn.o());
        int i8 = blVar.h;
        float[] fArr = new float[1];
        fArr[i3] = 24.0f;
        acVar.setBackground(d8c.e(i8, fArr));
        r8.addView(acVar, mgf.t(-1, 48, 83, 16, 15, 16, 16));
        final Calendar calendar3 = calendar;
        int i9 = i2;
        acVar.setOnClickListener(new View.OnClickListener() { // from class: oh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr4[0] = false;
                int i10 = j4 == j ? 1 : 0;
                h68 h68Var2 = h68Var;
                yj yjVar3 = yjVar;
                zj zjVar2 = zjVar;
                boolean g = el.g(null, null, 0L, 0L, i10, h68Var2, yjVar3, zjVar2);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, h68Var2.getValue());
                calendar4.set(11, yjVar3.getValue());
                calendar4.set(12, zjVar2.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                clVar.B((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], zArr3[0]);
                ((i01) fxdVar.b).z0.run();
            }
        });
        i01 i01Var2 = (i01) obj3;
        i01Var2.Q = viewGroup;
        i01Var2.show();
        i01Var2.setOnDismissListener(new rh(runnable, zArr4));
        i01Var2.o0(i9);
        i01Var2.F(i9);
        if (om7Var != null) {
            i4 = 1;
            i01Var = i01Var2;
            om7Var.setOnClickListener(new ti(frameLayout, h8cVar, i01Var2, (FrameLayout) r4, iArr2, strArr2, iArr3, om7Var2));
        } else {
            i4 = 1;
            i01Var = i01Var2;
        }
        final ws5[] ws5VarArr = new ws5[i4];
        final t7 t7Var4 = t7Var2;
        final vj9 vj9Var3 = vj9Var;
        yj9Var.setOnClickListener(new View.OnClickListener() { // from class: tf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String M0;
                boolean[] zArr5 = zArr3;
                byte b2 = 0;
                boolean z3 = zArr5[0];
                zArr5[0] = !z3;
                vj9 vj9Var4 = vj9Var3;
                int i10 = vj9Var4.e0;
                if (z3) {
                    if (i10 < 40) {
                        vj9Var4.I(40);
                    }
                    vj9Var4.L(80);
                    vj9Var4.start();
                } else {
                    if (i10 >= 40) {
                        vj9Var4.I(0);
                    }
                    vj9Var4.L(40);
                    vj9Var4.start();
                }
                ws5[] ws5VarArr2 = ws5VarArr;
                ws5 ws5Var = ws5VarArr2[0];
                if (ws5Var != null) {
                    ws5Var.f(true);
                    ws5VarArr2[0] = null;
                }
                pq7 v1 = pq7.v1(hwc.w0);
                long j6 = j;
                TLRPC.User a22 = v1.a2(Long.valueOf(j6));
                TLRPC.Chat N0 = pq7.v1(hwc.w0).N0(Long.valueOf(-j6));
                ws5 ws5Var2 = new ws5(context, 3);
                ws5VarArr2[0] = ws5Var2;
                ws5Var2.t();
                ws5Var2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                ws5Var2.s(20.0f);
                ws5Var2.u(cn.M(12.0f), cn.M(4.0f), l8c.q1(0.25f, -16777216));
                if (hh2.V(N0)) {
                    M0 = xo6.M0(zArr5[0] ? 2131745413 : 2131745417, null);
                } else if (N0 != null || a22 == null) {
                    M0 = xo6.M0(zArr5[0] ? 2131745411 : 2131745415, null);
                } else if (j6 == j4) {
                    M0 = xo6.M0(zArr5[0] ? 2131745410 : 2131745414, null);
                } else {
                    M0 = xo6.a0(null, null, zArr5[0] ? 2131745412 : 2131745416, uwc.l(a22));
                }
                ws5Var2.v(M0);
                ws5Var2.d = 5000L;
                ws5Var2.p(1.0f, -((t7Var4 != null ? 42 : -8) + 20));
                ws5Var2.u0 = new pi(ws5Var2, b2);
                i01 i01Var3 = i01Var;
                i01Var3.b.setClipToPadding(false);
                i01Var3.b.setClipChildren(false);
                i01Var3.b.addView(ws5Var2, mgf.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                ws5Var2.y();
            }
        });
        return fxdVar;
    }

    public static fxd I(Context context, long j, cl clVar, h8c h8cVar) {
        return H(context, j, -1L, 0, false, clVar, null, new bl(h8cVar), h8cVar);
    }

    public static void J(Context context, long j, cl clVar) {
        H(context, j, -1L, 0, false, clVar, null, new bl(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, h8c h8cVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        if (str == null) {
            str = xo6.M0(R.string.AppName, null);
        }
        ef efVar = alertDialog$Builder.a;
        efVar.V = str;
        efVar.X = str2;
        if (str3 == null) {
            alertDialog$Builder.j(xo6.M0(2131747393, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        alertDialog$Builder.j(str3, new qf(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static ef M(Context context, h8c h8cVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        ef efVar = alertDialog$Builder.a;
        efVar.V = str;
        efVar.X = charSequence;
        alertDialog$Builder.j(str2, new qf(runnable, (byte) 4));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        return efVar;
    }

    public static o8 N(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, View view, float f, float f2) {
        if (view == null) {
            return null;
        }
        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        o8Var.e = true;
        o8Var.c = (short) 220;
        o8Var.setOutsideTouchable(true);
        o8Var.setClippingEnabled(true);
        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
        o8Var.setFocusable(true);
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
        o8Var.setInputMethodMode(2);
        o8Var.getContentView().setFocusableInTouchMode(true);
        float f3 = 0.0f;
        View view2 = view;
        float f4 = 0.0f;
        while (view2 != view.getRootView()) {
            f3 += view2.getX();
            f4 += view2.getY();
            view2 = (View) view2.getParent();
            if (view2 == null) {
                break;
            }
        }
        o8Var.showAtLocation(view.getRootView(), 0, (int) ((f3 + f) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth() / 2.0f)), (int) ((f4 + f2) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() / 2.0f)));
        o8Var.b();
        return o8Var;
    }

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, h8c h8cVar, ct7 ct7Var) {
        Activity X = cn.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        ef[] efVarArr = new ef[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        ef efVar = alertDialog$Builder.a;
        efVar.V = str;
        efVar.X = str2;
        dl dlVar = new dl(context);
        dlVar.setTextSize(1, 16.0f);
        int i2 = l8c.d5;
        n9c.X(dlVar, i2, h8cVar);
        n9c.D(dlVar, l8c.Gi, h8cVar);
        dlVar.setHint(str3);
        dlVar.setFocusable(true);
        dlVar.setInputType(147457);
        dlVar.setImeOptions(6);
        dlVar.setMaxLines(10);
        dlVar.setPadding(cn.M(16.0f), cn.M(11.0f), cn.M(16.0f), cn.M(11.0f));
        dlVar.setCursorWidth(1.5f);
        dlVar.B(l8c.k6, h8cVar);
        if (str4 != null) {
            dlVar.setText(str4);
        }
        dlVar.setOnEditorActionListener(new wg(dlVar, i, ct7Var, efVarArr, currentFocus, (byte) 0));
        dlVar.addTextChangedListener(new bk(i, dlVar));
        ShapeDrawable Z = l8c.Z(cn.M(22.0f), l8c.q1(0.06f, l8c.u0(i2, h8cVar)));
        j9c K = n9c.K(0.06f, i2);
        dlVar.setBackground(Z);
        n9c.j(dlVar, Z, K, null, h8cVar);
        LinearLayout j = dg9.j(context, 1);
        j.addView(dlVar, mgf.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        efVar.a = Math.min(cn.M(320.0f), (cn.q.x * 85) / 100);
        byte b = 0;
        alertDialog$Builder.j(str5, new xg(dlVar, i, ct7Var, b));
        alertDialog$Builder.g(xo6.M0(2131752532, null), new te3((byte) 20));
        efVarArr[0] = efVar;
        if (eVar != null) {
            cn.Y2(X, eVar.getClassGuid());
        }
        ef efVar2 = efVarArr[0];
        efVar2.n0 = false;
        efVar2.setOnDismissListener(new yg(dlVar, eVar, X, b));
        efVarArr[0].setOnShowListener(new zg(dlVar, b));
        efVarArr[0].show();
        dlVar.setSelection(dlVar.getText().length());
    }

    public static void P(Context context, e eVar, h8c h8cVar, ct7 ct7Var) {
        O(context, eVar, xo6.M0(2131744249, null), xo6.M0(2131744256, null), xo6.M0(2131744230, null), null, 12, xo6.M0(2131751676, null), h8cVar, ct7Var);
    }

    public static fxd Q(Context context, long j, final cl clVar, h8c h8cVar, int i) {
        int i2;
        int i3;
        int v0 = l8c.v0(null, l8c.d5, false);
        int v02 = l8c.v0(null, l8c.b5, false);
        l8c.v0(null, l8c.sj, false);
        l8c.v0(null, l8c.wj, false);
        l8c.v0(null, l8c.y8, false);
        l8c.v0(null, l8c.A8, false);
        int i4 = l8c.c6;
        l8c.v0(null, i4, false);
        int v03 = l8c.v0(null, l8c.Bi, false);
        int v04 = l8c.v0(null, l8c.xi, false);
        l8c.v0(null, l8c.zi, false);
        if (context == null) {
            return null;
        }
        final fxd fxdVar = new fxd(context, h8cVar);
        Object obj = fxdVar.b;
        ((i01) obj).x0 = false;
        final h68 h68Var = new h68(context, h8cVar);
        h68Var.setTextColor(v0);
        h68Var.setTextOffset(cn.M(10.0f));
        h68Var.setItemCount(5);
        final wk wkVar = new wk(context, h8cVar);
        wkVar.setWrapSelectorWheel(true);
        wkVar.setAllItemsCount(24);
        wkVar.setItemCount(5);
        wkVar.setTextColor(v0);
        wkVar.setTextOffset(-cn.M(10.0f));
        final xk xkVar = new xk(context, h8cVar);
        xkVar.setWrapSelectorWheel(true);
        xkVar.setAllItemsCount(60);
        xkVar.setItemCount(5);
        xkVar.setTextColor(v0);
        xkVar.setTextOffset(-cn.M(34.0f));
        vj vjVar = new vj(context, h68Var, wkVar, xkVar, (byte) 7);
        vjVar.setOrientation(1);
        LinearLayout j2 = dg9.j(context, 1);
        vjVar.addView(j2, mgf.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        textView.setText(xo6.M0(i == 1 ? 2131743820 : 2131746656, null));
        textView.setTextColor(v0);
        ax2.t(textView, 1, 20.0f);
        j2.addView(textView, mgf.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new s8((byte) 2));
        TextView textView2 = new TextView(context);
        n9c.X(textView2, l8c.t6, h8cVar);
        ax2.q(14.0f, 1, 2131746655, textView2, null);
        j2.addView(textView2, mgf.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new s8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        vjVar.addView(linearLayout, mgf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        nx2 nx2Var = pq7.v1(hwc.w0).r4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = nx2Var.g(timeUnit) << 1;
        final long g2 = pq7.v1(hwc.w0).r4.j.g(timeUnit) - 86400;
        final ac acVar = new ac(context, (byte) 8);
        linearLayout.addView(h68Var, mgf.l(0.5f, 0, j38.s4));
        h68Var.setMinValue(0);
        h68Var.setMaxValue(365);
        h68Var.setWrapSelectorWheel(false);
        h68Var.setFormatter(new vf(i5, (byte) 1));
        final int i6 = i == 1 ? 5 : 3;
        f68 f68Var = new f68() { // from class: ph
            @Override // f68
            public final void g(h68 h68Var2, int i7) {
                el.g(ac.this, null, g, g2, i6, h68Var, wkVar, xkVar);
            }
        };
        h68Var.setOnValueChangedListener(f68Var);
        wkVar.setMinValue(0);
        wkVar.setMaxValue(23);
        linearLayout.addView(wkVar, mgf.l(0.2f, 0, j38.s4));
        wkVar.setFormatter(new te3((byte) 24));
        wkVar.setOnValueChangedListener(f68Var);
        xkVar.setMinValue(0);
        xkVar.setMaxValue(59);
        xkVar.setValue(0);
        xkVar.setFormatter(new te3((byte) 25));
        linearLayout.addView(xkVar, mgf.l(0.3f, 0, j38.s4));
        xkVar.setOnValueChangedListener(f68Var);
        if (j <= 0 || j == 2147483646) {
            i2 = v02;
            i3 = i4;
        } else {
            long j3 = 1000 * j;
            i2 = v02;
            i3 = i4;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j3 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j3);
            if (timeInMillis >= 0) {
                xkVar.setValue(calendar.get(12));
                wkVar.setValue(calendar.get(11));
                h68Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr = {true};
        g(acVar, null, g, g2, i6, h68Var, wkVar, xkVar);
        acVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(cn.o());
        acVar.setBackground(d8c.e(v04, 8.0f));
        vjVar.addView(acVar, mgf.t(-1, 48, 83, 16, 15, 16, 4));
        final int i7 = i6;
        acVar.setOnClickListener(new View.OnClickListener() { // from class: qh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr[0] = false;
                long j4 = g;
                long j5 = g2;
                byte b = i7;
                h68 h68Var2 = h68Var;
                wk wkVar2 = wkVar;
                xk xkVar2 = xkVar;
                boolean g3 = el.g(null, null, j4, j5, b, h68Var2, wkVar2, xkVar2);
                long epochMilli = LocalDate.now().plusDays(h68Var2.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, wkVar2.getValue());
                calendar2.set(12, xkVar2.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                clVar.B((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((i01) fxdVar.b).z0.run();
            }
        });
        anf.b(acVar, 0.02f, 1.2f);
        ac acVar2 = new ac(context, (byte) 9);
        acVar2.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        acVar2.setGravity(17);
        acVar2.setText(xo6.M0(i == 1 ? 2131748102 : 2131746653, null));
        acVar2.setTextColor(v04);
        acVar2.setTextSize(1, 14.0f);
        int M = cn.M(8.0f);
        int i8 = l8c.X5;
        int v05 = l8c.v0(null, i8, false);
        int v06 = l8c.v0(null, i3, false);
        l4a h0 = l8c.h0(M, M, M, M, v05, v06, v06);
        j9c M2 = n9c.M(i8);
        j9c M3 = n9c.M(i3);
        acVar2.setBackground(h0);
        n9c.j(acVar2, h0, M2, M3, null);
        vjVar.addView(acVar2, mgf.t(-1, 48, 83, 16, 0, 16, 16));
        acVar2.setOnClickListener(new b0(zArr, clVar, fxdVar, (byte) 3));
        anf.b(acVar2, 0.02f, 1.2f);
        i01 i01Var = (i01) obj;
        i01Var.Q = vjVar;
        i01Var.show();
        i01Var.setOnDismissListener(new h5(zArr));
        i01Var.o0(i2);
        i01Var.F(i2);
        return fxdVar;
    }

    public static ef R(e eVar, h8c h8cVar) {
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        vj6 vj6Var = new vj6(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(xo6.M0(2131753938, null).replace("\n", "<br>")));
        byte b = 0;
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new qk(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        vj6Var.setText(spannableString);
        vj6Var.setTextSize(1, 16.0f);
        n9c.G(vj6Var, l8c.e5, h8cVar);
        n9c.C(vj6Var, l8c.f5, h8cVar);
        vj6Var.setPadding(cn.M(23.0f), 0, cn.M(23.0f), 0);
        vj6Var.setMovementMethod(new ym(b));
        n9c.X(vj6Var, l8c.d5, h8cVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, eVar.getParentActivity());
        alertDialog$Builder.n(vj6Var);
        String M0 = xo6.M0(2131753939, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        alertDialog$Builder.j(xo6.M0(2131753937, null), new i6(eVar, (byte) 2));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        return efVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, h8c h8cVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        alertDialog$Builder.a.V = xo6.M0(2131748223, null);
        h68 h68Var = new h68(context, null);
        h68Var.setMinValue(0);
        h68Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            h68Var.setValue(i);
        } else if (i == 30) {
            h68Var.setValue(16);
        } else if (i == 60) {
            h68Var.setValue(17);
        } else if (i == 3600) {
            h68Var.setValue(18);
        } else if (i == 86400) {
            h68Var.setValue(19);
        } else if (i == 604800) {
            h68Var.setValue(20);
        } else if (i == 0) {
            h68Var.setValue(0);
        }
        byte b = 9;
        h68Var.setFormatter(new wh(b));
        alertDialog$Builder.n(h68Var);
        alertDialog$Builder.g(xo6.M0(2131751277, null), new n(encryptedChat, h68Var, b));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, k8c k8cVar, j8c j8cVar) {
        int i2;
        byte b;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        dl dlVar = new dl(parentActivity);
        String str2 = null;
        dlVar.setBackground(null);
        n9c.F(dlVar, l8c.o5, l8c.p5, l8c.k7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.V = xo6.M0(2131747889, null);
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        byte b2 = 8;
        alertDialog$Builder.j(xo6.M0(2131751676, null), new vga(b2));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(cn.W2(xo6.M0(2131751037, null)));
        } else {
            textView.setText(xo6.M0(2131751038, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(cn.M(23.0f), cn.M(12.0f), cn.M(23.0f), cn.M(6.0f));
        int i3 = l8c.d5;
        n9c.X(textView, i3, null);
        linearLayout.addView(textView, mgf.o(-1, -2));
        dlVar.setTextSize(1, 16.0f);
        n9c.X(dlVar, i3, null);
        dlVar.setMaxLines(1);
        dlVar.setLines(1);
        dlVar.setInputType(16385);
        dlVar.setGravity(51);
        dlVar.setSingleLine(true);
        dlVar.setImeOptions(6);
        dlVar.B(l8c.A6, null);
        dlVar.setCursorSize(cn.M(20.0f));
        dlVar.setCursorWidth(1.5f);
        dlVar.setPadding(0, cn.M(4.0f), 0, 0);
        linearLayout.addView(dlVar, mgf.t(-1, 36, 51, 24, 6, 24, 0));
        dlVar.setOnEditorActionListener(new hj((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        y50.s(9306112, hashMap, "Berry", 14598550, "Brandy");
        y50.s(8391495, hashMap, "Cherry", 16744272, "Coral");
        y50.s(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        y50.s(14725375, hashMap, "Mauve", 16761035, "Pink");
        y50.s(16711680, hashMap, "Red", 16711807, "Rose");
        y50.s(8406555, hashMap, "Russet", 16720896, "Scarlet");
        y50.s(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        y50.s(16760576, hashMap, "Amber", 15438707, "Apricot");
        y50.s(16508850, hashMap, "Banana", 10601738, "Citrus");
        y50.s(11560192, hashMap, "Ginger", 16766720, "Gold");
        y50.s(16640272, hashMap, "Lemon", 16753920, "Orange");
        y50.s(16770484, hashMap, "Peach", 16739155, "Persimmon");
        y50.s(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        y50.s(16763004, hashMap, "Topaz", 16776960, "Yellow");
        y50.s(3688720, hashMap, "Clover", 8628829, "Cucumber");
        y50.s(5294200, hashMap, "Emerald", 11907932, "Olive");
        y50.s(65280, hashMap, "Green", 43115, "Jade");
        y50.s(2730887, hashMap, "Jungle", 12582656, "Lime");
        y50.s(776785, hashMap, "Malachite", 10026904, "Mint");
        y50.s(11394989, hashMap, "Moss", 3234721, "Azure");
        y50.s(j38.d4, hashMap, "Blue", 18347, "Cobalt");
        y50.s(5204422, hashMap, "Indigo", 96647, "Lagoon");
        y50.s(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        y50.s(128, hashMap, "Navy", 3101086, "Sapphire");
        y50.s(7788522, hashMap, "Sky", 32896, "Teal");
        y50.s(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        y50.s(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        y50.s(13148872, hashMap, "Lilac", 11894492, "Lavender");
        y50.s(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        y50.s(6684825, hashMap, "Purple", 14204888, "Thistle");
        y50.s(14315734, hashMap, "Orchid", 2361920, "Violet");
        y50.s(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        y50.s(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        y50.s(7365973, hashMap, "Coffee", 7956873, "Rum");
        y50.s(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        y50.s(12759680, hashMap, "Sand", 8924439, "Sienna");
        y50.s(7864585, hashMap, "Maple", 15787660, "Khaki");
        y50.s(12088115, hashMap, "Copper", 12144200, "Chestnut");
        y50.s(15653316, hashMap, "Almond", 16776656, "Cream");
        y50.s(12186367, hashMap, "Diamond", 11109127, "Honey");
        y50.s(16777200, hashMap, "Ivory", 15392968, "Pearl");
        y50.s(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        y50.s(16777215, hashMap, "White", 8421504, "Gray");
        y50.s(0, hashMap, "Black", 15266260, "Chrome");
        y50.s(3556687, hashMap, "Charcoal", 789277, "Ebony");
        y50.s(12632256, hashMap, "Silver", 16119285, "Smoke");
        y50.s(2499381, hashMap, "Steel", 5220413, "Apple");
        y50.s(8434628, hashMap, "Glacier", 16693933, "Melon");
        y50.s(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        j8c i4 = j8cVar == null ? l8c.B0().i(false) : j8cVar;
        if (i4 == null || (i2 = i4.c) == 0) {
            i2 = cn.q(l8c.q0())[0];
        }
        int red = Color.red(i2);
        int green = Color.green(i2);
        int blue = Color.blue(i2);
        Iterator it = hashMap.entrySet().iterator();
        int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        while (true) {
            b = 2;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Integer num = (Integer) entry.getKey();
            int red2 = Color.red(num.intValue());
            int i6 = (red + red2) / 2;
            int i7 = red - red2;
            int green2 = green - Color.green(num.intValue());
            int blue2 = blue - Color.blue(num.intValue());
            byte b3 = b2;
            int i8 = ((green2 << 2) * green2) + ((((i6 + 512) * i7) * i7) >> 8) + ((((767 - i6) * blue2) * blue2) >> 8);
            if (i8 < i5) {
                str2 = (String) entry.getValue();
                i5 = i8;
            }
            b2 = b3;
        }
        SecureRandom secureRandom = Utilities.b;
        if (secureRandom.nextInt() % 2 == 0) {
            str = yz6.o((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        dlVar.setText(str);
        dlVar.setSelection(dlVar.length());
        zg zgVar = new zg(dlVar, b);
        ef efVar = alertDialog$Builder.a;
        efVar.setOnShowListener(zgVar);
        eVar.showDialog(efVar);
        dlVar.requestFocus();
        efVar.d(-1).setOnClickListener(new ij(eVar, dlVar, j8cVar, k8cVar, efVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, kyc kycVar) {
        if (activity == null) {
            return;
        }
        final byte b = 0;
        int v0 = l8c.v0(null, l8c.d5, false);
        int v02 = l8c.v0(null, l8c.b5, false);
        l8c.v0(null, l8c.sj, false);
        l8c.v0(null, l8c.wj, false);
        l8c.v0(null, l8c.y8, false);
        l8c.v0(null, l8c.A8, false);
        l8c.v0(null, l8c.c6, false);
        l8c.v0(null, l8c.Bi, false);
        l8c.v0(null, l8c.xi, false);
        l8c.v0(null, l8c.zi, false);
        final byte b2 = 1;
        i01 j = j19.j(activity, false, 1, null);
        j.x0 = false;
        uj ujVar = new uj(activity, null);
        vj vjVar = new vj(activity, ujVar);
        vjVar.setOrientation(0);
        vjVar.setWeightSum(1.0f);
        ujVar.setAllItemsCount(24);
        ujVar.setItemCount(5);
        ujVar.setTextColor(v0);
        ujVar.setGravity(5);
        ujVar.setTextOffset(-cn.M(12.0f));
        wj wjVar = new wj(activity, null);
        wjVar.setWrapSelectorWheel(true);
        wjVar.setAllItemsCount(60);
        wjVar.setItemCount(5);
        wjVar.setTextColor(v0);
        wjVar.setGravity(3);
        wjVar.setTextOffset(cn.M(12.0f));
        final ei eiVar = new ei(i2, i3, ujVar, wjVar, i, vjVar);
        vjVar.addView(ujVar, mgf.l(0.5f, 0, j38.s4));
        ujVar.setFormatter(new wh((byte) 10));
        ujVar.setOnValueChangedListener(new f68() { // from class: fi
            @Override // f68
            public final void g(h68 h68Var, int i4) {
                byte b3 = b;
                ei eiVar2 = eiVar;
                switch (b3) {
                    case 0:
                        eiVar2.a(Boolean.TRUE);
                        break;
                    default:
                        eiVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        vjVar.addView(wjVar, mgf.l(0.5f, 0, j38.s4));
        wjVar.setFormatter(new wh((byte) 11));
        wjVar.setOnValueChangedListener(new f68() { // from class: fi
            @Override // f68
            public final void g(h68 h68Var, int i4) {
                byte b3 = b2;
                ei eiVar2 = eiVar;
                switch (b3) {
                    case 0:
                        eiVar2.a(Boolean.TRUE);
                        break;
                    default:
                        eiVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        eiVar.a(Boolean.FALSE);
        xj xjVar = new xj(activity, ujVar, wjVar);
        xjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(v0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        frameLayout.addView(textView, mgf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 8));
        xjVar.addView(frameLayout, mgf.t(-1, -2, 51, 22, 0, 0, 4));
        xjVar.addView(vjVar, mgf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        f81 f81Var = new f81(null, activity, true);
        f81Var.setRoundRadius(24);
        f81Var.i(xo6.M0(2131745225, null), false, true);
        f81Var.setOnClickListener(new g5(r1, b2));
        xjVar.addView(f81Var, mgf.t(-1, 48, 0, 16, 12, 16, 12));
        j.Q = xjVar;
        j.show();
        j.setOnDismissListener(new yg(kycVar, ujVar, wjVar, b2));
        j.o0(v02);
        j.F(v02);
        i01[] i01VarArr = {j};
    }

    public static ef V(Activity activity, final long j, final long j2, String str, final Runnable runnable, h8c h8cVar) {
        String[] strArr;
        final String str2 = str;
        SharedPreferences sharedPreferences = pq7.v1(hwc.w0).c4;
        boolean z = true;
        final int[] iArr = new int[1];
        if (j != 0) {
            int i = sharedPreferences.getInt(str2, 0);
            iArr[0] = i;
            if (i == 3) {
                iArr[0] = 2;
            } else if (i == 2) {
                iArr[0] = 3;
            }
            strArr = new String[]{xo6.M0(2131743059, null), xo6.M0(2131744919, null), xo6.M0(2131748359, null), xo6.M0(2131743058, null)};
        } else {
            int i2 = sharedPreferences.getInt(str2, 0);
            iArr[0] = i2;
            if (i2 == 0) {
                iArr[0] = 1;
            } else if (i2 == 1) {
                iArr[0] = 2;
            } else if (i2 == 2) {
                iArr[0] = 0;
            }
            strArr = new String[]{xo6.M0(2131743058, null), xo6.M0(2131743059, null), xo6.M0(2131744919, null), xo6.M0(2131748359, null), xo6.M0(2131747383, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout m = rl4.m(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            dk9 dk9Var = new dk9(activity, h8cVar);
            dk9Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
            dk9Var.setTag(Integer.valueOf(i3));
            a(dk9Var, l8c.a7, l8c.y5, h8cVar);
            dk9Var.b(strArr2[i3], iArr[0] == i3 ? z : false);
            m.addView(dk9Var);
            dk9Var.setOnClickListener(new View.OnClickListener() { // from class: kh
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = pq7.v1(hwc.w0).c4.edit();
                    long j3 = j;
                    String str3 = str2;
                    if (j3 != 0) {
                        int i4 = iArr2[0];
                        if (i4 == 0) {
                            edit.putInt(str3, 0);
                        } else if (i4 == 1) {
                            edit.putInt(str3, 1);
                        } else if (i4 == 2) {
                            edit.putInt(str3, 3);
                        } else if (i4 == 3) {
                            edit.putInt(str3, 2);
                        }
                        h58.n(hwc.w0).f(j3, j2);
                    } else {
                        int i5 = iArr2[0];
                        if (i5 == 0) {
                            edit.putInt(str3, 2);
                        } else if (i5 == 1) {
                            edit.putInt(str3, 0);
                        } else if (i5 == 2) {
                            edit.putInt(str3, 1);
                        } else if (i5 == 3) {
                            edit.putInt(str3, 3);
                        } else if (i5 == 4) {
                            edit.putInt(str3, 4);
                        }
                        if (str3.equals("vibrate_channel")) {
                            h58.n(hwc.w0).g(2);
                        } else if (str3.equals("vibrate_group")) {
                            h58.n(hwc.w0).g(0);
                        } else {
                            boolean equals = str3.equals("vibrate_react");
                            int i6 = hwc.w0;
                            if (equals) {
                                h58.n(i6).g(4);
                            } else {
                                h58.n(i6).g(1);
                            }
                        }
                    }
                    edit.commit();
                    alertDialog$Builder.a.M0.run();
                    runnable.run();
                }
            });
            i3++;
            str2 = str;
            z = true;
        }
        String M0 = xo6.M0(2131743060, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(xo6.M0(2131752532, null), null);
        return efVar;
    }

    public static ef W(Context context, h8c h8cVar, String[] strArr, int i, String str, String str2, oy2 oy2Var) {
        h8c h8cVar2;
        boolean z;
        byte b = 1;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    h8cVar2 = h8cVar;
                    z = true;
                    break;
                }
            }
        }
        h8cVar2 = h8cVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar2, context);
        int i2 = l8c.F5;
        alertDialog$Builder.l(i, 72, l8c.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder W2 = cn.W2(str);
        ef efVar = alertDialog$Builder.a;
        efVar.X = W2;
        alertDialog$Builder.j(xo6.M0(z ? 2131746862 : 2131752852, null), new vh(z, (Object) context, (Object) atomicBoolean, (Object) oy2Var, (byte) 0));
        alertDialog$Builder.g(xo6.M0(2131752847, null), new n(atomicBoolean, oy2Var, (byte) 6));
        efVar.setOnDismissListener(new ch(atomicBoolean, oy2Var, b));
        return efVar;
    }

    public static void X(int i, long j, int i2, kyc kycVar) {
        Y(i, j, i2, kycVar, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean Y(final int i, final long j, int i2, kyc kycVar, long j2) {
        h8c cb3Var;
        h8c h8cVar;
        TLRPC.Chat chat;
        char c;
        Activity activity;
        long P1 = pq7.v1(i).P1(j);
        if (P1 <= 0 && j > 0) {
            P1 = km3.j(pq7.v1(i).S2(j));
        }
        long j3 = i2 * P1;
        ygb.v(i, false).P.put(Long.valueOf(j), Integer.valueOf(i2));
        if (j3 <= 0 || j2 == j3) {
            kycVar.a(Long.valueOf(j3));
            return false;
        }
        final long j4 = P1;
        final yf yfVar = new yf(i, j3, j, kycVar, j4, (byte) 1);
        if (j4 <= pq7.v1(i).d4.getLong(j19.n(j, "ask_paid_message_", "_price"), 0L)) {
            yfVar.run();
            return true;
        }
        Activity v0 = cn.v0();
        e T = LaunchActivity.T();
        if (!PhotoViewer.r0().W0()) {
            if (T == null) {
                h8cVar = null;
                String r = km3.r(i, j);
                if (hh2.o0(i, j)) {
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = (int) j4;
                Object[] objArr = new Object[1];
                objArr[c] = r;
                spannableStringBuilder.append((CharSequence) cn.W2(xo6.K("MessageLockedStarsConfirmMessage1", i3, ',', objArr)));
                spannableStringBuilder.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, xo6.M0(2131748190, null), spannableStringBuilder, xo6.M0(2131748203, null), xo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new kyc() { // from class: ig
                    @Override // kyc
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = pq7.v1(i4).d4.edit();
                            long j5 = j;
                            edit.putLong(j19.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            ygb.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        cn.g3(yfVar);
                    }
                }, h8cVar, true);
                return true;
            }
            if (!T.hasShownSheet()) {
                cb3Var = T.getResourceProvider();
                h8cVar = cb3Var;
                String r2 = km3.r(i, j);
                if (hh2.o0(i, j)) {
                    r2 = px4.h(i, j);
                } else if (T instanceof yx1) {
                    yx1 yx1Var = (yx1) T;
                    if (yx1Var.z4 && yx1Var.a() == j && (chat = yx1Var.y4) != null) {
                        c = 0;
                        activity = v0;
                        r2 = km3.r(i, -chat.id);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        int i32 = (int) j4;
                        Object[] objArr2 = new Object[1];
                        objArr2[c] = r2;
                        spannableStringBuilder2.append((CharSequence) cn.W2(xo6.K("MessageLockedStarsConfirmMessage1", i32, ',', objArr2)));
                        spannableStringBuilder2.append((CharSequence) " ");
                        if (i2 != 1) {
                            spannableStringBuilder2.append((CharSequence) cn.W2(xo6.H(',', "MessageLockedStarsConfirmMessage2One", i32)));
                        } else {
                            spannableStringBuilder2.append((CharSequence) cn.W2(xo6.H(',', "MessageLockedStarsConfirmMessage2Many1", (int) j3)));
                            spannableStringBuilder2.append((CharSequence) " ");
                            spannableStringBuilder2.append((CharSequence) cn.W2(xo6.H(',', "MessageLockedStarsConfirmMessage2Many2", i2)));
                        }
                        f0(activity, xo6.M0(2131748190, null), spannableStringBuilder2, xo6.M0(2131748203, null), xo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new kyc() { // from class: ig
                            @Override // kyc
                            public final void a(Object obj) {
                                if (((Boolean) obj).booleanValue()) {
                                    int i4 = i;
                                    SharedPreferences.Editor edit = pq7.v1(i4).d4.edit();
                                    long j5 = j;
                                    edit.putLong(j19.n(j5, "ask_paid_message_", "_price"), j4).apply();
                                    ygb.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                                }
                                cn.g3(yfVar);
                            }
                        }, h8cVar, true);
                        return true;
                    }
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
                int i322 = (int) j4;
                Object[] objArr22 = new Object[1];
                objArr22[c] = r2;
                spannableStringBuilder22.append((CharSequence) cn.W2(xo6.K("MessageLockedStarsConfirmMessage1", i322, ',', objArr22)));
                spannableStringBuilder22.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, xo6.M0(2131748190, null), spannableStringBuilder22, xo6.M0(2131748203, null), xo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new kyc() { // from class: ig
                    @Override // kyc
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = pq7.v1(i4).d4.edit();
                            long j5 = j;
                            edit.putLong(j19.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            ygb.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        cn.g3(yfVar);
                    }
                }, h8cVar, true);
                return true;
            }
        }
        cb3Var = new cb3();
        h8cVar = cb3Var;
        String r22 = km3.r(i, j);
        if (hh2.o0(i, j)) {
        }
        c = 0;
        activity = v0;
        SpannableStringBuilder spannableStringBuilder222 = new SpannableStringBuilder();
        int i3222 = (int) j4;
        Object[] objArr222 = new Object[1];
        objArr222[c] = r22;
        spannableStringBuilder222.append((CharSequence) cn.W2(xo6.K("MessageLockedStarsConfirmMessage1", i3222, ',', objArr222)));
        spannableStringBuilder222.append((CharSequence) " ");
        if (i2 != 1) {
        }
        f0(activity, xo6.M0(2131748190, null), spannableStringBuilder222, xo6.M0(2131748203, null), xo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new kyc() { // from class: ig
            @Override // kyc
            public final void a(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    int i4 = i;
                    SharedPreferences.Editor edit = pq7.v1(i4).d4.edit();
                    long j5 = j;
                    edit.putLong(j19.n(j5, "ask_paid_message_", "_price"), j4).apply();
                    ygb.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                }
                cn.g3(yfVar);
            }
        }, h8cVar, true);
        return true;
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, kyc kycVar) {
        h8c cb3Var;
        h8c h8cVar;
        if (arrayList.isEmpty()) {
            kycVar.a(new HashMap());
            return false;
        }
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        long j = 0;
        int i3 = 0;
        int i4 = 0;
        long j2 = 0;
        boolean z = true;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            Long l = (Long) obj;
            int i5 = i3;
            long longValue = l.longValue();
            long P1 = pq7.v1(i).P1(longValue);
            if (P1 <= j && longValue > j) {
                P1 = km3.j(pq7.v1(i).S2(longValue));
            }
            hashMap.put(l, Long.valueOf(P1));
            j2 += P1;
            long j3 = j;
            ygb.v(i, false).P.put(l, Integer.valueOf(i2));
            if (P1 > j3) {
                i5++;
            }
            if (P1 > j3 && z && pq7.v1(i).d4.getLong(j19.n(longValue, "ask_paid_message_", "_price"), j3) < P1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i6 = i3;
        long max = j2 * Math.max(1, i2);
        if (z || max <= 0) {
            kycVar.a(hashMap);
            return false;
        }
        Activity v0 = cn.v0();
        e T = LaunchActivity.T();
        if (!PhotoViewer.r0().W0()) {
            if (T == null) {
                h8cVar = null;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) cn.W2(xo6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) cn.W2(xo6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', xo6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, xo6.M0(2131748190, null), spannableStringBuilder, xo6.M0(2131748203, null), xo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new hg(i, max, h8cVar, kycVar, v0, arrayList, hashMap), h8cVar, true);
                return true;
            }
            if (!T.hasShownSheet()) {
                cb3Var = T.getResourceProvider();
                h8cVar = cb3Var;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) cn.W2(xo6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) cn.W2(xo6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', xo6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, xo6.M0(2131748190, null), spannableStringBuilder2, xo6.M0(2131748203, null), xo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new hg(i, max, h8cVar, kycVar, v0, arrayList, hashMap), h8cVar, true);
                return true;
            }
        }
        cb3Var = new cb3();
        h8cVar = cb3Var;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
        spannableStringBuilder22.append((CharSequence) cn.W2(xo6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
        spannableStringBuilder22.append((CharSequence) " ");
        spannableStringBuilder22.append((CharSequence) cn.W2(xo6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', xo6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
        f0(v0, xo6.M0(2131748190, null), spannableStringBuilder22, xo6.M0(2131748203, null), xo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new hg(i, max, h8cVar, kycVar, v0, arrayList, hashMap), h8cVar, true);
        return true;
    }

    public static void a(dk9 dk9Var, int i, int i2, h8c h8cVar) {
        for (int i3 = 0; i3 < dk9Var.getChildCount(); i3++) {
            View childAt = dk9Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                n9c.O((RadioButton) childAt, i, i2, h8cVar);
                return;
            }
        }
        dk9Var.a(l8c.u0(i, h8cVar), l8c.u0(i2, h8cVar));
    }

    public static boolean a0(int i, long j) {
        long P1 = pq7.v1(i).P1(j);
        if (P1 <= 0 && j > 0) {
            P1 = km3.j(pq7.v1(i).S2(j));
        }
        return P1 > 0 && P1 > pq7.v1(i).d4.getLong(j19.n(j, "ask_paid_message_", "_price"), 0L);
    }

    public static void b(h68 h68Var, h68 h68Var2, h68 h68Var3) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i = 1;
        int i2 = calendar.get(1);
        int i3 = calendar.get(2);
        int i4 = calendar.get(5);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i5 = calendar.get(1);
        int i6 = calendar.get(2);
        int i7 = calendar.get(5);
        h68Var3.setMaxValue(i5);
        h68Var3.setMinValue(i2);
        int value = h68Var3.getValue();
        h68Var2.setMaxValue(value == i5 ? i6 : 11);
        h68Var2.setMinValue(value == i2 ? i3 : 0);
        int value2 = h68Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i5 && value2 == i6) {
            actualMaximum = Math.min(i7, actualMaximum);
        }
        h68Var.setMaxValue(actualMaximum);
        if (value == i2 && value2 == i3) {
            i = i4;
        }
        h68Var.setMinValue(i);
    }

    public static void b0(dl dlVar, ef efVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            cn.x1(dlVar);
            String obj = dlVar.getText().toString();
            int i = l8c.a;
            k8c k8cVar = new k8c();
            k8cVar.b = new File(a.h(), "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            k8cVar.a = obj;
            l8c.e0 = l8c.b1(l8c.I.m0);
            k8cVar.I = hwc.w0;
            l8c.w1(k8cVar, true, true, false);
            j38.e().k(j38.x4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), k8cVar);
            efVar.dismiss();
            SharedPreferences f1 = pq7.f1();
            if (f1.getBoolean("themehint", false)) {
                return;
            }
            f1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), xo6.M0(2131751633, null), 1).show();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    public static long c(f81 f81Var, h68 h68Var, h68 h68Var2, h68 h68Var3, h68 h68Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((h68Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (h68Var2.getValue() - 120) % 12);
        h68Var.setMinValue(1);
        h68Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = h68Var.getValue();
        int value3 = h68Var3.getValue();
        int value4 = h68Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (f81Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            f81Var.setText(xo6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Dialog c0(final int i, TLRPC.TL_error tL_error, e eVar, TLObject tLObject, Object... objArr) {
        String str;
        char c;
        String str2;
        final long j;
        long m;
        if (tL_error != null && tL_error.code != 406 && (str = tL_error.text) != null && !"SIM_BIND_REQUIRED".equals(str)) {
            if (!"SIM_BIND_LIMITED".equals(tL_error.text)) {
                if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                    final long l = ygb.l(tLObject);
                    if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
                        m = km3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                    } else if (tLObject instanceof TLMethod_messages_sendMultiMedia) {
                        m = km3.m(((TLMethod_messages_sendMultiMedia) tLObject).peer);
                    } else if (tLObject instanceof TLMethod_messages_sendInlineBotResult) {
                        m = km3.m(((TLMethod_messages_sendInlineBotResult) tLObject).peer);
                    } else if (tLObject instanceof TLMethod_messages_forwardMessages) {
                        m = km3.m(((TLMethod_messages_forwardMessages) tLObject).to_peer);
                    } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                        m = km3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer);
                    } else {
                        j = 0;
                        if (l > 0) {
                            ygb.v(i, false).n(new Runnable() { // from class: ni
                                @Override // java.lang.Runnable
                                public final void run() {
                                    h8c cb3Var;
                                    Activity v0 = cn.v0();
                                    e T = LaunchActivity.T();
                                    if (!PhotoViewer.r0().W0()) {
                                        if (T == null) {
                                            cb3Var = null;
                                        } else if (!T.hasShownSheet()) {
                                            cb3Var = T.getResourceProvider();
                                        }
                                        h8c h8cVar = cb3Var;
                                        int i2 = i;
                                        long j2 = j;
                                        new sib(v0, h8cVar, l, 13, km3.r(i2, j2), new wd((byte) 10), j2).show();
                                    }
                                    cb3Var = new cb3();
                                    h8c h8cVar2 = cb3Var;
                                    int i22 = i;
                                    long j22 = j;
                                    new sib(v0, h8cVar2, l, 13, km3.r(i22, j22), new wd((byte) 10), j22).show();
                                }
                            }, true, true);
                            return null;
                        }
                    }
                    j = m;
                    if (l > 0) {
                    }
                } else {
                    if (tL_error.text.equals("JOIN_GUARD_TIMEOUT")) {
                        r0(eVar, xo6.M0(2131749005, null), xo6.M0(2131749006, null), null);
                        return null;
                    }
                    boolean z = tLObject instanceof TLRPC.TL_messages_sendMessage;
                    if (z && tL_error.text.contains("PRIVACY_PREMIUM_REQUIRED")) {
                        long m2 = km3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                        if (m2 >= 0) {
                            str2 = uwc.k(pq7.v1(i).a2(Long.valueOf(m2)), true);
                        } else {
                            TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-m2));
                            str2 = N0 != null ? N0.title : "";
                        }
                        r0(eVar == null ? LaunchActivity.R() : eVar, xo6.M0(2131748175, null), xo6.a0(null, null, 2131748176, str2), null);
                        pq7.v1(i).n2(0, m2);
                        return null;
                    }
                    boolean z2 = tLObject instanceof TLMethod_messages_initHistoryImport;
                    if (z2 || (tLObject instanceof TLMethod_messages_checkHistoryImportPeer) || (tLObject instanceof TLMethod_messages_checkHistoryImport) || (tLObject instanceof TLMethod_messages_startHistoryImport)) {
                        TLRPC.InputPeer inputPeer = z2 ? ((TLMethod_messages_initHistoryImport) tLObject).peer : tLObject instanceof TLMethod_messages_startHistoryImport ? ((TLMethod_messages_startHistoryImport) tLObject).peer : null;
                        e R = eVar == null ? LaunchActivity.R() : eVar;
                        if (tL_error.text.contains("USER_IS_BLOCKED")) {
                            r0(R, xo6.M0(2131748892, null), xo6.M0(2131748891, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("USER_NOT_MUTUAL_CONTACT")) {
                            r0(R, xo6.M0(2131748892, null), xo6.M0(2131748883, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("IMPORT_PEER_TYPE_INVALID")) {
                            if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                                r0(R, xo6.M0(2131748892, null), xo6.M0(2131748897, null), null);
                                return null;
                            }
                            r0(R, xo6.M0(2131748892, null), xo6.M0(2131748898, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("CHAT_ADMIN_REQUIRED")) {
                            r0(R, xo6.M0(2131748892, null), xo6.M0(2131748894, null), null);
                            return null;
                        }
                        if (tL_error.text.startsWith("IMPORT_FORMAT")) {
                            r0(R, xo6.M0(2131748892, null), xo6.M0(2131748896, null), null);
                            return null;
                        }
                        if (tL_error.text.startsWith("PEER_ID_INVALID")) {
                            r0(R, xo6.M0(2131748892, null), xo6.M0(2131748893, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("IMPORT_LANG_NOT_FOUND")) {
                            r0(R, xo6.M0(2131748892, null), xo6.M0(2131748895, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("IMPORT_UPLOAD_FAILED")) {
                            r0(R, xo6.M0(2131748892, null), xo6.M0(2131748890, null), null);
                            return null;
                        }
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            j0(tL_error.text, R);
                            return null;
                        }
                        r0(R, xo6.M0(2131748892, null), xo6.M0(2131751028, null) + "\n" + tL_error.text, null);
                    } else {
                        if ((tLObject instanceof TLMethod_account_saveSecureValue) || (tLObject instanceof TLMethod_account_getAuthorizationForm)) {
                            e R2 = eVar == null ? LaunchActivity.R() : eVar;
                            if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                                r0(R2, null, xo6.M0(2131748818, null), null);
                                return null;
                            }
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                r0(R2, null, xo6.M0(2131750605, null), null);
                                return null;
                            }
                            if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                                u0(R2.getParentActivity(), xo6.M0(2131743266, null), true);
                                return null;
                            }
                            r0(R2, null, xo6.M0(2131751028, null) + "\n" + tL_error.text, null);
                            return null;
                        }
                        boolean z3 = tLObject instanceof TLMethod_channels_joinChannel;
                        int i2 = j38.O0;
                        if (z3 || (tLObject instanceof TLMethod_channels_editAdmin) || (tLObject instanceof TLMethod_channels_inviteToChannel) || (tLObject instanceof TLMethod_messages_addChatUser) || (tLObject instanceof TLMethod_messages_startBot) || (tLObject instanceof TLMethod_channels_editBanned) || (tLObject instanceof TLMethod_messages_editChatDefaultBannedRights) || (tLObject instanceof TLMethod_messages_editChatAdmin) || (tLObject instanceof TLMethod_messages_migrateChat) || (tLObject instanceof TLMethod_phone_inviteToGroupCall)) {
                            String str3 = tL_error.text;
                            if (eVar != null) {
                                if (!str3.equals("CHANNELS_TOO_MUCH")) {
                                    e0(tL_error, eVar, objArr.length > 0 ? ((Boolean) objArr[0]).booleanValue() : false, objArr.length > 1 ? ((Boolean) objArr[1]).booleanValue() : false, tLObject);
                                    return null;
                                }
                                if (eVar.getParentActivity() != null) {
                                    eVar.showDialog(new rh6(5, i, null, eVar.getParentActivity(), eVar));
                                    return null;
                                }
                                if (z3 || (tLObject instanceof TLMethod_channels_inviteToChannel)) {
                                    eVar.presentFragment(new aic(0));
                                    return null;
                                }
                                eVar.presentFragment(new aic(1));
                                return null;
                            }
                            if (str3.equals("PEER_FLOOD")) {
                                j38.f(i).k(i2, 1);
                                return null;
                            }
                        } else {
                            if (tLObject instanceof TLMethod_messages_createChat) {
                                e R3 = eVar == null ? LaunchActivity.R() : eVar;
                                if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                    if (R3.getParentActivity() != null) {
                                        R3.showDialog(new rh6(5, i, null, R3.getParentActivity(), R3));
                                        return null;
                                    }
                                    R3.presentFragment(new aic(2));
                                    return null;
                                }
                                e eVar2 = R3;
                                if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                    j0(tL_error.text, eVar2);
                                    return null;
                                }
                                e0(tL_error, eVar2, false, false, tLObject);
                                return null;
                            }
                            if (tLObject instanceof TLMethod_channels_createChannel) {
                                e R4 = eVar == null ? LaunchActivity.R() : eVar;
                                if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                    if (R4.getParentActivity() != null) {
                                        R4.showDialog(new rh6(5, i, null, R4.getParentActivity(), R4));
                                        return null;
                                    }
                                    R4.presentFragment(new aic(2));
                                    return null;
                                }
                                e eVar3 = R4;
                                if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                    j0(tL_error.text, eVar3);
                                    return null;
                                }
                                e0(tL_error, eVar3, false, false, tLObject);
                                return null;
                            }
                            if (tLObject instanceof TLMethod_messages_editMessage) {
                                if (!tL_error.text.equals("MESSAGE_NOT_MODIFIED")) {
                                    if (eVar != null) {
                                        r0(eVar, null, xo6.M0(2131751194, null), null);
                                        return null;
                                    }
                                    t0(xo6.M0(2131751194, null), null);
                                    return null;
                                }
                            } else {
                                if (z || (tLObject instanceof TLMethod_ephemeral_sendMessage) || (tLObject instanceof TLRPC.TL_messages_sendMedia) || (tLObject instanceof TLMethod_messages_sendInlineBotResult) || (tLObject instanceof TLMethod_messages_forwardMessages) || (tLObject instanceof TLMethod_messages_sendMultiMedia) || (tLObject instanceof TLMethod_messages_sendScheduledMessages)) {
                                    long m3 = z ? km3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendMedia ? km3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer) : tLObject instanceof TLMethod_ephemeral_sendMessage ? km3.m(((TLMethod_ephemeral_sendMessage) tLObject).peer) : tLObject instanceof TLMethod_messages_sendInlineBotResult ? km3.m(((TLMethod_messages_sendInlineBotResult) tLObject).peer) : tLObject instanceof TLMethod_messages_forwardMessages ? km3.m(((TLMethod_messages_forwardMessages) tLObject).to_peer) : tLObject instanceof TLMethod_messages_sendMultiMedia ? km3.m(((TLMethod_messages_sendMultiMedia) tLObject).peer) : tLObject instanceof TLMethod_messages_sendScheduledMessages ? km3.m(((TLMethod_messages_sendScheduledMessages) tLObject).peer) : 0L;
                                    String str4 = tL_error.text;
                                    if (str4 == null || !str4.startsWith("CHAT_SEND_") || !tL_error.text.endsWith("FORBIDDEN")) {
                                        String str5 = tL_error.text;
                                        str5.getClass();
                                        switch (str5) {
                                            case "USER_BANNED_IN_CHANNEL":
                                                j38.f(i).k(i2, 5);
                                                return null;
                                            case "PEER_FLOOD":
                                                j38.f(i).k(i2, 0);
                                                return null;
                                            case "SCHEDULE_TOO_MUCH":
                                                t0(xo6.M0(2131748165, null), eVar);
                                                return null;
                                        }
                                    }
                                    String str6 = tL_error.text;
                                    TLRPC.Chat N02 = m3 < 0 ? pq7.v1(i).N0(Long.valueOf(-m3)) : null;
                                    String str7 = tL_error.text;
                                    str7.getClass();
                                    switch (str7.hashCode()) {
                                        case -1813346101:
                                            if (str7.equals("CHAT_SEND_VOICES_FORBIDDEN")) {
                                                break;
                                            }
                                            break;
                                        case -1755013292:
                                            if (str7.equals("CHAT_SEND_PLAIN_FORBIDDEN")) {
                                                break;
                                            }
                                            break;
                                        case -1463451737:
                                            if (str7.equals("CHAT_SEND_AUDIOS_FORBIDDEN")) {
                                                break;
                                            }
                                            break;
                                        case -446466679:
                                            if (str7.equals("CHAT_SEND_POLL_FORBIDDEN")) {
                                                c = 3;
                                                break;
                                            }
                                            break;
                                        case 469767429:
                                            if (str7.equals("CHAT_SEND_DOCS_FORBIDDEN")) {
                                                c = 4;
                                                break;
                                            }
                                            break;
                                        case 788688112:
                                            if (str7.equals("CHAT_SEND_ROUNDVIDEOS_FORBIDDEN")) {
                                                break;
                                            }
                                            break;
                                        case 963091938:
                                            if (str7.equals("CHAT_SEND_VIDEOS_FORBIDDEN")) {
                                                c = 6;
                                                break;
                                            }
                                            break;
                                        case 1100757753:
                                            if (str7.equals("CHAT_SEND_GIFS_FORBIDDEN")) {
                                                c = 7;
                                                break;
                                            }
                                            break;
                                        case 1146489803:
                                            if (str7.equals("CHAT_SEND_PHOTOS_FORBIDDEN")) {
                                                break;
                                            }
                                            break;
                                        case 1701620704:
                                            if (str7.equals("CHAT_SEND_STICKERS_FORBIDDEN")) {
                                                c = '\t';
                                                break;
                                            }
                                            break;
                                    }
                                    /*  JADX ERROR: Method code generation error
                                        java.lang.NullPointerException: Switch insn not found in header
                                        	at java.base/java.util.Objects.requireNonNull(Objects.java:246)
                                        	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                                        	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:84)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:297)
                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:276)
                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:406)
                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:297)
                                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:286)
                                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:270)
                                        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:161)
                                        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
                                        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                        	at jadx.core.ProcessClass.process(ProcessClass.java:79)
                                        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
                                        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
                                        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
                                        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
                                        */
                                    /*
                                        Method dump skipped, instructions count: 2654
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: el.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):android.app.Dialog");
                                }

                                public static void d(h68 h68Var, h68 h68Var2, h68 h68Var3) {
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i = 1;
                                    int i2 = calendar.get(1);
                                    int i3 = calendar.get(2);
                                    int i4 = calendar.get(5);
                                    h68Var3.setMinValue(i2);
                                    int value = h68Var3.getValue();
                                    h68Var2.setMinValue(value == i2 ? i3 : 0);
                                    int value2 = h68Var2.getValue();
                                    if (value == i2 && value2 == i3) {
                                        i = i4;
                                    }
                                    h68Var.setMinValue(i);
                                }

                                public static void d0(Context context, h8c h8cVar, String str, TLRPC.WebPage webPage, final kyc kycVar, y92 y92Var) {
                                    Activity X = cn.X(context);
                                    final View currentFocus = X != null ? X.getCurrentFocus() : null;
                                    final ef[] efVarArr = new ef[1];
                                    byte b = 0;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
                                    String M0 = xo6.M0(2131746714, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    efVar.X = xo6.M0(2131746715, null);
                                    final ik ikVar = new ik(context);
                                    ikVar.setTextSize(1, 16.0f);
                                    int i = l8c.d5;
                                    n9c.X(ikVar, i, h8cVar);
                                    n9c.D(ikVar, l8c.Gi, h8cVar);
                                    ikVar.setHint(xo6.M0(2131746713, null));
                                    ikVar.setInputType(17);
                                    ikVar.setImeOptions(6);
                                    ikVar.setMaxLines(10);
                                    ikVar.setSingleLine(false);
                                    ikVar.setPadding(cn.M(16.0f), cn.M(13.0f), cn.M(16.0f), cn.M(13.0f));
                                    ikVar.setCursorWidth(1.5f);
                                    ikVar.B(l8c.k6, h8cVar);
                                    if (str != null) {
                                        ikVar.setText(str);
                                        ikVar.setSelection(str.length());
                                    }
                                    ikVar.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: ci
                                        @Override // android.widget.TextView.OnEditorActionListener
                                        public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                                            if (i2 != 6) {
                                                return false;
                                            }
                                            ik ikVar2 = ik.this;
                                            String trim = ikVar2.getText().toString().trim();
                                            if (!(TextUtils.isEmpty(trim) ? false : el.a.matcher(trim.trim()).matches())) {
                                                cn.D3(ikVar2);
                                                return true;
                                            }
                                            kycVar.a(trim);
                                            ef efVar2 = efVarArr[0];
                                            if (efVar2 != null) {
                                                efVar2.dismiss();
                                            }
                                            View view = currentFocus;
                                            if (view != null) {
                                                view.requestFocus();
                                            }
                                            return true;
                                        }
                                    });
                                    ShapeDrawable Z = l8c.Z(cn.M(22.0f), l8c.q1(0.06f, l8c.u0(i, h8cVar)));
                                    j9c K = n9c.K(0.06f, i);
                                    ikVar.setBackground(Z);
                                    n9c.j(ikVar, Z, K, null, h8cVar);
                                    LinearLayout j = dg9.j(context, 1);
                                    j.addView(ikVar, mgf.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                                    int i2 = bmd.f;
                                    if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                        bmd bmdVar = new bmd(context, h8cVar);
                                        bmdVar.setWebPage(webPage);
                                        j.addView(bmdVar, mgf.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                    }
                                    alertDialog$Builder.b();
                                    alertDialog$Builder.n(j);
                                    efVar.a = Math.min(cn.M(320.0f), (cn.q.x * 85) / 100);
                                    byte b2 = 8;
                                    alertDialog$Builder.j(xo6.M0(2131751277, null), new n(ikVar, kycVar, b2));
                                    alertDialog$Builder.g(xo6.M0(2131752532, null), new wh(b2));
                                    if (y92Var != null) {
                                        alertDialog$Builder.h(xo6.M0(2131751521, null), new l0(y92Var, (byte) 16));
                                    }
                                    efVarArr[0] = efVar;
                                    efVar.n0 = false;
                                    efVar.setOnDismissListener(new n1(ikVar, (byte) 2));
                                    efVarArr[0].setOnShowListener(new di(ikVar, b));
                                    efVarArr[0].show();
                                    TextView textView = (TextView) efVarArr[0].d(-3);
                                    if (textView != null) {
                                        n9c.X(textView, l8c.k7, null);
                                    }
                                }

                                public static void e(TextView textView, h68 h68Var, gk gkVar, hk hkVar) {
                                    int value = h68Var.getValue();
                                    int value2 = gkVar.getValue();
                                    int value3 = hkVar.getValue();
                                    Calendar calendar = Calendar.getInstance();
                                    long currentTimeMillis = System.currentTimeMillis();
                                    calendar.setTimeInMillis(currentTimeMillis);
                                    calendar.add(6, value);
                                    calendar.set(11, value2);
                                    calendar.set(12, value3);
                                    calendar.set(13, 0);
                                    calendar.set(14, 0);
                                    int timeInMillis = (int) ((calendar.getTimeInMillis() - currentTimeMillis) / 1000);
                                    int i = timeInMillis / 86400;
                                    int i2 = (timeInMillis % 86400) / 3600;
                                    int i3 = (timeInMillis % 3600) / 60;
                                    textView.setText(xo6.a0(null, null, 2131746735, xo6.a0(null, null, 2131746734, i > 0 ? xo6.G(i, "Days", new Object[0]) : "", i2 > 0 ? xo6.G(i2, "Hours", new Object[0]) : "", i3 > 0 ? xo6.G(i3, "Minutes", new Object[0]) : "").trim()));
                                }

                                public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
                                    AlertDialog$Builder alertDialog$Builder;
                                    ef efVar;
                                    byte b;
                                    if (tL_error == null || tL_error.code == 406 || tL_error.text == null || eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                    String M0 = xo6.M0(R.string.AppName, null);
                                    efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    String str = tL_error.text;
                                    str.getClass();
                                    b = 1;
                                    switch (str) {
                                        case "CHANNELS_ADMIN_LOCATED_TOO_MUCH":
                                            efVar.X = xo6.M0(2131748394, null);
                                            break;
                                        case "CHANNELS_ADMIN_PUBLIC_TOO_MUCH":
                                            efVar.X = xo6.M0(2131746153, null);
                                            break;
                                        case "USERS_TOO_FEW":
                                            efVar.X = xo6.M0(2131751671, null);
                                            break;
                                        case "USER_BLOCKED":
                                        case "USER_BOT":
                                        case "USER_ID_INVALID":
                                            if (!z) {
                                                efVar.X = xo6.M0(2131749028, null);
                                                break;
                                            } else {
                                                efVar.X = xo6.M0(2131752195, null);
                                                break;
                                            }
                                        case "USER_RESTRICTED":
                                            efVar.X = xo6.M0(2131743174, null);
                                            break;
                                        case "PEER_FLOOD":
                                            efVar.X = xo6.M0(2131747692, null);
                                            alertDialog$Builder.g(xo6.M0(2131747962, null), new i6(eVar, b));
                                            break;
                                        case "BOTS_TOO_MUCH":
                                            if (!z) {
                                                efVar.X = xo6.M0(2131749026, null);
                                                break;
                                            } else {
                                                efVar.X = xo6.M0(2131752193, null);
                                                break;
                                            }
                                        case "USER_KICKED":
                                        case "CHAT_ADMIN_BAN_REQUIRED":
                                            if (!(tLObject instanceof TLMethod_channels_inviteToChannel)) {
                                                efVar.X = xo6.M0(2131754470, null);
                                                break;
                                            } else {
                                                efVar.X = xo6.M0(2131754357, null);
                                                break;
                                            }
                                        case "YOU_BLOCKED_USER":
                                            efVar.X = xo6.M0(2131742185, null);
                                            break;
                                        case "USER_ADMIN_INVALID":
                                            efVar.X = xo6.M0(2131754458, null);
                                            break;
                                        case "USERS_TOO_MUCH":
                                            if (!z) {
                                                efVar.X = xo6.M0(2131749029, null);
                                                break;
                                            } else {
                                                efVar.X = xo6.M0(2131752196, null);
                                                break;
                                            }
                                        case "ADMINS_TOO_MUCH":
                                            if (!z) {
                                                efVar.X = xo6.M0(2131749027, null);
                                                break;
                                            } else {
                                                efVar.X = xo6.M0(2131752194, null);
                                                break;
                                            }
                                        case "CHANNELS_TOO_MUCH":
                                            efVar.V = xo6.M0(2131752207, null);
                                            if (!(tLObject instanceof TLMethod_channels_createChannel)) {
                                                efVar.X = xo6.M0(2131752208, null);
                                                break;
                                            } else {
                                                efVar.X = xo6.M0(2131752209, null);
                                                break;
                                            }
                                        case "USER_CHANNELS_TOO_MUCH":
                                            efVar.V = xo6.M0(2131752207, null);
                                            efVar.X = xo6.M0(2131743203, null);
                                            break;
                                        case "USER_NOT_MUTUAL_CONTACT":
                                            if (!z) {
                                                efVar.X = xo6.M0(2131749025, null);
                                                break;
                                            } else {
                                                efVar.X = xo6.M0(2131752192, null);
                                                break;
                                            }
                                        case "CHAT_ADMIN_INVITE_REQUIRED":
                                            efVar.X = xo6.M0(2131754469, null);
                                            break;
                                        case "USER_PRIVACY_RESTRICTED":
                                            if (!z2) {
                                                if (!z) {
                                                    efVar.X = xo6.M0(2131748748, null);
                                                    break;
                                                } else {
                                                    efVar.X = xo6.M0(2131748751, null);
                                                    break;
                                                }
                                            } else {
                                                efVar.X = xo6.M0(2131748750, null);
                                                break;
                                            }
                                        case "USER_ALREADY_PARTICIPANT":
                                            efVar.V = xo6.M0(2131742748, null);
                                            efVar.X = xo6.M0(2131742818, null);
                                            break;
                                        default:
                                            efVar.X = xo6.M0(2131751028, null) + "\n" + tL_error.text;
                                            break;
                                    }
                                    y50.v(null, 2131747393, alertDialog$Builder, null);
                                }

                                public static void f(int i, TLRPC.Chat chat, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers) {
                                    TLRPC.User user;
                                    if (tL_messages_invitedUsers == null || tL_messages_invitedUsers.missing_invitees.isEmpty() || chat == null) {
                                        return;
                                    }
                                    ArrayList arrayList = new ArrayList();
                                    ArrayList arrayList2 = new ArrayList();
                                    ArrayList arrayList3 = new ArrayList();
                                    ArrayList<TLRPC.TL_missingInvitee> arrayList4 = tL_messages_invitedUsers.missing_invitees;
                                    int size = arrayList4.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_missingInvitee tL_missingInvitee = arrayList4.get(i2);
                                        i2++;
                                        TLRPC.TL_missingInvitee tL_missingInvitee2 = tL_missingInvitee;
                                        if (tL_messages_invitedUsers.updates != null) {
                                            for (int i3 = 0; i3 < tL_messages_invitedUsers.updates.users.size(); i3++) {
                                                user = tL_messages_invitedUsers.updates.users.get(i3);
                                                if (user.id == tL_missingInvitee2.user_id) {
                                                    break;
                                                }
                                            }
                                        }
                                        user = null;
                                        if (user == null) {
                                            user = pq7.v1(i).a2(Long.valueOf(tL_missingInvitee2.user_id));
                                        }
                                        if (user != null) {
                                            arrayList.add(user);
                                            if (tL_missingInvitee2.premium_required_for_pm) {
                                                arrayList2.add(Long.valueOf(user.id));
                                            }
                                            if (tL_missingInvitee2.premium_would_allow_invite) {
                                                arrayList3.add(Long.valueOf(user.id));
                                            }
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        return;
                                    }
                                    cn.h3(new fl7(i, (Object) chat, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 1), 200L);
                                }

                                public static ef f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, kyc kycVar, h8c h8cVar, boolean z) {
                                    if (activity == null) {
                                        kycVar.a(Boolean.FALSE);
                                        return null;
                                    }
                                    byte b = 0;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, activity);
                                    byte b2 = 1;
                                    jl2[] jl2VarArr = new jl2[1];
                                    boolean[] zArr = {false};
                                    ac acVar = new ac(activity, (byte) 10);
                                    j38.i(acVar);
                                    n9c.X(acVar, l8c.d5, h8cVar);
                                    acVar.setTextSize(1, 16.0f);
                                    acVar.setGravity((xo6.a0 ? 5 : 3) | 48);
                                    acVar.setText(charSequence);
                                    nj njVar = new nj(activity, jl2VarArr, b2);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.K = (byte) 6;
                                    alertDialog$Builder.n(njVar);
                                    TextView textView = new TextView(activity);
                                    rl4.w(textView, l8c.y8, h8cVar, 1, 20.0f);
                                    textView.setLines(1);
                                    textView.setMaxLines(1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((xo6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setText(str);
                                    njVar.addView(textView, mgf.d(-1, -2.0f, (xo6.a0 ? 5 : 3) | 48, 24.0f, 8.0f, 24.0f, 0.0f));
                                    njVar.addView(acVar, mgf.d(-2, -2.0f, (xo6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 6.0f));
                                    if (!TextUtils.isEmpty(charSequence2)) {
                                        jl2 jl2Var = new jl2(1, h8cVar, activity);
                                        jl2VarArr[0] = jl2Var;
                                        int i = l8c.c6;
                                        l4a d0 = l8c.d0(l8c.u0(i, h8cVar), 7, cn.M(12.0f));
                                        j9c M = n9c.M(i);
                                        jl2Var.setBackground(d0);
                                        n9c.j(jl2Var, d0, null, M, h8cVar);
                                        jl2VarArr[0].setMultiline(true);
                                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) jl2VarArr[0].getCheckBoxView().getLayoutParams();
                                        layoutParams.topMargin = 0;
                                        layoutParams.gravity = (xo6.a0 ? 5 : 3) | 16;
                                        jl2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
                                        jl2VarArr[0].e(charSequence2, "", false, false, false);
                                        jl2VarArr[0].setPadding(xo6.a0 ? cn.M(4.0f) : 0, cn.M(12.0f), xo6.a0 ? 0 : cn.M(4.0f), cn.M(12.0f));
                                        njVar.addView(jl2VarArr[0], mgf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
                                        jl2VarArr[0].setOnClickListener(new zf(zArr, b));
                                    }
                                    alertDialog$Builder.j(str2, new ag(b, kycVar, zArr));
                                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                    if (z) {
                                        efVar.Y0 = true;
                                    }
                                    efVar.show();
                                    return efVar;
                                }

                                public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, h68 h68Var, h68 h68Var2, h68 h68Var3) {
                                    long j3;
                                    int i2;
                                    long j4;
                                    int i3;
                                    int i4;
                                    int i5;
                                    boolean z;
                                    boolean z2;
                                    String G;
                                    int value = h68Var.getValue();
                                    int value2 = h68Var2.getValue();
                                    int value3 = h68Var3.getValue();
                                    Calendar calendar = Calendar.getInstance();
                                    long currentTimeMillis = System.currentTimeMillis();
                                    calendar.setTimeInMillis(currentTimeMillis);
                                    int i6 = calendar.get(1);
                                    calendar.get(6);
                                    if (j2 > 0) {
                                        i2 = i6;
                                        calendar.setTimeInMillis((j2 * 1000) + currentTimeMillis);
                                        calendar.set(11, 23);
                                        calendar.set(12, 59);
                                        calendar.set(13, 59);
                                        calendar.set(14, 0);
                                        j3 = currentTimeMillis;
                                        i3 = (int) ChronoUnit.DAYS.between(Instant.ofEpochMilli(currentTimeMillis).atZone(ZoneId.systemDefault()).f(), Instant.ofEpochMilli(calendar.getTimeInMillis()).atZone(ZoneId.systemDefault()).f());
                                        j4 = calendar.getTimeInMillis();
                                        i4 = 23;
                                        i5 = 59;
                                    } else {
                                        j3 = currentTimeMillis;
                                        i2 = i6;
                                        j4 = j2;
                                        i3 = 0;
                                        i4 = 0;
                                        i5 = 0;
                                    }
                                    int i7 = i5;
                                    long millis = j > 0 ? TimeUnit.SECONDS.toMillis(j) : 60000L;
                                    long j5 = j3 + millis;
                                    calendar.setTimeInMillis(j5);
                                    int i8 = calendar.get(11);
                                    int i9 = calendar.get(12);
                                    long j6 = j4;
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    calendar.add(6, value);
                                    calendar.set(11, value2);
                                    calendar.set(12, value3);
                                    calendar.set(13, 0);
                                    calendar.set(14, 0);
                                    long timeInMillis = calendar.getTimeInMillis();
                                    h68Var.setMinValue(0);
                                    if (j6 > 0) {
                                        h68Var.setMaxValue(i3);
                                    }
                                    int value4 = h68Var.getValue();
                                    h68Var2.setMinValue(value4 == 0 ? i8 : 0);
                                    if (j6 > 0) {
                                        h68Var2.setMaxValue(value4 == i3 ? i4 : 23);
                                    }
                                    int value5 = h68Var2.getValue();
                                    h68Var3.setMinValue((value4 == 0 && value5 == i8) ? i9 : 0);
                                    if (j6 > 0) {
                                        h68Var3.setMaxValue((value4 == i3 && value5 == i4) ? i7 : 59);
                                    }
                                    int value6 = h68Var3.getValue();
                                    if (timeInMillis <= j5) {
                                        calendar.setTimeInMillis(j5);
                                    } else if (j6 > 0 && timeInMillis > j6) {
                                        calendar.setTimeInMillis(j6);
                                    }
                                    int i10 = calendar.get(1);
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    calendar.add(6, value4);
                                    calendar.set(11, value5);
                                    calendar.set(12, value6);
                                    calendar.set(13, 0);
                                    calendar.set(14, 0);
                                    long timeInMillis2 = calendar.getTimeInMillis();
                                    if (textView != null) {
                                        textView.setText(xo6.D0().w0((i * 3) + (value4 == 0 ? 0 : i2 == i10 ? 1 : 2)).format(timeInMillis2));
                                    }
                                    if (textView2 != null) {
                                        int i11 = (int) ((timeInMillis2 - j3) / 1000);
                                        if (i11 > 86400) {
                                            z2 = false;
                                            G = xo6.G(Math.round(i11 / 86400.0f), "DaysSchedule", new Object[0]);
                                        } else {
                                            z2 = false;
                                            z2 = false;
                                            z2 = false;
                                            G = i11 >= 3600 ? xo6.G(Math.round(i11 / 3600.0f), "HoursSchedule", new Object[0]) : i11 >= 60 ? xo6.G(Math.round(i11 / 60.0f), "MinutesSchedule", new Object[0]) : xo6.G(i11, "SecondsSchedule", new Object[0]);
                                        }
                                        if (textView2.getTag() != null) {
                                            z = true;
                                            Object[] objArr = new Object[1];
                                            objArr[z2 ? 1 : 0] = G;
                                            textView2.setText(xo6.a0("VoipChannelScheduleInfo", null, 2131742905, objArr));
                                        } else {
                                            z = true;
                                            Object[] objArr2 = new Object[1];
                                            objArr2[z2 ? 1 : 0] = G;
                                            textView2.setText(xo6.a0("VoipGroupScheduleInfo", null, 2131742784, objArr2));
                                        }
                                    } else {
                                        z = true;
                                        z2 = false;
                                    }
                                    return timeInMillis - j3 > millis ? z : z2;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
                                /* JADX WARN: Removed duplicated region for block: B:36:0x01c1  */
                                /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
                                /* JADX WARN: Removed duplicated region for block: B:40:0x012b  */
                                /* JADX WARN: Type inference failed for: r0v36, types: [android.view.View] */
                                /* JADX WARN: Type inference failed for: r0v37, types: [android.view.View] */
                                /* JADX WARN: Type inference failed for: r0v38, types: [android.view.View] */
                                /* JADX WARN: Type inference failed for: r10v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
                                /* JADX WARN: Type inference failed for: r13v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
                                /* JADX WARN: Type inference failed for: r14v15 */
                                /* JADX WARN: Type inference failed for: r14v6, types: [h8c, java.lang.String, we] */
                                /* JADX WARN: Type inference failed for: r14v7 */
                                /* JADX WARN: Type inference failed for: r16v1 */
                                /* JADX WARN: Type inference failed for: r16v2, types: [boolean] */
                                /* JADX WARN: Type inference failed for: r16v3 */
                                /* JADX WARN: Type inference failed for: r17v0, types: [jl2] */
                                /* JADX WARN: Type inference failed for: r23v0, types: [jl2] */
                                /* JADX WARN: Type inference failed for: r29v0, types: [org.telegram.ui.ActionBar.e] */
                                /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
                                /* JADX WARN: Type inference failed for: r9v0 */
                                /* JADX WARN: Type inference failed for: r9v1 */
                                /* JADX WARN: Type inference failed for: r9v5, types: [jl2[]] */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void g0(e eVar, long j, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final boolean z, TLRPC.ChatFull chatFull, final xs7 xs7Var, h8c h8cVar) {
                                    long j2;
                                    boolean z2;
                                    String str;
                                    String M0;
                                    ?? r9;
                                    ?? r14;
                                    TextView textView;
                                    String str2;
                                    if (eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    final k5 accountInstance = eVar.getAccountInstance();
                                    ?? alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, eVar.getParentActivity());
                                    SharedPreferences sharedPreferences = pq7.v1(eVar.getCurrentAccount()).c4;
                                    int i = 1;
                                    if (encryptedChat == null) {
                                        j2 = j;
                                        if (!yz6.w("dialog_bar_report", j2, sharedPreferences, false)) {
                                            z2 = false;
                                            ef efVar = alertDialog$Builder.a;
                                            if (user == null) {
                                                efVar.V = xo6.a0("BlockUserTitle", null, 2131753639, uwc.k(user, true));
                                                efVar.X = cn.W2(xo6.a0("BlockUserAlert", null, 2131753645, uwc.k(user, true)));
                                                String M02 = xo6.M0(2131753647, null);
                                                int i2 = 2;
                                                r9 = new jl2[2];
                                                int i3 = 0;
                                                ?? linearLayout = new LinearLayout(eVar.getParentActivity());
                                                linearLayout.setOrientation(1);
                                                int i4 = 0;
                                                while (i4 < i2) {
                                                    if (i4 != 0 || z2) {
                                                        jl2 jl2Var = new jl2(i, h8cVar, eVar.getParentActivity());
                                                        r9[i4] = jl2Var;
                                                        jl2Var.setBackgroundDrawable(l8c.L0(i3));
                                                        r9[i4].setTag(Integer.valueOf(i4));
                                                        if (i4 == 0) {
                                                            r9[i4].e(xo6.M0(2131751425, null), "", true, false, false);
                                                            str2 = M02;
                                                        } else {
                                                            str2 = M02;
                                                            r9[i4].e(xo6.a0("DeleteThisChat", null, 2131751405, new Object[i3]), "", true, false, false);
                                                        }
                                                        byte b = 0;
                                                        r9[i4].setPadding(xo6.a0 ? cn.M(16.0f) : cn.M(8.0f), 0, xo6.a0 ? cn.M(8.0f) : cn.M(16.0f), 0);
                                                        linearLayout.addView(r9[i4], mgf.o(-1, -2));
                                                        r9[i4].setOnClickListener(new fg(r9, b));
                                                    } else {
                                                        str2 = M02;
                                                    }
                                                    i4++;
                                                    M02 = str2;
                                                    i = 1;
                                                    i2 = 2;
                                                    i3 = 0;
                                                }
                                                alertDialog$Builder.n(linearLayout);
                                                M0 = M02;
                                                r14 = 0;
                                            } else {
                                                if (chat == null || !z) {
                                                    str = null;
                                                    str = null;
                                                    efVar.V = xo6.M0(2131745759, null);
                                                    if (!hh2.T(chat) || chat.megagroup) {
                                                        efVar.X = xo6.M0(2131745763, null);
                                                    } else {
                                                        efVar.X = xo6.M0(2131745764, null);
                                                    }
                                                } else {
                                                    efVar.V = xo6.M0(2131745748, null);
                                                    if (chatFull != null) {
                                                        TLRPC.ChannelLocation channelLocation = chatFull.location;
                                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                            str = null;
                                                            efVar.X = cn.W2(xo6.a0("ReportUnrelatedGroupText", null, 2131745747, ((TLRPC.TL_channelLocation) channelLocation).address));
                                                        }
                                                    }
                                                    str = null;
                                                    efVar.X = xo6.M0(2131745746, null);
                                                }
                                                M0 = xo6.M0(2131745789, str);
                                                r9 = str;
                                                r14 = str;
                                            }
                                            final jl2[] jl2VarArr = r9;
                                            final long j3 = j2;
                                            alertDialog$Builder.j(M0, new we() { // from class: gg
                                                @Override // we
                                                public final void y(ef efVar2, int i5) {
                                                    jl2 jl2Var2;
                                                    TLRPC.User user2 = TLRPC.User.this;
                                                    k5 k5Var = accountInstance;
                                                    if (user2 != null) {
                                                        pq7.v1(k5Var.a).u(user2.id);
                                                    }
                                                    jl2[] jl2VarArr2 = jl2VarArr;
                                                    long j4 = j3;
                                                    TLRPC.Chat chat2 = chat;
                                                    if (jl2VarArr2 == null || ((jl2Var2 = jl2VarArr2[0]) != null && jl2Var2.b())) {
                                                        pq7.v1(k5Var.a).E4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                                    }
                                                    xs7 xs7Var2 = xs7Var;
                                                    if (jl2VarArr2 != null && !jl2VarArr2[1].b()) {
                                                        xs7Var2.a(0);
                                                        return;
                                                    }
                                                    if (chat2 == null) {
                                                        pq7.v1(k5Var.a).V(0, j4, false);
                                                    } else if (hh2.r0(chat2)) {
                                                        pq7.v1(k5Var.a).V(0, j4, false);
                                                    } else {
                                                        int i6 = k5Var.a;
                                                        pq7.v1(i6).d0(-j4, pq7.v1(i6).a2(Long.valueOf(hwc.h(i6).e())));
                                                    }
                                                    xs7Var2.a(1);
                                                }
                                            });
                                            alertDialog$Builder.g(xo6.M0(2131752532, r14), r14);
                                            eVar.showDialog(efVar);
                                            textView = (TextView) efVar.d(-1);
                                            if (textView == null) {
                                                n9c.X(textView, l8c.k7, r14);
                                                return;
                                            }
                                            return;
                                        }
                                    } else {
                                        j2 = j;
                                    }
                                    z2 = true;
                                    ef efVar2 = alertDialog$Builder.a;
                                    if (user == null) {
                                    }
                                    final jl2[] jl2VarArr2 = r9;
                                    final long j32 = j2;
                                    alertDialog$Builder.j(M0, new we() { // from class: gg
                                        @Override // we
                                        public final void y(ef efVar22, int i5) {
                                            jl2 jl2Var2;
                                            TLRPC.User user2 = TLRPC.User.this;
                                            k5 k5Var = accountInstance;
                                            if (user2 != null) {
                                                pq7.v1(k5Var.a).u(user2.id);
                                            }
                                            jl2[] jl2VarArr22 = jl2VarArr2;
                                            long j4 = j32;
                                            TLRPC.Chat chat2 = chat;
                                            if (jl2VarArr22 == null || ((jl2Var2 = jl2VarArr22[0]) != null && jl2Var2.b())) {
                                                pq7.v1(k5Var.a).E4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                            }
                                            xs7 xs7Var2 = xs7Var;
                                            if (jl2VarArr22 != null && !jl2VarArr22[1].b()) {
                                                xs7Var2.a(0);
                                                return;
                                            }
                                            if (chat2 == null) {
                                                pq7.v1(k5Var.a).V(0, j4, false);
                                            } else if (hh2.r0(chat2)) {
                                                pq7.v1(k5Var.a).V(0, j4, false);
                                            } else {
                                                int i6 = k5Var.a;
                                                pq7.v1(i6).d0(-j4, pq7.v1(i6).a2(Long.valueOf(hwc.h(i6).e())));
                                            }
                                            xs7Var2.a(1);
                                        }
                                    });
                                    alertDialog$Builder.g(xo6.M0(2131752532, r14), r14);
                                    eVar.showDialog(efVar2);
                                    textView = (TextView) efVar2.d(-1);
                                    if (textView == null) {
                                    }
                                }

                                public static boolean h(Context context, int i, long j, boolean z) {
                                    TLRPC.Chat N0;
                                    if (!km3.y(j) || (N0 = pq7.v1(i).N0(Long.valueOf(-j))) == null || !N0.slowmode_enabled || hh2.N(N0)) {
                                        return false;
                                    }
                                    if (!z) {
                                        TLRPC.ChatFull O0 = pq7.v1(i).O0(N0.id);
                                        if (O0 == null) {
                                            O0 = et7.a0(i).H0(N0.id, hh2.T(N0), new CountDownLatch(1), false, false, 0);
                                        }
                                        if (O0 != null && O0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                                            z = true;
                                        }
                                    }
                                    if (!z) {
                                        return false;
                                    }
                                    K(context, N0.title, xo6.M0(2131744826, null)).o();
                                    return true;
                                }

                                public static void h0(yx1 yx1Var, fi7 fi7Var, long j, h8c h8cVar, xo1 xo1Var) {
                                    if (yx1Var.getParentActivity() == null || fi7Var == null) {
                                        return;
                                    }
                                    k5 accountInstance = yx1Var.getAccountInstance();
                                    TLRPC.User a2 = j > 0 ? pq7.v1(accountInstance.a).a2(Long.valueOf(j)) : null;
                                    TLRPC.Chat N0 = j < 0 ? pq7.v1(accountInstance.a).N0(Long.valueOf(-j)) : null;
                                    if (a2 == null && N0 == null) {
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, yx1Var.getParentActivity());
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.Q0 = false;
                                    efVar.R = new n1(xo1Var, (byte) 3);
                                    efVar.V = xo6.M0(2131753646, null);
                                    byte b = 1;
                                    if (a2 != null) {
                                        efVar.X = cn.W2(xo6.a0("BlockUserReplyAlert", null, 2131753640, uwc.k(a2, true)));
                                    } else {
                                        efVar.X = cn.W2(xo6.a0("BlockUserReplyAlert", null, 2131753640, N0.title));
                                    }
                                    LinearLayout linearLayout = new LinearLayout(yx1Var.getParentActivity());
                                    linearLayout.setOrientation(1);
                                    jl2[] jl2VarArr = {new jl2(1, h8cVar, yx1Var.getParentActivity())};
                                    jl2VarArr[0].setBackgroundDrawable(l8c.L0(false));
                                    jl2VarArr[0].setTag(0);
                                    jl2VarArr[0].e(xo6.M0(2131751425, null), "", true, false, false);
                                    jl2VarArr[0].setPadding(xo6.a0 ? cn.M(16.0f) : cn.M(8.0f), 0, xo6.a0 ? cn.M(8.0f) : cn.M(16.0f), 0);
                                    linearLayout.addView(jl2VarArr[0], mgf.o(-1, -2));
                                    jl2VarArr[0].setOnClickListener(new fg(jl2VarArr, b));
                                    alertDialog$Builder.n(linearLayout);
                                    alertDialog$Builder.j(xo6.M0(2131753649, null), new fj(a2, accountInstance, yx1Var, N0, fi7Var, jl2VarArr, h8cVar));
                                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                    yx1Var.showDialog(efVar);
                                    TextView textView = (TextView) efVar.d(-1);
                                    if (textView != null) {
                                        n9c.X(textView, l8c.k7, null);
                                    }
                                }

                                public static ef i(Activity activity, al alVar) {
                                    if (hwc.c() < 2) {
                                        return null;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                    ef efVar = alertDialog$Builder.a;
                                    ge geVar = efVar.M0;
                                    ef[] efVarArr = new ef[1];
                                    LinearLayout m = rl4.m(activity, 1);
                                    int i = 0;
                                    while (true) {
                                        byte b = 4;
                                        if (i >= 4) {
                                            efVar.V = xo6.M0(2131745224, null);
                                            alertDialog$Builder.n(m);
                                            alertDialog$Builder.j(xo6.M0(2131752532, null), null);
                                            efVarArr[0] = efVar;
                                            return efVar;
                                        }
                                        if (hwc.h(i).f() != null) {
                                            l5 l5Var = new l5(activity, false);
                                            l5Var.f = i;
                                            TLRPC.User f = hwc.h(i).f();
                                            le0 le0Var = l5Var.e;
                                            le0Var.q(f);
                                            l5Var.a.l(j03.m(0, f.first_name, f.last_name), false);
                                            yg0 yg0Var = l5Var.c;
                                            yg0Var.getImageReceiver().d = i;
                                            yg0Var.g(f, le0Var);
                                            l5Var.d.setVisibility(4);
                                            l5Var.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
                                            l5Var.setBackgroundDrawable(l8c.L0(false));
                                            m.addView(l5Var, mgf.o(-1, 50));
                                            l5Var.setOnClickListener(new b0(efVarArr, geVar, alVar, b));
                                        }
                                        i++;
                                    }
                                }

                                public static void i0(Context context, int i, long j) {
                                    i01 h = dg9.h(1, null, context, false);
                                    LinearLayout j2 = dg9.j(context, 1);
                                    j2.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(8.0f));
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    frameLayout.setClipChildren(false);
                                    frameLayout.setClipToPadding(false);
                                    j2.addView(frameLayout, mgf.t(-1, 92, 17, 0, 0, 0, 0));
                                    FrameLayout frameLayout2 = new FrameLayout(context);
                                    ImageView imageView = new ImageView(context);
                                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                                    imageView.setImageResource(R.drawable.story_link);
                                    imageView.setScaleX(2.0f);
                                    imageView.setScaleY(2.0f);
                                    frameLayout2.addView(imageView, mgf.e(-1, -1, 17));
                                    int M = cn.M(80.0f);
                                    int i2 = l8c.xi;
                                    ShapeDrawable I = l8c.I(M, l8c.v0(null, i2, false));
                                    j9c M2 = n9c.M(i2);
                                    frameLayout2.setBackground(I);
                                    n9c.j(frameLayout2, I, M2, null, null);
                                    frameLayout.addView(frameLayout2, mgf.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
                                    TextView textView = new TextView(context);
                                    int i3 = l8c.A6;
                                    rl4.w(textView, i3, null, 1, 20.0f);
                                    textView.setText(xo6.M0(2131752567, null));
                                    textView.setGravity(17);
                                    TextView l = dg9.l(j2, textView, mgf.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
                                    n9c.X(l, i3, null);
                                    l.setTextSize(1, 14.0f);
                                    dg9.r(null, null, 2131752568, new Object[]{km3.k(i, j)}, l);
                                    l.setGravity(17);
                                    j2.addView(l, mgf.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
                                    f81 f81Var = new f81(null, context, true);
                                    f81Var.i(xo6.M0(2131752569, null), false, true);
                                    j2.addView(f81Var, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
                                    h.Q = j2;
                                    f81Var.setOnClickListener(new ej(i, f81Var, h, j));
                                    h.E();
                                    h.show();
                                }

                                public static ef j(Context context, h8c h8cVar) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
                                    String M0 = xo6.M0(2131754196, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.X = M0;
                                    int i = l8c.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, l8c.v0(null, i, false), null);
                                    alertDialog$Builder.m(i, null);
                                    alertDialog$Builder.j(xo6.M0(2131746862, null), new li(context, (byte) 0));
                                    alertDialog$Builder.g(xo6.M0(2131751695, null), null);
                                    return efVar;
                                }

                                public static void j0(String str, e eVar) {
                                    if (str == null || !str.startsWith("FLOOD_WAIT") || eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    int intValue = Utilities.z(str).intValue();
                                    String G = intValue < 60 ? xo6.G(intValue, "Seconds", new Object[0]) : xo6.G(intValue / 60, "Minutes", new Object[0]);
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                    String M0 = xo6.M0(R.string.AppName, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    efVar.X = xo6.a0("FloodWaitTime", null, 2131750604, G);
                                    alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                                    eVar.showDialog(efVar, true, null);
                                }

                                public static void k(Context context, h8c h8cVar, cl clVar) {
                                    int v0;
                                    int v02;
                                    int v03;
                                    int v04;
                                    int v05;
                                    if (context == null) {
                                        return;
                                    }
                                    int i = l8c.d5;
                                    if (h8cVar != null) {
                                        v0 = h8cVar.f(i);
                                        v02 = h8cVar.f(l8c.b5);
                                        h8cVar.f(l8c.sj);
                                        h8cVar.f(l8c.wj);
                                        h8cVar.f(l8c.y8);
                                        h8cVar.f(l8c.A8);
                                        h8cVar.f(l8c.c6);
                                        v03 = h8cVar.f(l8c.Bi);
                                        v04 = h8cVar.f(l8c.xi);
                                        v05 = h8cVar.f(l8c.zi);
                                    } else {
                                        v0 = l8c.v0(null, i, false);
                                        v02 = l8c.v0(null, l8c.b5, false);
                                        l8c.v0(null, l8c.sj, false);
                                        l8c.v0(null, l8c.wj, false);
                                        l8c.v0(null, l8c.y8, false);
                                        l8c.v0(null, l8c.A8, false);
                                        l8c.v0(null, l8c.c6, false);
                                        v03 = l8c.v0(null, l8c.Bi, false);
                                        v04 = l8c.v0(null, l8c.xi, false);
                                        v05 = l8c.v0(null, l8c.zi, false);
                                    }
                                    int i2 = v04;
                                    int i3 = v05;
                                    int i4 = v02;
                                    int i5 = v03;
                                    fxd fxdVar = new fxd(context, h8cVar);
                                    Object obj = fxdVar.b;
                                    ((i01) obj).x0 = false;
                                    int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
                                    lk lkVar = new lk(context, h8cVar, iArr);
                                    lkVar.setMinValue(0);
                                    lkVar.setMaxValue(16);
                                    lkVar.setTextColor(v0);
                                    lkVar.setValue(0);
                                    byte b = 0;
                                    lkVar.setFormatter(new ki(iArr, b));
                                    mk mkVar = new mk(context, lkVar, b);
                                    boolean z = true;
                                    mkVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    mkVar.addView(frameLayout, mgf.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(context);
                                    textView.setText(xo6.M0(2131753831, null));
                                    textView.setTextColor(v0);
                                    ax2.t(textView, 1, 20.0f);
                                    frameLayout.addView(textView, mgf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new s8((byte) 9));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    mkVar.addView(linearLayout, mgf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    nk nkVar = new nk(context, z, z, false, (byte) 0);
                                    linearLayout.addView(lkVar, mgf.l(1.0f, 0, j38.s4));
                                    nkVar.setPadding(0, 0, 0, 0);
                                    nkVar.setGravity(17);
                                    nkVar.setTextColor(i5);
                                    nkVar.setTextSize(cn.M(14.0f));
                                    nkVar.setTypeface(cn.o());
                                    int M = cn.M(8.0f);
                                    nkVar.setBackgroundDrawable(l8c.h0(M, M, M, M, i2, i3, i3));
                                    mkVar.addView(nkVar, mgf.t(-1, 48, 83, 16, 15, 16, 16));
                                    nkVar.setText(xo6.M0(2131751357, null));
                                    lkVar.setOnValueChangedListener(new l0(nkVar, (byte) 17));
                                    nkVar.setOnClickListener(new xh((Object) iArr, (Object) lkVar, (Object) clVar, (Object) fxdVar, (byte) 1));
                                    i01 i01Var = (i01) obj;
                                    i01Var.Q = mkVar;
                                    i01Var.show();
                                    i01Var.o0(i4);
                                    i01Var.F(i4);
                                }

                                public static void k0(Context context, h8c h8cVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
                                    TLObject e2 = pq7.v1(i).e2(j);
                                    LinearLayout j2 = dg9.j(context, 1);
                                    j2.addView(new mdb(context, starGift, e2), mgf.t(-1, -2, 48, 0, -4, 0, 0));
                                    TextView textView = new TextView(context);
                                    n9c.X(textView, l8c.d5, h8cVar);
                                    textView.setTextSize(1, 16.0f);
                                    dg9.r(null, null, 2131749262, new Object[]{km3.G(null, null, e2)}, textView);
                                    j2.addView(textView, mgf.t(-1, -2, 48, 24, 0, 24, 4));
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
                                    alertDialog$Builder.n(j2);
                                    alertDialog$Builder.j(xo6.M0(2131749263, null), new qf(runnable, (byte) 1));
                                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                    alertDialog$Builder.o();
                                }

                                public static fxd l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, kyc kycVar, Runnable runnable, boolean z, boolean z2, h8c h8cVar) {
                                    if (context == null) {
                                        return null;
                                    }
                                    fxd fxdVar = new fxd(context, h8cVar);
                                    Object obj = fxdVar.b;
                                    byte b = 0;
                                    ((i01) obj).x0 = false;
                                    h68 h68Var = new h68(context, h8cVar);
                                    h68Var.setTextOffset(cn.M(10.0f));
                                    h68Var.setItemCount(5);
                                    h68 h68Var2 = new h68(context, h8cVar);
                                    h68Var2.setItemCount(5);
                                    h68Var2.setTextOffset(-cn.M(10.0f));
                                    h68 h68Var3 = new h68(context, h8cVar);
                                    h68Var3.setItemCount(5);
                                    h68Var3.setTextOffset(-cn.M(24.0f));
                                    dk dkVar = new dk(context, h68Var, h68Var2, h68Var3);
                                    dkVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    dkVar.addView(frameLayout, mgf.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(context);
                                    textView.setText(str);
                                    rl4.w(textView, l8c.d5, h8cVar, 1, 20.0f);
                                    frameLayout.addView(textView, mgf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new s8((byte) 1));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setGravity(17);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    dkVar.addView(linearLayout, mgf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    Calendar calendar = Calendar.getInstance();
                                    int i = calendar.get(1) - 149;
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i2 = calendar.get(5);
                                    int i3 = calendar.get(2);
                                    int i4 = calendar.get(1);
                                    int i5 = i4 + 1;
                                    uf ufVar = new uf(h68Var3, i5, h68Var, h68Var2, i4, i3, i2);
                                    System.currentTimeMillis();
                                    ek ekVar = new ek(context);
                                    linearLayout.addView(h68Var, mgf.l(0.25f, 0, j38.s4));
                                    h68Var.setMinValue(1);
                                    h68Var.setMaxValue(31);
                                    h68Var.setWrapSelectorWheel(false);
                                    h68Var.setFormatter(new te3((byte) 17));
                                    l0 l0Var = new l0(ufVar, (byte) 11);
                                    h68Var.setOnScrollListener(l0Var);
                                    h68Var2.setMinValue(0);
                                    h68Var2.setMaxValue(11);
                                    h68Var2.setWrapSelectorWheel(false);
                                    linearLayout.addView(h68Var2, mgf.l(0.5f, 0, j38.s4));
                                    h68Var2.setFormatter(new te3((byte) 18));
                                    h68Var2.setOnScrollListener(l0Var);
                                    h68Var3.setMinValue(i);
                                    h68Var3.setMaxValue(i5);
                                    h68Var3.setWrapSelectorWheel(false);
                                    h68Var3.setFormatter(new vf(i5, b));
                                    linearLayout.addView(h68Var3, mgf.l(0.25f, 0, j38.s4));
                                    h68Var3.setOnScrollListener(l0Var);
                                    if (tL_birthday != null) {
                                        h68Var.setValue(tL_birthday.day);
                                        h68Var2.setValue(tL_birthday.month - 1);
                                        if ((tL_birthday.flags & 1) != 0) {
                                            h68Var3.setValue(tL_birthday.year);
                                        } else {
                                            h68Var3.setValue(i5);
                                        }
                                    } else {
                                        h68Var.setValue(calendar.get(5));
                                        h68Var2.setValue(calendar.get(2));
                                        h68Var3.setValue(i5);
                                    }
                                    ufVar.run();
                                    if (runnable != null) {
                                        FrameLayout frameLayout2 = new FrameLayout(context);
                                        vj6 vj6Var = new vj6(context, null);
                                        vj6Var.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                                        vj6Var.setTextSize(1, 13.0f);
                                        n9c.X(vj6Var, l8c.k5, h8cVar);
                                        n9c.G(vj6Var, l8c.Rc, h8cVar);
                                        vj6Var.setGravity(17);
                                        frameLayout2.addView(vj6Var, mgf.e(-2, -2, 17));
                                        dkVar.addView(frameLayout2, mgf.o(-1, -2));
                                        int i6 = hwc.w0;
                                        cf cfVar = new cf(i6, (Object) vj6Var, (byte) 1);
                                        cfVar.run();
                                        j38.f(i6).h(frameLayout2, j38.m0, new hj2(cfVar, (byte) 2));
                                        j03.r(i6).D(false);
                                    }
                                    if (z) {
                                        f81 f81Var = new f81(h8cVar, context, false);
                                        f81Var.i(xo6.M0(2131751593, null), false, true);
                                        f81Var.setOnClickListener(new wf(h68Var3, i5, ufVar, b));
                                        dkVar.addView(f81Var, mgf.t(-1, 48, 83, 16, 15, 16, 4));
                                    }
                                    ekVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                                    ekVar.setGravity(17);
                                    n9c.X(ekVar, l8c.Bi, h8cVar);
                                    ekVar.setTextSize(1, 14.0f);
                                    ekVar.setTypeface(cn.o());
                                    ekVar.setText(str2);
                                    int M = cn.M(24.0f);
                                    int i7 = l8c.xi;
                                    int u0 = l8c.u0(i7, h8cVar);
                                    int i8 = l8c.zi;
                                    int u02 = l8c.u0(i8, h8cVar);
                                    l4a h0 = l8c.h0(M, M, M, M, u0, u02, u02);
                                    j9c M2 = n9c.M(i7);
                                    j9c M3 = n9c.M(i8);
                                    ekVar.setBackground(h0);
                                    n9c.j(ekVar, h0, M2, M3, h8cVar);
                                    anf.b(ekVar, 0.02f, 1.2f);
                                    dkVar.addView(ekVar, mgf.t(-1, 48, 83, 16, z ? 0 : 15, 16, z2 ? 0 : 16));
                                    ekVar.setOnClickListener(new xf(h68Var, h68Var2, h68Var3, i5, fxdVar, kycVar));
                                    if (z2) {
                                        f81 f81Var2 = new f81(h8cVar, context, false);
                                        f81Var2.i(xo6.M0(2131753669, null), false, true);
                                        f81Var2.f();
                                        f81Var2.setOnClickListener(new s(fxdVar, kycVar, (byte) 12));
                                        dkVar.addView(f81Var2, mgf.t(-1, 48, 83, 16, 4, 16, 16));
                                    }
                                    ((i01) obj).Q = dkVar;
                                    return fxdVar;
                                }

                                public static void l0(Context context, h8c h8cVar, String str, boolean z, final dyc dycVar) {
                                    if (cn.G1(context)) {
                                        final byte b = 1;
                                        final ef[] efVarArr = new ef[1];
                                        final byte b2 = 0;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
                                        String M0 = xo6.M0(2131747341, null);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.V = M0;
                                        TextView textView = new TextView(context);
                                        textView.setText(str);
                                        textView.setTextSize(1, 14.0f);
                                        int i = l8c.d5;
                                        n9c.X(textView, i, h8cVar);
                                        textView.setGravity(17);
                                        textView.setMaxLines(5);
                                        textView.setEllipsize(TextUtils.TruncateAt.END);
                                        textView.setPadding(cn.M(14.0f), cn.M(12.0f), cn.M(14.0f), cn.M(12.0f));
                                        ShapeDrawable Z = l8c.Z(cn.M(22.0f), l8c.q1(0.06f, l8c.u0(i, h8cVar)));
                                        j9c K = n9c.K(0.06f, i);
                                        textView.setBackground(Z);
                                        n9c.j(textView, Z, K, null, h8cVar);
                                        final jl2 jl2Var = new jl2(1, h8cVar, context);
                                        jl2Var.setMultiline(true);
                                        jl2Var.getTextView().getLayoutParams().width = -1;
                                        jl2Var.getTextView().setSingleLine(false);
                                        jl2Var.getTextView().setMaxLines(3);
                                        jl2Var.getTextView().setTextSize(1, 16.0f);
                                        jl2Var.e(xo6.M0(z ? 2131752820 : 2131752819, null), "", false, false, false);
                                        jl2Var.setOnClickListener(new nf(jl2Var, b2));
                                        LinearLayout linearLayout = new LinearLayout(context);
                                        linearLayout.setOrientation(1);
                                        linearLayout.addView(textView, mgf.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                        linearLayout.addView(jl2Var, mgf.t(-1, -2, 3, 8, 6, 8, 4));
                                        alertDialog$Builder.n(linearLayout);
                                        efVar.a = Math.min(cn.M(320.0f), (cn.q.x * 85) / 100);
                                        alertDialog$Builder.j(xo6.M0(2131747379, null), new we() { // from class: of
                                            @Override // we
                                            public final void y(ef efVar2, int i2) {
                                                byte b3 = b2;
                                                ef[] efVarArr2 = efVarArr;
                                                jl2 jl2Var2 = jl2Var;
                                                dyc dycVar2 = dycVar;
                                                switch (b3) {
                                                    case 0:
                                                        dycVar2.a(Boolean.TRUE, Boolean.valueOf(jl2Var2.b()));
                                                        ef efVar3 = efVarArr2[0];
                                                        if (efVar3 != null) {
                                                            efVar3.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        dycVar2.a(Boolean.FALSE, Boolean.valueOf(jl2Var2.b()));
                                                        ef efVar4 = efVarArr2[0];
                                                        if (efVar4 != null) {
                                                            efVar4.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(xo6.M0(2131752532, null), new we() { // from class: of
                                            @Override // we
                                            public final void y(ef efVar2, int i2) {
                                                byte b3 = b;
                                                ef[] efVarArr2 = efVarArr;
                                                jl2 jl2Var2 = jl2Var;
                                                dyc dycVar2 = dycVar;
                                                switch (b3) {
                                                    case 0:
                                                        dycVar2.a(Boolean.TRUE, Boolean.valueOf(jl2Var2.b()));
                                                        ef efVar3 = efVarArr2[0];
                                                        if (efVar3 != null) {
                                                            efVar3.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        dycVar2.a(Boolean.FALSE, Boolean.valueOf(jl2Var2.b()));
                                                        ef efVar4 = efVarArr2[0];
                                                        if (efVar4 != null) {
                                                            efVar4.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        efVarArr[0] = alertDialog$Builder.o();
                                    }
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:20:0x0100  */
                                /* JADX WARN: Removed duplicated region for block: B:23:0x014f  */
                                /* JADX WARN: Removed duplicated region for block: B:26:0x015a  */
                                /* JADX WARN: Removed duplicated region for block: B:29:0x0160  */
                                /* JADX WARN: Removed duplicated region for block: B:32:0x017b  */
                                /* JADX WARN: Removed duplicated region for block: B:35:0x0182  */
                                /* JADX WARN: Removed duplicated region for block: B:38:0x0188  */
                                /* JADX WARN: Removed duplicated region for block: B:41:0x01a1  */
                                /* JADX WARN: Removed duplicated region for block: B:44:0x01cd  */
                                /* JADX WARN: Removed duplicated region for block: B:47:0x020c  */
                                /* JADX WARN: Removed duplicated region for block: B:50:0x0219  */
                                /* JADX WARN: Removed duplicated region for block: B:54:0x0256  */
                                /* JADX WARN: Removed duplicated region for block: B:57:0x0265  */
                                /* JADX WARN: Removed duplicated region for block: B:58:0x021f  */
                                /* JADX WARN: Removed duplicated region for block: B:59:0x0211  */
                                /* JADX WARN: Removed duplicated region for block: B:60:0x01a3  */
                                /* JADX WARN: Removed duplicated region for block: B:61:0x0184  */
                                /* JADX WARN: Removed duplicated region for block: B:62:0x017d  */
                                /* JADX WARN: Removed duplicated region for block: B:63:0x0162  */
                                /* JADX WARN: Removed duplicated region for block: B:64:0x015c  */
                                /* JADX WARN: Removed duplicated region for block: B:65:0x0151  */
                                /* JADX WARN: Removed duplicated region for block: B:66:0x0102  */
                                /* JADX WARN: Type inference failed for: r8v7 */
                                /* JADX WARN: Type inference failed for: r8v8, types: [h8c, java.lang.String, we] */
                                /* JADX WARN: Type inference failed for: r8v9 */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void m(e eVar, AtomicBoolean atomicBoolean, TLRPC.User user, Runnable runnable) {
                                    jl2[] jl2VarArr;
                                    jl2 jl2Var;
                                    ?? r8;
                                    if (eVar == null) {
                                        return;
                                    }
                                    Context context = eVar.getContext();
                                    jl2[] jl2VarArr2 = new jl2[1];
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    yk ykVar = new yk(context, null);
                                    j38.i(ykVar);
                                    n9c.X(ykVar, l8c.d5, null);
                                    n9c.G(ykVar, l8c.Rc, null);
                                    ykVar.setTextSize(1, 16.0f);
                                    ykVar.setGravity((xo6.a0 ? 5 : 3) | 48);
                                    zk zkVar = new zk(context, jl2VarArr2);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.K = (byte) 6;
                                    alertDialog$Builder.n(zkVar);
                                    le0 le0Var = new le0((h8c) null);
                                    le0Var.s(cn.M(18.0f));
                                    yg0 yg0Var = new yg0(context);
                                    yg0Var.setRoundRadius(cn.M(20.0f));
                                    zkVar.addView(yg0Var, mgf.d(40, 40.0f, (xo6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    p5b p5bVar = new p5b(context);
                                    n9c.W(p5bVar, l8c.y8, null);
                                    p5bVar.setTextSize(20);
                                    p5bVar.setTypeface(cn.o());
                                    p5bVar.setGravity((xo6.a0 ? 5 : 3) | 16);
                                    p5bVar.setEllipsizeByGradient(true);
                                    p5bVar.l(user.first_name, false);
                                    if (user.scam) {
                                        p5bVar.i(l8c.d1);
                                    } else if (user.fake) {
                                        p5bVar.i(l8c.e1);
                                    } else if (user.verified) {
                                        Drawable e = y50.e(context, R.drawable.verified_area);
                                        int i = l8c.t9;
                                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                        n9c.x(p5bVar, e, i, null, mode);
                                        Drawable e2 = y50.e(context, R.drawable.verified_check);
                                        jl2VarArr = jl2VarArr2;
                                        n9c.x(p5bVar, e2, l8c.u9, null, mode);
                                        p5bVar.i(new sr2(e, e2));
                                        TextView textView = new TextView(context);
                                        n9c.X(textView, l8c.g5, null);
                                        byte b = 1;
                                        j19.x(textView, 1, 14.0f, 1, 1);
                                        textView.setSingleLine(true);
                                        textView.setGravity((!xo6.a0 ? 5 : 3) | 16);
                                        textView.setEllipsize(TextUtils.TruncateAt.END);
                                        textView.setOnClickListener(new pf(user, eVar, alertDialog$Builder, b));
                                        SpannableString valueOf = SpannableString.valueOf(xo6.M0(2131747966, null).concat("  "));
                                        pr2 pr2Var = new pr2(R.drawable.attach_arrow_right, 0);
                                        pr2Var.n = 1;
                                        pr2Var.c(cn.M(10.0f));
                                        valueOf.setSpan(pr2Var, valueOf.length() - 1, valueOf.length(), 33);
                                        textView.setText(valueOf);
                                        boolean z = xo6.a0;
                                        zkVar.addView(p5bVar, mgf.d(-1, -2.0f, (!z ? 5 : 3) | 48, !z ? 21 : 76, 0.0f, !z ? 76 : 21, 0.0f));
                                        boolean z2 = xo6.a0;
                                        zkVar.addView(textView, mgf.d(-1, -2.0f, (!z2 ? 5 : 3) | 48, !z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                        zkVar.addView(ykVar, mgf.d(-2, -2.0f, (!xo6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                        atomicBoolean.set(true);
                                        jl2Var = new jl2(1, eVar.getResourceProvider(), context);
                                        jl2VarArr[0] = jl2Var;
                                        if (!jl2Var.L) {
                                            yh1 yh1Var = jl2Var.c;
                                            yh1Var.setLines(3);
                                            yh1Var.setMaxLines(3);
                                            yh1Var.setSingleLine(false);
                                        }
                                        jl2VarArr[0].setBackgroundDrawable(l8c.L0(false));
                                        jl2VarArr[0].e(cn.W2(xo6.a0(null, null, 2131747342, uwc.r(user))), "", true, false, false);
                                        jl2VarArr[0].setPadding(!xo6.a0 ? cn.M(16.0f) : cn.M(8.0f), 0, !xo6.a0 ? cn.M(8.0f) : cn.M(16.0f), 0);
                                        jl2VarArr[0].c(true, false);
                                        zkVar.addView(jl2VarArr[0], mgf.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                        jl2VarArr[0].setOnClickListener(new j1(atomicBoolean, (byte) 10));
                                        if (uwc.B(user)) {
                                            r8 = 0;
                                            le0Var.p = 1.0f;
                                            eVar.getCurrentAccount();
                                            le0Var.q(user);
                                            yg0Var.g(user, le0Var);
                                        } else {
                                            le0Var.p = 0.8f;
                                            le0Var.f(12);
                                            r8 = 0;
                                            yg0Var.m(null, null, le0Var, user);
                                        }
                                        alertDialog$Builder.j(xo6.M0(2131744365, r8), new qf(runnable, (byte) 2));
                                        alertDialog$Builder.g(xo6.M0(2131752532, r8), r8);
                                        eVar.showDialog(efVar);
                                        ykVar.setText(cn.R2(xo6.M0(2131752839, r8), -1, 0, new sf(efVar, context, (byte) 1), r8));
                                    }
                                    jl2VarArr = jl2VarArr2;
                                    TextView textView2 = new TextView(context);
                                    n9c.X(textView2, l8c.g5, null);
                                    byte b2 = 1;
                                    j19.x(textView2, 1, 14.0f, 1, 1);
                                    textView2.setSingleLine(true);
                                    textView2.setGravity((!xo6.a0 ? 5 : 3) | 16);
                                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                                    textView2.setOnClickListener(new pf(user, eVar, alertDialog$Builder, b2));
                                    SpannableString valueOf2 = SpannableString.valueOf(xo6.M0(2131747966, null).concat("  "));
                                    pr2 pr2Var2 = new pr2(R.drawable.attach_arrow_right, 0);
                                    pr2Var2.n = 1;
                                    pr2Var2.c(cn.M(10.0f));
                                    valueOf2.setSpan(pr2Var2, valueOf2.length() - 1, valueOf2.length(), 33);
                                    textView2.setText(valueOf2);
                                    boolean z3 = xo6.a0;
                                    zkVar.addView(p5bVar, mgf.d(-1, -2.0f, (!z3 ? 5 : 3) | 48, !z3 ? 21 : 76, 0.0f, !z3 ? 76 : 21, 0.0f));
                                    boolean z22 = xo6.a0;
                                    zkVar.addView(textView2, mgf.d(-1, -2.0f, (!z22 ? 5 : 3) | 48, !z22 ? 21 : 76, 24.0f, z22 ? 76 : 21, 0.0f));
                                    zkVar.addView(ykVar, mgf.d(-2, -2.0f, (!xo6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                    atomicBoolean.set(true);
                                    jl2Var = new jl2(1, eVar.getResourceProvider(), context);
                                    jl2VarArr[0] = jl2Var;
                                    if (!jl2Var.L) {
                                    }
                                    jl2VarArr[0].setBackgroundDrawable(l8c.L0(false));
                                    jl2VarArr[0].e(cn.W2(xo6.a0(null, null, 2131747342, uwc.r(user))), "", true, false, false);
                                    jl2VarArr[0].setPadding(!xo6.a0 ? cn.M(16.0f) : cn.M(8.0f), 0, !xo6.a0 ? cn.M(8.0f) : cn.M(16.0f), 0);
                                    jl2VarArr[0].c(true, false);
                                    zkVar.addView(jl2VarArr[0], mgf.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    jl2VarArr[0].setOnClickListener(new j1(atomicBoolean, (byte) 10));
                                    if (uwc.B(user)) {
                                    }
                                    alertDialog$Builder.j(xo6.M0(2131744365, r8), new qf(runnable, (byte) 2));
                                    alertDialog$Builder.g(xo6.M0(2131752532, r8), r8);
                                    eVar.showDialog(efVar);
                                    ykVar.setText(cn.R2(xo6.M0(2131752839, r8), -1, 0, new sf(efVar, context, (byte) 1), r8));
                                }

                                public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, l31 l31Var, TLRPC.WebPage webPage, h8c h8cVar) {
                                    if (cn.G1(context)) {
                                        String scheme = str == null ? null : Uri.parse(str).getScheme();
                                        if (m31.h(str) || !z3 || "mailto".equalsIgnoreCase(scheme)) {
                                            m31.t(context, Uri.parse(str), j == 0, z2, z4 && Uri.parse(str).getPath().matches("^/\\w*/[^\\d]*(?:\\?startapp=.*?|)$"), l31Var, null, false, true, false, false);
                                            return;
                                        }
                                        String d = m31.d(str, z);
                                        fj2 fj2Var = new fj2(context, str, j, z2, l31Var);
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
                                        String M0 = xo6.M0(2131747341, null);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.V = M0;
                                        TextView textView = new TextView(context);
                                        textView.setText(d);
                                        textView.setTextSize(1, 14.0f);
                                        int i = l8c.d5;
                                        n9c.X(textView, i, h8cVar);
                                        textView.setGravity(17);
                                        textView.setMaxLines(5);
                                        textView.setEllipsize(TextUtils.TruncateAt.END);
                                        textView.setPadding(cn.M(14.0f), cn.M(12.0f), cn.M(14.0f), cn.M(12.0f));
                                        ShapeDrawable Z = l8c.Z(cn.M(22.0f), l8c.q1(0.06f, l8c.u0(i, h8cVar)));
                                        j9c K = n9c.K(0.06f, i);
                                        textView.setBackground(Z);
                                        n9c.j(textView, Z, K, null, h8cVar);
                                        LinearLayout j2 = dg9.j(context, 1);
                                        j2.addView(textView, mgf.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                        int i2 = bmd.f;
                                        if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                            bmd bmdVar = new bmd(context, h8cVar);
                                            bmdVar.setWebPage(webPage);
                                            j2.addView(bmdVar, mgf.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                        }
                                        alertDialog$Builder.n(j2);
                                        efVar.a = Math.min(cn.M(320.0f), (cn.q.x * 85) / 100);
                                        alertDialog$Builder.j(xo6.M0(2131747379, null), new l0(fj2Var, (byte) 18));
                                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                        alertDialog$Builder.o();
                                    }
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r5v17 */
                                /* JADX WARN: Type inference failed for: r5v18, types: [h8c, java.lang.String, we] */
                                /* JADX WARN: Type inference failed for: r5v21 */
                                public static void n(e eVar, TLRPC.User user, Runnable runnable, Runnable runnable2) {
                                    ?? r5;
                                    Context context = eVar.getContext();
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    uk ukVar = new uk(context, null);
                                    j38.i(ukVar);
                                    n9c.X(ukVar, l8c.d5, null);
                                    n9c.G(ukVar, l8c.Rc, null);
                                    ukVar.setTextSize(1, 16.0f);
                                    ukVar.setGravity((xo6.a0 ? 5 : 3) | 48);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.K = (byte) 6;
                                    alertDialog$Builder.n(frameLayout);
                                    le0 le0Var = new le0((h8c) null);
                                    le0Var.s(cn.M(18.0f));
                                    yg0 yg0Var = new yg0(context);
                                    yg0Var.setRoundRadius(cn.M(20.0f));
                                    frameLayout.addView(yg0Var, mgf.d(40, 40.0f, (xo6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    p5b p5bVar = new p5b(context);
                                    n9c.W(p5bVar, l8c.y8, null);
                                    p5bVar.setTextSize(20);
                                    p5bVar.setTypeface(cn.o());
                                    p5bVar.setGravity((xo6.a0 ? 5 : 3) | 16);
                                    p5bVar.setEllipsizeByGradient(true);
                                    p5bVar.l(user.first_name, false);
                                    if (user.scam) {
                                        p5bVar.i(l8c.d1);
                                    } else if (user.fake) {
                                        p5bVar.i(l8c.e1);
                                    } else if (user.verified) {
                                        Drawable e = y50.e(context, R.drawable.verified_area);
                                        int i = l8c.t9;
                                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                        n9c.x(p5bVar, e, i, null, mode);
                                        Drawable e2 = y50.e(context, R.drawable.verified_check);
                                        n9c.x(p5bVar, e2, l8c.u9, null, mode);
                                        p5bVar.i(new sr2(e, e2));
                                    }
                                    TextView textView = new TextView(context);
                                    n9c.X(textView, l8c.g5, null);
                                    j19.x(textView, 1, 14.0f, 1, 1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((xo6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setOnClickListener(new pf(user, eVar, alertDialog$Builder, (byte) 0));
                                    SpannableString valueOf = SpannableString.valueOf(xo6.M0(2131747966, null).concat("  "));
                                    pr2 pr2Var = new pr2(R.drawable.attach_arrow_right, 0);
                                    pr2Var.n = 1;
                                    pr2Var.c(cn.M(10.0f));
                                    valueOf.setSpan(pr2Var, valueOf.length() - 1, valueOf.length(), 33);
                                    textView.setText(valueOf);
                                    boolean z = xo6.a0;
                                    frameLayout.addView(p5bVar, mgf.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 0.0f, z ? 76 : 21, 0.0f));
                                    boolean z2 = xo6.a0;
                                    frameLayout.addView(textView, mgf.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                    frameLayout.addView(ukVar, mgf.d(-2, -2.0f, (xo6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                    if (uwc.B(user)) {
                                        le0Var.p = 0.8f;
                                        le0Var.f(12);
                                        r5 = 0;
                                        yg0Var.m(null, null, le0Var, user);
                                    } else {
                                        r5 = 0;
                                        le0Var.p = 1.0f;
                                        eVar.getCurrentAccount();
                                        le0Var.q(user);
                                        yg0Var.g(user, le0Var);
                                    }
                                    byte b = 0;
                                    alertDialog$Builder.j(xo6.M0(2131744365, r5), new qf(runnable, b));
                                    alertDialog$Builder.g(xo6.M0(2131752532, r5), r5);
                                    eVar.showDialog(efVar, false, new rf(runnable2, b));
                                    ukVar.setText(cn.R2(xo6.M0(2131752839, r5), -1, 0, new sf(efVar, context, b), r5));
                                }

                                public static void n0(e eVar, String str, boolean z, boolean z2) {
                                    o0(eVar, str, z, true, z2, false, null, null, null);
                                }

                                public static fxd o(Activity activity, xs7 xs7Var, h8c h8cVar) {
                                    if (activity == null) {
                                        return null;
                                    }
                                    fxd fxdVar = new fxd(activity, h8cVar);
                                    Object obj = fxdVar.b;
                                    ((i01) obj).x0 = false;
                                    h68 h68Var = new h68(activity, h8cVar);
                                    h68Var.setTextOffset(cn.M(10.0f));
                                    h68Var.setItemCount(5);
                                    h68 h68Var2 = new h68(activity, h8cVar);
                                    h68Var2.setItemCount(5);
                                    h68Var2.setTextOffset(-cn.M(10.0f));
                                    h68 h68Var3 = new h68(activity, h8cVar);
                                    h68Var3.setItemCount(5);
                                    h68Var3.setTextOffset(-cn.M(24.0f));
                                    vj vjVar = new vj(activity, h68Var, h68Var2, h68Var3, (byte) 6);
                                    vjVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(activity);
                                    vjVar.addView(frameLayout, mgf.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(activity);
                                    textView.setText(xo6.M0(2131752055, null));
                                    rl4.w(textView, l8c.d5, h8cVar, 1, 20.0f);
                                    frameLayout.addView(textView, mgf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new s8((byte) 10));
                                    LinearLayout linearLayout = new LinearLayout(activity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    vjVar.addView(linearLayout, mgf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    System.currentTimeMillis();
                                    ac acVar = new ac(activity, (byte) 7);
                                    linearLayout.addView(h68Var, mgf.l(0.25f, 0, j38.s4));
                                    h68Var.setMinValue(1);
                                    h68Var.setMaxValue(31);
                                    h68Var.setWrapSelectorWheel(false);
                                    h68Var.setFormatter(new wh((byte) 12));
                                    mh mhVar = new mh(h68Var, h68Var2, h68Var3, (byte) 2);
                                    h68Var.setOnValueChangedListener(mhVar);
                                    h68Var2.setMinValue(0);
                                    h68Var2.setMaxValue(11);
                                    h68Var2.setWrapSelectorWheel(false);
                                    linearLayout.addView(h68Var2, mgf.l(0.5f, 0, j38.s4));
                                    h68Var2.setFormatter(new wh((byte) 13));
                                    h68Var2.setOnValueChangedListener(mhVar);
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.setTimeInMillis(1375315200000L);
                                    int i = calendar.get(1);
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i2 = calendar.get(1);
                                    h68Var3.setMinValue(i);
                                    h68Var3.setMaxValue(i2);
                                    h68Var3.setWrapSelectorWheel(false);
                                    h68Var3.setFormatter(new wh((byte) 14));
                                    linearLayout.addView(h68Var3, mgf.l(0.25f, 0, j38.s4));
                                    h68Var3.setOnValueChangedListener(mhVar);
                                    h68Var.setValue(31);
                                    h68Var2.setValue(12);
                                    h68Var3.setValue(i2);
                                    b(h68Var, h68Var2, h68Var3);
                                    acVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                                    acVar.setGravity(17);
                                    n9c.X(acVar, l8c.Bi, h8cVar);
                                    acVar.setTextSize(1, 14.0f);
                                    acVar.setTypeface(cn.o());
                                    acVar.setText(xo6.M0(2131748704, null));
                                    int M = cn.M(8.0f);
                                    int i3 = l8c.xi;
                                    int u0 = l8c.u0(i3, h8cVar);
                                    int i4 = l8c.zi;
                                    int u02 = l8c.u0(i4, h8cVar);
                                    l4a h0 = l8c.h0(M, M, M, M, u0, u02, u02);
                                    j9c M2 = n9c.M(i3);
                                    j9c M3 = n9c.M(i4);
                                    acVar.setBackground(h0);
                                    n9c.j(acVar, h0, M2, M3, h8cVar);
                                    vjVar.addView(acVar, mgf.t(-1, 48, 83, 16, 15, 16, 16));
                                    acVar.setOnClickListener(new sh(h68Var, h68Var2, h68Var3, calendar, xs7Var, fxdVar, (byte) 2));
                                    ((i01) obj).Q = vjVar;
                                    return fxdVar;
                                }

                                public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, l31 l31Var, TLRPC.WebPage webPage, h8c h8cVar) {
                                    if (eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    m0(eVar.getParentActivity(), str, z, z2, z3, z4, eVar instanceof yx1 ? ((yx1) eVar).D8 : 0L, l31Var, webPage, h8cVar);
                                }

                                public static void p(e eVar, TLRPC.User user, boolean z) {
                                    String M0;
                                    String a0;
                                    if (eVar.getParentActivity() == null || user == null || uwc.z(user) || hwc.h(eVar.getCurrentAccount()).e() == user.id) {
                                        return;
                                    }
                                    eVar.getCurrentAccount();
                                    Activity parentActivity = eVar.getParentActivity();
                                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                                    byte b = 0;
                                    if (z) {
                                        M0 = xo6.M0(2131743055, null);
                                        a0 = xo6.a0("VideoCallAlert", null, 2131743056, uwc.r(user));
                                    } else {
                                        M0 = xo6.M0(2131752574, null);
                                        a0 = xo6.a0("CallAlert", null, 2131752575, uwc.r(user));
                                    }
                                    qj qjVar = new qj(parentActivity);
                                    j38.i(qjVar);
                                    n9c.X(qjVar, l8c.d5, null);
                                    qjVar.setTextSize(1, 16.0f);
                                    qjVar.setGravity((xo6.a0 ? 5 : 3) | 48);
                                    qjVar.setText(cn.W2(a0));
                                    le0 le0Var = new le0((h8c) null);
                                    le0Var.s(cn.M(12.0f));
                                    le0Var.p = 1.0f;
                                    eVar.getCurrentAccount();
                                    le0Var.q(user);
                                    yg0 yg0Var = new yg0(parentActivity);
                                    yg0Var.setRoundRadius(cn.M(20.0f));
                                    yg0Var.g(user, le0Var);
                                    frameLayout.addView(yg0Var, mgf.d(40, 40.0f, (xo6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    TextView textView = new TextView(parentActivity);
                                    rl4.w(textView, l8c.y8, null, 1, 20.0f);
                                    textView.setLines(1);
                                    textView.setMaxLines(1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((xo6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setText(M0);
                                    boolean z2 = xo6.a0;
                                    frameLayout.addView(textView, mgf.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
                                    frameLayout.addView(qjVar, mgf.d(-2, -2.0f, (xo6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                                    alertDialog$Builder.n(frameLayout);
                                    alertDialog$Builder.j(xo6.M0(2131752577, null), new wi(eVar, user, z, b));
                                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                    eVar.showDialog(alertDialog$Builder.a);
                                }

                                public static void p0(Activity activity, int i, Runnable runnable, boolean z, h8c h8cVar) {
                                    ArrayList arrayList = new ArrayList();
                                    ArrayList arrayList2 = new ArrayList();
                                    int i2 = pq7.v1(i).l3;
                                    if ((i2 & 1) != 0) {
                                        y50.t(null, 2131748322, arrayList, 0, arrayList2);
                                    }
                                    if ((i2 & 2) != 0) {
                                        y50.t(null, 2131748324, arrayList, 1, arrayList2);
                                    }
                                    if ((i2 & 4) != 0) {
                                        y50.t(null, 2131748320, arrayList, 3, arrayList2);
                                    }
                                    arrayList.add(xo6.M0(2131748323, null));
                                    byte b = 2;
                                    arrayList2.add(2);
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, activity);
                                    alertDialog$Builder.a.V = xo6.M0(2131748321, null);
                                    LinearLayout linearLayout = new LinearLayout(activity);
                                    linearLayout.setOrientation(1);
                                    alertDialog$Builder.n(linearLayout);
                                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                        dk9 dk9Var = new dk9(activity, h8cVar);
                                        dk9Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                                        dk9Var.setTag(Integer.valueOf(i3));
                                        a(dk9Var, l8c.a7, l8c.y5, null);
                                        dk9Var.b((CharSequence) arrayList.get(i3), yxa.j0 == ((Integer) arrayList2.get(i3)).intValue());
                                        int i4 = l8c.c6;
                                        l4a d0 = l8c.d0(l8c.v0(null, i4, false), 2, -1);
                                        j9c M = n9c.M(i4);
                                        dk9Var.setBackground(d0);
                                        n9c.j(dk9Var, d0, null, M, null);
                                        linearLayout.addView(dk9Var);
                                        dk9Var.setOnClickListener(new b0(arrayList2, runnable, alertDialog$Builder, b));
                                    }
                                    if (!z) {
                                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                    }
                                    ef o = alertDialog$Builder.o();
                                    if (z) {
                                        o.setCanceledOnTouchOutside(false);
                                    }
                                }

                                /* JADX WARN: Code restructure failed: missing block: B:39:0x0180, code lost:
                                
                                    if (hh2.p0(r35) == false) goto L60;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:40:0x0198, code lost:
                                
                                    r8 = new jl2(1, r38, r6);
                                    r11[0] = r8;
                                    r8.setBackgroundDrawable(l8c.L0(false));
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:41:0x01a8, code lost:
                                
                                    if (r35 == null) goto L63;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:42:0x01aa, code lost:
                                
                                    r11[0].e(xo6.M0(2131751447, null), "", false, false, false);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:43:0x01dd, code lost:
                                
                                    r2 = r11[0];
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:44:0x01e3, code lost:
                                
                                    if (xo6.a0 == false) goto L67;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:45:0x01e5, code lost:
                                
                                    r4 = cn.M(16.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:47:0x01f0, code lost:
                                
                                    if (xo6.a0 == false) goto L72;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:48:0x01f2, code lost:
                                
                                    r5 = cn.M(8.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:50:0x01fd, code lost:
                                
                                    r2.setPadding(r4, 0, r5, 0);
                                    r15.addView(r11[0], mgf.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    r11[0].c(false, false);
                                    r11[0].setOnClickListener(new zf(r1, 2));
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:64:0x01f8, code lost:
                                
                                    r5 = cn.M(16.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:65:0x01ea, code lost:
                                
                                    r4 = cn.M(8.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:66:0x01bf, code lost:
                                
                                    r11[0].e(xo6.a0("DeleteMessagesOptionAlso", null, 2131751448, uwc.k(r34, true)), "", false, false, false);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:74:0x0196, code lost:
                                
                                    if (hh2.p0(r35) == false) goto L60;
                                 */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void q(e eVar, int i, TLRPC.User user, TLRPC.Chat chat, boolean z, vs7 vs7Var, h8c h8cVar) {
                                    boolean z2;
                                    if (eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    if (user == null && chat == null) {
                                        return;
                                    }
                                    int currentAccount = eVar.getCurrentAccount();
                                    Activity parentActivity = eVar.getParentActivity();
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, parentActivity);
                                    long e = hwc.h(currentAccount).e();
                                    jl2[] jl2VarArr = new jl2[1];
                                    oj ojVar = new oj(parentActivity);
                                    j38.i(ojVar);
                                    n9c.X(ojVar, l8c.d5, null);
                                    ojVar.setTextSize(1, 16.0f);
                                    ojVar.setGravity((xo6.a0 ? 5 : 3) | 48);
                                    pj pjVar = new pj(parentActivity, jl2VarArr);
                                    alertDialog$Builder.n(pjVar);
                                    TextView textView = new TextView(parentActivity);
                                    rl4.w(textView, l8c.y8, null, 1, 20.0f);
                                    textView.setLines(1);
                                    textView.setMaxLines(1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((xo6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    pjVar.addView(textView, mgf.d(-1, -2.0f, (xo6.a0 ? 5 : 3) | 48, 24.0f, 11.0f, 24.0f, 0.0f));
                                    pjVar.addView(ojVar, mgf.d(-2, -2.0f, (xo6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 18.0f));
                                    if (i == -1) {
                                        textView.setText(xo6.a0("ClearHistory", null, 2131752012, new Object[0]));
                                        if (user != null) {
                                            ojVar.setText(cn.W2(xo6.a0("AreYouSureClearHistoryWithUser", null, 2131754060, uwc.r(user))));
                                        } else if (z) {
                                            if (hh2.V(chat)) {
                                                ojVar.setText(cn.W2(xo6.a0("AreYouSureClearHistoryWithChannel", null, 2131754063, chat.title)));
                                                z2 = false;
                                            } else {
                                                ojVar.setText(cn.W2(xo6.a0("AreYouSureClearHistoryWithChat", null, 2131754062, chat.title)));
                                            }
                                        } else if (chat.megagroup) {
                                            ojVar.setText(xo6.M0(2131754065, null));
                                        } else {
                                            ojVar.setText(xo6.M0(2131754067, null));
                                        }
                                        z2 = false;
                                    } else {
                                        z2 = false;
                                        textView.setText(xo6.G(i, "DeleteDays", new Object[0]));
                                        ojVar.setText(xo6.M0(2131751458, null));
                                    }
                                    boolean[] zArr = new boolean[1];
                                    zArr[z2 ? 1 : 0] = z2;
                                    if (chat != null && z && hh2.t0(chat)) {
                                        zArr[z2 ? 1 : 0] = true;
                                    }
                                    if (user != null) {
                                        long j = user.id;
                                        if (j != e) {
                                            if (j != 489000) {
                                            }
                                        }
                                    }
                                    if (chat != null) {
                                        if (z) {
                                            if (!hh2.t0(chat)) {
                                                if (!hh2.V(chat)) {
                                                }
                                            }
                                        }
                                    }
                                    CharSequence M0 = xo6.M0(2131751521, null);
                                    if (chat != null && z && hh2.t0(chat) && !hh2.V(chat)) {
                                        M0 = xo6.M0(2131752014, null);
                                    }
                                    alertDialog$Builder.j(M0, new n(vs7Var, zArr, (byte) 10));
                                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                    ef efVar = alertDialog$Builder.a;
                                    eVar.showDialog(efVar);
                                    TextView textView2 = (TextView) efVar.d(-1);
                                    if (textView2 != null) {
                                        n9c.X(textView2, l8c.k7, null);
                                    }
                                }

                                public static void q0(int i, h8c h8cVar, e eVar) {
                                    if (i == 0 || eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, eVar.getParentActivity());
                                    String M0 = xo6.M0(2131743362, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    if (i == 1) {
                                        efVar.X = xo6.M0(2131751010, null);
                                    } else if (i == 2) {
                                        efVar.X = xo6.M0(2131751022, null);
                                    } else if (i == 3) {
                                        efVar.X = xo6.M0(2131751016, null);
                                    } else if (i == 4) {
                                        efVar.X = xo6.M0(2131751009, null);
                                    } else if (i == 5) {
                                        efVar.X = xo6.M0(2131751021, null);
                                    } else if (i == 6) {
                                        efVar.X = xo6.M0(2131751015, null);
                                    } else if (i == 7) {
                                        efVar.X = xo6.M0(2131751013, null);
                                    } else if (i == 8) {
                                        efVar.X = xo6.M0(2131751014, null);
                                    } else if (i == 9) {
                                        efVar.X = xo6.M0(2131751005, null);
                                    } else if (i == 10) {
                                        efVar.X = xo6.M0(2131751017, null);
                                    } else if (i == 11) {
                                        efVar.X = xo6.M0(2131751006, null);
                                    } else if (i == 12) {
                                        efVar.X = xo6.M0(2131751018, null);
                                    } else if (i == 13) {
                                        efVar.X = xo6.M0(2131751003, null);
                                    } else if (i == 14) {
                                        efVar.X = xo6.M0(2131751004, null);
                                    } else if (i == 15) {
                                        efVar.X = xo6.M0(2131751011, null);
                                    } else if (i == 16) {
                                        efVar.X = xo6.M0(2131751012, null);
                                    } else if (i == 17) {
                                        efVar.X = xo6.M0(2131751023, null);
                                    } else if (i == 18) {
                                        efVar.X = xo6.M0(2131751024, null);
                                    } else if (i == 19) {
                                        efVar.X = xo6.M0(2131751019, null);
                                    } else if (i == 20) {
                                        efVar.X = xo6.M0(2131751020, null);
                                    } else if (i == 21) {
                                        efVar.X = xo6.M0(2131751007, null);
                                    } else if (i == 22) {
                                        efVar.X = xo6.M0(2131751008, null);
                                    }
                                    alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                                    eVar.showDialog(efVar, true, null);
                                }

                                public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, vs7 vs7Var) {
                                    s(eVar, z, false, chat, user, z2, z3, z4, z5, vs7Var, eVar != null ? eVar.getResourceProvider() : null);
                                }

                                public static ef r0(e eVar, String str, String str2, h8c h8cVar) {
                                    if (eVar == null) {
                                        eVar = LaunchActivity.T();
                                    }
                                    if (str2 == null || eVar == null || eVar.getParentActivity() == null) {
                                        return null;
                                    }
                                    ef efVar = L(eVar.getParentActivity(), str, str2, null, null, h8cVar).a;
                                    eVar.showDialog(efVar);
                                    return efVar;
                                }

                                /* JADX WARN: Removed duplicated region for block: B:101:0x069e  */
                                /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
                                /* JADX WARN: Removed duplicated region for block: B:104:0x0609  */
                                /* JADX WARN: Removed duplicated region for block: B:133:0x0486  */
                                /* JADX WARN: Removed duplicated region for block: B:184:0x042a  */
                                /* JADX WARN: Removed duplicated region for block: B:205:0x030e  */
                                /* JADX WARN: Removed duplicated region for block: B:213:0x038f  */
                                /* JADX WARN: Removed duplicated region for block: B:216:0x03a0  */
                                /* JADX WARN: Removed duplicated region for block: B:220:0x03e2  */
                                /* JADX WARN: Removed duplicated region for block: B:222:0x03a9  */
                                /* JADX WARN: Removed duplicated region for block: B:223:0x0394  */
                                /* JADX WARN: Removed duplicated region for block: B:225:0x0345  */
                                /* JADX WARN: Removed duplicated region for block: B:236:0x03ef  */
                                /* JADX WARN: Removed duplicated region for block: B:90:0x03f4  */
                                /* JADX WARN: Removed duplicated region for block: B:94:0x0441  */
                                /* JADX WARN: Removed duplicated region for block: B:98:0x0601  */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void s(final e eVar, final boolean z, final boolean z2, final TLRPC.Chat chat, final TLRPC.User user, final boolean z3, final boolean z4, boolean z5, final boolean z6, final vs7 vs7Var, final h8c h8cVar) {
                                    long j;
                                    boolean z7;
                                    le0 le0Var;
                                    TLRPC.Chat chat2;
                                    jl2[] jl2VarArr;
                                    kj kjVar;
                                    ArrayList arrayList;
                                    ef efVar;
                                    le0 le0Var2;
                                    float f;
                                    float f2;
                                    boolean z8;
                                    le0 le0Var3;
                                    boolean z9;
                                    boolean z10;
                                    String str;
                                    CharSequence M0;
                                    TextView textView;
                                    if (eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    if (chat == null && user == null) {
                                        return;
                                    }
                                    final int currentAccount = eVar.getCurrentAccount();
                                    final Activity parentActivity = eVar.getParentActivity();
                                    final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, parentActivity);
                                    long e = hwc.h(currentAccount).e();
                                    jl2[] jl2VarArr2 = new jl2[1];
                                    kj kjVar2 = new kj(parentActivity);
                                    j38.i(kjVar2);
                                    n9c.X(kjVar2, l8c.d5, null);
                                    kjVar2.setTextSize(1, 16.0f);
                                    kjVar2.setGravity((xo6.a0 ? 5 : 3) | 48);
                                    if (!z6 && hh2.T(chat) && hh2.t0(chat)) {
                                        j = e;
                                        z7 = true;
                                    } else {
                                        j = e;
                                        z7 = false;
                                    }
                                    lj ljVar = new lj(parentActivity, jl2VarArr2);
                                    ef efVar2 = alertDialog$Builder.a;
                                    efVar2.K = (byte) 6;
                                    alertDialog$Builder.n(ljVar);
                                    le0 le0Var4 = new le0((h8c) null);
                                    le0Var4.s(cn.M(18.0f));
                                    yg0 yg0Var = new yg0(parentActivity);
                                    yg0Var.setRoundRadius(cn.M(15.0f));
                                    ljVar.addView(yg0Var, mgf.d(30, 30.0f, (xo6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    kp kpVar = new kp(parentActivity, false, false, false);
                                    n9c.U(kpVar, l8c.y8, null);
                                    kpVar.setTextSize(cn.M(20.0f));
                                    kpVar.setTypeface(cn.o());
                                    kpVar.setGravity((xo6.a0 ? 5 : 3) | 16);
                                    kpVar.setEllipsizeByGradient(true);
                                    final boolean z11 = z7;
                                    if (z) {
                                        if (z7) {
                                            kpVar.setText(xo6.M0(2131752011, null));
                                        } else {
                                            kpVar.setText(xo6.M0(2131752012, null));
                                        }
                                    } else if (chat == null) {
                                        kpVar.setText(xo6.M0(2131751476, null));
                                    } else if (hh2.Y(chat)) {
                                        kpVar.setText(xo6.M0(2131751857, null));
                                    } else if (!hh2.T(chat)) {
                                        kpVar.setText(xo6.M0(2131748627, null));
                                    } else if (chat.monoforum) {
                                        kpVar.setText(xo6.M0(2131748631, null));
                                    } else if (chat.megagroup) {
                                        kpVar.setText(xo6.M0(2131748627, null));
                                    } else {
                                        kpVar.setText(xo6.M0(2131748640, null));
                                    }
                                    boolean z12 = xo6.a0;
                                    ljVar.addView(kpVar, mgf.d(-1, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 22 : 65, 7.66f, z12 ? 65 : 22, 0.0f));
                                    ljVar.addView(kjVar2, mgf.d(-2, -2.0f, (xo6.a0 ? 5 : 3) | 48, 24.0f, 49.0f, 24.0f, 1.0f));
                                    if (hh2.p0(chat)) {
                                        le0Var = le0Var4;
                                        chat2 = eVar.getMessagesController().x1(chat.id);
                                    } else {
                                        le0Var = le0Var4;
                                        chat2 = null;
                                    }
                                    boolean z13 = !z3 && user != null && (user != null && !user.bot && (user.id > j ? 1 : (user.id == j ? 0 : -1)) != 0 && pq7.v1(currentAccount).a3) && (user != null ? pq7.v1(currentAccount).Z2 : pq7.v1(currentAccount).Y2) == Integer.MAX_VALUE;
                                    final boolean[] zArr = new boolean[1];
                                    if (user != null) {
                                        jl2VarArr = jl2VarArr2;
                                        kjVar = kjVar2;
                                        arrayList = (ArrayList) pq7.v1(currentAccount).X.f(user.id);
                                    } else {
                                        jl2VarArr = jl2VarArr2;
                                        kjVar = kjVar2;
                                        arrayList = null;
                                    }
                                    boolean z14 = (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((fi7) arrayList.get(0)).k == null || (!(((fi7) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionUserJoined) && !(((fi7) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionContactSignUp))) ? false : true;
                                    if (user != null) {
                                        f = 10.0f;
                                        if (user.bot) {
                                            le0Var2 = le0Var;
                                            f2 = 8.0f;
                                            if (user.id != 489000) {
                                                jl2 jl2Var = new jl2(1, h8cVar, parentActivity);
                                                jl2VarArr[0] = jl2Var;
                                                jl2Var.setBackground(l8c.L0(false));
                                                jl2VarArr[0].e(xo6.M0(2131753648, null), "", false, false, false);
                                                efVar = efVar2;
                                                jl2VarArr[0].setPadding(xo6.a0 ? cn.M(16.0f) : cn.M(8.0f), cn.M(10.0f), xo6.a0 ? cn.M(8.0f) : cn.M(16.0f), cn.M(10.0f));
                                                jl2 jl2Var2 = jl2VarArr[0];
                                                zArr[0] = true;
                                                jl2Var2.c(true, false);
                                                jl2VarArr[0].setMultiline(true);
                                                ljVar.addView(jl2VarArr[0], mgf.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                                jl2VarArr[0].setOnClickListener(new zf(zArr, (byte) 1));
                                                le0Var3 = le0Var2;
                                                z9 = false;
                                                if (user == null) {
                                                    le0 le0Var5 = le0Var3;
                                                    if (uwc.B(user)) {
                                                        le0Var5.p = 0.6f;
                                                        le0Var5.f(12);
                                                        yg0Var.m(null, null, le0Var5, user);
                                                    } else if (user.id == j) {
                                                        le0Var5.p = 0.6f;
                                                        le0Var5.f(1);
                                                        yg0Var.m(null, null, le0Var5, user);
                                                    } else {
                                                        le0Var5.p = 1.0f;
                                                        eVar.getCurrentAccount();
                                                        le0Var5.q(user);
                                                        yg0Var.g(user, le0Var5);
                                                    }
                                                } else {
                                                    le0 le0Var6 = le0Var3;
                                                    eVar.getCurrentAccount();
                                                    le0Var6.p(chat2 != null ? chat2 : chat);
                                                    yg0Var.g(chat2 != null ? chat2 : chat, le0Var6);
                                                }
                                                if (z2) {
                                                    kj kjVar3 = kjVar;
                                                    if (!z) {
                                                        str = null;
                                                        if (user != null) {
                                                            if (z3) {
                                                                kjVar3.setText(cn.W2(xo6.a0(null, null, 2131754040, uwc.r(user))));
                                                            } else if (user.id == j) {
                                                                kjVar3.setText(cn.W2(xo6.M0(2131754043, null)));
                                                                str = null;
                                                            } else if (!user.bot || user.support) {
                                                                str = null;
                                                                kjVar3.setText(cn.W2(xo6.a0(null, null, 2131754039, uwc.r(user))));
                                                            } else {
                                                                str = null;
                                                                kjVar3.setText(cn.W2(xo6.a0(null, null, 2131754041, uwc.r(user))));
                                                            }
                                                        } else if (hh2.T(chat)) {
                                                            String a0 = chat2 != null ? xo6.a0(null, null, 2131747977, chat2.title) : chat.title;
                                                            if (chat.megagroup) {
                                                                kjVar3.setText(cn.W2(xo6.a0(null, null, 2131748279, a0)));
                                                            } else {
                                                                kjVar3.setText(cn.W2(xo6.a0(null, null, 2131752320, a0)));
                                                            }
                                                        } else {
                                                            kjVar3.setText(cn.W2(xo6.a0(null, null, 2131754057, chat.title)));
                                                        }
                                                    } else if (user == null) {
                                                        String a02 = chat2 != null ? xo6.a0(null, null, 2131747977, chat2.title) : chat.title;
                                                        if (!hh2.T(chat) || (chat.megagroup && !hh2.t0(chat))) {
                                                            str = null;
                                                            kjVar3.setText(cn.W2(xo6.a0(null, null, 2131754062, a02)));
                                                        } else if (chat.megagroup) {
                                                            str = null;
                                                            kjVar3.setText(xo6.M0(2131754065, null));
                                                        } else {
                                                            str = null;
                                                            kjVar3.setText(xo6.M0(2131754067, null));
                                                        }
                                                    } else if (z3) {
                                                        str = null;
                                                        kjVar3.setText(cn.W2(xo6.a0(null, null, 2131754061, uwc.r(user))));
                                                    } else {
                                                        str = null;
                                                        if (user.id == j) {
                                                            kjVar3.setText(cn.W2(xo6.M0(2131754064, null)));
                                                        } else {
                                                            kjVar3.setText(cn.W2(xo6.a0(null, null, 2131754060, uwc.r(user))));
                                                        }
                                                    }
                                                } else if (uwc.D(user)) {
                                                    str = null;
                                                    kjVar.setText(cn.W2(xo6.M0(2131751504, null)));
                                                } else {
                                                    kj kjVar4 = kjVar;
                                                    str = null;
                                                    if (chat == null || !hh2.V(chat)) {
                                                        kjVar4.setText(cn.W2(xo6.M0(2131751508, null)));
                                                        str = null;
                                                    } else {
                                                        kjVar4.setText(cn.W2(xo6.M0(2131751507, null)));
                                                    }
                                                }
                                                if (!z2) {
                                                    M0 = xo6.M0(2131751513, str);
                                                } else if (z) {
                                                    M0 = z11 ? xo6.M0(2131752011, str) : xo6.M0(2131752013, str);
                                                } else if (z9 && zArr[0]) {
                                                    M0 = xo6.M0(hh2.V(chat) ? 2131752355 : 2131751453, str);
                                                } else {
                                                    M0 = hh2.T(chat) ? chat.monoforum ? xo6.M0(2131748631, str) : chat.megagroup ? xo6.M0(2131748626, str) : xo6.M0(2131748638, str) : xo6.M0(2131751476, str);
                                                }
                                                ef efVar3 = efVar;
                                                alertDialog$Builder.j(M0, new we() { // from class: hi
                                                    @Override // we
                                                    public final void y(ef efVar4, int i) {
                                                        boolean z15 = z11;
                                                        boolean z16 = z2;
                                                        final boolean[] zArr2 = zArr;
                                                        final vs7 vs7Var2 = vs7Var;
                                                        boolean z17 = true;
                                                        if (!z15 && !z16 && !z3) {
                                                            final TLRPC.User user2 = user;
                                                            boolean D = uwc.D(user2);
                                                            final e eVar2 = eVar;
                                                            final boolean z18 = z;
                                                            final TLRPC.Chat chat3 = chat;
                                                            final boolean z19 = z4;
                                                            final boolean z20 = z6;
                                                            final h8c h8cVar2 = h8cVar;
                                                            if (D) {
                                                                el.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, vs7Var2, h8cVar2);
                                                                return;
                                                            }
                                                            if (user2 != null && zArr2[0]) {
                                                                et7 a03 = et7.a0(eVar2.getCurrentAccount());
                                                                a03.a.b(new gs7(a03, user2.id, new xs7() { // from class: bg
                                                                    @Override // xs7
                                                                    public final void a(int i2) {
                                                                        boolean[] zArr3 = zArr2;
                                                                        vs7 vs7Var3 = vs7Var2;
                                                                        if (i2 < 50) {
                                                                            vs7Var3.p(zArr3[0]);
                                                                        } else {
                                                                            el.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, vs7Var3, h8cVar2);
                                                                        }
                                                                    }
                                                                }, (byte) 0));
                                                                return;
                                                            }
                                                            if (hh2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                                l31 h = alertDialog$Builder.a.h(-1, true, true);
                                                                h.d();
                                                                TLMethod_messages_getFutureChatCreatorAfterLeave tLMethod_messages_getFutureChatCreatorAfterLeave = new TLMethod_messages_getFutureChatCreatorAfterLeave();
                                                                tLMethod_messages_getFutureChatCreatorAfterLeave.peer = pq7.o1(chat3);
                                                                int i2 = currentAccount;
                                                                ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_messages_getFutureChatCreatorAfterLeave, new oc((byte) 0), new cg(h, vs7Var2, z16, zArr2, eVar2, chat3, parentActivity, i2, h8cVar2));
                                                                return;
                                                            }
                                                            vs7Var2 = vs7Var2;
                                                        }
                                                        if (!z16 && !zArr2[0]) {
                                                            z17 = false;
                                                        }
                                                        vs7Var2.p(z17);
                                                    }
                                                });
                                                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                                eVar.showDialog(efVar3);
                                                textView = (TextView) efVar3.d(-1);
                                                if (textView == null) {
                                                    n9c.X(textView, l8c.k7, null);
                                                    return;
                                                }
                                                return;
                                            }
                                            efVar = efVar2;
                                            if (!z2 || (((!z3 || z) && !z13) || uwc.z(user) || z14)) {
                                                z8 = (z4 || z || chat == null || !chat.creator) ? false : true;
                                                if (!z8) {
                                                    le0Var3 = le0Var2;
                                                    z9 = z8;
                                                    if (user == null) {
                                                    }
                                                    if (z2) {
                                                    }
                                                    if (!z2) {
                                                    }
                                                    ef efVar32 = efVar;
                                                    alertDialog$Builder.j(M0, new we() { // from class: hi
                                                        @Override // we
                                                        public final void y(ef efVar4, int i) {
                                                            boolean z15 = z11;
                                                            boolean z16 = z2;
                                                            final boolean[] zArr2 = zArr;
                                                            final vs7 vs7Var2 = vs7Var;
                                                            boolean z17 = true;
                                                            if (!z15 && !z16 && !z3) {
                                                                final TLRPC.User user2 = user;
                                                                boolean D = uwc.D(user2);
                                                                final e eVar2 = eVar;
                                                                final boolean z18 = z;
                                                                final TLRPC.Chat chat3 = chat;
                                                                final boolean z19 = z4;
                                                                final boolean z20 = z6;
                                                                final h8c h8cVar2 = h8cVar;
                                                                if (D) {
                                                                    el.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, vs7Var2, h8cVar2);
                                                                    return;
                                                                }
                                                                if (user2 != null && zArr2[0]) {
                                                                    et7 a03 = et7.a0(eVar2.getCurrentAccount());
                                                                    a03.a.b(new gs7(a03, user2.id, new xs7() { // from class: bg
                                                                        @Override // xs7
                                                                        public final void a(int i2) {
                                                                            boolean[] zArr3 = zArr2;
                                                                            vs7 vs7Var3 = vs7Var2;
                                                                            if (i2 < 50) {
                                                                                vs7Var3.p(zArr3[0]);
                                                                            } else {
                                                                                el.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, vs7Var3, h8cVar2);
                                                                            }
                                                                        }
                                                                    }, (byte) 0));
                                                                    return;
                                                                }
                                                                if (hh2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                                    l31 h = alertDialog$Builder.a.h(-1, true, true);
                                                                    h.d();
                                                                    TLMethod_messages_getFutureChatCreatorAfterLeave tLMethod_messages_getFutureChatCreatorAfterLeave = new TLMethod_messages_getFutureChatCreatorAfterLeave();
                                                                    tLMethod_messages_getFutureChatCreatorAfterLeave.peer = pq7.o1(chat3);
                                                                    int i2 = currentAccount;
                                                                    ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_messages_getFutureChatCreatorAfterLeave, new oc((byte) 0), new cg(h, vs7Var2, z16, zArr2, eVar2, chat3, parentActivity, i2, h8cVar2));
                                                                    return;
                                                                }
                                                                vs7Var2 = vs7Var2;
                                                            }
                                                            if (!z16 && !zArr2[0]) {
                                                                z17 = false;
                                                            }
                                                            vs7Var2.p(z17);
                                                        }
                                                    });
                                                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                                    eVar.showDialog(efVar32);
                                                    textView = (TextView) efVar32.d(-1);
                                                    if (textView == null) {
                                                    }
                                                }
                                            } else {
                                                z8 = false;
                                            }
                                            jl2 jl2Var3 = new jl2(1, h8cVar, parentActivity);
                                            jl2VarArr[0] = jl2Var3;
                                            jl2Var3.setBackground(l8c.L0(false));
                                            if (!z8) {
                                                if (!hh2.T(chat) || chat.megagroup) {
                                                    jl2VarArr[0].e(xo6.M0(2131751459, null), "", false, false, false);
                                                } else {
                                                    jl2VarArr[0].e(xo6.M0(2131751480, null), "", false, false, false);
                                                }
                                                z10 = true;
                                            } else if (z) {
                                                z10 = true;
                                                jl2VarArr[0].e(xo6.a0(null, null, 2131752003, uwc.k(user, true)), "", false, false, false);
                                            } else {
                                                z10 = true;
                                                jl2VarArr[0].e(xo6.a0(null, null, 2131751448, uwc.k(user, true)), "", false, false, false);
                                            }
                                            jl2VarArr[0].setMultiline(z10);
                                            le0Var3 = le0Var2;
                                            jl2VarArr[0].setPadding(!xo6.a0 ? cn.M(16.0f) : cn.M(f2), cn.M(f), !xo6.a0 ? cn.M(f2) : cn.M(16.0f), cn.M(f));
                                            ljVar.addView(jl2VarArr[0], mgf.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                            gi giVar = new gi(z8, chat, alertDialog$Builder, zArr);
                                            jl2VarArr[0].setOnClickListener(new s(zArr, giVar, (byte) 15));
                                            if (z5) {
                                                jl2 jl2Var4 = jl2VarArr[0];
                                                zArr[0] = true;
                                                jl2Var4.c(true, false);
                                                giVar.run();
                                            }
                                            z9 = z8;
                                            if (user == null) {
                                            }
                                            if (z2) {
                                            }
                                            if (!z2) {
                                            }
                                            ef efVar322 = efVar;
                                            alertDialog$Builder.j(M0, new we() { // from class: hi
                                                @Override // we
                                                public final void y(ef efVar4, int i) {
                                                    boolean z15 = z11;
                                                    boolean z16 = z2;
                                                    final boolean[] zArr2 = zArr;
                                                    final vs7 vs7Var2 = vs7Var;
                                                    boolean z17 = true;
                                                    if (!z15 && !z16 && !z3) {
                                                        final TLRPC.User user2 = user;
                                                        boolean D = uwc.D(user2);
                                                        final e eVar2 = eVar;
                                                        final boolean z18 = z;
                                                        final TLRPC.Chat chat3 = chat;
                                                        final boolean z19 = z4;
                                                        final boolean z20 = z6;
                                                        final h8c h8cVar2 = h8cVar;
                                                        if (D) {
                                                            el.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, vs7Var2, h8cVar2);
                                                            return;
                                                        }
                                                        if (user2 != null && zArr2[0]) {
                                                            et7 a03 = et7.a0(eVar2.getCurrentAccount());
                                                            a03.a.b(new gs7(a03, user2.id, new xs7() { // from class: bg
                                                                @Override // xs7
                                                                public final void a(int i2) {
                                                                    boolean[] zArr3 = zArr2;
                                                                    vs7 vs7Var3 = vs7Var2;
                                                                    if (i2 < 50) {
                                                                        vs7Var3.p(zArr3[0]);
                                                                    } else {
                                                                        el.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, vs7Var3, h8cVar2);
                                                                    }
                                                                }
                                                            }, (byte) 0));
                                                            return;
                                                        }
                                                        if (hh2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                            l31 h = alertDialog$Builder.a.h(-1, true, true);
                                                            h.d();
                                                            TLMethod_messages_getFutureChatCreatorAfterLeave tLMethod_messages_getFutureChatCreatorAfterLeave = new TLMethod_messages_getFutureChatCreatorAfterLeave();
                                                            tLMethod_messages_getFutureChatCreatorAfterLeave.peer = pq7.o1(chat3);
                                                            int i2 = currentAccount;
                                                            ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_messages_getFutureChatCreatorAfterLeave, new oc((byte) 0), new cg(h, vs7Var2, z16, zArr2, eVar2, chat3, parentActivity, i2, h8cVar2));
                                                            return;
                                                        }
                                                        vs7Var2 = vs7Var2;
                                                    }
                                                    if (!z16 && !zArr2[0]) {
                                                        z17 = false;
                                                    }
                                                    vs7Var2.p(z17);
                                                }
                                            });
                                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                            eVar.showDialog(efVar322);
                                            textView = (TextView) efVar322.d(-1);
                                            if (textView == null) {
                                            }
                                        } else {
                                            efVar = efVar2;
                                            le0Var2 = le0Var;
                                        }
                                    } else {
                                        efVar = efVar2;
                                        le0Var2 = le0Var;
                                        f = 10.0f;
                                    }
                                    f2 = 8.0f;
                                    if (z2) {
                                    }
                                    if (z4) {
                                    }
                                    if (!z8) {
                                    }
                                    jl2 jl2Var32 = new jl2(1, h8cVar, parentActivity);
                                    jl2VarArr[0] = jl2Var32;
                                    jl2Var32.setBackground(l8c.L0(false));
                                    if (!z8) {
                                    }
                                    jl2VarArr[0].setMultiline(z10);
                                    le0Var3 = le0Var2;
                                    jl2VarArr[0].setPadding(!xo6.a0 ? cn.M(16.0f) : cn.M(f2), cn.M(f), !xo6.a0 ? cn.M(f2) : cn.M(16.0f), cn.M(f));
                                    ljVar.addView(jl2VarArr[0], mgf.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    gi giVar2 = new gi(z8, chat, alertDialog$Builder, zArr);
                                    jl2VarArr[0].setOnClickListener(new s(zArr, giVar2, (byte) 15));
                                    if (z5) {
                                    }
                                    z9 = z8;
                                    if (user == null) {
                                    }
                                    if (z2) {
                                    }
                                    if (!z2) {
                                    }
                                    ef efVar3222 = efVar;
                                    alertDialog$Builder.j(M0, new we() { // from class: hi
                                        @Override // we
                                        public final void y(ef efVar4, int i) {
                                            boolean z15 = z11;
                                            boolean z16 = z2;
                                            final boolean[] zArr2 = zArr;
                                            final vs7 vs7Var2 = vs7Var;
                                            boolean z17 = true;
                                            if (!z15 && !z16 && !z3) {
                                                final TLRPC.User user2 = user;
                                                boolean D = uwc.D(user2);
                                                final e eVar2 = eVar;
                                                final boolean z18 = z;
                                                final TLRPC.Chat chat3 = chat;
                                                final boolean z19 = z4;
                                                final boolean z20 = z6;
                                                final h8c h8cVar2 = h8cVar;
                                                if (D) {
                                                    el.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, vs7Var2, h8cVar2);
                                                    return;
                                                }
                                                if (user2 != null && zArr2[0]) {
                                                    et7 a03 = et7.a0(eVar2.getCurrentAccount());
                                                    a03.a.b(new gs7(a03, user2.id, new xs7() { // from class: bg
                                                        @Override // xs7
                                                        public final void a(int i2) {
                                                            boolean[] zArr3 = zArr2;
                                                            vs7 vs7Var3 = vs7Var2;
                                                            if (i2 < 50) {
                                                                vs7Var3.p(zArr3[0]);
                                                            } else {
                                                                el.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, vs7Var3, h8cVar2);
                                                            }
                                                        }
                                                    }, (byte) 0));
                                                    return;
                                                }
                                                if (hh2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                    l31 h = alertDialog$Builder.a.h(-1, true, true);
                                                    h.d();
                                                    TLMethod_messages_getFutureChatCreatorAfterLeave tLMethod_messages_getFutureChatCreatorAfterLeave = new TLMethod_messages_getFutureChatCreatorAfterLeave();
                                                    tLMethod_messages_getFutureChatCreatorAfterLeave.peer = pq7.o1(chat3);
                                                    int i2 = currentAccount;
                                                    ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_messages_getFutureChatCreatorAfterLeave, new oc((byte) 0), new cg(h, vs7Var2, z16, zArr2, eVar2, chat3, parentActivity, i2, h8cVar2));
                                                    return;
                                                }
                                                vs7Var2 = vs7Var2;
                                            }
                                            if (!z16 && !zArr2[0]) {
                                                z17 = false;
                                            }
                                            vs7Var2.p(z17);
                                        }
                                    });
                                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                    eVar.showDialog(efVar3222);
                                    textView = (TextView) efVar3222.d(-1);
                                    if (textView == null) {
                                    }
                                }

                                public static ef s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
                                    TextView textView;
                                    ef M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
                                    eVar.showDialog(M);
                                    if (z && (textView = (TextView) M.d(-1)) != null) {
                                        n9c.X(textView, l8c.k7, null);
                                    }
                                    return M;
                                }

                                public static ef t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, h8c h8cVar) {
                                    int i2;
                                    SharedPreferences sharedPreferences = pq7.v1(hwc.w0).c4;
                                    final String p = h58.p(j, j2, false);
                                    if (j != 0) {
                                        StringBuilder sb = new StringBuilder("color_");
                                        sb.append(p);
                                        i2 = sharedPreferences.contains(sb.toString()) ? yz6.f("color_", p, sharedPreferences, -16776961) : km3.y(j) ? sharedPreferences.getInt("GroupLed", -16776961) : sharedPreferences.getInt("MessagesLed", -16776961);
                                    } else {
                                        i2 = i == 1 ? sharedPreferences.getInt("MessagesLed", -16776961) : i == 0 ? sharedPreferences.getInt("GroupLed", -16776961) : i == 3 ? sharedPreferences.getInt("StoriesLed", -16776961) : (i == 5 || i == 4) ? sharedPreferences.getInt("ReactionsLed", -16776961) : sharedPreferences.getInt("ChannelLed", -16776961);
                                    }
                                    LinearLayout m = rl4.m(activity, 1);
                                    String[] strArr = {xo6.M0(2131751935, null), xo6.M0(2131751940, null), xo6.M0(2131751929, null), xo6.M0(2131751941, null), xo6.M0(2131751942, null), xo6.M0(2131751943, null), xo6.M0(2131751931, null), xo6.M0(2131751936, null), xo6.M0(2131751930, null)};
                                    final int[] iArr = {i2};
                                    for (int i3 = 0; i3 < 9; i3++) {
                                        dk9 dk9Var = new dk9(activity, h8cVar);
                                        dk9Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                                        dk9Var.setTag(Integer.valueOf(i3));
                                        int i4 = i5c.e[i3];
                                        dk9Var.a(i4, i4);
                                        dk9Var.b(strArr[i3], i2 == i5c.f[i3]);
                                        m.addView(dk9Var);
                                        dk9Var.setOnClickListener(new ih(m, iArr));
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, activity);
                                    String M0 = xo6.M0(2131748625, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    alertDialog$Builder.n(m);
                                    alertDialog$Builder.j(xo6.M0(2131745103, null), new we() { // from class: jh
                                        @Override // we
                                        public final void y(ef efVar2, int i5) {
                                            SharedPreferences.Editor edit = pq7.v1(hwc.w0).c4.edit();
                                            long j3 = j;
                                            int[] iArr2 = iArr;
                                            if (j3 != 0) {
                                                edit.putInt(y50.i("color_", p), iArr2[0]);
                                                h58.n(hwc.w0).f(j3, j2);
                                            } else {
                                                int i6 = i;
                                                if (i6 == 1) {
                                                    edit.putInt("MessagesLed", iArr2[0]);
                                                } else if (i6 == 0) {
                                                    edit.putInt("GroupLed", iArr2[0]);
                                                } else if (i6 == 3) {
                                                    edit.putInt("StoriesLed", iArr2[0]);
                                                } else if (i6 == 5 || i6 == 4) {
                                                    edit.putInt("ReactionLed", iArr2[0]);
                                                } else {
                                                    edit.putInt("ChannelLed", iArr2[0]);
                                                }
                                                h58.n(hwc.w0).g(i6);
                                            }
                                            edit.commit();
                                            runnable.run();
                                        }
                                    });
                                    alertDialog$Builder.h(xo6.M0(2131748624, null), new gh(j, i, (Object) runnable, (byte) 1));
                                    if (j != 0) {
                                        alertDialog$Builder.g(xo6.M0(2131751523, null), new n(p, runnable, (byte) 5));
                                    }
                                    return efVar;
                                }

                                public static void t0(String str, e eVar) {
                                    if (str == null) {
                                        return;
                                    }
                                    Toast.makeText((eVar == null || eVar.getParentActivity() == null) ? a.b : eVar.getParentActivity(), str, 1).show();
                                }

                                public static void u(e eVar, String str, String str2, String str3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                    String M0 = xo6.M0(2131751711, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    efVar.X = xo6.a0("ContactNotRegistered", null, 2131751712, j03.m(0, str, str2));
                                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(xo6.M0(2131748813, null), new vg((byte) 0, str3, eVar));
                                    eVar.showDialog(efVar);
                                }

                                public static ef u0(Context context, String str, boolean z) {
                                    if (context == null || str == null) {
                                        return null;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    String M0 = xo6.M0(R.string.AppName, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    efVar.X = str;
                                    alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                                    if (z) {
                                        alertDialog$Builder.g(xo6.M0(2131743267, null), new li(context, (byte) 1));
                                    }
                                    return alertDialog$Builder.o();
                                }

                                public static AlertDialog$Builder v(Activity activity, final xs7 xs7Var) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                    int i = l8c.F5;
                                    final byte b = 0;
                                    alertDialog$Builder.l(R.raw.permission_request_contacts, 72, l8c.v0(null, i, false), null);
                                    alertDialog$Builder.m(i, null);
                                    alertDialog$Builder.a.X = cn.W2(xo6.M0(2131751697, null));
                                    alertDialog$Builder.j(xo6.M0(2131751696, null), new we() { // from class: qi
                                        @Override // we
                                        public final void y(ef efVar, int i2) {
                                            byte b2 = b;
                                            xs7 xs7Var2 = xs7Var;
                                            switch (b2) {
                                                case 0:
                                                    xs7Var2.a(1);
                                                    break;
                                                default:
                                                    xs7Var2.a(0);
                                                    break;
                                            }
                                        }
                                    });
                                    final byte b2 = 1;
                                    alertDialog$Builder.g(xo6.M0(2131751695, null), new we() { // from class: qi
                                        @Override // we
                                        public final void y(ef efVar, int i2) {
                                            byte b22 = b2;
                                            xs7 xs7Var2 = xs7Var;
                                            switch (b22) {
                                                case 0:
                                                    xs7Var2.a(1);
                                                    break;
                                                default:
                                                    xs7Var2.a(0);
                                                    break;
                                            }
                                        }
                                    });
                                    return alertDialog$Builder;
                                }

                                public static void v0(h68 h68Var, h68 h68Var2, h68 h68Var3) {
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.set(2, h68Var2.getValue());
                                    calendar.set(1, h68Var3.getValue());
                                    h68Var.setMinValue(1);
                                    h68Var.setMaxValue(calendar.getActualMaximum(5));
                                }

                                public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, xg xgVar) {
                                    if (context == null) {
                                        return null;
                                    }
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    final h68 h68Var = new h68(context, null);
                                    final h68 h68Var2 = new h68(context, null);
                                    final h68 h68Var3 = new h68(context, null);
                                    linearLayout.addView(h68Var2, mgf.l(0.3f, 0, -2));
                                    final byte b = 0;
                                    h68Var2.setOnScrollListener(new e68() { // from class: lh
                                        @Override // e68
                                        public final void b(int i7) {
                                            byte b2 = b;
                                            h68 h68Var4 = h68Var3;
                                            h68 h68Var5 = h68Var;
                                            h68 h68Var6 = h68Var2;
                                            boolean z2 = z;
                                            switch (b2) {
                                                case 0:
                                                    if (z2 && i7 == 0) {
                                                        el.d(h68Var6, h68Var5, h68Var4);
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (z2 && i7 == 0) {
                                                        el.d(h68Var6, h68Var5, h68Var4);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (z2 && i7 == 0) {
                                                        el.d(h68Var6, h68Var5, h68Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    h68Var.setMinValue(0);
                                    h68Var.setMaxValue(11);
                                    linearLayout.addView(h68Var, mgf.l(0.3f, 0, -2));
                                    h68Var.setFormatter(new te3((byte) 23));
                                    h68Var.setOnValueChangedListener(new mh(h68Var2, h68Var, h68Var3, (byte) 0));
                                    final byte b2 = 1;
                                    h68Var.setOnScrollListener(new e68() { // from class: lh
                                        @Override // e68
                                        public final void b(int i7) {
                                            byte b22 = b2;
                                            h68 h68Var4 = h68Var3;
                                            h68 h68Var5 = h68Var;
                                            h68 h68Var6 = h68Var2;
                                            boolean z2 = z;
                                            switch (b22) {
                                                case 0:
                                                    if (z2 && i7 == 0) {
                                                        el.d(h68Var6, h68Var5, h68Var4);
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (z2 && i7 == 0) {
                                                        el.d(h68Var6, h68Var5, h68Var4);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (z2 && i7 == 0) {
                                                        el.d(h68Var6, h68Var5, h68Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i7 = calendar.get(1);
                                    h68Var3.setMinValue(i + i7);
                                    h68Var3.setMaxValue(i2 + i7);
                                    h68Var3.setValue(i7 + i3);
                                    linearLayout.addView(h68Var3, mgf.l(0.4f, 0, -2));
                                    h68Var3.setOnValueChangedListener(new mh(h68Var2, h68Var, h68Var3, (byte) 1));
                                    final byte b3 = 2;
                                    h68Var3.setOnScrollListener(new e68() { // from class: lh
                                        @Override // e68
                                        public final void b(int i72) {
                                            byte b22 = b3;
                                            h68 h68Var4 = h68Var3;
                                            h68 h68Var5 = h68Var;
                                            h68 h68Var6 = h68Var2;
                                            boolean z2 = z;
                                            switch (b22) {
                                                case 0:
                                                    if (z2 && i72 == 0) {
                                                        el.d(h68Var6, h68Var5, h68Var4);
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (z2 && i72 == 0) {
                                                        el.d(h68Var6, h68Var5, h68Var4);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (z2 && i72 == 0) {
                                                        el.d(h68Var6, h68Var5, h68Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    v0(h68Var2, h68Var, h68Var3);
                                    if (z) {
                                        d(h68Var2, h68Var, h68Var3);
                                    }
                                    if (i4 != -1) {
                                        h68Var2.setValue(i4);
                                        h68Var.setValue(i5);
                                        h68Var3.setValue(i6);
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    alertDialog$Builder.a.V = str;
                                    alertDialog$Builder.n(linearLayout);
                                    alertDialog$Builder.j(xo6.M0(2131745103, null), new nh(z, h68Var2, h68Var, h68Var3, xgVar));
                                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                    return alertDialog$Builder;
                                }

                                public static void x(Context context, String str, String str2, long j, cl clVar) {
                                    Object obj;
                                    int i;
                                    if (context == null) {
                                        return;
                                    }
                                    int v0 = l8c.v0(null, l8c.d5, false);
                                    int v02 = l8c.v0(null, l8c.b5, false);
                                    l8c.v0(null, l8c.sj, false);
                                    l8c.v0(null, l8c.wj, false);
                                    l8c.v0(null, l8c.y8, false);
                                    l8c.v0(null, l8c.A8, false);
                                    l8c.v0(null, l8c.c6, false);
                                    int v03 = l8c.v0(null, l8c.Bi, false);
                                    int v04 = l8c.v0(null, l8c.xi, false);
                                    int v05 = l8c.v0(null, l8c.zi, false);
                                    fxd fxdVar = new fxd(context, (h8c) null);
                                    Object obj2 = fxdVar.b;
                                    ((i01) obj2).x0 = false;
                                    h68 h68Var = new h68(context, null);
                                    h68Var.setTextColor(v0);
                                    h68Var.setTextOffset(cn.M(10.0f));
                                    h68Var.setItemCount(5);
                                    ak akVar = new ak(context, null);
                                    akVar.setItemCount(5);
                                    akVar.setTextColor(v0);
                                    akVar.setTextOffset(-cn.M(10.0f));
                                    ck ckVar = new ck(context, null);
                                    ckVar.setItemCount(5);
                                    ckVar.setTextColor(v0);
                                    ckVar.setTextOffset(-cn.M(34.0f));
                                    vj vjVar = new vj(context, h68Var, akVar, ckVar, (byte) 2);
                                    vjVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    vjVar.addView(frameLayout, mgf.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(context);
                                    textView.setText(str);
                                    textView.setTextColor(v0);
                                    textView.setTextSize(1, 20.0f);
                                    textView.setTypeface(cn.o());
                                    frameLayout.addView(textView, mgf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new s8((byte) 4));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    vjVar.addView(linearLayout, mgf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    Calendar calendar = Calendar.getInstance();
                                    ac acVar = new ac(context, (byte) 2);
                                    linearLayout.addView(h68Var, mgf.l(0.5f, 0, j38.s4));
                                    h68Var.setMinValue(0);
                                    h68Var.setMaxValue(365);
                                    h68Var.setWrapSelectorWheel(false);
                                    h68Var.setFormatter(new te3((byte) 26));
                                    eg egVar = new eg((Object) h68Var, (Object) akVar, (Object) ckVar, (byte) 1);
                                    h68Var.setOnValueChangedListener(egVar);
                                    akVar.setMinValue(0);
                                    akVar.setMaxValue(23);
                                    linearLayout.addView(akVar, mgf.l(0.2f, 0, j38.s4));
                                    akVar.setFormatter(new te3((byte) 27));
                                    akVar.setOnValueChangedListener(egVar);
                                    ckVar.setMinValue(0);
                                    ckVar.setMaxValue(59);
                                    ckVar.setValue(0);
                                    ckVar.setFormatter(new te3((byte) 28));
                                    linearLayout.addView(ckVar, mgf.l(0.3f, 0, j38.s4));
                                    ckVar.setOnValueChangedListener(egVar);
                                    if (j <= 0 || j == 2147483646) {
                                        obj = obj2;
                                        i = v04;
                                    } else {
                                        long j2 = 1000 * j;
                                        obj = obj2;
                                        calendar.setTimeInMillis(System.currentTimeMillis());
                                        calendar.set(12, 0);
                                        calendar.set(13, 0);
                                        calendar.set(14, 0);
                                        calendar.set(11, 0);
                                        i = v04;
                                        int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                                        calendar.setTimeInMillis(j2);
                                        if (timeInMillis >= 0) {
                                            ckVar.setValue(calendar.get(12));
                                            akVar.setValue(calendar.get(11));
                                            h68Var.setValue(timeInMillis);
                                        }
                                    }
                                    g(null, null, 0L, 0L, 0, h68Var, akVar, ckVar);
                                    acVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                                    acVar.setGravity(17);
                                    acVar.setTextColor(v03);
                                    acVar.setTextSize(1, 14.0f);
                                    acVar.setTypeface(cn.o());
                                    int M = cn.M(8.0f);
                                    acVar.setBackgroundDrawable(l8c.h0(M, M, M, M, i, v05, v05));
                                    acVar.setText(str2);
                                    vjVar.addView(acVar, mgf.t(-1, 48, 83, 16, 15, 16, 16));
                                    acVar.setOnClickListener(new sh(h68Var, akVar, ckVar, calendar, clVar, fxdVar, (byte) 0));
                                    i01 i01Var = (i01) obj;
                                    i01Var.Q = vjVar;
                                    i01Var.show();
                                    i01Var.o0(v02);
                                    i01Var.F(v02);
                                }

                                /* JADX WARN: Code restructure failed: missing block: B:415:0x0205, code lost:
                                
                                    if (java.lang.Math.abs(r11 - r0.k.date) > 86400) goto L92;
                                 */
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:154:0x06b0  */
                                /* JADX WARN: Removed duplicated region for block: B:157:0x06fc  */
                                /* JADX WARN: Removed duplicated region for block: B:160:0x07d4  */
                                /* JADX WARN: Removed duplicated region for block: B:171:0x0879  */
                                /* JADX WARN: Removed duplicated region for block: B:175:0x0945  */
                                /* JADX WARN: Removed duplicated region for block: B:178:0x0953  */
                                /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
                                /* JADX WARN: Removed duplicated region for block: B:181:0x08b5  */
                                /* JADX WARN: Removed duplicated region for block: B:194:0x0814  */
                                /* JADX WARN: Removed duplicated region for block: B:222:0x0714  */
                                /* JADX WARN: Removed duplicated region for block: B:258:0x06d7  */
                                /* JADX WARN: Type inference failed for: r8v31 */
                                /* JADX WARN: Type inference failed for: r8v32, types: [h8c, java.lang.String, we] */
                                /* JADX WARN: Type inference failed for: r8v34 */
                                /* JADX WARN: Type inference failed for: r8v57 */
                                /* JADX WARN: Type inference failed for: r8v58 */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void y(final e eVar, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final TLRPC.ChatFull chatFull, final long j, final fi7 fi7Var, final SparseArray[] sparseArrayArr, final ai7 ai7Var, final int i, final int i2, TLRPC.ChannelParticipant[] channelParticipantArr, final Runnable runnable, final xo1 xo1Var, final h8c h8cVar) {
                                    Activity parentActivity;
                                    boolean z;
                                    long j2;
                                    boolean z2;
                                    boolean z3;
                                    boolean z4;
                                    int i3;
                                    int i4;
                                    boolean z5;
                                    boolean z6;
                                    boolean z7;
                                    boolean z8;
                                    int i5;
                                    ef efVar;
                                    int i6;
                                    boolean z9;
                                    boolean z10;
                                    boolean z11;
                                    jl2 jl2Var;
                                    String str;
                                    int i7;
                                    int i8;
                                    TLRPC.MessageAction messageAction;
                                    final boolean z12;
                                    ef efVar2;
                                    String str2;
                                    boolean z13;
                                    String str3;
                                    ?? r8;
                                    AlertDialog$Builder alertDialog$Builder;
                                    TextView textView;
                                    TextView textView2;
                                    int i9;
                                    int i10;
                                    boolean z14;
                                    TLRPC.MessageAction messageAction2;
                                    int i11;
                                    int i12;
                                    final int i13;
                                    TLRPC.Message message;
                                    int i14;
                                    fi7 fi7Var2 = fi7Var;
                                    boolean z15 = i2 == 1;
                                    boolean z16 = i2 == 3;
                                    if (eVar == null) {
                                        return;
                                    }
                                    if ((user == null && chat == null && encryptedChat == null) || (parentActivity = eVar.getParentActivity()) == null) {
                                        return;
                                    }
                                    final int currentAccount = eVar.getCurrentAccount();
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, h8cVar, parentActivity);
                                    float f = xo1Var != null ? 0.5f : 0.6f;
                                    ef efVar3 = alertDialog$Builder2.a;
                                    efVar3.R0 = f;
                                    int size = ai7Var != null ? ai7Var.d.size() : fi7Var2 != null ? 1 : sparseArrayArr[1].size() + sparseArrayArr[0].size();
                                    if (encryptedChat != null) {
                                        z = z16;
                                        j2 = km3.E(encryptedChat.id);
                                    } else {
                                        z = z16;
                                        j2 = user != null ? user.id : -chat.id;
                                    }
                                    if (z15) {
                                        if (fi7Var2 == null || (message = fi7Var2.k) == null || (i14 = message.schedule_repeat_period) <= 0) {
                                            if (ai7Var != null) {
                                                ArrayList arrayList = ai7Var.d;
                                                if (!arrayList.isEmpty() && arrayList.get(0) != null && ((fi7) arrayList.get(0)).k != null && ((fi7) arrayList.get(0)).k.schedule_repeat_period > 0) {
                                                    int i15 = ((fi7) arrayList.get(0)).k.date;
                                                    i13 = ((fi7) arrayList.get(0)).k.schedule_repeat_period;
                                                    i12 = i15;
                                                }
                                            }
                                            i12 = 0;
                                            i13 = 0;
                                        } else {
                                            i12 = message.date;
                                            i13 = i14;
                                        }
                                        if (i12 > 0 && i13 > 0) {
                                            String a0 = xo6.a0(null, null, 2131748153, Integer.valueOf(i13));
                                            if (i13 == 31536000) {
                                                a0 = xo6.M0(2131748149, null);
                                            } else if (i13 >= 2592000) {
                                                a0 = xo6.G(i13 / 2592000, "MessageScheduledRepeatDeletePostponeMonths", new Object[0]);
                                            } else if (i13 >= 604800) {
                                                a0 = xo6.G(i13 / 604800, "MessageScheduledRepeatDeletePostponeWeeks", new Object[0]);
                                            } else if (i13 >= 86400) {
                                                a0 = xo6.G(i13 / 86400, "MessageScheduledRepeatDeletePostponeDays", new Object[0]);
                                            }
                                            String str4 = a0;
                                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, h8cVar, parentActivity);
                                            String M0 = xo6.M0(2131748147, null);
                                            ef efVar4 = alertDialog$Builder3.a;
                                            efVar4.V = M0;
                                            efVar4.X = xo6.M0(2131748148, null);
                                            final int i16 = i12;
                                            alertDialog$Builder3.g(str4, new we() { // from class: ui
                                                @Override // we
                                                public final void y(ef efVar5, int i17) {
                                                    ai7 ai7Var2 = ai7.this;
                                                    int i18 = currentAccount;
                                                    e eVar2 = eVar;
                                                    int i19 = i16;
                                                    int i20 = i13;
                                                    if (ai7Var2 != null) {
                                                        ArrayList arrayList2 = ai7Var2.d;
                                                        if (!arrayList2.isEmpty()) {
                                                            eqa.B(i18).t((fi7) arrayList2.get(0), eVar2, i19 + i20, i20);
                                                            return;
                                                        }
                                                    }
                                                    eqa.B(i18).t(fi7Var, eVar2, i19 + i20, i20);
                                                }
                                            });
                                            final long j3 = j2;
                                            final boolean z17 = z;
                                            alertDialog$Builder3.h(xo6.M0(2131748160, null), new we() { // from class: yi
                                                @Override // we
                                                public final void y(ef efVar5, int i17) {
                                                    SparseArray[] sparseArrayArr2;
                                                    ArrayList arrayList2;
                                                    int i18;
                                                    long j4;
                                                    ArrayList arrayList3;
                                                    TLRPC.Peer peer;
                                                    int i19;
                                                    long j5;
                                                    ArrayList arrayList4;
                                                    boolean z18 = z17;
                                                    int i20 = currentAccount;
                                                    long e = z18 ? hwc.h(i20).e() : j3;
                                                    fi7 fi7Var3 = fi7Var;
                                                    TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                    long j6 = j;
                                                    int i21 = i;
                                                    int i22 = i2;
                                                    ArrayList arrayList5 = null;
                                                    if (fi7Var3 != null) {
                                                        ArrayList arrayList6 = new ArrayList();
                                                        ai7 ai7Var2 = ai7Var;
                                                        if (ai7Var2 != null) {
                                                            ArrayList arrayList7 = ai7Var2.d;
                                                            int i23 = 0;
                                                            while (i23 < arrayList7.size()) {
                                                                fi7 fi7Var4 = (fi7) arrayList7.get(i23);
                                                                arrayList6.add(Integer.valueOf(fi7Var4.i1()));
                                                                if (encryptedChat2 != null) {
                                                                    arrayList4 = arrayList6;
                                                                    if (fi7Var4.k.random_id == 0 || fi7Var4.D == 10) {
                                                                        i19 = i20;
                                                                        j5 = e;
                                                                    } else {
                                                                        if (arrayList5 == null) {
                                                                            arrayList5 = new ArrayList();
                                                                        }
                                                                        ArrayList arrayList8 = arrayList5;
                                                                        i19 = i20;
                                                                        j5 = e;
                                                                        arrayList8.add(Long.valueOf(fi7Var4.k.random_id));
                                                                        arrayList5 = arrayList8;
                                                                    }
                                                                } else {
                                                                    i19 = i20;
                                                                    j5 = e;
                                                                    arrayList4 = arrayList6;
                                                                }
                                                                i23++;
                                                                arrayList6 = arrayList4;
                                                                i20 = i19;
                                                                e = j5;
                                                            }
                                                            i18 = i20;
                                                            j4 = e;
                                                        } else {
                                                            i18 = i20;
                                                            j4 = e;
                                                            arrayList6.add(Integer.valueOf(fi7Var3.i1()));
                                                            if (encryptedChat2 != null && fi7Var3.k.random_id != 0 && fi7Var3.D != 10) {
                                                                ArrayList arrayList9 = new ArrayList();
                                                                arrayList9.add(Long.valueOf(fi7Var3.k.random_id));
                                                                arrayList3 = arrayList9;
                                                                pq7.v1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = fi7Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
                                                            }
                                                        }
                                                        arrayList3 = arrayList5;
                                                        pq7.v1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = fi7Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
                                                    } else {
                                                        long j7 = e;
                                                        int i24 = 1;
                                                        while (i24 >= 0) {
                                                            ArrayList arrayList10 = new ArrayList();
                                                            int i25 = 0;
                                                            while (true) {
                                                                sparseArrayArr2 = sparseArrayArr;
                                                                if (i25 >= sparseArrayArr2[i24].size()) {
                                                                    break;
                                                                }
                                                                arrayList10.add(Integer.valueOf(sparseArrayArr2[i24].keyAt(i25)));
                                                                i25++;
                                                            }
                                                            if (encryptedChat2 != null) {
                                                                ArrayList arrayList11 = new ArrayList();
                                                                for (int i26 = 0; i26 < sparseArrayArr2[i24].size(); i26++) {
                                                                    fi7 fi7Var5 = (fi7) sparseArrayArr2[i24].valueAt(i26);
                                                                    long j8 = fi7Var5.k.random_id;
                                                                    if (j8 != 0 && fi7Var5.D != 10) {
                                                                        arrayList11.add(Long.valueOf(j8));
                                                                    }
                                                                }
                                                                arrayList2 = arrayList11;
                                                            } else {
                                                                arrayList2 = null;
                                                            }
                                                            pq7.v1(i20).X(arrayList10, arrayList2, encryptedChat2, (i24 != 1 || j6 == 0) ? j7 : j6, i21, true, i22);
                                                            sparseArrayArr2[i24].clear();
                                                            i24--;
                                                        }
                                                    }
                                                    runnable.run();
                                                }
                                            });
                                            alertDialog$Builder3.j(xo6.M0(2131752532, null), null);
                                            alertDialog$Builder3.c(-2);
                                            alertDialog$Builder3.c(-3);
                                            final byte b = 2;
                                            efVar4.R = new DialogInterface.OnDismissListener() { // from class: vi
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b2 = b;
                                                    xo1 xo1Var2 = xo1Var;
                                                    switch (b2) {
                                                        case 0:
                                                            xo1Var2.run();
                                                            break;
                                                        case 1:
                                                            if (xo1Var2 != null) {
                                                                xo1Var2.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (xo1Var2 != null) {
                                                                xo1Var2.run();
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            };
                                            alertDialog$Builder3.o();
                                            return;
                                        }
                                        fi7Var2 = fi7Var;
                                    }
                                    final xo1 xo1Var2 = xo1Var;
                                    final int i17 = currentAccount;
                                    int currentTime = ConnectionsManager.getInstance(i17).getCurrentTime();
                                    pq7.v1(i17).r4.h.g(TimeUnit.SECONDS);
                                    if (fi7Var2 != null) {
                                        z3 = !fi7Var2.f3() || Math.abs(currentTime - fi7Var2.k.date) > 86400;
                                        if (fi7Var2.b4()) {
                                            TLRPC.Message message2 = fi7Var2.k;
                                            z4 = message2.paid_suggested_post_stars;
                                            z2 = message2.paid_suggested_post_ton;
                                        } else {
                                            z4 = false;
                                            z2 = false;
                                        }
                                    } else {
                                        int i18 = 0;
                                        z2 = false;
                                        boolean z18 = false;
                                        boolean z19 = false;
                                        while (i18 < 2) {
                                            int i19 = 0;
                                            while (true) {
                                                i3 = i18;
                                                if (i19 < sparseArrayArr[i18].size()) {
                                                    fi7 fi7Var3 = (fi7) sparseArrayArr[i3].valueAt(i19);
                                                    if (fi7Var3.f3()) {
                                                        i4 = i19;
                                                    } else {
                                                        i4 = i19;
                                                    }
                                                    z18 = true;
                                                    if (fi7Var3.b4()) {
                                                        TLRPC.Message message3 = fi7Var3.k;
                                                        z19 |= message3.paid_suggested_post_stars;
                                                        z2 |= message3.paid_suggested_post_ton;
                                                    }
                                                    i19 = i4 + 1;
                                                    i18 = i3;
                                                }
                                            }
                                            i18 = i3 + 1;
                                        }
                                        z3 = z18;
                                        z4 = z19;
                                    }
                                    if (ai7Var != null) {
                                        ArrayList arrayList2 = ai7Var.d;
                                        z6 = z4;
                                        z5 = z3;
                                        int i20 = 0;
                                        while (i20 < arrayList2.size()) {
                                            fi7 fi7Var4 = (fi7) arrayList2.get(i20);
                                            if (fi7Var4.b4()) {
                                                TLRPC.Message message4 = fi7Var4.k;
                                                i11 = i20;
                                                z6 |= message4.paid_suggested_post_stars;
                                                z2 |= message4.paid_suggested_post_ton;
                                            } else {
                                                i11 = i20;
                                            }
                                            i20 = i11 + 1;
                                        }
                                    } else {
                                        z5 = z3;
                                        z6 = z4;
                                    }
                                    final boolean[] zArr = new boolean[1];
                                    boolean z20 = user != null && pq7.v1(i17).a3;
                                    int i21 = user != null ? pq7.v1(i17).Z2 : pq7.v1(i17).Y2;
                                    if (encryptedChat == null && user != null && z20) {
                                        z7 = z20;
                                        if (i21 == Integer.MAX_VALUE) {
                                            z8 = true;
                                            if (chat != null || !chat.megagroup || z15 || z) {
                                                i5 = i17;
                                                if (!z15 || z || hh2.T(chat) || encryptedChat != null) {
                                                    efVar = efVar3;
                                                    i6 = 0;
                                                    z9 = false;
                                                } else {
                                                    if ((user == null || user.id == hwc.h(i5).e() || (user.bot && !user.support)) && chat == null) {
                                                        i6 = 0;
                                                        z11 = false;
                                                    } else if (fi7Var2 != null) {
                                                        i6 = (fi7Var2.y4() || !((messageAction = fi7Var2.k.action) == null || (messageAction instanceof TLRPC.TL_messageActionEmpty) || (messageAction instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction instanceof TLRPC.TL_messageActionPinMessage) || (messageAction instanceof TLRPC.TL_messageActionGeoProximityReached) || (messageAction instanceof TLRPC.TL_messageActionSetChatTheme)) || (!(fi7Var2.Z3() || z7 || hh2.N(chat)) || currentTime - fi7Var2.k.date > i21)) ? 0 : 1;
                                                        z11 = !fi7Var2.Z3();
                                                    } else {
                                                        int i22 = 1;
                                                        z11 = false;
                                                        int i23 = 0;
                                                        while (i22 >= 0) {
                                                            int i24 = 0;
                                                            while (true) {
                                                                i8 = i22;
                                                                if (i24 < sparseArrayArr[i22].size()) {
                                                                    fi7 fi7Var5 = (fi7) sparseArrayArr[i8].valueAt(i24);
                                                                    int i25 = i24;
                                                                    TLRPC.MessageAction messageAction3 = fi7Var5.k.action;
                                                                    boolean z21 = z11;
                                                                    if ((messageAction3 == null || (messageAction3 instanceof TLRPC.TL_messageActionEmpty) || (messageAction3 instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction3 instanceof TLRPC.TL_messageActionPinMessage) || (messageAction3 instanceof TLRPC.TL_messageActionGeoProximityReached)) && ((fi7Var5.Z3() || z7 || (chat != null && hh2.w(2, chat))) && currentTime - fi7Var5.k.date <= i21)) {
                                                                        i23++;
                                                                        if (!z21 && !fi7Var5.Z3()) {
                                                                            z11 = true;
                                                                            i24 = i25 + 1;
                                                                            i22 = i8;
                                                                        }
                                                                    }
                                                                    z11 = z21;
                                                                    i24 = i25 + 1;
                                                                    i22 = i8;
                                                                }
                                                            }
                                                            i22 = i8 - 1;
                                                        }
                                                        i6 = i23;
                                                    }
                                                    if (i6 <= 0 || !z5 || (user != null && uwc.z(user))) {
                                                        efVar = efVar3;
                                                        z9 = z11;
                                                    } else {
                                                        FrameLayout frameLayout = new FrameLayout(parentActivity);
                                                        jl2 jl2Var2 = new jl2(1, h8cVar, parentActivity);
                                                        jl2Var2.setBackgroundDrawable(l8c.L0(false));
                                                        if (z8) {
                                                            jl2Var = jl2Var2;
                                                            jl2Var.e(xo6.a0("DeleteMessagesOptionAlso", null, 2131751448, uwc.k(user, true)), "", false, false, false);
                                                        } else {
                                                            jl2Var = jl2Var2;
                                                            if (chat == null) {
                                                                str = null;
                                                                i7 = 2131751449;
                                                            } else if (z11 || i6 == size) {
                                                                jl2Var.e(xo6.M0(2131751463, null), "", false, false, false);
                                                            } else {
                                                                i7 = 2131751449;
                                                                str = null;
                                                            }
                                                            jl2Var.e(xo6.M0(i7, str), "", false, false, false);
                                                        }
                                                        jl2 jl2Var3 = jl2Var;
                                                        jl2Var3.setPadding(xo6.a0 ? cn.M(16.0f) : cn.M(8.0f), 0, xo6.a0 ? cn.M(8.0f) : cn.M(16.0f), 0);
                                                        frameLayout.addView(jl2Var3, mgf.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                        jl2Var3.setOnClickListener(new zf(zArr, (byte) 4));
                                                        alertDialog$Builder2.n(frameLayout);
                                                        efVar3.K = (byte) 9;
                                                        efVar = efVar3;
                                                        z9 = z11;
                                                        z10 = true;
                                                    }
                                                }
                                                z10 = false;
                                            } else {
                                                ArrayList arrayList3 = new ArrayList();
                                                if (fi7Var2 != null) {
                                                    TLRPC.MessageAction messageAction4 = fi7Var2.k.action;
                                                    if (messageAction4 == null || (messageAction4 instanceof TLRPC.TL_messageActionEmpty) || (messageAction4 instanceof TLRPC.TL_messageActionChatDeleteUser) || (messageAction4 instanceof TLRPC.TL_messageActionChatJoinedByLink) || (messageAction4 instanceof TLRPC.TL_messageActionChatAddUser)) {
                                                        if (ai7Var != null) {
                                                            arrayList3.addAll(ai7Var.d);
                                                        } else {
                                                            arrayList3.add(fi7Var2);
                                                        }
                                                    }
                                                    i9 = (!fi7Var2.y4() && fi7.E0(fi7Var2.k) == j && ((messageAction2 = fi7Var2.k.action) == null || (messageAction2 instanceof TLRPC.TL_messageActionEmpty)) && fi7Var2.Z3() && currentTime - fi7Var2.k.date <= i21) ? 1 : 0;
                                                } else {
                                                    int i26 = 1;
                                                    int i27 = 0;
                                                    while (i26 >= 0) {
                                                        int i28 = i27;
                                                        int i29 = 0;
                                                        while (i29 < sparseArrayArr[i26].size()) {
                                                            fi7 fi7Var6 = (fi7) sparseArrayArr[i26].valueAt(i29);
                                                            int i30 = i29;
                                                            if (i26 == 1 && fi7Var6.Z3()) {
                                                                TLRPC.Message message5 = fi7Var6.k;
                                                                i10 = i26;
                                                                if (message5.action == null && currentTime - message5.date <= i21) {
                                                                    i28++;
                                                                }
                                                            } else {
                                                                i10 = i26;
                                                            }
                                                            arrayList3.add(fi7Var6);
                                                            i29 = i30 + 1;
                                                            i26 = i10;
                                                        }
                                                        i26--;
                                                        i27 = i28;
                                                    }
                                                    i9 = i27;
                                                }
                                                int i31 = i9;
                                                byte b2 = 0;
                                                ArrayList arrayList4 = (ArrayList) Collection.-EL.stream(arrayList3).filter(new zi(b2)).mapToLong(new aj(b2)).distinct().mapToObj(new LongFunction() { // from class: bj
                                                    @Override // java.util.function.LongFunction
                                                    public final Object apply(long j4) {
                                                        int i32 = i17;
                                                        return j4 > 0 ? pq7.v1(i32).a2(Long.valueOf(j4)) : pq7.v1(i32).N0(Long.valueOf(-j4));
                                                    }
                                                }).filter(new zi((byte) 1)).filter(new cj((byte) 0, hwc.h(i17).e())).collect(Collectors.toCollection(new bp1((byte) 0)));
                                                if (!arrayList4.isEmpty()) {
                                                    if (channelParticipantArr != null) {
                                                        bl3 bl3Var = new bl3(eVar, chat, arrayList3, arrayList4, channelParticipantArr, j, i, i2, false, runnable);
                                                        if (xo1Var2 != null) {
                                                            final byte b3 = 0;
                                                            bl3Var.J0 = new DialogInterface.OnDismissListener() { // from class: vi
                                                                @Override // android.content.DialogInterface.OnDismissListener
                                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                                    byte b22 = b3;
                                                                    xo1 xo1Var22 = xo1Var2;
                                                                    switch (b22) {
                                                                        case 0:
                                                                            xo1Var22.run();
                                                                            break;
                                                                        case 1:
                                                                            if (xo1Var22 != null) {
                                                                                xo1Var22.run();
                                                                                break;
                                                                            }
                                                                            break;
                                                                        default:
                                                                            if (xo1Var22 != null) {
                                                                                xo1Var22.run();
                                                                                break;
                                                                            }
                                                                            break;
                                                                    }
                                                                }
                                                            };
                                                        }
                                                        bl3Var.show();
                                                        return;
                                                    }
                                                    final ef[] efVarArr = {new ef(3, null, parentActivity)};
                                                    final int size2 = arrayList4.size();
                                                    final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[size2];
                                                    int[] iArr = new int[size2];
                                                    int[] iArr2 = new int[1];
                                                    final int i32 = 0;
                                                    while (i32 < size2) {
                                                        TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
                                                        tLMethod_channels_getParticipant.channel = pq7.j1(chat);
                                                        tLMethod_channels_getParticipant.participant = pq7.n1((TLObject) arrayList4.get(i32));
                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i17);
                                                        ArrayList arrayList5 = arrayList4;
                                                        final int[] iArr3 = iArr2;
                                                        final int[] iArr4 = iArr;
                                                        final xo1 xo1Var3 = xo1Var2;
                                                        RequestDelegate requestDelegate = new RequestDelegate() { // from class: dj
                                                            @Override // org.telegram.tgnet.RequestDelegate
                                                            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                                                                final int[] iArr5 = iArr3;
                                                                final int[] iArr6 = iArr4;
                                                                final int i33 = i32;
                                                                final TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                                                final int i34 = size2;
                                                                final ef[] efVarArr2 = efVarArr;
                                                                final e eVar2 = eVar;
                                                                final TLRPC.User user2 = user;
                                                                final TLRPC.Chat chat2 = chat;
                                                                final TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                                final TLRPC.ChatFull chatFull2 = chatFull;
                                                                final long j4 = j;
                                                                final fi7 fi7Var7 = fi7Var;
                                                                final SparseArray[] sparseArrayArr2 = sparseArrayArr;
                                                                final ai7 ai7Var2 = ai7Var;
                                                                final int i35 = i;
                                                                final int i36 = i2;
                                                                final Runnable runnable2 = runnable;
                                                                final xo1 xo1Var4 = xo1Var3;
                                                                final h8c h8cVar2 = h8cVar;
                                                                cn.g3(new Runnable() { // from class: lg
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        ef[] efVarArr3 = efVarArr2;
                                                                        int[] iArr7 = iArr5;
                                                                        iArr7[0] = iArr7[0] + 1;
                                                                        int[] iArr8 = iArr6;
                                                                        int i37 = i33;
                                                                        iArr8[i37] = 0;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.ChannelParticipant[] channelParticipantArr4 = channelParticipantArr3;
                                                                        if (tLObject2 != null) {
                                                                            channelParticipantArr4[i37] = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                                        }
                                                                        if (iArr7[0] == i34) {
                                                                            try {
                                                                                efVarArr3[0].dismiss();
                                                                            } catch (Throwable unused) {
                                                                            }
                                                                            efVarArr3[0] = null;
                                                                            el.y(eVar2, user2, chat2, encryptedChat2, chatFull2, j4, fi7Var7, sparseArrayArr2, ai7Var2, i35, i36, channelParticipantArr4, runnable2, xo1Var4, h8cVar2);
                                                                        }
                                                                    }
                                                                });
                                                            }
                                                        };
                                                        int i33 = i32;
                                                        iArr4[i33] = connectionsManager.sendRequest(tLMethod_channels_getParticipant, requestDelegate);
                                                        xo1Var2 = xo1Var;
                                                        size2 = size2;
                                                        iArr = iArr4;
                                                        iArr2 = iArr3;
                                                        i32 = i33 + 1;
                                                        i17 = i17;
                                                        arrayList4 = arrayList5;
                                                    }
                                                    cn.h3(new fl7((Object) efVarArr, (Object) iArr, i17, (Object) xo1Var, (Object) eVar, (byte) 3), 1000L);
                                                    return;
                                                }
                                                i5 = i17;
                                                if (i31 <= 0 || !z5) {
                                                    z14 = false;
                                                } else {
                                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                                    jl2 jl2Var4 = new jl2(1, h8cVar, parentActivity);
                                                    jl2Var4.setBackgroundDrawable(l8c.L0(false));
                                                    jl2Var4.e(xo6.M0(2131751449, null), "", false, false, false);
                                                    jl2Var4.setPadding(xo6.a0 ? cn.M(16.0f) : cn.M(8.0f), 0, xo6.a0 ? cn.M(8.0f) : cn.M(16.0f), 0);
                                                    frameLayout2.addView(jl2Var4, mgf.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                    jl2Var4.setOnClickListener(new zf(zArr, (byte) 3));
                                                    alertDialog$Builder2.n(frameLayout2);
                                                    efVar3.K = (byte) 9;
                                                    z14 = true;
                                                }
                                                efVar = efVar3;
                                                z10 = z14;
                                                i6 = i31;
                                                z9 = false;
                                            }
                                            ef efVar5 = efVar;
                                            int i34 = i6;
                                            final long j4 = j2;
                                            int i35 = size;
                                            boolean z22 = z2;
                                            z12 = z;
                                            final int i36 = i5;
                                            final byte b4 = 1;
                                            we weVar = new we() { // from class: xi
                                                /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                                /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                                /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                                /* JADX WARN: Type inference failed for: r3v13 */
                                                /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                                /* JADX WARN: Type inference failed for: r3v15 */
                                                @Override // we
                                                /*
                                                    Code decompiled incorrectly, please refer to instructions dump.
                                                */
                                                public final void y(ef efVar6, int i37) {
                                                    SparseArray[] sparseArrayArr2;
                                                    ArrayList arrayList6;
                                                    int i38;
                                                    long j5;
                                                    char c;
                                                    ArrayList arrayList7;
                                                    ?? r3;
                                                    ArrayList arrayList8;
                                                    long j6;
                                                    int i39;
                                                    int size3;
                                                    int i40;
                                                    long j7;
                                                    TLRPC.Peer peer;
                                                    long j8;
                                                    boolean z23 = z12;
                                                    int i41 = i36;
                                                    long e = z23 ? hwc.h(i41).e() : j4;
                                                    fi7 fi7Var7 = fi7Var;
                                                    TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                    long j9 = j;
                                                    int i42 = i;
                                                    boolean[] zArr2 = zArr;
                                                    int i43 = i2;
                                                    ArrayList arrayList9 = null;
                                                    if (fi7Var7 != null) {
                                                        ArrayList arrayList10 = new ArrayList();
                                                        ArrayList arrayList11 = new ArrayList();
                                                        ai7 ai7Var2 = ai7Var;
                                                        if (ai7Var2 != null) {
                                                            ArrayList arrayList12 = ai7Var2.d;
                                                            c = 0;
                                                            int i44 = 0;
                                                            while (i44 < arrayList12.size()) {
                                                                fi7 fi7Var8 = (fi7) arrayList12.get(i44);
                                                                int i45 = i41;
                                                                if (fi7.o3(fi7Var8.k)) {
                                                                    arrayList10.add(fi7Var8);
                                                                } else {
                                                                    arrayList11.add(Integer.valueOf(fi7Var8.i1()));
                                                                    if (encryptedChat2 != null) {
                                                                        j8 = e;
                                                                        if (fi7Var8.k.random_id != 0 && fi7Var8.D != 10) {
                                                                            if (arrayList9 == null) {
                                                                                arrayList9 = new ArrayList();
                                                                            }
                                                                            ArrayList arrayList13 = arrayList9;
                                                                            arrayList13.add(Long.valueOf(fi7Var8.k.random_id));
                                                                            arrayList9 = arrayList13;
                                                                        }
                                                                        i44++;
                                                                        e = j8;
                                                                        i41 = i45;
                                                                    }
                                                                }
                                                                j8 = e;
                                                                i44++;
                                                                e = j8;
                                                                i41 = i45;
                                                            }
                                                            i38 = i41;
                                                            j5 = e;
                                                        } else {
                                                            i38 = i41;
                                                            j5 = e;
                                                            c = 0;
                                                            if (fi7.o3(fi7Var7.k)) {
                                                                arrayList10.add(fi7Var7);
                                                            } else {
                                                                arrayList11.add(Integer.valueOf(fi7Var7.i1()));
                                                                if (encryptedChat2 != null && fi7Var7.k.random_id != 0 && fi7Var7.D != 10) {
                                                                    ArrayList arrayList14 = new ArrayList();
                                                                    arrayList14.add(Long.valueOf(fi7Var7.k.random_id));
                                                                    arrayList7 = arrayList14;
                                                                    long j10 = (j9 == 0 && (peer = fi7Var7.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j5;
                                                                    if (arrayList11.isEmpty()) {
                                                                        r3 = c;
                                                                        arrayList8 = arrayList10;
                                                                        j6 = j10;
                                                                        i39 = 1;
                                                                        pq7.v1(i38).X(arrayList11, arrayList7, encryptedChat2, j6, i42, zArr2[c], i43);
                                                                    } else {
                                                                        r3 = c;
                                                                        arrayList8 = arrayList10;
                                                                        j6 = j10;
                                                                        i39 = 1;
                                                                    }
                                                                    size3 = arrayList8.size();
                                                                    i40 = r3;
                                                                    while (i40 < size3) {
                                                                        Object obj = arrayList8.get(i40);
                                                                        i40++;
                                                                        fi7 fi7Var9 = (fi7) obj;
                                                                        pq7 v1 = pq7.v1(i38);
                                                                        ArrayList arrayList15 = new ArrayList();
                                                                        arrayList15.add(Integer.valueOf(fi7Var9.i1()));
                                                                        if (j6 == 0 || !km3.y(j6)) {
                                                                            j7 = 0;
                                                                        } else {
                                                                            TLRPC.Chat N0 = v1.N0(Long.valueOf(-j6));
                                                                            j7 = hh2.T(N0) ? N0.id : 0L;
                                                                        }
                                                                        v1.x3(arrayList15, j6);
                                                                        et7 messagesStorage = v1.getMessagesStorage();
                                                                        int T0 = fi7Var9.T0();
                                                                        messagesStorage.getClass();
                                                                        mv6 mv6Var = new mv6(i39);
                                                                        ArrayList arrayList16 = new ArrayList(i39);
                                                                        arrayList16.add(Integer.valueOf(T0));
                                                                        mv6Var.k(j6, arrayList16);
                                                                        messagesStorage.J(new xn7(messagesStorage, mv6Var, (boolean) r3, (byte) 2));
                                                                        v1.getMessagesStorage().S0(j6, arrayList15, true, true, fi7.p5(fi7Var9.k) ? 9 : r3, i42);
                                                                        v1.getMessagesStorage().W1(j6, j7, arrayList15, null);
                                                                        j38 notificationCenter = v1.getNotificationCenter();
                                                                        Long valueOf = Long.valueOf(j7);
                                                                        Integer valueOf2 = Integer.valueOf((int) r3);
                                                                        Object[] objArr = new Object[6];
                                                                        objArr[r3] = arrayList15;
                                                                        objArr[i39] = valueOf;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        objArr[2] = bool;
                                                                        objArr[3] = bool;
                                                                        objArr[4] = bool;
                                                                        objArr[5] = valueOf2;
                                                                        notificationCenter.k(j38.v, objArr);
                                                                        if (!fi7.p5(fi7Var9.k) || fi7Var9.n5()) {
                                                                            TLMethod_ephemeral_deleteMessage tLMethod_ephemeral_deleteMessage = new TLMethod_ephemeral_deleteMessage();
                                                                            tLMethod_ephemeral_deleteMessage.peer = v1.m1(fi7.E0(fi7Var9.k));
                                                                            TLRPC.Message message6 = fi7Var9.k;
                                                                            tLMethod_ephemeral_deleteMessage.receiver_id = v1.r1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                            tLMethod_ephemeral_deleteMessage.id = fi7Var9.T0();
                                                                            v1.getConnectionsManager().sendRequestTyped(tLMethod_ephemeral_deleteMessage, new os0(r3));
                                                                        } else {
                                                                            TLMethod_ephemeral_deleteWelcomeMessage tLMethod_ephemeral_deleteWelcomeMessage = new TLMethod_ephemeral_deleteWelcomeMessage();
                                                                            tLMethod_ephemeral_deleteWelcomeMessage.peer = v1.m1(fi7.E0(fi7Var9.k));
                                                                            tLMethod_ephemeral_deleteWelcomeMessage.id = fi7Var9.T0();
                                                                            v1.getConnectionsManager().sendRequestTyped(tLMethod_ephemeral_deleteWelcomeMessage, new os0(r3));
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        arrayList7 = arrayList9;
                                                        if (j9 == 0) {
                                                        }
                                                        if (arrayList11.isEmpty()) {
                                                        }
                                                        size3 = arrayList8.size();
                                                        i40 = r3;
                                                        while (i40 < size3) {
                                                        }
                                                    } else {
                                                        long j11 = e;
                                                        int i46 = 0;
                                                        int i47 = 1;
                                                        while (i47 >= 0) {
                                                            ArrayList arrayList17 = new ArrayList();
                                                            int i48 = i46;
                                                            while (true) {
                                                                sparseArrayArr2 = sparseArrayArr;
                                                                if (i48 >= sparseArrayArr2[i47].size()) {
                                                                    break;
                                                                }
                                                                arrayList17.add(Integer.valueOf(sparseArrayArr2[i47].keyAt(i48)));
                                                                i48++;
                                                            }
                                                            if (encryptedChat2 != null) {
                                                                arrayList6 = new ArrayList();
                                                                int i49 = i46;
                                                                while (i49 < sparseArrayArr2[i47].size()) {
                                                                    fi7 fi7Var10 = (fi7) sparseArrayArr2[i47].valueAt(i49);
                                                                    int i50 = i46;
                                                                    long j12 = fi7Var10.k.random_id;
                                                                    if (j12 != 0 && fi7Var10.D != 10) {
                                                                        arrayList6.add(Long.valueOf(j12));
                                                                    }
                                                                    i49++;
                                                                    i46 = i50;
                                                                }
                                                            } else {
                                                                arrayList6 = null;
                                                            }
                                                            int i51 = i46;
                                                            pq7.v1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
                                                            sparseArrayArr2[i47].clear();
                                                            i47--;
                                                            i46 = i51;
                                                        }
                                                    }
                                                    runnable.run();
                                                }
                                            };
                                            if (z12) {
                                                efVar2 = efVar5;
                                                str2 = null;
                                                if (i35 == 1) {
                                                    efVar2.V = xo6.M0(2131751419, null);
                                                } else {
                                                    efVar2.V = xo6.a0(null, null, 2131751442, xo6.G(i35, "messages", new Object[0]));
                                                }
                                            } else if (i35 == 1) {
                                                str2 = null;
                                                efVar2 = efVar5;
                                                efVar2.V = xo6.M0(2131743282, null);
                                            } else {
                                                efVar2 = efVar5;
                                                str2 = null;
                                                efVar2.V = xo6.a0(null, null, 2131743283, xo6.G(i35, "messages", new Object[0]));
                                            }
                                            if (z12) {
                                                if (chat == null || !z9) {
                                                    if (!z10 || z8 || i34 == i35) {
                                                        if (chat == null || !chat.megagroup || z15) {
                                                            if (i35 == 1) {
                                                                efVar2.X = xo6.M0(2131754046, null);
                                                            } else {
                                                                efVar2.X = xo6.M0(2131754054, null);
                                                            }
                                                        } else if (i35 == 1) {
                                                            efVar2.X = xo6.M0((fi7Var == null || !fi7.o3(fi7Var.k)) ? 2131754045 : 2131754046, null);
                                                        } else {
                                                            efVar2.X = xo6.M0(2131754053, null);
                                                        }
                                                    } else if (chat != null) {
                                                        efVar2.X = xo6.a0("DeleteMessagesTextGroup", null, 2131751444, xo6.G(i34, "messages", new Object[0]));
                                                    } else {
                                                        efVar2.X = cn.W2(xo6.a0("DeleteMessagesText", null, 2131751445, xo6.G(i34, "messages", new Object[0]), uwc.k(user, true)));
                                                    }
                                                } else if (z10 && i34 != i35) {
                                                    efVar2.X = xo6.a0(null, null, 2131751443, xo6.G(i34, "messages", new Object[0]));
                                                } else if (i35 == 1) {
                                                    efVar2.X = xo6.M0(2131754046, null);
                                                } else {
                                                    efVar2.X = xo6.M0(2131754054, null);
                                                }
                                            } else if (i35 == 1) {
                                                efVar2.X = xo6.M0(2131754016, str2);
                                            } else {
                                                efVar2.X = xo6.M0(2131754017, str2);
                                            }
                                            if (fi7Var == null) {
                                                z13 = fi7Var.G3() && !fi7.x3(fi7Var.k);
                                                if (z13) {
                                                    long j5 = ((TLRPC.TL_messageMediaGiveaway) fi7Var.k.media).until_date * 1000;
                                                    str3 = xo6.D0().t0().format(new Date(j5));
                                                    z13 = System.currentTimeMillis() < j5;
                                                }
                                                str3 = null;
                                            } else if (i35 == 1) {
                                                boolean z23 = false;
                                                str3 = null;
                                                for (int i37 = 1; i37 >= 0; i37--) {
                                                    for (int i38 = 0; i38 < sparseArrayArr[i37].size(); i38++) {
                                                        fi7 fi7Var7 = (fi7) sparseArrayArr[i37].valueAt(i38);
                                                        boolean z24 = fi7Var7.G3() && !fi7.x3(fi7Var7.k);
                                                        if (z24) {
                                                            long j6 = ((TLRPC.TL_messageMediaGiveaway) fi7Var7.k.media).until_date * 1000;
                                                            str3 = xo6.D0().t0().format(new Date(j6));
                                                            z23 = System.currentTimeMillis() < j6;
                                                        } else {
                                                            z23 = z24;
                                                        }
                                                    }
                                                }
                                                z13 = z23;
                                            } else {
                                                z13 = false;
                                                str3 = null;
                                            }
                                            TimeUnit timeUnit = TimeUnit.HOURS;
                                            if (z6) {
                                                AlertDialog$Builder alertDialog$Builder4 = alertDialog$Builder2;
                                                r8 = 0;
                                                r8 = 0;
                                                r8 = 0;
                                                if (z22) {
                                                    int g = (int) pq7.v1(i36).r4.h.g(timeUnit);
                                                    efVar2.V = xo6.M0(2131743780, null);
                                                    efVar2.X = cn.W2(xo6.a0(null, null, 2131743779, Integer.valueOf(g)));
                                                    alertDialog$Builder4.j(xo6.M0(2131743782, null), weVar);
                                                    alertDialog$Builder = alertDialog$Builder4;
                                                } else if (!z13 || z12) {
                                                    alertDialog$Builder4.j(xo6.M0(z12 ? 2131745882 : 2131751521, null), weVar);
                                                    alertDialog$Builder = alertDialog$Builder4;
                                                } else {
                                                    efVar2.V = xo6.M0(2131753434, null);
                                                    efVar2.X = cn.W2(xo6.a0(null, null, 2131753435, str3));
                                                    alertDialog$Builder4.h(xo6.M0(2131751521, null), weVar);
                                                    alertDialog$Builder = alertDialog$Builder4;
                                                }
                                            } else {
                                                int g2 = (int) pq7.v1(i36).r4.h.g(timeUnit);
                                                r8 = 0;
                                                efVar2.V = xo6.M0(2131743783, null);
                                                efVar2.X = cn.W2(xo6.a0(null, null, 2131743781, Integer.valueOf(g2)));
                                                AlertDialog$Builder alertDialog$Builder5 = alertDialog$Builder2;
                                                alertDialog$Builder5.j(xo6.M0(2131743782, null), weVar);
                                                alertDialog$Builder = alertDialog$Builder5;
                                            }
                                            alertDialog$Builder.g(xo6.M0(2131752532, r8), r8);
                                            efVar2.R = new DialogInterface.OnDismissListener() { // from class: vi
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b22 = b4;
                                                    xo1 xo1Var22 = xo1Var;
                                                    switch (b22) {
                                                        case 0:
                                                            xo1Var22.run();
                                                            break;
                                                        case 1:
                                                            if (xo1Var22 != null) {
                                                                xo1Var22.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (xo1Var22 != null) {
                                                                xo1Var22.run();
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            };
                                            eVar.showDialog(efVar2);
                                            textView = (TextView) efVar2.d(-1);
                                            if (textView != null) {
                                                n9c.X(textView, l8c.k7, r8);
                                            }
                                            textView2 = (TextView) efVar2.d(-3);
                                            if (textView2 == null) {
                                                efVar2.x0.setPadding(cn.M(12.0f), cn.M(0.0f), cn.M(8.0f), cn.M(12.0f));
                                                ((ViewGroup.MarginLayoutParams) efVar2.x0.getLayoutParams()).topMargin = cn.M(-8.0f);
                                                n9c.X(textView2, l8c.k7, null);
                                                return;
                                            }
                                            return;
                                        }
                                    } else {
                                        z7 = z20;
                                    }
                                    z8 = false;
                                    if (chat != null) {
                                    }
                                    i5 = i17;
                                    if (z15) {
                                    }
                                    efVar = efVar3;
                                    i6 = 0;
                                    z9 = false;
                                    z10 = false;
                                    ef efVar52 = efVar;
                                    int i342 = i6;
                                    final long j42 = j2;
                                    int i352 = size;
                                    boolean z222 = z2;
                                    z12 = z;
                                    final int i362 = i5;
                                    final byte b42 = 1;
                                    we weVar2 = new we() { // from class: xi
                                        /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                        /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                        /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                        /* JADX WARN: Type inference failed for: r3v13 */
                                        /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                        /* JADX WARN: Type inference failed for: r3v15 */
                                        @Override // we
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                        */
                                        public final void y(ef efVar6, int i372) {
                                            SparseArray[] sparseArrayArr2;
                                            ArrayList arrayList6;
                                            int i382;
                                            long j52;
                                            char c;
                                            ArrayList arrayList7;
                                            ?? r3;
                                            ArrayList arrayList8;
                                            long j62;
                                            int i39;
                                            int size3;
                                            int i40;
                                            long j7;
                                            TLRPC.Peer peer;
                                            long j8;
                                            boolean z232 = z12;
                                            int i41 = i362;
                                            long e = z232 ? hwc.h(i41).e() : j42;
                                            fi7 fi7Var72 = fi7Var;
                                            TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                            long j9 = j;
                                            int i42 = i;
                                            boolean[] zArr2 = zArr;
                                            int i43 = i2;
                                            ArrayList arrayList9 = null;
                                            if (fi7Var72 != null) {
                                                ArrayList arrayList10 = new ArrayList();
                                                ArrayList arrayList11 = new ArrayList();
                                                ai7 ai7Var2 = ai7Var;
                                                if (ai7Var2 != null) {
                                                    ArrayList arrayList12 = ai7Var2.d;
                                                    c = 0;
                                                    int i44 = 0;
                                                    while (i44 < arrayList12.size()) {
                                                        fi7 fi7Var8 = (fi7) arrayList12.get(i44);
                                                        int i45 = i41;
                                                        if (fi7.o3(fi7Var8.k)) {
                                                            arrayList10.add(fi7Var8);
                                                        } else {
                                                            arrayList11.add(Integer.valueOf(fi7Var8.i1()));
                                                            if (encryptedChat2 != null) {
                                                                j8 = e;
                                                                if (fi7Var8.k.random_id != 0 && fi7Var8.D != 10) {
                                                                    if (arrayList9 == null) {
                                                                        arrayList9 = new ArrayList();
                                                                    }
                                                                    ArrayList arrayList13 = arrayList9;
                                                                    arrayList13.add(Long.valueOf(fi7Var8.k.random_id));
                                                                    arrayList9 = arrayList13;
                                                                }
                                                                i44++;
                                                                e = j8;
                                                                i41 = i45;
                                                            }
                                                        }
                                                        j8 = e;
                                                        i44++;
                                                        e = j8;
                                                        i41 = i45;
                                                    }
                                                    i382 = i41;
                                                    j52 = e;
                                                } else {
                                                    i382 = i41;
                                                    j52 = e;
                                                    c = 0;
                                                    if (fi7.o3(fi7Var72.k)) {
                                                        arrayList10.add(fi7Var72);
                                                    } else {
                                                        arrayList11.add(Integer.valueOf(fi7Var72.i1()));
                                                        if (encryptedChat2 != null && fi7Var72.k.random_id != 0 && fi7Var72.D != 10) {
                                                            ArrayList arrayList14 = new ArrayList();
                                                            arrayList14.add(Long.valueOf(fi7Var72.k.random_id));
                                                            arrayList7 = arrayList14;
                                                            long j10 = (j9 == 0 && (peer = fi7Var72.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j52;
                                                            if (arrayList11.isEmpty()) {
                                                                r3 = c;
                                                                arrayList8 = arrayList10;
                                                                j62 = j10;
                                                                i39 = 1;
                                                                pq7.v1(i382).X(arrayList11, arrayList7, encryptedChat2, j62, i42, zArr2[c], i43);
                                                            } else {
                                                                r3 = c;
                                                                arrayList8 = arrayList10;
                                                                j62 = j10;
                                                                i39 = 1;
                                                            }
                                                            size3 = arrayList8.size();
                                                            i40 = r3;
                                                            while (i40 < size3) {
                                                                Object obj = arrayList8.get(i40);
                                                                i40++;
                                                                fi7 fi7Var9 = (fi7) obj;
                                                                pq7 v1 = pq7.v1(i382);
                                                                ArrayList arrayList15 = new ArrayList();
                                                                arrayList15.add(Integer.valueOf(fi7Var9.i1()));
                                                                if (j62 == 0 || !km3.y(j62)) {
                                                                    j7 = 0;
                                                                } else {
                                                                    TLRPC.Chat N0 = v1.N0(Long.valueOf(-j62));
                                                                    j7 = hh2.T(N0) ? N0.id : 0L;
                                                                }
                                                                v1.x3(arrayList15, j62);
                                                                et7 messagesStorage = v1.getMessagesStorage();
                                                                int T0 = fi7Var9.T0();
                                                                messagesStorage.getClass();
                                                                mv6 mv6Var = new mv6(i39);
                                                                ArrayList arrayList16 = new ArrayList(i39);
                                                                arrayList16.add(Integer.valueOf(T0));
                                                                mv6Var.k(j62, arrayList16);
                                                                messagesStorage.J(new xn7(messagesStorage, mv6Var, (boolean) r3, (byte) 2));
                                                                v1.getMessagesStorage().S0(j62, arrayList15, true, true, fi7.p5(fi7Var9.k) ? 9 : r3, i42);
                                                                v1.getMessagesStorage().W1(j62, j7, arrayList15, null);
                                                                j38 notificationCenter = v1.getNotificationCenter();
                                                                Long valueOf = Long.valueOf(j7);
                                                                Integer valueOf2 = Integer.valueOf((int) r3);
                                                                Object[] objArr = new Object[6];
                                                                objArr[r3] = arrayList15;
                                                                objArr[i39] = valueOf;
                                                                Boolean bool = Boolean.FALSE;
                                                                objArr[2] = bool;
                                                                objArr[3] = bool;
                                                                objArr[4] = bool;
                                                                objArr[5] = valueOf2;
                                                                notificationCenter.k(j38.v, objArr);
                                                                if (!fi7.p5(fi7Var9.k) || fi7Var9.n5()) {
                                                                    TLMethod_ephemeral_deleteMessage tLMethod_ephemeral_deleteMessage = new TLMethod_ephemeral_deleteMessage();
                                                                    tLMethod_ephemeral_deleteMessage.peer = v1.m1(fi7.E0(fi7Var9.k));
                                                                    TLRPC.Message message6 = fi7Var9.k;
                                                                    tLMethod_ephemeral_deleteMessage.receiver_id = v1.r1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                    tLMethod_ephemeral_deleteMessage.id = fi7Var9.T0();
                                                                    v1.getConnectionsManager().sendRequestTyped(tLMethod_ephemeral_deleteMessage, new os0(r3));
                                                                } else {
                                                                    TLMethod_ephemeral_deleteWelcomeMessage tLMethod_ephemeral_deleteWelcomeMessage = new TLMethod_ephemeral_deleteWelcomeMessage();
                                                                    tLMethod_ephemeral_deleteWelcomeMessage.peer = v1.m1(fi7.E0(fi7Var9.k));
                                                                    tLMethod_ephemeral_deleteWelcomeMessage.id = fi7Var9.T0();
                                                                    v1.getConnectionsManager().sendRequestTyped(tLMethod_ephemeral_deleteWelcomeMessage, new os0(r3));
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                arrayList7 = arrayList9;
                                                if (j9 == 0) {
                                                }
                                                if (arrayList11.isEmpty()) {
                                                }
                                                size3 = arrayList8.size();
                                                i40 = r3;
                                                while (i40 < size3) {
                                                }
                                            } else {
                                                long j11 = e;
                                                int i46 = 0;
                                                int i47 = 1;
                                                while (i47 >= 0) {
                                                    ArrayList arrayList17 = new ArrayList();
                                                    int i48 = i46;
                                                    while (true) {
                                                        sparseArrayArr2 = sparseArrayArr;
                                                        if (i48 >= sparseArrayArr2[i47].size()) {
                                                            break;
                                                        }
                                                        arrayList17.add(Integer.valueOf(sparseArrayArr2[i47].keyAt(i48)));
                                                        i48++;
                                                    }
                                                    if (encryptedChat2 != null) {
                                                        arrayList6 = new ArrayList();
                                                        int i49 = i46;
                                                        while (i49 < sparseArrayArr2[i47].size()) {
                                                            fi7 fi7Var10 = (fi7) sparseArrayArr2[i47].valueAt(i49);
                                                            int i50 = i46;
                                                            long j12 = fi7Var10.k.random_id;
                                                            if (j12 != 0 && fi7Var10.D != 10) {
                                                                arrayList6.add(Long.valueOf(j12));
                                                            }
                                                            i49++;
                                                            i46 = i50;
                                                        }
                                                    } else {
                                                        arrayList6 = null;
                                                    }
                                                    int i51 = i46;
                                                    pq7.v1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
                                                    sparseArrayArr2[i47].clear();
                                                    i47--;
                                                    i46 = i51;
                                                }
                                            }
                                            runnable.run();
                                        }
                                    };
                                    if (z12) {
                                    }
                                    if (z12) {
                                    }
                                    if (fi7Var == null) {
                                    }
                                    TimeUnit timeUnit2 = TimeUnit.HOURS;
                                    if (z6) {
                                    }
                                    alertDialog$Builder.g(xo6.M0(2131752532, r8), r8);
                                    efVar2.R = new DialogInterface.OnDismissListener() { // from class: vi
                                        @Override // android.content.DialogInterface.OnDismissListener
                                        public final void onDismiss(DialogInterface dialogInterface) {
                                            byte b22 = b42;
                                            xo1 xo1Var22 = xo1Var;
                                            switch (b22) {
                                                case 0:
                                                    xo1Var22.run();
                                                    break;
                                                case 1:
                                                    if (xo1Var22 != null) {
                                                        xo1Var22.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (xo1Var22 != null) {
                                                        xo1Var22.run();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    eVar.showDialog(efVar2);
                                    textView = (TextView) efVar2.d(-1);
                                    if (textView != null) {
                                    }
                                    textView2 = (TextView) efVar2.d(-3);
                                    if (textView2 == null) {
                                    }
                                }

                                public static ef z(LaunchActivity launchActivity) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                                    String M0 = xo6.M0(2131748353, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    efVar.X = xo6.M0(2131748354, null);
                                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(xo6.M0(2131748356, null), new mf(launchActivity, (byte) 2));
                                    return efVar;
                                }
                            }
