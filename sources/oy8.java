// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.Settings;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class oy8 extends e implements hq7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public FrameLayout a;
    public int a0;
    public ra9 b;
    public boolean b0;
    public my8 c;
    public boolean c0;
    public AnimatorSet d;
    public final trb e;
    public final long f;
    public final long h;
    public final boolean n;
    public boolean r;
    public ny8 s;
    public m82 w;
    public int x;
    public int y;

    public oy8(Bundle bundle, trb trbVar) {
        super(bundle);
        this.e = trbVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.h7));
        hashSet.add(Integer.valueOf(xrb.g7));
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.I6));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.s8));
        hashSet.add(Integer.valueOf(xrb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        long j = this.f;
        long j2 = this.h;
        String p = ls7.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ly8(this, p));
        trb trbVar = this.e;
        m82 m82Var = new m82(context, null, false, trbVar);
        this.w = m82Var;
        m82Var.setOccupyStatusBar(!hl.P1());
        if (j >= 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
            if (X1 != null) {
                this.w.setUserAvatar(X1);
                this.simpleActionBar.setTitle(wv2.m(0, X1.first_name, X1.last_name));
            }
        } else if (j2 != 0) {
            TLRPC.TL_forumTopic f = getMessagesController().h4.f(-j, j2);
            up4.q(this.w.getAvatarImageView(), f, false, true, trbVar);
            this.simpleActionBar.setTitle(f.title);
        } else {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
            this.w.setChatAvatar(M0);
            this.simpleActionBar.setTitle(M0.title);
        }
        cpa cpaVar = this.simpleActionBar;
        if (this.n) {
            cpaVar.setSubtitle(xd6.M0(2131747614, null));
            this.simpleActionBar.t(xd6.M0(2131745666, null));
        } else {
            cpaVar.setSubtitle(xd6.M0(2131751641, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ra9 ra9Var = new ra9(context, null);
        this.b = ra9Var;
        ra9Var.u1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, rwe.c(-1.0f, -1));
        ra9 ra9Var2 = this.b;
        my8 my8Var = new my8(this, context);
        this.c = my8Var;
        ra9Var2.setAdapter(my8Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new zr((byte) 14));
        this.b.setOnItemClickListener(new ir((hq7) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.f0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ra9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final trb getResourceProvider() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        la2 la2Var = new la2(this, (byte) 7);
        arrayList.add(new xsb(this.b, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.M6));
        arrayList.add(new xsb(this.b, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.N6));
        arrayList.add(new xsb(this.b, 0, new Class[]{sec.class}, new String[]{"statusColor"}, (Drawable[]) null, la2Var, xrb.y6));
        arrayList.add(new xsb(this.b, 0, new Class[]{sec.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, la2Var, xrb.n6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0(String str) {
        this.c0 = true;
        ef7.s1(this.currentAccount).X3.edit().putBoolean("custom_" + str, false).remove("notify2_" + str).apply();
        finishFragment();
        ny8 ny8Var = this.s;
        if (ny8Var != null) {
            ny8Var.j();
        }
    }

    public final void m0(int i, int i2, String str) {
        ef7.s1(this.currentAccount).X3.edit().putInt("smart_max_count_" + str, i).putInt("smart_delay_" + str, i2).apply();
        my8 my8Var = this.c;
        if (my8Var != null) {
            my8Var.g(this.J);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n0(Context context, String str, View view, int i) {
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        if (view.isEnabled()) {
            int i2 = this.Y;
            trb trbVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
                String M0 = xd6.M0(2131745821, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.M0(2131745822, null);
                alertDialog$Builder.j(xd6.M0(2131745837, null), new jy8(this, str));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                showDialog(idVar);
                TextView textView = (TextView) idVar.c(-1);
                if (textView != null) {
                    vsb.X(textView, xrb.q7, null);
                    return;
                }
                return;
            }
            if (i == this.H) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new dt7(bundle, trbVar));
                return;
            }
            final byte b = 1;
            if (i == this.S) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = ef7.s1(this.currentAccount).X3;
                    Uri uri = Settings.System.DEFAULT_NOTIFICATION_URI;
                    String path = uri != null ? uri.getPath() : null;
                    String string = sharedPreferences.getString("ringtone_path_" + str, path);
                    if (string != null && !string.equals("NoSound")) {
                        parcelable = string.equals(path) ? uri : Uri.parse(string);
                    }
                    intent.putExtra("android.intent.extra.ringtone.EXISTING_URI", parcelable);
                    startActivityForResult(intent, 13);
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            }
            if (i == this.I) {
                Activity parentActivity = getParentActivity();
                final Object[] objArr = null == true ? 1 : 0;
                Runnable runnable = new Runnable(this) { // from class: ky8
                    public final /* synthetic */ oy8 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = objArr;
                        oy8 oy8Var = this.b;
                        switch (b2) {
                            case 0:
                                my8 my8Var = oy8Var.c;
                                if (my8Var != null) {
                                    my8Var.g(oy8Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                my8 my8Var2 = oy8Var.c;
                                if (my8Var2 != null) {
                                    my8Var2.g(oy8Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                my8 my8Var3 = oy8Var.c;
                                if (my8Var3 != null) {
                                    my8Var3.g(oy8Var.K);
                                    break;
                                }
                                break;
                            default:
                                my8 my8Var4 = oy8Var.c;
                                if (my8Var4 != null) {
                                    my8Var4.g(oy8Var.W);
                                    break;
                                }
                                break;
                        }
                    }
                };
                Pattern pattern = jj.a;
                long j = this.f;
                showDialog(jj.V(parentActivity, j, this.h, j != 0 ? uv6.n(j, "vibrate_") : "vibrate_messages", runnable, this.e));
                return;
            }
            final byte b2 = 3;
            if (i == this.F) {
                tob tobVar = (tob) view;
                boolean z = !tobVar.e.h;
                this.r = z;
                tobVar.setChecked(z);
                int childCount = this.b.getChildCount();
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < childCount; i3++) {
                    ba9 ba9Var = (ba9) this.b.U(this.b.getChildAt(i3));
                    int i4 = ba9Var.f;
                    View view2 = ba9Var.a;
                    int b3 = ba9Var.b();
                    if (b3 != this.F && b3 != this.Y) {
                        if (i4 == 0) {
                            ((oh5) view2).a(arrayList, this.r);
                        } else if (i4 == 1) {
                            ((oqb) view2).a(arrayList, this.r);
                        } else if (i4 == 2) {
                            ((fpb) view2).c(arrayList, this.r);
                        } else if (i4 == 3) {
                            ((vob) view2).a(arrayList, this.r);
                        } else if (i4 == 4) {
                            ((w59) view2).b(arrayList, this.r);
                        } else if (i4 == 7 && b3 == this.G) {
                            ((tob) view2).e(arrayList, this.r);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                AnimatorSet animatorSet = this.d;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.d = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.d.addListener(new sb8(this, (byte) 22));
                this.d.setDuration(150L);
                this.d.start();
                return;
            }
            if (i == this.G) {
                tob tobVar2 = (tob) view;
                Switch r3 = tobVar2.e;
                ef7.s1(this.currentAccount).X3.edit().putBoolean(b00.i("content_preview_", str), !r3.h).apply();
                tobVar2.setChecked(!r3.h);
                return;
            }
            if (i == this.T) {
                showDialog(jj.V(getParentActivity(), this.f, this.h, b00.i("calls_vibrate_", str), new Runnable(this) { // from class: ky8
                    public final /* synthetic */ oy8 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b;
                        oy8 oy8Var = this.b;
                        switch (b22) {
                            case 0:
                                my8 my8Var = oy8Var.c;
                                if (my8Var != null) {
                                    my8Var.g(oy8Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                my8 my8Var2 = oy8Var.c;
                                if (my8Var2 != null) {
                                    my8Var2.g(oy8Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                my8 my8Var3 = oy8Var.c;
                                if (my8Var3 != null) {
                                    my8Var3.g(oy8Var.K);
                                    break;
                                }
                                break;
                            default:
                                my8 my8Var4 = oy8Var.c;
                                if (my8Var4 != null) {
                                    my8Var4.g(oy8Var.W);
                                    break;
                                }
                                break;
                        }
                    }
                }, this.e));
                return;
            }
            if (i == this.K) {
                showDialog(jj.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: ky8
                    public final /* synthetic */ oy8 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = r2;
                        oy8 oy8Var = this.b;
                        switch (b22) {
                            case 0:
                                my8 my8Var = oy8Var.c;
                                if (my8Var != null) {
                                    my8Var.g(oy8Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                my8 my8Var2 = oy8Var.c;
                                if (my8Var2 != null) {
                                    my8Var2.g(oy8Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                my8 my8Var3 = oy8Var.c;
                                if (my8Var3 != null) {
                                    my8Var3.g(oy8Var.K);
                                    break;
                                }
                                break;
                            default:
                                my8 my8Var4 = oy8Var.c;
                                if (my8Var4 != null) {
                                    my8Var4.g(oy8Var.W);
                                    break;
                                }
                                break;
                        }
                    }
                }, this.e));
                return;
            }
            if (i != this.J) {
                if (i == this.W) {
                    if (getParentActivity() != null) {
                        showDialog(jj.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: ky8
                            public final /* synthetic */ oy8 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                oy8 oy8Var = this.b;
                                switch (b22) {
                                    case 0:
                                        my8 my8Var = oy8Var.c;
                                        if (my8Var != null) {
                                            my8Var.g(oy8Var.I);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        my8 my8Var2 = oy8Var.c;
                                        if (my8Var2 != null) {
                                            my8Var2.g(oy8Var.T);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        my8 my8Var3 = oy8Var.c;
                                        if (my8Var3 != null) {
                                            my8Var3.g(oy8Var.K);
                                            break;
                                        }
                                        break;
                                    default:
                                        my8 my8Var4 = oy8Var.c;
                                        if (my8Var4 != null) {
                                            my8Var4.g(oy8Var.W);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, this.e));
                        return;
                    }
                    return;
                }
                if (i == this.N) {
                    ef7.s1(this.currentAccount).X3.edit().putInt("popup_" + str, 1).apply();
                    ((w59) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((w59) findViewWithTag).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.O) {
                    ef7.s1(this.currentAccount).X3.edit().putInt("popup_" + str, 2).apply();
                    ((w59) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((w59) findViewWithTag2).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.Q) {
                    tob tobVar3 = (tob) view;
                    boolean z2 = tobVar3.e.h;
                    boolean z3 = !z2;
                    tobVar3.setChecked(z3);
                    SharedPreferences.Editor edit = ef7.s1(this.currentAccount).X3.edit();
                    if (!this.b0 || z2) {
                        edit.putBoolean("stories_" + str, z3);
                    } else {
                        edit.remove("stories_" + str);
                    }
                    edit.apply();
                    getNotificationsController().c0(this.f, this.h, true);
                    return;
                }
                return;
            }
            if (getParentActivity() != null) {
                SharedPreferences sharedPreferences2 = ef7.s1(this.currentAccount).X3;
                int g = uv6.g("smart_max_count_", str, sharedPreferences2, 2);
                int g2 = uv6.g("smart_delay_", str, sharedPreferences2, lq7.J2);
                r9 = g != 0 ? g : (byte) 2;
                Activity parentActivity2 = getParentActivity();
                jy8 jy8Var = new jy8(this, str);
                Pattern pattern2 = jj.a;
                if (parentActivity2 != null) {
                    int i5 = xrb.j5;
                    if (trbVar != null) {
                        w0 = trbVar.f(i5);
                        w02 = trbVar.f(xrb.h5);
                        trbVar.f(xrb.Aj);
                        trbVar.f(xrb.Ej);
                        trbVar.f(xrb.E8);
                        trbVar.f(xrb.G8);
                        trbVar.f(xrb.i6);
                        w03 = trbVar.f(xrb.Ji);
                        w04 = trbVar.f(xrb.Fi);
                        w05 = trbVar.f(xrb.Hi);
                    } else {
                        w0 = xrb.w0(null, i5, false);
                        w02 = xrb.w0(null, xrb.h5, false);
                        xrb.w0(null, xrb.Aj, false);
                        xrb.w0(null, xrb.Ej, false);
                        xrb.w0(null, xrb.E8, false);
                        xrb.w0(null, xrb.G8, false);
                        xrb.w0(null, xrb.i6, false);
                        w03 = xrb.w0(null, xrb.Ji, false);
                        w04 = xrb.w0(null, xrb.Fi, false);
                        w05 = xrb.w0(null, xrb.Hi, false);
                    }
                    int i6 = w04;
                    int i7 = w05;
                    pdd pddVar = new pdd(parentActivity2, trbVar);
                    Object obj = pddVar.b;
                    ((nx0) obj).w0 = false;
                    ti tiVar = new ti(parentActivity2, trbVar);
                    tiVar.setMinValue(0);
                    tiVar.setMaxValue(10);
                    tiVar.setTextColor(w0);
                    tiVar.setValue(r9 - 1);
                    tiVar.setWrapSelectorWheel(false);
                    tiVar.setFormatter(new e((byte) 28));
                    ui uiVar = new ui(parentActivity2, trbVar);
                    uiVar.setMinValue(0);
                    uiVar.setMaxValue(10);
                    uiVar.setTextColor(w0);
                    uiVar.setValue((g2 / 60) - 1);
                    uiVar.setWrapSelectorWheel(false);
                    uiVar.setFormatter(new e((byte) 29));
                    kt7 kt7Var = new kt7(parentActivity2, trbVar);
                    kt7Var.setMinValue(0);
                    kt7Var.setMaxValue(0);
                    kt7Var.setTextColor(w0);
                    kt7Var.setValue(0);
                    kt7Var.setWrapSelectorWheel(false);
                    kt7Var.setFormatter(new bg((byte) 0));
                    ai aiVar = new ai(parentActivity2, tiVar, uiVar, kt7Var, (byte) 5);
                    aiVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(parentActivity2);
                    aiVar.addView(frameLayout, rwe.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView2 = new TextView(parentActivity2);
                    textView2.setText(xd6.M0(2131747840, null));
                    textView2.setTextColor(w0);
                    ls2.s(textView2, 1, 20.0f);
                    frameLayout.addView(textView2, rwe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView2.setOnTouchListener(new p8((byte) 5));
                    LinearLayout linearLayout = new LinearLayout(parentActivity2);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    aiVar.addView(linearLayout, rwe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    xb xbVar = new xb(parentActivity2, (byte) 5);
                    linearLayout.addView(tiVar, rwe.l(0.4f, 0, lq7.s4));
                    linearLayout.addView(kt7Var, rwe.p(0, -2, 0.2f, 16));
                    linearLayout.addView(uiVar, rwe.l(0.4f, 0, lq7.s4));
                    xbVar.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
                    xbVar.setGravity(17);
                    xbVar.setTextColor(w03);
                    xbVar.setTextSize(1, 14.0f);
                    xbVar.setTypeface(hl.o());
                    int M = hl.M(8.0f);
                    xbVar.setBackgroundDrawable(xrb.i0(M, M, M, M, i6, i7, i7));
                    xbVar.setText(xd6.M0(2131753851, null));
                    aiVar.addView(xbVar, rwe.t(-1, 48, 83, 16, 15, 16, 16));
                    bg bgVar = new bg((byte) 18);
                    tiVar.setOnValueChangedListener(bgVar);
                    uiVar.setOnValueChangedListener(bgVar);
                    xbVar.setOnClickListener(new cg((Object) tiVar, (Object) uiVar, (Object) jy8Var, (Object) pddVar, (byte) 0));
                    nx0 nx0Var = (nx0) obj;
                    nx0Var.O = aiVar;
                    nx0Var.show();
                    nx0Var.t0(w02);
                    nx0Var.K(w02);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        Ringtone ringtone;
        if (i2 != -1 || intent == null) {
            return;
        }
        Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.ringtone.PICKED_URI");
        String str = null;
        if (uri != null && (ringtone = RingtoneManager.getRingtone(a.b, uri)) != null) {
            str = i == 13 ? uri.equals(Settings.System.DEFAULT_RINGTONE_URI) ? xd6.M0(2131751556, null) : ringtone.getTitle(getParentActivity()) : uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? xd6.M0(2131745000, null) : ringtone.getTitle(getParentActivity());
            ringtone.stop();
        }
        SharedPreferences.Editor edit = ef7.s1(this.currentAccount).X3.edit();
        String p = ls7.p(this.f, this.h, false);
        if (i == 12) {
            if (str != null) {
                edit.putString("sound_" + p, str);
                edit.putString("sound_path_" + p, uri.toString());
            } else {
                edit.putString("sound_" + p, "NoSound");
                edit.putString("sound_path_" + p, "NoSound");
            }
            getNotificationsController().f(this.f, this.h);
        } else if (i == 13) {
            if (str != null) {
                edit.putString("ringtone_" + p, str);
                edit.putString("ringtone_path_" + p, uri.toString());
            } else {
                edit.putString("ringtone_" + p, "NoSound");
                edit.putString("ringtone_path_" + p, "NoSound");
            }
        }
        edit.apply();
        my8 my8Var = this.c;
        if (my8Var != null) {
            my8Var.g(i == 13 ? this.S : this.H);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010e  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onFragmentCreate() {
        int i;
        boolean z;
        long j = this.f;
        if (ig3.D(j)) {
            ArrayList arrayList = getMediaDataController().j1;
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    break;
                }
                TLRPC.Peer peer = ((TLRPC.TL_topPeer) arrayList.get(i2)).peer;
                if ((peer instanceof TLRPC.TL_peerUser) && peer.user_id == j) {
                    this.b0 = i2 < 5;
                } else {
                    i2++;
                }
            }
        }
        this.a0 = 0;
        boolean z2 = this.n;
        if (z2) {
            this.y = 0;
            this.a0 = 2;
            this.E = 1;
            i = 2;
        } else {
            this.y = -1;
            this.E = -1;
            i = 0;
        }
        int i3 = i + 1;
        this.a0 = i3;
        this.x = i;
        long j2 = this.h;
        if (z2 || j2 != 0) {
            this.a0 = i + 2;
            this.F = i3;
        } else {
            this.F = -1;
        }
        this.Q = -1;
        if (ig3.B(j)) {
            this.G = -1;
        } else {
            int i4 = this.a0;
            this.a0 = i4 + 1;
            this.G = i4;
            if (ig3.D(j)) {
                int i5 = this.a0;
                this.a0 = i5 + 1;
                this.Q = i5;
            }
        }
        int i6 = this.a0;
        this.H = i6;
        this.a0 = i6 + 2;
        this.I = i6 + 1;
        if (ig3.y(j)) {
            int i7 = this.a0;
            this.a0 = i7 + 1;
            this.J = i7;
        } else {
            this.J = -1;
        }
        int i8 = this.a0;
        this.K = i8;
        this.a0 = i8 + 2;
        this.L = i8 + 1;
        if (ig3.y(j)) {
            TLRPC.Chat M0 = ef7.s1(this.currentAccount).M0(Long.valueOf(-j));
            if (gd2.T(M0) && !M0.megagroup) {
                z = true;
                if (!ig3.B(j) || z) {
                    this.M = -1;
                    this.N = -1;
                    this.O = -1;
                    this.P = -1;
                } else {
                    int i9 = this.a0;
                    this.M = i9;
                    this.N = i9 + 1;
                    this.O = i9 + 2;
                    this.a0 = i9 + 4;
                    this.P = i9 + 3;
                }
                if (ig3.D(j)) {
                    this.R = -1;
                    this.T = -1;
                    this.S = -1;
                    this.U = -1;
                } else {
                    int i10 = this.a0;
                    this.R = i10;
                    this.T = i10 + 1;
                    this.S = i10 + 2;
                    this.a0 = i10 + 4;
                    this.U = i10 + 3;
                }
                int i11 = this.a0;
                this.V = i11;
                this.W = i11 + 1;
                int i12 = i11 + 3;
                this.a0 = i12;
                this.X = i11 + 2;
                if (z2) {
                    this.Y = i12;
                    this.a0 = i11 + 5;
                    this.Z = i11 + 4;
                } else {
                    this.Y = -1;
                    this.Z = -1;
                }
                boolean x = ls7.n(this.currentAccount).x(this.f, null, false, false);
                if (z2) {
                    SharedPreferences sharedPreferences = ef7.s1(this.currentAccount).X3;
                    String p = ls7.p(j, j2, false);
                    boolean contains = sharedPreferences.contains("notify2_" + p);
                    int g = uv6.g("notify2_", p, sharedPreferences, 0);
                    if (g == 0) {
                        if (contains) {
                            this.r = true;
                        } else {
                            this.r = ls7.n(this.currentAccount).x(this.f, null, false, false);
                        }
                    } else if (g == 1) {
                        this.r = true;
                    } else if (g == 2) {
                        this.r = false;
                    } else {
                        this.r = false;
                    }
                } else {
                    this.r = !x;
                }
                lq7.f(this.currentAccount).b(this, lq7.f0);
                return super.onFragmentCreate();
            }
        }
        z = false;
        if (ig3.B(j)) {
        }
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        if (ig3.D(j)) {
        }
        int i112 = this.a0;
        this.V = i112;
        this.W = i112 + 1;
        int i122 = i112 + 3;
        this.a0 = i122;
        this.X = i112 + 2;
        if (z2) {
        }
        boolean x2 = ls7.n(this.currentAccount).x(this.f, null, false, false);
        if (z2) {
        }
        lq7.f(this.currentAccount).b(this, lq7.f0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.c0) {
            String p = ls7.p(this.f, this.h, false);
            ef7.s1(this.currentAccount).X3.edit().putBoolean("custom_" + p, true).apply();
        }
        lq7.f(this.currentAccount).n(this, lq7.f0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        hl.w3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - hl.M(42.0f)) / 2) + this.mSystemInsets.b, hl.M(6.0f), 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        hl.C2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, rwe.e(42, 42, 53));
        }
        hl.w3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - hl.M(42.0f)) / 2) + this.mSystemInsets.b, hl.M(6.0f), 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
