// default package

import android.app.Activity;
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
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class ek {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static ee A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder V2 = cm.V2(on6.M0(2131746910, null));
        ee eeVar = alertDialog$Builder.a;
        eeVar.X = V2;
        int i = j6c.F5;
        alertDialog$Builder.l(R.raw.permission_request_location, 72, j6c.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(on6.M0(2131746906, null), new kf(activity, (byte) 0));
        alertDialog$Builder.g(on6.M0(2131751731, null), null);
        return eeVar;
    }

    public static ee B(Activity activity, boolean z, TLRPC.User user, lr7 lr7Var, f6c f6cVar) {
        int[] iArr = new int[1];
        String[] strArr = {on6.M0(2131745215, null), on6.M0(2131745214, null), on6.M0(2131745213, null), on6.M0(2131745212, null)};
        LinearLayout m = nk4.m(activity, 1);
        m.setPadding(0, 0, 0, cm.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(on6.M0(2131748526, null));
        } else if (user != null) {
            textView.setText(on6.a0(null, null, 2131748523, muc.k(user, true)));
        } else {
            textView.setText(on6.M0(2131748524, null));
        }
        m7c.X(textView, j6c.d5, f6cVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((on6.a0 ? 5 : 3) | 48);
        m.addView(textView, zdf.t(-2, -2, (on6.a0 ? 5 : 3) | 48, 24, z ? 4 : 0, 24, 8));
        int i = 0;
        while (i < 4) {
            ji9 ji9Var = new ji9(activity, f6cVar);
            ji9Var.d = (byte) 42;
            ji9Var.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
            ji9Var.setTag(Integer.valueOf(i));
            a(ji9Var, j6c.a7, j6c.y5, f6cVar);
            ji9Var.b(strArr[i], iArr[0] == i);
            m.addView(ji9Var);
            ji9Var.setOnClickListener(new ig(iArr, m));
            i++;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, activity);
        ee eeVar = alertDialog$Builder.a;
        if (z) {
            eeVar.V = on6.M0(2131748525, null);
        } else {
            int i2 = j6c.F5;
            int f = f6cVar != null ? f6cVar.f(i2) : j6c.v0(null, i2, false);
            eeVar.f0 = new yva(activity, 0);
            eeVar.g0 = f;
            eeVar.h0 = -1;
            if (f6cVar == null) {
                alertDialog$Builder.m(i2, null);
            }
        }
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(on6.M0(2131745057, null), new n(iArr, lr7Var, (byte) 7));
        alertDialog$Builder.h(on6.M0(2131752564, null), null);
        return eeVar;
    }

    public static jz0 C(final long j, final long j2, final f6c f6cVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        jz0 i = wz8.i(eVar.getParentActivity(), false, 1, f6cVar);
        i.R = on6.M0(2131747530, null);
        i.S = true;
        CharSequence[] charSequenceArr = {on6.a0("MuteFor", null, 2131747987, on6.G(1, "Hours", new Object[0])), on6.a0("MuteFor", null, 2131747987, on6.G(8, "Hours", new Object[0])), on6.a0("MuteFor", null, 2131747987, on6.G(2, "Days", new Object[0])), on6.M0(2131747988, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: oh
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3;
                if (i2 == 0) {
                    i3 = 0;
                } else {
                    int i4 = 1;
                    if (i2 != 1) {
                        i4 = 2;
                        if (i2 != 2) {
                            i4 = 3;
                        }
                    }
                    i3 = i4;
                }
                t38.n(ztc.w0).T(j, i3, j2);
                e eVar2 = eVar;
                if (d51.a(eVar2)) {
                    d51.z(eVar2, i3, 0, f6cVar).j();
                }
            }
        };
        i.O = charSequenceArr;
        i.N = onClickListener;
        return i;
    }

    public static void D(Context context, f6c f6cVar, ck ckVar) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (context == null) {
            return;
        }
        int i = j6c.d5;
        if (f6cVar != null) {
            v0 = f6cVar.f(i);
            v02 = f6cVar.f(j6c.b5);
            f6cVar.f(j6c.sj);
            f6cVar.f(j6c.wj);
            f6cVar.f(j6c.y8);
            f6cVar.f(j6c.A8);
            f6cVar.f(j6c.c6);
            v03 = f6cVar.f(j6c.Bi);
            v04 = f6cVar.f(j6c.xi);
            v05 = f6cVar.f(j6c.zi);
        } else {
            v0 = j6c.v0(null, i, false);
            v02 = j6c.v0(null, j6c.b5, false);
            j6c.v0(null, j6c.sj, false);
            j6c.v0(null, j6c.wj, false);
            j6c.v0(null, j6c.y8, false);
            j6c.v0(null, j6c.A8, false);
            j6c.v0(null, j6c.c6, false);
            v03 = j6c.v0(null, j6c.Bi, false);
            v04 = j6c.v0(null, j6c.xi, false);
            v05 = j6c.v0(null, j6c.zi, false);
        }
        int i2 = v04;
        int i3 = v05;
        sud sudVar = new sud(context, f6cVar);
        Object obj = sudVar.b;
        ((jz0) obj).x0 = false;
        int[] iArr = {30, 60, v18.E1, v18.J2, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        rj rjVar = new rj(context, f6cVar, iArr);
        rjVar.setMinValue(0);
        rjVar.setMaxValue(20);
        rjVar.setTextColor(v0);
        rjVar.setValue(0);
        byte b = 1;
        rjVar.setFormatter(new kh(iArr, b));
        mj mjVar = new mj(context, rjVar, b);
        mjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        mjVar.addView(frameLayout, zdf.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(on6.M0(2131747985, null));
        textView.setTextColor(v0);
        xv2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, zdf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        mjVar.addView(linearLayout, zdf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        ac acVar = new ac(context, (byte) 6);
        linearLayout.addView(rjVar, zdf.l(1.0f, 0, v18.s4));
        rjVar.setOnValueChangedListener(new wg((byte) 19));
        acVar.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(cm.o());
        int M = cm.M(8.0f);
        acVar.setBackgroundDrawable(j6c.g0(M, M, M, M, i2, i3, i3));
        acVar.setText(on6.M0(2131753852, null));
        mjVar.addView(acVar, zdf.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new xg((Object) iArr, (Object) rjVar, (Object) ckVar, (Object) sudVar, (byte) 2));
        jz0 jz0Var = (jz0) obj;
        jz0Var.Q = mjVar;
        jz0Var.show();
        jz0Var.n0(v02);
        jz0Var.E(v02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = str;
        HashMap hashMap = new HashMap();
        int i = j6c.F5;
        hashMap.put("info1", Integer.valueOf(j6c.v0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(j6c.v0(null, i, false)));
        alertDialog$Builder.l(R.raw.not_available, 52, j6c.v0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        eeVar.a0 = true;
        alertDialog$Builder.j(on6.M0(2131752000, null), null);
        eeVar.X = str2;
        return alertDialog$Builder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ee F(Activity activity, long j, final long j2, int i, final Runnable runnable, f6c f6cVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = ep7.s1(ztc.w0).c4;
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
            charSequenceArr = new String[]{on6.M0(2131747486, null), on6.M0(2131747488, null), on6.M0(2131747487, null), on6.M0(2131747489, null), on6.M0(2131747485, null)};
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
                charSequenceArr2[0] = on6.M0(2131747488, null);
                charSequenceArr2[1] = on6.M0(2131747487, null);
                charSequenceArr2[c] = on6.M0(2131747489, null);
                charSequenceArr2[3] = on6.M0(2131747485, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = on6.M0(2131747488, null);
            charSequenceArr22[1] = on6.M0(2131747487, null);
            charSequenceArr22[c] = on6.M0(2131747489, null);
            charSequenceArr22[3] = on6.M0(2131747485, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout m = nk4.m(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, f6cVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            ji9 ji9Var = new ji9(activity, f6cVar);
            ji9Var.setPadding(cm.M(4.0f), i7, cm.M(4.0f), i7);
            ji9Var.setTag(Integer.valueOf(i8));
            a(ji9Var, j6c.a7, j6c.y5, f6cVar);
            ji9Var.b(charSequenceArr[i8], iArr[i7] == i8 ? 1 : i7);
            m.addView(ji9Var);
            ji9Var.setOnClickListener(new View.OnClickListener() { // from class: tg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i9 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = ep7.s1(ztc.w0).c4.edit();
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
                        t38.n(ztc.w0).f(j4, j2);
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
                        t38.n(ztc.w0).g(i13);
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
        String M0 = on6.M0(2131747512, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(on6.M0(2131752564, null), null);
        return eeVar;
    }

    public static void G(int i, long j, y93 y93Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            ih ihVar = new ih(i, j, y93Var, context, photo);
            jz0 jz0Var = new jz0(1, (f6c) y93Var, context, true);
            jz0Var.D();
            jz0Var.R = on6.M0(2131745816, null);
            jz0Var.S = true;
            CharSequence[] charSequenceArr = {on6.M0(2131745825, null), on6.M0(2131745831, null), on6.M0(2131745824, null), on6.M0(2131745833, null), on6.M0(2131745830, null), on6.M0(2131745828, null), on6.M0(2131745827, null), on6.M0(2131745829, null)};
            int[] iArr = {R.drawable.msg_clearcache, R.drawable.msg_report_fake, R.drawable.msg_report_violence, R.drawable.msg_block2, R.drawable.msg_report_drugs, R.drawable.msg_report_personal, R.drawable.msg_report_xxx, R.drawable.msg_report_other};
            jh jhVar = new jh(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, y93Var, ihVar, (byte) 0);
            jz0Var.O = charSequenceArr;
            jz0Var.P = iArr;
            jz0Var.N = jhVar;
            jz0Var.show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, vi] */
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
    public static sud H(final Context context, final long j, long j2, int i, boolean z, final ck ckVar, Runnable runnable, bk bkVar, f6c f6cVar) {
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
        tl7 tl7Var;
        int[] iArr2;
        final yi yiVar;
        t7 t7Var2;
        int i2;
        ei9 ei9Var;
        int i3;
        String[] strArr2;
        bi9 bi9Var;
        tl7 tl7Var2;
        ?? r4;
        int i4;
        final jz0 jz0Var;
        TLRPC.User X1;
        TLRPC.UserStatus userStatus;
        boolean z2;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = ztc.h(ztc.w0).e();
        final sud sudVar = new sud(context, f6cVar);
        Object obj2 = sudVar.b;
        ((jz0) obj2).x0 = false;
        final s48 s48Var = new s48(context, f6cVar);
        int i5 = bkVar.a;
        int i6 = bkVar.c;
        int i7 = bkVar.b;
        s48Var.setTextColor(i5);
        s48Var.setTextOffset(cm.M(10.0f));
        s48Var.setItemCount(5);
        final yi yiVar2 = new yi(context, f6cVar);
        yiVar2.setWrapSelectorWheel(true);
        yiVar2.setAllItemsCount(24);
        yiVar2.setItemCount(5);
        yiVar2.setTextColor(i5);
        yiVar2.setTextOffset(-cm.M(10.0f));
        final zi ziVar = new zi(context, f6cVar);
        ziVar.setWrapSelectorWheel(true);
        ziVar.setAllItemsCount(60);
        ziVar.setItemCount(5);
        ziVar.setTextColor(i5);
        ziVar.setTextOffset(-cm.M(34.0f));
        ?? frameLayout2 = new FrameLayout(context);
        ?? viVar = new vi(context, s48Var, yiVar2, ziVar, (byte) 1);
        viVar.setClipToPadding(false);
        viVar.setClipChildren(false);
        viVar.setOrientation(1);
        frameLayout2.addView(viVar, zdf.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, zdf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        ViewGroup frameLayout4 = new FrameLayout(context);
        viVar.addView(frameLayout4, zdf.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        if (j == e) {
            r22 = 0;
            textView.setText(on6.M0(2131745112, null));
        } else {
            r22 = 0;
            textView.setText(on6.M0(2131745463, null));
        }
        textView.setTextColor(i5);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        frameLayout4.addView(textView, zdf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 12));
        boolean[] zArr2 = new boolean[1];
        zArr2[r22] = true;
        if (!gl3.D(j) || j == e || (X1 = ep7.s1(ztc.w0).X1(Long.valueOf(j))) == null || X1.bot || (userStatus = X1.status) == null || userStatus.expires <= 0) {
            context2 = context;
            viewGroup = frameLayout2;
            obj = obj2;
            j3 = e;
            frameLayout = frameLayout3;
            c = 2;
            r8 = viVar;
            viewGroup2 = frameLayout4;
            zArr = zArr2;
            t7Var = null;
        } else {
            String k = muc.k(X1, true);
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
            r8 = viVar;
            c = 2;
            zArr = zArr2;
            j3 = e;
            viewGroup2 = frameLayout4;
            t7Var = new t7(context, null, 0, bkVar.a, false, f6cVar);
            context2 = context;
            t7Var.setLongClickEnabled(z2);
            t7Var.setSubMenuOpenSide(2);
            t7Var.setIcon(R.drawable.ic_ab_other);
            t7Var.setBackground(j6c.c0(i6, 1, -1));
            viewGroup2.addView(t7Var, zdf.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            t7Var.g(1, on6.a0(null, null, 2131745454, str));
            t7Var.setContentDescription(on6.M0(2131754834, null));
        }
        byte b = 13;
        if (t7Var != null) {
            t7Var.setOnClickListener(new s(t7Var, bkVar, b));
            t7Var.setDelegate(new df((Object) ckVar, (Object) zArr, (Object) sudVar, (byte) 0));
        }
        ei9 ei9Var2 = new ei9(context2);
        bi9 bi9Var2 = new bi9(R.raw.notify_toggle, cm.M(24.0f), cm.M(24.0f), true, null);
        bi9Var2.F(true);
        bi9Var2.h = true;
        bi9Var2.start();
        bi9Var2.I(40);
        bi9Var2.L(40);
        ei9Var2.setScaleType(ImageView.ScaleType.CENTER);
        ei9Var2.setAnimation(bi9Var2);
        ei9Var2.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
        ei9Var2.setBackground(j6c.c0(i6, 1, -1));
        viewGroup2.addView(ei9Var2, zdf.d(40, 40.0f, 53, 0.0f, 8.0f, (t7Var != null ? 42 : 0) + 8, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        r8.addView(linearLayout, zdf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        char c2 = c;
        final ac acVar = new ac(context2, (byte) 1);
        linearLayout.addView(s48Var, zdf.l(0.5f, 0, v18.s4));
        s48Var.setMinValue(0);
        s48Var.setMaxValue(365);
        s48Var.setWrapSelectorWheel(false);
        s48Var.setFormatter(new pd3((byte) 19));
        Object obj3 = obj;
        final boolean[] zArr3 = zArr;
        final long j4 = j3;
        q48 q48Var = new q48() { // from class: tf
            @Override // q48
            public final void h(s48 s48Var2, int i8) {
                ek.g(ac.this, null, 0L, 0L, j4 == j ? 1 : 0, s48Var, yiVar2, ziVar);
            }
        };
        s48Var.setOnValueChangedListener(q48Var);
        yiVar2.setMinValue(0);
        yiVar2.setMaxValue(23);
        t7 t7Var3 = t7Var;
        linearLayout.addView(yiVar2, zdf.l(0.2f, 0, v18.s4));
        yiVar2.setFormatter(new pd3((byte) 21));
        yiVar2.setOnValueChangedListener(q48Var);
        ziVar.setMinValue(0);
        ziVar.setMaxValue(59);
        ziVar.setValue(0);
        ziVar.setFormatter(new pd3((byte) 22));
        linearLayout.addView(ziVar, zdf.l(0.3f, 0, v18.s4));
        ziVar.setOnValueChangedListener(q48Var);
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
                ziVar.setValue(calendar.get(12));
                yiVar2.setValue(calendar.get(11));
                s48Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr4 = {true};
        g(acVar, null, 0L, 0L, j4 == j ? 1 : 0, s48Var, yiVar2, ziVar);
        if (ConnectionsManager.getInstance(ztc.w0).isTestBackend()) {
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
            strArr[0] = on6.M0(2131748182, null);
            strArr[1] = "Every minute";
            strArr[c2] = "Every 5 minutes";
            strArr[3] = on6.M0(2131748184, null);
            strArr[4] = on6.M0(2131748181, null);
            strArr[5] = on6.M0(2131748185, null);
            strArr[6] = on6.M0(2131748183, null);
            strArr[7] = on6.M0(2131748187, null);
            strArr[8] = on6.M0(2131748186, null);
            strArr[9] = on6.M0(2131748180, null);
            tl7Var = null;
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
            tl7Var = null;
            strArr[0] = on6.M0(2131748182, null);
            strArr[1] = on6.M0(2131748184, null);
            strArr[c2] = on6.M0(2131748181, null);
            strArr[3] = on6.M0(2131748185, null);
            strArr[4] = on6.M0(2131748183, null);
            strArr[5] = on6.M0(2131748187, null);
            strArr[6] = on6.M0(2131748186, null);
            strArr[7] = on6.M0(2131748180, null);
        }
        String[] strArr3 = strArr;
        if (z) {
            iArr2 = iArr;
            yiVar = yiVar2;
            t7Var2 = t7Var3;
            i2 = i7;
            ei9Var = ei9Var2;
            i3 = 0;
            strArr2 = strArr3;
            bi9Var = bi9Var2;
            tl7Var2 = tl7Var;
            r4 = tl7Var2;
        } else {
            ?? frameLayout5 = new FrameLayout(context2);
            i2 = i7;
            int s = j6c.s(i2, j6c.p1(0.075f, i5));
            int[] iArr4 = iArr;
            int p1 = j6c.p1(0.1f, i5);
            ?? textView2 = new TextView(context2);
            strArr2 = strArr3;
            textView2.setTextSize(1, 13.0f);
            textView2.setTextColor(i5);
            textView2.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
            int M = cm.M(14.0f);
            int s2 = j6c.s(s, p1);
            textView2.setBackground(j6c.g0(M, M, M, M, s, s2, s2));
            textView2.setGravity(17);
            yiVar = yiVar2;
            i3 = 0;
            t7Var2 = t7Var3;
            ei9Var = ei9Var2;
            bi9Var = bi9Var2;
            tl7Var2 = new tl7(iArr4, iArr3, strArr2, textView2, (byte) 6);
            iArr2 = iArr4;
            tl7Var2.run();
            frameLayout5.addView(textView2, zdf.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            r8.addView(frameLayout5, zdf.o(-1, -2));
            tl7Var = textView2;
            r4 = frameLayout5;
        }
        acVar.setPadding(cm.M(34.0f), i3, cm.M(34.0f), i3);
        acVar.setGravity(17);
        acVar.setTextColor(bkVar.g);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(cm.o());
        int i8 = bkVar.h;
        float[] fArr = new float[1];
        fArr[i3] = 24.0f;
        acVar.setBackground(b6c.e(i8, fArr));
        r8.addView(acVar, zdf.t(-1, 48, 83, 16, 15, 16, 16));
        final Calendar calendar3 = calendar;
        int i9 = i2;
        acVar.setOnClickListener(new View.OnClickListener() { // from class: og
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr4[0] = false;
                int i10 = j4 == j ? 1 : 0;
                s48 s48Var2 = s48Var;
                yi yiVar3 = yiVar;
                zi ziVar2 = ziVar;
                boolean g = ek.g(null, null, 0L, 0L, i10, s48Var2, yiVar3, ziVar2);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, s48Var2.getValue());
                calendar4.set(11, yiVar3.getValue());
                calendar4.set(12, ziVar2.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                ckVar.B((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], zArr3[0]);
                ((jz0) sudVar.b).z0.run();
            }
        });
        jz0 jz0Var2 = (jz0) obj3;
        jz0Var2.Q = viewGroup;
        jz0Var2.show();
        jz0Var2.setOnDismissListener(new rg(runnable, zArr4));
        jz0Var2.n0(i9);
        jz0Var2.E(i9);
        if (tl7Var != null) {
            i4 = 1;
            jz0Var = jz0Var2;
            tl7Var.setOnClickListener(new th(frameLayout, f6cVar, jz0Var2, (FrameLayout) r4, iArr2, strArr2, iArr3, tl7Var2));
        } else {
            i4 = 1;
            jz0Var = jz0Var2;
        }
        final pr5[] pr5VarArr = new pr5[i4];
        final t7 t7Var4 = t7Var2;
        final bi9 bi9Var3 = bi9Var;
        ei9Var.setOnClickListener(new View.OnClickListener() { // from class: se
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String M0;
                boolean[] zArr5 = zArr3;
                byte b2 = 0;
                boolean z3 = zArr5[0];
                zArr5[0] = !z3;
                bi9 bi9Var4 = bi9Var3;
                int i10 = bi9Var4.e0;
                if (z3) {
                    if (i10 < 40) {
                        bi9Var4.I(40);
                    }
                    bi9Var4.L(80);
                    bi9Var4.start();
                } else {
                    if (i10 >= 40) {
                        bi9Var4.I(0);
                    }
                    bi9Var4.L(40);
                    bi9Var4.start();
                }
                pr5[] pr5VarArr2 = pr5VarArr;
                pr5 pr5Var = pr5VarArr2[0];
                if (pr5Var != null) {
                    pr5Var.f(true);
                    pr5VarArr2[0] = null;
                }
                ep7 s1 = ep7.s1(ztc.w0);
                long j6 = j;
                TLRPC.User X12 = s1.X1(Long.valueOf(j6));
                TLRPC.Chat M02 = ep7.s1(ztc.w0).M0(Long.valueOf(-j6));
                pr5 pr5Var2 = new pr5(context, 3);
                pr5VarArr2[0] = pr5Var2;
                pr5Var2.t();
                pr5Var2.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
                pr5Var2.s(20.0f);
                pr5Var2.u(cm.M(12.0f), cm.M(4.0f), j6c.p1(0.25f, -16777216));
                if (dg2.V(M02)) {
                    M0 = on6.M0(zArr5[0] ? 2131745458 : 2131745462, null);
                } else if (M02 != null || X12 == null) {
                    M0 = on6.M0(zArr5[0] ? 2131745456 : 2131745460, null);
                } else if (j6 == j4) {
                    M0 = on6.M0(zArr5[0] ? 2131745455 : 2131745459, null);
                } else {
                    M0 = on6.a0(null, null, zArr5[0] ? 2131745457 : 2131745461, muc.l(X12));
                }
                pr5Var2.v(M0);
                pr5Var2.d = 5000L;
                pr5Var2.p(1.0f, -((t7Var4 != null ? 42 : -8) + 20));
                pr5Var2.u0 = new ph(pr5Var2, b2);
                jz0 jz0Var3 = jz0Var;
                jz0Var3.b.setClipToPadding(false);
                jz0Var3.b.setClipChildren(false);
                jz0Var3.b.addView(pr5Var2, zdf.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                pr5Var2.x();
            }
        });
        return sudVar;
    }

    public static sud I(Context context, long j, ck ckVar, f6c f6cVar) {
        return H(context, j, -1L, 0, false, ckVar, null, new bk(f6cVar), f6cVar);
    }

    public static void J(Context context, long j, ck ckVar) {
        H(context, j, -1L, 0, false, ckVar, null, new bk(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, f6c f6cVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        if (str == null) {
            str = on6.M0(R.string.AppName, null);
        }
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = str;
        eeVar.X = str2;
        if (str3 == null) {
            alertDialog$Builder.j(on6.M0(2131747437, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        alertDialog$Builder.j(str3, new pe(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static ee M(Context context, f6c f6cVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = str;
        eeVar.X = charSequence;
        alertDialog$Builder.j(str2, new pe(runnable, (byte) 4));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        return eeVar;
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
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31));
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

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, f6c f6cVar, qr7 qr7Var) {
        f6c a1 = j6c.a1(f6cVar);
        Activity X = cm.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        ee[] eeVarArr = new ee[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a1, context);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = str;
        eeVar.X = str2;
        dk dkVar = new dk(context);
        dkVar.setTextSize(1, 16.0f);
        int i2 = j6c.d5;
        m7c.X(dkVar, i2, a1);
        m7c.D(dkVar, j6c.Gi, a1);
        dkVar.setHint(str3);
        dkVar.setFocusable(true);
        dkVar.setInputType(147457);
        dkVar.setImeOptions(6);
        dkVar.setMaxLines(10);
        dkVar.setPadding(cm.M(16.0f), cm.M(11.0f), cm.M(16.0f), cm.M(11.0f));
        dkVar.setCursorWidth(1.5f);
        dkVar.B(j6c.k6, a1);
        if (str4 != null) {
            dkVar.setText(str4);
        }
        dkVar.setOnEditorActionListener(new wf(dkVar, i, qr7Var, eeVarArr, currentFocus, (byte) 0));
        dkVar.addTextChangedListener(new bj(i, dkVar));
        ShapeDrawable Y = j6c.Y(cm.M(22.0f), j6c.p1(0.06f, j6c.u0(i2, a1)));
        i7c K = m7c.K(0.06f, i2);
        dkVar.setBackground(Y);
        m7c.j(dkVar, Y, K, null, a1);
        LinearLayout k = le9.k(context, 1);
        k.addView(dkVar, zdf.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(k);
        eeVar.a = Math.min(cm.M(320.0f), (cm.q.x * 85) / 100);
        byte b = 0;
        alertDialog$Builder.j(str5, new xf(dkVar, i, qr7Var, b));
        alertDialog$Builder.g(on6.M0(2131752564, null), new pd3((byte) 20));
        eeVarArr[0] = eeVar;
        if (eVar != null) {
            cm.X2(X, eVar.getClassGuid());
        }
        ee eeVar2 = eeVarArr[0];
        eeVar2.n0 = false;
        eeVar2.setOnDismissListener(new yf(dkVar, eVar, X, b));
        eeVarArr[0].setOnShowListener(new zf(dkVar, b));
        eeVarArr[0].show();
        dkVar.setSelection(dkVar.getText().length());
    }

    public static void P(Context context, e eVar, f6c f6cVar, qr7 qr7Var) {
        O(context, eVar, on6.M0(2131744323, null), on6.M0(2131744330, null), on6.M0(2131744304, null), null, 12, on6.M0(2131751712, null), f6cVar, qr7Var);
    }

    public static sud Q(Context context, long j, final ck ckVar, f6c f6cVar, int i) {
        int i2;
        int i3;
        int v0 = j6c.v0(null, j6c.d5, false);
        int v02 = j6c.v0(null, j6c.b5, false);
        j6c.v0(null, j6c.sj, false);
        j6c.v0(null, j6c.wj, false);
        j6c.v0(null, j6c.y8, false);
        j6c.v0(null, j6c.A8, false);
        int i4 = j6c.c6;
        j6c.v0(null, i4, false);
        int v03 = j6c.v0(null, j6c.Bi, false);
        int v04 = j6c.v0(null, j6c.xi, false);
        j6c.v0(null, j6c.zi, false);
        if (context == null) {
            return null;
        }
        final sud sudVar = new sud(context, f6cVar);
        Object obj = sudVar.b;
        ((jz0) obj).x0 = false;
        final s48 s48Var = new s48(context, f6cVar);
        s48Var.setTextColor(v0);
        s48Var.setTextOffset(cm.M(10.0f));
        s48Var.setItemCount(5);
        final wj wjVar = new wj(context, f6cVar);
        wjVar.setWrapSelectorWheel(true);
        wjVar.setAllItemsCount(24);
        wjVar.setItemCount(5);
        wjVar.setTextColor(v0);
        wjVar.setTextOffset(-cm.M(10.0f));
        final xj xjVar = new xj(context, f6cVar);
        xjVar.setWrapSelectorWheel(true);
        xjVar.setAllItemsCount(60);
        xjVar.setItemCount(5);
        xjVar.setTextColor(v0);
        xjVar.setTextOffset(-cm.M(34.0f));
        vi viVar = new vi(context, s48Var, wjVar, xjVar, (byte) 7);
        viVar.setOrientation(1);
        LinearLayout k = le9.k(context, 1);
        viVar.addView(k, zdf.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        textView.setText(on6.M0(i == 1 ? 2131743894 : 2131746701, null));
        textView.setTextColor(v0);
        xv2.t(textView, 1, 20.0f);
        k.addView(textView, zdf.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new s8((byte) 2));
        TextView textView2 = new TextView(context);
        m7c.X(textView2, j6c.t6, f6cVar);
        xv2.q(14.0f, 1, 2131746700, textView2, null);
        k.addView(textView2, zdf.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new s8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        viVar.addView(linearLayout, zdf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        kw2 kw2Var = ep7.s1(ztc.w0).q4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = kw2Var.g(timeUnit) << 1;
        final long g2 = ep7.s1(ztc.w0).q4.j.g(timeUnit) - 86400;
        final ac acVar = new ac(context, (byte) 8);
        linearLayout.addView(s48Var, zdf.l(0.5f, 0, v18.s4));
        s48Var.setMinValue(0);
        s48Var.setMaxValue(365);
        s48Var.setWrapSelectorWheel(false);
        s48Var.setFormatter(new ue(i5, (byte) 1));
        final int i6 = i == 1 ? 5 : 3;
        q48 q48Var = new q48() { // from class: pg
            @Override // q48
            public final void h(s48 s48Var2, int i7) {
                ek.g(ac.this, null, g, g2, i6, s48Var, wjVar, xjVar);
            }
        };
        s48Var.setOnValueChangedListener(q48Var);
        wjVar.setMinValue(0);
        wjVar.setMaxValue(23);
        linearLayout.addView(wjVar, zdf.l(0.2f, 0, v18.s4));
        wjVar.setFormatter(new pd3((byte) 24));
        wjVar.setOnValueChangedListener(q48Var);
        xjVar.setMinValue(0);
        xjVar.setMaxValue(59);
        xjVar.setValue(0);
        xjVar.setFormatter(new pd3((byte) 25));
        linearLayout.addView(xjVar, zdf.l(0.3f, 0, v18.s4));
        xjVar.setOnValueChangedListener(q48Var);
        if (j <= 0 || j == 2147483646) {
            i2 = v02;
            i3 = i4;
        } else {
            long j2 = 1000 * j;
            i2 = v02;
            i3 = i4;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j2);
            if (timeInMillis >= 0) {
                xjVar.setValue(calendar.get(12));
                wjVar.setValue(calendar.get(11));
                s48Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr = {true};
        g(acVar, null, g, g2, i6, s48Var, wjVar, xjVar);
        acVar.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(cm.o());
        acVar.setBackground(b6c.e(v04, 8.0f));
        viVar.addView(acVar, zdf.t(-1, 48, 83, 16, 15, 16, 4));
        final int i7 = i6;
        acVar.setOnClickListener(new View.OnClickListener() { // from class: qg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr[0] = false;
                long j3 = g;
                long j4 = g2;
                byte b = i7;
                s48 s48Var2 = s48Var;
                wj wjVar2 = wjVar;
                xj xjVar2 = xjVar;
                boolean g3 = ek.g(null, null, j3, j4, b, s48Var2, wjVar2, xjVar2);
                long epochMilli = LocalDate.now().plusDays(s48Var2.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, wjVar2.getValue());
                calendar2.set(12, xjVar2.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                ckVar.B((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((jz0) sudVar.b).z0.run();
            }
        });
        nkf.b(acVar, 0.02f, 1.2f);
        ac acVar2 = new ac(context, (byte) 9);
        acVar2.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
        acVar2.setGravity(17);
        acVar2.setText(on6.M0(i == 1 ? 2131748146 : 2131746698, null));
        acVar2.setTextColor(v04);
        acVar2.setTextSize(1, 14.0f);
        int M = cm.M(8.0f);
        int i8 = j6c.X5;
        int v05 = j6c.v0(null, i8, false);
        int v06 = j6c.v0(null, i3, false);
        w2a g0 = j6c.g0(M, M, M, M, v05, v06, v06);
        i7c M2 = m7c.M(i8);
        i7c M3 = m7c.M(i3);
        acVar2.setBackground(g0);
        m7c.j(acVar2, g0, M2, M3, null);
        viVar.addView(acVar2, zdf.t(-1, 48, 83, 16, 0, 16, 16));
        acVar2.setOnClickListener(new b0(zArr, ckVar, sudVar, (byte) 3));
        nkf.b(acVar2, 0.02f, 1.2f);
        jz0 jz0Var = (jz0) obj;
        jz0Var.Q = viVar;
        jz0Var.show();
        jz0Var.setOnDismissListener(new h5(zArr));
        jz0Var.n0(i2);
        jz0Var.E(i2);
        return sudVar;
    }

    public static ee R(e eVar, f6c f6cVar) {
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        mi6 mi6Var = new mi6(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(on6.M0(2131753970, null).replace("\n", "<br>")));
        byte b = 0;
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new qj(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        mi6Var.setText(spannableString);
        mi6Var.setTextSize(1, 16.0f);
        m7c.G(mi6Var, j6c.e5, f6cVar);
        m7c.C(mi6Var, j6c.f5, f6cVar);
        mi6Var.setPadding(cm.M(23.0f), 0, cm.M(23.0f), 0);
        mi6Var.setMovementMethod(new yl(b));
        m7c.X(mi6Var, j6c.d5, f6cVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, eVar.getParentActivity());
        alertDialog$Builder.n(mi6Var);
        String M0 = on6.M0(2131753971, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        alertDialog$Builder.j(on6.M0(2131753969, null), new i6(eVar, (byte) 2));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        return eeVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, f6c f6cVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        alertDialog$Builder.a.V = on6.M0(2131748269, null);
        s48 s48Var = new s48(context, null);
        s48Var.setMinValue(0);
        s48Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            s48Var.setValue(i);
        } else if (i == 30) {
            s48Var.setValue(16);
        } else if (i == 60) {
            s48Var.setValue(17);
        } else if (i == 3600) {
            s48Var.setValue(18);
        } else if (i == 86400) {
            s48Var.setValue(19);
        } else if (i == 604800) {
            s48Var.setValue(20);
        } else if (i == 0) {
            s48Var.setValue(0);
        }
        byte b = 9;
        s48Var.setFormatter(new wg(b));
        alertDialog$Builder.n(s48Var);
        alertDialog$Builder.g(on6.M0(2131751313, null), new n(encryptedChat, s48Var, b));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, i6c i6cVar, h6c h6cVar) {
        int i2;
        byte b;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        dk dkVar = new dk(parentActivity);
        String str2 = null;
        dkVar.setBackground(null);
        m7c.F(dkVar, j6c.o5, j6c.p5, j6c.k7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.V = on6.M0(2131747933, null);
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        byte b2 = 8;
        alertDialog$Builder.j(on6.M0(2131751712, null), new ffa(b2));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(cm.V2(on6.M0(2131751073, null)));
        } else {
            textView.setText(on6.M0(2131751074, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(cm.M(23.0f), cm.M(12.0f), cm.M(23.0f), cm.M(6.0f));
        int i3 = j6c.d5;
        m7c.X(textView, i3, null);
        linearLayout.addView(textView, zdf.o(-1, -2));
        dkVar.setTextSize(1, 16.0f);
        m7c.X(dkVar, i3, null);
        dkVar.setMaxLines(1);
        dkVar.setLines(1);
        dkVar.setInputType(16385);
        dkVar.setGravity(51);
        dkVar.setSingleLine(true);
        dkVar.setImeOptions(6);
        dkVar.B(j6c.A6, null);
        dkVar.setCursorSize(cm.M(20.0f));
        dkVar.setCursorWidth(1.5f);
        dkVar.setPadding(0, cm.M(4.0f), 0, 0);
        linearLayout.addView(dkVar, zdf.t(-1, 36, 51, 24, 6, 24, 0));
        dkVar.setOnEditorActionListener(new hi((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        y40.s(9306112, hashMap, "Berry", 14598550, "Brandy");
        y40.s(8391495, hashMap, "Cherry", 16744272, "Coral");
        y40.s(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        y40.s(14725375, hashMap, "Mauve", 16761035, "Pink");
        y40.s(16711680, hashMap, "Red", 16711807, "Rose");
        y40.s(8406555, hashMap, "Russet", 16720896, "Scarlet");
        y40.s(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        y40.s(16760576, hashMap, "Amber", 15438707, "Apricot");
        y40.s(16508850, hashMap, "Banana", 10601738, "Citrus");
        y40.s(11560192, hashMap, "Ginger", 16766720, "Gold");
        y40.s(16640272, hashMap, "Lemon", 16753920, "Orange");
        y40.s(16770484, hashMap, "Peach", 16739155, "Persimmon");
        y40.s(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        y40.s(16763004, hashMap, "Topaz", 16776960, "Yellow");
        y40.s(3688720, hashMap, "Clover", 8628829, "Cucumber");
        y40.s(5294200, hashMap, "Emerald", 11907932, "Olive");
        y40.s(65280, hashMap, "Green", 43115, "Jade");
        y40.s(2730887, hashMap, "Jungle", 12582656, "Lime");
        y40.s(776785, hashMap, "Malachite", 10026904, "Mint");
        y40.s(11394989, hashMap, "Moss", 3234721, "Azure");
        y40.s(v18.d4, hashMap, "Blue", 18347, "Cobalt");
        y40.s(5204422, hashMap, "Indigo", 96647, "Lagoon");
        y40.s(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        y40.s(128, hashMap, "Navy", 3101086, "Sapphire");
        y40.s(7788522, hashMap, "Sky", 32896, "Teal");
        y40.s(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        y40.s(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        y40.s(13148872, hashMap, "Lilac", 11894492, "Lavender");
        y40.s(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        y40.s(6684825, hashMap, "Purple", 14204888, "Thistle");
        y40.s(14315734, hashMap, "Orchid", 2361920, "Violet");
        y40.s(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        y40.s(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        y40.s(7365973, hashMap, "Coffee", 7956873, "Rum");
        y40.s(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        y40.s(12759680, hashMap, "Sand", 8924439, "Sienna");
        y40.s(7864585, hashMap, "Maple", 15787660, "Khaki");
        y40.s(12088115, hashMap, "Copper", 12144200, "Chestnut");
        y40.s(15653316, hashMap, "Almond", 16776656, "Cream");
        y40.s(12186367, hashMap, "Diamond", 11109127, "Honey");
        y40.s(16777200, hashMap, "Ivory", 15392968, "Pearl");
        y40.s(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        y40.s(16777215, hashMap, "White", 8421504, "Gray");
        y40.s(0, hashMap, "Black", 15266260, "Chrome");
        y40.s(3556687, hashMap, "Charcoal", 789277, "Ebony");
        y40.s(12632256, hashMap, "Silver", 16119285, "Smoke");
        y40.s(2499381, hashMap, "Steel", 5220413, "Apple");
        y40.s(8434628, hashMap, "Glacier", 16693933, "Melon");
        y40.s(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        h6c i4 = h6cVar == null ? j6c.A0().i(false) : h6cVar;
        if (i4 == null || (i2 = i4.c) == 0) {
            i2 = cm.q(j6c.p0())[0];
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
            str = ny6.o((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        dkVar.setText(str);
        dkVar.setSelection(dkVar.length());
        zf zfVar = new zf(dkVar, b);
        ee eeVar = alertDialog$Builder.a;
        eeVar.setOnShowListener(zfVar);
        eVar.showDialog(eeVar);
        dkVar.requestFocus();
        eeVar.d(-1).setOnClickListener(new ii(eVar, dkVar, h6cVar, i6cVar, eeVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, yvc yvcVar) {
        if (activity == null) {
            return;
        }
        final byte b = 0;
        int v0 = j6c.v0(null, j6c.d5, false);
        int v02 = j6c.v0(null, j6c.b5, false);
        j6c.v0(null, j6c.sj, false);
        j6c.v0(null, j6c.wj, false);
        j6c.v0(null, j6c.y8, false);
        j6c.v0(null, j6c.A8, false);
        j6c.v0(null, j6c.c6, false);
        j6c.v0(null, j6c.Bi, false);
        j6c.v0(null, j6c.xi, false);
        j6c.v0(null, j6c.zi, false);
        final byte b2 = 1;
        jz0 i4 = wz8.i(activity, false, 1, null);
        i4.x0 = false;
        ui uiVar = new ui(activity, null);
        vi viVar = new vi(activity, uiVar);
        viVar.setOrientation(0);
        viVar.setWeightSum(1.0f);
        uiVar.setAllItemsCount(24);
        uiVar.setItemCount(5);
        uiVar.setTextColor(v0);
        uiVar.setGravity(5);
        uiVar.setTextOffset(-cm.M(12.0f));
        wi wiVar = new wi(activity, null);
        wiVar.setWrapSelectorWheel(true);
        wiVar.setAllItemsCount(60);
        wiVar.setItemCount(5);
        wiVar.setTextColor(v0);
        wiVar.setGravity(3);
        wiVar.setTextOffset(cm.M(12.0f));
        final eh ehVar = new eh(i2, i3, uiVar, wiVar, i, viVar);
        viVar.addView(uiVar, zdf.l(0.5f, 0, v18.s4));
        uiVar.setFormatter(new wg((byte) 10));
        uiVar.setOnValueChangedListener(new q48() { // from class: fh
            @Override // q48
            public final void h(s48 s48Var, int i5) {
                byte b3 = b;
                eh ehVar2 = ehVar;
                switch (b3) {
                    case 0:
                        ehVar2.a(Boolean.TRUE);
                        break;
                    default:
                        ehVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        viVar.addView(wiVar, zdf.l(0.5f, 0, v18.s4));
        wiVar.setFormatter(new wg((byte) 11));
        wiVar.setOnValueChangedListener(new q48() { // from class: fh
            @Override // q48
            public final void h(s48 s48Var, int i5) {
                byte b3 = b2;
                eh ehVar2 = ehVar;
                switch (b3) {
                    case 0:
                        ehVar2.a(Boolean.TRUE);
                        break;
                    default:
                        ehVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        ehVar.a(Boolean.FALSE);
        xi xiVar = new xi(activity, uiVar, wiVar);
        xiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(v0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        frameLayout.addView(textView, zdf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 8));
        xiVar.addView(frameLayout, zdf.t(-1, -2, 51, 22, 0, 0, 4));
        xiVar.addView(viVar, zdf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        f71 f71Var = new f71(null, activity, true);
        f71Var.setRoundRadius(24);
        f71Var.i(on6.M0(2131745270, null), false, true);
        f71Var.setOnClickListener(new g5(r1, b2));
        xiVar.addView(f71Var, zdf.t(-1, 48, 0, 16, 12, 16, 12));
        i4.Q = xiVar;
        i4.show();
        i4.setOnDismissListener(new yf(yvcVar, uiVar, wiVar, b2));
        i4.n0(v02);
        i4.E(v02);
        jz0[] jz0VarArr = {i4};
    }

    public static ee V(Activity activity, final long j, final long j2, String str, final Runnable runnable, f6c f6cVar) {
        String[] strArr;
        final String str2 = str;
        SharedPreferences sharedPreferences = ep7.s1(ztc.w0).c4;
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
            strArr = new String[]{on6.M0(2131743135, null), on6.M0(2131744964, null), on6.M0(2131748405, null), on6.M0(2131743134, null)};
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
            strArr = new String[]{on6.M0(2131743134, null), on6.M0(2131743135, null), on6.M0(2131744964, null), on6.M0(2131748405, null), on6.M0(2131747427, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout m = nk4.m(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            ji9 ji9Var = new ji9(activity, f6cVar);
            ji9Var.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
            ji9Var.setTag(Integer.valueOf(i3));
            a(ji9Var, j6c.a7, j6c.y5, f6cVar);
            ji9Var.b(strArr2[i3], iArr[0] == i3 ? z : false);
            m.addView(ji9Var);
            ji9Var.setOnClickListener(new View.OnClickListener() { // from class: kg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = ep7.s1(ztc.w0).c4.edit();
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
                        t38.n(ztc.w0).f(j3, j2);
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
                            t38.n(ztc.w0).g(2);
                        } else if (str3.equals("vibrate_group")) {
                            t38.n(ztc.w0).g(0);
                        } else {
                            boolean equals = str3.equals("vibrate_react");
                            int i6 = ztc.w0;
                            if (equals) {
                                t38.n(i6).g(4);
                            } else {
                                t38.n(i6).g(1);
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
        String M0 = on6.M0(2131743136, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(on6.M0(2131752564, null), null);
        return eeVar;
    }

    public static ee W(Context context, f6c f6cVar, String[] strArr, int i, String str, String str2, lx2 lx2Var) {
        f6c f6cVar2;
        boolean z;
        byte b = 1;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    f6cVar2 = f6cVar;
                    z = true;
                    break;
                }
            }
        }
        f6cVar2 = f6cVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar2, context);
        int i2 = j6c.F5;
        alertDialog$Builder.l(i, 72, j6c.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder V2 = cm.V2(str);
        ee eeVar = alertDialog$Builder.a;
        eeVar.X = V2;
        alertDialog$Builder.j(on6.M0(z ? 2131746906 : 2131752884, null), new vg(z, (Object) context, (Object) atomicBoolean, (Object) lx2Var, (byte) 0));
        alertDialog$Builder.g(on6.M0(2131752879, null), new n(atomicBoolean, lx2Var, (byte) 6));
        eeVar.setOnDismissListener(new cg(atomicBoolean, lx2Var, b));
        return eeVar;
    }

    public static void X(int i, long j, int i2, yvc yvcVar) {
        Y(i, j, i2, yvcVar, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean Y(final int i, final long j, int i2, yvc yvcVar, long j2) {
        f6c y93Var;
        f6c f6cVar;
        TLRPC.Chat chat;
        char c;
        Activity activity;
        long M1 = ep7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = gl3.j(ep7.s1(i).P2(j));
        }
        long j3 = i2 * M1;
        afb.v(i, false).P.put(Long.valueOf(j), Integer.valueOf(i2));
        if (j3 <= 0 || j2 == j3) {
            yvcVar.a(Long.valueOf(j3));
            return false;
        }
        final long j4 = M1;
        final xe xeVar = new xe(i, j3, j, yvcVar, j4, (byte) 1);
        if (j4 <= ep7.s1(i).d4.getLong(wz8.n(j, "ask_paid_message_", "_price"), 0L)) {
            xeVar.run();
            return true;
        }
        Activity v0 = cm.v0();
        e S = LaunchActivity.S();
        if (!PhotoViewer.q0().V0()) {
            if (S == null) {
                f6cVar = null;
                String r = gl3.r(i, j);
                if (dg2.o0(i, j)) {
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = (int) j4;
                Object[] objArr = new Object[1];
                objArr[c] = r;
                spannableStringBuilder.append((CharSequence) cm.V2(on6.K("MessageLockedStarsConfirmMessage1", i3, ',', objArr)));
                spannableStringBuilder.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, on6.M0(2131748236, null), spannableStringBuilder, on6.M0(2131748249, null), on6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new yvc() { // from class: hf
                    @Override // yvc
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = ep7.s1(i4).d4.edit();
                            long j5 = j;
                            edit.putLong(wz8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            afb.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        cm.f3(xeVar);
                    }
                }, f6cVar, true);
                return true;
            }
            if (!S.hasShownSheet()) {
                y93Var = S.getResourceProvider();
                f6cVar = y93Var;
                String r2 = gl3.r(i, j);
                if (dg2.o0(i, j)) {
                    r2 = lw4.h(i, j);
                } else if (S instanceof zw1) {
                    zw1 zw1Var = (zw1) S;
                    if (zw1Var.y4 && zw1Var.a() == j && (chat = zw1Var.x4) != null) {
                        c = 0;
                        activity = v0;
                        r2 = gl3.r(i, -chat.id);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        int i32 = (int) j4;
                        Object[] objArr2 = new Object[1];
                        objArr2[c] = r2;
                        spannableStringBuilder2.append((CharSequence) cm.V2(on6.K("MessageLockedStarsConfirmMessage1", i32, ',', objArr2)));
                        spannableStringBuilder2.append((CharSequence) " ");
                        if (i2 != 1) {
                            spannableStringBuilder2.append((CharSequence) cm.V2(on6.H(',', "MessageLockedStarsConfirmMessage2One", i32)));
                        } else {
                            spannableStringBuilder2.append((CharSequence) cm.V2(on6.H(',', "MessageLockedStarsConfirmMessage2Many1", (int) j3)));
                            spannableStringBuilder2.append((CharSequence) " ");
                            spannableStringBuilder2.append((CharSequence) cm.V2(on6.H(',', "MessageLockedStarsConfirmMessage2Many2", i2)));
                        }
                        f0(activity, on6.M0(2131748236, null), spannableStringBuilder2, on6.M0(2131748249, null), on6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new yvc() { // from class: hf
                            @Override // yvc
                            public final void a(Object obj) {
                                if (((Boolean) obj).booleanValue()) {
                                    int i4 = i;
                                    SharedPreferences.Editor edit = ep7.s1(i4).d4.edit();
                                    long j5 = j;
                                    edit.putLong(wz8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                                    afb.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                                }
                                cm.f3(xeVar);
                            }
                        }, f6cVar, true);
                        return true;
                    }
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
                int i322 = (int) j4;
                Object[] objArr22 = new Object[1];
                objArr22[c] = r2;
                spannableStringBuilder22.append((CharSequence) cm.V2(on6.K("MessageLockedStarsConfirmMessage1", i322, ',', objArr22)));
                spannableStringBuilder22.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, on6.M0(2131748236, null), spannableStringBuilder22, on6.M0(2131748249, null), on6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new yvc() { // from class: hf
                    @Override // yvc
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = ep7.s1(i4).d4.edit();
                            long j5 = j;
                            edit.putLong(wz8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            afb.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        cm.f3(xeVar);
                    }
                }, f6cVar, true);
                return true;
            }
        }
        y93Var = new y93();
        f6cVar = y93Var;
        String r22 = gl3.r(i, j);
        if (dg2.o0(i, j)) {
        }
        c = 0;
        activity = v0;
        SpannableStringBuilder spannableStringBuilder222 = new SpannableStringBuilder();
        int i3222 = (int) j4;
        Object[] objArr222 = new Object[1];
        objArr222[c] = r22;
        spannableStringBuilder222.append((CharSequence) cm.V2(on6.K("MessageLockedStarsConfirmMessage1", i3222, ',', objArr222)));
        spannableStringBuilder222.append((CharSequence) " ");
        if (i2 != 1) {
        }
        f0(activity, on6.M0(2131748236, null), spannableStringBuilder222, on6.M0(2131748249, null), on6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new yvc() { // from class: hf
            @Override // yvc
            public final void a(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    int i4 = i;
                    SharedPreferences.Editor edit = ep7.s1(i4).d4.edit();
                    long j5 = j;
                    edit.putLong(wz8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                    afb.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                }
                cm.f3(xeVar);
            }
        }, f6cVar, true);
        return true;
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, yvc yvcVar) {
        f6c y93Var;
        f6c f6cVar;
        if (arrayList.isEmpty()) {
            yvcVar.a(new HashMap());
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
            long M1 = ep7.s1(i).M1(longValue);
            if (M1 <= j && longValue > j) {
                M1 = gl3.j(ep7.s1(i).P2(longValue));
            }
            hashMap.put(l, Long.valueOf(M1));
            j2 += M1;
            long j3 = j;
            afb.v(i, false).P.put(l, Integer.valueOf(i2));
            if (M1 > j3) {
                i5++;
            }
            if (M1 > j3 && z && ep7.s1(i).d4.getLong(wz8.n(longValue, "ask_paid_message_", "_price"), j3) < M1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i6 = i3;
        long max = j2 * Math.max(1, i2);
        if (z || max <= 0) {
            yvcVar.a(hashMap);
            return false;
        }
        Activity v0 = cm.v0();
        e S = LaunchActivity.S();
        if (!PhotoViewer.q0().V0()) {
            if (S == null) {
                f6cVar = null;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) cm.V2(on6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) cm.V2(on6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', on6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, on6.M0(2131748236, null), spannableStringBuilder, on6.M0(2131748249, null), on6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new gf(i, max, f6cVar, yvcVar, v0, arrayList, hashMap), f6cVar, true);
                return true;
            }
            if (!S.hasShownSheet()) {
                y93Var = S.getResourceProvider();
                f6cVar = y93Var;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) cm.V2(on6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) cm.V2(on6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', on6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, on6.M0(2131748236, null), spannableStringBuilder2, on6.M0(2131748249, null), on6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new gf(i, max, f6cVar, yvcVar, v0, arrayList, hashMap), f6cVar, true);
                return true;
            }
        }
        y93Var = new y93();
        f6cVar = y93Var;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
        spannableStringBuilder22.append((CharSequence) cm.V2(on6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
        spannableStringBuilder22.append((CharSequence) " ");
        spannableStringBuilder22.append((CharSequence) cm.V2(on6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', on6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
        f0(v0, on6.M0(2131748236, null), spannableStringBuilder22, on6.M0(2131748249, null), on6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new gf(i, max, f6cVar, yvcVar, v0, arrayList, hashMap), f6cVar, true);
        return true;
    }

    public static void a(ji9 ji9Var, int i, int i2, f6c f6cVar) {
        for (int i3 = 0; i3 < ji9Var.getChildCount(); i3++) {
            View childAt = ji9Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                m7c.O((RadioButton) childAt, i, i2, f6cVar);
                return;
            }
        }
        ji9Var.a(j6c.u0(i, f6cVar), j6c.u0(i2, f6cVar));
    }

    public static boolean a0(int i, long j) {
        long M1 = ep7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = gl3.j(ep7.s1(i).P2(j));
        }
        return M1 > 0 && M1 > ep7.s1(i).d4.getLong(wz8.n(j, "ask_paid_message_", "_price"), 0L);
    }

    public static void b(s48 s48Var, s48 s48Var2, s48 s48Var3) {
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
        s48Var3.setMaxValue(i5);
        s48Var3.setMinValue(i2);
        int value = s48Var3.getValue();
        s48Var2.setMaxValue(value == i5 ? i6 : 11);
        s48Var2.setMinValue(value == i2 ? i3 : 0);
        int value2 = s48Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i5 && value2 == i6) {
            actualMaximum = Math.min(i7, actualMaximum);
        }
        s48Var.setMaxValue(actualMaximum);
        if (value == i2 && value2 == i3) {
            i = i4;
        }
        s48Var.setMinValue(i);
    }

    public static void b0(dk dkVar, ee eeVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            cm.w1(dkVar);
            String obj = dkVar.getText().toString();
            int i = j6c.a;
            i6c i6cVar = new i6c();
            i6cVar.b = new File(a.h(), "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            i6cVar.a = obj;
            j6c.e0 = j6c.Z0(j6c.I.m0);
            i6cVar.I = ztc.w0;
            j6c.v1(i6cVar, true, true, false);
            v18.e().k(v18.t4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), i6cVar);
            eeVar.dismiss();
            SharedPreferences e1 = ep7.e1();
            if (e1.getBoolean("themehint", false)) {
                return;
            }
            e1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), on6.M0(2131751669, null), 1).show();
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    public static long c(f71 f71Var, s48 s48Var, s48 s48Var2, s48 s48Var3, s48 s48Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((s48Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (s48Var2.getValue() - 120) % 12);
        s48Var.setMinValue(1);
        s48Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = s48Var.getValue();
        int value3 = s48Var3.getValue();
        int value4 = s48Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (f71Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            f71Var.setText(on6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ee c0(final int i, TLRPC.TL_error tL_error, e eVar, TLObject tLObject, Object... objArr) {
        String str;
        char c;
        String str2;
        final long j;
        long m;
        if (tL_error != null && tL_error.code != 406 && (str = tL_error.text) != null) {
            if ("BALANCE_TOO_LOW".equalsIgnoreCase(str)) {
                final long l = afb.l(tLObject);
                if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
                    m = gl3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) {
                    m = gl3.m(((TLRPC.TL_messages_sendMultiMedia) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendInlineBotResult) {
                    m = gl3.m(((TLRPC.TL_messages_sendInlineBotResult) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_forwardMessages) {
                    m = gl3.m(((TLRPC.TL_messages_forwardMessages) tLObject).to_peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                    m = gl3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer);
                } else {
                    j = 0;
                    if (l > 0) {
                        afb.v(i, false).n(new Runnable() { // from class: nh
                            @Override // java.lang.Runnable
                            public final void run() {
                                f6c y93Var;
                                Activity v0 = cm.v0();
                                e S = LaunchActivity.S();
                                if (!PhotoViewer.q0().V0()) {
                                    if (S == null) {
                                        y93Var = null;
                                    } else if (!S.hasShownSheet()) {
                                        y93Var = S.getResourceProvider();
                                    }
                                    f6c f6cVar = y93Var;
                                    int i2 = i;
                                    long j2 = j;
                                    new ugb(v0, f6cVar, l, 13, gl3.r(i2, j2), new vc((byte) 10), j2).show();
                                }
                                y93Var = new y93();
                                f6c f6cVar2 = y93Var;
                                int i22 = i;
                                long j22 = j;
                                new ugb(v0, f6cVar2, l, 13, gl3.r(i22, j22), new vc((byte) 10), j22).show();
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
                    r0(eVar, on6.M0(2131749051, null), on6.M0(2131749052, null), null);
                    return null;
                }
                boolean z = tLObject instanceof TLRPC.TL_messages_sendMessage;
                if (z && tL_error.text.contains("PRIVACY_PREMIUM_REQUIRED")) {
                    long m2 = gl3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                    if (m2 >= 0) {
                        str2 = muc.k(ep7.s1(i).X1(Long.valueOf(m2)), true);
                    } else {
                        TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-m2));
                        str2 = M0 != null ? M0.title : "";
                    }
                    r0(eVar == null ? LaunchActivity.Q() : eVar, on6.M0(2131748221, null), on6.a0(null, null, 2131748222, str2), null);
                    ep7.s1(i).k2(0, m2);
                    return null;
                }
                boolean z2 = tLObject instanceof TLRPC.TL_messages_initHistoryImport;
                if (z2 || (tLObject instanceof TLRPC.TL_messages_checkHistoryImportPeer) || (tLObject instanceof TLRPC.TL_messages_checkHistoryImport) || (tLObject instanceof TLRPC.TL_messages_startHistoryImport)) {
                    TLRPC.InputPeer inputPeer = z2 ? ((TLRPC.TL_messages_initHistoryImport) tLObject).peer : tLObject instanceof TLRPC.TL_messages_startHistoryImport ? ((TLRPC.TL_messages_startHistoryImport) tLObject).peer : null;
                    e Q = eVar == null ? LaunchActivity.Q() : eVar;
                    if (tL_error.text.contains("USER_IS_BLOCKED")) {
                        r0(Q, on6.M0(2131748938, null), on6.M0(2131748937, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("USER_NOT_MUTUAL_CONTACT")) {
                        r0(Q, on6.M0(2131748938, null), on6.M0(2131748929, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_PEER_TYPE_INVALID")) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            r0(Q, on6.M0(2131748938, null), on6.M0(2131748943, null), null);
                            return null;
                        }
                        r0(Q, on6.M0(2131748938, null), on6.M0(2131748944, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("CHAT_ADMIN_REQUIRED")) {
                        r0(Q, on6.M0(2131748938, null), on6.M0(2131748940, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("IMPORT_FORMAT")) {
                        r0(Q, on6.M0(2131748938, null), on6.M0(2131748942, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("PEER_ID_INVALID")) {
                        r0(Q, on6.M0(2131748938, null), on6.M0(2131748939, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_LANG_NOT_FOUND")) {
                        r0(Q, on6.M0(2131748938, null), on6.M0(2131748941, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_UPLOAD_FAILED")) {
                        r0(Q, on6.M0(2131748938, null), on6.M0(2131748936, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        j0(tL_error.text, Q);
                        return null;
                    }
                    r0(Q, on6.M0(2131748938, null), on6.M0(2131751064, null) + "\n" + tL_error.text, null);
                } else {
                    if ((tLObject instanceof TL_account.saveSecureValue) || (tLObject instanceof TL_account.getAuthorizationForm)) {
                        e Q2 = eVar == null ? LaunchActivity.Q() : eVar;
                        if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                            r0(Q2, null, on6.M0(2131748864, null), null);
                            return null;
                        }
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            r0(Q2, null, on6.M0(2131750641, null), null);
                            return null;
                        }
                        if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                            u0(Q2.getParentActivity(), on6.M0(2131743342, null), true);
                            return null;
                        }
                        r0(Q2, null, on6.M0(2131751064, null) + "\n" + tL_error.text, null);
                        return null;
                    }
                    boolean z3 = tLObject instanceof TLRPC.TL_channels_joinChannel;
                    int i2 = v18.O0;
                    if (z3 || (tLObject instanceof TLRPC.TL_channels_editAdmin) || (tLObject instanceof TLRPC.TL_channels_inviteToChannel) || (tLObject instanceof TLRPC.TL_messages_addChatUser) || (tLObject instanceof TLRPC.TL_messages_startBot) || (tLObject instanceof TLRPC.TL_channels_editBanned) || (tLObject instanceof TLRPC.TL_messages_editChatDefaultBannedRights) || (tLObject instanceof TLRPC.TL_messages_editChatAdmin) || (tLObject instanceof TLRPC.TL_messages_migrateChat) || (tLObject instanceof TL_phone.inviteToGroupCall)) {
                        String str3 = tL_error.text;
                        if (eVar != null) {
                            if (!str3.equals("CHANNELS_TOO_MUCH")) {
                                e0(tL_error, eVar, objArr.length > 0 ? ((Boolean) objArr[0]).booleanValue() : false, objArr.length > 1 ? ((Boolean) objArr[1]).booleanValue() : false, tLObject);
                                return null;
                            }
                            if (eVar.getParentActivity() != null) {
                                eVar.showDialog(new ig6(5, i, null, eVar.getParentActivity(), eVar));
                                return null;
                            }
                            if (z3 || (tLObject instanceof TLRPC.TL_channels_inviteToChannel)) {
                                eVar.presentFragment(new ufc(0));
                                return null;
                            }
                            eVar.presentFragment(new ufc(1));
                            return null;
                        }
                        if (str3.equals("PEER_FLOOD")) {
                            v18.f(i).k(i2, 1);
                            return null;
                        }
                    } else {
                        if (tLObject instanceof TLRPC.TL_messages_createChat) {
                            e Q3 = eVar == null ? LaunchActivity.Q() : eVar;
                            if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (Q3.getParentActivity() != null) {
                                    Q3.showDialog(new ig6(5, i, null, Q3.getParentActivity(), Q3));
                                    return null;
                                }
                                Q3.presentFragment(new ufc(2));
                                return null;
                            }
                            e eVar2 = Q3;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                j0(tL_error.text, eVar2);
                                return null;
                            }
                            e0(tL_error, eVar2, false, false, tLObject);
                            return null;
                        }
                        if (tLObject instanceof TLRPC.TL_channels_createChannel) {
                            e Q4 = eVar == null ? LaunchActivity.Q() : eVar;
                            if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (Q4.getParentActivity() != null) {
                                    Q4.showDialog(new ig6(5, i, null, Q4.getParentActivity(), Q4));
                                    return null;
                                }
                                Q4.presentFragment(new ufc(2));
                                return null;
                            }
                            e eVar3 = Q4;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                j0(tL_error.text, eVar3);
                                return null;
                            }
                            e0(tL_error, eVar3, false, false, tLObject);
                            return null;
                        }
                        if (tLObject instanceof TLRPC.TL_messages_editMessage) {
                            if (!tL_error.text.equals("MESSAGE_NOT_MODIFIED")) {
                                if (eVar != null) {
                                    r0(eVar, null, on6.M0(2131751230, null), null);
                                    return null;
                                }
                                t0(on6.M0(2131751230, null), null);
                                return null;
                            }
                        } else {
                            if (z || (tLObject instanceof TL_ephemeral.TL_sendMessage) || (tLObject instanceof TLRPC.TL_messages_sendMedia) || (tLObject instanceof TLRPC.TL_messages_sendInlineBotResult) || (tLObject instanceof TLRPC.TL_messages_forwardMessages) || (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) || (tLObject instanceof TLRPC.TL_messages_sendScheduledMessages)) {
                                long m3 = z ? gl3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendMedia ? gl3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer) : tLObject instanceof TL_ephemeral.TL_sendMessage ? gl3.m(((TL_ephemeral.TL_sendMessage) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendInlineBotResult ? gl3.m(((TLRPC.TL_messages_sendInlineBotResult) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_forwardMessages ? gl3.m(((TLRPC.TL_messages_forwardMessages) tLObject).to_peer) : tLObject instanceof TLRPC.TL_messages_sendMultiMedia ? gl3.m(((TLRPC.TL_messages_sendMultiMedia) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendScheduledMessages ? gl3.m(((TLRPC.TL_messages_sendScheduledMessages) tLObject).peer) : 0L;
                                String str4 = tL_error.text;
                                if (str4 == null || !str4.startsWith("CHAT_SEND_") || !tL_error.text.endsWith("FORBIDDEN")) {
                                    String str5 = tL_error.text;
                                    str5.getClass();
                                    switch (str5) {
                                        case "USER_BANNED_IN_CHANNEL":
                                            v18.f(i).k(i2, 5);
                                            break;
                                        case "PEER_FLOOD":
                                            v18.f(i).k(i2, 0);
                                            break;
                                        case "SCHEDULE_TOO_MUCH":
                                            t0(on6.M0(2131748211, null), eVar);
                                            break;
                                    }
                                    return null;
                                }
                                String str6 = tL_error.text;
                                TLRPC.Chat M02 = m3 < 0 ? ep7.s1(i).M0(Long.valueOf(-m3)) : null;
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
                                    Method dump skipped, instructions count: 2628
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: ek.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):ee");
                            }

                            public static void d(s48 s48Var, s48 s48Var2, s48 s48Var3) {
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i = 1;
                                int i2 = calendar.get(1);
                                int i3 = calendar.get(2);
                                int i4 = calendar.get(5);
                                s48Var3.setMinValue(i2);
                                int value = s48Var3.getValue();
                                s48Var2.setMinValue(value == i2 ? i3 : 0);
                                int value2 = s48Var2.getValue();
                                if (value == i2 && value2 == i3) {
                                    i = i4;
                                }
                                s48Var.setMinValue(i);
                            }

                            public static void d0(Context context, f6c f6cVar, String str, TLRPC.WebPage webPage, final yvc yvcVar, b92 b92Var) {
                                Activity X = cm.X(context);
                                final View currentFocus = X != null ? X.getCurrentFocus() : null;
                                final ee[] eeVarArr = new ee[1];
                                byte b = 0;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
                                String M0 = on6.M0(2131746759, null);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.V = M0;
                                eeVar.X = on6.M0(2131746760, null);
                                final ij ijVar = new ij(context);
                                ijVar.setTextSize(1, 16.0f);
                                int i = j6c.d5;
                                m7c.X(ijVar, i, f6cVar);
                                m7c.D(ijVar, j6c.Gi, f6cVar);
                                ijVar.setHint(on6.M0(2131746758, null));
                                ijVar.setInputType(17);
                                ijVar.setImeOptions(6);
                                ijVar.setMaxLines(10);
                                ijVar.setSingleLine(false);
                                ijVar.setPadding(cm.M(16.0f), cm.M(13.0f), cm.M(16.0f), cm.M(13.0f));
                                ijVar.setCursorWidth(1.5f);
                                ijVar.B(j6c.k6, f6cVar);
                                if (str != null) {
                                    ijVar.setText(str);
                                    ijVar.setSelection(str.length());
                                }
                                ijVar.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: ch
                                    @Override // android.widget.TextView.OnEditorActionListener
                                    public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                                        if (i2 != 6) {
                                            return false;
                                        }
                                        ij ijVar2 = ij.this;
                                        String trim = ijVar2.getText().toString().trim();
                                        if (!(TextUtils.isEmpty(trim) ? false : ek.a.matcher(trim.trim()).matches())) {
                                            cm.C3(ijVar2);
                                            return true;
                                        }
                                        yvcVar.a(trim);
                                        ee eeVar2 = eeVarArr[0];
                                        if (eeVar2 != null) {
                                            eeVar2.dismiss();
                                        }
                                        View view = currentFocus;
                                        if (view != null) {
                                            view.requestFocus();
                                        }
                                        return true;
                                    }
                                });
                                ShapeDrawable Y = j6c.Y(cm.M(22.0f), j6c.p1(0.06f, j6c.u0(i, f6cVar)));
                                i7c K = m7c.K(0.06f, i);
                                ijVar.setBackground(Y);
                                m7c.j(ijVar, Y, K, null, f6cVar);
                                LinearLayout k = le9.k(context, 1);
                                k.addView(ijVar, zdf.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                                int i2 = mjd.f;
                                if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                    mjd mjdVar = new mjd(context, f6cVar);
                                    mjdVar.setWebPage(webPage);
                                    k.addView(mjdVar, zdf.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                }
                                alertDialog$Builder.b();
                                alertDialog$Builder.n(k);
                                eeVar.a = Math.min(cm.M(320.0f), (cm.q.x * 85) / 100);
                                byte b2 = 8;
                                alertDialog$Builder.j(on6.M0(2131751313, null), new n(ijVar, yvcVar, b2));
                                alertDialog$Builder.g(on6.M0(2131752564, null), new wg(b2));
                                if (b92Var != null) {
                                    alertDialog$Builder.h(on6.M0(2131751557, null), new l0(b92Var, (byte) 14));
                                }
                                eeVarArr[0] = eeVar;
                                eeVar.n0 = false;
                                eeVar.setOnDismissListener(new n1(ijVar, (byte) 2));
                                eeVarArr[0].setOnShowListener(new dh(ijVar, b));
                                eeVarArr[0].show();
                                TextView textView = (TextView) eeVarArr[0].d(-3);
                                if (textView != null) {
                                    m7c.X(textView, j6c.k7, null);
                                }
                            }

                            public static void e(TextView textView, s48 s48Var, gj gjVar, hj hjVar) {
                                int value = s48Var.getValue();
                                int value2 = gjVar.getValue();
                                int value3 = hjVar.getValue();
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
                                textView.setText(on6.a0(null, null, 2131746780, on6.a0(null, null, 2131746779, i > 0 ? on6.G(i, "Days", new Object[0]) : "", i2 > 0 ? on6.G(i2, "Hours", new Object[0]) : "", i3 > 0 ? on6.G(i3, "Minutes", new Object[0]) : "").trim()));
                            }

                            public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
                                AlertDialog$Builder alertDialog$Builder;
                                ee eeVar;
                                byte b;
                                if (tL_error == null || tL_error.code == 406 || tL_error.text == null || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = on6.M0(R.string.AppName, null);
                                eeVar = alertDialog$Builder.a;
                                eeVar.V = M0;
                                String str = tL_error.text;
                                str.getClass();
                                b = 1;
                                switch (str) {
                                    case "CHANNELS_ADMIN_LOCATED_TOO_MUCH":
                                        eeVar.X = on6.M0(2131748440, null);
                                        break;
                                    case "CHANNELS_ADMIN_PUBLIC_TOO_MUCH":
                                        eeVar.X = on6.M0(2131746198, null);
                                        break;
                                    case "USERS_TOO_FEW":
                                        eeVar.X = on6.M0(2131751707, null);
                                        break;
                                    case "USER_BLOCKED":
                                    case "USER_BOT":
                                    case "USER_ID_INVALID":
                                        if (!z) {
                                            eeVar.X = on6.M0(2131749074, null);
                                            break;
                                        } else {
                                            eeVar.X = on6.M0(2131752230, null);
                                            break;
                                        }
                                    case "USER_RESTRICTED":
                                        eeVar.X = on6.M0(2131743250, null);
                                        break;
                                    case "PEER_FLOOD":
                                        eeVar.X = on6.M0(2131747736, null);
                                        alertDialog$Builder.g(on6.M0(2131748006, null), new i6(eVar, b));
                                        break;
                                    case "BOTS_TOO_MUCH":
                                        if (!z) {
                                            eeVar.X = on6.M0(2131749072, null);
                                            break;
                                        } else {
                                            eeVar.X = on6.M0(2131752228, null);
                                            break;
                                        }
                                    case "USER_KICKED":
                                    case "CHAT_ADMIN_BAN_REQUIRED":
                                        if (!(tLObject instanceof TLRPC.TL_channels_inviteToChannel)) {
                                            eeVar.X = on6.M0(2131754470, null);
                                            break;
                                        } else {
                                            eeVar.X = on6.M0(2131754357, null);
                                            break;
                                        }
                                    case "YOU_BLOCKED_USER":
                                        eeVar.X = on6.M0(2131742261, null);
                                        break;
                                    case "USER_ADMIN_INVALID":
                                        eeVar.X = on6.M0(2131754458, null);
                                        break;
                                    case "USERS_TOO_MUCH":
                                        if (!z) {
                                            eeVar.X = on6.M0(2131749075, null);
                                            break;
                                        } else {
                                            eeVar.X = on6.M0(2131752231, null);
                                            break;
                                        }
                                    case "ADMINS_TOO_MUCH":
                                        if (!z) {
                                            eeVar.X = on6.M0(2131749073, null);
                                            break;
                                        } else {
                                            eeVar.X = on6.M0(2131752229, null);
                                            break;
                                        }
                                    case "CHANNELS_TOO_MUCH":
                                        eeVar.V = on6.M0(2131752242, null);
                                        if (!(tLObject instanceof TLRPC.TL_channels_createChannel)) {
                                            eeVar.X = on6.M0(2131752243, null);
                                            break;
                                        } else {
                                            eeVar.X = on6.M0(2131752244, null);
                                            break;
                                        }
                                    case "USER_CHANNELS_TOO_MUCH":
                                        eeVar.V = on6.M0(2131752242, null);
                                        eeVar.X = on6.M0(2131743279, null);
                                        break;
                                    case "USER_NOT_MUTUAL_CONTACT":
                                        if (!z) {
                                            eeVar.X = on6.M0(2131749071, null);
                                            break;
                                        } else {
                                            eeVar.X = on6.M0(2131752227, null);
                                            break;
                                        }
                                    case "CHAT_ADMIN_INVITE_REQUIRED":
                                        eeVar.X = on6.M0(2131754469, null);
                                        break;
                                    case "USER_PRIVACY_RESTRICTED":
                                        if (!z2) {
                                            if (!z) {
                                                eeVar.X = on6.M0(2131748794, null);
                                                break;
                                            } else {
                                                eeVar.X = on6.M0(2131748797, null);
                                                break;
                                            }
                                        } else {
                                            eeVar.X = on6.M0(2131748796, null);
                                            break;
                                        }
                                    case "USER_ALREADY_PARTICIPANT":
                                        eeVar.V = on6.M0(2131742824, null);
                                        eeVar.X = on6.M0(2131742894, null);
                                        break;
                                    default:
                                        eeVar.X = on6.M0(2131751064, null) + "\n" + tL_error.text;
                                        break;
                                }
                                y40.v(null, 2131747437, alertDialog$Builder, null);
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
                                        user = ep7.s1(i).X1(Long.valueOf(tL_missingInvitee2.user_id));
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
                                cm.g3(new tj7(i, (Object) chat, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 1), 200L);
                            }

                            public static ee f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, yvc yvcVar, f6c f6cVar, boolean z) {
                                if (activity == null) {
                                    yvcVar.a(Boolean.FALSE);
                                    return null;
                                }
                                byte b = 0;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, activity);
                                byte b2 = 1;
                                gk2[] gk2VarArr = new gk2[1];
                                boolean[] zArr = {false};
                                ac acVar = new ac(activity, (byte) 10);
                                v18.i(acVar);
                                m7c.X(acVar, j6c.d5, f6cVar);
                                acVar.setTextSize(1, 16.0f);
                                acVar.setGravity((on6.a0 ? 5 : 3) | 48);
                                acVar.setText(charSequence);
                                ni niVar = new ni(activity, gk2VarArr, b2);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.K = (byte) 6;
                                alertDialog$Builder.n(niVar);
                                TextView textView = new TextView(activity);
                                nk4.w(textView, j6c.y8, f6cVar, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((on6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setText(str);
                                niVar.addView(textView, zdf.d(-1, -2.0f, (on6.a0 ? 5 : 3) | 48, 24.0f, 8.0f, 24.0f, 0.0f));
                                niVar.addView(acVar, zdf.d(-2, -2.0f, (on6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 6.0f));
                                if (!TextUtils.isEmpty(charSequence2)) {
                                    gk2 gk2Var = new gk2(1, f6cVar, activity);
                                    gk2VarArr[0] = gk2Var;
                                    int i = j6c.c6;
                                    w2a c0 = j6c.c0(j6c.u0(i, f6cVar), 7, cm.M(12.0f));
                                    i7c M = m7c.M(i);
                                    gk2Var.setBackground(c0);
                                    m7c.j(gk2Var, c0, null, M, f6cVar);
                                    gk2VarArr[0].setMultiline(true);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gk2VarArr[0].getCheckBoxView().getLayoutParams();
                                    layoutParams.topMargin = 0;
                                    layoutParams.gravity = (on6.a0 ? 5 : 3) | 16;
                                    gk2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
                                    gk2VarArr[0].e(charSequence2, "", false, false, false);
                                    gk2VarArr[0].setPadding(on6.a0 ? cm.M(4.0f) : 0, cm.M(12.0f), on6.a0 ? 0 : cm.M(4.0f), cm.M(12.0f));
                                    niVar.addView(gk2VarArr[0], zdf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
                                    gk2VarArr[0].setOnClickListener(new ye(zArr, b));
                                }
                                alertDialog$Builder.j(str2, new ze(b, yvcVar, zArr));
                                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                if (z) {
                                    eeVar.Y0 = true;
                                }
                                eeVar.show();
                                return eeVar;
                            }

                            public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, s48 s48Var, s48 s48Var2, s48 s48Var3) {
                                long j3;
                                int i2;
                                long j4;
                                int i3;
                                int i4;
                                int i5;
                                boolean z;
                                boolean z2;
                                String G;
                                int value = s48Var.getValue();
                                int value2 = s48Var2.getValue();
                                int value3 = s48Var3.getValue();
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
                                s48Var.setMinValue(0);
                                if (j6 > 0) {
                                    s48Var.setMaxValue(i3);
                                }
                                int value4 = s48Var.getValue();
                                s48Var2.setMinValue(value4 == 0 ? i8 : 0);
                                if (j6 > 0) {
                                    s48Var2.setMaxValue(value4 == i3 ? i4 : 23);
                                }
                                int value5 = s48Var2.getValue();
                                s48Var3.setMinValue((value4 == 0 && value5 == i8) ? i9 : 0);
                                if (j6 > 0) {
                                    s48Var3.setMaxValue((value4 == i3 && value5 == i4) ? i7 : 59);
                                }
                                int value6 = s48Var3.getValue();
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
                                    textView.setText(on6.D0().w0((i * 3) + (value4 == 0 ? 0 : i2 == i10 ? 1 : 2)).format(timeInMillis2));
                                }
                                if (textView2 != null) {
                                    int i11 = (int) ((timeInMillis2 - j3) / 1000);
                                    if (i11 > 86400) {
                                        z2 = false;
                                        G = on6.G(Math.round(i11 / 86400.0f), "DaysSchedule", new Object[0]);
                                    } else {
                                        z2 = false;
                                        z2 = false;
                                        z2 = false;
                                        G = i11 >= 3600 ? on6.G(Math.round(i11 / 3600.0f), "HoursSchedule", new Object[0]) : i11 >= 60 ? on6.G(Math.round(i11 / 60.0f), "MinutesSchedule", new Object[0]) : on6.G(i11, "SecondsSchedule", new Object[0]);
                                    }
                                    if (textView2.getTag() != null) {
                                        z = true;
                                        Object[] objArr = new Object[1];
                                        objArr[z2 ? 1 : 0] = G;
                                        textView2.setText(on6.a0("VoipChannelScheduleInfo", null, 2131742981, objArr));
                                    } else {
                                        z = true;
                                        Object[] objArr2 = new Object[1];
                                        objArr2[z2 ? 1 : 0] = G;
                                        textView2.setText(on6.a0("VoipGroupScheduleInfo", null, 2131742860, objArr2));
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
                            /* JADX WARN: Type inference failed for: r14v6, types: [f6c, java.lang.String, wd] */
                            /* JADX WARN: Type inference failed for: r14v7 */
                            /* JADX WARN: Type inference failed for: r16v1 */
                            /* JADX WARN: Type inference failed for: r16v2, types: [boolean] */
                            /* JADX WARN: Type inference failed for: r16v3 */
                            /* JADX WARN: Type inference failed for: r17v0, types: [gk2] */
                            /* JADX WARN: Type inference failed for: r23v0, types: [gk2] */
                            /* JADX WARN: Type inference failed for: r29v0, types: [org.telegram.ui.ActionBar.e] */
                            /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
                            /* JADX WARN: Type inference failed for: r9v0 */
                            /* JADX WARN: Type inference failed for: r9v1 */
                            /* JADX WARN: Type inference failed for: r9v5, types: [gk2[]] */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void g0(e eVar, long j, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final boolean z, TLRPC.ChatFull chatFull, final lr7 lr7Var, f6c f6cVar) {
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
                                ?? alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, eVar.getParentActivity());
                                SharedPreferences sharedPreferences = ep7.s1(eVar.getCurrentAccount()).c4;
                                int i = 1;
                                if (encryptedChat == null) {
                                    j2 = j;
                                    if (!ny6.w("dialog_bar_report", j2, sharedPreferences, false)) {
                                        z2 = false;
                                        ee eeVar = alertDialog$Builder.a;
                                        if (user == null) {
                                            eeVar.V = on6.a0("BlockUserTitle", null, 2131753671, muc.k(user, true));
                                            eeVar.X = cm.V2(on6.a0("BlockUserAlert", null, 2131753677, muc.k(user, true)));
                                            String M02 = on6.M0(2131753679, null);
                                            int i2 = 2;
                                            r9 = new gk2[2];
                                            int i3 = 0;
                                            ?? linearLayout = new LinearLayout(eVar.getParentActivity());
                                            linearLayout.setOrientation(1);
                                            int i4 = 0;
                                            while (i4 < i2) {
                                                if (i4 != 0 || z2) {
                                                    gk2 gk2Var = new gk2(i, f6cVar, eVar.getParentActivity());
                                                    r9[i4] = gk2Var;
                                                    gk2Var.setBackgroundDrawable(j6c.K0(i3));
                                                    r9[i4].setTag(Integer.valueOf(i4));
                                                    if (i4 == 0) {
                                                        r9[i4].e(on6.M0(2131751461, null), "", true, false, false);
                                                        str2 = M02;
                                                    } else {
                                                        str2 = M02;
                                                        r9[i4].e(on6.a0("DeleteThisChat", null, 2131751441, new Object[i3]), "", true, false, false);
                                                    }
                                                    byte b = 0;
                                                    r9[i4].setPadding(on6.a0 ? cm.M(16.0f) : cm.M(8.0f), 0, on6.a0 ? cm.M(8.0f) : cm.M(16.0f), 0);
                                                    linearLayout.addView(r9[i4], zdf.o(-1, -2));
                                                    r9[i4].setOnClickListener(new ef(r9, b));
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
                                                eeVar.V = on6.M0(2131745804, null);
                                                if (!dg2.T(chat) || chat.megagroup) {
                                                    eeVar.X = on6.M0(2131745808, null);
                                                } else {
                                                    eeVar.X = on6.M0(2131745809, null);
                                                }
                                            } else {
                                                eeVar.V = on6.M0(2131745793, null);
                                                if (chatFull != null) {
                                                    TLRPC.ChannelLocation channelLocation = chatFull.location;
                                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                        str = null;
                                                        eeVar.X = cm.V2(on6.a0("ReportUnrelatedGroupText", null, 2131745792, ((TLRPC.TL_channelLocation) channelLocation).address));
                                                    }
                                                }
                                                str = null;
                                                eeVar.X = on6.M0(2131745791, null);
                                            }
                                            M0 = on6.M0(2131745834, str);
                                            r9 = str;
                                            r14 = str;
                                        }
                                        final gk2[] gk2VarArr = r9;
                                        final long j3 = j2;
                                        alertDialog$Builder.j(M0, new wd() { // from class: ff
                                            @Override // wd
                                            public final void p(ee eeVar2, int i5) {
                                                gk2 gk2Var2;
                                                TLRPC.User user2 = TLRPC.User.this;
                                                k5 k5Var = accountInstance;
                                                if (user2 != null) {
                                                    ep7.s1(k5Var.a).u(user2.id);
                                                }
                                                gk2[] gk2VarArr2 = gk2VarArr;
                                                long j4 = j3;
                                                TLRPC.Chat chat2 = chat;
                                                if (gk2VarArr2 == null || ((gk2Var2 = gk2VarArr2[0]) != null && gk2Var2.b())) {
                                                    ep7.s1(k5Var.a).A4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                                }
                                                lr7 lr7Var2 = lr7Var;
                                                if (gk2VarArr2 != null && !gk2VarArr2[1].b()) {
                                                    lr7Var2.a(0);
                                                    return;
                                                }
                                                if (chat2 == null) {
                                                    ep7.s1(k5Var.a).V(0, j4, false);
                                                } else if (dg2.r0(chat2)) {
                                                    ep7.s1(k5Var.a).V(0, j4, false);
                                                } else {
                                                    int i6 = k5Var.a;
                                                    ep7.s1(i6).d0(-j4, ep7.s1(i6).X1(Long.valueOf(ztc.h(i6).e())));
                                                }
                                                lr7Var2.a(1);
                                            }
                                        });
                                        alertDialog$Builder.g(on6.M0(2131752564, r14), r14);
                                        eVar.showDialog(eeVar);
                                        textView = (TextView) eeVar.d(-1);
                                        if (textView == null) {
                                            m7c.X(textView, j6c.k7, r14);
                                            return;
                                        }
                                        return;
                                    }
                                } else {
                                    j2 = j;
                                }
                                z2 = true;
                                ee eeVar2 = alertDialog$Builder.a;
                                if (user == null) {
                                }
                                final gk2[] gk2VarArr2 = r9;
                                final long j32 = j2;
                                alertDialog$Builder.j(M0, new wd() { // from class: ff
                                    @Override // wd
                                    public final void p(ee eeVar22, int i5) {
                                        gk2 gk2Var2;
                                        TLRPC.User user2 = TLRPC.User.this;
                                        k5 k5Var = accountInstance;
                                        if (user2 != null) {
                                            ep7.s1(k5Var.a).u(user2.id);
                                        }
                                        gk2[] gk2VarArr22 = gk2VarArr2;
                                        long j4 = j32;
                                        TLRPC.Chat chat2 = chat;
                                        if (gk2VarArr22 == null || ((gk2Var2 = gk2VarArr22[0]) != null && gk2Var2.b())) {
                                            ep7.s1(k5Var.a).A4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                        }
                                        lr7 lr7Var2 = lr7Var;
                                        if (gk2VarArr22 != null && !gk2VarArr22[1].b()) {
                                            lr7Var2.a(0);
                                            return;
                                        }
                                        if (chat2 == null) {
                                            ep7.s1(k5Var.a).V(0, j4, false);
                                        } else if (dg2.r0(chat2)) {
                                            ep7.s1(k5Var.a).V(0, j4, false);
                                        } else {
                                            int i6 = k5Var.a;
                                            ep7.s1(i6).d0(-j4, ep7.s1(i6).X1(Long.valueOf(ztc.h(i6).e())));
                                        }
                                        lr7Var2.a(1);
                                    }
                                });
                                alertDialog$Builder.g(on6.M0(2131752564, r14), r14);
                                eVar.showDialog(eeVar2);
                                textView = (TextView) eeVar2.d(-1);
                                if (textView == null) {
                                }
                            }

                            public static boolean h(Context context, int i, long j, boolean z) {
                                TLRPC.Chat M0;
                                if (!gl3.y(j) || (M0 = ep7.s1(i).M0(Long.valueOf(-j))) == null || !M0.slowmode_enabled || dg2.N(M0)) {
                                    return false;
                                }
                                if (!z) {
                                    TLRPC.ChatFull N0 = ep7.s1(i).N0(M0.id);
                                    if (N0 == null) {
                                        N0 = sr7.a0(i).H0(M0.id, dg2.T(M0), new CountDownLatch(1), false, false, 0);
                                    }
                                    if (N0 != null && N0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                                        z = true;
                                    }
                                }
                                if (!z) {
                                    return false;
                                }
                                K(context, M0.title, on6.M0(2131744900, null)).o();
                                return true;
                            }

                            public static void h0(zw1 zw1Var, ug7 ug7Var, long j, f6c f6cVar, ko1 ko1Var) {
                                if (zw1Var.getParentActivity() == null || ug7Var == null) {
                                    return;
                                }
                                k5 accountInstance = zw1Var.getAccountInstance();
                                TLRPC.User X1 = j > 0 ? ep7.s1(accountInstance.a).X1(Long.valueOf(j)) : null;
                                TLRPC.Chat M0 = j < 0 ? ep7.s1(accountInstance.a).M0(Long.valueOf(-j)) : null;
                                if (X1 == null && M0 == null) {
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, zw1Var.getParentActivity());
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.Q0 = false;
                                eeVar.R = new n1(ko1Var, (byte) 3);
                                eeVar.V = on6.M0(2131753678, null);
                                byte b = 1;
                                if (X1 != null) {
                                    eeVar.X = cm.V2(on6.a0("BlockUserReplyAlert", null, 2131753672, muc.k(X1, true)));
                                } else {
                                    eeVar.X = cm.V2(on6.a0("BlockUserReplyAlert", null, 2131753672, M0.title));
                                }
                                LinearLayout linearLayout = new LinearLayout(zw1Var.getParentActivity());
                                linearLayout.setOrientation(1);
                                gk2[] gk2VarArr = {new gk2(1, f6cVar, zw1Var.getParentActivity())};
                                gk2VarArr[0].setBackgroundDrawable(j6c.K0(false));
                                gk2VarArr[0].setTag(0);
                                gk2VarArr[0].e(on6.M0(2131751461, null), "", true, false, false);
                                gk2VarArr[0].setPadding(on6.a0 ? cm.M(16.0f) : cm.M(8.0f), 0, on6.a0 ? cm.M(8.0f) : cm.M(16.0f), 0);
                                linearLayout.addView(gk2VarArr[0], zdf.o(-1, -2));
                                gk2VarArr[0].setOnClickListener(new ef(gk2VarArr, b));
                                alertDialog$Builder.n(linearLayout);
                                alertDialog$Builder.j(on6.M0(2131753681, null), new fi(X1, accountInstance, zw1Var, M0, ug7Var, gk2VarArr, f6cVar));
                                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                zw1Var.showDialog(eeVar);
                                TextView textView = (TextView) eeVar.d(-1);
                                if (textView != null) {
                                    m7c.X(textView, j6c.k7, null);
                                }
                            }

                            public static ee i(Activity activity, ak akVar) {
                                if (ztc.c() < 2) {
                                    return null;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                ee eeVar = alertDialog$Builder.a;
                                fd fdVar = eeVar.M0;
                                ee[] eeVarArr = new ee[1];
                                LinearLayout m = nk4.m(activity, 1);
                                int i = 0;
                                while (true) {
                                    byte b = 4;
                                    if (i >= 4) {
                                        eeVar.V = on6.M0(2131745269, null);
                                        alertDialog$Builder.n(m);
                                        alertDialog$Builder.j(on6.M0(2131752564, null), null);
                                        eeVarArr[0] = eeVar;
                                        return eeVar;
                                    }
                                    if (ztc.h(i).f() != null) {
                                        l5 l5Var = new l5(activity, false);
                                        l5Var.f = i;
                                        TLRPC.User f = ztc.h(i).f();
                                        ld0 ld0Var = l5Var.e;
                                        ld0Var.q(f);
                                        l5Var.a.l(gz2.m(0, f.first_name, f.last_name), false);
                                        xf0 xf0Var = l5Var.c;
                                        xf0Var.getImageReceiver().d = i;
                                        xf0Var.g(f, ld0Var);
                                        l5Var.d.setVisibility(4);
                                        l5Var.setPadding(cm.M(14.0f), 0, cm.M(14.0f), 0);
                                        l5Var.setBackgroundDrawable(j6c.K0(false));
                                        m.addView(l5Var, zdf.o(-1, 50));
                                        l5Var.setOnClickListener(new b0(eeVarArr, fdVar, akVar, b));
                                    }
                                    i++;
                                }
                            }

                            public static void i0(Context context, int i, long j) {
                                jz0 i2 = le9.i(1, null, context, false);
                                LinearLayout k = le9.k(context, 1);
                                k.setPadding(cm.M(16.0f), 0, cm.M(16.0f), cm.M(8.0f));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.setClipChildren(false);
                                frameLayout.setClipToPadding(false);
                                k.addView(frameLayout, zdf.t(-1, 92, 17, 0, 0, 0, 0));
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                ImageView imageView = new ImageView(context);
                                imageView.setScaleType(ImageView.ScaleType.CENTER);
                                imageView.setImageResource(R.drawable.story_link);
                                imageView.setScaleX(2.0f);
                                imageView.setScaleY(2.0f);
                                frameLayout2.addView(imageView, zdf.e(-1, -1, 17));
                                int M = cm.M(80.0f);
                                int i3 = j6c.xi;
                                ShapeDrawable H = j6c.H(M, j6c.v0(null, i3, false));
                                i7c M2 = m7c.M(i3);
                                frameLayout2.setBackground(H);
                                m7c.j(frameLayout2, H, M2, null, null);
                                frameLayout.addView(frameLayout2, zdf.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
                                TextView textView = new TextView(context);
                                int i4 = j6c.A6;
                                nk4.w(textView, i4, null, 1, 20.0f);
                                textView.setText(on6.M0(2131752599, null));
                                textView.setGravity(17);
                                TextView m = wz8.m(k, textView, zdf.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
                                m7c.X(m, i4, null);
                                m.setTextSize(1, 14.0f);
                                le9.r(null, null, 2131752600, new Object[]{gl3.k(i, j)}, m);
                                m.setGravity(17);
                                k.addView(m, zdf.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
                                f71 f71Var = new f71(null, context, true);
                                f71Var.i(on6.M0(2131752601, null), false, true);
                                k.addView(f71Var, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
                                i2.Q = k;
                                f71Var.setOnClickListener(new ei(i, f71Var, i2, j));
                                i2.D();
                                i2.show();
                            }

                            public static ee j(Context context, f6c f6cVar) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
                                String M0 = on6.M0(2131754228, null);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.X = M0;
                                int i = j6c.F5;
                                alertDialog$Builder.l(R.raw.permission_request_apk, 72, j6c.v0(null, i, false), null);
                                alertDialog$Builder.m(i, null);
                                alertDialog$Builder.j(on6.M0(2131746906, null), new lh(context, (byte) 0));
                                alertDialog$Builder.g(on6.M0(2131751731, null), null);
                                return eeVar;
                            }

                            public static void j0(String str, e eVar) {
                                if (str == null || !str.startsWith("FLOOD_WAIT") || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                int intValue = Utilities.z(str).intValue();
                                String G = intValue < 60 ? on6.G(intValue, "Seconds", new Object[0]) : on6.G(intValue / 60, "Minutes", new Object[0]);
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = on6.M0(R.string.AppName, null);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.V = M0;
                                eeVar.X = on6.a0("FloodWaitTime", null, 2131750640, G);
                                alertDialog$Builder.j(on6.M0(2131747437, null), null);
                                eVar.showDialog(eeVar, true, null);
                            }

                            public static void k(Context context, f6c f6cVar, ck ckVar) {
                                int v0;
                                int v02;
                                int v03;
                                int v04;
                                int v05;
                                if (context == null) {
                                    return;
                                }
                                int i = j6c.d5;
                                if (f6cVar != null) {
                                    v0 = f6cVar.f(i);
                                    v02 = f6cVar.f(j6c.b5);
                                    f6cVar.f(j6c.sj);
                                    f6cVar.f(j6c.wj);
                                    f6cVar.f(j6c.y8);
                                    f6cVar.f(j6c.A8);
                                    f6cVar.f(j6c.c6);
                                    v03 = f6cVar.f(j6c.Bi);
                                    v04 = f6cVar.f(j6c.xi);
                                    v05 = f6cVar.f(j6c.zi);
                                } else {
                                    v0 = j6c.v0(null, i, false);
                                    v02 = j6c.v0(null, j6c.b5, false);
                                    j6c.v0(null, j6c.sj, false);
                                    j6c.v0(null, j6c.wj, false);
                                    j6c.v0(null, j6c.y8, false);
                                    j6c.v0(null, j6c.A8, false);
                                    j6c.v0(null, j6c.c6, false);
                                    v03 = j6c.v0(null, j6c.Bi, false);
                                    v04 = j6c.v0(null, j6c.xi, false);
                                    v05 = j6c.v0(null, j6c.zi, false);
                                }
                                int i2 = v04;
                                int i3 = v05;
                                int i4 = v02;
                                int i5 = v03;
                                sud sudVar = new sud(context, f6cVar);
                                Object obj = sudVar.b;
                                ((jz0) obj).x0 = false;
                                int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
                                lj ljVar = new lj(context, f6cVar, iArr);
                                ljVar.setMinValue(0);
                                ljVar.setMaxValue(16);
                                ljVar.setTextColor(v0);
                                ljVar.setValue(0);
                                byte b = 0;
                                ljVar.setFormatter(new kh(iArr, b));
                                mj mjVar = new mj(context, ljVar, b);
                                boolean z = true;
                                mjVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                mjVar.addView(frameLayout, zdf.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(on6.M0(2131753863, null));
                                textView.setTextColor(v0);
                                xv2.t(textView, 1, 20.0f);
                                frameLayout.addView(textView, zdf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new s8((byte) 9));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                mjVar.addView(linearLayout, zdf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                nj njVar = new nj(context, z, z, false, (byte) 0);
                                linearLayout.addView(ljVar, zdf.l(1.0f, 0, v18.s4));
                                njVar.setPadding(0, 0, 0, 0);
                                njVar.setGravity(17);
                                njVar.setTextColor(i5);
                                njVar.setTextSize(cm.M(14.0f));
                                njVar.setTypeface(cm.o());
                                int M = cm.M(8.0f);
                                njVar.setBackgroundDrawable(j6c.g0(M, M, M, M, i2, i3, i3));
                                mjVar.addView(njVar, zdf.t(-1, 48, 83, 16, 15, 16, 16));
                                njVar.setText(on6.M0(2131751393, null));
                                ljVar.setOnValueChangedListener(new l0(njVar, (byte) 15));
                                njVar.setOnClickListener(new xg((Object) iArr, (Object) ljVar, (Object) ckVar, (Object) sudVar, (byte) 1));
                                jz0 jz0Var = (jz0) obj;
                                jz0Var.Q = mjVar;
                                jz0Var.show();
                                jz0Var.n0(i4);
                                jz0Var.E(i4);
                            }

                            public static void k0(Context context, f6c f6cVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
                                TLObject b2 = ep7.s1(i).b2(j);
                                LinearLayout k = le9.k(context, 1);
                                k.addView(new pbb(context, starGift, b2), zdf.t(-1, -2, 48, 0, -4, 0, 0));
                                TextView textView = new TextView(context);
                                m7c.X(textView, j6c.d5, f6cVar);
                                textView.setTextSize(1, 16.0f);
                                le9.r(null, null, 2131749308, new Object[]{gl3.G(null, null, b2)}, textView);
                                k.addView(textView, zdf.t(-1, -2, 48, 24, 0, 24, 4));
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
                                alertDialog$Builder.n(k);
                                alertDialog$Builder.j(on6.M0(2131749309, null), new pe(runnable, (byte) 1));
                                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                alertDialog$Builder.o();
                            }

                            public static sud l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, yvc yvcVar, Runnable runnable, boolean z, boolean z2, f6c f6cVar) {
                                if (context == null) {
                                    return null;
                                }
                                sud sudVar = new sud(context, f6cVar);
                                Object obj = sudVar.b;
                                byte b = 0;
                                ((jz0) obj).x0 = false;
                                s48 s48Var = new s48(context, f6cVar);
                                s48Var.setTextOffset(cm.M(10.0f));
                                s48Var.setItemCount(5);
                                s48 s48Var2 = new s48(context, f6cVar);
                                s48Var2.setItemCount(5);
                                s48Var2.setTextOffset(-cm.M(10.0f));
                                s48 s48Var3 = new s48(context, f6cVar);
                                s48Var3.setItemCount(5);
                                s48Var3.setTextOffset(-cm.M(24.0f));
                                dj djVar = new dj(context, s48Var, s48Var2, s48Var3);
                                djVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                djVar.addView(frameLayout, zdf.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(str);
                                nk4.w(textView, j6c.d5, f6cVar, 1, 20.0f);
                                frameLayout.addView(textView, zdf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new s8((byte) 1));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setGravity(17);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                djVar.addView(linearLayout, zdf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                Calendar calendar = Calendar.getInstance();
                                int i = calendar.get(1) - 149;
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i2 = calendar.get(5);
                                int i3 = calendar.get(2);
                                int i4 = calendar.get(1);
                                int i5 = i4 + 1;
                                te teVar = new te(s48Var3, i5, s48Var, s48Var2, i4, i3, i2);
                                System.currentTimeMillis();
                                ej ejVar = new ej(context);
                                linearLayout.addView(s48Var, zdf.l(0.25f, 0, v18.s4));
                                s48Var.setMinValue(1);
                                s48Var.setMaxValue(31);
                                s48Var.setWrapSelectorWheel(false);
                                s48Var.setFormatter(new pd3((byte) 17));
                                l0 l0Var = new l0(teVar, (byte) 9);
                                s48Var.setOnScrollListener(l0Var);
                                s48Var2.setMinValue(0);
                                s48Var2.setMaxValue(11);
                                s48Var2.setWrapSelectorWheel(false);
                                linearLayout.addView(s48Var2, zdf.l(0.5f, 0, v18.s4));
                                s48Var2.setFormatter(new pd3((byte) 18));
                                s48Var2.setOnScrollListener(l0Var);
                                s48Var3.setMinValue(i);
                                s48Var3.setMaxValue(i5);
                                s48Var3.setWrapSelectorWheel(false);
                                s48Var3.setFormatter(new ue(i5, b));
                                linearLayout.addView(s48Var3, zdf.l(0.25f, 0, v18.s4));
                                s48Var3.setOnScrollListener(l0Var);
                                if (tL_birthday != null) {
                                    s48Var.setValue(tL_birthday.day);
                                    s48Var2.setValue(tL_birthday.month - 1);
                                    if ((tL_birthday.flags & 1) != 0) {
                                        s48Var3.setValue(tL_birthday.year);
                                    } else {
                                        s48Var3.setValue(i5);
                                    }
                                } else {
                                    s48Var.setValue(calendar.get(5));
                                    s48Var2.setValue(calendar.get(2));
                                    s48Var3.setValue(i5);
                                }
                                teVar.run();
                                if (runnable != null) {
                                    FrameLayout frameLayout2 = new FrameLayout(context);
                                    mi6 mi6Var = new mi6(context, null);
                                    mi6Var.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
                                    mi6Var.setTextSize(1, 13.0f);
                                    m7c.X(mi6Var, j6c.k5, f6cVar);
                                    m7c.G(mi6Var, j6c.Rc, f6cVar);
                                    mi6Var.setGravity(17);
                                    frameLayout2.addView(mi6Var, zdf.e(-2, -2, 17));
                                    djVar.addView(frameLayout2, zdf.o(-1, -2));
                                    int i6 = ztc.w0;
                                    ce ceVar = new ce(i6, (Object) mi6Var, (byte) 1);
                                    ceVar.run();
                                    v18.f(i6).h(frameLayout2, v18.m0, new di2(ceVar, (byte) 2));
                                    gz2.r(i6).D(false);
                                }
                                if (z) {
                                    f71 f71Var = new f71(f6cVar, context, false);
                                    f71Var.i(on6.M0(2131751629, null), false, true);
                                    f71Var.setOnClickListener(new ve(s48Var3, i5, teVar, b));
                                    djVar.addView(f71Var, zdf.t(-1, 48, 83, 16, 15, 16, 4));
                                }
                                ejVar.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
                                ejVar.setGravity(17);
                                m7c.X(ejVar, j6c.Bi, f6cVar);
                                ejVar.setTextSize(1, 14.0f);
                                ejVar.setTypeface(cm.o());
                                ejVar.setText(str2);
                                int M = cm.M(24.0f);
                                int i7 = j6c.xi;
                                int u0 = j6c.u0(i7, f6cVar);
                                int i8 = j6c.zi;
                                int u02 = j6c.u0(i8, f6cVar);
                                w2a g0 = j6c.g0(M, M, M, M, u0, u02, u02);
                                i7c M2 = m7c.M(i7);
                                i7c M3 = m7c.M(i8);
                                ejVar.setBackground(g0);
                                m7c.j(ejVar, g0, M2, M3, f6cVar);
                                nkf.b(ejVar, 0.02f, 1.2f);
                                djVar.addView(ejVar, zdf.t(-1, 48, 83, 16, z ? 0 : 15, 16, z2 ? 0 : 16));
                                ejVar.setOnClickListener(new we(s48Var, s48Var2, s48Var3, i5, sudVar, yvcVar));
                                if (z2) {
                                    f71 f71Var2 = new f71(f6cVar, context, false);
                                    f71Var2.i(on6.M0(2131753701, null), false, true);
                                    f71Var2.f();
                                    f71Var2.setOnClickListener(new s(sudVar, yvcVar, (byte) 12));
                                    djVar.addView(f71Var2, zdf.t(-1, 48, 83, 16, 4, 16, 16));
                                }
                                ((jz0) obj).Q = djVar;
                                return sudVar;
                            }

                            public static void l0(Context context, f6c f6cVar, String str, boolean z, final rvc rvcVar) {
                                if (cm.F1(context)) {
                                    final byte b = 1;
                                    final ee[] eeVarArr = new ee[1];
                                    final byte b2 = 0;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
                                    String M0 = on6.M0(2131747385, null);
                                    ee eeVar = alertDialog$Builder.a;
                                    eeVar.V = M0;
                                    TextView textView = new TextView(context);
                                    textView.setText(str);
                                    textView.setTextSize(1, 14.0f);
                                    int i = j6c.d5;
                                    m7c.X(textView, i, f6cVar);
                                    textView.setGravity(17);
                                    textView.setMaxLines(5);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setPadding(cm.M(14.0f), cm.M(12.0f), cm.M(14.0f), cm.M(12.0f));
                                    ShapeDrawable Y = j6c.Y(cm.M(22.0f), j6c.p1(0.06f, j6c.u0(i, f6cVar)));
                                    i7c K = m7c.K(0.06f, i);
                                    textView.setBackground(Y);
                                    m7c.j(textView, Y, K, null, f6cVar);
                                    final gk2 gk2Var = new gk2(1, f6cVar, context);
                                    gk2Var.setMultiline(true);
                                    gk2Var.getTextView().getLayoutParams().width = -1;
                                    gk2Var.getTextView().setSingleLine(false);
                                    gk2Var.getTextView().setMaxLines(3);
                                    gk2Var.getTextView().setTextSize(1, 16.0f);
                                    gk2Var.e(on6.M0(z ? 2131752852 : 2131752851, null), "", false, false, false);
                                    gk2Var.setOnClickListener(new me(gk2Var, b2));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(1);
                                    linearLayout.addView(textView, zdf.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                    linearLayout.addView(gk2Var, zdf.t(-1, -2, 3, 8, 6, 8, 4));
                                    alertDialog$Builder.n(linearLayout);
                                    eeVar.a = Math.min(cm.M(320.0f), (cm.q.x * 85) / 100);
                                    alertDialog$Builder.j(on6.M0(2131747423, null), new wd() { // from class: ne
                                        @Override // wd
                                        public final void p(ee eeVar2, int i2) {
                                            byte b3 = b2;
                                            ee[] eeVarArr2 = eeVarArr;
                                            gk2 gk2Var2 = gk2Var;
                                            rvc rvcVar2 = rvcVar;
                                            switch (b3) {
                                                case 0:
                                                    rvcVar2.a(Boolean.TRUE, Boolean.valueOf(gk2Var2.b()));
                                                    ee eeVar3 = eeVarArr2[0];
                                                    if (eeVar3 != null) {
                                                        eeVar3.dismiss();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    rvcVar2.a(Boolean.FALSE, Boolean.valueOf(gk2Var2.b()));
                                                    ee eeVar4 = eeVarArr2[0];
                                                    if (eeVar4 != null) {
                                                        eeVar4.dismiss();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(on6.M0(2131752564, null), new wd() { // from class: ne
                                        @Override // wd
                                        public final void p(ee eeVar2, int i2) {
                                            byte b3 = b;
                                            ee[] eeVarArr2 = eeVarArr;
                                            gk2 gk2Var2 = gk2Var;
                                            rvc rvcVar2 = rvcVar;
                                            switch (b3) {
                                                case 0:
                                                    rvcVar2.a(Boolean.TRUE, Boolean.valueOf(gk2Var2.b()));
                                                    ee eeVar3 = eeVarArr2[0];
                                                    if (eeVar3 != null) {
                                                        eeVar3.dismiss();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    rvcVar2.a(Boolean.FALSE, Boolean.valueOf(gk2Var2.b()));
                                                    ee eeVar4 = eeVarArr2[0];
                                                    if (eeVar4 != null) {
                                                        eeVar4.dismiss();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    eeVarArr[0] = alertDialog$Builder.o();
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
                            /* JADX WARN: Type inference failed for: r8v8, types: [f6c, java.lang.String, wd] */
                            /* JADX WARN: Type inference failed for: r8v9 */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void m(e eVar, AtomicBoolean atomicBoolean, TLRPC.User user, Runnable runnable) {
                                gk2[] gk2VarArr;
                                gk2 gk2Var;
                                ?? r8;
                                if (eVar == null) {
                                    return;
                                }
                                Context context = eVar.getContext();
                                gk2[] gk2VarArr2 = new gk2[1];
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                yj yjVar = new yj(context, null);
                                v18.i(yjVar);
                                m7c.X(yjVar, j6c.d5, null);
                                m7c.G(yjVar, j6c.Rc, null);
                                yjVar.setTextSize(1, 16.0f);
                                yjVar.setGravity((on6.a0 ? 5 : 3) | 48);
                                zj zjVar = new zj(context, gk2VarArr2);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.K = (byte) 6;
                                alertDialog$Builder.n(zjVar);
                                ld0 ld0Var = new ld0((f6c) null);
                                ld0Var.s(cm.M(18.0f));
                                xf0 xf0Var = new xf0(context);
                                xf0Var.setRoundRadius(cm.M(20.0f));
                                zjVar.addView(xf0Var, zdf.d(40, 40.0f, (on6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                t3b t3bVar = new t3b(context);
                                m7c.W(t3bVar, j6c.y8, null);
                                t3bVar.setTextSize(20);
                                t3bVar.setTypeface(cm.o());
                                t3bVar.setGravity((on6.a0 ? 5 : 3) | 16);
                                t3bVar.setEllipsizeByGradient(true);
                                t3bVar.l(user.first_name, false);
                                if (user.scam) {
                                    t3bVar.i(j6c.d1);
                                } else if (user.fake) {
                                    t3bVar.i(j6c.e1);
                                } else if (user.verified) {
                                    Drawable e = y40.e(context, R.drawable.verified_area);
                                    int i = j6c.t9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    m7c.x(t3bVar, e, i, null, mode);
                                    Drawable e2 = y40.e(context, R.drawable.verified_check);
                                    gk2VarArr = gk2VarArr2;
                                    m7c.x(t3bVar, e2, j6c.u9, null, mode);
                                    t3bVar.i(new pq2(e, e2));
                                    TextView textView = new TextView(context);
                                    m7c.X(textView, j6c.g5, null);
                                    byte b = 1;
                                    wz8.x(textView, 1, 14.0f, 1, 1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((!on6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setOnClickListener(new oe(user, eVar, alertDialog$Builder, b));
                                    SpannableString valueOf = SpannableString.valueOf(on6.M0(2131748010, null).concat("  "));
                                    mq2 mq2Var = new mq2(R.drawable.attach_arrow_right, 0);
                                    mq2Var.n = 1;
                                    mq2Var.c(cm.M(10.0f));
                                    valueOf.setSpan(mq2Var, valueOf.length() - 1, valueOf.length(), 33);
                                    textView.setText(valueOf);
                                    boolean z = on6.a0;
                                    zjVar.addView(t3bVar, zdf.d(-1, -2.0f, (!z ? 5 : 3) | 48, !z ? 21 : 76, 0.0f, !z ? 76 : 21, 0.0f));
                                    boolean z2 = on6.a0;
                                    zjVar.addView(textView, zdf.d(-1, -2.0f, (!z2 ? 5 : 3) | 48, !z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                    zjVar.addView(yjVar, zdf.d(-2, -2.0f, (!on6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                    atomicBoolean.set(true);
                                    gk2Var = new gk2(1, eVar.getResourceProvider(), context);
                                    gk2VarArr[0] = gk2Var;
                                    if (!gk2Var.L) {
                                        ah1 ah1Var = gk2Var.c;
                                        ah1Var.setLines(3);
                                        ah1Var.setMaxLines(3);
                                        ah1Var.setSingleLine(false);
                                    }
                                    gk2VarArr[0].setBackgroundDrawable(j6c.K0(false));
                                    gk2VarArr[0].e(cm.V2(on6.a0(null, null, 2131747386, muc.r(user))), "", true, false, false);
                                    gk2VarArr[0].setPadding(!on6.a0 ? cm.M(16.0f) : cm.M(8.0f), 0, !on6.a0 ? cm.M(8.0f) : cm.M(16.0f), 0);
                                    gk2VarArr[0].c(true, false);
                                    zjVar.addView(gk2VarArr[0], zdf.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    gk2VarArr[0].setOnClickListener(new j1(atomicBoolean, (byte) 9));
                                    if (muc.B(user)) {
                                        r8 = 0;
                                        ld0Var.p = 1.0f;
                                        eVar.getCurrentAccount();
                                        ld0Var.q(user);
                                        xf0Var.g(user, ld0Var);
                                    } else {
                                        ld0Var.p = 0.8f;
                                        ld0Var.f(12);
                                        r8 = 0;
                                        xf0Var.m(null, null, ld0Var, user);
                                    }
                                    alertDialog$Builder.j(on6.M0(2131744439, r8), new pe(runnable, (byte) 2));
                                    alertDialog$Builder.g(on6.M0(2131752564, r8), r8);
                                    eVar.showDialog(eeVar);
                                    yjVar.setText(cm.Q2(on6.M0(2131752871, r8), -1, 0, new re(eeVar, context, (byte) 1), r8));
                                }
                                gk2VarArr = gk2VarArr2;
                                TextView textView2 = new TextView(context);
                                m7c.X(textView2, j6c.g5, null);
                                byte b2 = 1;
                                wz8.x(textView2, 1, 14.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setGravity((!on6.a0 ? 5 : 3) | 16);
                                textView2.setEllipsize(TextUtils.TruncateAt.END);
                                textView2.setOnClickListener(new oe(user, eVar, alertDialog$Builder, b2));
                                SpannableString valueOf2 = SpannableString.valueOf(on6.M0(2131748010, null).concat("  "));
                                mq2 mq2Var2 = new mq2(R.drawable.attach_arrow_right, 0);
                                mq2Var2.n = 1;
                                mq2Var2.c(cm.M(10.0f));
                                valueOf2.setSpan(mq2Var2, valueOf2.length() - 1, valueOf2.length(), 33);
                                textView2.setText(valueOf2);
                                boolean z3 = on6.a0;
                                zjVar.addView(t3bVar, zdf.d(-1, -2.0f, (!z3 ? 5 : 3) | 48, !z3 ? 21 : 76, 0.0f, !z3 ? 76 : 21, 0.0f));
                                boolean z22 = on6.a0;
                                zjVar.addView(textView2, zdf.d(-1, -2.0f, (!z22 ? 5 : 3) | 48, !z22 ? 21 : 76, 24.0f, z22 ? 76 : 21, 0.0f));
                                zjVar.addView(yjVar, zdf.d(-2, -2.0f, (!on6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                atomicBoolean.set(true);
                                gk2Var = new gk2(1, eVar.getResourceProvider(), context);
                                gk2VarArr[0] = gk2Var;
                                if (!gk2Var.L) {
                                }
                                gk2VarArr[0].setBackgroundDrawable(j6c.K0(false));
                                gk2VarArr[0].e(cm.V2(on6.a0(null, null, 2131747386, muc.r(user))), "", true, false, false);
                                gk2VarArr[0].setPadding(!on6.a0 ? cm.M(16.0f) : cm.M(8.0f), 0, !on6.a0 ? cm.M(8.0f) : cm.M(16.0f), 0);
                                gk2VarArr[0].c(true, false);
                                zjVar.addView(gk2VarArr[0], zdf.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                gk2VarArr[0].setOnClickListener(new j1(atomicBoolean, (byte) 9));
                                if (muc.B(user)) {
                                }
                                alertDialog$Builder.j(on6.M0(2131744439, r8), new pe(runnable, (byte) 2));
                                alertDialog$Builder.g(on6.M0(2131752564, r8), r8);
                                eVar.showDialog(eeVar);
                                yjVar.setText(cm.Q2(on6.M0(2131752871, r8), -1, 0, new re(eeVar, context, (byte) 1), r8));
                            }

                            public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, k21 k21Var, TLRPC.WebPage webPage, f6c f6cVar) {
                                if (cm.F1(context)) {
                                    String scheme = str == null ? null : Uri.parse(str).getScheme();
                                    if (l21.h(str) || !z3 || "mailto".equalsIgnoreCase(scheme)) {
                                        l21.t(context, Uri.parse(str), j == 0, z2, z4 && Uri.parse(str).getPath().matches("^/\\w*/[^\\d]*(?:\\?startapp=.*?|)$"), k21Var, null, false, true, false, false);
                                        return;
                                    }
                                    String d = l21.d(str, z);
                                    bi2 bi2Var = new bi2(context, str, j, z2, k21Var);
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
                                    String M0 = on6.M0(2131747385, null);
                                    ee eeVar = alertDialog$Builder.a;
                                    eeVar.V = M0;
                                    TextView textView = new TextView(context);
                                    textView.setText(d);
                                    textView.setTextSize(1, 14.0f);
                                    int i = j6c.d5;
                                    m7c.X(textView, i, f6cVar);
                                    textView.setGravity(17);
                                    textView.setMaxLines(5);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setPadding(cm.M(14.0f), cm.M(12.0f), cm.M(14.0f), cm.M(12.0f));
                                    ShapeDrawable Y = j6c.Y(cm.M(22.0f), j6c.p1(0.06f, j6c.u0(i, f6cVar)));
                                    i7c K = m7c.K(0.06f, i);
                                    textView.setBackground(Y);
                                    m7c.j(textView, Y, K, null, f6cVar);
                                    LinearLayout k = le9.k(context, 1);
                                    k.addView(textView, zdf.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                    int i2 = mjd.f;
                                    if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                        mjd mjdVar = new mjd(context, f6cVar);
                                        mjdVar.setWebPage(webPage);
                                        k.addView(mjdVar, zdf.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                    }
                                    alertDialog$Builder.n(k);
                                    eeVar.a = Math.min(cm.M(320.0f), (cm.q.x * 85) / 100);
                                    alertDialog$Builder.j(on6.M0(2131747423, null), new l0(bi2Var, (byte) 16));
                                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                    alertDialog$Builder.o();
                                }
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r5v17 */
                            /* JADX WARN: Type inference failed for: r5v18, types: [f6c, java.lang.String, wd] */
                            /* JADX WARN: Type inference failed for: r5v21 */
                            public static void n(e eVar, TLRPC.User user, Runnable runnable, Runnable runnable2) {
                                ?? r5;
                                Context context = eVar.getContext();
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                uj ujVar = new uj(context, null);
                                v18.i(ujVar);
                                m7c.X(ujVar, j6c.d5, null);
                                m7c.G(ujVar, j6c.Rc, null);
                                ujVar.setTextSize(1, 16.0f);
                                ujVar.setGravity((on6.a0 ? 5 : 3) | 48);
                                FrameLayout frameLayout = new FrameLayout(context);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.K = (byte) 6;
                                alertDialog$Builder.n(frameLayout);
                                ld0 ld0Var = new ld0((f6c) null);
                                ld0Var.s(cm.M(18.0f));
                                xf0 xf0Var = new xf0(context);
                                xf0Var.setRoundRadius(cm.M(20.0f));
                                frameLayout.addView(xf0Var, zdf.d(40, 40.0f, (on6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                t3b t3bVar = new t3b(context);
                                m7c.W(t3bVar, j6c.y8, null);
                                t3bVar.setTextSize(20);
                                t3bVar.setTypeface(cm.o());
                                t3bVar.setGravity((on6.a0 ? 5 : 3) | 16);
                                t3bVar.setEllipsizeByGradient(true);
                                t3bVar.l(user.first_name, false);
                                if (user.scam) {
                                    t3bVar.i(j6c.d1);
                                } else if (user.fake) {
                                    t3bVar.i(j6c.e1);
                                } else if (user.verified) {
                                    Drawable e = y40.e(context, R.drawable.verified_area);
                                    int i = j6c.t9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    m7c.x(t3bVar, e, i, null, mode);
                                    Drawable e2 = y40.e(context, R.drawable.verified_check);
                                    m7c.x(t3bVar, e2, j6c.u9, null, mode);
                                    t3bVar.i(new pq2(e, e2));
                                }
                                TextView textView = new TextView(context);
                                m7c.X(textView, j6c.g5, null);
                                wz8.x(textView, 1, 14.0f, 1, 1);
                                textView.setSingleLine(true);
                                textView.setGravity((on6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setOnClickListener(new oe(user, eVar, alertDialog$Builder, (byte) 0));
                                SpannableString valueOf = SpannableString.valueOf(on6.M0(2131748010, null).concat("  "));
                                mq2 mq2Var = new mq2(R.drawable.attach_arrow_right, 0);
                                mq2Var.n = 1;
                                mq2Var.c(cm.M(10.0f));
                                valueOf.setSpan(mq2Var, valueOf.length() - 1, valueOf.length(), 33);
                                textView.setText(valueOf);
                                boolean z = on6.a0;
                                frameLayout.addView(t3bVar, zdf.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 0.0f, z ? 76 : 21, 0.0f));
                                boolean z2 = on6.a0;
                                frameLayout.addView(textView, zdf.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                frameLayout.addView(ujVar, zdf.d(-2, -2.0f, (on6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                if (muc.B(user)) {
                                    ld0Var.p = 0.8f;
                                    ld0Var.f(12);
                                    r5 = 0;
                                    xf0Var.m(null, null, ld0Var, user);
                                } else {
                                    r5 = 0;
                                    ld0Var.p = 1.0f;
                                    eVar.getCurrentAccount();
                                    ld0Var.q(user);
                                    xf0Var.g(user, ld0Var);
                                }
                                byte b = 0;
                                alertDialog$Builder.j(on6.M0(2131744439, r5), new pe(runnable, b));
                                alertDialog$Builder.g(on6.M0(2131752564, r5), r5);
                                eVar.showDialog(eeVar, false, new qe(runnable2, b));
                                ujVar.setText(cm.Q2(on6.M0(2131752871, r5), -1, 0, new re(eeVar, context, b), r5));
                            }

                            public static void n0(e eVar, String str, boolean z, boolean z2) {
                                o0(eVar, str, z, true, z2, false, null, null, null);
                            }

                            public static sud o(Activity activity, lr7 lr7Var, f6c f6cVar) {
                                if (activity == null) {
                                    return null;
                                }
                                sud sudVar = new sud(activity, f6cVar);
                                Object obj = sudVar.b;
                                ((jz0) obj).x0 = false;
                                s48 s48Var = new s48(activity, f6cVar);
                                s48Var.setTextOffset(cm.M(10.0f));
                                s48Var.setItemCount(5);
                                s48 s48Var2 = new s48(activity, f6cVar);
                                s48Var2.setItemCount(5);
                                s48Var2.setTextOffset(-cm.M(10.0f));
                                s48 s48Var3 = new s48(activity, f6cVar);
                                s48Var3.setItemCount(5);
                                s48Var3.setTextOffset(-cm.M(24.0f));
                                vi viVar = new vi(activity, s48Var, s48Var2, s48Var3, (byte) 6);
                                viVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(activity);
                                viVar.addView(frameLayout, zdf.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(activity);
                                textView.setText(on6.M0(2131752091, null));
                                nk4.w(textView, j6c.d5, f6cVar, 1, 20.0f);
                                frameLayout.addView(textView, zdf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new s8((byte) 10));
                                LinearLayout linearLayout = new LinearLayout(activity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                viVar.addView(linearLayout, zdf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                System.currentTimeMillis();
                                ac acVar = new ac(activity, (byte) 7);
                                linearLayout.addView(s48Var, zdf.l(0.25f, 0, v18.s4));
                                s48Var.setMinValue(1);
                                s48Var.setMaxValue(31);
                                s48Var.setWrapSelectorWheel(false);
                                s48Var.setFormatter(new wg((byte) 12));
                                mg mgVar = new mg(s48Var, s48Var2, s48Var3, (byte) 2);
                                s48Var.setOnValueChangedListener(mgVar);
                                s48Var2.setMinValue(0);
                                s48Var2.setMaxValue(11);
                                s48Var2.setWrapSelectorWheel(false);
                                linearLayout.addView(s48Var2, zdf.l(0.5f, 0, v18.s4));
                                s48Var2.setFormatter(new wg((byte) 13));
                                s48Var2.setOnValueChangedListener(mgVar);
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(1375315200000L);
                                int i = calendar.get(1);
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i2 = calendar.get(1);
                                s48Var3.setMinValue(i);
                                s48Var3.setMaxValue(i2);
                                s48Var3.setWrapSelectorWheel(false);
                                s48Var3.setFormatter(new wg((byte) 14));
                                linearLayout.addView(s48Var3, zdf.l(0.25f, 0, v18.s4));
                                s48Var3.setOnValueChangedListener(mgVar);
                                s48Var.setValue(31);
                                s48Var2.setValue(12);
                                s48Var3.setValue(i2);
                                b(s48Var, s48Var2, s48Var3);
                                acVar.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
                                acVar.setGravity(17);
                                m7c.X(acVar, j6c.Bi, f6cVar);
                                acVar.setTextSize(1, 14.0f);
                                acVar.setTypeface(cm.o());
                                acVar.setText(on6.M0(2131748750, null));
                                int M = cm.M(8.0f);
                                int i3 = j6c.xi;
                                int u0 = j6c.u0(i3, f6cVar);
                                int i4 = j6c.zi;
                                int u02 = j6c.u0(i4, f6cVar);
                                w2a g0 = j6c.g0(M, M, M, M, u0, u02, u02);
                                i7c M2 = m7c.M(i3);
                                i7c M3 = m7c.M(i4);
                                acVar.setBackground(g0);
                                m7c.j(acVar, g0, M2, M3, f6cVar);
                                viVar.addView(acVar, zdf.t(-1, 48, 83, 16, 15, 16, 16));
                                acVar.setOnClickListener(new sg(s48Var, s48Var2, s48Var3, calendar, lr7Var, sudVar, (byte) 2));
                                ((jz0) obj).Q = viVar;
                                return sudVar;
                            }

                            public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, k21 k21Var, TLRPC.WebPage webPage, f6c f6cVar) {
                                if (eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                m0(eVar.getParentActivity(), str, z, z2, z3, z4, eVar instanceof zw1 ? ((zw1) eVar).B8 : 0L, k21Var, webPage, f6cVar);
                            }

                            public static void p(e eVar, TLRPC.User user, boolean z) {
                                String M0;
                                String a0;
                                if (eVar.getParentActivity() == null || user == null || muc.z(user) || ztc.h(eVar.getCurrentAccount()).e() == user.id) {
                                    return;
                                }
                                eVar.getCurrentAccount();
                                Activity parentActivity = eVar.getParentActivity();
                                FrameLayout frameLayout = new FrameLayout(parentActivity);
                                byte b = 0;
                                if (z) {
                                    M0 = on6.M0(2131743131, null);
                                    a0 = on6.a0("VideoCallAlert", null, 2131743132, muc.r(user));
                                } else {
                                    M0 = on6.M0(2131752606, null);
                                    a0 = on6.a0("CallAlert", null, 2131752607, muc.r(user));
                                }
                                qi qiVar = new qi(parentActivity);
                                v18.i(qiVar);
                                m7c.X(qiVar, j6c.d5, null);
                                qiVar.setTextSize(1, 16.0f);
                                qiVar.setGravity((on6.a0 ? 5 : 3) | 48);
                                qiVar.setText(cm.V2(a0));
                                ld0 ld0Var = new ld0((f6c) null);
                                ld0Var.s(cm.M(12.0f));
                                ld0Var.p = 1.0f;
                                eVar.getCurrentAccount();
                                ld0Var.q(user);
                                xf0 xf0Var = new xf0(parentActivity);
                                xf0Var.setRoundRadius(cm.M(20.0f));
                                xf0Var.g(user, ld0Var);
                                frameLayout.addView(xf0Var, zdf.d(40, 40.0f, (on6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                TextView textView = new TextView(parentActivity);
                                nk4.w(textView, j6c.y8, null, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((on6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setText(M0);
                                boolean z2 = on6.a0;
                                frameLayout.addView(textView, zdf.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
                                frameLayout.addView(qiVar, zdf.d(-2, -2.0f, (on6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(on6.M0(2131752609, null), new wh(eVar, user, z, b));
                                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                eVar.showDialog(alertDialog$Builder.a);
                            }

                            public static void p0(Activity activity, int i, Runnable runnable, boolean z, f6c f6cVar) {
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                int i2 = ep7.s1(i).l3;
                                if ((i2 & 1) != 0) {
                                    y40.t(null, 2131748368, arrayList, 0, arrayList2);
                                }
                                if ((i2 & 2) != 0) {
                                    y40.t(null, 2131748370, arrayList, 1, arrayList2);
                                }
                                if ((i2 & 4) != 0) {
                                    y40.t(null, 2131748366, arrayList, 3, arrayList2);
                                }
                                arrayList.add(on6.M0(2131748369, null));
                                byte b = 2;
                                arrayList2.add(2);
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, activity);
                                alertDialog$Builder.a.V = on6.M0(2131748367, null);
                                LinearLayout linearLayout = new LinearLayout(activity);
                                linearLayout.setOrientation(1);
                                alertDialog$Builder.n(linearLayout);
                                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                    ji9 ji9Var = new ji9(activity, f6cVar);
                                    ji9Var.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
                                    ji9Var.setTag(Integer.valueOf(i3));
                                    a(ji9Var, j6c.a7, j6c.y5, null);
                                    ji9Var.b((CharSequence) arrayList.get(i3), hwa.k0 == ((Integer) arrayList2.get(i3)).intValue());
                                    int i4 = j6c.c6;
                                    w2a c0 = j6c.c0(j6c.v0(null, i4, false), 2, -1);
                                    i7c M = m7c.M(i4);
                                    ji9Var.setBackground(c0);
                                    m7c.j(ji9Var, c0, null, M, null);
                                    linearLayout.addView(ji9Var);
                                    ji9Var.setOnClickListener(new b0(arrayList2, runnable, alertDialog$Builder, b));
                                }
                                if (!z) {
                                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                }
                                ee o = alertDialog$Builder.o();
                                if (z) {
                                    o.setCanceledOnTouchOutside(false);
                                }
                            }

                            /* JADX WARN: Code restructure failed: missing block: B:39:0x0180, code lost:
                            
                                if (dg2.p0(r35) == false) goto L60;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:40:0x0198, code lost:
                            
                                r8 = new gk2(1, r38, r6);
                                r11[0] = r8;
                                r8.setBackgroundDrawable(j6c.K0(false));
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:41:0x01a8, code lost:
                            
                                if (r35 == null) goto L63;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:42:0x01aa, code lost:
                            
                                r11[0].e(on6.M0(2131751483, null), "", false, false, false);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:43:0x01dd, code lost:
                            
                                r2 = r11[0];
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:44:0x01e3, code lost:
                            
                                if (on6.a0 == false) goto L67;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:45:0x01e5, code lost:
                            
                                r4 = cm.M(16.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:47:0x01f0, code lost:
                            
                                if (on6.a0 == false) goto L72;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:48:0x01f2, code lost:
                            
                                r5 = cm.M(8.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:50:0x01fd, code lost:
                            
                                r2.setPadding(r4, 0, r5, 0);
                                r15.addView(r11[0], zdf.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                r11[0].c(false, false);
                                r11[0].setOnClickListener(new ye(r1, 2));
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:64:0x01f8, code lost:
                            
                                r5 = cm.M(16.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:65:0x01ea, code lost:
                            
                                r4 = cm.M(8.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:66:0x01bf, code lost:
                            
                                r11[0].e(on6.a0("DeleteMessagesOptionAlso", null, 2131751484, muc.k(r34, true)), "", false, false, false);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:74:0x0196, code lost:
                            
                                if (dg2.p0(r35) == false) goto L60;
                             */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void q(e eVar, int i, TLRPC.User user, TLRPC.Chat chat, boolean z, jr7 jr7Var, f6c f6cVar) {
                                boolean z2;
                                if (eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                if (user == null && chat == null) {
                                    return;
                                }
                                int currentAccount = eVar.getCurrentAccount();
                                Activity parentActivity = eVar.getParentActivity();
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, parentActivity);
                                long e = ztc.h(currentAccount).e();
                                gk2[] gk2VarArr = new gk2[1];
                                oi oiVar = new oi(parentActivity);
                                v18.i(oiVar);
                                m7c.X(oiVar, j6c.d5, null);
                                oiVar.setTextSize(1, 16.0f);
                                oiVar.setGravity((on6.a0 ? 5 : 3) | 48);
                                pi piVar = new pi(parentActivity, gk2VarArr);
                                alertDialog$Builder.n(piVar);
                                TextView textView = new TextView(parentActivity);
                                nk4.w(textView, j6c.y8, null, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((on6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                piVar.addView(textView, zdf.d(-1, -2.0f, (on6.a0 ? 5 : 3) | 48, 24.0f, 11.0f, 24.0f, 0.0f));
                                piVar.addView(oiVar, zdf.d(-2, -2.0f, (on6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 18.0f));
                                if (i == -1) {
                                    textView.setText(on6.a0("ClearHistory", null, 2131752048, new Object[0]));
                                    if (user != null) {
                                        oiVar.setText(cm.V2(on6.a0("AreYouSureClearHistoryWithUser", null, 2131754092, muc.r(user))));
                                    } else if (z) {
                                        if (dg2.V(chat)) {
                                            oiVar.setText(cm.V2(on6.a0("AreYouSureClearHistoryWithChannel", null, 2131754095, chat.title)));
                                            z2 = false;
                                        } else {
                                            oiVar.setText(cm.V2(on6.a0("AreYouSureClearHistoryWithChat", null, 2131754094, chat.title)));
                                        }
                                    } else if (chat.megagroup) {
                                        oiVar.setText(on6.M0(2131754097, null));
                                    } else {
                                        oiVar.setText(on6.M0(2131754099, null));
                                    }
                                    z2 = false;
                                } else {
                                    z2 = false;
                                    textView.setText(on6.G(i, "DeleteDays", new Object[0]));
                                    oiVar.setText(on6.M0(2131751494, null));
                                }
                                boolean[] zArr = new boolean[1];
                                zArr[z2 ? 1 : 0] = z2;
                                if (chat != null && z && dg2.t0(chat)) {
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
                                        if (!dg2.t0(chat)) {
                                            if (!dg2.V(chat)) {
                                            }
                                        }
                                    }
                                }
                                CharSequence M0 = on6.M0(2131751557, null);
                                if (chat != null && z && dg2.t0(chat) && !dg2.V(chat)) {
                                    M0 = on6.M0(2131752050, null);
                                }
                                alertDialog$Builder.j(M0, new n(jr7Var, zArr, (byte) 10));
                                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                ee eeVar = alertDialog$Builder.a;
                                eVar.showDialog(eeVar);
                                TextView textView2 = (TextView) eeVar.d(-1);
                                if (textView2 != null) {
                                    m7c.X(textView2, j6c.k7, null);
                                }
                            }

                            public static void q0(int i, f6c f6cVar, e eVar) {
                                if (i == 0 || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, eVar.getParentActivity());
                                String M0 = on6.M0(2131743438, null);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.V = M0;
                                if (i == 1) {
                                    eeVar.X = on6.M0(2131751046, null);
                                } else if (i == 2) {
                                    eeVar.X = on6.M0(2131751058, null);
                                } else if (i == 3) {
                                    eeVar.X = on6.M0(2131751052, null);
                                } else if (i == 4) {
                                    eeVar.X = on6.M0(2131751045, null);
                                } else if (i == 5) {
                                    eeVar.X = on6.M0(2131751057, null);
                                } else if (i == 6) {
                                    eeVar.X = on6.M0(2131751051, null);
                                } else if (i == 7) {
                                    eeVar.X = on6.M0(2131751049, null);
                                } else if (i == 8) {
                                    eeVar.X = on6.M0(2131751050, null);
                                } else if (i == 9) {
                                    eeVar.X = on6.M0(2131751041, null);
                                } else if (i == 10) {
                                    eeVar.X = on6.M0(2131751053, null);
                                } else if (i == 11) {
                                    eeVar.X = on6.M0(2131751042, null);
                                } else if (i == 12) {
                                    eeVar.X = on6.M0(2131751054, null);
                                } else if (i == 13) {
                                    eeVar.X = on6.M0(2131751039, null);
                                } else if (i == 14) {
                                    eeVar.X = on6.M0(2131751040, null);
                                } else if (i == 15) {
                                    eeVar.X = on6.M0(2131751047, null);
                                } else if (i == 16) {
                                    eeVar.X = on6.M0(2131751048, null);
                                } else if (i == 17) {
                                    eeVar.X = on6.M0(2131751059, null);
                                } else if (i == 18) {
                                    eeVar.X = on6.M0(2131751060, null);
                                } else if (i == 19) {
                                    eeVar.X = on6.M0(2131751055, null);
                                } else if (i == 20) {
                                    eeVar.X = on6.M0(2131751056, null);
                                } else if (i == 21) {
                                    eeVar.X = on6.M0(2131751043, null);
                                } else if (i == 22) {
                                    eeVar.X = on6.M0(2131751044, null);
                                }
                                alertDialog$Builder.j(on6.M0(2131747437, null), null);
                                eVar.showDialog(eeVar, true, null);
                            }

                            public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, jr7 jr7Var) {
                                s(eVar, z, false, chat, user, z2, z3, z4, z5, jr7Var, eVar != null ? eVar.getResourceProvider() : null);
                            }

                            public static ee r0(e eVar, String str, String str2, f6c f6cVar) {
                                if (eVar == null) {
                                    eVar = LaunchActivity.S();
                                }
                                if (str2 == null || eVar == null || eVar.getParentActivity() == null) {
                                    return null;
                                }
                                ee eeVar = L(eVar.getParentActivity(), str, str2, null, null, f6cVar).a;
                                eVar.showDialog(eeVar);
                                return eeVar;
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
                            public static void s(final e eVar, final boolean z, final boolean z2, final TLRPC.Chat chat, final TLRPC.User user, final boolean z3, final boolean z4, boolean z5, final boolean z6, final jr7 jr7Var, final f6c f6cVar) {
                                long j;
                                boolean z7;
                                ld0 ld0Var;
                                TLRPC.Chat chat2;
                                gk2[] gk2VarArr;
                                ki kiVar;
                                ArrayList arrayList;
                                ee eeVar;
                                ld0 ld0Var2;
                                float f;
                                float f2;
                                boolean z8;
                                ld0 ld0Var3;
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
                                final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, parentActivity);
                                long e = ztc.h(currentAccount).e();
                                gk2[] gk2VarArr2 = new gk2[1];
                                ki kiVar2 = new ki(parentActivity);
                                v18.i(kiVar2);
                                m7c.X(kiVar2, j6c.d5, null);
                                kiVar2.setTextSize(1, 16.0f);
                                kiVar2.setGravity((on6.a0 ? 5 : 3) | 48);
                                if (!z6 && dg2.T(chat) && dg2.t0(chat)) {
                                    j = e;
                                    z7 = true;
                                } else {
                                    j = e;
                                    z7 = false;
                                }
                                li liVar = new li(parentActivity, gk2VarArr2);
                                ee eeVar2 = alertDialog$Builder.a;
                                eeVar2.K = (byte) 6;
                                alertDialog$Builder.n(liVar);
                                ld0 ld0Var4 = new ld0((f6c) null);
                                ld0Var4.s(cm.M(18.0f));
                                xf0 xf0Var = new xf0(parentActivity);
                                xf0Var.setRoundRadius(cm.M(15.0f));
                                liVar.addView(xf0Var, zdf.d(30, 30.0f, (on6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                ko koVar = new ko(parentActivity, false, false, false);
                                m7c.U(koVar, j6c.y8, null);
                                koVar.setTextSize(cm.M(20.0f));
                                koVar.setTypeface(cm.o());
                                koVar.setGravity((on6.a0 ? 5 : 3) | 16);
                                koVar.setEllipsizeByGradient(true);
                                final boolean z11 = z7;
                                if (z) {
                                    if (z7) {
                                        koVar.setText(on6.M0(2131752047, null));
                                    } else {
                                        koVar.setText(on6.M0(2131752048, null));
                                    }
                                } else if (chat == null) {
                                    koVar.setText(on6.M0(2131751512, null));
                                } else if (dg2.Y(chat)) {
                                    koVar.setText(on6.M0(2131751893, null));
                                } else if (!dg2.T(chat)) {
                                    koVar.setText(on6.M0(2131748673, null));
                                } else if (chat.monoforum) {
                                    koVar.setText(on6.M0(2131748677, null));
                                } else if (chat.megagroup) {
                                    koVar.setText(on6.M0(2131748673, null));
                                } else {
                                    koVar.setText(on6.M0(2131748686, null));
                                }
                                boolean z12 = on6.a0;
                                liVar.addView(koVar, zdf.d(-1, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 22 : 65, 7.66f, z12 ? 65 : 22, 0.0f));
                                liVar.addView(kiVar2, zdf.d(-2, -2.0f, (on6.a0 ? 5 : 3) | 48, 24.0f, 49.0f, 24.0f, 1.0f));
                                if (dg2.p0(chat)) {
                                    ld0Var = ld0Var4;
                                    chat2 = eVar.getMessagesController().u1(chat.id);
                                } else {
                                    ld0Var = ld0Var4;
                                    chat2 = null;
                                }
                                boolean z13 = !z3 && user != null && (user != null && !user.bot && (user.id > j ? 1 : (user.id == j ? 0 : -1)) != 0 && ep7.s1(currentAccount).a3) && (user != null ? ep7.s1(currentAccount).Z2 : ep7.s1(currentAccount).Y2) == Integer.MAX_VALUE;
                                final boolean[] zArr = new boolean[1];
                                if (user != null) {
                                    gk2VarArr = gk2VarArr2;
                                    kiVar = kiVar2;
                                    arrayList = (ArrayList) ep7.s1(currentAccount).X.f(user.id);
                                } else {
                                    gk2VarArr = gk2VarArr2;
                                    kiVar = kiVar2;
                                    arrayList = null;
                                }
                                boolean z14 = (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((ug7) arrayList.get(0)).k == null || (!(((ug7) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionUserJoined) && !(((ug7) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionContactSignUp))) ? false : true;
                                if (user != null) {
                                    f = 10.0f;
                                    if (user.bot) {
                                        ld0Var2 = ld0Var;
                                        f2 = 8.0f;
                                        if (user.id != 489000) {
                                            gk2 gk2Var = new gk2(1, f6cVar, parentActivity);
                                            gk2VarArr[0] = gk2Var;
                                            gk2Var.setBackground(j6c.K0(false));
                                            gk2VarArr[0].e(on6.M0(2131753680, null), "", false, false, false);
                                            eeVar = eeVar2;
                                            gk2VarArr[0].setPadding(on6.a0 ? cm.M(16.0f) : cm.M(8.0f), cm.M(10.0f), on6.a0 ? cm.M(8.0f) : cm.M(16.0f), cm.M(10.0f));
                                            gk2 gk2Var2 = gk2VarArr[0];
                                            zArr[0] = true;
                                            gk2Var2.c(true, false);
                                            gk2VarArr[0].setMultiline(true);
                                            liVar.addView(gk2VarArr[0], zdf.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                            gk2VarArr[0].setOnClickListener(new ye(zArr, (byte) 1));
                                            ld0Var3 = ld0Var2;
                                            z9 = false;
                                            if (user == null) {
                                                ld0 ld0Var5 = ld0Var3;
                                                if (muc.B(user)) {
                                                    ld0Var5.p = 0.6f;
                                                    ld0Var5.f(12);
                                                    xf0Var.m(null, null, ld0Var5, user);
                                                } else if (user.id == j) {
                                                    ld0Var5.p = 0.6f;
                                                    ld0Var5.f(1);
                                                    xf0Var.m(null, null, ld0Var5, user);
                                                } else {
                                                    ld0Var5.p = 1.0f;
                                                    eVar.getCurrentAccount();
                                                    ld0Var5.q(user);
                                                    xf0Var.g(user, ld0Var5);
                                                }
                                            } else {
                                                ld0 ld0Var6 = ld0Var3;
                                                eVar.getCurrentAccount();
                                                ld0Var6.p(chat2 != null ? chat2 : chat);
                                                xf0Var.g(chat2 != null ? chat2 : chat, ld0Var6);
                                            }
                                            if (z2) {
                                                ki kiVar3 = kiVar;
                                                if (!z) {
                                                    str = null;
                                                    if (user != null) {
                                                        if (z3) {
                                                            kiVar3.setText(cm.V2(on6.a0(null, null, 2131754072, muc.r(user))));
                                                        } else if (user.id == j) {
                                                            kiVar3.setText(cm.V2(on6.M0(2131754075, null)));
                                                            str = null;
                                                        } else if (!user.bot || user.support) {
                                                            str = null;
                                                            kiVar3.setText(cm.V2(on6.a0(null, null, 2131754071, muc.r(user))));
                                                        } else {
                                                            str = null;
                                                            kiVar3.setText(cm.V2(on6.a0(null, null, 2131754073, muc.r(user))));
                                                        }
                                                    } else if (dg2.T(chat)) {
                                                        String a0 = chat2 != null ? on6.a0(null, null, 2131748021, chat2.title) : chat.title;
                                                        if (chat.megagroup) {
                                                            kiVar3.setText(cm.V2(on6.a0(null, null, 2131748325, a0)));
                                                        } else {
                                                            kiVar3.setText(cm.V2(on6.a0(null, null, 2131752355, a0)));
                                                        }
                                                    } else {
                                                        kiVar3.setText(cm.V2(on6.a0(null, null, 2131754089, chat.title)));
                                                    }
                                                } else if (user == null) {
                                                    String a02 = chat2 != null ? on6.a0(null, null, 2131748021, chat2.title) : chat.title;
                                                    if (!dg2.T(chat) || (chat.megagroup && !dg2.t0(chat))) {
                                                        str = null;
                                                        kiVar3.setText(cm.V2(on6.a0(null, null, 2131754094, a02)));
                                                    } else if (chat.megagroup) {
                                                        str = null;
                                                        kiVar3.setText(on6.M0(2131754097, null));
                                                    } else {
                                                        str = null;
                                                        kiVar3.setText(on6.M0(2131754099, null));
                                                    }
                                                } else if (z3) {
                                                    str = null;
                                                    kiVar3.setText(cm.V2(on6.a0(null, null, 2131754093, muc.r(user))));
                                                } else {
                                                    str = null;
                                                    if (user.id == j) {
                                                        kiVar3.setText(cm.V2(on6.M0(2131754096, null)));
                                                    } else {
                                                        kiVar3.setText(cm.V2(on6.a0(null, null, 2131754092, muc.r(user))));
                                                    }
                                                }
                                            } else if (muc.D(user)) {
                                                str = null;
                                                kiVar.setText(cm.V2(on6.M0(2131751540, null)));
                                            } else {
                                                ki kiVar4 = kiVar;
                                                str = null;
                                                if (chat == null || !dg2.V(chat)) {
                                                    kiVar4.setText(cm.V2(on6.M0(2131751544, null)));
                                                    str = null;
                                                } else {
                                                    kiVar4.setText(cm.V2(on6.M0(2131751543, null)));
                                                }
                                            }
                                            if (!z2) {
                                                M0 = on6.M0(2131751549, str);
                                            } else if (z) {
                                                M0 = z11 ? on6.M0(2131752047, str) : on6.M0(2131752049, str);
                                            } else if (z9 && zArr[0]) {
                                                M0 = on6.M0(dg2.V(chat) ? 2131752390 : 2131751489, str);
                                            } else {
                                                M0 = dg2.T(chat) ? chat.monoforum ? on6.M0(2131748677, str) : chat.megagroup ? on6.M0(2131748672, str) : on6.M0(2131748684, str) : on6.M0(2131751512, str);
                                            }
                                            ee eeVar3 = eeVar;
                                            alertDialog$Builder.j(M0, new wd() { // from class: hh
                                                @Override // wd
                                                public final void p(ee eeVar4, int i) {
                                                    boolean z15 = z11;
                                                    final boolean z16 = z2;
                                                    final boolean[] zArr2 = zArr;
                                                    final jr7 jr7Var2 = jr7Var;
                                                    boolean z17 = true;
                                                    if (!z15 && !z16 && !z3) {
                                                        final TLRPC.User user2 = user;
                                                        boolean D = muc.D(user2);
                                                        final e eVar2 = eVar;
                                                        final boolean z18 = z;
                                                        final TLRPC.Chat chat3 = chat;
                                                        final boolean z19 = z4;
                                                        final boolean z20 = z6;
                                                        final f6c f6cVar2 = f6cVar;
                                                        if (D) {
                                                            ek.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, jr7Var2, f6cVar2);
                                                            return;
                                                        }
                                                        if (user2 != null && zArr2[0]) {
                                                            sr7 a03 = sr7.a0(eVar2.getCurrentAccount());
                                                            a03.a.b(new uq7(a03, user2.id, new lr7() { // from class: af
                                                                @Override // lr7
                                                                public final void a(int i2) {
                                                                    boolean[] zArr3 = zArr2;
                                                                    jr7 jr7Var3 = jr7Var2;
                                                                    if (i2 < 50) {
                                                                        jr7Var3.m(zArr3[0]);
                                                                    } else {
                                                                        ek.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, jr7Var3, f6cVar2);
                                                                    }
                                                                }
                                                            }, (byte) 0));
                                                            return;
                                                        }
                                                        if (dg2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                            final k21 h = alertDialog$Builder.a.h(-1, true, true);
                                                            h.d();
                                                            TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                            tL_channels_getFutureCreatorAfterLeave.channel = ep7.i1(chat3);
                                                            final int i2 = currentAccount;
                                                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                            tc tcVar = new tc((byte) 0);
                                                            final Activity activity = parentActivity;
                                                            connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, tcVar, new rvc() { // from class: bf
                                                                @Override // rvc
                                                                public final void a(Object obj, Object obj2) {
                                                                    TLRPC.User user3 = (TLRPC.User) obj;
                                                                    k21.this.c(false);
                                                                    TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                    jr7 jr7Var3 = jr7Var2;
                                                                    if (user4 == null) {
                                                                        jr7Var3.m(z16 || zArr2[0]);
                                                                        return;
                                                                    }
                                                                    Activity activity2 = activity;
                                                                    TLRPC.Chat chat4 = chat3;
                                                                    pf pfVar = new pf(activity2, chat4, user4, i2, jr7Var3, f6cVar2, (byte) 0);
                                                                    qf qfVar = new qf(jr7Var3, (byte) 0);
                                                                    e eVar3 = eVar2;
                                                                    if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                        return;
                                                                    }
                                                                    Context context = eVar3.getContext();
                                                                    TLRPC.User f3 = ztc.h(eVar3.getCurrentAccount()).f();
                                                                    boolean V = dg2.V(chat4);
                                                                    FrameLayout frameLayout = new FrameLayout(context);
                                                                    frameLayout.setClipToPadding(false);
                                                                    frameLayout.setClipChildren(false);
                                                                    xf0 xf0Var2 = new xf0(context);
                                                                    ld0 ld0Var7 = new ld0((f6c) null);
                                                                    ld0Var7.q(f3);
                                                                    xf0Var2.setRoundRadius(cm.M(30.0f));
                                                                    xf0Var2.g(f3, ld0Var7);
                                                                    frameLayout.addView(xf0Var2, zdf.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                    ImageView imageView = new ImageView(context);
                                                                    imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                    m7c.s(imageView, j6c.X6, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                    frameLayout.addView(imageView, zdf.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                    mi miVar = new mi(context);
                                                                    ld0 ld0Var8 = new ld0((f6c) null);
                                                                    ld0Var8.q(user4);
                                                                    miVar.setRoundRadius(cm.M(30.0f));
                                                                    miVar.g(user4, ld0Var8);
                                                                    frameLayout.addView(miVar, zdf.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                    xf0 xf0Var3 = new xf0(context);
                                                                    ld0 ld0Var9 = new ld0((f6c) null);
                                                                    ld0Var9.p(chat4);
                                                                    xf0Var3.setRoundRadius(cm.M(12.0f));
                                                                    xf0Var3.g(chat4, ld0Var9);
                                                                    frameLayout.addView(xf0Var3, zdf.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                    ee eeVar5 = alertDialog$Builder2.a;
                                                                    eeVar5.P0 = -1.0f;
                                                                    eeVar5.Z = frameLayout;
                                                                    eeVar5.V = on6.M0(V ? 2131748682 : 2131748674, null);
                                                                    eeVar5.X = cm.V2(on6.a0(null, null, V ? 2131748683 : 2131748675, muc.r(user4), chat4.title));
                                                                    alertDialog$Builder2.g(on6.M0(2131754195, null), new l0(pfVar, (byte) 11));
                                                                    alertDialog$Builder2.h(on6.M0(2131752564, null), null);
                                                                    alertDialog$Builder2.j(on6.M0(V ? 2131748686 : 2131748672, null), new l0(qfVar, (byte) 12));
                                                                    eeVar5.show();
                                                                    View d = eeVar5.d(-1);
                                                                    if (d instanceof TextView) {
                                                                        m7c.X((TextView) d, j6c.k7, null);
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                        jr7Var2 = jr7Var2;
                                                    }
                                                    if (!z16 && !zArr2[0]) {
                                                        z17 = false;
                                                    }
                                                    jr7Var2.m(z17);
                                                }
                                            });
                                            alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                            eVar.showDialog(eeVar3);
                                            textView = (TextView) eeVar3.d(-1);
                                            if (textView == null) {
                                                m7c.X(textView, j6c.k7, null);
                                                return;
                                            }
                                            return;
                                        }
                                        eeVar = eeVar2;
                                        if (!z2 || (((!z3 || z) && !z13) || muc.z(user) || z14)) {
                                            z8 = (z4 || z || chat == null || !chat.creator) ? false : true;
                                            if (!z8) {
                                                ld0Var3 = ld0Var2;
                                                z9 = z8;
                                                if (user == null) {
                                                }
                                                if (z2) {
                                                }
                                                if (!z2) {
                                                }
                                                ee eeVar32 = eeVar;
                                                alertDialog$Builder.j(M0, new wd() { // from class: hh
                                                    @Override // wd
                                                    public final void p(ee eeVar4, int i) {
                                                        boolean z15 = z11;
                                                        final boolean z16 = z2;
                                                        final boolean[] zArr2 = zArr;
                                                        final jr7 jr7Var2 = jr7Var;
                                                        boolean z17 = true;
                                                        if (!z15 && !z16 && !z3) {
                                                            final TLRPC.User user2 = user;
                                                            boolean D = muc.D(user2);
                                                            final e eVar2 = eVar;
                                                            final boolean z18 = z;
                                                            final TLRPC.Chat chat3 = chat;
                                                            final boolean z19 = z4;
                                                            final boolean z20 = z6;
                                                            final f6c f6cVar2 = f6cVar;
                                                            if (D) {
                                                                ek.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, jr7Var2, f6cVar2);
                                                                return;
                                                            }
                                                            if (user2 != null && zArr2[0]) {
                                                                sr7 a03 = sr7.a0(eVar2.getCurrentAccount());
                                                                a03.a.b(new uq7(a03, user2.id, new lr7() { // from class: af
                                                                    @Override // lr7
                                                                    public final void a(int i2) {
                                                                        boolean[] zArr3 = zArr2;
                                                                        jr7 jr7Var3 = jr7Var2;
                                                                        if (i2 < 50) {
                                                                            jr7Var3.m(zArr3[0]);
                                                                        } else {
                                                                            ek.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, jr7Var3, f6cVar2);
                                                                        }
                                                                    }
                                                                }, (byte) 0));
                                                                return;
                                                            }
                                                            if (dg2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                                final k21 h = alertDialog$Builder.a.h(-1, true, true);
                                                                h.d();
                                                                TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                                tL_channels_getFutureCreatorAfterLeave.channel = ep7.i1(chat3);
                                                                final int i2 = currentAccount;
                                                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                                tc tcVar = new tc((byte) 0);
                                                                final Activity activity = parentActivity;
                                                                connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, tcVar, new rvc() { // from class: bf
                                                                    @Override // rvc
                                                                    public final void a(Object obj, Object obj2) {
                                                                        TLRPC.User user3 = (TLRPC.User) obj;
                                                                        k21.this.c(false);
                                                                        TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                        jr7 jr7Var3 = jr7Var2;
                                                                        if (user4 == null) {
                                                                            jr7Var3.m(z16 || zArr2[0]);
                                                                            return;
                                                                        }
                                                                        Activity activity2 = activity;
                                                                        TLRPC.Chat chat4 = chat3;
                                                                        pf pfVar = new pf(activity2, chat4, user4, i2, jr7Var3, f6cVar2, (byte) 0);
                                                                        qf qfVar = new qf(jr7Var3, (byte) 0);
                                                                        e eVar3 = eVar2;
                                                                        if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                            return;
                                                                        }
                                                                        Context context = eVar3.getContext();
                                                                        TLRPC.User f3 = ztc.h(eVar3.getCurrentAccount()).f();
                                                                        boolean V = dg2.V(chat4);
                                                                        FrameLayout frameLayout = new FrameLayout(context);
                                                                        frameLayout.setClipToPadding(false);
                                                                        frameLayout.setClipChildren(false);
                                                                        xf0 xf0Var2 = new xf0(context);
                                                                        ld0 ld0Var7 = new ld0((f6c) null);
                                                                        ld0Var7.q(f3);
                                                                        xf0Var2.setRoundRadius(cm.M(30.0f));
                                                                        xf0Var2.g(f3, ld0Var7);
                                                                        frameLayout.addView(xf0Var2, zdf.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                        ImageView imageView = new ImageView(context);
                                                                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                        m7c.s(imageView, j6c.X6, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                        frameLayout.addView(imageView, zdf.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                        mi miVar = new mi(context);
                                                                        ld0 ld0Var8 = new ld0((f6c) null);
                                                                        ld0Var8.q(user4);
                                                                        miVar.setRoundRadius(cm.M(30.0f));
                                                                        miVar.g(user4, ld0Var8);
                                                                        frameLayout.addView(miVar, zdf.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                        xf0 xf0Var3 = new xf0(context);
                                                                        ld0 ld0Var9 = new ld0((f6c) null);
                                                                        ld0Var9.p(chat4);
                                                                        xf0Var3.setRoundRadius(cm.M(12.0f));
                                                                        xf0Var3.g(chat4, ld0Var9);
                                                                        frameLayout.addView(xf0Var3, zdf.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                        ee eeVar5 = alertDialog$Builder2.a;
                                                                        eeVar5.P0 = -1.0f;
                                                                        eeVar5.Z = frameLayout;
                                                                        eeVar5.V = on6.M0(V ? 2131748682 : 2131748674, null);
                                                                        eeVar5.X = cm.V2(on6.a0(null, null, V ? 2131748683 : 2131748675, muc.r(user4), chat4.title));
                                                                        alertDialog$Builder2.g(on6.M0(2131754195, null), new l0(pfVar, (byte) 11));
                                                                        alertDialog$Builder2.h(on6.M0(2131752564, null), null);
                                                                        alertDialog$Builder2.j(on6.M0(V ? 2131748686 : 2131748672, null), new l0(qfVar, (byte) 12));
                                                                        eeVar5.show();
                                                                        View d = eeVar5.d(-1);
                                                                        if (d instanceof TextView) {
                                                                            m7c.X((TextView) d, j6c.k7, null);
                                                                        }
                                                                    }
                                                                });
                                                                return;
                                                            }
                                                            jr7Var2 = jr7Var2;
                                                        }
                                                        if (!z16 && !zArr2[0]) {
                                                            z17 = false;
                                                        }
                                                        jr7Var2.m(z17);
                                                    }
                                                });
                                                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                                eVar.showDialog(eeVar32);
                                                textView = (TextView) eeVar32.d(-1);
                                                if (textView == null) {
                                                }
                                            }
                                        } else {
                                            z8 = false;
                                        }
                                        gk2 gk2Var3 = new gk2(1, f6cVar, parentActivity);
                                        gk2VarArr[0] = gk2Var3;
                                        gk2Var3.setBackground(j6c.K0(false));
                                        if (!z8) {
                                            if (!dg2.T(chat) || chat.megagroup) {
                                                gk2VarArr[0].e(on6.M0(2131751495, null), "", false, false, false);
                                            } else {
                                                gk2VarArr[0].e(on6.M0(2131751516, null), "", false, false, false);
                                            }
                                            z10 = true;
                                        } else if (z) {
                                            z10 = true;
                                            gk2VarArr[0].e(on6.a0(null, null, 2131752039, muc.k(user, true)), "", false, false, false);
                                        } else {
                                            z10 = true;
                                            gk2VarArr[0].e(on6.a0(null, null, 2131751484, muc.k(user, true)), "", false, false, false);
                                        }
                                        gk2VarArr[0].setMultiline(z10);
                                        ld0Var3 = ld0Var2;
                                        gk2VarArr[0].setPadding(!on6.a0 ? cm.M(16.0f) : cm.M(f2), cm.M(f), !on6.a0 ? cm.M(f2) : cm.M(16.0f), cm.M(f));
                                        liVar.addView(gk2VarArr[0], zdf.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                        gh ghVar = new gh(z8, chat, alertDialog$Builder, zArr);
                                        gk2VarArr[0].setOnClickListener(new s(zArr, ghVar, (byte) 15));
                                        if (z5) {
                                            gk2 gk2Var4 = gk2VarArr[0];
                                            zArr[0] = true;
                                            gk2Var4.c(true, false);
                                            ghVar.run();
                                        }
                                        z9 = z8;
                                        if (user == null) {
                                        }
                                        if (z2) {
                                        }
                                        if (!z2) {
                                        }
                                        ee eeVar322 = eeVar;
                                        alertDialog$Builder.j(M0, new wd() { // from class: hh
                                            @Override // wd
                                            public final void p(ee eeVar4, int i) {
                                                boolean z15 = z11;
                                                final boolean z16 = z2;
                                                final boolean[] zArr2 = zArr;
                                                final jr7 jr7Var2 = jr7Var;
                                                boolean z17 = true;
                                                if (!z15 && !z16 && !z3) {
                                                    final TLRPC.User user2 = user;
                                                    boolean D = muc.D(user2);
                                                    final e eVar2 = eVar;
                                                    final boolean z18 = z;
                                                    final TLRPC.Chat chat3 = chat;
                                                    final boolean z19 = z4;
                                                    final boolean z20 = z6;
                                                    final f6c f6cVar2 = f6cVar;
                                                    if (D) {
                                                        ek.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, jr7Var2, f6cVar2);
                                                        return;
                                                    }
                                                    if (user2 != null && zArr2[0]) {
                                                        sr7 a03 = sr7.a0(eVar2.getCurrentAccount());
                                                        a03.a.b(new uq7(a03, user2.id, new lr7() { // from class: af
                                                            @Override // lr7
                                                            public final void a(int i2) {
                                                                boolean[] zArr3 = zArr2;
                                                                jr7 jr7Var3 = jr7Var2;
                                                                if (i2 < 50) {
                                                                    jr7Var3.m(zArr3[0]);
                                                                } else {
                                                                    ek.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, jr7Var3, f6cVar2);
                                                                }
                                                            }
                                                        }, (byte) 0));
                                                        return;
                                                    }
                                                    if (dg2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                        final k21 h = alertDialog$Builder.a.h(-1, true, true);
                                                        h.d();
                                                        TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                        tL_channels_getFutureCreatorAfterLeave.channel = ep7.i1(chat3);
                                                        final int i2 = currentAccount;
                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                        tc tcVar = new tc((byte) 0);
                                                        final Activity activity = parentActivity;
                                                        connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, tcVar, new rvc() { // from class: bf
                                                            @Override // rvc
                                                            public final void a(Object obj, Object obj2) {
                                                                TLRPC.User user3 = (TLRPC.User) obj;
                                                                k21.this.c(false);
                                                                TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                jr7 jr7Var3 = jr7Var2;
                                                                if (user4 == null) {
                                                                    jr7Var3.m(z16 || zArr2[0]);
                                                                    return;
                                                                }
                                                                Activity activity2 = activity;
                                                                TLRPC.Chat chat4 = chat3;
                                                                pf pfVar = new pf(activity2, chat4, user4, i2, jr7Var3, f6cVar2, (byte) 0);
                                                                qf qfVar = new qf(jr7Var3, (byte) 0);
                                                                e eVar3 = eVar2;
                                                                if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                    return;
                                                                }
                                                                Context context = eVar3.getContext();
                                                                TLRPC.User f3 = ztc.h(eVar3.getCurrentAccount()).f();
                                                                boolean V = dg2.V(chat4);
                                                                FrameLayout frameLayout = new FrameLayout(context);
                                                                frameLayout.setClipToPadding(false);
                                                                frameLayout.setClipChildren(false);
                                                                xf0 xf0Var2 = new xf0(context);
                                                                ld0 ld0Var7 = new ld0((f6c) null);
                                                                ld0Var7.q(f3);
                                                                xf0Var2.setRoundRadius(cm.M(30.0f));
                                                                xf0Var2.g(f3, ld0Var7);
                                                                frameLayout.addView(xf0Var2, zdf.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                ImageView imageView = new ImageView(context);
                                                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                m7c.s(imageView, j6c.X6, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                frameLayout.addView(imageView, zdf.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                mi miVar = new mi(context);
                                                                ld0 ld0Var8 = new ld0((f6c) null);
                                                                ld0Var8.q(user4);
                                                                miVar.setRoundRadius(cm.M(30.0f));
                                                                miVar.g(user4, ld0Var8);
                                                                frameLayout.addView(miVar, zdf.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                xf0 xf0Var3 = new xf0(context);
                                                                ld0 ld0Var9 = new ld0((f6c) null);
                                                                ld0Var9.p(chat4);
                                                                xf0Var3.setRoundRadius(cm.M(12.0f));
                                                                xf0Var3.g(chat4, ld0Var9);
                                                                frameLayout.addView(xf0Var3, zdf.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                ee eeVar5 = alertDialog$Builder2.a;
                                                                eeVar5.P0 = -1.0f;
                                                                eeVar5.Z = frameLayout;
                                                                eeVar5.V = on6.M0(V ? 2131748682 : 2131748674, null);
                                                                eeVar5.X = cm.V2(on6.a0(null, null, V ? 2131748683 : 2131748675, muc.r(user4), chat4.title));
                                                                alertDialog$Builder2.g(on6.M0(2131754195, null), new l0(pfVar, (byte) 11));
                                                                alertDialog$Builder2.h(on6.M0(2131752564, null), null);
                                                                alertDialog$Builder2.j(on6.M0(V ? 2131748686 : 2131748672, null), new l0(qfVar, (byte) 12));
                                                                eeVar5.show();
                                                                View d = eeVar5.d(-1);
                                                                if (d instanceof TextView) {
                                                                    m7c.X((TextView) d, j6c.k7, null);
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                    jr7Var2 = jr7Var2;
                                                }
                                                if (!z16 && !zArr2[0]) {
                                                    z17 = false;
                                                }
                                                jr7Var2.m(z17);
                                            }
                                        });
                                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                        eVar.showDialog(eeVar322);
                                        textView = (TextView) eeVar322.d(-1);
                                        if (textView == null) {
                                        }
                                    } else {
                                        eeVar = eeVar2;
                                        ld0Var2 = ld0Var;
                                    }
                                } else {
                                    eeVar = eeVar2;
                                    ld0Var2 = ld0Var;
                                    f = 10.0f;
                                }
                                f2 = 8.0f;
                                if (z2) {
                                }
                                if (z4) {
                                }
                                if (!z8) {
                                }
                                gk2 gk2Var32 = new gk2(1, f6cVar, parentActivity);
                                gk2VarArr[0] = gk2Var32;
                                gk2Var32.setBackground(j6c.K0(false));
                                if (!z8) {
                                }
                                gk2VarArr[0].setMultiline(z10);
                                ld0Var3 = ld0Var2;
                                gk2VarArr[0].setPadding(!on6.a0 ? cm.M(16.0f) : cm.M(f2), cm.M(f), !on6.a0 ? cm.M(f2) : cm.M(16.0f), cm.M(f));
                                liVar.addView(gk2VarArr[0], zdf.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                gh ghVar2 = new gh(z8, chat, alertDialog$Builder, zArr);
                                gk2VarArr[0].setOnClickListener(new s(zArr, ghVar2, (byte) 15));
                                if (z5) {
                                }
                                z9 = z8;
                                if (user == null) {
                                }
                                if (z2) {
                                }
                                if (!z2) {
                                }
                                ee eeVar3222 = eeVar;
                                alertDialog$Builder.j(M0, new wd() { // from class: hh
                                    @Override // wd
                                    public final void p(ee eeVar4, int i) {
                                        boolean z15 = z11;
                                        final boolean z16 = z2;
                                        final boolean[] zArr2 = zArr;
                                        final jr7 jr7Var2 = jr7Var;
                                        boolean z17 = true;
                                        if (!z15 && !z16 && !z3) {
                                            final TLRPC.User user2 = user;
                                            boolean D = muc.D(user2);
                                            final e eVar2 = eVar;
                                            final boolean z18 = z;
                                            final TLRPC.Chat chat3 = chat;
                                            final boolean z19 = z4;
                                            final boolean z20 = z6;
                                            final f6c f6cVar2 = f6cVar;
                                            if (D) {
                                                ek.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, jr7Var2, f6cVar2);
                                                return;
                                            }
                                            if (user2 != null && zArr2[0]) {
                                                sr7 a03 = sr7.a0(eVar2.getCurrentAccount());
                                                a03.a.b(new uq7(a03, user2.id, new lr7() { // from class: af
                                                    @Override // lr7
                                                    public final void a(int i2) {
                                                        boolean[] zArr3 = zArr2;
                                                        jr7 jr7Var3 = jr7Var2;
                                                        if (i2 < 50) {
                                                            jr7Var3.m(zArr3[0]);
                                                        } else {
                                                            ek.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, jr7Var3, f6cVar2);
                                                        }
                                                    }
                                                }, (byte) 0));
                                                return;
                                            }
                                            if (dg2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                final k21 h = alertDialog$Builder.a.h(-1, true, true);
                                                h.d();
                                                TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                tL_channels_getFutureCreatorAfterLeave.channel = ep7.i1(chat3);
                                                final int i2 = currentAccount;
                                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                tc tcVar = new tc((byte) 0);
                                                final Activity activity = parentActivity;
                                                connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, tcVar, new rvc() { // from class: bf
                                                    @Override // rvc
                                                    public final void a(Object obj, Object obj2) {
                                                        TLRPC.User user3 = (TLRPC.User) obj;
                                                        k21.this.c(false);
                                                        TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                        jr7 jr7Var3 = jr7Var2;
                                                        if (user4 == null) {
                                                            jr7Var3.m(z16 || zArr2[0]);
                                                            return;
                                                        }
                                                        Activity activity2 = activity;
                                                        TLRPC.Chat chat4 = chat3;
                                                        pf pfVar = new pf(activity2, chat4, user4, i2, jr7Var3, f6cVar2, (byte) 0);
                                                        qf qfVar = new qf(jr7Var3, (byte) 0);
                                                        e eVar3 = eVar2;
                                                        if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                            return;
                                                        }
                                                        Context context = eVar3.getContext();
                                                        TLRPC.User f3 = ztc.h(eVar3.getCurrentAccount()).f();
                                                        boolean V = dg2.V(chat4);
                                                        FrameLayout frameLayout = new FrameLayout(context);
                                                        frameLayout.setClipToPadding(false);
                                                        frameLayout.setClipChildren(false);
                                                        xf0 xf0Var2 = new xf0(context);
                                                        ld0 ld0Var7 = new ld0((f6c) null);
                                                        ld0Var7.q(f3);
                                                        xf0Var2.setRoundRadius(cm.M(30.0f));
                                                        xf0Var2.g(f3, ld0Var7);
                                                        frameLayout.addView(xf0Var2, zdf.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                        ImageView imageView = new ImageView(context);
                                                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                        m7c.s(imageView, j6c.X6, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                        frameLayout.addView(imageView, zdf.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                        mi miVar = new mi(context);
                                                        ld0 ld0Var8 = new ld0((f6c) null);
                                                        ld0Var8.q(user4);
                                                        miVar.setRoundRadius(cm.M(30.0f));
                                                        miVar.g(user4, ld0Var8);
                                                        frameLayout.addView(miVar, zdf.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                        xf0 xf0Var3 = new xf0(context);
                                                        ld0 ld0Var9 = new ld0((f6c) null);
                                                        ld0Var9.p(chat4);
                                                        xf0Var3.setRoundRadius(cm.M(12.0f));
                                                        xf0Var3.g(chat4, ld0Var9);
                                                        frameLayout.addView(xf0Var3, zdf.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                        ee eeVar5 = alertDialog$Builder2.a;
                                                        eeVar5.P0 = -1.0f;
                                                        eeVar5.Z = frameLayout;
                                                        eeVar5.V = on6.M0(V ? 2131748682 : 2131748674, null);
                                                        eeVar5.X = cm.V2(on6.a0(null, null, V ? 2131748683 : 2131748675, muc.r(user4), chat4.title));
                                                        alertDialog$Builder2.g(on6.M0(2131754195, null), new l0(pfVar, (byte) 11));
                                                        alertDialog$Builder2.h(on6.M0(2131752564, null), null);
                                                        alertDialog$Builder2.j(on6.M0(V ? 2131748686 : 2131748672, null), new l0(qfVar, (byte) 12));
                                                        eeVar5.show();
                                                        View d = eeVar5.d(-1);
                                                        if (d instanceof TextView) {
                                                            m7c.X((TextView) d, j6c.k7, null);
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            jr7Var2 = jr7Var2;
                                        }
                                        if (!z16 && !zArr2[0]) {
                                            z17 = false;
                                        }
                                        jr7Var2.m(z17);
                                    }
                                });
                                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                eVar.showDialog(eeVar3222);
                                textView = (TextView) eeVar3222.d(-1);
                                if (textView == null) {
                                }
                            }

                            public static ee s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
                                TextView textView;
                                ee M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
                                eVar.showDialog(M);
                                if (z && (textView = (TextView) M.d(-1)) != null) {
                                    m7c.X(textView, j6c.k7, null);
                                }
                                return M;
                            }

                            public static ee t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, f6c f6cVar) {
                                int i2;
                                SharedPreferences sharedPreferences = ep7.s1(ztc.w0).c4;
                                final String p = t38.p(j, j2, false);
                                if (j != 0) {
                                    StringBuilder sb = new StringBuilder("color_");
                                    sb.append(p);
                                    i2 = sharedPreferences.contains(sb.toString()) ? ny6.f("color_", p, sharedPreferences, -16776961) : gl3.y(j) ? sharedPreferences.getInt("GroupLed", -16776961) : sharedPreferences.getInt("MessagesLed", -16776961);
                                } else {
                                    i2 = i == 1 ? sharedPreferences.getInt("MessagesLed", -16776961) : i == 0 ? sharedPreferences.getInt("GroupLed", -16776961) : i == 3 ? sharedPreferences.getInt("StoriesLed", -16776961) : (i == 5 || i == 4) ? sharedPreferences.getInt("ReactionsLed", -16776961) : sharedPreferences.getInt("ChannelLed", -16776961);
                                }
                                LinearLayout m = nk4.m(activity, 1);
                                String[] strArr = {on6.M0(2131751971, null), on6.M0(2131751976, null), on6.M0(2131751965, null), on6.M0(2131751977, null), on6.M0(2131751978, null), on6.M0(2131751979, null), on6.M0(2131751967, null), on6.M0(2131751972, null), on6.M0(2131751966, null)};
                                final int[] iArr = {i2};
                                for (int i3 = 0; i3 < 9; i3++) {
                                    ji9 ji9Var = new ji9(activity, f6cVar);
                                    ji9Var.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
                                    ji9Var.setTag(Integer.valueOf(i3));
                                    int i4 = h3c.e[i3];
                                    ji9Var.a(i4, i4);
                                    ji9Var.b(strArr[i3], i2 == h3c.f[i3]);
                                    m.addView(ji9Var);
                                    ji9Var.setOnClickListener(new ig(m, iArr));
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, activity);
                                String M0 = on6.M0(2131748671, null);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.V = M0;
                                alertDialog$Builder.n(m);
                                alertDialog$Builder.j(on6.M0(2131745148, null), new wd() { // from class: jg
                                    @Override // wd
                                    public final void p(ee eeVar2, int i5) {
                                        SharedPreferences.Editor edit = ep7.s1(ztc.w0).c4.edit();
                                        long j3 = j;
                                        int[] iArr2 = iArr;
                                        if (j3 != 0) {
                                            edit.putInt(y40.i("color_", p), iArr2[0]);
                                            t38.n(ztc.w0).f(j3, j2);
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
                                            t38.n(ztc.w0).g(i6);
                                        }
                                        edit.commit();
                                        runnable.run();
                                    }
                                });
                                alertDialog$Builder.h(on6.M0(2131748670, null), new gg(j, i, (Object) runnable, (byte) 1));
                                if (j != 0) {
                                    alertDialog$Builder.g(on6.M0(2131751559, null), new n(p, runnable, (byte) 5));
                                }
                                return eeVar;
                            }

                            public static void t0(String str, e eVar) {
                                if (str == null) {
                                    return;
                                }
                                Toast.makeText((eVar == null || eVar.getParentActivity() == null) ? a.b : eVar.getParentActivity(), str, 1).show();
                            }

                            public static void u(e eVar, String str, String str2, String str3) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = on6.M0(2131751747, null);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.V = M0;
                                eeVar.X = on6.a0("ContactNotRegistered", null, 2131751748, gz2.m(0, str, str2));
                                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                alertDialog$Builder.j(on6.M0(2131748859, null), new vf((byte) 0, str3, eVar));
                                eVar.showDialog(eeVar);
                            }

                            public static ee u0(Context context, String str, boolean z) {
                                if (context == null || str == null) {
                                    return null;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                String M0 = on6.M0(R.string.AppName, null);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.V = M0;
                                eeVar.X = str;
                                alertDialog$Builder.j(on6.M0(2131747437, null), null);
                                if (z) {
                                    alertDialog$Builder.g(on6.M0(2131743343, null), new lh(context, (byte) 1));
                                }
                                return alertDialog$Builder.o();
                            }

                            public static AlertDialog$Builder v(Activity activity, final lr7 lr7Var) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                int i = j6c.F5;
                                final byte b = 0;
                                alertDialog$Builder.l(R.raw.permission_request_contacts, 72, j6c.v0(null, i, false), null);
                                alertDialog$Builder.m(i, null);
                                alertDialog$Builder.a.X = cm.V2(on6.M0(2131751733, null));
                                alertDialog$Builder.j(on6.M0(2131751732, null), new wd() { // from class: qh
                                    @Override // wd
                                    public final void p(ee eeVar, int i2) {
                                        byte b2 = b;
                                        lr7 lr7Var2 = lr7Var;
                                        switch (b2) {
                                            case 0:
                                                lr7Var2.a(1);
                                                break;
                                            default:
                                                lr7Var2.a(0);
                                                break;
                                        }
                                    }
                                });
                                final byte b2 = 1;
                                alertDialog$Builder.g(on6.M0(2131751731, null), new wd() { // from class: qh
                                    @Override // wd
                                    public final void p(ee eeVar, int i2) {
                                        byte b22 = b2;
                                        lr7 lr7Var2 = lr7Var;
                                        switch (b22) {
                                            case 0:
                                                lr7Var2.a(1);
                                                break;
                                            default:
                                                lr7Var2.a(0);
                                                break;
                                        }
                                    }
                                });
                                return alertDialog$Builder;
                            }

                            public static void v0(s48 s48Var, s48 s48Var2, s48 s48Var3) {
                                Calendar calendar = Calendar.getInstance();
                                calendar.set(2, s48Var2.getValue());
                                calendar.set(1, s48Var3.getValue());
                                s48Var.setMinValue(1);
                                s48Var.setMaxValue(calendar.getActualMaximum(5));
                            }

                            public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, xf xfVar) {
                                if (context == null) {
                                    return null;
                                }
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                final s48 s48Var = new s48(context, null);
                                final s48 s48Var2 = new s48(context, null);
                                final s48 s48Var3 = new s48(context, null);
                                linearLayout.addView(s48Var2, zdf.l(0.3f, 0, -2));
                                final byte b = 0;
                                s48Var2.setOnScrollListener(new p48() { // from class: lg
                                    @Override // p48
                                    public final void b(int i7) {
                                        byte b2 = b;
                                        s48 s48Var4 = s48Var3;
                                        s48 s48Var5 = s48Var;
                                        s48 s48Var6 = s48Var2;
                                        boolean z2 = z;
                                        switch (b2) {
                                            case 0:
                                                if (z2 && i7 == 0) {
                                                    ek.d(s48Var6, s48Var5, s48Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i7 == 0) {
                                                    ek.d(s48Var6, s48Var5, s48Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i7 == 0) {
                                                    ek.d(s48Var6, s48Var5, s48Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                s48Var.setMinValue(0);
                                s48Var.setMaxValue(11);
                                linearLayout.addView(s48Var, zdf.l(0.3f, 0, -2));
                                s48Var.setFormatter(new pd3((byte) 23));
                                s48Var.setOnValueChangedListener(new mg(s48Var2, s48Var, s48Var3, (byte) 0));
                                final byte b2 = 1;
                                s48Var.setOnScrollListener(new p48() { // from class: lg
                                    @Override // p48
                                    public final void b(int i7) {
                                        byte b22 = b2;
                                        s48 s48Var4 = s48Var3;
                                        s48 s48Var5 = s48Var;
                                        s48 s48Var6 = s48Var2;
                                        boolean z2 = z;
                                        switch (b22) {
                                            case 0:
                                                if (z2 && i7 == 0) {
                                                    ek.d(s48Var6, s48Var5, s48Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i7 == 0) {
                                                    ek.d(s48Var6, s48Var5, s48Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i7 == 0) {
                                                    ek.d(s48Var6, s48Var5, s48Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i7 = calendar.get(1);
                                s48Var3.setMinValue(i + i7);
                                s48Var3.setMaxValue(i2 + i7);
                                s48Var3.setValue(i7 + i3);
                                linearLayout.addView(s48Var3, zdf.l(0.4f, 0, -2));
                                s48Var3.setOnValueChangedListener(new mg(s48Var2, s48Var, s48Var3, (byte) 1));
                                final byte b3 = 2;
                                s48Var3.setOnScrollListener(new p48() { // from class: lg
                                    @Override // p48
                                    public final void b(int i72) {
                                        byte b22 = b3;
                                        s48 s48Var4 = s48Var3;
                                        s48 s48Var5 = s48Var;
                                        s48 s48Var6 = s48Var2;
                                        boolean z2 = z;
                                        switch (b22) {
                                            case 0:
                                                if (z2 && i72 == 0) {
                                                    ek.d(s48Var6, s48Var5, s48Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i72 == 0) {
                                                    ek.d(s48Var6, s48Var5, s48Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i72 == 0) {
                                                    ek.d(s48Var6, s48Var5, s48Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                v0(s48Var2, s48Var, s48Var3);
                                if (z) {
                                    d(s48Var2, s48Var, s48Var3);
                                }
                                if (i4 != -1) {
                                    s48Var2.setValue(i4);
                                    s48Var.setValue(i5);
                                    s48Var3.setValue(i6);
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                alertDialog$Builder.a.V = str;
                                alertDialog$Builder.n(linearLayout);
                                alertDialog$Builder.j(on6.M0(2131745148, null), new ng(z, s48Var2, s48Var, s48Var3, xfVar));
                                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                return alertDialog$Builder;
                            }

                            public static void x(Context context, String str, String str2, long j, ck ckVar) {
                                Object obj;
                                int i;
                                if (context == null) {
                                    return;
                                }
                                int v0 = j6c.v0(null, j6c.d5, false);
                                int v02 = j6c.v0(null, j6c.b5, false);
                                j6c.v0(null, j6c.sj, false);
                                j6c.v0(null, j6c.wj, false);
                                j6c.v0(null, j6c.y8, false);
                                j6c.v0(null, j6c.A8, false);
                                j6c.v0(null, j6c.c6, false);
                                int v03 = j6c.v0(null, j6c.Bi, false);
                                int v04 = j6c.v0(null, j6c.xi, false);
                                int v05 = j6c.v0(null, j6c.zi, false);
                                sud sudVar = new sud(context, (f6c) null);
                                Object obj2 = sudVar.b;
                                ((jz0) obj2).x0 = false;
                                s48 s48Var = new s48(context, null);
                                s48Var.setTextColor(v0);
                                s48Var.setTextOffset(cm.M(10.0f));
                                s48Var.setItemCount(5);
                                aj ajVar = new aj(context, null);
                                ajVar.setItemCount(5);
                                ajVar.setTextColor(v0);
                                ajVar.setTextOffset(-cm.M(10.0f));
                                cj cjVar = new cj(context, null);
                                cjVar.setItemCount(5);
                                cjVar.setTextColor(v0);
                                cjVar.setTextOffset(-cm.M(34.0f));
                                vi viVar = new vi(context, s48Var, ajVar, cjVar, (byte) 2);
                                viVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                viVar.addView(frameLayout, zdf.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(str);
                                textView.setTextColor(v0);
                                textView.setTextSize(1, 20.0f);
                                textView.setTypeface(cm.o());
                                frameLayout.addView(textView, zdf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new s8((byte) 4));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                viVar.addView(linearLayout, zdf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                Calendar calendar = Calendar.getInstance();
                                ac acVar = new ac(context, (byte) 2);
                                linearLayout.addView(s48Var, zdf.l(0.5f, 0, v18.s4));
                                s48Var.setMinValue(0);
                                s48Var.setMaxValue(365);
                                s48Var.setWrapSelectorWheel(false);
                                s48Var.setFormatter(new pd3((byte) 26));
                                df dfVar = new df((Object) s48Var, (Object) ajVar, (Object) cjVar, (byte) 1);
                                s48Var.setOnValueChangedListener(dfVar);
                                ajVar.setMinValue(0);
                                ajVar.setMaxValue(23);
                                linearLayout.addView(ajVar, zdf.l(0.2f, 0, v18.s4));
                                ajVar.setFormatter(new pd3((byte) 27));
                                ajVar.setOnValueChangedListener(dfVar);
                                cjVar.setMinValue(0);
                                cjVar.setMaxValue(59);
                                cjVar.setValue(0);
                                cjVar.setFormatter(new pd3((byte) 28));
                                linearLayout.addView(cjVar, zdf.l(0.3f, 0, v18.s4));
                                cjVar.setOnValueChangedListener(dfVar);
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
                                        cjVar.setValue(calendar.get(12));
                                        ajVar.setValue(calendar.get(11));
                                        s48Var.setValue(timeInMillis);
                                    }
                                }
                                g(null, null, 0L, 0L, 0, s48Var, ajVar, cjVar);
                                acVar.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
                                acVar.setGravity(17);
                                acVar.setTextColor(v03);
                                acVar.setTextSize(1, 14.0f);
                                acVar.setTypeface(cm.o());
                                int M = cm.M(8.0f);
                                acVar.setBackgroundDrawable(j6c.g0(M, M, M, M, i, v05, v05));
                                acVar.setText(str2);
                                viVar.addView(acVar, zdf.t(-1, 48, 83, 16, 15, 16, 16));
                                acVar.setOnClickListener(new sg(s48Var, ajVar, cjVar, calendar, ckVar, sudVar, (byte) 0));
                                jz0 jz0Var = (jz0) obj;
                                jz0Var.Q = viVar;
                                jz0Var.show();
                                jz0Var.n0(v02);
                                jz0Var.E(v02);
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
                            /* JADX WARN: Type inference failed for: r8v32, types: [f6c, java.lang.String, wd] */
                            /* JADX WARN: Type inference failed for: r8v34 */
                            /* JADX WARN: Type inference failed for: r8v57 */
                            /* JADX WARN: Type inference failed for: r8v58 */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void y(final e eVar, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final TLRPC.ChatFull chatFull, final long j, final ug7 ug7Var, final SparseArray[] sparseArrayArr, final pg7 pg7Var, final int i, final int i2, TLRPC.ChannelParticipant[] channelParticipantArr, final Runnable runnable, final ko1 ko1Var, final f6c f6cVar) {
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
                                ee eeVar;
                                int i6;
                                boolean z9;
                                boolean z10;
                                boolean z11;
                                gk2 gk2Var;
                                String str;
                                int i7;
                                int i8;
                                TLRPC.MessageAction messageAction;
                                final boolean z12;
                                ee eeVar2;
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
                                ug7 ug7Var2 = ug7Var;
                                boolean z15 = i2 == 1;
                                boolean z16 = i2 == 3;
                                if (eVar == null) {
                                    return;
                                }
                                if ((user == null && chat == null && encryptedChat == null) || (parentActivity = eVar.getParentActivity()) == null) {
                                    return;
                                }
                                final int currentAccount = eVar.getCurrentAccount();
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, f6cVar, parentActivity);
                                float f = ko1Var != null ? 0.5f : 0.6f;
                                ee eeVar3 = alertDialog$Builder2.a;
                                eeVar3.R0 = f;
                                int size = pg7Var != null ? pg7Var.d.size() : ug7Var2 != null ? 1 : sparseArrayArr[1].size() + sparseArrayArr[0].size();
                                if (encryptedChat != null) {
                                    z = z16;
                                    j2 = gl3.E(encryptedChat.id);
                                } else {
                                    z = z16;
                                    j2 = user != null ? user.id : -chat.id;
                                }
                                if (z15) {
                                    if (ug7Var2 == null || (message = ug7Var2.k) == null || (i14 = message.schedule_repeat_period) <= 0) {
                                        if (pg7Var != null) {
                                            ArrayList arrayList = pg7Var.d;
                                            if (!arrayList.isEmpty() && arrayList.get(0) != null && ((ug7) arrayList.get(0)).k != null && ((ug7) arrayList.get(0)).k.schedule_repeat_period > 0) {
                                                int i15 = ((ug7) arrayList.get(0)).k.date;
                                                i13 = ((ug7) arrayList.get(0)).k.schedule_repeat_period;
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
                                        String a0 = on6.a0(null, null, 2131748199, Integer.valueOf(i13));
                                        if (i13 == 31536000) {
                                            a0 = on6.M0(2131748195, null);
                                        } else if (i13 >= 2592000) {
                                            a0 = on6.G(i13 / 2592000, "MessageScheduledRepeatDeletePostponeMonths", new Object[0]);
                                        } else if (i13 >= 604800) {
                                            a0 = on6.G(i13 / 604800, "MessageScheduledRepeatDeletePostponeWeeks", new Object[0]);
                                        } else if (i13 >= 86400) {
                                            a0 = on6.G(i13 / 86400, "MessageScheduledRepeatDeletePostponeDays", new Object[0]);
                                        }
                                        String str4 = a0;
                                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, f6cVar, parentActivity);
                                        String M0 = on6.M0(2131748193, null);
                                        ee eeVar4 = alertDialog$Builder3.a;
                                        eeVar4.V = M0;
                                        eeVar4.X = on6.M0(2131748194, null);
                                        final int i16 = i12;
                                        alertDialog$Builder3.g(str4, new wd() { // from class: uh
                                            @Override // wd
                                            public final void p(ee eeVar5, int i17) {
                                                pg7 pg7Var2 = pg7.this;
                                                int i18 = currentAccount;
                                                e eVar2 = eVar;
                                                int i19 = i16;
                                                int i20 = i13;
                                                if (pg7Var2 != null) {
                                                    ArrayList arrayList2 = pg7Var2.d;
                                                    if (!arrayList2.isEmpty()) {
                                                        noa.B(i18).t((ug7) arrayList2.get(0), eVar2, i19 + i20, i20);
                                                        return;
                                                    }
                                                }
                                                noa.B(i18).t(ug7Var, eVar2, i19 + i20, i20);
                                            }
                                        });
                                        final long j3 = j2;
                                        final boolean z17 = z;
                                        alertDialog$Builder3.h(on6.M0(2131748206, null), new wd() { // from class: yh
                                            @Override // wd
                                            public final void p(ee eeVar5, int i17) {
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
                                                long e = z18 ? ztc.h(i20).e() : j3;
                                                ug7 ug7Var3 = ug7Var;
                                                TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                long j6 = j;
                                                int i21 = i;
                                                int i22 = i2;
                                                ArrayList arrayList5 = null;
                                                if (ug7Var3 != null) {
                                                    ArrayList arrayList6 = new ArrayList();
                                                    pg7 pg7Var2 = pg7Var;
                                                    if (pg7Var2 != null) {
                                                        ArrayList arrayList7 = pg7Var2.d;
                                                        int i23 = 0;
                                                        while (i23 < arrayList7.size()) {
                                                            ug7 ug7Var4 = (ug7) arrayList7.get(i23);
                                                            arrayList6.add(Integer.valueOf(ug7Var4.f1()));
                                                            if (encryptedChat2 != null) {
                                                                arrayList4 = arrayList6;
                                                                if (ug7Var4.k.random_id == 0 || ug7Var4.D == 10) {
                                                                    i19 = i20;
                                                                    j5 = e;
                                                                } else {
                                                                    if (arrayList5 == null) {
                                                                        arrayList5 = new ArrayList();
                                                                    }
                                                                    ArrayList arrayList8 = arrayList5;
                                                                    i19 = i20;
                                                                    j5 = e;
                                                                    arrayList8.add(Long.valueOf(ug7Var4.k.random_id));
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
                                                        arrayList6.add(Integer.valueOf(ug7Var3.f1()));
                                                        if (encryptedChat2 != null && ug7Var3.k.random_id != 0 && ug7Var3.D != 10) {
                                                            ArrayList arrayList9 = new ArrayList();
                                                            arrayList9.add(Long.valueOf(ug7Var3.k.random_id));
                                                            arrayList3 = arrayList9;
                                                            ep7.s1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = ug7Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
                                                        }
                                                    }
                                                    arrayList3 = arrayList5;
                                                    ep7.s1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = ug7Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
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
                                                                ug7 ug7Var5 = (ug7) sparseArrayArr2[i24].valueAt(i26);
                                                                long j8 = ug7Var5.k.random_id;
                                                                if (j8 != 0 && ug7Var5.D != 10) {
                                                                    arrayList11.add(Long.valueOf(j8));
                                                                }
                                                            }
                                                            arrayList2 = arrayList11;
                                                        } else {
                                                            arrayList2 = null;
                                                        }
                                                        ep7.s1(i20).X(arrayList10, arrayList2, encryptedChat2, (i24 != 1 || j6 == 0) ? j7 : j6, i21, true, i22);
                                                        sparseArrayArr2[i24].clear();
                                                        i24--;
                                                    }
                                                }
                                                runnable.run();
                                            }
                                        });
                                        alertDialog$Builder3.j(on6.M0(2131752564, null), null);
                                        alertDialog$Builder3.c(-2);
                                        alertDialog$Builder3.c(-3);
                                        final byte b = 2;
                                        eeVar4.R = new DialogInterface.OnDismissListener() { // from class: vh
                                            @Override // android.content.DialogInterface.OnDismissListener
                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                byte b2 = b;
                                                ko1 ko1Var2 = ko1Var;
                                                switch (b2) {
                                                    case 0:
                                                        ko1Var2.run();
                                                        break;
                                                    case 1:
                                                        if (ko1Var2 != null) {
                                                            ko1Var2.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (ko1Var2 != null) {
                                                            ko1Var2.run();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        };
                                        alertDialog$Builder3.o();
                                        return;
                                    }
                                    ug7Var2 = ug7Var;
                                }
                                final ko1 ko1Var2 = ko1Var;
                                final int i17 = currentAccount;
                                int currentTime = ConnectionsManager.getInstance(i17).getCurrentTime();
                                ep7.s1(i17).q4.h.g(TimeUnit.SECONDS);
                                if (ug7Var2 != null) {
                                    z3 = !ug7Var2.Y2() || Math.abs(currentTime - ug7Var2.k.date) > 86400;
                                    if (ug7Var2.U3()) {
                                        TLRPC.Message message2 = ug7Var2.k;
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
                                                ug7 ug7Var3 = (ug7) sparseArrayArr[i3].valueAt(i19);
                                                if (ug7Var3.Y2()) {
                                                    i4 = i19;
                                                } else {
                                                    i4 = i19;
                                                }
                                                z18 = true;
                                                if (ug7Var3.U3()) {
                                                    TLRPC.Message message3 = ug7Var3.k;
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
                                if (pg7Var != null) {
                                    ArrayList arrayList2 = pg7Var.d;
                                    z6 = z4;
                                    z5 = z3;
                                    int i20 = 0;
                                    while (i20 < arrayList2.size()) {
                                        ug7 ug7Var4 = (ug7) arrayList2.get(i20);
                                        if (ug7Var4.U3()) {
                                            TLRPC.Message message4 = ug7Var4.k;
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
                                boolean z20 = user != null && ep7.s1(i17).a3;
                                int i21 = user != null ? ep7.s1(i17).Z2 : ep7.s1(i17).Y2;
                                if (encryptedChat == null && user != null && z20) {
                                    z7 = z20;
                                    if (i21 == Integer.MAX_VALUE) {
                                        z8 = true;
                                        if (chat != null || !chat.megagroup || z15 || z) {
                                            i5 = i17;
                                            if (!z15 || z || dg2.T(chat) || encryptedChat != null) {
                                                eeVar = eeVar3;
                                                i6 = 0;
                                                z9 = false;
                                            } else {
                                                if ((user == null || user.id == ztc.h(i5).e() || (user.bot && !user.support)) && chat == null) {
                                                    i6 = 0;
                                                    z11 = false;
                                                } else if (ug7Var2 != null) {
                                                    i6 = (ug7Var2.r4() || !((messageAction = ug7Var2.k.action) == null || (messageAction instanceof TLRPC.TL_messageActionEmpty) || (messageAction instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction instanceof TLRPC.TL_messageActionPinMessage) || (messageAction instanceof TLRPC.TL_messageActionGeoProximityReached) || (messageAction instanceof TLRPC.TL_messageActionSetChatTheme)) || (!(ug7Var2.S3() || z7 || dg2.N(chat)) || currentTime - ug7Var2.k.date > i21)) ? 0 : 1;
                                                    z11 = !ug7Var2.S3();
                                                } else {
                                                    int i22 = 1;
                                                    z11 = false;
                                                    int i23 = 0;
                                                    while (i22 >= 0) {
                                                        int i24 = 0;
                                                        while (true) {
                                                            i8 = i22;
                                                            if (i24 < sparseArrayArr[i22].size()) {
                                                                ug7 ug7Var5 = (ug7) sparseArrayArr[i8].valueAt(i24);
                                                                int i25 = i24;
                                                                TLRPC.MessageAction messageAction3 = ug7Var5.k.action;
                                                                boolean z21 = z11;
                                                                if ((messageAction3 == null || (messageAction3 instanceof TLRPC.TL_messageActionEmpty) || (messageAction3 instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction3 instanceof TLRPC.TL_messageActionPinMessage) || (messageAction3 instanceof TLRPC.TL_messageActionGeoProximityReached)) && ((ug7Var5.S3() || z7 || (chat != null && dg2.w(2, chat))) && currentTime - ug7Var5.k.date <= i21)) {
                                                                    i23++;
                                                                    if (!z21 && !ug7Var5.S3()) {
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
                                                if (i6 <= 0 || !z5 || (user != null && muc.z(user))) {
                                                    eeVar = eeVar3;
                                                    z9 = z11;
                                                } else {
                                                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                                                    gk2 gk2Var2 = new gk2(1, f6cVar, parentActivity);
                                                    gk2Var2.setBackgroundDrawable(j6c.K0(false));
                                                    if (z8) {
                                                        gk2Var = gk2Var2;
                                                        gk2Var.e(on6.a0("DeleteMessagesOptionAlso", null, 2131751484, muc.k(user, true)), "", false, false, false);
                                                    } else {
                                                        gk2Var = gk2Var2;
                                                        if (chat == null) {
                                                            str = null;
                                                            i7 = 2131751485;
                                                        } else if (z11 || i6 == size) {
                                                            gk2Var.e(on6.M0(2131751499, null), "", false, false, false);
                                                        } else {
                                                            i7 = 2131751485;
                                                            str = null;
                                                        }
                                                        gk2Var.e(on6.M0(i7, str), "", false, false, false);
                                                    }
                                                    gk2 gk2Var3 = gk2Var;
                                                    gk2Var3.setPadding(on6.a0 ? cm.M(16.0f) : cm.M(8.0f), 0, on6.a0 ? cm.M(8.0f) : cm.M(16.0f), 0);
                                                    frameLayout.addView(gk2Var3, zdf.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                    gk2Var3.setOnClickListener(new ye(zArr, (byte) 4));
                                                    alertDialog$Builder2.n(frameLayout);
                                                    eeVar3.K = (byte) 9;
                                                    eeVar = eeVar3;
                                                    z9 = z11;
                                                    z10 = true;
                                                }
                                            }
                                            z10 = false;
                                        } else {
                                            ArrayList arrayList3 = new ArrayList();
                                            if (ug7Var2 != null) {
                                                TLRPC.MessageAction messageAction4 = ug7Var2.k.action;
                                                if (messageAction4 == null || (messageAction4 instanceof TLRPC.TL_messageActionEmpty) || (messageAction4 instanceof TLRPC.TL_messageActionChatDeleteUser) || (messageAction4 instanceof TLRPC.TL_messageActionChatJoinedByLink) || (messageAction4 instanceof TLRPC.TL_messageActionChatAddUser)) {
                                                    if (pg7Var != null) {
                                                        arrayList3.addAll(pg7Var.d);
                                                    } else {
                                                        arrayList3.add(ug7Var2);
                                                    }
                                                }
                                                i9 = (!ug7Var2.r4() && ug7.B0(ug7Var2.k) == j && ((messageAction2 = ug7Var2.k.action) == null || (messageAction2 instanceof TLRPC.TL_messageActionEmpty)) && ug7Var2.S3() && currentTime - ug7Var2.k.date <= i21) ? 1 : 0;
                                            } else {
                                                int i26 = 1;
                                                int i27 = 0;
                                                while (i26 >= 0) {
                                                    int i28 = i27;
                                                    int i29 = 0;
                                                    while (i29 < sparseArrayArr[i26].size()) {
                                                        ug7 ug7Var6 = (ug7) sparseArrayArr[i26].valueAt(i29);
                                                        int i30 = i29;
                                                        if (i26 == 1 && ug7Var6.S3()) {
                                                            TLRPC.Message message5 = ug7Var6.k;
                                                            i10 = i26;
                                                            if (message5.action == null && currentTime - message5.date <= i21) {
                                                                i28++;
                                                            }
                                                        } else {
                                                            i10 = i26;
                                                        }
                                                        arrayList3.add(ug7Var6);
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
                                            ArrayList arrayList4 = (ArrayList) Collection.-EL.stream(arrayList3).filter(new zh(b2)).mapToLong(new ai(b2)).distinct().mapToObj(new LongFunction() { // from class: bi
                                                @Override // java.util.function.LongFunction
                                                public final Object apply(long j4) {
                                                    int i32 = i17;
                                                    return j4 > 0 ? ep7.s1(i32).X1(Long.valueOf(j4)) : ep7.s1(i32).M0(Long.valueOf(-j4));
                                                }
                                            }).filter(new zh((byte) 1)).filter(new ci((byte) 0, ztc.h(i17).e())).collect(Collectors.toCollection(new co1((byte) 0)));
                                            if (!arrayList4.isEmpty()) {
                                                if (channelParticipantArr != null) {
                                                    wj3 wj3Var = new wj3(eVar, chat, arrayList3, arrayList4, channelParticipantArr, j, i, i2, false, runnable);
                                                    if (ko1Var2 != null) {
                                                        final byte b3 = 0;
                                                        wj3Var.J0 = new DialogInterface.OnDismissListener() { // from class: vh
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b22 = b3;
                                                                ko1 ko1Var22 = ko1Var2;
                                                                switch (b22) {
                                                                    case 0:
                                                                        ko1Var22.run();
                                                                        break;
                                                                    case 1:
                                                                        if (ko1Var22 != null) {
                                                                            ko1Var22.run();
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        if (ko1Var22 != null) {
                                                                            ko1Var22.run();
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                    }
                                                    wj3Var.show();
                                                    return;
                                                }
                                                final ee[] eeVarArr = {new ee(3, null, parentActivity)};
                                                final int size2 = arrayList4.size();
                                                final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[size2];
                                                int[] iArr = new int[size2];
                                                int[] iArr2 = new int[1];
                                                final int i32 = 0;
                                                while (i32 < size2) {
                                                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                                                    tL_channels_getParticipant.channel = ep7.i1(chat);
                                                    tL_channels_getParticipant.participant = ep7.k1((TLObject) arrayList4.get(i32));
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i17);
                                                    ArrayList arrayList5 = arrayList4;
                                                    final int[] iArr3 = iArr2;
                                                    final int[] iArr4 = iArr;
                                                    final ko1 ko1Var3 = ko1Var2;
                                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: di
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            final int[] iArr5 = iArr3;
                                                            final int[] iArr6 = iArr4;
                                                            final int i33 = i32;
                                                            final TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                                            final int i34 = size2;
                                                            final ee[] eeVarArr2 = eeVarArr;
                                                            final e eVar2 = eVar;
                                                            final TLRPC.User user2 = user;
                                                            final TLRPC.Chat chat2 = chat;
                                                            final TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                            final TLRPC.ChatFull chatFull2 = chatFull;
                                                            final long j4 = j;
                                                            final ug7 ug7Var7 = ug7Var;
                                                            final SparseArray[] sparseArrayArr2 = sparseArrayArr;
                                                            final pg7 pg7Var2 = pg7Var;
                                                            final int i35 = i;
                                                            final int i36 = i2;
                                                            final Runnable runnable2 = runnable;
                                                            final ko1 ko1Var4 = ko1Var3;
                                                            final f6c f6cVar2 = f6cVar;
                                                            cm.f3(new Runnable() { // from class: lf
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    ee[] eeVarArr3 = eeVarArr2;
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
                                                                            eeVarArr3[0].dismiss();
                                                                        } catch (Throwable unused) {
                                                                        }
                                                                        eeVarArr3[0] = null;
                                                                        ek.y(eVar2, user2, chat2, encryptedChat2, chatFull2, j4, ug7Var7, sparseArrayArr2, pg7Var2, i35, i36, channelParticipantArr4, runnable2, ko1Var4, f6cVar2);
                                                                    }
                                                                }
                                                            });
                                                        }
                                                    };
                                                    int i33 = i32;
                                                    iArr4[i33] = connectionsManager.sendRequest(tL_channels_getParticipant, requestDelegate);
                                                    ko1Var2 = ko1Var;
                                                    size2 = size2;
                                                    iArr = iArr4;
                                                    iArr2 = iArr3;
                                                    i32 = i33 + 1;
                                                    i17 = i17;
                                                    arrayList4 = arrayList5;
                                                }
                                                cm.g3(new tj7((Object) eeVarArr, (Object) iArr, i17, (Object) ko1Var, (Object) eVar, (byte) 3), 1000L);
                                                return;
                                            }
                                            i5 = i17;
                                            if (i31 <= 0 || !z5) {
                                                z14 = false;
                                            } else {
                                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                                gk2 gk2Var4 = new gk2(1, f6cVar, parentActivity);
                                                gk2Var4.setBackgroundDrawable(j6c.K0(false));
                                                gk2Var4.e(on6.M0(2131751485, null), "", false, false, false);
                                                gk2Var4.setPadding(on6.a0 ? cm.M(16.0f) : cm.M(8.0f), 0, on6.a0 ? cm.M(8.0f) : cm.M(16.0f), 0);
                                                frameLayout2.addView(gk2Var4, zdf.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                gk2Var4.setOnClickListener(new ye(zArr, (byte) 3));
                                                alertDialog$Builder2.n(frameLayout2);
                                                eeVar3.K = (byte) 9;
                                                z14 = true;
                                            }
                                            eeVar = eeVar3;
                                            z10 = z14;
                                            i6 = i31;
                                            z9 = false;
                                        }
                                        ee eeVar5 = eeVar;
                                        int i34 = i6;
                                        final long j4 = j2;
                                        int i35 = size;
                                        boolean z22 = z2;
                                        z12 = z;
                                        final int i36 = i5;
                                        final byte b4 = 1;
                                        wd wdVar = new wd() { // from class: xh
                                            /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                            /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                            /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                            /* JADX WARN: Type inference failed for: r3v13 */
                                            /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                            /* JADX WARN: Type inference failed for: r3v15 */
                                            @Override // wd
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                            */
                                            public final void p(ee eeVar6, int i37) {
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
                                                long e = z23 ? ztc.h(i41).e() : j4;
                                                ug7 ug7Var7 = ug7Var;
                                                TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                long j9 = j;
                                                int i42 = i;
                                                boolean[] zArr2 = zArr;
                                                int i43 = i2;
                                                ArrayList arrayList9 = null;
                                                if (ug7Var7 != null) {
                                                    ArrayList arrayList10 = new ArrayList();
                                                    ArrayList arrayList11 = new ArrayList();
                                                    pg7 pg7Var2 = pg7Var;
                                                    if (pg7Var2 != null) {
                                                        ArrayList arrayList12 = pg7Var2.d;
                                                        c = 0;
                                                        int i44 = 0;
                                                        while (i44 < arrayList12.size()) {
                                                            ug7 ug7Var8 = (ug7) arrayList12.get(i44);
                                                            int i45 = i41;
                                                            if (ug7.h3(ug7Var8.k)) {
                                                                arrayList10.add(ug7Var8);
                                                            } else {
                                                                arrayList11.add(Integer.valueOf(ug7Var8.f1()));
                                                                if (encryptedChat2 != null) {
                                                                    j8 = e;
                                                                    if (ug7Var8.k.random_id != 0 && ug7Var8.D != 10) {
                                                                        if (arrayList9 == null) {
                                                                            arrayList9 = new ArrayList();
                                                                        }
                                                                        ArrayList arrayList13 = arrayList9;
                                                                        arrayList13.add(Long.valueOf(ug7Var8.k.random_id));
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
                                                        if (ug7.h3(ug7Var7.k)) {
                                                            arrayList10.add(ug7Var7);
                                                        } else {
                                                            arrayList11.add(Integer.valueOf(ug7Var7.f1()));
                                                            if (encryptedChat2 != null && ug7Var7.k.random_id != 0 && ug7Var7.D != 10) {
                                                                ArrayList arrayList14 = new ArrayList();
                                                                arrayList14.add(Long.valueOf(ug7Var7.k.random_id));
                                                                arrayList7 = arrayList14;
                                                                long j10 = (j9 == 0 && (peer = ug7Var7.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j5;
                                                                if (arrayList11.isEmpty()) {
                                                                    r3 = c;
                                                                    arrayList8 = arrayList10;
                                                                    j6 = j10;
                                                                    i39 = 1;
                                                                    ep7.s1(i38).X(arrayList11, arrayList7, encryptedChat2, j6, i42, zArr2[c], i43);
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
                                                                    ug7 ug7Var9 = (ug7) obj;
                                                                    ep7 s1 = ep7.s1(i38);
                                                                    ArrayList arrayList15 = new ArrayList();
                                                                    arrayList15.add(Integer.valueOf(ug7Var9.f1()));
                                                                    if (j6 == 0 || !gl3.y(j6)) {
                                                                        j7 = 0;
                                                                    } else {
                                                                        TLRPC.Chat M02 = s1.M0(Long.valueOf(-j6));
                                                                        j7 = dg2.T(M02) ? M02.id : 0L;
                                                                    }
                                                                    s1.t3(arrayList15, j6);
                                                                    sr7 messagesStorage = s1.getMessagesStorage();
                                                                    int Q0 = ug7Var9.Q0();
                                                                    messagesStorage.getClass();
                                                                    cu6 cu6Var = new cu6(i39);
                                                                    ArrayList arrayList16 = new ArrayList(i39);
                                                                    arrayList16.add(Integer.valueOf(Q0));
                                                                    cu6Var.k(j6, arrayList16);
                                                                    messagesStorage.J(new hm7((Object) messagesStorage, (Object) cu6Var, (boolean) r3, (byte) 2));
                                                                    s1.getMessagesStorage().S0(j6, arrayList15, true, true, ug7.i5(ug7Var9.k) ? 9 : r3, i42);
                                                                    s1.getMessagesStorage().W1(j6, j7, arrayList15, null);
                                                                    v18 notificationCenter = s1.getNotificationCenter();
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
                                                                    notificationCenter.k(v18.v, objArr);
                                                                    if (!ug7.i5(ug7Var9.k) || ug7Var9.g5()) {
                                                                        TL_ephemeral.TL_deleteMessage tL_deleteMessage = new TL_ephemeral.TL_deleteMessage();
                                                                        tL_deleteMessage.peer = s1.j1(ug7.B0(ug7Var9.k));
                                                                        TLRPC.Message message6 = ug7Var9.k;
                                                                        tL_deleteMessage.receiver_id = s1.o1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                        tL_deleteMessage.id = ug7Var9.Q0();
                                                                        s1.getConnectionsManager().sendRequestTyped(tL_deleteMessage, new or0(r3));
                                                                    } else {
                                                                        TL_ephemeral.TL_deleteWelcomeMessage tL_deleteWelcomeMessage = new TL_ephemeral.TL_deleteWelcomeMessage();
                                                                        tL_deleteWelcomeMessage.peer = s1.j1(ug7.B0(ug7Var9.k));
                                                                        tL_deleteWelcomeMessage.id = ug7Var9.Q0();
                                                                        s1.getConnectionsManager().sendRequestTyped(tL_deleteWelcomeMessage, new or0(r3));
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
                                                                ug7 ug7Var10 = (ug7) sparseArrayArr2[i47].valueAt(i49);
                                                                int i50 = i46;
                                                                long j12 = ug7Var10.k.random_id;
                                                                if (j12 != 0 && ug7Var10.D != 10) {
                                                                    arrayList6.add(Long.valueOf(j12));
                                                                }
                                                                i49++;
                                                                i46 = i50;
                                                            }
                                                        } else {
                                                            arrayList6 = null;
                                                        }
                                                        int i51 = i46;
                                                        ep7.s1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
                                                        sparseArrayArr2[i47].clear();
                                                        i47--;
                                                        i46 = i51;
                                                    }
                                                }
                                                runnable.run();
                                            }
                                        };
                                        if (z12) {
                                            eeVar2 = eeVar5;
                                            str2 = null;
                                            if (i35 == 1) {
                                                eeVar2.V = on6.M0(2131751455, null);
                                            } else {
                                                eeVar2.V = on6.a0(null, null, 2131751478, on6.G(i35, "messages", new Object[0]));
                                            }
                                        } else if (i35 == 1) {
                                            str2 = null;
                                            eeVar2 = eeVar5;
                                            eeVar2.V = on6.M0(2131743358, null);
                                        } else {
                                            eeVar2 = eeVar5;
                                            str2 = null;
                                            eeVar2.V = on6.a0(null, null, 2131743359, on6.G(i35, "messages", new Object[0]));
                                        }
                                        if (z12) {
                                            if (chat == null || !z9) {
                                                if (!z10 || z8 || i34 == i35) {
                                                    if (chat == null || !chat.megagroup || z15) {
                                                        if (i35 == 1) {
                                                            eeVar2.X = on6.M0(2131754078, null);
                                                        } else {
                                                            eeVar2.X = on6.M0(2131754086, null);
                                                        }
                                                    } else if (i35 == 1) {
                                                        eeVar2.X = on6.M0((ug7Var == null || !ug7.h3(ug7Var.k)) ? 2131754077 : 2131754078, null);
                                                    } else {
                                                        eeVar2.X = on6.M0(2131754085, null);
                                                    }
                                                } else if (chat != null) {
                                                    eeVar2.X = on6.a0("DeleteMessagesTextGroup", null, 2131751480, on6.G(i34, "messages", new Object[0]));
                                                } else {
                                                    eeVar2.X = cm.V2(on6.a0("DeleteMessagesText", null, 2131751481, on6.G(i34, "messages", new Object[0]), muc.k(user, true)));
                                                }
                                            } else if (z10 && i34 != i35) {
                                                eeVar2.X = on6.a0(null, null, 2131751479, on6.G(i34, "messages", new Object[0]));
                                            } else if (i35 == 1) {
                                                eeVar2.X = on6.M0(2131754078, null);
                                            } else {
                                                eeVar2.X = on6.M0(2131754086, null);
                                            }
                                        } else if (i35 == 1) {
                                            eeVar2.X = on6.M0(2131754048, str2);
                                        } else {
                                            eeVar2.X = on6.M0(2131754049, str2);
                                        }
                                        if (ug7Var == null) {
                                            z13 = ug7Var.z3() && !ug7.q3(ug7Var.k);
                                            if (z13) {
                                                long j5 = ((TLRPC.TL_messageMediaGiveaway) ug7Var.k.media).until_date * 1000;
                                                str3 = on6.D0().t0().format(new Date(j5));
                                                z13 = System.currentTimeMillis() < j5;
                                            }
                                            str3 = null;
                                        } else if (i35 == 1) {
                                            boolean z23 = false;
                                            str3 = null;
                                            for (int i37 = 1; i37 >= 0; i37--) {
                                                for (int i38 = 0; i38 < sparseArrayArr[i37].size(); i38++) {
                                                    ug7 ug7Var7 = (ug7) sparseArrayArr[i37].valueAt(i38);
                                                    boolean z24 = ug7Var7.z3() && !ug7.q3(ug7Var7.k);
                                                    if (z24) {
                                                        long j6 = ((TLRPC.TL_messageMediaGiveaway) ug7Var7.k.media).until_date * 1000;
                                                        str3 = on6.D0().t0().format(new Date(j6));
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
                                                int g = (int) ep7.s1(i36).q4.h.g(timeUnit);
                                                eeVar2.V = on6.M0(2131743854, null);
                                                eeVar2.X = cm.V2(on6.a0(null, null, 2131743853, Integer.valueOf(g)));
                                                alertDialog$Builder4.j(on6.M0(2131743856, null), wdVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            } else if (!z13 || z12) {
                                                alertDialog$Builder4.j(on6.M0(z12 ? 2131745927 : 2131751557, null), wdVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            } else {
                                                eeVar2.V = on6.M0(2131753466, null);
                                                eeVar2.X = cm.V2(on6.a0(null, null, 2131753467, str3));
                                                alertDialog$Builder4.h(on6.M0(2131751557, null), wdVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            }
                                        } else {
                                            int g2 = (int) ep7.s1(i36).q4.h.g(timeUnit);
                                            r8 = 0;
                                            eeVar2.V = on6.M0(2131743857, null);
                                            eeVar2.X = cm.V2(on6.a0(null, null, 2131743855, Integer.valueOf(g2)));
                                            AlertDialog$Builder alertDialog$Builder5 = alertDialog$Builder2;
                                            alertDialog$Builder5.j(on6.M0(2131743856, null), wdVar);
                                            alertDialog$Builder = alertDialog$Builder5;
                                        }
                                        alertDialog$Builder.g(on6.M0(2131752564, r8), r8);
                                        eeVar2.R = new DialogInterface.OnDismissListener() { // from class: vh
                                            @Override // android.content.DialogInterface.OnDismissListener
                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                byte b22 = b4;
                                                ko1 ko1Var22 = ko1Var;
                                                switch (b22) {
                                                    case 0:
                                                        ko1Var22.run();
                                                        break;
                                                    case 1:
                                                        if (ko1Var22 != null) {
                                                            ko1Var22.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (ko1Var22 != null) {
                                                            ko1Var22.run();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        };
                                        eVar.showDialog(eeVar2);
                                        textView = (TextView) eeVar2.d(-1);
                                        if (textView != null) {
                                            m7c.X(textView, j6c.k7, r8);
                                        }
                                        textView2 = (TextView) eeVar2.d(-3);
                                        if (textView2 == null) {
                                            eeVar2.x0.setPadding(cm.M(12.0f), cm.M(0.0f), cm.M(8.0f), cm.M(12.0f));
                                            ((ViewGroup.MarginLayoutParams) eeVar2.x0.getLayoutParams()).topMargin = cm.M(-8.0f);
                                            m7c.X(textView2, j6c.k7, null);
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
                                eeVar = eeVar3;
                                i6 = 0;
                                z9 = false;
                                z10 = false;
                                ee eeVar52 = eeVar;
                                int i342 = i6;
                                final long j42 = j2;
                                int i352 = size;
                                boolean z222 = z2;
                                z12 = z;
                                final int i362 = i5;
                                final byte b42 = 1;
                                wd wdVar2 = new wd() { // from class: xh
                                    /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                    /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                    /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                    /* JADX WARN: Type inference failed for: r3v13 */
                                    /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                    /* JADX WARN: Type inference failed for: r3v15 */
                                    @Override // wd
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public final void p(ee eeVar6, int i372) {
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
                                        long e = z232 ? ztc.h(i41).e() : j42;
                                        ug7 ug7Var72 = ug7Var;
                                        TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                        long j9 = j;
                                        int i42 = i;
                                        boolean[] zArr2 = zArr;
                                        int i43 = i2;
                                        ArrayList arrayList9 = null;
                                        if (ug7Var72 != null) {
                                            ArrayList arrayList10 = new ArrayList();
                                            ArrayList arrayList11 = new ArrayList();
                                            pg7 pg7Var2 = pg7Var;
                                            if (pg7Var2 != null) {
                                                ArrayList arrayList12 = pg7Var2.d;
                                                c = 0;
                                                int i44 = 0;
                                                while (i44 < arrayList12.size()) {
                                                    ug7 ug7Var8 = (ug7) arrayList12.get(i44);
                                                    int i45 = i41;
                                                    if (ug7.h3(ug7Var8.k)) {
                                                        arrayList10.add(ug7Var8);
                                                    } else {
                                                        arrayList11.add(Integer.valueOf(ug7Var8.f1()));
                                                        if (encryptedChat2 != null) {
                                                            j8 = e;
                                                            if (ug7Var8.k.random_id != 0 && ug7Var8.D != 10) {
                                                                if (arrayList9 == null) {
                                                                    arrayList9 = new ArrayList();
                                                                }
                                                                ArrayList arrayList13 = arrayList9;
                                                                arrayList13.add(Long.valueOf(ug7Var8.k.random_id));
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
                                                if (ug7.h3(ug7Var72.k)) {
                                                    arrayList10.add(ug7Var72);
                                                } else {
                                                    arrayList11.add(Integer.valueOf(ug7Var72.f1()));
                                                    if (encryptedChat2 != null && ug7Var72.k.random_id != 0 && ug7Var72.D != 10) {
                                                        ArrayList arrayList14 = new ArrayList();
                                                        arrayList14.add(Long.valueOf(ug7Var72.k.random_id));
                                                        arrayList7 = arrayList14;
                                                        long j10 = (j9 == 0 && (peer = ug7Var72.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j52;
                                                        if (arrayList11.isEmpty()) {
                                                            r3 = c;
                                                            arrayList8 = arrayList10;
                                                            j62 = j10;
                                                            i39 = 1;
                                                            ep7.s1(i382).X(arrayList11, arrayList7, encryptedChat2, j62, i42, zArr2[c], i43);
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
                                                            ug7 ug7Var9 = (ug7) obj;
                                                            ep7 s1 = ep7.s1(i382);
                                                            ArrayList arrayList15 = new ArrayList();
                                                            arrayList15.add(Integer.valueOf(ug7Var9.f1()));
                                                            if (j62 == 0 || !gl3.y(j62)) {
                                                                j7 = 0;
                                                            } else {
                                                                TLRPC.Chat M02 = s1.M0(Long.valueOf(-j62));
                                                                j7 = dg2.T(M02) ? M02.id : 0L;
                                                            }
                                                            s1.t3(arrayList15, j62);
                                                            sr7 messagesStorage = s1.getMessagesStorage();
                                                            int Q0 = ug7Var9.Q0();
                                                            messagesStorage.getClass();
                                                            cu6 cu6Var = new cu6(i39);
                                                            ArrayList arrayList16 = new ArrayList(i39);
                                                            arrayList16.add(Integer.valueOf(Q0));
                                                            cu6Var.k(j62, arrayList16);
                                                            messagesStorage.J(new hm7((Object) messagesStorage, (Object) cu6Var, (boolean) r3, (byte) 2));
                                                            s1.getMessagesStorage().S0(j62, arrayList15, true, true, ug7.i5(ug7Var9.k) ? 9 : r3, i42);
                                                            s1.getMessagesStorage().W1(j62, j7, arrayList15, null);
                                                            v18 notificationCenter = s1.getNotificationCenter();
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
                                                            notificationCenter.k(v18.v, objArr);
                                                            if (!ug7.i5(ug7Var9.k) || ug7Var9.g5()) {
                                                                TL_ephemeral.TL_deleteMessage tL_deleteMessage = new TL_ephemeral.TL_deleteMessage();
                                                                tL_deleteMessage.peer = s1.j1(ug7.B0(ug7Var9.k));
                                                                TLRPC.Message message6 = ug7Var9.k;
                                                                tL_deleteMessage.receiver_id = s1.o1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                tL_deleteMessage.id = ug7Var9.Q0();
                                                                s1.getConnectionsManager().sendRequestTyped(tL_deleteMessage, new or0(r3));
                                                            } else {
                                                                TL_ephemeral.TL_deleteWelcomeMessage tL_deleteWelcomeMessage = new TL_ephemeral.TL_deleteWelcomeMessage();
                                                                tL_deleteWelcomeMessage.peer = s1.j1(ug7.B0(ug7Var9.k));
                                                                tL_deleteWelcomeMessage.id = ug7Var9.Q0();
                                                                s1.getConnectionsManager().sendRequestTyped(tL_deleteWelcomeMessage, new or0(r3));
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
                                                        ug7 ug7Var10 = (ug7) sparseArrayArr2[i47].valueAt(i49);
                                                        int i50 = i46;
                                                        long j12 = ug7Var10.k.random_id;
                                                        if (j12 != 0 && ug7Var10.D != 10) {
                                                            arrayList6.add(Long.valueOf(j12));
                                                        }
                                                        i49++;
                                                        i46 = i50;
                                                    }
                                                } else {
                                                    arrayList6 = null;
                                                }
                                                int i51 = i46;
                                                ep7.s1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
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
                                if (ug7Var == null) {
                                }
                                TimeUnit timeUnit2 = TimeUnit.HOURS;
                                if (z6) {
                                }
                                alertDialog$Builder.g(on6.M0(2131752564, r8), r8);
                                eeVar2.R = new DialogInterface.OnDismissListener() { // from class: vh
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b22 = b42;
                                        ko1 ko1Var22 = ko1Var;
                                        switch (b22) {
                                            case 0:
                                                ko1Var22.run();
                                                break;
                                            case 1:
                                                if (ko1Var22 != null) {
                                                    ko1Var22.run();
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (ko1Var22 != null) {
                                                    ko1Var22.run();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                eVar.showDialog(eeVar2);
                                textView = (TextView) eeVar2.d(-1);
                                if (textView != null) {
                                }
                                textView2 = (TextView) eeVar2.d(-3);
                                if (textView2 == null) {
                                }
                            }

                            public static ee z(LaunchActivity launchActivity) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                                String M0 = on6.M0(2131748399, null);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.V = M0;
                                eeVar.X = on6.M0(2131748400, null);
                                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                alertDialog$Builder.j(on6.M0(2131748402, null), new le(launchActivity, (byte) 2));
                                return eeVar;
                            }
                        }
