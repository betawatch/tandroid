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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class el {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static ef A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder W2 = cn.W2(uo6.M0(2131746869, null));
        ef efVar = alertDialog$Builder.a;
        efVar.X = W2;
        int i = d7c.F5;
        alertDialog$Builder.l(R.raw.permission_request_location, 72, d7c.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(uo6.M0(2131746865, null), new kg(activity, (byte) 0));
        alertDialog$Builder.g(uo6.M0(2131751695, null), null);
        return efVar;
    }

    public static ef B(Activity activity, boolean z, TLRPC.User user, js7 js7Var, z6c z6cVar) {
        int[] iArr = new int[1];
        String[] strArr = {uo6.M0(2131745173, null), uo6.M0(2131745172, null), uo6.M0(2131745171, null), uo6.M0(2131745170, null)};
        LinearLayout m = pl4.m(activity, 1);
        m.setPadding(0, 0, 0, cn.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(uo6.M0(2131748483, null));
        } else if (user != null) {
            textView.setText(uo6.a0(null, null, 2131748480, lvc.k(user, true)));
        } else {
            textView.setText(uo6.M0(2131748481, null));
        }
        f8c.X(textView, d7c.d5, z6cVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((uo6.a0 ? 5 : 3) | 48);
        m.addView(textView, eff.t(-2, -2, (uo6.a0 ? 5 : 3) | 48, 24, z ? 4 : 0, 24, 8));
        int i = 0;
        while (i < 4) {
            dj9 dj9Var = new dj9(activity, z6cVar);
            dj9Var.d = (byte) 42;
            dj9Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
            dj9Var.setTag(Integer.valueOf(i));
            a(dj9Var, d7c.a7, d7c.y5, z6cVar);
            dj9Var.b(strArr[i], iArr[0] == i);
            m.addView(dj9Var);
            dj9Var.setOnClickListener(new ih(iArr, m));
            i++;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, activity);
        ef efVar = alertDialog$Builder.a;
        if (z) {
            efVar.V = uo6.M0(2131748482, null);
        } else {
            int i2 = d7c.F5;
            int f = z6cVar != null ? z6cVar.f(i2) : d7c.v0(null, i2, false);
            efVar.f0 = new nwa(activity, 0);
            efVar.g0 = f;
            efVar.h0 = -1;
            if (z6cVar == null) {
                alertDialog$Builder.m(i2, null);
            }
        }
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(uo6.M0(2131745015, null), new n(iArr, js7Var, (byte) 7));
        alertDialog$Builder.h(uo6.M0(2131752532, null), null);
        return efVar;
    }

    public static h01 C(final long j, final long j2, final z6c z6cVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        h01 j3 = k09.j(eVar.getParentActivity(), false, 1, z6cVar);
        j3.R = uo6.M0(2131747489, null);
        j3.S = true;
        CharSequence[] charSequenceArr = {uo6.a0("MuteFor", null, 2131747946, uo6.G(1, "Hours", new Object[0])), uo6.a0("MuteFor", null, 2131747946, uo6.G(8, "Hours", new Object[0])), uo6.a0("MuteFor", null, 2131747946, uo6.G(2, "Days", new Object[0])), uo6.M0(2131747947, null)};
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
                t48.n(yuc.w0).T(j, i2, j2);
                e eVar2 = eVar;
                if (b61.a(eVar2)) {
                    b61.z(eVar2, i2, 0, z6cVar).j();
                }
            }
        };
        j3.O = charSequenceArr;
        j3.N = onClickListener;
        return j3;
    }

    public static void D(Context context, z6c z6cVar, cl clVar) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (context == null) {
            return;
        }
        int i = d7c.d5;
        if (z6cVar != null) {
            v0 = z6cVar.f(i);
            v02 = z6cVar.f(d7c.b5);
            z6cVar.f(d7c.sj);
            z6cVar.f(d7c.wj);
            z6cVar.f(d7c.y8);
            z6cVar.f(d7c.A8);
            z6cVar.f(d7c.c6);
            v03 = z6cVar.f(d7c.Bi);
            v04 = z6cVar.f(d7c.xi);
            v05 = z6cVar.f(d7c.zi);
        } else {
            v0 = d7c.v0(null, i, false);
            v02 = d7c.v0(null, d7c.b5, false);
            d7c.v0(null, d7c.sj, false);
            d7c.v0(null, d7c.wj, false);
            d7c.v0(null, d7c.y8, false);
            d7c.v0(null, d7c.A8, false);
            d7c.v0(null, d7c.c6, false);
            v03 = d7c.v0(null, d7c.Bi, false);
            v04 = d7c.v0(null, d7c.xi, false);
            v05 = d7c.v0(null, d7c.zi, false);
        }
        int i2 = v04;
        int i3 = v05;
        wvd wvdVar = new wvd(context, z6cVar);
        Object obj = wvdVar.b;
        ((h01) obj).x0 = false;
        int[] iArr = {30, 60, v28.E1, v28.J2, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        rk rkVar = new rk(context, z6cVar, iArr);
        rkVar.setMinValue(0);
        rkVar.setMaxValue(20);
        rkVar.setTextColor(v0);
        rkVar.setValue(0);
        byte b = 1;
        rkVar.setFormatter(new ki(iArr, b));
        mk mkVar = new mk(context, rkVar, b);
        mkVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        mkVar.addView(frameLayout, eff.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(uo6.M0(2131747944, null));
        textView.setTextColor(v0);
        yw2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, eff.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        mkVar.addView(linearLayout, eff.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        ac acVar = new ac(context, (byte) 6);
        linearLayout.addView(rkVar, eff.l(1.0f, 0, v28.s4));
        rkVar.setOnValueChangedListener(new wh((byte) 19));
        acVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(cn.o());
        int M = cn.M(8.0f);
        acVar.setBackgroundDrawable(d7c.h0(M, M, M, M, i2, i3, i3));
        acVar.setText(uo6.M0(2131753820, null));
        mkVar.addView(acVar, eff.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new xh((Object) iArr, (Object) rkVar, (Object) clVar, (Object) wvdVar, (byte) 2));
        h01 h01Var = (h01) obj;
        h01Var.Q = mkVar;
        h01Var.show();
        h01Var.o0(v02);
        h01Var.F(v02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        ef efVar = alertDialog$Builder.a;
        efVar.V = str;
        HashMap hashMap = new HashMap();
        int i = d7c.F5;
        hashMap.put("info1", Integer.valueOf(d7c.v0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(d7c.v0(null, i, false)));
        alertDialog$Builder.l(R.raw.not_available, 52, d7c.v0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        efVar.a0 = true;
        alertDialog$Builder.j(uo6.M0(2131751964, null), null);
        efVar.X = str2;
        return alertDialog$Builder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ef F(Activity activity, long j, final long j2, int i, final Runnable runnable, z6c z6cVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = cq7.w1(yuc.w0).c4;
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
            charSequenceArr = new String[]{uo6.M0(2131747445, null), uo6.M0(2131747447, null), uo6.M0(2131747446, null), uo6.M0(2131747448, null), uo6.M0(2131747444, null)};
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
                charSequenceArr2[0] = uo6.M0(2131747447, null);
                charSequenceArr2[1] = uo6.M0(2131747446, null);
                charSequenceArr2[c] = uo6.M0(2131747448, null);
                charSequenceArr2[3] = uo6.M0(2131747444, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = uo6.M0(2131747447, null);
            charSequenceArr22[1] = uo6.M0(2131747446, null);
            charSequenceArr22[c] = uo6.M0(2131747448, null);
            charSequenceArr22[3] = uo6.M0(2131747444, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout m = pl4.m(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, z6cVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            dj9 dj9Var = new dj9(activity, z6cVar);
            dj9Var.setPadding(cn.M(4.0f), i7, cn.M(4.0f), i7);
            dj9Var.setTag(Integer.valueOf(i8));
            a(dj9Var, d7c.a7, d7c.y5, z6cVar);
            dj9Var.b(charSequenceArr[i8], iArr[i7] == i8 ? 1 : i7);
            m.addView(dj9Var);
            dj9Var.setOnClickListener(new View.OnClickListener() { // from class: th
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i9 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = cq7.w1(yuc.w0).c4.edit();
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
                        t48.n(yuc.w0).f(j4, j2);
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
                        t48.n(yuc.w0).g(i13);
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
        String M0 = uo6.M0(2131747471, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(uo6.M0(2131752532, null), null);
        return efVar;
    }

    public static void G(int i, long j, ab3 ab3Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            ii iiVar = new ii(i, j, ab3Var, context, photo);
            h01 h01Var = new h01(1, (z6c) ab3Var, context, true);
            h01Var.E();
            h01Var.R = uo6.M0(2131745774, null);
            h01Var.S = true;
            CharSequence[] charSequenceArr = {uo6.M0(2131745783, null), uo6.M0(2131745789, null), uo6.M0(2131745782, null), uo6.M0(2131745791, null), uo6.M0(2131745788, null), uo6.M0(2131745786, null), uo6.M0(2131745785, null), uo6.M0(2131745787, null)};
            int[] iArr = {R.drawable.msg_clearcache, R.drawable.msg_report_fake, R.drawable.msg_report_violence, R.drawable.msg_block2, R.drawable.msg_report_drugs, R.drawable.msg_report_personal, R.drawable.msg_report_xxx, R.drawable.msg_report_other};
            ji jiVar = new ji(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, ab3Var, iiVar, (byte) 0);
            h01Var.O = charSequenceArr;
            h01Var.P = iArr;
            h01Var.N = jiVar;
            h01Var.show();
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
    public static wvd H(final Context context, final long j, long j2, int i, boolean z, final cl clVar, Runnable runnable, bl blVar, z6c z6cVar) {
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
        xl7 xl7Var;
        int[] iArr2;
        final yj yjVar;
        t7 t7Var2;
        int i2;
        yi9 yi9Var;
        int i3;
        String[] strArr2;
        vi9 vi9Var;
        xl7 xl7Var2;
        ?? r4;
        int i4;
        final h01 h01Var;
        TLRPC.User b2;
        TLRPC.UserStatus userStatus;
        boolean z2;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = yuc.h(yuc.w0).e();
        final wvd wvdVar = new wvd(context, z6cVar);
        Object obj2 = wvdVar.b;
        ((h01) obj2).x0 = false;
        final t58 t58Var = new t58(context, z6cVar);
        int i5 = blVar.a;
        int i6 = blVar.c;
        int i7 = blVar.b;
        t58Var.setTextColor(i5);
        t58Var.setTextOffset(cn.M(10.0f));
        t58Var.setItemCount(5);
        final yj yjVar2 = new yj(context, z6cVar);
        yjVar2.setWrapSelectorWheel(true);
        yjVar2.setAllItemsCount(24);
        yjVar2.setItemCount(5);
        yjVar2.setTextColor(i5);
        yjVar2.setTextOffset(-cn.M(10.0f));
        final zj zjVar = new zj(context, z6cVar);
        zjVar.setWrapSelectorWheel(true);
        zjVar.setAllItemsCount(60);
        zjVar.setItemCount(5);
        zjVar.setTextColor(i5);
        zjVar.setTextOffset(-cn.M(34.0f));
        ?? frameLayout2 = new FrameLayout(context);
        ?? vjVar = new vj(context, t58Var, yjVar2, zjVar, (byte) 1);
        vjVar.setClipToPadding(false);
        vjVar.setClipChildren(false);
        vjVar.setOrientation(1);
        frameLayout2.addView(vjVar, eff.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, eff.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        ViewGroup frameLayout4 = new FrameLayout(context);
        vjVar.addView(frameLayout4, eff.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        if (j == e) {
            r22 = 0;
            textView.setText(uo6.M0(2131745070, null));
        } else {
            r22 = 0;
            textView.setText(uo6.M0(2131745421, null));
        }
        textView.setTextColor(i5);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        frameLayout4.addView(textView, eff.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 12));
        boolean[] zArr2 = new boolean[1];
        zArr2[r22] = true;
        if (!im3.D(j) || j == e || (b2 = cq7.w1(yuc.w0).b2(Long.valueOf(j))) == null || b2.bot || (userStatus = b2.status) == null || userStatus.expires <= 0) {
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
            String k = lvc.k(b2, true);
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
            t7Var = new t7(context, null, 0, blVar.a, false, z6cVar);
            context2 = context;
            t7Var.setLongClickEnabled(z2);
            t7Var.setSubMenuOpenSide(2);
            t7Var.setIcon(R.drawable.ic_ab_other);
            t7Var.setBackground(d7c.d0(i6, 1, -1));
            viewGroup2.addView(t7Var, eff.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            t7Var.g(1, uo6.a0(null, null, 2131745412, str));
            t7Var.setContentDescription(uo6.M0(2131754834, null));
        }
        byte b = 13;
        if (t7Var != null) {
            t7Var.setOnClickListener(new s(t7Var, blVar, b));
            t7Var.setDelegate(new eg((Object) clVar, (Object) zArr, (Object) wvdVar, (byte) 0));
        }
        yi9 yi9Var2 = new yi9(context2);
        vi9 vi9Var2 = new vi9(R.raw.notify_toggle, cn.M(24.0f), cn.M(24.0f), true, null);
        vi9Var2.F(true);
        vi9Var2.h = true;
        vi9Var2.start();
        vi9Var2.I(40);
        vi9Var2.L(40);
        yi9Var2.setScaleType(ImageView.ScaleType.CENTER);
        yi9Var2.setAnimation(vi9Var2);
        yi9Var2.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
        yi9Var2.setBackground(d7c.d0(i6, 1, -1));
        viewGroup2.addView(yi9Var2, eff.d(40, 40.0f, 53, 0.0f, 8.0f, (t7Var != null ? 42 : 0) + 8, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        r8.addView(linearLayout, eff.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        char c2 = c;
        final ac acVar = new ac(context2, (byte) 1);
        linearLayout.addView(t58Var, eff.l(0.5f, 0, v28.s4));
        t58Var.setMinValue(0);
        t58Var.setMaxValue(365);
        t58Var.setWrapSelectorWheel(false);
        t58Var.setFormatter(new re3((byte) 19));
        Object obj3 = obj;
        final boolean[] zArr3 = zArr;
        final long j4 = j3;
        r58 r58Var = new r58() { // from class: tg
            @Override // r58
            public final void g(t58 t58Var2, int i8) {
                el.g(ac.this, null, 0L, 0L, j4 == j ? 1 : 0, t58Var, yjVar2, zjVar);
            }
        };
        t58Var.setOnValueChangedListener(r58Var);
        yjVar2.setMinValue(0);
        yjVar2.setMaxValue(23);
        t7 t7Var3 = t7Var;
        linearLayout.addView(yjVar2, eff.l(0.2f, 0, v28.s4));
        yjVar2.setFormatter(new re3((byte) 21));
        yjVar2.setOnValueChangedListener(r58Var);
        zjVar.setMinValue(0);
        zjVar.setMaxValue(59);
        zjVar.setValue(0);
        zjVar.setFormatter(new re3((byte) 22));
        linearLayout.addView(zjVar, eff.l(0.3f, 0, v28.s4));
        zjVar.setOnValueChangedListener(r58Var);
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
                t58Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr4 = {true};
        g(acVar, null, 0L, 0L, j4 == j ? 1 : 0, t58Var, yjVar2, zjVar);
        if (ConnectionsManager.getInstance(yuc.w0).isTestBackend()) {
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
            strArr[0] = uo6.M0(2131748139, null);
            strArr[1] = "Every minute";
            strArr[c2] = "Every 5 minutes";
            strArr[3] = uo6.M0(2131748141, null);
            strArr[4] = uo6.M0(2131748138, null);
            strArr[5] = uo6.M0(2131748142, null);
            strArr[6] = uo6.M0(2131748140, null);
            strArr[7] = uo6.M0(2131748144, null);
            strArr[8] = uo6.M0(2131748143, null);
            strArr[9] = uo6.M0(2131748137, null);
            xl7Var = null;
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
            xl7Var = null;
            strArr[0] = uo6.M0(2131748139, null);
            strArr[1] = uo6.M0(2131748141, null);
            strArr[c2] = uo6.M0(2131748138, null);
            strArr[3] = uo6.M0(2131748142, null);
            strArr[4] = uo6.M0(2131748140, null);
            strArr[5] = uo6.M0(2131748144, null);
            strArr[6] = uo6.M0(2131748143, null);
            strArr[7] = uo6.M0(2131748137, null);
        }
        String[] strArr3 = strArr;
        if (z) {
            iArr2 = iArr;
            yjVar = yjVar2;
            t7Var2 = t7Var3;
            i2 = i7;
            yi9Var = yi9Var2;
            i3 = 0;
            strArr2 = strArr3;
            vi9Var = vi9Var2;
            xl7Var2 = xl7Var;
            r4 = xl7Var2;
        } else {
            ?? frameLayout5 = new FrameLayout(context2);
            i2 = i7;
            int s = d7c.s(i2, d7c.q1(0.075f, i5));
            int[] iArr4 = iArr;
            int q1 = d7c.q1(0.1f, i5);
            ?? textView2 = new TextView(context2);
            strArr2 = strArr3;
            textView2.setTextSize(1, 13.0f);
            textView2.setTextColor(i5);
            textView2.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
            int M = cn.M(14.0f);
            int s2 = d7c.s(s, q1);
            textView2.setBackground(d7c.h0(M, M, M, M, s, s2, s2));
            textView2.setGravity(17);
            yjVar = yjVar2;
            i3 = 0;
            t7Var2 = t7Var3;
            yi9Var = yi9Var2;
            vi9Var = vi9Var2;
            xl7Var2 = new xl7(iArr4, iArr3, strArr2, textView2, (byte) 6);
            iArr2 = iArr4;
            xl7Var2.run();
            frameLayout5.addView(textView2, eff.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            r8.addView(frameLayout5, eff.o(-1, -2));
            xl7Var = textView2;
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
        acVar.setBackground(v6c.e(i8, fArr));
        r8.addView(acVar, eff.t(-1, 48, 83, 16, 15, 16, 16));
        final Calendar calendar3 = calendar;
        int i9 = i2;
        acVar.setOnClickListener(new View.OnClickListener() { // from class: oh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr4[0] = false;
                int i10 = j4 == j ? 1 : 0;
                t58 t58Var2 = t58Var;
                yj yjVar3 = yjVar;
                zj zjVar2 = zjVar;
                boolean g = el.g(null, null, 0L, 0L, i10, t58Var2, yjVar3, zjVar2);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, t58Var2.getValue());
                calendar4.set(11, yjVar3.getValue());
                calendar4.set(12, zjVar2.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                clVar.B((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], zArr3[0]);
                ((h01) wvdVar.b).z0.run();
            }
        });
        h01 h01Var2 = (h01) obj3;
        h01Var2.Q = viewGroup;
        h01Var2.show();
        h01Var2.setOnDismissListener(new rh(runnable, zArr4));
        h01Var2.o0(i9);
        h01Var2.F(i9);
        if (xl7Var != null) {
            i4 = 1;
            h01Var = h01Var2;
            xl7Var.setOnClickListener(new ti(frameLayout, z6cVar, h01Var2, (FrameLayout) r4, iArr2, strArr2, iArr3, xl7Var2));
        } else {
            i4 = 1;
            h01Var = h01Var2;
        }
        final ss5[] ss5VarArr = new ss5[i4];
        final t7 t7Var4 = t7Var2;
        final vi9 vi9Var3 = vi9Var;
        yi9Var.setOnClickListener(new View.OnClickListener() { // from class: tf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String M0;
                boolean[] zArr5 = zArr3;
                byte b3 = 0;
                boolean z3 = zArr5[0];
                zArr5[0] = !z3;
                vi9 vi9Var4 = vi9Var3;
                int i10 = vi9Var4.e0;
                if (z3) {
                    if (i10 < 40) {
                        vi9Var4.I(40);
                    }
                    vi9Var4.L(80);
                    vi9Var4.start();
                } else {
                    if (i10 >= 40) {
                        vi9Var4.I(0);
                    }
                    vi9Var4.L(40);
                    vi9Var4.start();
                }
                ss5[] ss5VarArr2 = ss5VarArr;
                ss5 ss5Var = ss5VarArr2[0];
                if (ss5Var != null) {
                    ss5Var.f(true);
                    ss5VarArr2[0] = null;
                }
                cq7 w1 = cq7.w1(yuc.w0);
                long j6 = j;
                TLRPC.User b22 = w1.b2(Long.valueOf(j6));
                TLRPC.Chat O0 = cq7.w1(yuc.w0).O0(Long.valueOf(-j6));
                ss5 ss5Var2 = new ss5(context, 3);
                ss5VarArr2[0] = ss5Var2;
                ss5Var2.t();
                ss5Var2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                ss5Var2.s(20.0f);
                ss5Var2.u(cn.M(12.0f), cn.M(4.0f), d7c.q1(0.25f, -16777216));
                if (fh2.V(O0)) {
                    M0 = uo6.M0(zArr5[0] ? 2131745416 : 2131745420, null);
                } else if (O0 != null || b22 == null) {
                    M0 = uo6.M0(zArr5[0] ? 2131745414 : 2131745418, null);
                } else if (j6 == j4) {
                    M0 = uo6.M0(zArr5[0] ? 2131745413 : 2131745417, null);
                } else {
                    M0 = uo6.a0(null, null, zArr5[0] ? 2131745415 : 2131745419, lvc.l(b22));
                }
                ss5Var2.v(M0);
                ss5Var2.d = 5000L;
                ss5Var2.p(1.0f, -((t7Var4 != null ? 42 : -8) + 20));
                ss5Var2.u0 = new pi(ss5Var2, b3);
                h01 h01Var3 = h01Var;
                h01Var3.b.setClipToPadding(false);
                h01Var3.b.setClipChildren(false);
                h01Var3.b.addView(ss5Var2, eff.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                ss5Var2.y();
            }
        });
        return wvdVar;
    }

    public static wvd I(Context context, long j, cl clVar, z6c z6cVar) {
        return H(context, j, -1L, 0, false, clVar, null, new bl(z6cVar), z6cVar);
    }

    public static void J(Context context, long j, cl clVar) {
        H(context, j, -1L, 0, false, clVar, null, new bl(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, z6c z6cVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        if (str == null) {
            str = uo6.M0(R.string.AppName, null);
        }
        ef efVar = alertDialog$Builder.a;
        efVar.V = str;
        efVar.X = str2;
        if (str3 == null) {
            alertDialog$Builder.j(uo6.M0(2131747396, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        alertDialog$Builder.j(str3, new qf(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static ef M(Context context, z6c z6cVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        ef efVar = alertDialog$Builder.a;
        efVar.V = str;
        efVar.X = charSequence;
        alertDialog$Builder.j(str2, new qf(runnable, (byte) 4));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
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

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, z6c z6cVar, os7 os7Var) {
        Activity X = cn.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        ef[] efVarArr = new ef[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        ef efVar = alertDialog$Builder.a;
        efVar.V = str;
        efVar.X = str2;
        dl dlVar = new dl(context);
        dlVar.setTextSize(1, 16.0f);
        int i2 = d7c.d5;
        f8c.X(dlVar, i2, z6cVar);
        f8c.D(dlVar, d7c.Gi, z6cVar);
        dlVar.setHint(str3);
        dlVar.setFocusable(true);
        dlVar.setInputType(147457);
        dlVar.setImeOptions(6);
        dlVar.setMaxLines(10);
        dlVar.setPadding(cn.M(16.0f), cn.M(11.0f), cn.M(16.0f), cn.M(11.0f));
        dlVar.setCursorWidth(1.5f);
        dlVar.B(d7c.k6, z6cVar);
        if (str4 != null) {
            dlVar.setText(str4);
        }
        dlVar.setOnEditorActionListener(new wg(dlVar, i, os7Var, efVarArr, currentFocus, (byte) 0));
        dlVar.addTextChangedListener(new bk(i, dlVar));
        ShapeDrawable Z = d7c.Z(cn.M(22.0f), d7c.q1(0.06f, d7c.u0(i2, z6cVar)));
        b8c K = f8c.K(0.06f, i2);
        dlVar.setBackground(Z);
        f8c.j(dlVar, Z, K, null, z6cVar);
        LinearLayout j = hd9.j(context, 1);
        j.addView(dlVar, eff.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        efVar.a = Math.min(cn.M(320.0f), (cn.q.x * 85) / 100);
        byte b = 0;
        alertDialog$Builder.j(str5, new xg(dlVar, i, os7Var, b));
        alertDialog$Builder.g(uo6.M0(2131752532, null), new re3((byte) 20));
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

    public static void P(Context context, e eVar, z6c z6cVar, os7 os7Var) {
        O(context, eVar, uo6.M0(2131744252, null), uo6.M0(2131744259, null), uo6.M0(2131744233, null), null, 12, uo6.M0(2131751676, null), z6cVar, os7Var);
    }

    public static wvd Q(Context context, long j, final cl clVar, z6c z6cVar, int i) {
        int i2;
        int i3;
        int v0 = d7c.v0(null, d7c.d5, false);
        int v02 = d7c.v0(null, d7c.b5, false);
        d7c.v0(null, d7c.sj, false);
        d7c.v0(null, d7c.wj, false);
        d7c.v0(null, d7c.y8, false);
        d7c.v0(null, d7c.A8, false);
        int i4 = d7c.c6;
        d7c.v0(null, i4, false);
        int v03 = d7c.v0(null, d7c.Bi, false);
        int v04 = d7c.v0(null, d7c.xi, false);
        d7c.v0(null, d7c.zi, false);
        if (context == null) {
            return null;
        }
        final wvd wvdVar = new wvd(context, z6cVar);
        Object obj = wvdVar.b;
        ((h01) obj).x0 = false;
        final t58 t58Var = new t58(context, z6cVar);
        t58Var.setTextColor(v0);
        t58Var.setTextOffset(cn.M(10.0f));
        t58Var.setItemCount(5);
        final wk wkVar = new wk(context, z6cVar);
        wkVar.setWrapSelectorWheel(true);
        wkVar.setAllItemsCount(24);
        wkVar.setItemCount(5);
        wkVar.setTextColor(v0);
        wkVar.setTextOffset(-cn.M(10.0f));
        final xk xkVar = new xk(context, z6cVar);
        xkVar.setWrapSelectorWheel(true);
        xkVar.setAllItemsCount(60);
        xkVar.setItemCount(5);
        xkVar.setTextColor(v0);
        xkVar.setTextOffset(-cn.M(34.0f));
        vj vjVar = new vj(context, t58Var, wkVar, xkVar, (byte) 7);
        vjVar.setOrientation(1);
        LinearLayout j2 = hd9.j(context, 1);
        vjVar.addView(j2, eff.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        textView.setText(uo6.M0(i == 1 ? 2131743823 : 2131746659, null));
        textView.setTextColor(v0);
        yw2.t(textView, 1, 20.0f);
        j2.addView(textView, eff.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new s8((byte) 2));
        TextView textView2 = new TextView(context);
        f8c.X(textView2, d7c.t6, z6cVar);
        yw2.q(14.0f, 1, 2131746658, textView2, null);
        j2.addView(textView2, eff.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new s8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        vjVar.addView(linearLayout, eff.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        lx2 lx2Var = cq7.w1(yuc.w0).r4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = lx2Var.g(timeUnit) << 1;
        final long g2 = cq7.w1(yuc.w0).r4.j.g(timeUnit) - 86400;
        final ac acVar = new ac(context, (byte) 8);
        linearLayout.addView(t58Var, eff.l(0.5f, 0, v28.s4));
        t58Var.setMinValue(0);
        t58Var.setMaxValue(365);
        t58Var.setWrapSelectorWheel(false);
        t58Var.setFormatter(new vf(i5, (byte) 1));
        final int i6 = i == 1 ? 5 : 3;
        r58 r58Var = new r58() { // from class: ph
            @Override // r58
            public final void g(t58 t58Var2, int i7) {
                el.g(ac.this, null, g, g2, i6, t58Var, wkVar, xkVar);
            }
        };
        t58Var.setOnValueChangedListener(r58Var);
        wkVar.setMinValue(0);
        wkVar.setMaxValue(23);
        linearLayout.addView(wkVar, eff.l(0.2f, 0, v28.s4));
        wkVar.setFormatter(new re3((byte) 24));
        wkVar.setOnValueChangedListener(r58Var);
        xkVar.setMinValue(0);
        xkVar.setMaxValue(59);
        xkVar.setValue(0);
        xkVar.setFormatter(new re3((byte) 25));
        linearLayout.addView(xkVar, eff.l(0.3f, 0, v28.s4));
        xkVar.setOnValueChangedListener(r58Var);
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
                t58Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr = {true};
        g(acVar, null, g, g2, i6, t58Var, wkVar, xkVar);
        acVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(cn.o());
        acVar.setBackground(v6c.e(v04, 8.0f));
        vjVar.addView(acVar, eff.t(-1, 48, 83, 16, 15, 16, 4));
        final int i7 = i6;
        acVar.setOnClickListener(new View.OnClickListener() { // from class: qh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr[0] = false;
                long j4 = g;
                long j5 = g2;
                byte b = i7;
                t58 t58Var2 = t58Var;
                wk wkVar2 = wkVar;
                xk xkVar2 = xkVar;
                boolean g3 = el.g(null, null, j4, j5, b, t58Var2, wkVar2, xkVar2);
                long epochMilli = LocalDate.now().plusDays(t58Var2.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, wkVar2.getValue());
                calendar2.set(12, xkVar2.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                clVar.B((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((h01) wvdVar.b).z0.run();
            }
        });
        slf.b(acVar, 0.02f, 1.2f);
        ac acVar2 = new ac(context, (byte) 9);
        acVar2.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        acVar2.setGravity(17);
        acVar2.setText(uo6.M0(i == 1 ? 2131748105 : 2131746656, null));
        acVar2.setTextColor(v04);
        acVar2.setTextSize(1, 14.0f);
        int M = cn.M(8.0f);
        int i8 = d7c.X5;
        int v05 = d7c.v0(null, i8, false);
        int v06 = d7c.v0(null, i3, false);
        k3a h0 = d7c.h0(M, M, M, M, v05, v06, v06);
        b8c M2 = f8c.M(i8);
        b8c M3 = f8c.M(i3);
        acVar2.setBackground(h0);
        f8c.j(acVar2, h0, M2, M3, null);
        vjVar.addView(acVar2, eff.t(-1, 48, 83, 16, 0, 16, 16));
        acVar2.setOnClickListener(new b0(zArr, clVar, wvdVar, (byte) 3));
        slf.b(acVar2, 0.02f, 1.2f);
        h01 h01Var = (h01) obj;
        h01Var.Q = vjVar;
        h01Var.show();
        h01Var.setOnDismissListener(new h5(zArr));
        h01Var.o0(i2);
        h01Var.F(i2);
        return wvdVar;
    }

    public static ef R(e eVar, z6c z6cVar) {
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        tj6 tj6Var = new tj6(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(uo6.M0(2131753938, null).replace("\n", "<br>")));
        byte b = 0;
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new qk(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        tj6Var.setText(spannableString);
        tj6Var.setTextSize(1, 16.0f);
        f8c.G(tj6Var, d7c.e5, z6cVar);
        f8c.C(tj6Var, d7c.f5, z6cVar);
        tj6Var.setPadding(cn.M(23.0f), 0, cn.M(23.0f), 0);
        tj6Var.setMovementMethod(new ym(b));
        f8c.X(tj6Var, d7c.d5, z6cVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, eVar.getParentActivity());
        alertDialog$Builder.n(tj6Var);
        String M0 = uo6.M0(2131753939, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        alertDialog$Builder.j(uo6.M0(2131753937, null), new i6(eVar, (byte) 2));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        return efVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, z6c z6cVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        alertDialog$Builder.a.V = uo6.M0(2131748226, null);
        t58 t58Var = new t58(context, null);
        t58Var.setMinValue(0);
        t58Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            t58Var.setValue(i);
        } else if (i == 30) {
            t58Var.setValue(16);
        } else if (i == 60) {
            t58Var.setValue(17);
        } else if (i == 3600) {
            t58Var.setValue(18);
        } else if (i == 86400) {
            t58Var.setValue(19);
        } else if (i == 604800) {
            t58Var.setValue(20);
        } else if (i == 0) {
            t58Var.setValue(0);
        }
        byte b = 9;
        t58Var.setFormatter(new wh(b));
        alertDialog$Builder.n(t58Var);
        alertDialog$Builder.g(uo6.M0(2131751277, null), new n(encryptedChat, t58Var, b));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, c7c c7cVar, b7c b7cVar) {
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
        f8c.F(dlVar, d7c.o5, d7c.p5, d7c.k7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.V = uo6.M0(2131747892, null);
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        byte b2 = 8;
        alertDialog$Builder.j(uo6.M0(2131751676, null), new wfa(b2));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(cn.W2(uo6.M0(2131751037, null)));
        } else {
            textView.setText(uo6.M0(2131751038, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(cn.M(23.0f), cn.M(12.0f), cn.M(23.0f), cn.M(6.0f));
        int i3 = d7c.d5;
        f8c.X(textView, i3, null);
        linearLayout.addView(textView, eff.o(-1, -2));
        dlVar.setTextSize(1, 16.0f);
        f8c.X(dlVar, i3, null);
        dlVar.setMaxLines(1);
        dlVar.setLines(1);
        dlVar.setInputType(16385);
        dlVar.setGravity(51);
        dlVar.setSingleLine(true);
        dlVar.setImeOptions(6);
        dlVar.B(d7c.A6, null);
        dlVar.setCursorSize(cn.M(20.0f));
        dlVar.setCursorWidth(1.5f);
        dlVar.setPadding(0, cn.M(4.0f), 0, 0);
        linearLayout.addView(dlVar, eff.t(-1, 36, 51, 24, 6, 24, 0));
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
        y50.s(v28.d4, hashMap, "Blue", 18347, "Cobalt");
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
        b7c i4 = b7cVar == null ? d7c.B0().i(false) : b7cVar;
        if (i4 == null || (i2 = i4.c) == 0) {
            i2 = cn.q(d7c.q0())[0];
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
            str = jz6.p((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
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
        efVar.d(-1).setOnClickListener(new ij(eVar, dlVar, b7cVar, c7cVar, efVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, cxc cxcVar) {
        if (activity == null) {
            return;
        }
        final byte b = 0;
        int v0 = d7c.v0(null, d7c.d5, false);
        int v02 = d7c.v0(null, d7c.b5, false);
        d7c.v0(null, d7c.sj, false);
        d7c.v0(null, d7c.wj, false);
        d7c.v0(null, d7c.y8, false);
        d7c.v0(null, d7c.A8, false);
        d7c.v0(null, d7c.c6, false);
        d7c.v0(null, d7c.Bi, false);
        d7c.v0(null, d7c.xi, false);
        d7c.v0(null, d7c.zi, false);
        final byte b2 = 1;
        h01 j = k09.j(activity, false, 1, null);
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
        vjVar.addView(ujVar, eff.l(0.5f, 0, v28.s4));
        ujVar.setFormatter(new wh((byte) 10));
        ujVar.setOnValueChangedListener(new r58() { // from class: fi
            @Override // r58
            public final void g(t58 t58Var, int i4) {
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
        vjVar.addView(wjVar, eff.l(0.5f, 0, v28.s4));
        wjVar.setFormatter(new wh((byte) 11));
        wjVar.setOnValueChangedListener(new r58() { // from class: fi
            @Override // r58
            public final void g(t58 t58Var, int i4) {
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
        frameLayout.addView(textView, eff.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 8));
        xjVar.addView(frameLayout, eff.t(-1, -2, 51, 22, 0, 0, 4));
        xjVar.addView(vjVar, eff.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        d81 d81Var = new d81(null, activity, true);
        d81Var.setRoundRadius(24);
        d81Var.i(uo6.M0(2131745228, null), false, true);
        d81Var.setOnClickListener(new g5(r1, b2));
        xjVar.addView(d81Var, eff.t(-1, 48, 0, 16, 12, 16, 12));
        j.Q = xjVar;
        j.show();
        j.setOnDismissListener(new yg(cxcVar, ujVar, wjVar, b2));
        j.o0(v02);
        j.F(v02);
        h01[] h01VarArr = {j};
    }

    public static ef V(Activity activity, final long j, final long j2, String str, final Runnable runnable, z6c z6cVar) {
        String[] strArr;
        final String str2 = str;
        SharedPreferences sharedPreferences = cq7.w1(yuc.w0).c4;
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
            strArr = new String[]{uo6.M0(2131743062, null), uo6.M0(2131744922, null), uo6.M0(2131748362, null), uo6.M0(2131743061, null)};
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
            strArr = new String[]{uo6.M0(2131743061, null), uo6.M0(2131743062, null), uo6.M0(2131744922, null), uo6.M0(2131748362, null), uo6.M0(2131747386, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout m = pl4.m(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            dj9 dj9Var = new dj9(activity, z6cVar);
            dj9Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
            dj9Var.setTag(Integer.valueOf(i3));
            a(dj9Var, d7c.a7, d7c.y5, z6cVar);
            dj9Var.b(strArr2[i3], iArr[0] == i3 ? z : false);
            m.addView(dj9Var);
            dj9Var.setOnClickListener(new View.OnClickListener() { // from class: kh
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = cq7.w1(yuc.w0).c4.edit();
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
                        t48.n(yuc.w0).f(j3, j2);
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
                            t48.n(yuc.w0).g(2);
                        } else if (str3.equals("vibrate_group")) {
                            t48.n(yuc.w0).g(0);
                        } else {
                            boolean equals = str3.equals("vibrate_react");
                            int i6 = yuc.w0;
                            if (equals) {
                                t48.n(i6).g(4);
                            } else {
                                t48.n(i6).g(1);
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
        String M0 = uo6.M0(2131743063, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(uo6.M0(2131752532, null), null);
        return efVar;
    }

    public static ef W(Context context, z6c z6cVar, String[] strArr, int i, String str, String str2, my2 my2Var) {
        z6c z6cVar2;
        boolean z;
        byte b = 1;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    z6cVar2 = z6cVar;
                    z = true;
                    break;
                }
            }
        }
        z6cVar2 = z6cVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar2, context);
        int i2 = d7c.F5;
        alertDialog$Builder.l(i, 72, d7c.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder W2 = cn.W2(str);
        ef efVar = alertDialog$Builder.a;
        efVar.X = W2;
        alertDialog$Builder.j(uo6.M0(z ? 2131746865 : 2131752852, null), new vh(z, (Object) context, (Object) atomicBoolean, (Object) my2Var, (byte) 0));
        alertDialog$Builder.g(uo6.M0(2131752847, null), new n(atomicBoolean, my2Var, (byte) 6));
        efVar.setOnDismissListener(new ch(atomicBoolean, my2Var, b));
        return efVar;
    }

    public static void X(int i, long j, int i2, cxc cxcVar) {
        Y(i, j, i2, cxcVar, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean Y(final int i, final long j, int i2, cxc cxcVar, long j2) {
        z6c ab3Var;
        z6c z6cVar;
        TLRPC.Chat chat;
        char c;
        Activity activity;
        long Q1 = cq7.w1(i).Q1(j);
        if (Q1 <= 0 && j > 0) {
            Q1 = im3.j(cq7.w1(i).T2(j));
        }
        long j3 = i2 * Q1;
        zfb.v(i, false).P.put(Long.valueOf(j), Integer.valueOf(i2));
        if (j3 <= 0 || j2 == j3) {
            cxcVar.a(Long.valueOf(j3));
            return false;
        }
        final long j4 = Q1;
        final yf yfVar = new yf(i, j3, j, cxcVar, j4, (byte) 1);
        if (j4 <= cq7.w1(i).d4.getLong(k09.n(j, "ask_paid_message_", "_price"), 0L)) {
            yfVar.run();
            return true;
        }
        Activity v0 = cn.v0();
        e T = LaunchActivity.T();
        if (!PhotoViewer.r0().W0()) {
            if (T == null) {
                z6cVar = null;
                String r = im3.r(i, j);
                if (fh2.o0(i, j)) {
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = (int) j4;
                Object[] objArr = new Object[1];
                objArr[c] = r;
                spannableStringBuilder.append((CharSequence) cn.W2(uo6.K("MessageLockedStarsConfirmMessage1", i3, ',', objArr)));
                spannableStringBuilder.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, uo6.M0(2131748193, null), spannableStringBuilder, uo6.M0(2131748206, null), uo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new cxc() { // from class: ig
                    @Override // cxc
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = cq7.w1(i4).d4.edit();
                            long j5 = j;
                            edit.putLong(k09.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            zfb.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        cn.g3(yfVar);
                    }
                }, z6cVar, true);
                return true;
            }
            if (!T.hasShownSheet()) {
                ab3Var = T.getResourceProvider();
                z6cVar = ab3Var;
                String r2 = im3.r(i, j);
                if (fh2.o0(i, j)) {
                    r2 = nx4.h(i, j);
                } else if (T instanceof wx1) {
                    wx1 wx1Var = (wx1) T;
                    if (wx1Var.z4 && wx1Var.a() == j && (chat = wx1Var.y4) != null) {
                        c = 0;
                        activity = v0;
                        r2 = im3.r(i, -chat.id);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        int i32 = (int) j4;
                        Object[] objArr2 = new Object[1];
                        objArr2[c] = r2;
                        spannableStringBuilder2.append((CharSequence) cn.W2(uo6.K("MessageLockedStarsConfirmMessage1", i32, ',', objArr2)));
                        spannableStringBuilder2.append((CharSequence) " ");
                        if (i2 != 1) {
                            spannableStringBuilder2.append((CharSequence) cn.W2(uo6.H(',', "MessageLockedStarsConfirmMessage2One", i32)));
                        } else {
                            spannableStringBuilder2.append((CharSequence) cn.W2(uo6.H(',', "MessageLockedStarsConfirmMessage2Many1", (int) j3)));
                            spannableStringBuilder2.append((CharSequence) " ");
                            spannableStringBuilder2.append((CharSequence) cn.W2(uo6.H(',', "MessageLockedStarsConfirmMessage2Many2", i2)));
                        }
                        f0(activity, uo6.M0(2131748193, null), spannableStringBuilder2, uo6.M0(2131748206, null), uo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new cxc() { // from class: ig
                            @Override // cxc
                            public final void a(Object obj) {
                                if (((Boolean) obj).booleanValue()) {
                                    int i4 = i;
                                    SharedPreferences.Editor edit = cq7.w1(i4).d4.edit();
                                    long j5 = j;
                                    edit.putLong(k09.n(j5, "ask_paid_message_", "_price"), j4).apply();
                                    zfb.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                                }
                                cn.g3(yfVar);
                            }
                        }, z6cVar, true);
                        return true;
                    }
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
                int i322 = (int) j4;
                Object[] objArr22 = new Object[1];
                objArr22[c] = r2;
                spannableStringBuilder22.append((CharSequence) cn.W2(uo6.K("MessageLockedStarsConfirmMessage1", i322, ',', objArr22)));
                spannableStringBuilder22.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, uo6.M0(2131748193, null), spannableStringBuilder22, uo6.M0(2131748206, null), uo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new cxc() { // from class: ig
                    @Override // cxc
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = cq7.w1(i4).d4.edit();
                            long j5 = j;
                            edit.putLong(k09.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            zfb.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        cn.g3(yfVar);
                    }
                }, z6cVar, true);
                return true;
            }
        }
        ab3Var = new ab3();
        z6cVar = ab3Var;
        String r22 = im3.r(i, j);
        if (fh2.o0(i, j)) {
        }
        c = 0;
        activity = v0;
        SpannableStringBuilder spannableStringBuilder222 = new SpannableStringBuilder();
        int i3222 = (int) j4;
        Object[] objArr222 = new Object[1];
        objArr222[c] = r22;
        spannableStringBuilder222.append((CharSequence) cn.W2(uo6.K("MessageLockedStarsConfirmMessage1", i3222, ',', objArr222)));
        spannableStringBuilder222.append((CharSequence) " ");
        if (i2 != 1) {
        }
        f0(activity, uo6.M0(2131748193, null), spannableStringBuilder222, uo6.M0(2131748206, null), uo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new cxc() { // from class: ig
            @Override // cxc
            public final void a(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    int i4 = i;
                    SharedPreferences.Editor edit = cq7.w1(i4).d4.edit();
                    long j5 = j;
                    edit.putLong(k09.n(j5, "ask_paid_message_", "_price"), j4).apply();
                    zfb.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                }
                cn.g3(yfVar);
            }
        }, z6cVar, true);
        return true;
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, cxc cxcVar) {
        z6c ab3Var;
        z6c z6cVar;
        if (arrayList.isEmpty()) {
            cxcVar.a(new HashMap());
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
            long Q1 = cq7.w1(i).Q1(longValue);
            if (Q1 <= j && longValue > j) {
                Q1 = im3.j(cq7.w1(i).T2(longValue));
            }
            hashMap.put(l, Long.valueOf(Q1));
            j2 += Q1;
            long j3 = j;
            zfb.v(i, false).P.put(l, Integer.valueOf(i2));
            if (Q1 > j3) {
                i5++;
            }
            if (Q1 > j3 && z && cq7.w1(i).d4.getLong(k09.n(longValue, "ask_paid_message_", "_price"), j3) < Q1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i6 = i3;
        long max = j2 * Math.max(1, i2);
        if (z || max <= 0) {
            cxcVar.a(hashMap);
            return false;
        }
        Activity v0 = cn.v0();
        e T = LaunchActivity.T();
        if (!PhotoViewer.r0().W0()) {
            if (T == null) {
                z6cVar = null;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) cn.W2(uo6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) cn.W2(uo6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', uo6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, uo6.M0(2131748193, null), spannableStringBuilder, uo6.M0(2131748206, null), uo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new hg(i, max, z6cVar, cxcVar, v0, arrayList, hashMap), z6cVar, true);
                return true;
            }
            if (!T.hasShownSheet()) {
                ab3Var = T.getResourceProvider();
                z6cVar = ab3Var;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) cn.W2(uo6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) cn.W2(uo6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', uo6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, uo6.M0(2131748193, null), spannableStringBuilder2, uo6.M0(2131748206, null), uo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new hg(i, max, z6cVar, cxcVar, v0, arrayList, hashMap), z6cVar, true);
                return true;
            }
        }
        ab3Var = new ab3();
        z6cVar = ab3Var;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
        spannableStringBuilder22.append((CharSequence) cn.W2(uo6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
        spannableStringBuilder22.append((CharSequence) " ");
        spannableStringBuilder22.append((CharSequence) cn.W2(uo6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', uo6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
        f0(v0, uo6.M0(2131748193, null), spannableStringBuilder22, uo6.M0(2131748206, null), uo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new hg(i, max, z6cVar, cxcVar, v0, arrayList, hashMap), z6cVar, true);
        return true;
    }

    public static void a(dj9 dj9Var, int i, int i2, z6c z6cVar) {
        for (int i3 = 0; i3 < dj9Var.getChildCount(); i3++) {
            View childAt = dj9Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                f8c.O((RadioButton) childAt, i, i2, z6cVar);
                return;
            }
        }
        dj9Var.a(d7c.u0(i, z6cVar), d7c.u0(i2, z6cVar));
    }

    public static boolean a0(int i, long j) {
        long Q1 = cq7.w1(i).Q1(j);
        if (Q1 <= 0 && j > 0) {
            Q1 = im3.j(cq7.w1(i).T2(j));
        }
        return Q1 > 0 && Q1 > cq7.w1(i).d4.getLong(k09.n(j, "ask_paid_message_", "_price"), 0L);
    }

    public static void b(t58 t58Var, t58 t58Var2, t58 t58Var3) {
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
        t58Var3.setMaxValue(i5);
        t58Var3.setMinValue(i2);
        int value = t58Var3.getValue();
        t58Var2.setMaxValue(value == i5 ? i6 : 11);
        t58Var2.setMinValue(value == i2 ? i3 : 0);
        int value2 = t58Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i5 && value2 == i6) {
            actualMaximum = Math.min(i7, actualMaximum);
        }
        t58Var.setMaxValue(actualMaximum);
        if (value == i2 && value2 == i3) {
            i = i4;
        }
        t58Var.setMinValue(i);
    }

    public static void b0(dl dlVar, ef efVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            cn.x1(dlVar);
            String obj = dlVar.getText().toString();
            int i = d7c.a;
            c7c c7cVar = new c7c();
            c7cVar.b = new File(a.h(), "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            c7cVar.a = obj;
            d7c.e0 = d7c.b1(d7c.I.m0);
            c7cVar.I = yuc.w0;
            d7c.w1(c7cVar, true, true, false);
            v28.e().k(v28.x4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), c7cVar);
            efVar.dismiss();
            SharedPreferences g1 = cq7.g1();
            if (g1.getBoolean("themehint", false)) {
                return;
            }
            g1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), uo6.M0(2131751633, null), 1).show();
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    public static long c(d81 d81Var, t58 t58Var, t58 t58Var2, t58 t58Var3, t58 t58Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((t58Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (t58Var2.getValue() - 120) % 12);
        t58Var.setMinValue(1);
        t58Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = t58Var.getValue();
        int value3 = t58Var3.getValue();
        int value4 = t58Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (d81Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            d81Var.setText(uo6.D0().w0(i + 9).format(timeInMillis));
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
                    final long l = zfb.l(tLObject);
                    if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
                        m = im3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                    } else if (tLObject instanceof TLMethod_messages_sendMultiMedia) {
                        m = im3.m(((TLMethod_messages_sendMultiMedia) tLObject).peer);
                    } else if (tLObject instanceof TLMethod_messages_sendInlineBotResult) {
                        m = im3.m(((TLMethod_messages_sendInlineBotResult) tLObject).peer);
                    } else if (tLObject instanceof TLMethod_messages_forwardMessages) {
                        m = im3.m(((TLMethod_messages_forwardMessages) tLObject).to_peer);
                    } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                        m = im3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer);
                    } else {
                        j = 0;
                        if (l > 0) {
                            zfb.v(i, false).n(new Runnable() { // from class: ni
                                @Override // java.lang.Runnable
                                public final void run() {
                                    z6c ab3Var;
                                    Activity v0 = cn.v0();
                                    e T = LaunchActivity.T();
                                    if (!PhotoViewer.r0().W0()) {
                                        if (T == null) {
                                            ab3Var = null;
                                        } else if (!T.hasShownSheet()) {
                                            ab3Var = T.getResourceProvider();
                                        }
                                        z6c z6cVar = ab3Var;
                                        int i2 = i;
                                        long j2 = j;
                                        new thb(v0, z6cVar, l, 13, im3.r(i2, j2), new wd((byte) 10), j2).show();
                                    }
                                    ab3Var = new ab3();
                                    z6c z6cVar2 = ab3Var;
                                    int i22 = i;
                                    long j22 = j;
                                    new thb(v0, z6cVar2, l, 13, im3.r(i22, j22), new wd((byte) 10), j22).show();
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
                        r0(eVar, uo6.M0(2131749008, null), uo6.M0(2131749009, null), null);
                        return null;
                    }
                    boolean z = tLObject instanceof TLRPC.TL_messages_sendMessage;
                    if (z && tL_error.text.contains("PRIVACY_PREMIUM_REQUIRED")) {
                        long m2 = im3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                        if (m2 >= 0) {
                            str2 = lvc.k(cq7.w1(i).b2(Long.valueOf(m2)), true);
                        } else {
                            TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-m2));
                            str2 = O0 != null ? O0.title : "";
                        }
                        r0(eVar == null ? LaunchActivity.R() : eVar, uo6.M0(2131748178, null), uo6.a0(null, null, 2131748179, str2), null);
                        cq7.w1(i).o2(0, m2);
                        return null;
                    }
                    boolean z2 = tLObject instanceof TLMethod_messages_initHistoryImport;
                    if (z2 || (tLObject instanceof TLMethod_messages_checkHistoryImportPeer) || (tLObject instanceof TLMethod_messages_checkHistoryImport) || (tLObject instanceof TLMethod_messages_startHistoryImport)) {
                        TLRPC.InputPeer inputPeer = z2 ? ((TLMethod_messages_initHistoryImport) tLObject).peer : tLObject instanceof TLMethod_messages_startHistoryImport ? ((TLMethod_messages_startHistoryImport) tLObject).peer : null;
                        e R = eVar == null ? LaunchActivity.R() : eVar;
                        if (tL_error.text.contains("USER_IS_BLOCKED")) {
                            r0(R, uo6.M0(2131748895, null), uo6.M0(2131748894, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("USER_NOT_MUTUAL_CONTACT")) {
                            r0(R, uo6.M0(2131748895, null), uo6.M0(2131748886, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("IMPORT_PEER_TYPE_INVALID")) {
                            if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                                r0(R, uo6.M0(2131748895, null), uo6.M0(2131748900, null), null);
                                return null;
                            }
                            r0(R, uo6.M0(2131748895, null), uo6.M0(2131748901, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("CHAT_ADMIN_REQUIRED")) {
                            r0(R, uo6.M0(2131748895, null), uo6.M0(2131748897, null), null);
                            return null;
                        }
                        if (tL_error.text.startsWith("IMPORT_FORMAT")) {
                            r0(R, uo6.M0(2131748895, null), uo6.M0(2131748899, null), null);
                            return null;
                        }
                        if (tL_error.text.startsWith("PEER_ID_INVALID")) {
                            r0(R, uo6.M0(2131748895, null), uo6.M0(2131748896, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("IMPORT_LANG_NOT_FOUND")) {
                            r0(R, uo6.M0(2131748895, null), uo6.M0(2131748898, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("IMPORT_UPLOAD_FAILED")) {
                            r0(R, uo6.M0(2131748895, null), uo6.M0(2131748893, null), null);
                            return null;
                        }
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            j0(tL_error.text, R);
                            return null;
                        }
                        r0(R, uo6.M0(2131748895, null), uo6.M0(2131751028, null) + "\n" + tL_error.text, null);
                    } else {
                        if ((tLObject instanceof TLMethod_account_saveSecureValue) || (tLObject instanceof TLMethod_account_getAuthorizationForm)) {
                            e R2 = eVar == null ? LaunchActivity.R() : eVar;
                            if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                                r0(R2, null, uo6.M0(2131748821, null), null);
                                return null;
                            }
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                r0(R2, null, uo6.M0(2131750605, null), null);
                                return null;
                            }
                            if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                                u0(R2.getParentActivity(), uo6.M0(2131743269, null), true);
                                return null;
                            }
                            r0(R2, null, uo6.M0(2131751028, null) + "\n" + tL_error.text, null);
                            return null;
                        }
                        boolean z3 = tLObject instanceof TLMethod_channels_joinChannel;
                        int i2 = v28.O0;
                        if (z3 || (tLObject instanceof TLMethod_channels_editAdmin) || (tLObject instanceof TLMethod_channels_inviteToChannel) || (tLObject instanceof TLMethod_messages_addChatUser) || (tLObject instanceof TLMethod_messages_startBot) || (tLObject instanceof TLMethod_channels_editBanned) || (tLObject instanceof TLMethod_messages_editChatDefaultBannedRights) || (tLObject instanceof TLMethod_messages_editChatAdmin) || (tLObject instanceof TLMethod_messages_migrateChat) || (tLObject instanceof TLMethod_phone_inviteToGroupCall)) {
                            String str3 = tL_error.text;
                            if (eVar != null) {
                                if (!str3.equals("CHANNELS_TOO_MUCH")) {
                                    e0(tL_error, eVar, objArr.length > 0 ? ((Boolean) objArr[0]).booleanValue() : false, objArr.length > 1 ? ((Boolean) objArr[1]).booleanValue() : false, tLObject);
                                    return null;
                                }
                                if (eVar.getParentActivity() != null) {
                                    eVar.showDialog(new ph6(5, i, null, eVar.getParentActivity(), eVar));
                                    return null;
                                }
                                if (z3 || (tLObject instanceof TLMethod_channels_inviteToChannel)) {
                                    eVar.presentFragment(new qgc(0));
                                    return null;
                                }
                                eVar.presentFragment(new qgc(1));
                                return null;
                            }
                            if (str3.equals("PEER_FLOOD")) {
                                v28.f(i).k(i2, 1);
                                return null;
                            }
                        } else {
                            if (tLObject instanceof TLMethod_messages_createChat) {
                                e R3 = eVar == null ? LaunchActivity.R() : eVar;
                                if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                    if (R3.getParentActivity() != null) {
                                        R3.showDialog(new ph6(5, i, null, R3.getParentActivity(), R3));
                                        return null;
                                    }
                                    R3.presentFragment(new qgc(2));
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
                                        R4.showDialog(new ph6(5, i, null, R4.getParentActivity(), R4));
                                        return null;
                                    }
                                    R4.presentFragment(new qgc(2));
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
                                        r0(eVar, null, uo6.M0(2131751194, null), null);
                                        return null;
                                    }
                                    t0(uo6.M0(2131751194, null), null);
                                    return null;
                                }
                            } else {
                                if (z || (tLObject instanceof TLMethod_ephemeral_sendMessage) || (tLObject instanceof TLRPC.TL_messages_sendMedia) || (tLObject instanceof TLMethod_messages_sendInlineBotResult) || (tLObject instanceof TLMethod_messages_forwardMessages) || (tLObject instanceof TLMethod_messages_sendMultiMedia) || (tLObject instanceof TLMethod_messages_sendScheduledMessages)) {
                                    long m3 = z ? im3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendMedia ? im3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer) : tLObject instanceof TLMethod_ephemeral_sendMessage ? im3.m(((TLMethod_ephemeral_sendMessage) tLObject).peer) : tLObject instanceof TLMethod_messages_sendInlineBotResult ? im3.m(((TLMethod_messages_sendInlineBotResult) tLObject).peer) : tLObject instanceof TLMethod_messages_forwardMessages ? im3.m(((TLMethod_messages_forwardMessages) tLObject).to_peer) : tLObject instanceof TLMethod_messages_sendMultiMedia ? im3.m(((TLMethod_messages_sendMultiMedia) tLObject).peer) : tLObject instanceof TLMethod_messages_sendScheduledMessages ? im3.m(((TLMethod_messages_sendScheduledMessages) tLObject).peer) : 0L;
                                    String str4 = tL_error.text;
                                    if (str4 == null || !str4.startsWith("CHAT_SEND_") || !tL_error.text.endsWith("FORBIDDEN")) {
                                        String str5 = tL_error.text;
                                        str5.getClass();
                                        switch (str5) {
                                            case "USER_BANNED_IN_CHANNEL":
                                                v28.f(i).k(i2, 5);
                                                return null;
                                            case "PEER_FLOOD":
                                                v28.f(i).k(i2, 0);
                                                return null;
                                            case "SCHEDULE_TOO_MUCH":
                                                t0(uo6.M0(2131748168, null), eVar);
                                                return null;
                                        }
                                    }
                                    String str6 = tL_error.text;
                                    TLRPC.Chat O02 = m3 < 0 ? cq7.w1(i).O0(Long.valueOf(-m3)) : null;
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

                                public static void d(t58 t58Var, t58 t58Var2, t58 t58Var3) {
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i = 1;
                                    int i2 = calendar.get(1);
                                    int i3 = calendar.get(2);
                                    int i4 = calendar.get(5);
                                    t58Var3.setMinValue(i2);
                                    int value = t58Var3.getValue();
                                    t58Var2.setMinValue(value == i2 ? i3 : 0);
                                    int value2 = t58Var2.getValue();
                                    if (value == i2 && value2 == i3) {
                                        i = i4;
                                    }
                                    t58Var.setMinValue(i);
                                }

                                public static void d0(Context context, z6c z6cVar, String str, TLRPC.WebPage webPage, final cxc cxcVar, w92 w92Var) {
                                    Activity X = cn.X(context);
                                    final View currentFocus = X != null ? X.getCurrentFocus() : null;
                                    final ef[] efVarArr = new ef[1];
                                    byte b = 0;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
                                    String M0 = uo6.M0(2131746717, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    efVar.X = uo6.M0(2131746718, null);
                                    final ik ikVar = new ik(context);
                                    ikVar.setTextSize(1, 16.0f);
                                    int i = d7c.d5;
                                    f8c.X(ikVar, i, z6cVar);
                                    f8c.D(ikVar, d7c.Gi, z6cVar);
                                    ikVar.setHint(uo6.M0(2131746716, null));
                                    ikVar.setInputType(17);
                                    ikVar.setImeOptions(6);
                                    ikVar.setMaxLines(10);
                                    ikVar.setSingleLine(false);
                                    ikVar.setPadding(cn.M(16.0f), cn.M(13.0f), cn.M(16.0f), cn.M(13.0f));
                                    ikVar.setCursorWidth(1.5f);
                                    ikVar.B(d7c.k6, z6cVar);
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
                                            cxcVar.a(trim);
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
                                    ShapeDrawable Z = d7c.Z(cn.M(22.0f), d7c.q1(0.06f, d7c.u0(i, z6cVar)));
                                    b8c K = f8c.K(0.06f, i);
                                    ikVar.setBackground(Z);
                                    f8c.j(ikVar, Z, K, null, z6cVar);
                                    LinearLayout j = hd9.j(context, 1);
                                    j.addView(ikVar, eff.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                                    int i2 = skd.f;
                                    if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                        skd skdVar = new skd(context, z6cVar);
                                        skdVar.setWebPage(webPage);
                                        j.addView(skdVar, eff.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                    }
                                    alertDialog$Builder.b();
                                    alertDialog$Builder.n(j);
                                    efVar.a = Math.min(cn.M(320.0f), (cn.q.x * 85) / 100);
                                    byte b2 = 8;
                                    alertDialog$Builder.j(uo6.M0(2131751277, null), new n(ikVar, cxcVar, b2));
                                    alertDialog$Builder.g(uo6.M0(2131752532, null), new wh(b2));
                                    if (w92Var != null) {
                                        alertDialog$Builder.h(uo6.M0(2131751521, null), new l0(w92Var, (byte) 16));
                                    }
                                    efVarArr[0] = efVar;
                                    efVar.n0 = false;
                                    efVar.setOnDismissListener(new n1(ikVar, (byte) 2));
                                    efVarArr[0].setOnShowListener(new di(ikVar, b));
                                    efVarArr[0].show();
                                    TextView textView = (TextView) efVarArr[0].d(-3);
                                    if (textView != null) {
                                        f8c.X(textView, d7c.k7, null);
                                    }
                                }

                                public static void e(TextView textView, t58 t58Var, gk gkVar, hk hkVar) {
                                    int value = t58Var.getValue();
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
                                    textView.setText(uo6.a0(null, null, 2131746738, uo6.a0(null, null, 2131746737, i > 0 ? uo6.G(i, "Days", new Object[0]) : "", i2 > 0 ? uo6.G(i2, "Hours", new Object[0]) : "", i3 > 0 ? uo6.G(i3, "Minutes", new Object[0]) : "").trim()));
                                }

                                public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
                                    AlertDialog$Builder alertDialog$Builder;
                                    ef efVar;
                                    byte b;
                                    if (tL_error == null || tL_error.code == 406 || tL_error.text == null || eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                    String M0 = uo6.M0(R.string.AppName, null);
                                    efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    String str = tL_error.text;
                                    str.getClass();
                                    b = 1;
                                    switch (str) {
                                        case "CHANNELS_ADMIN_LOCATED_TOO_MUCH":
                                            efVar.X = uo6.M0(2131748397, null);
                                            break;
                                        case "CHANNELS_ADMIN_PUBLIC_TOO_MUCH":
                                            efVar.X = uo6.M0(2131746156, null);
                                            break;
                                        case "USERS_TOO_FEW":
                                            efVar.X = uo6.M0(2131751671, null);
                                            break;
                                        case "USER_BLOCKED":
                                        case "USER_BOT":
                                        case "USER_ID_INVALID":
                                            if (!z) {
                                                efVar.X = uo6.M0(2131749031, null);
                                                break;
                                            } else {
                                                efVar.X = uo6.M0(2131752195, null);
                                                break;
                                            }
                                        case "USER_RESTRICTED":
                                            efVar.X = uo6.M0(2131743177, null);
                                            break;
                                        case "PEER_FLOOD":
                                            efVar.X = uo6.M0(2131747695, null);
                                            alertDialog$Builder.g(uo6.M0(2131747965, null), new i6(eVar, b));
                                            break;
                                        case "BOTS_TOO_MUCH":
                                            if (!z) {
                                                efVar.X = uo6.M0(2131749029, null);
                                                break;
                                            } else {
                                                efVar.X = uo6.M0(2131752193, null);
                                                break;
                                            }
                                        case "USER_KICKED":
                                        case "CHAT_ADMIN_BAN_REQUIRED":
                                            if (!(tLObject instanceof TLMethod_channels_inviteToChannel)) {
                                                efVar.X = uo6.M0(2131754470, null);
                                                break;
                                            } else {
                                                efVar.X = uo6.M0(2131754357, null);
                                                break;
                                            }
                                        case "YOU_BLOCKED_USER":
                                            efVar.X = uo6.M0(2131742188, null);
                                            break;
                                        case "USER_ADMIN_INVALID":
                                            efVar.X = uo6.M0(2131754458, null);
                                            break;
                                        case "USERS_TOO_MUCH":
                                            if (!z) {
                                                efVar.X = uo6.M0(2131749032, null);
                                                break;
                                            } else {
                                                efVar.X = uo6.M0(2131752196, null);
                                                break;
                                            }
                                        case "ADMINS_TOO_MUCH":
                                            if (!z) {
                                                efVar.X = uo6.M0(2131749030, null);
                                                break;
                                            } else {
                                                efVar.X = uo6.M0(2131752194, null);
                                                break;
                                            }
                                        case "CHANNELS_TOO_MUCH":
                                            efVar.V = uo6.M0(2131752207, null);
                                            if (!(tLObject instanceof TLMethod_channels_createChannel)) {
                                                efVar.X = uo6.M0(2131752208, null);
                                                break;
                                            } else {
                                                efVar.X = uo6.M0(2131752209, null);
                                                break;
                                            }
                                        case "USER_CHANNELS_TOO_MUCH":
                                            efVar.V = uo6.M0(2131752207, null);
                                            efVar.X = uo6.M0(2131743206, null);
                                            break;
                                        case "USER_NOT_MUTUAL_CONTACT":
                                            if (!z) {
                                                efVar.X = uo6.M0(2131749028, null);
                                                break;
                                            } else {
                                                efVar.X = uo6.M0(2131752192, null);
                                                break;
                                            }
                                        case "CHAT_ADMIN_INVITE_REQUIRED":
                                            efVar.X = uo6.M0(2131754469, null);
                                            break;
                                        case "USER_PRIVACY_RESTRICTED":
                                            if (!z2) {
                                                if (!z) {
                                                    efVar.X = uo6.M0(2131748751, null);
                                                    break;
                                                } else {
                                                    efVar.X = uo6.M0(2131748754, null);
                                                    break;
                                                }
                                            } else {
                                                efVar.X = uo6.M0(2131748753, null);
                                                break;
                                            }
                                        case "USER_ALREADY_PARTICIPANT":
                                            efVar.V = uo6.M0(2131742751, null);
                                            efVar.X = uo6.M0(2131742821, null);
                                            break;
                                        default:
                                            efVar.X = uo6.M0(2131751028, null) + "\n" + tL_error.text;
                                            break;
                                    }
                                    y50.v(null, 2131747396, alertDialog$Builder, null);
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
                                            user = cq7.w1(i).b2(Long.valueOf(tL_missingInvitee2.user_id));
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
                                    cn.h3(new pk7(i, (Object) chat, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 1), 200L);
                                }

                                public static ef f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, cxc cxcVar, z6c z6cVar, boolean z) {
                                    if (activity == null) {
                                        cxcVar.a(Boolean.FALSE);
                                        return null;
                                    }
                                    byte b = 0;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, activity);
                                    byte b2 = 1;
                                    hl2[] hl2VarArr = new hl2[1];
                                    boolean[] zArr = {false};
                                    ac acVar = new ac(activity, (byte) 10);
                                    v28.i(acVar);
                                    f8c.X(acVar, d7c.d5, z6cVar);
                                    acVar.setTextSize(1, 16.0f);
                                    acVar.setGravity((uo6.a0 ? 5 : 3) | 48);
                                    acVar.setText(charSequence);
                                    nj njVar = new nj(activity, hl2VarArr, b2);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.K = (byte) 6;
                                    alertDialog$Builder.n(njVar);
                                    TextView textView = new TextView(activity);
                                    pl4.w(textView, d7c.y8, z6cVar, 1, 20.0f);
                                    textView.setLines(1);
                                    textView.setMaxLines(1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((uo6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setText(str);
                                    njVar.addView(textView, eff.d(-1, -2.0f, (uo6.a0 ? 5 : 3) | 48, 24.0f, 8.0f, 24.0f, 0.0f));
                                    njVar.addView(acVar, eff.d(-2, -2.0f, (uo6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 6.0f));
                                    if (!TextUtils.isEmpty(charSequence2)) {
                                        hl2 hl2Var = new hl2(1, z6cVar, activity);
                                        hl2VarArr[0] = hl2Var;
                                        int i = d7c.c6;
                                        k3a d0 = d7c.d0(d7c.u0(i, z6cVar), 7, cn.M(12.0f));
                                        b8c M = f8c.M(i);
                                        hl2Var.setBackground(d0);
                                        f8c.j(hl2Var, d0, null, M, z6cVar);
                                        hl2VarArr[0].setMultiline(true);
                                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hl2VarArr[0].getCheckBoxView().getLayoutParams();
                                        layoutParams.topMargin = 0;
                                        layoutParams.gravity = (uo6.a0 ? 5 : 3) | 16;
                                        hl2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
                                        hl2VarArr[0].e(charSequence2, "", false, false, false);
                                        hl2VarArr[0].setPadding(uo6.a0 ? cn.M(4.0f) : 0, cn.M(12.0f), uo6.a0 ? 0 : cn.M(4.0f), cn.M(12.0f));
                                        njVar.addView(hl2VarArr[0], eff.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
                                        hl2VarArr[0].setOnClickListener(new zf(zArr, b));
                                    }
                                    alertDialog$Builder.j(str2, new ag(b, cxcVar, zArr));
                                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                    if (z) {
                                        efVar.Y0 = true;
                                    }
                                    efVar.show();
                                    return efVar;
                                }

                                public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, t58 t58Var, t58 t58Var2, t58 t58Var3) {
                                    long j3;
                                    int i2;
                                    long j4;
                                    int i3;
                                    int i4;
                                    int i5;
                                    boolean z;
                                    boolean z2;
                                    String G;
                                    int value = t58Var.getValue();
                                    int value2 = t58Var2.getValue();
                                    int value3 = t58Var3.getValue();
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
                                    t58Var.setMinValue(0);
                                    if (j6 > 0) {
                                        t58Var.setMaxValue(i3);
                                    }
                                    int value4 = t58Var.getValue();
                                    t58Var2.setMinValue(value4 == 0 ? i8 : 0);
                                    if (j6 > 0) {
                                        t58Var2.setMaxValue(value4 == i3 ? i4 : 23);
                                    }
                                    int value5 = t58Var2.getValue();
                                    t58Var3.setMinValue((value4 == 0 && value5 == i8) ? i9 : 0);
                                    if (j6 > 0) {
                                        t58Var3.setMaxValue((value4 == i3 && value5 == i4) ? i7 : 59);
                                    }
                                    int value6 = t58Var3.getValue();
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
                                        textView.setText(uo6.D0().w0((i * 3) + (value4 == 0 ? 0 : i2 == i10 ? 1 : 2)).format(timeInMillis2));
                                    }
                                    if (textView2 != null) {
                                        int i11 = (int) ((timeInMillis2 - j3) / 1000);
                                        if (i11 > 86400) {
                                            z2 = false;
                                            G = uo6.G(Math.round(i11 / 86400.0f), "DaysSchedule", new Object[0]);
                                        } else {
                                            z2 = false;
                                            z2 = false;
                                            z2 = false;
                                            G = i11 >= 3600 ? uo6.G(Math.round(i11 / 3600.0f), "HoursSchedule", new Object[0]) : i11 >= 60 ? uo6.G(Math.round(i11 / 60.0f), "MinutesSchedule", new Object[0]) : uo6.G(i11, "SecondsSchedule", new Object[0]);
                                        }
                                        if (textView2.getTag() != null) {
                                            z = true;
                                            Object[] objArr = new Object[1];
                                            objArr[z2 ? 1 : 0] = G;
                                            textView2.setText(uo6.a0("VoipChannelScheduleInfo", null, 2131742908, objArr));
                                        } else {
                                            z = true;
                                            Object[] objArr2 = new Object[1];
                                            objArr2[z2 ? 1 : 0] = G;
                                            textView2.setText(uo6.a0("VoipGroupScheduleInfo", null, 2131742787, objArr2));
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
                                /* JADX WARN: Type inference failed for: r14v6, types: [java.lang.String, we, z6c] */
                                /* JADX WARN: Type inference failed for: r14v7 */
                                /* JADX WARN: Type inference failed for: r16v1 */
                                /* JADX WARN: Type inference failed for: r16v2, types: [boolean] */
                                /* JADX WARN: Type inference failed for: r16v3 */
                                /* JADX WARN: Type inference failed for: r17v0, types: [hl2] */
                                /* JADX WARN: Type inference failed for: r23v0, types: [hl2] */
                                /* JADX WARN: Type inference failed for: r29v0, types: [org.telegram.ui.ActionBar.e] */
                                /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
                                /* JADX WARN: Type inference failed for: r9v0 */
                                /* JADX WARN: Type inference failed for: r9v1 */
                                /* JADX WARN: Type inference failed for: r9v5, types: [hl2[]] */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void g0(e eVar, long j, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final boolean z, TLRPC.ChatFull chatFull, final js7 js7Var, z6c z6cVar) {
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
                                    ?? alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, eVar.getParentActivity());
                                    SharedPreferences sharedPreferences = cq7.w1(eVar.getCurrentAccount()).c4;
                                    int i = 1;
                                    if (encryptedChat == null) {
                                        j2 = j;
                                        if (!jz6.x("dialog_bar_report", j2, sharedPreferences, false)) {
                                            z2 = false;
                                            ef efVar = alertDialog$Builder.a;
                                            if (user == null) {
                                                efVar.V = uo6.a0("BlockUserTitle", null, 2131753639, lvc.k(user, true));
                                                efVar.X = cn.W2(uo6.a0("BlockUserAlert", null, 2131753645, lvc.k(user, true)));
                                                String M02 = uo6.M0(2131753647, null);
                                                int i2 = 2;
                                                r9 = new hl2[2];
                                                int i3 = 0;
                                                ?? linearLayout = new LinearLayout(eVar.getParentActivity());
                                                linearLayout.setOrientation(1);
                                                int i4 = 0;
                                                while (i4 < i2) {
                                                    if (i4 != 0 || z2) {
                                                        hl2 hl2Var = new hl2(i, z6cVar, eVar.getParentActivity());
                                                        r9[i4] = hl2Var;
                                                        hl2Var.setBackgroundDrawable(d7c.L0(i3));
                                                        r9[i4].setTag(Integer.valueOf(i4));
                                                        if (i4 == 0) {
                                                            r9[i4].e(uo6.M0(2131751425, null), "", true, false, false);
                                                            str2 = M02;
                                                        } else {
                                                            str2 = M02;
                                                            r9[i4].e(uo6.a0("DeleteThisChat", null, 2131751405, new Object[i3]), "", true, false, false);
                                                        }
                                                        byte b = 0;
                                                        r9[i4].setPadding(uo6.a0 ? cn.M(16.0f) : cn.M(8.0f), 0, uo6.a0 ? cn.M(8.0f) : cn.M(16.0f), 0);
                                                        linearLayout.addView(r9[i4], eff.o(-1, -2));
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
                                                    efVar.V = uo6.M0(2131745762, null);
                                                    if (!fh2.T(chat) || chat.megagroup) {
                                                        efVar.X = uo6.M0(2131745766, null);
                                                    } else {
                                                        efVar.X = uo6.M0(2131745767, null);
                                                    }
                                                } else {
                                                    efVar.V = uo6.M0(2131745751, null);
                                                    if (chatFull != null) {
                                                        TLRPC.ChannelLocation channelLocation = chatFull.location;
                                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                            str = null;
                                                            efVar.X = cn.W2(uo6.a0("ReportUnrelatedGroupText", null, 2131745750, ((TLRPC.TL_channelLocation) channelLocation).address));
                                                        }
                                                    }
                                                    str = null;
                                                    efVar.X = uo6.M0(2131745749, null);
                                                }
                                                M0 = uo6.M0(2131745792, str);
                                                r9 = str;
                                                r14 = str;
                                            }
                                            final hl2[] hl2VarArr = r9;
                                            final long j3 = j2;
                                            alertDialog$Builder.j(M0, new we() { // from class: gg
                                                @Override // we
                                                public final void y(ef efVar2, int i5) {
                                                    hl2 hl2Var2;
                                                    TLRPC.User user2 = TLRPC.User.this;
                                                    k5 k5Var = accountInstance;
                                                    if (user2 != null) {
                                                        cq7.w1(k5Var.a).u(user2.id);
                                                    }
                                                    hl2[] hl2VarArr2 = hl2VarArr;
                                                    long j4 = j3;
                                                    TLRPC.Chat chat2 = chat;
                                                    if (hl2VarArr2 == null || ((hl2Var2 = hl2VarArr2[0]) != null && hl2Var2.b())) {
                                                        cq7.w1(k5Var.a).F4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                                    }
                                                    js7 js7Var2 = js7Var;
                                                    if (hl2VarArr2 != null && !hl2VarArr2[1].b()) {
                                                        js7Var2.a(0);
                                                        return;
                                                    }
                                                    if (chat2 == null) {
                                                        cq7.w1(k5Var.a).V(0, j4, false);
                                                    } else if (fh2.r0(chat2)) {
                                                        cq7.w1(k5Var.a).V(0, j4, false);
                                                    } else {
                                                        int i6 = k5Var.a;
                                                        cq7.w1(i6).e0(-j4, cq7.w1(i6).b2(Long.valueOf(yuc.h(i6).e())));
                                                    }
                                                    js7Var2.a(1);
                                                }
                                            });
                                            alertDialog$Builder.g(uo6.M0(2131752532, r14), r14);
                                            eVar.showDialog(efVar);
                                            textView = (TextView) efVar.d(-1);
                                            if (textView == null) {
                                                f8c.X(textView, d7c.k7, r14);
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
                                    final hl2[] hl2VarArr2 = r9;
                                    final long j32 = j2;
                                    alertDialog$Builder.j(M0, new we() { // from class: gg
                                        @Override // we
                                        public final void y(ef efVar22, int i5) {
                                            hl2 hl2Var2;
                                            TLRPC.User user2 = TLRPC.User.this;
                                            k5 k5Var = accountInstance;
                                            if (user2 != null) {
                                                cq7.w1(k5Var.a).u(user2.id);
                                            }
                                            hl2[] hl2VarArr22 = hl2VarArr2;
                                            long j4 = j32;
                                            TLRPC.Chat chat2 = chat;
                                            if (hl2VarArr22 == null || ((hl2Var2 = hl2VarArr22[0]) != null && hl2Var2.b())) {
                                                cq7.w1(k5Var.a).F4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                            }
                                            js7 js7Var2 = js7Var;
                                            if (hl2VarArr22 != null && !hl2VarArr22[1].b()) {
                                                js7Var2.a(0);
                                                return;
                                            }
                                            if (chat2 == null) {
                                                cq7.w1(k5Var.a).V(0, j4, false);
                                            } else if (fh2.r0(chat2)) {
                                                cq7.w1(k5Var.a).V(0, j4, false);
                                            } else {
                                                int i6 = k5Var.a;
                                                cq7.w1(i6).e0(-j4, cq7.w1(i6).b2(Long.valueOf(yuc.h(i6).e())));
                                            }
                                            js7Var2.a(1);
                                        }
                                    });
                                    alertDialog$Builder.g(uo6.M0(2131752532, r14), r14);
                                    eVar.showDialog(efVar2);
                                    textView = (TextView) efVar2.d(-1);
                                    if (textView == null) {
                                    }
                                }

                                public static boolean h(Context context, int i, long j, boolean z) {
                                    TLRPC.Chat O0;
                                    if (!im3.y(j) || (O0 = cq7.w1(i).O0(Long.valueOf(-j))) == null || !O0.slowmode_enabled || fh2.N(O0)) {
                                        return false;
                                    }
                                    if (!z) {
                                        TLRPC.ChatFull P0 = cq7.w1(i).P0(O0.id);
                                        if (P0 == null) {
                                            P0 = qs7.a0(i).H0(O0.id, fh2.T(O0), new CountDownLatch(1), false, false, 0);
                                        }
                                        if (P0 != null && P0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                                            z = true;
                                        }
                                    }
                                    if (!z) {
                                        return false;
                                    }
                                    K(context, O0.title, uo6.M0(2131744829, null)).o();
                                    return true;
                                }

                                public static void h0(wx1 wx1Var, qh7 qh7Var, long j, z6c z6cVar, vo1 vo1Var) {
                                    if (wx1Var.getParentActivity() == null || qh7Var == null) {
                                        return;
                                    }
                                    k5 accountInstance = wx1Var.getAccountInstance();
                                    TLRPC.User b2 = j > 0 ? cq7.w1(accountInstance.a).b2(Long.valueOf(j)) : null;
                                    TLRPC.Chat O0 = j < 0 ? cq7.w1(accountInstance.a).O0(Long.valueOf(-j)) : null;
                                    if (b2 == null && O0 == null) {
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, wx1Var.getParentActivity());
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.Q0 = false;
                                    efVar.R = new n1(vo1Var, (byte) 3);
                                    efVar.V = uo6.M0(2131753646, null);
                                    byte b = 1;
                                    if (b2 != null) {
                                        efVar.X = cn.W2(uo6.a0("BlockUserReplyAlert", null, 2131753640, lvc.k(b2, true)));
                                    } else {
                                        efVar.X = cn.W2(uo6.a0("BlockUserReplyAlert", null, 2131753640, O0.title));
                                    }
                                    LinearLayout linearLayout = new LinearLayout(wx1Var.getParentActivity());
                                    linearLayout.setOrientation(1);
                                    hl2[] hl2VarArr = {new hl2(1, z6cVar, wx1Var.getParentActivity())};
                                    hl2VarArr[0].setBackgroundDrawable(d7c.L0(false));
                                    hl2VarArr[0].setTag(0);
                                    hl2VarArr[0].e(uo6.M0(2131751425, null), "", true, false, false);
                                    hl2VarArr[0].setPadding(uo6.a0 ? cn.M(16.0f) : cn.M(8.0f), 0, uo6.a0 ? cn.M(8.0f) : cn.M(16.0f), 0);
                                    linearLayout.addView(hl2VarArr[0], eff.o(-1, -2));
                                    hl2VarArr[0].setOnClickListener(new fg(hl2VarArr, b));
                                    alertDialog$Builder.n(linearLayout);
                                    alertDialog$Builder.j(uo6.M0(2131753649, null), new fj(b2, accountInstance, wx1Var, O0, qh7Var, hl2VarArr, z6cVar));
                                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                    wx1Var.showDialog(efVar);
                                    TextView textView = (TextView) efVar.d(-1);
                                    if (textView != null) {
                                        f8c.X(textView, d7c.k7, null);
                                    }
                                }

                                public static ef i(Activity activity, al alVar) {
                                    if (yuc.c() < 2) {
                                        return null;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                    ef efVar = alertDialog$Builder.a;
                                    ge geVar = efVar.M0;
                                    ef[] efVarArr = new ef[1];
                                    LinearLayout m = pl4.m(activity, 1);
                                    int i = 0;
                                    while (true) {
                                        byte b = 4;
                                        if (i >= 4) {
                                            efVar.V = uo6.M0(2131745227, null);
                                            alertDialog$Builder.n(m);
                                            alertDialog$Builder.j(uo6.M0(2131752532, null), null);
                                            efVarArr[0] = efVar;
                                            return efVar;
                                        }
                                        if (yuc.h(i).f() != null) {
                                            l5 l5Var = new l5(activity, false);
                                            l5Var.f = i;
                                            TLRPC.User f = yuc.h(i).f();
                                            le0 le0Var = l5Var.e;
                                            le0Var.q(f);
                                            l5Var.a.l(h03.m(0, f.first_name, f.last_name), false);
                                            yg0 yg0Var = l5Var.c;
                                            yg0Var.getImageReceiver().d = i;
                                            yg0Var.g(f, le0Var);
                                            l5Var.d.setVisibility(4);
                                            l5Var.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
                                            l5Var.setBackgroundDrawable(d7c.L0(false));
                                            m.addView(l5Var, eff.o(-1, 50));
                                            l5Var.setOnClickListener(new b0(efVarArr, geVar, alVar, b));
                                        }
                                        i++;
                                    }
                                }

                                public static void i0(Context context, int i, long j) {
                                    h01 h = hd9.h(1, null, context, false);
                                    LinearLayout j2 = hd9.j(context, 1);
                                    j2.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(8.0f));
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    frameLayout.setClipChildren(false);
                                    frameLayout.setClipToPadding(false);
                                    j2.addView(frameLayout, eff.t(-1, 92, 17, 0, 0, 0, 0));
                                    FrameLayout frameLayout2 = new FrameLayout(context);
                                    ImageView imageView = new ImageView(context);
                                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                                    imageView.setImageResource(R.drawable.story_link);
                                    imageView.setScaleX(2.0f);
                                    imageView.setScaleY(2.0f);
                                    frameLayout2.addView(imageView, eff.e(-1, -1, 17));
                                    int M = cn.M(80.0f);
                                    int i2 = d7c.xi;
                                    ShapeDrawable I = d7c.I(M, d7c.v0(null, i2, false));
                                    b8c M2 = f8c.M(i2);
                                    frameLayout2.setBackground(I);
                                    f8c.j(frameLayout2, I, M2, null, null);
                                    frameLayout.addView(frameLayout2, eff.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
                                    TextView textView = new TextView(context);
                                    int i3 = d7c.A6;
                                    pl4.w(textView, i3, null, 1, 20.0f);
                                    textView.setText(uo6.M0(2131752567, null));
                                    textView.setGravity(17);
                                    TextView l = hd9.l(j2, textView, eff.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
                                    f8c.X(l, i3, null);
                                    l.setTextSize(1, 14.0f);
                                    hd9.q(null, null, 2131752568, new Object[]{im3.k(i, j)}, l);
                                    l.setGravity(17);
                                    j2.addView(l, eff.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
                                    d81 d81Var = new d81(null, context, true);
                                    d81Var.i(uo6.M0(2131752569, null), false, true);
                                    j2.addView(d81Var, eff.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
                                    h.Q = j2;
                                    d81Var.setOnClickListener(new ej(i, d81Var, h, j));
                                    h.E();
                                    h.show();
                                }

                                public static ef j(Context context, z6c z6cVar) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
                                    String M0 = uo6.M0(2131754196, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.X = M0;
                                    int i = d7c.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, d7c.v0(null, i, false), null);
                                    alertDialog$Builder.m(i, null);
                                    alertDialog$Builder.j(uo6.M0(2131746865, null), new li(context, (byte) 0));
                                    alertDialog$Builder.g(uo6.M0(2131751695, null), null);
                                    return efVar;
                                }

                                public static void j0(String str, e eVar) {
                                    if (str == null || !str.startsWith("FLOOD_WAIT") || eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    int intValue = Utilities.z(str).intValue();
                                    String G = intValue < 60 ? uo6.G(intValue, "Seconds", new Object[0]) : uo6.G(intValue / 60, "Minutes", new Object[0]);
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                    String M0 = uo6.M0(R.string.AppName, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    efVar.X = uo6.a0("FloodWaitTime", null, 2131750604, G);
                                    alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                                    eVar.showDialog(efVar, true, null);
                                }

                                public static void k(Context context, z6c z6cVar, cl clVar) {
                                    int v0;
                                    int v02;
                                    int v03;
                                    int v04;
                                    int v05;
                                    if (context == null) {
                                        return;
                                    }
                                    int i = d7c.d5;
                                    if (z6cVar != null) {
                                        v0 = z6cVar.f(i);
                                        v02 = z6cVar.f(d7c.b5);
                                        z6cVar.f(d7c.sj);
                                        z6cVar.f(d7c.wj);
                                        z6cVar.f(d7c.y8);
                                        z6cVar.f(d7c.A8);
                                        z6cVar.f(d7c.c6);
                                        v03 = z6cVar.f(d7c.Bi);
                                        v04 = z6cVar.f(d7c.xi);
                                        v05 = z6cVar.f(d7c.zi);
                                    } else {
                                        v0 = d7c.v0(null, i, false);
                                        v02 = d7c.v0(null, d7c.b5, false);
                                        d7c.v0(null, d7c.sj, false);
                                        d7c.v0(null, d7c.wj, false);
                                        d7c.v0(null, d7c.y8, false);
                                        d7c.v0(null, d7c.A8, false);
                                        d7c.v0(null, d7c.c6, false);
                                        v03 = d7c.v0(null, d7c.Bi, false);
                                        v04 = d7c.v0(null, d7c.xi, false);
                                        v05 = d7c.v0(null, d7c.zi, false);
                                    }
                                    int i2 = v04;
                                    int i3 = v05;
                                    int i4 = v02;
                                    int i5 = v03;
                                    wvd wvdVar = new wvd(context, z6cVar);
                                    Object obj = wvdVar.b;
                                    ((h01) obj).x0 = false;
                                    int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
                                    lk lkVar = new lk(context, z6cVar, iArr);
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
                                    mkVar.addView(frameLayout, eff.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(context);
                                    textView.setText(uo6.M0(2131753831, null));
                                    textView.setTextColor(v0);
                                    yw2.t(textView, 1, 20.0f);
                                    frameLayout.addView(textView, eff.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new s8((byte) 9));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    mkVar.addView(linearLayout, eff.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    nk nkVar = new nk(context, z, z, false, (byte) 0);
                                    linearLayout.addView(lkVar, eff.l(1.0f, 0, v28.s4));
                                    nkVar.setPadding(0, 0, 0, 0);
                                    nkVar.setGravity(17);
                                    nkVar.setTextColor(i5);
                                    nkVar.setTextSize(cn.M(14.0f));
                                    nkVar.setTypeface(cn.o());
                                    int M = cn.M(8.0f);
                                    nkVar.setBackgroundDrawable(d7c.h0(M, M, M, M, i2, i3, i3));
                                    mkVar.addView(nkVar, eff.t(-1, 48, 83, 16, 15, 16, 16));
                                    nkVar.setText(uo6.M0(2131751357, null));
                                    lkVar.setOnValueChangedListener(new l0(nkVar, (byte) 17));
                                    nkVar.setOnClickListener(new xh((Object) iArr, (Object) lkVar, (Object) clVar, (Object) wvdVar, (byte) 1));
                                    h01 h01Var = (h01) obj;
                                    h01Var.Q = mkVar;
                                    h01Var.show();
                                    h01Var.o0(i4);
                                    h01Var.F(i4);
                                }

                                public static void k0(Context context, z6c z6cVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
                                    TLObject f2 = cq7.w1(i).f2(j);
                                    LinearLayout j2 = hd9.j(context, 1);
                                    j2.addView(new ncb(context, starGift, f2), eff.t(-1, -2, 48, 0, -4, 0, 0));
                                    TextView textView = new TextView(context);
                                    f8c.X(textView, d7c.d5, z6cVar);
                                    textView.setTextSize(1, 16.0f);
                                    hd9.q(null, null, 2131749265, new Object[]{im3.G(null, null, f2)}, textView);
                                    j2.addView(textView, eff.t(-1, -2, 48, 24, 0, 24, 4));
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
                                    alertDialog$Builder.n(j2);
                                    alertDialog$Builder.j(uo6.M0(2131749266, null), new qf(runnable, (byte) 1));
                                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                    alertDialog$Builder.o();
                                }

                                public static wvd l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, cxc cxcVar, Runnable runnable, boolean z, boolean z2, z6c z6cVar) {
                                    if (context == null) {
                                        return null;
                                    }
                                    wvd wvdVar = new wvd(context, z6cVar);
                                    Object obj = wvdVar.b;
                                    byte b = 0;
                                    ((h01) obj).x0 = false;
                                    t58 t58Var = new t58(context, z6cVar);
                                    t58Var.setTextOffset(cn.M(10.0f));
                                    t58Var.setItemCount(5);
                                    t58 t58Var2 = new t58(context, z6cVar);
                                    t58Var2.setItemCount(5);
                                    t58Var2.setTextOffset(-cn.M(10.0f));
                                    t58 t58Var3 = new t58(context, z6cVar);
                                    t58Var3.setItemCount(5);
                                    t58Var3.setTextOffset(-cn.M(24.0f));
                                    dk dkVar = new dk(context, t58Var, t58Var2, t58Var3);
                                    dkVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    dkVar.addView(frameLayout, eff.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(context);
                                    textView.setText(str);
                                    pl4.w(textView, d7c.d5, z6cVar, 1, 20.0f);
                                    frameLayout.addView(textView, eff.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new s8((byte) 1));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setGravity(17);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    dkVar.addView(linearLayout, eff.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    Calendar calendar = Calendar.getInstance();
                                    int i = calendar.get(1) - 149;
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i2 = calendar.get(5);
                                    int i3 = calendar.get(2);
                                    int i4 = calendar.get(1);
                                    int i5 = i4 + 1;
                                    uf ufVar = new uf(t58Var3, i5, t58Var, t58Var2, i4, i3, i2);
                                    System.currentTimeMillis();
                                    ek ekVar = new ek(context);
                                    linearLayout.addView(t58Var, eff.l(0.25f, 0, v28.s4));
                                    t58Var.setMinValue(1);
                                    t58Var.setMaxValue(31);
                                    t58Var.setWrapSelectorWheel(false);
                                    t58Var.setFormatter(new re3((byte) 17));
                                    l0 l0Var = new l0(ufVar, (byte) 11);
                                    t58Var.setOnScrollListener(l0Var);
                                    t58Var2.setMinValue(0);
                                    t58Var2.setMaxValue(11);
                                    t58Var2.setWrapSelectorWheel(false);
                                    linearLayout.addView(t58Var2, eff.l(0.5f, 0, v28.s4));
                                    t58Var2.setFormatter(new re3((byte) 18));
                                    t58Var2.setOnScrollListener(l0Var);
                                    t58Var3.setMinValue(i);
                                    t58Var3.setMaxValue(i5);
                                    t58Var3.setWrapSelectorWheel(false);
                                    t58Var3.setFormatter(new vf(i5, b));
                                    linearLayout.addView(t58Var3, eff.l(0.25f, 0, v28.s4));
                                    t58Var3.setOnScrollListener(l0Var);
                                    if (tL_birthday != null) {
                                        t58Var.setValue(tL_birthday.day);
                                        t58Var2.setValue(tL_birthday.month - 1);
                                        if ((tL_birthday.flags & 1) != 0) {
                                            t58Var3.setValue(tL_birthday.year);
                                        } else {
                                            t58Var3.setValue(i5);
                                        }
                                    } else {
                                        t58Var.setValue(calendar.get(5));
                                        t58Var2.setValue(calendar.get(2));
                                        t58Var3.setValue(i5);
                                    }
                                    ufVar.run();
                                    if (runnable != null) {
                                        FrameLayout frameLayout2 = new FrameLayout(context);
                                        tj6 tj6Var = new tj6(context, null);
                                        tj6Var.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                                        tj6Var.setTextSize(1, 13.0f);
                                        f8c.X(tj6Var, d7c.k5, z6cVar);
                                        f8c.G(tj6Var, d7c.Rc, z6cVar);
                                        tj6Var.setGravity(17);
                                        frameLayout2.addView(tj6Var, eff.e(-2, -2, 17));
                                        dkVar.addView(frameLayout2, eff.o(-1, -2));
                                        int i6 = yuc.w0;
                                        cf cfVar = new cf(i6, (Object) tj6Var, (byte) 1);
                                        cfVar.run();
                                        v28.f(i6).h(frameLayout2, v28.m0, new fj2(cfVar, (byte) 2));
                                        h03.r(i6).D(false);
                                    }
                                    if (z) {
                                        d81 d81Var = new d81(z6cVar, context, false);
                                        d81Var.i(uo6.M0(2131751593, null), false, true);
                                        d81Var.setOnClickListener(new wf(t58Var3, i5, ufVar, b));
                                        dkVar.addView(d81Var, eff.t(-1, 48, 83, 16, 15, 16, 4));
                                    }
                                    ekVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                                    ekVar.setGravity(17);
                                    f8c.X(ekVar, d7c.Bi, z6cVar);
                                    ekVar.setTextSize(1, 14.0f);
                                    ekVar.setTypeface(cn.o());
                                    ekVar.setText(str2);
                                    int M = cn.M(24.0f);
                                    int i7 = d7c.xi;
                                    int u0 = d7c.u0(i7, z6cVar);
                                    int i8 = d7c.zi;
                                    int u02 = d7c.u0(i8, z6cVar);
                                    k3a h0 = d7c.h0(M, M, M, M, u0, u02, u02);
                                    b8c M2 = f8c.M(i7);
                                    b8c M3 = f8c.M(i8);
                                    ekVar.setBackground(h0);
                                    f8c.j(ekVar, h0, M2, M3, z6cVar);
                                    slf.b(ekVar, 0.02f, 1.2f);
                                    dkVar.addView(ekVar, eff.t(-1, 48, 83, 16, z ? 0 : 15, 16, z2 ? 0 : 16));
                                    ekVar.setOnClickListener(new xf(t58Var, t58Var2, t58Var3, i5, wvdVar, cxcVar));
                                    if (z2) {
                                        d81 d81Var2 = new d81(z6cVar, context, false);
                                        d81Var2.i(uo6.M0(2131753669, null), false, true);
                                        d81Var2.f();
                                        d81Var2.setOnClickListener(new s(wvdVar, cxcVar, (byte) 12));
                                        dkVar.addView(d81Var2, eff.t(-1, 48, 83, 16, 4, 16, 16));
                                    }
                                    ((h01) obj).Q = dkVar;
                                    return wvdVar;
                                }

                                public static void l0(Context context, z6c z6cVar, String str, boolean z, final vwc vwcVar) {
                                    if (cn.G1(context)) {
                                        final byte b = 1;
                                        final ef[] efVarArr = new ef[1];
                                        final byte b2 = 0;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
                                        String M0 = uo6.M0(2131747344, null);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.V = M0;
                                        TextView textView = new TextView(context);
                                        textView.setText(str);
                                        textView.setTextSize(1, 14.0f);
                                        int i = d7c.d5;
                                        f8c.X(textView, i, z6cVar);
                                        textView.setGravity(17);
                                        textView.setMaxLines(5);
                                        textView.setEllipsize(TextUtils.TruncateAt.END);
                                        textView.setPadding(cn.M(14.0f), cn.M(12.0f), cn.M(14.0f), cn.M(12.0f));
                                        ShapeDrawable Z = d7c.Z(cn.M(22.0f), d7c.q1(0.06f, d7c.u0(i, z6cVar)));
                                        b8c K = f8c.K(0.06f, i);
                                        textView.setBackground(Z);
                                        f8c.j(textView, Z, K, null, z6cVar);
                                        final hl2 hl2Var = new hl2(1, z6cVar, context);
                                        hl2Var.setMultiline(true);
                                        hl2Var.getTextView().getLayoutParams().width = -1;
                                        hl2Var.getTextView().setSingleLine(false);
                                        hl2Var.getTextView().setMaxLines(3);
                                        hl2Var.getTextView().setTextSize(1, 16.0f);
                                        hl2Var.e(uo6.M0(z ? 2131752820 : 2131752819, null), "", false, false, false);
                                        hl2Var.setOnClickListener(new nf(hl2Var, b2));
                                        LinearLayout linearLayout = new LinearLayout(context);
                                        linearLayout.setOrientation(1);
                                        linearLayout.addView(textView, eff.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                        linearLayout.addView(hl2Var, eff.t(-1, -2, 3, 8, 6, 8, 4));
                                        alertDialog$Builder.n(linearLayout);
                                        efVar.a = Math.min(cn.M(320.0f), (cn.q.x * 85) / 100);
                                        alertDialog$Builder.j(uo6.M0(2131747382, null), new we() { // from class: of
                                            @Override // we
                                            public final void y(ef efVar2, int i2) {
                                                byte b3 = b2;
                                                ef[] efVarArr2 = efVarArr;
                                                hl2 hl2Var2 = hl2Var;
                                                vwc vwcVar2 = vwcVar;
                                                switch (b3) {
                                                    case 0:
                                                        vwcVar2.a(Boolean.TRUE, Boolean.valueOf(hl2Var2.b()));
                                                        ef efVar3 = efVarArr2[0];
                                                        if (efVar3 != null) {
                                                            efVar3.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        vwcVar2.a(Boolean.FALSE, Boolean.valueOf(hl2Var2.b()));
                                                        ef efVar4 = efVarArr2[0];
                                                        if (efVar4 != null) {
                                                            efVar4.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(uo6.M0(2131752532, null), new we() { // from class: of
                                            @Override // we
                                            public final void y(ef efVar2, int i2) {
                                                byte b3 = b;
                                                ef[] efVarArr2 = efVarArr;
                                                hl2 hl2Var2 = hl2Var;
                                                vwc vwcVar2 = vwcVar;
                                                switch (b3) {
                                                    case 0:
                                                        vwcVar2.a(Boolean.TRUE, Boolean.valueOf(hl2Var2.b()));
                                                        ef efVar3 = efVarArr2[0];
                                                        if (efVar3 != null) {
                                                            efVar3.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        vwcVar2.a(Boolean.FALSE, Boolean.valueOf(hl2Var2.b()));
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
                                /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.String, we, z6c] */
                                /* JADX WARN: Type inference failed for: r8v9 */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void m(e eVar, AtomicBoolean atomicBoolean, TLRPC.User user, Runnable runnable) {
                                    hl2[] hl2VarArr;
                                    hl2 hl2Var;
                                    ?? r8;
                                    if (eVar == null) {
                                        return;
                                    }
                                    Context context = eVar.getContext();
                                    hl2[] hl2VarArr2 = new hl2[1];
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    yk ykVar = new yk(context, null);
                                    v28.i(ykVar);
                                    f8c.X(ykVar, d7c.d5, null);
                                    f8c.G(ykVar, d7c.Rc, null);
                                    ykVar.setTextSize(1, 16.0f);
                                    ykVar.setGravity((uo6.a0 ? 5 : 3) | 48);
                                    zk zkVar = new zk(context, hl2VarArr2);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.K = (byte) 6;
                                    alertDialog$Builder.n(zkVar);
                                    le0 le0Var = new le0((z6c) null);
                                    le0Var.s(cn.M(18.0f));
                                    yg0 yg0Var = new yg0(context);
                                    yg0Var.setRoundRadius(cn.M(20.0f));
                                    zkVar.addView(yg0Var, eff.d(40, 40.0f, (uo6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    q4b q4bVar = new q4b(context);
                                    f8c.W(q4bVar, d7c.y8, null);
                                    q4bVar.setTextSize(20);
                                    q4bVar.setTypeface(cn.o());
                                    q4bVar.setGravity((uo6.a0 ? 5 : 3) | 16);
                                    q4bVar.setEllipsizeByGradient(true);
                                    q4bVar.l(user.first_name, false);
                                    if (user.scam) {
                                        q4bVar.i(d7c.d1);
                                    } else if (user.fake) {
                                        q4bVar.i(d7c.e1);
                                    } else if (user.verified) {
                                        Drawable e = y50.e(context, R.drawable.verified_area);
                                        int i = d7c.t9;
                                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                        f8c.x(q4bVar, e, i, null, mode);
                                        Drawable e2 = y50.e(context, R.drawable.verified_check);
                                        hl2VarArr = hl2VarArr2;
                                        f8c.x(q4bVar, e2, d7c.u9, null, mode);
                                        q4bVar.i(new qr2(e, e2));
                                        TextView textView = new TextView(context);
                                        f8c.X(textView, d7c.g5, null);
                                        byte b = 1;
                                        k09.x(textView, 1, 14.0f, 1, 1);
                                        textView.setSingleLine(true);
                                        textView.setGravity((!uo6.a0 ? 5 : 3) | 16);
                                        textView.setEllipsize(TextUtils.TruncateAt.END);
                                        textView.setOnClickListener(new pf(user, eVar, alertDialog$Builder, b));
                                        SpannableString valueOf = SpannableString.valueOf(uo6.M0(2131747969, null).concat("  "));
                                        nr2 nr2Var = new nr2(R.drawable.attach_arrow_right, 0);
                                        nr2Var.n = 1;
                                        nr2Var.c(cn.M(10.0f));
                                        valueOf.setSpan(nr2Var, valueOf.length() - 1, valueOf.length(), 33);
                                        textView.setText(valueOf);
                                        boolean z = uo6.a0;
                                        zkVar.addView(q4bVar, eff.d(-1, -2.0f, (!z ? 5 : 3) | 48, !z ? 21 : 76, 0.0f, !z ? 76 : 21, 0.0f));
                                        boolean z2 = uo6.a0;
                                        zkVar.addView(textView, eff.d(-1, -2.0f, (!z2 ? 5 : 3) | 48, !z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                        zkVar.addView(ykVar, eff.d(-2, -2.0f, (!uo6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                        atomicBoolean.set(true);
                                        hl2Var = new hl2(1, eVar.getResourceProvider(), context);
                                        hl2VarArr[0] = hl2Var;
                                        if (!hl2Var.L) {
                                            wh1 wh1Var = hl2Var.c;
                                            wh1Var.setLines(3);
                                            wh1Var.setMaxLines(3);
                                            wh1Var.setSingleLine(false);
                                        }
                                        hl2VarArr[0].setBackgroundDrawable(d7c.L0(false));
                                        hl2VarArr[0].e(cn.W2(uo6.a0(null, null, 2131747345, lvc.r(user))), "", true, false, false);
                                        hl2VarArr[0].setPadding(!uo6.a0 ? cn.M(16.0f) : cn.M(8.0f), 0, !uo6.a0 ? cn.M(8.0f) : cn.M(16.0f), 0);
                                        hl2VarArr[0].c(true, false);
                                        zkVar.addView(hl2VarArr[0], eff.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                        hl2VarArr[0].setOnClickListener(new j1(atomicBoolean, (byte) 10));
                                        if (lvc.B(user)) {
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
                                        alertDialog$Builder.j(uo6.M0(2131744368, r8), new qf(runnable, (byte) 2));
                                        alertDialog$Builder.g(uo6.M0(2131752532, r8), r8);
                                        eVar.showDialog(efVar);
                                        ykVar.setText(cn.R2(uo6.M0(2131752839, r8), -1, 0, new sf(efVar, context, (byte) 1), r8));
                                    }
                                    hl2VarArr = hl2VarArr2;
                                    TextView textView2 = new TextView(context);
                                    f8c.X(textView2, d7c.g5, null);
                                    byte b2 = 1;
                                    k09.x(textView2, 1, 14.0f, 1, 1);
                                    textView2.setSingleLine(true);
                                    textView2.setGravity((!uo6.a0 ? 5 : 3) | 16);
                                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                                    textView2.setOnClickListener(new pf(user, eVar, alertDialog$Builder, b2));
                                    SpannableString valueOf2 = SpannableString.valueOf(uo6.M0(2131747969, null).concat("  "));
                                    nr2 nr2Var2 = new nr2(R.drawable.attach_arrow_right, 0);
                                    nr2Var2.n = 1;
                                    nr2Var2.c(cn.M(10.0f));
                                    valueOf2.setSpan(nr2Var2, valueOf2.length() - 1, valueOf2.length(), 33);
                                    textView2.setText(valueOf2);
                                    boolean z3 = uo6.a0;
                                    zkVar.addView(q4bVar, eff.d(-1, -2.0f, (!z3 ? 5 : 3) | 48, !z3 ? 21 : 76, 0.0f, !z3 ? 76 : 21, 0.0f));
                                    boolean z22 = uo6.a0;
                                    zkVar.addView(textView2, eff.d(-1, -2.0f, (!z22 ? 5 : 3) | 48, !z22 ? 21 : 76, 24.0f, z22 ? 76 : 21, 0.0f));
                                    zkVar.addView(ykVar, eff.d(-2, -2.0f, (!uo6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                    atomicBoolean.set(true);
                                    hl2Var = new hl2(1, eVar.getResourceProvider(), context);
                                    hl2VarArr[0] = hl2Var;
                                    if (!hl2Var.L) {
                                    }
                                    hl2VarArr[0].setBackgroundDrawable(d7c.L0(false));
                                    hl2VarArr[0].e(cn.W2(uo6.a0(null, null, 2131747345, lvc.r(user))), "", true, false, false);
                                    hl2VarArr[0].setPadding(!uo6.a0 ? cn.M(16.0f) : cn.M(8.0f), 0, !uo6.a0 ? cn.M(8.0f) : cn.M(16.0f), 0);
                                    hl2VarArr[0].c(true, false);
                                    zkVar.addView(hl2VarArr[0], eff.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    hl2VarArr[0].setOnClickListener(new j1(atomicBoolean, (byte) 10));
                                    if (lvc.B(user)) {
                                    }
                                    alertDialog$Builder.j(uo6.M0(2131744368, r8), new qf(runnable, (byte) 2));
                                    alertDialog$Builder.g(uo6.M0(2131752532, r8), r8);
                                    eVar.showDialog(efVar);
                                    ykVar.setText(cn.R2(uo6.M0(2131752839, r8), -1, 0, new sf(efVar, context, (byte) 1), r8));
                                }

                                public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, j31 j31Var, TLRPC.WebPage webPage, z6c z6cVar) {
                                    if (cn.G1(context)) {
                                        String scheme = str == null ? null : Uri.parse(str).getScheme();
                                        if (k31.h(str) || !z3 || "mailto".equalsIgnoreCase(scheme)) {
                                            k31.t(context, Uri.parse(str), j == 0, z2, z4 && Uri.parse(str).getPath().matches("^/\\w*/[^\\d]*(?:\\?startapp=.*?|)$"), j31Var, null, false, true, false, false);
                                            return;
                                        }
                                        String d = k31.d(str, z);
                                        dj2 dj2Var = new dj2(context, str, j, z2, j31Var);
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
                                        String M0 = uo6.M0(2131747344, null);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.V = M0;
                                        TextView textView = new TextView(context);
                                        textView.setText(d);
                                        textView.setTextSize(1, 14.0f);
                                        int i = d7c.d5;
                                        f8c.X(textView, i, z6cVar);
                                        textView.setGravity(17);
                                        textView.setMaxLines(5);
                                        textView.setEllipsize(TextUtils.TruncateAt.END);
                                        textView.setPadding(cn.M(14.0f), cn.M(12.0f), cn.M(14.0f), cn.M(12.0f));
                                        ShapeDrawable Z = d7c.Z(cn.M(22.0f), d7c.q1(0.06f, d7c.u0(i, z6cVar)));
                                        b8c K = f8c.K(0.06f, i);
                                        textView.setBackground(Z);
                                        f8c.j(textView, Z, K, null, z6cVar);
                                        LinearLayout j2 = hd9.j(context, 1);
                                        j2.addView(textView, eff.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                        int i2 = skd.f;
                                        if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                            skd skdVar = new skd(context, z6cVar);
                                            skdVar.setWebPage(webPage);
                                            j2.addView(skdVar, eff.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                        }
                                        alertDialog$Builder.n(j2);
                                        efVar.a = Math.min(cn.M(320.0f), (cn.q.x * 85) / 100);
                                        alertDialog$Builder.j(uo6.M0(2131747382, null), new l0(dj2Var, (byte) 18));
                                        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                        alertDialog$Builder.o();
                                    }
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r5v17 */
                                /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.String, we, z6c] */
                                /* JADX WARN: Type inference failed for: r5v21 */
                                public static void n(e eVar, TLRPC.User user, Runnable runnable, Runnable runnable2) {
                                    ?? r5;
                                    Context context = eVar.getContext();
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    uk ukVar = new uk(context, null);
                                    v28.i(ukVar);
                                    f8c.X(ukVar, d7c.d5, null);
                                    f8c.G(ukVar, d7c.Rc, null);
                                    ukVar.setTextSize(1, 16.0f);
                                    ukVar.setGravity((uo6.a0 ? 5 : 3) | 48);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.K = (byte) 6;
                                    alertDialog$Builder.n(frameLayout);
                                    le0 le0Var = new le0((z6c) null);
                                    le0Var.s(cn.M(18.0f));
                                    yg0 yg0Var = new yg0(context);
                                    yg0Var.setRoundRadius(cn.M(20.0f));
                                    frameLayout.addView(yg0Var, eff.d(40, 40.0f, (uo6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    q4b q4bVar = new q4b(context);
                                    f8c.W(q4bVar, d7c.y8, null);
                                    q4bVar.setTextSize(20);
                                    q4bVar.setTypeface(cn.o());
                                    q4bVar.setGravity((uo6.a0 ? 5 : 3) | 16);
                                    q4bVar.setEllipsizeByGradient(true);
                                    q4bVar.l(user.first_name, false);
                                    if (user.scam) {
                                        q4bVar.i(d7c.d1);
                                    } else if (user.fake) {
                                        q4bVar.i(d7c.e1);
                                    } else if (user.verified) {
                                        Drawable e = y50.e(context, R.drawable.verified_area);
                                        int i = d7c.t9;
                                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                        f8c.x(q4bVar, e, i, null, mode);
                                        Drawable e2 = y50.e(context, R.drawable.verified_check);
                                        f8c.x(q4bVar, e2, d7c.u9, null, mode);
                                        q4bVar.i(new qr2(e, e2));
                                    }
                                    TextView textView = new TextView(context);
                                    f8c.X(textView, d7c.g5, null);
                                    k09.x(textView, 1, 14.0f, 1, 1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((uo6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setOnClickListener(new pf(user, eVar, alertDialog$Builder, (byte) 0));
                                    SpannableString valueOf = SpannableString.valueOf(uo6.M0(2131747969, null).concat("  "));
                                    nr2 nr2Var = new nr2(R.drawable.attach_arrow_right, 0);
                                    nr2Var.n = 1;
                                    nr2Var.c(cn.M(10.0f));
                                    valueOf.setSpan(nr2Var, valueOf.length() - 1, valueOf.length(), 33);
                                    textView.setText(valueOf);
                                    boolean z = uo6.a0;
                                    frameLayout.addView(q4bVar, eff.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 0.0f, z ? 76 : 21, 0.0f));
                                    boolean z2 = uo6.a0;
                                    frameLayout.addView(textView, eff.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                    frameLayout.addView(ukVar, eff.d(-2, -2.0f, (uo6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                    if (lvc.B(user)) {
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
                                    alertDialog$Builder.j(uo6.M0(2131744368, r5), new qf(runnable, b));
                                    alertDialog$Builder.g(uo6.M0(2131752532, r5), r5);
                                    eVar.showDialog(efVar, false, new rf(runnable2, b));
                                    ukVar.setText(cn.R2(uo6.M0(2131752839, r5), -1, 0, new sf(efVar, context, b), r5));
                                }

                                public static void n0(e eVar, String str, boolean z, boolean z2) {
                                    o0(eVar, str, z, true, z2, false, null, null, null);
                                }

                                public static wvd o(Activity activity, js7 js7Var, z6c z6cVar) {
                                    if (activity == null) {
                                        return null;
                                    }
                                    wvd wvdVar = new wvd(activity, z6cVar);
                                    Object obj = wvdVar.b;
                                    ((h01) obj).x0 = false;
                                    t58 t58Var = new t58(activity, z6cVar);
                                    t58Var.setTextOffset(cn.M(10.0f));
                                    t58Var.setItemCount(5);
                                    t58 t58Var2 = new t58(activity, z6cVar);
                                    t58Var2.setItemCount(5);
                                    t58Var2.setTextOffset(-cn.M(10.0f));
                                    t58 t58Var3 = new t58(activity, z6cVar);
                                    t58Var3.setItemCount(5);
                                    t58Var3.setTextOffset(-cn.M(24.0f));
                                    vj vjVar = new vj(activity, t58Var, t58Var2, t58Var3, (byte) 6);
                                    vjVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(activity);
                                    vjVar.addView(frameLayout, eff.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(activity);
                                    textView.setText(uo6.M0(2131752055, null));
                                    pl4.w(textView, d7c.d5, z6cVar, 1, 20.0f);
                                    frameLayout.addView(textView, eff.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new s8((byte) 10));
                                    LinearLayout linearLayout = new LinearLayout(activity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    vjVar.addView(linearLayout, eff.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    System.currentTimeMillis();
                                    ac acVar = new ac(activity, (byte) 7);
                                    linearLayout.addView(t58Var, eff.l(0.25f, 0, v28.s4));
                                    t58Var.setMinValue(1);
                                    t58Var.setMaxValue(31);
                                    t58Var.setWrapSelectorWheel(false);
                                    t58Var.setFormatter(new wh((byte) 12));
                                    mh mhVar = new mh(t58Var, t58Var2, t58Var3, (byte) 2);
                                    t58Var.setOnValueChangedListener(mhVar);
                                    t58Var2.setMinValue(0);
                                    t58Var2.setMaxValue(11);
                                    t58Var2.setWrapSelectorWheel(false);
                                    linearLayout.addView(t58Var2, eff.l(0.5f, 0, v28.s4));
                                    t58Var2.setFormatter(new wh((byte) 13));
                                    t58Var2.setOnValueChangedListener(mhVar);
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.setTimeInMillis(1375315200000L);
                                    int i = calendar.get(1);
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i2 = calendar.get(1);
                                    t58Var3.setMinValue(i);
                                    t58Var3.setMaxValue(i2);
                                    t58Var3.setWrapSelectorWheel(false);
                                    t58Var3.setFormatter(new wh((byte) 14));
                                    linearLayout.addView(t58Var3, eff.l(0.25f, 0, v28.s4));
                                    t58Var3.setOnValueChangedListener(mhVar);
                                    t58Var.setValue(31);
                                    t58Var2.setValue(12);
                                    t58Var3.setValue(i2);
                                    b(t58Var, t58Var2, t58Var3);
                                    acVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                                    acVar.setGravity(17);
                                    f8c.X(acVar, d7c.Bi, z6cVar);
                                    acVar.setTextSize(1, 14.0f);
                                    acVar.setTypeface(cn.o());
                                    acVar.setText(uo6.M0(2131748707, null));
                                    int M = cn.M(8.0f);
                                    int i3 = d7c.xi;
                                    int u0 = d7c.u0(i3, z6cVar);
                                    int i4 = d7c.zi;
                                    int u02 = d7c.u0(i4, z6cVar);
                                    k3a h0 = d7c.h0(M, M, M, M, u0, u02, u02);
                                    b8c M2 = f8c.M(i3);
                                    b8c M3 = f8c.M(i4);
                                    acVar.setBackground(h0);
                                    f8c.j(acVar, h0, M2, M3, z6cVar);
                                    vjVar.addView(acVar, eff.t(-1, 48, 83, 16, 15, 16, 16));
                                    acVar.setOnClickListener(new sh(t58Var, t58Var2, t58Var3, calendar, js7Var, wvdVar, (byte) 2));
                                    ((h01) obj).Q = vjVar;
                                    return wvdVar;
                                }

                                public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, j31 j31Var, TLRPC.WebPage webPage, z6c z6cVar) {
                                    if (eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    m0(eVar.getParentActivity(), str, z, z2, z3, z4, eVar instanceof wx1 ? ((wx1) eVar).D8 : 0L, j31Var, webPage, z6cVar);
                                }

                                public static void p(e eVar, TLRPC.User user, boolean z) {
                                    String M0;
                                    String a0;
                                    if (eVar.getParentActivity() == null || user == null || lvc.z(user) || yuc.h(eVar.getCurrentAccount()).e() == user.id) {
                                        return;
                                    }
                                    eVar.getCurrentAccount();
                                    Activity parentActivity = eVar.getParentActivity();
                                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                                    byte b = 0;
                                    if (z) {
                                        M0 = uo6.M0(2131743058, null);
                                        a0 = uo6.a0("VideoCallAlert", null, 2131743059, lvc.r(user));
                                    } else {
                                        M0 = uo6.M0(2131752574, null);
                                        a0 = uo6.a0("CallAlert", null, 2131752575, lvc.r(user));
                                    }
                                    qj qjVar = new qj(parentActivity);
                                    v28.i(qjVar);
                                    f8c.X(qjVar, d7c.d5, null);
                                    qjVar.setTextSize(1, 16.0f);
                                    qjVar.setGravity((uo6.a0 ? 5 : 3) | 48);
                                    qjVar.setText(cn.W2(a0));
                                    le0 le0Var = new le0((z6c) null);
                                    le0Var.s(cn.M(12.0f));
                                    le0Var.p = 1.0f;
                                    eVar.getCurrentAccount();
                                    le0Var.q(user);
                                    yg0 yg0Var = new yg0(parentActivity);
                                    yg0Var.setRoundRadius(cn.M(20.0f));
                                    yg0Var.g(user, le0Var);
                                    frameLayout.addView(yg0Var, eff.d(40, 40.0f, (uo6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    TextView textView = new TextView(parentActivity);
                                    pl4.w(textView, d7c.y8, null, 1, 20.0f);
                                    textView.setLines(1);
                                    textView.setMaxLines(1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((uo6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setText(M0);
                                    boolean z2 = uo6.a0;
                                    frameLayout.addView(textView, eff.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
                                    frameLayout.addView(qjVar, eff.d(-2, -2.0f, (uo6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                                    alertDialog$Builder.n(frameLayout);
                                    alertDialog$Builder.j(uo6.M0(2131752577, null), new wi(eVar, user, z, b));
                                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                    eVar.showDialog(alertDialog$Builder.a);
                                }

                                public static void p0(Activity activity, int i, Runnable runnable, boolean z, z6c z6cVar) {
                                    ArrayList arrayList = new ArrayList();
                                    ArrayList arrayList2 = new ArrayList();
                                    int i2 = cq7.w1(i).l3;
                                    if ((i2 & 1) != 0) {
                                        y50.t(null, 2131748325, arrayList, 0, arrayList2);
                                    }
                                    if ((i2 & 2) != 0) {
                                        y50.t(null, 2131748327, arrayList, 1, arrayList2);
                                    }
                                    if ((i2 & 4) != 0) {
                                        y50.t(null, 2131748323, arrayList, 3, arrayList2);
                                    }
                                    arrayList.add(uo6.M0(2131748326, null));
                                    byte b = 2;
                                    arrayList2.add(2);
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, activity);
                                    alertDialog$Builder.a.V = uo6.M0(2131748324, null);
                                    LinearLayout linearLayout = new LinearLayout(activity);
                                    linearLayout.setOrientation(1);
                                    alertDialog$Builder.n(linearLayout);
                                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                        dj9 dj9Var = new dj9(activity, z6cVar);
                                        dj9Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                                        dj9Var.setTag(Integer.valueOf(i3));
                                        a(dj9Var, d7c.a7, d7c.y5, null);
                                        dj9Var.b((CharSequence) arrayList.get(i3), xwa.j0 == ((Integer) arrayList2.get(i3)).intValue());
                                        int i4 = d7c.c6;
                                        k3a d0 = d7c.d0(d7c.v0(null, i4, false), 2, -1);
                                        b8c M = f8c.M(i4);
                                        dj9Var.setBackground(d0);
                                        f8c.j(dj9Var, d0, null, M, null);
                                        linearLayout.addView(dj9Var);
                                        dj9Var.setOnClickListener(new b0(arrayList2, runnable, alertDialog$Builder, b));
                                    }
                                    if (!z) {
                                        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                    }
                                    ef o = alertDialog$Builder.o();
                                    if (z) {
                                        o.setCanceledOnTouchOutside(false);
                                    }
                                }

                                /* JADX WARN: Code restructure failed: missing block: B:39:0x0180, code lost:
                                
                                    if (fh2.p0(r35) == false) goto L60;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:40:0x0198, code lost:
                                
                                    r8 = new hl2(1, r38, r6);
                                    r11[0] = r8;
                                    r8.setBackgroundDrawable(d7c.L0(false));
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:41:0x01a8, code lost:
                                
                                    if (r35 == null) goto L63;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:42:0x01aa, code lost:
                                
                                    r11[0].e(uo6.M0(2131751447, null), "", false, false, false);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:43:0x01dd, code lost:
                                
                                    r2 = r11[0];
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:44:0x01e3, code lost:
                                
                                    if (uo6.a0 == false) goto L67;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:45:0x01e5, code lost:
                                
                                    r4 = cn.M(16.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:47:0x01f0, code lost:
                                
                                    if (uo6.a0 == false) goto L72;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:48:0x01f2, code lost:
                                
                                    r5 = cn.M(8.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:50:0x01fd, code lost:
                                
                                    r2.setPadding(r4, 0, r5, 0);
                                    r15.addView(r11[0], eff.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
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
                                
                                    r11[0].e(uo6.a0("DeleteMessagesOptionAlso", null, 2131751448, lvc.k(r34, true)), "", false, false, false);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:74:0x0196, code lost:
                                
                                    if (fh2.p0(r35) == false) goto L60;
                                 */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void q(e eVar, int i, TLRPC.User user, TLRPC.Chat chat, boolean z, hs7 hs7Var, z6c z6cVar) {
                                    boolean z2;
                                    if (eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    if (user == null && chat == null) {
                                        return;
                                    }
                                    int currentAccount = eVar.getCurrentAccount();
                                    Activity parentActivity = eVar.getParentActivity();
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, parentActivity);
                                    long e = yuc.h(currentAccount).e();
                                    hl2[] hl2VarArr = new hl2[1];
                                    oj ojVar = new oj(parentActivity);
                                    v28.i(ojVar);
                                    f8c.X(ojVar, d7c.d5, null);
                                    ojVar.setTextSize(1, 16.0f);
                                    ojVar.setGravity((uo6.a0 ? 5 : 3) | 48);
                                    pj pjVar = new pj(parentActivity, hl2VarArr);
                                    alertDialog$Builder.n(pjVar);
                                    TextView textView = new TextView(parentActivity);
                                    pl4.w(textView, d7c.y8, null, 1, 20.0f);
                                    textView.setLines(1);
                                    textView.setMaxLines(1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((uo6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    pjVar.addView(textView, eff.d(-1, -2.0f, (uo6.a0 ? 5 : 3) | 48, 24.0f, 11.0f, 24.0f, 0.0f));
                                    pjVar.addView(ojVar, eff.d(-2, -2.0f, (uo6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 18.0f));
                                    if (i == -1) {
                                        textView.setText(uo6.a0("ClearHistory", null, 2131752012, new Object[0]));
                                        if (user != null) {
                                            ojVar.setText(cn.W2(uo6.a0("AreYouSureClearHistoryWithUser", null, 2131754060, lvc.r(user))));
                                        } else if (z) {
                                            if (fh2.V(chat)) {
                                                ojVar.setText(cn.W2(uo6.a0("AreYouSureClearHistoryWithChannel", null, 2131754063, chat.title)));
                                                z2 = false;
                                            } else {
                                                ojVar.setText(cn.W2(uo6.a0("AreYouSureClearHistoryWithChat", null, 2131754062, chat.title)));
                                            }
                                        } else if (chat.megagroup) {
                                            ojVar.setText(uo6.M0(2131754065, null));
                                        } else {
                                            ojVar.setText(uo6.M0(2131754067, null));
                                        }
                                        z2 = false;
                                    } else {
                                        z2 = false;
                                        textView.setText(uo6.G(i, "DeleteDays", new Object[0]));
                                        ojVar.setText(uo6.M0(2131751458, null));
                                    }
                                    boolean[] zArr = new boolean[1];
                                    zArr[z2 ? 1 : 0] = z2;
                                    if (chat != null && z && fh2.t0(chat)) {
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
                                            if (!fh2.t0(chat)) {
                                                if (!fh2.V(chat)) {
                                                }
                                            }
                                        }
                                    }
                                    CharSequence M0 = uo6.M0(2131751521, null);
                                    if (chat != null && z && fh2.t0(chat) && !fh2.V(chat)) {
                                        M0 = uo6.M0(2131752014, null);
                                    }
                                    alertDialog$Builder.j(M0, new n(hs7Var, zArr, (byte) 10));
                                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                    ef efVar = alertDialog$Builder.a;
                                    eVar.showDialog(efVar);
                                    TextView textView2 = (TextView) efVar.d(-1);
                                    if (textView2 != null) {
                                        f8c.X(textView2, d7c.k7, null);
                                    }
                                }

                                public static void q0(int i, z6c z6cVar, e eVar) {
                                    if (i == 0 || eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, eVar.getParentActivity());
                                    String M0 = uo6.M0(2131743365, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    if (i == 1) {
                                        efVar.X = uo6.M0(2131751010, null);
                                    } else if (i == 2) {
                                        efVar.X = uo6.M0(2131751022, null);
                                    } else if (i == 3) {
                                        efVar.X = uo6.M0(2131751016, null);
                                    } else if (i == 4) {
                                        efVar.X = uo6.M0(2131751009, null);
                                    } else if (i == 5) {
                                        efVar.X = uo6.M0(2131751021, null);
                                    } else if (i == 6) {
                                        efVar.X = uo6.M0(2131751015, null);
                                    } else if (i == 7) {
                                        efVar.X = uo6.M0(2131751013, null);
                                    } else if (i == 8) {
                                        efVar.X = uo6.M0(2131751014, null);
                                    } else if (i == 9) {
                                        efVar.X = uo6.M0(2131751005, null);
                                    } else if (i == 10) {
                                        efVar.X = uo6.M0(2131751017, null);
                                    } else if (i == 11) {
                                        efVar.X = uo6.M0(2131751006, null);
                                    } else if (i == 12) {
                                        efVar.X = uo6.M0(2131751018, null);
                                    } else if (i == 13) {
                                        efVar.X = uo6.M0(2131751003, null);
                                    } else if (i == 14) {
                                        efVar.X = uo6.M0(2131751004, null);
                                    } else if (i == 15) {
                                        efVar.X = uo6.M0(2131751011, null);
                                    } else if (i == 16) {
                                        efVar.X = uo6.M0(2131751012, null);
                                    } else if (i == 17) {
                                        efVar.X = uo6.M0(2131751023, null);
                                    } else if (i == 18) {
                                        efVar.X = uo6.M0(2131751024, null);
                                    } else if (i == 19) {
                                        efVar.X = uo6.M0(2131751019, null);
                                    } else if (i == 20) {
                                        efVar.X = uo6.M0(2131751020, null);
                                    } else if (i == 21) {
                                        efVar.X = uo6.M0(2131751007, null);
                                    } else if (i == 22) {
                                        efVar.X = uo6.M0(2131751008, null);
                                    }
                                    alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                                    eVar.showDialog(efVar, true, null);
                                }

                                public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, hs7 hs7Var) {
                                    s(eVar, z, false, chat, user, z2, z3, z4, z5, hs7Var, eVar != null ? eVar.getResourceProvider() : null);
                                }

                                public static ef r0(e eVar, String str, String str2, z6c z6cVar) {
                                    if (eVar == null) {
                                        eVar = LaunchActivity.T();
                                    }
                                    if (str2 == null || eVar == null || eVar.getParentActivity() == null) {
                                        return null;
                                    }
                                    ef efVar = L(eVar.getParentActivity(), str, str2, null, null, z6cVar).a;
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
                                public static void s(final e eVar, final boolean z, final boolean z2, final TLRPC.Chat chat, final TLRPC.User user, final boolean z3, final boolean z4, boolean z5, final boolean z6, final hs7 hs7Var, final z6c z6cVar) {
                                    long j;
                                    boolean z7;
                                    le0 le0Var;
                                    TLRPC.Chat chat2;
                                    hl2[] hl2VarArr;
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
                                    final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, parentActivity);
                                    long e = yuc.h(currentAccount).e();
                                    hl2[] hl2VarArr2 = new hl2[1];
                                    kj kjVar2 = new kj(parentActivity);
                                    v28.i(kjVar2);
                                    f8c.X(kjVar2, d7c.d5, null);
                                    kjVar2.setTextSize(1, 16.0f);
                                    kjVar2.setGravity((uo6.a0 ? 5 : 3) | 48);
                                    if (!z6 && fh2.T(chat) && fh2.t0(chat)) {
                                        j = e;
                                        z7 = true;
                                    } else {
                                        j = e;
                                        z7 = false;
                                    }
                                    lj ljVar = new lj(parentActivity, hl2VarArr2);
                                    ef efVar2 = alertDialog$Builder.a;
                                    efVar2.K = (byte) 6;
                                    alertDialog$Builder.n(ljVar);
                                    le0 le0Var4 = new le0((z6c) null);
                                    le0Var4.s(cn.M(18.0f));
                                    yg0 yg0Var = new yg0(parentActivity);
                                    yg0Var.setRoundRadius(cn.M(15.0f));
                                    ljVar.addView(yg0Var, eff.d(30, 30.0f, (uo6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    kp kpVar = new kp(parentActivity, false, false, false);
                                    f8c.U(kpVar, d7c.y8, null);
                                    kpVar.setTextSize(cn.M(20.0f));
                                    kpVar.setTypeface(cn.o());
                                    kpVar.setGravity((uo6.a0 ? 5 : 3) | 16);
                                    kpVar.setEllipsizeByGradient(true);
                                    final boolean z11 = z7;
                                    if (z) {
                                        if (z7) {
                                            kpVar.setText(uo6.M0(2131752011, null));
                                        } else {
                                            kpVar.setText(uo6.M0(2131752012, null));
                                        }
                                    } else if (chat == null) {
                                        kpVar.setText(uo6.M0(2131751476, null));
                                    } else if (fh2.Y(chat)) {
                                        kpVar.setText(uo6.M0(2131751857, null));
                                    } else if (!fh2.T(chat)) {
                                        kpVar.setText(uo6.M0(2131748630, null));
                                    } else if (chat.monoforum) {
                                        kpVar.setText(uo6.M0(2131748634, null));
                                    } else if (chat.megagroup) {
                                        kpVar.setText(uo6.M0(2131748630, null));
                                    } else {
                                        kpVar.setText(uo6.M0(2131748643, null));
                                    }
                                    boolean z12 = uo6.a0;
                                    ljVar.addView(kpVar, eff.d(-1, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 22 : 65, 7.66f, z12 ? 65 : 22, 0.0f));
                                    ljVar.addView(kjVar2, eff.d(-2, -2.0f, (uo6.a0 ? 5 : 3) | 48, 24.0f, 49.0f, 24.0f, 1.0f));
                                    if (fh2.p0(chat)) {
                                        le0Var = le0Var4;
                                        chat2 = eVar.getMessagesController().y1(chat.id);
                                    } else {
                                        le0Var = le0Var4;
                                        chat2 = null;
                                    }
                                    boolean z13 = !z3 && user != null && (user != null && !user.bot && (user.id > j ? 1 : (user.id == j ? 0 : -1)) != 0 && cq7.w1(currentAccount).a3) && (user != null ? cq7.w1(currentAccount).Z2 : cq7.w1(currentAccount).Y2) == Integer.MAX_VALUE;
                                    final boolean[] zArr = new boolean[1];
                                    if (user != null) {
                                        hl2VarArr = hl2VarArr2;
                                        kjVar = kjVar2;
                                        arrayList = (ArrayList) cq7.w1(currentAccount).X.f(user.id);
                                    } else {
                                        hl2VarArr = hl2VarArr2;
                                        kjVar = kjVar2;
                                        arrayList = null;
                                    }
                                    boolean z14 = (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((qh7) arrayList.get(0)).k == null || (!(((qh7) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionUserJoined) && !(((qh7) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionContactSignUp))) ? false : true;
                                    if (user != null) {
                                        f = 10.0f;
                                        if (user.bot) {
                                            le0Var2 = le0Var;
                                            f2 = 8.0f;
                                            if (user.id != 489000) {
                                                hl2 hl2Var = new hl2(1, z6cVar, parentActivity);
                                                hl2VarArr[0] = hl2Var;
                                                hl2Var.setBackground(d7c.L0(false));
                                                hl2VarArr[0].e(uo6.M0(2131753648, null), "", false, false, false);
                                                efVar = efVar2;
                                                hl2VarArr[0].setPadding(uo6.a0 ? cn.M(16.0f) : cn.M(8.0f), cn.M(10.0f), uo6.a0 ? cn.M(8.0f) : cn.M(16.0f), cn.M(10.0f));
                                                hl2 hl2Var2 = hl2VarArr[0];
                                                zArr[0] = true;
                                                hl2Var2.c(true, false);
                                                hl2VarArr[0].setMultiline(true);
                                                ljVar.addView(hl2VarArr[0], eff.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                                hl2VarArr[0].setOnClickListener(new zf(zArr, (byte) 1));
                                                le0Var3 = le0Var2;
                                                z9 = false;
                                                if (user == null) {
                                                    le0 le0Var5 = le0Var3;
                                                    if (lvc.B(user)) {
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
                                                                kjVar3.setText(cn.W2(uo6.a0(null, null, 2131754040, lvc.r(user))));
                                                            } else if (user.id == j) {
                                                                kjVar3.setText(cn.W2(uo6.M0(2131754043, null)));
                                                                str = null;
                                                            } else if (!user.bot || user.support) {
                                                                str = null;
                                                                kjVar3.setText(cn.W2(uo6.a0(null, null, 2131754039, lvc.r(user))));
                                                            } else {
                                                                str = null;
                                                                kjVar3.setText(cn.W2(uo6.a0(null, null, 2131754041, lvc.r(user))));
                                                            }
                                                        } else if (fh2.T(chat)) {
                                                            String a0 = chat2 != null ? uo6.a0(null, null, 2131747980, chat2.title) : chat.title;
                                                            if (chat.megagroup) {
                                                                kjVar3.setText(cn.W2(uo6.a0(null, null, 2131748282, a0)));
                                                            } else {
                                                                kjVar3.setText(cn.W2(uo6.a0(null, null, 2131752320, a0)));
                                                            }
                                                        } else {
                                                            kjVar3.setText(cn.W2(uo6.a0(null, null, 2131754057, chat.title)));
                                                        }
                                                    } else if (user == null) {
                                                        String a02 = chat2 != null ? uo6.a0(null, null, 2131747980, chat2.title) : chat.title;
                                                        if (!fh2.T(chat) || (chat.megagroup && !fh2.t0(chat))) {
                                                            str = null;
                                                            kjVar3.setText(cn.W2(uo6.a0(null, null, 2131754062, a02)));
                                                        } else if (chat.megagroup) {
                                                            str = null;
                                                            kjVar3.setText(uo6.M0(2131754065, null));
                                                        } else {
                                                            str = null;
                                                            kjVar3.setText(uo6.M0(2131754067, null));
                                                        }
                                                    } else if (z3) {
                                                        str = null;
                                                        kjVar3.setText(cn.W2(uo6.a0(null, null, 2131754061, lvc.r(user))));
                                                    } else {
                                                        str = null;
                                                        if (user.id == j) {
                                                            kjVar3.setText(cn.W2(uo6.M0(2131754064, null)));
                                                        } else {
                                                            kjVar3.setText(cn.W2(uo6.a0(null, null, 2131754060, lvc.r(user))));
                                                        }
                                                    }
                                                } else if (lvc.D(user)) {
                                                    str = null;
                                                    kjVar.setText(cn.W2(uo6.M0(2131751504, null)));
                                                } else {
                                                    kj kjVar4 = kjVar;
                                                    str = null;
                                                    if (chat == null || !fh2.V(chat)) {
                                                        kjVar4.setText(cn.W2(uo6.M0(2131751508, null)));
                                                        str = null;
                                                    } else {
                                                        kjVar4.setText(cn.W2(uo6.M0(2131751507, null)));
                                                    }
                                                }
                                                if (!z2) {
                                                    M0 = uo6.M0(2131751513, str);
                                                } else if (z) {
                                                    M0 = z11 ? uo6.M0(2131752011, str) : uo6.M0(2131752013, str);
                                                } else if (z9 && zArr[0]) {
                                                    M0 = uo6.M0(fh2.V(chat) ? 2131752355 : 2131751453, str);
                                                } else {
                                                    M0 = fh2.T(chat) ? chat.monoforum ? uo6.M0(2131748634, str) : chat.megagroup ? uo6.M0(2131748629, str) : uo6.M0(2131748641, str) : uo6.M0(2131751476, str);
                                                }
                                                ef efVar3 = efVar;
                                                alertDialog$Builder.j(M0, new we() { // from class: hi
                                                    @Override // we
                                                    public final void y(ef efVar4, int i) {
                                                        boolean z15 = z11;
                                                        boolean z16 = z2;
                                                        final boolean[] zArr2 = zArr;
                                                        final hs7 hs7Var2 = hs7Var;
                                                        boolean z17 = true;
                                                        if (!z15 && !z16 && !z3) {
                                                            final TLRPC.User user2 = user;
                                                            boolean D = lvc.D(user2);
                                                            final e eVar2 = eVar;
                                                            final boolean z18 = z;
                                                            final TLRPC.Chat chat3 = chat;
                                                            final boolean z19 = z4;
                                                            final boolean z20 = z6;
                                                            final z6c z6cVar2 = z6cVar;
                                                            if (D) {
                                                                el.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, hs7Var2, z6cVar2);
                                                                return;
                                                            }
                                                            if (user2 != null && zArr2[0]) {
                                                                qs7 a03 = qs7.a0(eVar2.getCurrentAccount());
                                                                a03.a.b(new sr7(a03, user2.id, new js7() { // from class: bg
                                                                    @Override // js7
                                                                    public final void a(int i2) {
                                                                        boolean[] zArr3 = zArr2;
                                                                        hs7 hs7Var3 = hs7Var2;
                                                                        if (i2 < 50) {
                                                                            hs7Var3.p(zArr3[0]);
                                                                        } else {
                                                                            el.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, hs7Var3, z6cVar2);
                                                                        }
                                                                    }
                                                                }, (byte) 0));
                                                                return;
                                                            }
                                                            if (fh2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                                j31 h = alertDialog$Builder.a.h(-1, true, true);
                                                                h.d();
                                                                TLMethod_messages_getFutureChatCreatorAfterLeave tLMethod_messages_getFutureChatCreatorAfterLeave = new TLMethod_messages_getFutureChatCreatorAfterLeave();
                                                                tLMethod_messages_getFutureChatCreatorAfterLeave.peer = cq7.p1(chat3);
                                                                int i2 = currentAccount;
                                                                ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_messages_getFutureChatCreatorAfterLeave, new oc((byte) 0), new cg(h, hs7Var2, z16, zArr2, eVar2, chat3, parentActivity, i2, z6cVar2));
                                                                return;
                                                            }
                                                            hs7Var2 = hs7Var2;
                                                        }
                                                        if (!z16 && !zArr2[0]) {
                                                            z17 = false;
                                                        }
                                                        hs7Var2.p(z17);
                                                    }
                                                });
                                                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                                eVar.showDialog(efVar3);
                                                textView = (TextView) efVar3.d(-1);
                                                if (textView == null) {
                                                    f8c.X(textView, d7c.k7, null);
                                                    return;
                                                }
                                                return;
                                            }
                                            efVar = efVar2;
                                            if (!z2 || (((!z3 || z) && !z13) || lvc.z(user) || z14)) {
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
                                                            final hs7 hs7Var2 = hs7Var;
                                                            boolean z17 = true;
                                                            if (!z15 && !z16 && !z3) {
                                                                final TLRPC.User user2 = user;
                                                                boolean D = lvc.D(user2);
                                                                final e eVar2 = eVar;
                                                                final boolean z18 = z;
                                                                final TLRPC.Chat chat3 = chat;
                                                                final boolean z19 = z4;
                                                                final boolean z20 = z6;
                                                                final z6c z6cVar2 = z6cVar;
                                                                if (D) {
                                                                    el.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, hs7Var2, z6cVar2);
                                                                    return;
                                                                }
                                                                if (user2 != null && zArr2[0]) {
                                                                    qs7 a03 = qs7.a0(eVar2.getCurrentAccount());
                                                                    a03.a.b(new sr7(a03, user2.id, new js7() { // from class: bg
                                                                        @Override // js7
                                                                        public final void a(int i2) {
                                                                            boolean[] zArr3 = zArr2;
                                                                            hs7 hs7Var3 = hs7Var2;
                                                                            if (i2 < 50) {
                                                                                hs7Var3.p(zArr3[0]);
                                                                            } else {
                                                                                el.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, hs7Var3, z6cVar2);
                                                                            }
                                                                        }
                                                                    }, (byte) 0));
                                                                    return;
                                                                }
                                                                if (fh2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                                    j31 h = alertDialog$Builder.a.h(-1, true, true);
                                                                    h.d();
                                                                    TLMethod_messages_getFutureChatCreatorAfterLeave tLMethod_messages_getFutureChatCreatorAfterLeave = new TLMethod_messages_getFutureChatCreatorAfterLeave();
                                                                    tLMethod_messages_getFutureChatCreatorAfterLeave.peer = cq7.p1(chat3);
                                                                    int i2 = currentAccount;
                                                                    ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_messages_getFutureChatCreatorAfterLeave, new oc((byte) 0), new cg(h, hs7Var2, z16, zArr2, eVar2, chat3, parentActivity, i2, z6cVar2));
                                                                    return;
                                                                }
                                                                hs7Var2 = hs7Var2;
                                                            }
                                                            if (!z16 && !zArr2[0]) {
                                                                z17 = false;
                                                            }
                                                            hs7Var2.p(z17);
                                                        }
                                                    });
                                                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                                    eVar.showDialog(efVar32);
                                                    textView = (TextView) efVar32.d(-1);
                                                    if (textView == null) {
                                                    }
                                                }
                                            } else {
                                                z8 = false;
                                            }
                                            hl2 hl2Var3 = new hl2(1, z6cVar, parentActivity);
                                            hl2VarArr[0] = hl2Var3;
                                            hl2Var3.setBackground(d7c.L0(false));
                                            if (!z8) {
                                                if (!fh2.T(chat) || chat.megagroup) {
                                                    hl2VarArr[0].e(uo6.M0(2131751459, null), "", false, false, false);
                                                } else {
                                                    hl2VarArr[0].e(uo6.M0(2131751480, null), "", false, false, false);
                                                }
                                                z10 = true;
                                            } else if (z) {
                                                z10 = true;
                                                hl2VarArr[0].e(uo6.a0(null, null, 2131752003, lvc.k(user, true)), "", false, false, false);
                                            } else {
                                                z10 = true;
                                                hl2VarArr[0].e(uo6.a0(null, null, 2131751448, lvc.k(user, true)), "", false, false, false);
                                            }
                                            hl2VarArr[0].setMultiline(z10);
                                            le0Var3 = le0Var2;
                                            hl2VarArr[0].setPadding(!uo6.a0 ? cn.M(16.0f) : cn.M(f2), cn.M(f), !uo6.a0 ? cn.M(f2) : cn.M(16.0f), cn.M(f));
                                            ljVar.addView(hl2VarArr[0], eff.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                            gi giVar = new gi(z8, chat, alertDialog$Builder, zArr);
                                            hl2VarArr[0].setOnClickListener(new s(zArr, giVar, (byte) 15));
                                            if (z5) {
                                                hl2 hl2Var4 = hl2VarArr[0];
                                                zArr[0] = true;
                                                hl2Var4.c(true, false);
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
                                                    final hs7 hs7Var2 = hs7Var;
                                                    boolean z17 = true;
                                                    if (!z15 && !z16 && !z3) {
                                                        final TLRPC.User user2 = user;
                                                        boolean D = lvc.D(user2);
                                                        final e eVar2 = eVar;
                                                        final boolean z18 = z;
                                                        final TLRPC.Chat chat3 = chat;
                                                        final boolean z19 = z4;
                                                        final boolean z20 = z6;
                                                        final z6c z6cVar2 = z6cVar;
                                                        if (D) {
                                                            el.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, hs7Var2, z6cVar2);
                                                            return;
                                                        }
                                                        if (user2 != null && zArr2[0]) {
                                                            qs7 a03 = qs7.a0(eVar2.getCurrentAccount());
                                                            a03.a.b(new sr7(a03, user2.id, new js7() { // from class: bg
                                                                @Override // js7
                                                                public final void a(int i2) {
                                                                    boolean[] zArr3 = zArr2;
                                                                    hs7 hs7Var3 = hs7Var2;
                                                                    if (i2 < 50) {
                                                                        hs7Var3.p(zArr3[0]);
                                                                    } else {
                                                                        el.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, hs7Var3, z6cVar2);
                                                                    }
                                                                }
                                                            }, (byte) 0));
                                                            return;
                                                        }
                                                        if (fh2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                            j31 h = alertDialog$Builder.a.h(-1, true, true);
                                                            h.d();
                                                            TLMethod_messages_getFutureChatCreatorAfterLeave tLMethod_messages_getFutureChatCreatorAfterLeave = new TLMethod_messages_getFutureChatCreatorAfterLeave();
                                                            tLMethod_messages_getFutureChatCreatorAfterLeave.peer = cq7.p1(chat3);
                                                            int i2 = currentAccount;
                                                            ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_messages_getFutureChatCreatorAfterLeave, new oc((byte) 0), new cg(h, hs7Var2, z16, zArr2, eVar2, chat3, parentActivity, i2, z6cVar2));
                                                            return;
                                                        }
                                                        hs7Var2 = hs7Var2;
                                                    }
                                                    if (!z16 && !zArr2[0]) {
                                                        z17 = false;
                                                    }
                                                    hs7Var2.p(z17);
                                                }
                                            });
                                            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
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
                                    hl2 hl2Var32 = new hl2(1, z6cVar, parentActivity);
                                    hl2VarArr[0] = hl2Var32;
                                    hl2Var32.setBackground(d7c.L0(false));
                                    if (!z8) {
                                    }
                                    hl2VarArr[0].setMultiline(z10);
                                    le0Var3 = le0Var2;
                                    hl2VarArr[0].setPadding(!uo6.a0 ? cn.M(16.0f) : cn.M(f2), cn.M(f), !uo6.a0 ? cn.M(f2) : cn.M(16.0f), cn.M(f));
                                    ljVar.addView(hl2VarArr[0], eff.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    gi giVar2 = new gi(z8, chat, alertDialog$Builder, zArr);
                                    hl2VarArr[0].setOnClickListener(new s(zArr, giVar2, (byte) 15));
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
                                            final hs7 hs7Var2 = hs7Var;
                                            boolean z17 = true;
                                            if (!z15 && !z16 && !z3) {
                                                final TLRPC.User user2 = user;
                                                boolean D = lvc.D(user2);
                                                final e eVar2 = eVar;
                                                final boolean z18 = z;
                                                final TLRPC.Chat chat3 = chat;
                                                final boolean z19 = z4;
                                                final boolean z20 = z6;
                                                final z6c z6cVar2 = z6cVar;
                                                if (D) {
                                                    el.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, hs7Var2, z6cVar2);
                                                    return;
                                                }
                                                if (user2 != null && zArr2[0]) {
                                                    qs7 a03 = qs7.a0(eVar2.getCurrentAccount());
                                                    a03.a.b(new sr7(a03, user2.id, new js7() { // from class: bg
                                                        @Override // js7
                                                        public final void a(int i2) {
                                                            boolean[] zArr3 = zArr2;
                                                            hs7 hs7Var3 = hs7Var2;
                                                            if (i2 < 50) {
                                                                hs7Var3.p(zArr3[0]);
                                                            } else {
                                                                el.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, hs7Var3, z6cVar2);
                                                            }
                                                        }
                                                    }, (byte) 0));
                                                    return;
                                                }
                                                if (fh2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                    j31 h = alertDialog$Builder.a.h(-1, true, true);
                                                    h.d();
                                                    TLMethod_messages_getFutureChatCreatorAfterLeave tLMethod_messages_getFutureChatCreatorAfterLeave = new TLMethod_messages_getFutureChatCreatorAfterLeave();
                                                    tLMethod_messages_getFutureChatCreatorAfterLeave.peer = cq7.p1(chat3);
                                                    int i2 = currentAccount;
                                                    ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_messages_getFutureChatCreatorAfterLeave, new oc((byte) 0), new cg(h, hs7Var2, z16, zArr2, eVar2, chat3, parentActivity, i2, z6cVar2));
                                                    return;
                                                }
                                                hs7Var2 = hs7Var2;
                                            }
                                            if (!z16 && !zArr2[0]) {
                                                z17 = false;
                                            }
                                            hs7Var2.p(z17);
                                        }
                                    });
                                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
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
                                        f8c.X(textView, d7c.k7, null);
                                    }
                                    return M;
                                }

                                public static ef t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, z6c z6cVar) {
                                    int i2;
                                    SharedPreferences sharedPreferences = cq7.w1(yuc.w0).c4;
                                    final String p = t48.p(j, j2, false);
                                    if (j != 0) {
                                        StringBuilder sb = new StringBuilder("color_");
                                        sb.append(p);
                                        i2 = sharedPreferences.contains(sb.toString()) ? jz6.g("color_", p, sharedPreferences, -16776961) : im3.y(j) ? sharedPreferences.getInt("GroupLed", -16776961) : sharedPreferences.getInt("MessagesLed", -16776961);
                                    } else {
                                        i2 = i == 1 ? sharedPreferences.getInt("MessagesLed", -16776961) : i == 0 ? sharedPreferences.getInt("GroupLed", -16776961) : i == 3 ? sharedPreferences.getInt("StoriesLed", -16776961) : (i == 5 || i == 4) ? sharedPreferences.getInt("ReactionsLed", -16776961) : sharedPreferences.getInt("ChannelLed", -16776961);
                                    }
                                    LinearLayout m = pl4.m(activity, 1);
                                    String[] strArr = {uo6.M0(2131751935, null), uo6.M0(2131751940, null), uo6.M0(2131751929, null), uo6.M0(2131751941, null), uo6.M0(2131751942, null), uo6.M0(2131751943, null), uo6.M0(2131751931, null), uo6.M0(2131751936, null), uo6.M0(2131751930, null)};
                                    final int[] iArr = {i2};
                                    for (int i3 = 0; i3 < 9; i3++) {
                                        dj9 dj9Var = new dj9(activity, z6cVar);
                                        dj9Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                                        dj9Var.setTag(Integer.valueOf(i3));
                                        int i4 = c4c.e[i3];
                                        dj9Var.a(i4, i4);
                                        dj9Var.b(strArr[i3], i2 == c4c.f[i3]);
                                        m.addView(dj9Var);
                                        dj9Var.setOnClickListener(new ih(m, iArr));
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, activity);
                                    String M0 = uo6.M0(2131748628, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    alertDialog$Builder.n(m);
                                    alertDialog$Builder.j(uo6.M0(2131745106, null), new we() { // from class: jh
                                        @Override // we
                                        public final void y(ef efVar2, int i5) {
                                            SharedPreferences.Editor edit = cq7.w1(yuc.w0).c4.edit();
                                            long j3 = j;
                                            int[] iArr2 = iArr;
                                            if (j3 != 0) {
                                                edit.putInt(y50.i("color_", p), iArr2[0]);
                                                t48.n(yuc.w0).f(j3, j2);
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
                                                t48.n(yuc.w0).g(i6);
                                            }
                                            edit.commit();
                                            runnable.run();
                                        }
                                    });
                                    alertDialog$Builder.h(uo6.M0(2131748627, null), new gh(j, i, (Object) runnable, (byte) 1));
                                    if (j != 0) {
                                        alertDialog$Builder.g(uo6.M0(2131751523, null), new n(p, runnable, (byte) 5));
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
                                    String M0 = uo6.M0(2131751711, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    efVar.X = uo6.a0("ContactNotRegistered", null, 2131751712, h03.m(0, str, str2));
                                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(uo6.M0(2131748816, null), new vg((byte) 0, str3, eVar));
                                    eVar.showDialog(efVar);
                                }

                                public static ef u0(Context context, String str, boolean z) {
                                    if (context == null || str == null) {
                                        return null;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    String M0 = uo6.M0(R.string.AppName, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    efVar.X = str;
                                    alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                                    if (z) {
                                        alertDialog$Builder.g(uo6.M0(2131743270, null), new li(context, (byte) 1));
                                    }
                                    return alertDialog$Builder.o();
                                }

                                public static AlertDialog$Builder v(Activity activity, final js7 js7Var) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                    int i = d7c.F5;
                                    final byte b = 0;
                                    alertDialog$Builder.l(R.raw.permission_request_contacts, 72, d7c.v0(null, i, false), null);
                                    alertDialog$Builder.m(i, null);
                                    alertDialog$Builder.a.X = cn.W2(uo6.M0(2131751697, null));
                                    alertDialog$Builder.j(uo6.M0(2131751696, null), new we() { // from class: qi
                                        @Override // we
                                        public final void y(ef efVar, int i2) {
                                            byte b2 = b;
                                            js7 js7Var2 = js7Var;
                                            switch (b2) {
                                                case 0:
                                                    js7Var2.a(1);
                                                    break;
                                                default:
                                                    js7Var2.a(0);
                                                    break;
                                            }
                                        }
                                    });
                                    final byte b2 = 1;
                                    alertDialog$Builder.g(uo6.M0(2131751695, null), new we() { // from class: qi
                                        @Override // we
                                        public final void y(ef efVar, int i2) {
                                            byte b22 = b2;
                                            js7 js7Var2 = js7Var;
                                            switch (b22) {
                                                case 0:
                                                    js7Var2.a(1);
                                                    break;
                                                default:
                                                    js7Var2.a(0);
                                                    break;
                                            }
                                        }
                                    });
                                    return alertDialog$Builder;
                                }

                                public static void v0(t58 t58Var, t58 t58Var2, t58 t58Var3) {
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.set(2, t58Var2.getValue());
                                    calendar.set(1, t58Var3.getValue());
                                    t58Var.setMinValue(1);
                                    t58Var.setMaxValue(calendar.getActualMaximum(5));
                                }

                                public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, xg xgVar) {
                                    if (context == null) {
                                        return null;
                                    }
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    final t58 t58Var = new t58(context, null);
                                    final t58 t58Var2 = new t58(context, null);
                                    final t58 t58Var3 = new t58(context, null);
                                    linearLayout.addView(t58Var2, eff.l(0.3f, 0, -2));
                                    final byte b = 0;
                                    t58Var2.setOnScrollListener(new q58() { // from class: lh
                                        @Override // q58
                                        public final void b(int i7) {
                                            byte b2 = b;
                                            t58 t58Var4 = t58Var3;
                                            t58 t58Var5 = t58Var;
                                            t58 t58Var6 = t58Var2;
                                            boolean z2 = z;
                                            switch (b2) {
                                                case 0:
                                                    if (z2 && i7 == 0) {
                                                        el.d(t58Var6, t58Var5, t58Var4);
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (z2 && i7 == 0) {
                                                        el.d(t58Var6, t58Var5, t58Var4);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (z2 && i7 == 0) {
                                                        el.d(t58Var6, t58Var5, t58Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    t58Var.setMinValue(0);
                                    t58Var.setMaxValue(11);
                                    linearLayout.addView(t58Var, eff.l(0.3f, 0, -2));
                                    t58Var.setFormatter(new re3((byte) 23));
                                    t58Var.setOnValueChangedListener(new mh(t58Var2, t58Var, t58Var3, (byte) 0));
                                    final byte b2 = 1;
                                    t58Var.setOnScrollListener(new q58() { // from class: lh
                                        @Override // q58
                                        public final void b(int i7) {
                                            byte b22 = b2;
                                            t58 t58Var4 = t58Var3;
                                            t58 t58Var5 = t58Var;
                                            t58 t58Var6 = t58Var2;
                                            boolean z2 = z;
                                            switch (b22) {
                                                case 0:
                                                    if (z2 && i7 == 0) {
                                                        el.d(t58Var6, t58Var5, t58Var4);
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (z2 && i7 == 0) {
                                                        el.d(t58Var6, t58Var5, t58Var4);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (z2 && i7 == 0) {
                                                        el.d(t58Var6, t58Var5, t58Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i7 = calendar.get(1);
                                    t58Var3.setMinValue(i + i7);
                                    t58Var3.setMaxValue(i2 + i7);
                                    t58Var3.setValue(i7 + i3);
                                    linearLayout.addView(t58Var3, eff.l(0.4f, 0, -2));
                                    t58Var3.setOnValueChangedListener(new mh(t58Var2, t58Var, t58Var3, (byte) 1));
                                    final byte b3 = 2;
                                    t58Var3.setOnScrollListener(new q58() { // from class: lh
                                        @Override // q58
                                        public final void b(int i72) {
                                            byte b22 = b3;
                                            t58 t58Var4 = t58Var3;
                                            t58 t58Var5 = t58Var;
                                            t58 t58Var6 = t58Var2;
                                            boolean z2 = z;
                                            switch (b22) {
                                                case 0:
                                                    if (z2 && i72 == 0) {
                                                        el.d(t58Var6, t58Var5, t58Var4);
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (z2 && i72 == 0) {
                                                        el.d(t58Var6, t58Var5, t58Var4);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (z2 && i72 == 0) {
                                                        el.d(t58Var6, t58Var5, t58Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    v0(t58Var2, t58Var, t58Var3);
                                    if (z) {
                                        d(t58Var2, t58Var, t58Var3);
                                    }
                                    if (i4 != -1) {
                                        t58Var2.setValue(i4);
                                        t58Var.setValue(i5);
                                        t58Var3.setValue(i6);
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    alertDialog$Builder.a.V = str;
                                    alertDialog$Builder.n(linearLayout);
                                    alertDialog$Builder.j(uo6.M0(2131745106, null), new nh(z, t58Var2, t58Var, t58Var3, xgVar));
                                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                    return alertDialog$Builder;
                                }

                                public static void x(Context context, String str, String str2, long j, cl clVar) {
                                    Object obj;
                                    int i;
                                    if (context == null) {
                                        return;
                                    }
                                    int v0 = d7c.v0(null, d7c.d5, false);
                                    int v02 = d7c.v0(null, d7c.b5, false);
                                    d7c.v0(null, d7c.sj, false);
                                    d7c.v0(null, d7c.wj, false);
                                    d7c.v0(null, d7c.y8, false);
                                    d7c.v0(null, d7c.A8, false);
                                    d7c.v0(null, d7c.c6, false);
                                    int v03 = d7c.v0(null, d7c.Bi, false);
                                    int v04 = d7c.v0(null, d7c.xi, false);
                                    int v05 = d7c.v0(null, d7c.zi, false);
                                    wvd wvdVar = new wvd(context, (z6c) null);
                                    Object obj2 = wvdVar.b;
                                    ((h01) obj2).x0 = false;
                                    t58 t58Var = new t58(context, null);
                                    t58Var.setTextColor(v0);
                                    t58Var.setTextOffset(cn.M(10.0f));
                                    t58Var.setItemCount(5);
                                    ak akVar = new ak(context, null);
                                    akVar.setItemCount(5);
                                    akVar.setTextColor(v0);
                                    akVar.setTextOffset(-cn.M(10.0f));
                                    ck ckVar = new ck(context, null);
                                    ckVar.setItemCount(5);
                                    ckVar.setTextColor(v0);
                                    ckVar.setTextOffset(-cn.M(34.0f));
                                    vj vjVar = new vj(context, t58Var, akVar, ckVar, (byte) 2);
                                    vjVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    vjVar.addView(frameLayout, eff.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(context);
                                    textView.setText(str);
                                    textView.setTextColor(v0);
                                    textView.setTextSize(1, 20.0f);
                                    textView.setTypeface(cn.o());
                                    frameLayout.addView(textView, eff.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new s8((byte) 4));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    vjVar.addView(linearLayout, eff.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    Calendar calendar = Calendar.getInstance();
                                    ac acVar = new ac(context, (byte) 2);
                                    linearLayout.addView(t58Var, eff.l(0.5f, 0, v28.s4));
                                    t58Var.setMinValue(0);
                                    t58Var.setMaxValue(365);
                                    t58Var.setWrapSelectorWheel(false);
                                    t58Var.setFormatter(new re3((byte) 26));
                                    eg egVar = new eg((Object) t58Var, (Object) akVar, (Object) ckVar, (byte) 1);
                                    t58Var.setOnValueChangedListener(egVar);
                                    akVar.setMinValue(0);
                                    akVar.setMaxValue(23);
                                    linearLayout.addView(akVar, eff.l(0.2f, 0, v28.s4));
                                    akVar.setFormatter(new re3((byte) 27));
                                    akVar.setOnValueChangedListener(egVar);
                                    ckVar.setMinValue(0);
                                    ckVar.setMaxValue(59);
                                    ckVar.setValue(0);
                                    ckVar.setFormatter(new re3((byte) 28));
                                    linearLayout.addView(ckVar, eff.l(0.3f, 0, v28.s4));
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
                                            t58Var.setValue(timeInMillis);
                                        }
                                    }
                                    g(null, null, 0L, 0L, 0, t58Var, akVar, ckVar);
                                    acVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                                    acVar.setGravity(17);
                                    acVar.setTextColor(v03);
                                    acVar.setTextSize(1, 14.0f);
                                    acVar.setTypeface(cn.o());
                                    int M = cn.M(8.0f);
                                    acVar.setBackgroundDrawable(d7c.h0(M, M, M, M, i, v05, v05));
                                    acVar.setText(str2);
                                    vjVar.addView(acVar, eff.t(-1, 48, 83, 16, 15, 16, 16));
                                    acVar.setOnClickListener(new sh(t58Var, akVar, ckVar, calendar, clVar, wvdVar, (byte) 0));
                                    h01 h01Var = (h01) obj;
                                    h01Var.Q = vjVar;
                                    h01Var.show();
                                    h01Var.o0(v02);
                                    h01Var.F(v02);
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
                                /* JADX WARN: Type inference failed for: r8v32, types: [java.lang.String, we, z6c] */
                                /* JADX WARN: Type inference failed for: r8v34 */
                                /* JADX WARN: Type inference failed for: r8v57 */
                                /* JADX WARN: Type inference failed for: r8v58 */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void y(final e eVar, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final TLRPC.ChatFull chatFull, final long j, final qh7 qh7Var, final SparseArray[] sparseArrayArr, final lh7 lh7Var, final int i, final int i2, TLRPC.ChannelParticipant[] channelParticipantArr, final Runnable runnable, final vo1 vo1Var, final z6c z6cVar) {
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
                                    hl2 hl2Var;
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
                                    qh7 qh7Var2 = qh7Var;
                                    boolean z15 = i2 == 1;
                                    boolean z16 = i2 == 3;
                                    if (eVar == null) {
                                        return;
                                    }
                                    if ((user == null && chat == null && encryptedChat == null) || (parentActivity = eVar.getParentActivity()) == null) {
                                        return;
                                    }
                                    final int currentAccount = eVar.getCurrentAccount();
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, z6cVar, parentActivity);
                                    float f = vo1Var != null ? 0.5f : 0.6f;
                                    ef efVar3 = alertDialog$Builder2.a;
                                    efVar3.R0 = f;
                                    int size = lh7Var != null ? lh7Var.d.size() : qh7Var2 != null ? 1 : sparseArrayArr[1].size() + sparseArrayArr[0].size();
                                    if (encryptedChat != null) {
                                        z = z16;
                                        j2 = im3.E(encryptedChat.id);
                                    } else {
                                        z = z16;
                                        j2 = user != null ? user.id : -chat.id;
                                    }
                                    if (z15) {
                                        if (qh7Var2 == null || (message = qh7Var2.k) == null || (i14 = message.schedule_repeat_period) <= 0) {
                                            if (lh7Var != null) {
                                                ArrayList arrayList = lh7Var.d;
                                                if (!arrayList.isEmpty() && arrayList.get(0) != null && ((qh7) arrayList.get(0)).k != null && ((qh7) arrayList.get(0)).k.schedule_repeat_period > 0) {
                                                    int i15 = ((qh7) arrayList.get(0)).k.date;
                                                    i13 = ((qh7) arrayList.get(0)).k.schedule_repeat_period;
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
                                            String a0 = uo6.a0(null, null, 2131748156, Integer.valueOf(i13));
                                            if (i13 == 31536000) {
                                                a0 = uo6.M0(2131748152, null);
                                            } else if (i13 >= 2592000) {
                                                a0 = uo6.G(i13 / 2592000, "MessageScheduledRepeatDeletePostponeMonths", new Object[0]);
                                            } else if (i13 >= 604800) {
                                                a0 = uo6.G(i13 / 604800, "MessageScheduledRepeatDeletePostponeWeeks", new Object[0]);
                                            } else if (i13 >= 86400) {
                                                a0 = uo6.G(i13 / 86400, "MessageScheduledRepeatDeletePostponeDays", new Object[0]);
                                            }
                                            String str4 = a0;
                                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, z6cVar, parentActivity);
                                            String M0 = uo6.M0(2131748150, null);
                                            ef efVar4 = alertDialog$Builder3.a;
                                            efVar4.V = M0;
                                            efVar4.X = uo6.M0(2131748151, null);
                                            final int i16 = i12;
                                            alertDialog$Builder3.g(str4, new we() { // from class: ui
                                                @Override // we
                                                public final void y(ef efVar5, int i17) {
                                                    lh7 lh7Var2 = lh7.this;
                                                    int i18 = currentAccount;
                                                    e eVar2 = eVar;
                                                    int i19 = i16;
                                                    int i20 = i13;
                                                    if (lh7Var2 != null) {
                                                        ArrayList arrayList2 = lh7Var2.d;
                                                        if (!arrayList2.isEmpty()) {
                                                            epa.B(i18).t((qh7) arrayList2.get(0), eVar2, i19 + i20, i20);
                                                            return;
                                                        }
                                                    }
                                                    epa.B(i18).t(qh7Var, eVar2, i19 + i20, i20);
                                                }
                                            });
                                            final long j3 = j2;
                                            final boolean z17 = z;
                                            alertDialog$Builder3.h(uo6.M0(2131748163, null), new we() { // from class: yi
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
                                                    long e = z18 ? yuc.h(i20).e() : j3;
                                                    qh7 qh7Var3 = qh7Var;
                                                    TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                    long j6 = j;
                                                    int i21 = i;
                                                    int i22 = i2;
                                                    ArrayList arrayList5 = null;
                                                    if (qh7Var3 != null) {
                                                        ArrayList arrayList6 = new ArrayList();
                                                        lh7 lh7Var2 = lh7Var;
                                                        if (lh7Var2 != null) {
                                                            ArrayList arrayList7 = lh7Var2.d;
                                                            int i23 = 0;
                                                            while (i23 < arrayList7.size()) {
                                                                qh7 qh7Var4 = (qh7) arrayList7.get(i23);
                                                                arrayList6.add(Integer.valueOf(qh7Var4.i1()));
                                                                if (encryptedChat2 != null) {
                                                                    arrayList4 = arrayList6;
                                                                    if (qh7Var4.k.random_id == 0 || qh7Var4.D == 10) {
                                                                        i19 = i20;
                                                                        j5 = e;
                                                                    } else {
                                                                        if (arrayList5 == null) {
                                                                            arrayList5 = new ArrayList();
                                                                        }
                                                                        ArrayList arrayList8 = arrayList5;
                                                                        i19 = i20;
                                                                        j5 = e;
                                                                        arrayList8.add(Long.valueOf(qh7Var4.k.random_id));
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
                                                            arrayList6.add(Integer.valueOf(qh7Var3.i1()));
                                                            if (encryptedChat2 != null && qh7Var3.k.random_id != 0 && qh7Var3.D != 10) {
                                                                ArrayList arrayList9 = new ArrayList();
                                                                arrayList9.add(Long.valueOf(qh7Var3.k.random_id));
                                                                arrayList3 = arrayList9;
                                                                cq7.w1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = qh7Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
                                                            }
                                                        }
                                                        arrayList3 = arrayList5;
                                                        cq7.w1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = qh7Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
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
                                                                    qh7 qh7Var5 = (qh7) sparseArrayArr2[i24].valueAt(i26);
                                                                    long j8 = qh7Var5.k.random_id;
                                                                    if (j8 != 0 && qh7Var5.D != 10) {
                                                                        arrayList11.add(Long.valueOf(j8));
                                                                    }
                                                                }
                                                                arrayList2 = arrayList11;
                                                            } else {
                                                                arrayList2 = null;
                                                            }
                                                            cq7.w1(i20).X(arrayList10, arrayList2, encryptedChat2, (i24 != 1 || j6 == 0) ? j7 : j6, i21, true, i22);
                                                            sparseArrayArr2[i24].clear();
                                                            i24--;
                                                        }
                                                    }
                                                    runnable.run();
                                                }
                                            });
                                            alertDialog$Builder3.j(uo6.M0(2131752532, null), null);
                                            alertDialog$Builder3.c(-2);
                                            alertDialog$Builder3.c(-3);
                                            final byte b = 2;
                                            efVar4.R = new DialogInterface.OnDismissListener() { // from class: vi
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b2 = b;
                                                    vo1 vo1Var2 = vo1Var;
                                                    switch (b2) {
                                                        case 0:
                                                            vo1Var2.run();
                                                            break;
                                                        case 1:
                                                            if (vo1Var2 != null) {
                                                                vo1Var2.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (vo1Var2 != null) {
                                                                vo1Var2.run();
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            };
                                            alertDialog$Builder3.o();
                                            return;
                                        }
                                        qh7Var2 = qh7Var;
                                    }
                                    final vo1 vo1Var2 = vo1Var;
                                    final int i17 = currentAccount;
                                    int currentTime = ConnectionsManager.getInstance(i17).getCurrentTime();
                                    cq7.w1(i17).r4.h.g(TimeUnit.SECONDS);
                                    if (qh7Var2 != null) {
                                        z3 = !qh7Var2.f3() || Math.abs(currentTime - qh7Var2.k.date) > 86400;
                                        if (qh7Var2.b4()) {
                                            TLRPC.Message message2 = qh7Var2.k;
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
                                                    qh7 qh7Var3 = (qh7) sparseArrayArr[i3].valueAt(i19);
                                                    if (qh7Var3.f3()) {
                                                        i4 = i19;
                                                    } else {
                                                        i4 = i19;
                                                    }
                                                    z18 = true;
                                                    if (qh7Var3.b4()) {
                                                        TLRPC.Message message3 = qh7Var3.k;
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
                                    if (lh7Var != null) {
                                        ArrayList arrayList2 = lh7Var.d;
                                        z6 = z4;
                                        z5 = z3;
                                        int i20 = 0;
                                        while (i20 < arrayList2.size()) {
                                            qh7 qh7Var4 = (qh7) arrayList2.get(i20);
                                            if (qh7Var4.b4()) {
                                                TLRPC.Message message4 = qh7Var4.k;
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
                                    boolean z20 = user != null && cq7.w1(i17).a3;
                                    int i21 = user != null ? cq7.w1(i17).Z2 : cq7.w1(i17).Y2;
                                    if (encryptedChat == null && user != null && z20) {
                                        z7 = z20;
                                        if (i21 == Integer.MAX_VALUE) {
                                            z8 = true;
                                            if (chat != null || !chat.megagroup || z15 || z) {
                                                i5 = i17;
                                                if (!z15 || z || fh2.T(chat) || encryptedChat != null) {
                                                    efVar = efVar3;
                                                    i6 = 0;
                                                    z9 = false;
                                                } else {
                                                    if ((user == null || user.id == yuc.h(i5).e() || (user.bot && !user.support)) && chat == null) {
                                                        i6 = 0;
                                                        z11 = false;
                                                    } else if (qh7Var2 != null) {
                                                        i6 = (qh7Var2.y4() || !((messageAction = qh7Var2.k.action) == null || (messageAction instanceof TLRPC.TL_messageActionEmpty) || (messageAction instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction instanceof TLRPC.TL_messageActionPinMessage) || (messageAction instanceof TLRPC.TL_messageActionGeoProximityReached) || (messageAction instanceof TLRPC.TL_messageActionSetChatTheme)) || (!(qh7Var2.Z3() || z7 || fh2.N(chat)) || currentTime - qh7Var2.k.date > i21)) ? 0 : 1;
                                                        z11 = !qh7Var2.Z3();
                                                    } else {
                                                        int i22 = 1;
                                                        z11 = false;
                                                        int i23 = 0;
                                                        while (i22 >= 0) {
                                                            int i24 = 0;
                                                            while (true) {
                                                                i8 = i22;
                                                                if (i24 < sparseArrayArr[i22].size()) {
                                                                    qh7 qh7Var5 = (qh7) sparseArrayArr[i8].valueAt(i24);
                                                                    int i25 = i24;
                                                                    TLRPC.MessageAction messageAction3 = qh7Var5.k.action;
                                                                    boolean z21 = z11;
                                                                    if ((messageAction3 == null || (messageAction3 instanceof TLRPC.TL_messageActionEmpty) || (messageAction3 instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction3 instanceof TLRPC.TL_messageActionPinMessage) || (messageAction3 instanceof TLRPC.TL_messageActionGeoProximityReached)) && ((qh7Var5.Z3() || z7 || (chat != null && fh2.w(2, chat))) && currentTime - qh7Var5.k.date <= i21)) {
                                                                        i23++;
                                                                        if (!z21 && !qh7Var5.Z3()) {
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
                                                    if (i6 <= 0 || !z5 || (user != null && lvc.z(user))) {
                                                        efVar = efVar3;
                                                        z9 = z11;
                                                    } else {
                                                        FrameLayout frameLayout = new FrameLayout(parentActivity);
                                                        hl2 hl2Var2 = new hl2(1, z6cVar, parentActivity);
                                                        hl2Var2.setBackgroundDrawable(d7c.L0(false));
                                                        if (z8) {
                                                            hl2Var = hl2Var2;
                                                            hl2Var.e(uo6.a0("DeleteMessagesOptionAlso", null, 2131751448, lvc.k(user, true)), "", false, false, false);
                                                        } else {
                                                            hl2Var = hl2Var2;
                                                            if (chat == null) {
                                                                str = null;
                                                                i7 = 2131751449;
                                                            } else if (z11 || i6 == size) {
                                                                hl2Var.e(uo6.M0(2131751463, null), "", false, false, false);
                                                            } else {
                                                                i7 = 2131751449;
                                                                str = null;
                                                            }
                                                            hl2Var.e(uo6.M0(i7, str), "", false, false, false);
                                                        }
                                                        hl2 hl2Var3 = hl2Var;
                                                        hl2Var3.setPadding(uo6.a0 ? cn.M(16.0f) : cn.M(8.0f), 0, uo6.a0 ? cn.M(8.0f) : cn.M(16.0f), 0);
                                                        frameLayout.addView(hl2Var3, eff.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                        hl2Var3.setOnClickListener(new zf(zArr, (byte) 4));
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
                                                if (qh7Var2 != null) {
                                                    TLRPC.MessageAction messageAction4 = qh7Var2.k.action;
                                                    if (messageAction4 == null || (messageAction4 instanceof TLRPC.TL_messageActionEmpty) || (messageAction4 instanceof TLRPC.TL_messageActionChatDeleteUser) || (messageAction4 instanceof TLRPC.TL_messageActionChatJoinedByLink) || (messageAction4 instanceof TLRPC.TL_messageActionChatAddUser)) {
                                                        if (lh7Var != null) {
                                                            arrayList3.addAll(lh7Var.d);
                                                        } else {
                                                            arrayList3.add(qh7Var2);
                                                        }
                                                    }
                                                    i9 = (!qh7Var2.y4() && qh7.E0(qh7Var2.k) == j && ((messageAction2 = qh7Var2.k.action) == null || (messageAction2 instanceof TLRPC.TL_messageActionEmpty)) && qh7Var2.Z3() && currentTime - qh7Var2.k.date <= i21) ? 1 : 0;
                                                } else {
                                                    int i26 = 1;
                                                    int i27 = 0;
                                                    while (i26 >= 0) {
                                                        int i28 = i27;
                                                        int i29 = 0;
                                                        while (i29 < sparseArrayArr[i26].size()) {
                                                            qh7 qh7Var6 = (qh7) sparseArrayArr[i26].valueAt(i29);
                                                            int i30 = i29;
                                                            if (i26 == 1 && qh7Var6.Z3()) {
                                                                TLRPC.Message message5 = qh7Var6.k;
                                                                i10 = i26;
                                                                if (message5.action == null && currentTime - message5.date <= i21) {
                                                                    i28++;
                                                                }
                                                            } else {
                                                                i10 = i26;
                                                            }
                                                            arrayList3.add(qh7Var6);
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
                                                        return j4 > 0 ? cq7.w1(i32).b2(Long.valueOf(j4)) : cq7.w1(i32).O0(Long.valueOf(-j4));
                                                    }
                                                }).filter(new zi((byte) 1)).filter(new cj((byte) 0, yuc.h(i17).e())).collect(Collectors.toCollection(new zo1((byte) 0)));
                                                if (!arrayList4.isEmpty()) {
                                                    if (channelParticipantArr != null) {
                                                        zk3 zk3Var = new zk3(eVar, chat, arrayList3, arrayList4, channelParticipantArr, j, i, i2, false, runnable);
                                                        if (vo1Var2 != null) {
                                                            final byte b3 = 0;
                                                            zk3Var.J0 = new DialogInterface.OnDismissListener() { // from class: vi
                                                                @Override // android.content.DialogInterface.OnDismissListener
                                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                                    byte b22 = b3;
                                                                    vo1 vo1Var22 = vo1Var2;
                                                                    switch (b22) {
                                                                        case 0:
                                                                            vo1Var22.run();
                                                                            break;
                                                                        case 1:
                                                                            if (vo1Var22 != null) {
                                                                                vo1Var22.run();
                                                                                break;
                                                                            }
                                                                            break;
                                                                        default:
                                                                            if (vo1Var22 != null) {
                                                                                vo1Var22.run();
                                                                                break;
                                                                            }
                                                                            break;
                                                                    }
                                                                }
                                                            };
                                                        }
                                                        zk3Var.show();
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
                                                        tLMethod_channels_getParticipant.channel = cq7.k1(chat);
                                                        tLMethod_channels_getParticipant.participant = cq7.o1((TLObject) arrayList4.get(i32));
                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i17);
                                                        ArrayList arrayList5 = arrayList4;
                                                        final int[] iArr3 = iArr2;
                                                        final int[] iArr4 = iArr;
                                                        final vo1 vo1Var3 = vo1Var2;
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
                                                                final qh7 qh7Var7 = qh7Var;
                                                                final SparseArray[] sparseArrayArr2 = sparseArrayArr;
                                                                final lh7 lh7Var2 = lh7Var;
                                                                final int i35 = i;
                                                                final int i36 = i2;
                                                                final Runnable runnable2 = runnable;
                                                                final vo1 vo1Var4 = vo1Var3;
                                                                final z6c z6cVar2 = z6cVar;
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
                                                                            el.y(eVar2, user2, chat2, encryptedChat2, chatFull2, j4, qh7Var7, sparseArrayArr2, lh7Var2, i35, i36, channelParticipantArr4, runnable2, vo1Var4, z6cVar2);
                                                                        }
                                                                    }
                                                                });
                                                            }
                                                        };
                                                        int i33 = i32;
                                                        iArr4[i33] = connectionsManager.sendRequest(tLMethod_channels_getParticipant, requestDelegate);
                                                        vo1Var2 = vo1Var;
                                                        size2 = size2;
                                                        iArr = iArr4;
                                                        iArr2 = iArr3;
                                                        i32 = i33 + 1;
                                                        i17 = i17;
                                                        arrayList4 = arrayList5;
                                                    }
                                                    cn.h3(new pk7((Object) efVarArr, (Object) iArr, i17, (Object) vo1Var, (Object) eVar, (byte) 3), 1000L);
                                                    return;
                                                }
                                                i5 = i17;
                                                if (i31 <= 0 || !z5) {
                                                    z14 = false;
                                                } else {
                                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                                    hl2 hl2Var4 = new hl2(1, z6cVar, parentActivity);
                                                    hl2Var4.setBackgroundDrawable(d7c.L0(false));
                                                    hl2Var4.e(uo6.M0(2131751449, null), "", false, false, false);
                                                    hl2Var4.setPadding(uo6.a0 ? cn.M(16.0f) : cn.M(8.0f), 0, uo6.a0 ? cn.M(8.0f) : cn.M(16.0f), 0);
                                                    frameLayout2.addView(hl2Var4, eff.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                    hl2Var4.setOnClickListener(new zf(zArr, (byte) 3));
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
                                                    long e = z23 ? yuc.h(i41).e() : j4;
                                                    qh7 qh7Var7 = qh7Var;
                                                    TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                    long j9 = j;
                                                    int i42 = i;
                                                    boolean[] zArr2 = zArr;
                                                    int i43 = i2;
                                                    ArrayList arrayList9 = null;
                                                    if (qh7Var7 != null) {
                                                        ArrayList arrayList10 = new ArrayList();
                                                        ArrayList arrayList11 = new ArrayList();
                                                        lh7 lh7Var2 = lh7Var;
                                                        if (lh7Var2 != null) {
                                                            ArrayList arrayList12 = lh7Var2.d;
                                                            c = 0;
                                                            int i44 = 0;
                                                            while (i44 < arrayList12.size()) {
                                                                qh7 qh7Var8 = (qh7) arrayList12.get(i44);
                                                                int i45 = i41;
                                                                if (qh7.o3(qh7Var8.k)) {
                                                                    arrayList10.add(qh7Var8);
                                                                } else {
                                                                    arrayList11.add(Integer.valueOf(qh7Var8.i1()));
                                                                    if (encryptedChat2 != null) {
                                                                        j8 = e;
                                                                        if (qh7Var8.k.random_id != 0 && qh7Var8.D != 10) {
                                                                            if (arrayList9 == null) {
                                                                                arrayList9 = new ArrayList();
                                                                            }
                                                                            ArrayList arrayList13 = arrayList9;
                                                                            arrayList13.add(Long.valueOf(qh7Var8.k.random_id));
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
                                                            if (qh7.o3(qh7Var7.k)) {
                                                                arrayList10.add(qh7Var7);
                                                            } else {
                                                                arrayList11.add(Integer.valueOf(qh7Var7.i1()));
                                                                if (encryptedChat2 != null && qh7Var7.k.random_id != 0 && qh7Var7.D != 10) {
                                                                    ArrayList arrayList14 = new ArrayList();
                                                                    arrayList14.add(Long.valueOf(qh7Var7.k.random_id));
                                                                    arrayList7 = arrayList14;
                                                                    long j10 = (j9 == 0 && (peer = qh7Var7.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j5;
                                                                    if (arrayList11.isEmpty()) {
                                                                        r3 = c;
                                                                        arrayList8 = arrayList10;
                                                                        j6 = j10;
                                                                        i39 = 1;
                                                                        cq7.w1(i38).X(arrayList11, arrayList7, encryptedChat2, j6, i42, zArr2[c], i43);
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
                                                                        qh7 qh7Var9 = (qh7) obj;
                                                                        cq7 w1 = cq7.w1(i38);
                                                                        ArrayList arrayList15 = new ArrayList();
                                                                        arrayList15.add(Integer.valueOf(qh7Var9.i1()));
                                                                        if (j6 == 0 || !im3.y(j6)) {
                                                                            j7 = 0;
                                                                        } else {
                                                                            TLRPC.Chat O0 = w1.O0(Long.valueOf(-j6));
                                                                            j7 = fh2.T(O0) ? O0.id : 0L;
                                                                        }
                                                                        w1.y3(arrayList15, j6);
                                                                        qs7 messagesStorage = w1.getMessagesStorage();
                                                                        int T0 = qh7Var9.T0();
                                                                        messagesStorage.getClass();
                                                                        jv6 jv6Var = new jv6(i39);
                                                                        ArrayList arrayList16 = new ArrayList(i39);
                                                                        arrayList16.add(Integer.valueOf(T0));
                                                                        jv6Var.k(j6, arrayList16);
                                                                        messagesStorage.J(new jn7(messagesStorage, jv6Var, (boolean) r3, (byte) 2));
                                                                        w1.getMessagesStorage().S0(j6, arrayList15, true, true, qh7.p5(qh7Var9.k) ? 9 : r3, i42);
                                                                        w1.getMessagesStorage().W1(j6, j7, arrayList15, null);
                                                                        v28 notificationCenter = w1.getNotificationCenter();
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
                                                                        notificationCenter.k(v28.v, objArr);
                                                                        if (!qh7.p5(qh7Var9.k) || qh7Var9.n5()) {
                                                                            TLMethod_ephemeral_deleteMessage tLMethod_ephemeral_deleteMessage = new TLMethod_ephemeral_deleteMessage();
                                                                            tLMethod_ephemeral_deleteMessage.peer = w1.n1(qh7.E0(qh7Var9.k));
                                                                            TLRPC.Message message6 = qh7Var9.k;
                                                                            tLMethod_ephemeral_deleteMessage.receiver_id = w1.s1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                            tLMethod_ephemeral_deleteMessage.id = qh7Var9.T0();
                                                                            w1.getConnectionsManager().sendRequestTyped(tLMethod_ephemeral_deleteMessage, new ns0(r3));
                                                                        } else {
                                                                            TLMethod_ephemeral_deleteWelcomeMessage tLMethod_ephemeral_deleteWelcomeMessage = new TLMethod_ephemeral_deleteWelcomeMessage();
                                                                            tLMethod_ephemeral_deleteWelcomeMessage.peer = w1.n1(qh7.E0(qh7Var9.k));
                                                                            tLMethod_ephemeral_deleteWelcomeMessage.id = qh7Var9.T0();
                                                                            w1.getConnectionsManager().sendRequestTyped(tLMethod_ephemeral_deleteWelcomeMessage, new ns0(r3));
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
                                                                    qh7 qh7Var10 = (qh7) sparseArrayArr2[i47].valueAt(i49);
                                                                    int i50 = i46;
                                                                    long j12 = qh7Var10.k.random_id;
                                                                    if (j12 != 0 && qh7Var10.D != 10) {
                                                                        arrayList6.add(Long.valueOf(j12));
                                                                    }
                                                                    i49++;
                                                                    i46 = i50;
                                                                }
                                                            } else {
                                                                arrayList6 = null;
                                                            }
                                                            int i51 = i46;
                                                            cq7.w1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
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
                                                    efVar2.V = uo6.M0(2131751419, null);
                                                } else {
                                                    efVar2.V = uo6.a0(null, null, 2131751442, uo6.G(i35, "messages", new Object[0]));
                                                }
                                            } else if (i35 == 1) {
                                                str2 = null;
                                                efVar2 = efVar5;
                                                efVar2.V = uo6.M0(2131743285, null);
                                            } else {
                                                efVar2 = efVar5;
                                                str2 = null;
                                                efVar2.V = uo6.a0(null, null, 2131743286, uo6.G(i35, "messages", new Object[0]));
                                            }
                                            if (z12) {
                                                if (chat == null || !z9) {
                                                    if (!z10 || z8 || i34 == i35) {
                                                        if (chat == null || !chat.megagroup || z15) {
                                                            if (i35 == 1) {
                                                                efVar2.X = uo6.M0(2131754046, null);
                                                            } else {
                                                                efVar2.X = uo6.M0(2131754054, null);
                                                            }
                                                        } else if (i35 == 1) {
                                                            efVar2.X = uo6.M0((qh7Var == null || !qh7.o3(qh7Var.k)) ? 2131754045 : 2131754046, null);
                                                        } else {
                                                            efVar2.X = uo6.M0(2131754053, null);
                                                        }
                                                    } else if (chat != null) {
                                                        efVar2.X = uo6.a0("DeleteMessagesTextGroup", null, 2131751444, uo6.G(i34, "messages", new Object[0]));
                                                    } else {
                                                        efVar2.X = cn.W2(uo6.a0("DeleteMessagesText", null, 2131751445, uo6.G(i34, "messages", new Object[0]), lvc.k(user, true)));
                                                    }
                                                } else if (z10 && i34 != i35) {
                                                    efVar2.X = uo6.a0(null, null, 2131751443, uo6.G(i34, "messages", new Object[0]));
                                                } else if (i35 == 1) {
                                                    efVar2.X = uo6.M0(2131754046, null);
                                                } else {
                                                    efVar2.X = uo6.M0(2131754054, null);
                                                }
                                            } else if (i35 == 1) {
                                                efVar2.X = uo6.M0(2131754016, str2);
                                            } else {
                                                efVar2.X = uo6.M0(2131754017, str2);
                                            }
                                            if (qh7Var == null) {
                                                z13 = qh7Var.G3() && !qh7.x3(qh7Var.k);
                                                if (z13) {
                                                    long j5 = ((TLRPC.TL_messageMediaGiveaway) qh7Var.k.media).until_date * 1000;
                                                    str3 = uo6.D0().t0().format(new Date(j5));
                                                    z13 = System.currentTimeMillis() < j5;
                                                }
                                                str3 = null;
                                            } else if (i35 == 1) {
                                                boolean z23 = false;
                                                str3 = null;
                                                for (int i37 = 1; i37 >= 0; i37--) {
                                                    for (int i38 = 0; i38 < sparseArrayArr[i37].size(); i38++) {
                                                        qh7 qh7Var7 = (qh7) sparseArrayArr[i37].valueAt(i38);
                                                        boolean z24 = qh7Var7.G3() && !qh7.x3(qh7Var7.k);
                                                        if (z24) {
                                                            long j6 = ((TLRPC.TL_messageMediaGiveaway) qh7Var7.k.media).until_date * 1000;
                                                            str3 = uo6.D0().t0().format(new Date(j6));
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
                                                    int g = (int) cq7.w1(i36).r4.h.g(timeUnit);
                                                    efVar2.V = uo6.M0(2131743783, null);
                                                    efVar2.X = cn.W2(uo6.a0(null, null, 2131743782, Integer.valueOf(g)));
                                                    alertDialog$Builder4.j(uo6.M0(2131743785, null), weVar);
                                                    alertDialog$Builder = alertDialog$Builder4;
                                                } else if (!z13 || z12) {
                                                    alertDialog$Builder4.j(uo6.M0(z12 ? 2131745885 : 2131751521, null), weVar);
                                                    alertDialog$Builder = alertDialog$Builder4;
                                                } else {
                                                    efVar2.V = uo6.M0(2131753434, null);
                                                    efVar2.X = cn.W2(uo6.a0(null, null, 2131753435, str3));
                                                    alertDialog$Builder4.h(uo6.M0(2131751521, null), weVar);
                                                    alertDialog$Builder = alertDialog$Builder4;
                                                }
                                            } else {
                                                int g2 = (int) cq7.w1(i36).r4.h.g(timeUnit);
                                                r8 = 0;
                                                efVar2.V = uo6.M0(2131743786, null);
                                                efVar2.X = cn.W2(uo6.a0(null, null, 2131743784, Integer.valueOf(g2)));
                                                AlertDialog$Builder alertDialog$Builder5 = alertDialog$Builder2;
                                                alertDialog$Builder5.j(uo6.M0(2131743785, null), weVar);
                                                alertDialog$Builder = alertDialog$Builder5;
                                            }
                                            alertDialog$Builder.g(uo6.M0(2131752532, r8), r8);
                                            efVar2.R = new DialogInterface.OnDismissListener() { // from class: vi
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b22 = b4;
                                                    vo1 vo1Var22 = vo1Var;
                                                    switch (b22) {
                                                        case 0:
                                                            vo1Var22.run();
                                                            break;
                                                        case 1:
                                                            if (vo1Var22 != null) {
                                                                vo1Var22.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (vo1Var22 != null) {
                                                                vo1Var22.run();
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            };
                                            eVar.showDialog(efVar2);
                                            textView = (TextView) efVar2.d(-1);
                                            if (textView != null) {
                                                f8c.X(textView, d7c.k7, r8);
                                            }
                                            textView2 = (TextView) efVar2.d(-3);
                                            if (textView2 == null) {
                                                efVar2.x0.setPadding(cn.M(12.0f), cn.M(0.0f), cn.M(8.0f), cn.M(12.0f));
                                                ((ViewGroup.MarginLayoutParams) efVar2.x0.getLayoutParams()).topMargin = cn.M(-8.0f);
                                                f8c.X(textView2, d7c.k7, null);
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
                                            long e = z232 ? yuc.h(i41).e() : j42;
                                            qh7 qh7Var72 = qh7Var;
                                            TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                            long j9 = j;
                                            int i42 = i;
                                            boolean[] zArr2 = zArr;
                                            int i43 = i2;
                                            ArrayList arrayList9 = null;
                                            if (qh7Var72 != null) {
                                                ArrayList arrayList10 = new ArrayList();
                                                ArrayList arrayList11 = new ArrayList();
                                                lh7 lh7Var2 = lh7Var;
                                                if (lh7Var2 != null) {
                                                    ArrayList arrayList12 = lh7Var2.d;
                                                    c = 0;
                                                    int i44 = 0;
                                                    while (i44 < arrayList12.size()) {
                                                        qh7 qh7Var8 = (qh7) arrayList12.get(i44);
                                                        int i45 = i41;
                                                        if (qh7.o3(qh7Var8.k)) {
                                                            arrayList10.add(qh7Var8);
                                                        } else {
                                                            arrayList11.add(Integer.valueOf(qh7Var8.i1()));
                                                            if (encryptedChat2 != null) {
                                                                j8 = e;
                                                                if (qh7Var8.k.random_id != 0 && qh7Var8.D != 10) {
                                                                    if (arrayList9 == null) {
                                                                        arrayList9 = new ArrayList();
                                                                    }
                                                                    ArrayList arrayList13 = arrayList9;
                                                                    arrayList13.add(Long.valueOf(qh7Var8.k.random_id));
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
                                                    if (qh7.o3(qh7Var72.k)) {
                                                        arrayList10.add(qh7Var72);
                                                    } else {
                                                        arrayList11.add(Integer.valueOf(qh7Var72.i1()));
                                                        if (encryptedChat2 != null && qh7Var72.k.random_id != 0 && qh7Var72.D != 10) {
                                                            ArrayList arrayList14 = new ArrayList();
                                                            arrayList14.add(Long.valueOf(qh7Var72.k.random_id));
                                                            arrayList7 = arrayList14;
                                                            long j10 = (j9 == 0 && (peer = qh7Var72.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j52;
                                                            if (arrayList11.isEmpty()) {
                                                                r3 = c;
                                                                arrayList8 = arrayList10;
                                                                j62 = j10;
                                                                i39 = 1;
                                                                cq7.w1(i382).X(arrayList11, arrayList7, encryptedChat2, j62, i42, zArr2[c], i43);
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
                                                                qh7 qh7Var9 = (qh7) obj;
                                                                cq7 w1 = cq7.w1(i382);
                                                                ArrayList arrayList15 = new ArrayList();
                                                                arrayList15.add(Integer.valueOf(qh7Var9.i1()));
                                                                if (j62 == 0 || !im3.y(j62)) {
                                                                    j7 = 0;
                                                                } else {
                                                                    TLRPC.Chat O0 = w1.O0(Long.valueOf(-j62));
                                                                    j7 = fh2.T(O0) ? O0.id : 0L;
                                                                }
                                                                w1.y3(arrayList15, j62);
                                                                qs7 messagesStorage = w1.getMessagesStorage();
                                                                int T0 = qh7Var9.T0();
                                                                messagesStorage.getClass();
                                                                jv6 jv6Var = new jv6(i39);
                                                                ArrayList arrayList16 = new ArrayList(i39);
                                                                arrayList16.add(Integer.valueOf(T0));
                                                                jv6Var.k(j62, arrayList16);
                                                                messagesStorage.J(new jn7(messagesStorage, jv6Var, (boolean) r3, (byte) 2));
                                                                w1.getMessagesStorage().S0(j62, arrayList15, true, true, qh7.p5(qh7Var9.k) ? 9 : r3, i42);
                                                                w1.getMessagesStorage().W1(j62, j7, arrayList15, null);
                                                                v28 notificationCenter = w1.getNotificationCenter();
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
                                                                notificationCenter.k(v28.v, objArr);
                                                                if (!qh7.p5(qh7Var9.k) || qh7Var9.n5()) {
                                                                    TLMethod_ephemeral_deleteMessage tLMethod_ephemeral_deleteMessage = new TLMethod_ephemeral_deleteMessage();
                                                                    tLMethod_ephemeral_deleteMessage.peer = w1.n1(qh7.E0(qh7Var9.k));
                                                                    TLRPC.Message message6 = qh7Var9.k;
                                                                    tLMethod_ephemeral_deleteMessage.receiver_id = w1.s1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                    tLMethod_ephemeral_deleteMessage.id = qh7Var9.T0();
                                                                    w1.getConnectionsManager().sendRequestTyped(tLMethod_ephemeral_deleteMessage, new ns0(r3));
                                                                } else {
                                                                    TLMethod_ephemeral_deleteWelcomeMessage tLMethod_ephemeral_deleteWelcomeMessage = new TLMethod_ephemeral_deleteWelcomeMessage();
                                                                    tLMethod_ephemeral_deleteWelcomeMessage.peer = w1.n1(qh7.E0(qh7Var9.k));
                                                                    tLMethod_ephemeral_deleteWelcomeMessage.id = qh7Var9.T0();
                                                                    w1.getConnectionsManager().sendRequestTyped(tLMethod_ephemeral_deleteWelcomeMessage, new ns0(r3));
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
                                                            qh7 qh7Var10 = (qh7) sparseArrayArr2[i47].valueAt(i49);
                                                            int i50 = i46;
                                                            long j12 = qh7Var10.k.random_id;
                                                            if (j12 != 0 && qh7Var10.D != 10) {
                                                                arrayList6.add(Long.valueOf(j12));
                                                            }
                                                            i49++;
                                                            i46 = i50;
                                                        }
                                                    } else {
                                                        arrayList6 = null;
                                                    }
                                                    int i51 = i46;
                                                    cq7.w1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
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
                                    if (qh7Var == null) {
                                    }
                                    TimeUnit timeUnit2 = TimeUnit.HOURS;
                                    if (z6) {
                                    }
                                    alertDialog$Builder.g(uo6.M0(2131752532, r8), r8);
                                    efVar2.R = new DialogInterface.OnDismissListener() { // from class: vi
                                        @Override // android.content.DialogInterface.OnDismissListener
                                        public final void onDismiss(DialogInterface dialogInterface) {
                                            byte b22 = b42;
                                            vo1 vo1Var22 = vo1Var;
                                            switch (b22) {
                                                case 0:
                                                    vo1Var22.run();
                                                    break;
                                                case 1:
                                                    if (vo1Var22 != null) {
                                                        vo1Var22.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (vo1Var22 != null) {
                                                        vo1Var22.run();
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
                                    String M0 = uo6.M0(2131748356, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    efVar.X = uo6.M0(2131748357, null);
                                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(uo6.M0(2131748359, null), new mf(launchActivity, (byte) 2));
                                    return efVar;
                                }
                            }
