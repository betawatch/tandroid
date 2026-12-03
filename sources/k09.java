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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class k09 extends e implements as7 {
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
    public mc9 b;
    public boolean b0;
    public i09 c;
    public boolean c0;
    public AnimatorSet d;
    public final stb e;
    public final long f;
    public final long h;
    public final boolean n;
    public boolean r;
    public j09 s;
    public u92 w;
    public int x;
    public int y;

    public k09(Bundle bundle, stb stbVar) {
        super(bundle);
        this.e = stbVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.h7));
        hashSet.add(Integer.valueOf(wtb.g7));
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.I6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.s8));
        hashSet.add(Integer.valueOf(wtb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        long j = this.f;
        long j2 = this.h;
        String p = fu7.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new h09(this, p));
        stb stbVar = this.e;
        u92 u92Var = new u92(context, null, false, stbVar);
        this.w = u92Var;
        u92Var.setOccupyStatusBar(!pl.Q1());
        if (j >= 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
            if (X1 != null) {
                this.w.setUserAvatar(X1);
                this.simpleActionBar.setTitle(jx2.m(0, X1.first_name, X1.last_name));
            }
        } else if (j2 != 0) {
            TLRPC.TL_forumTopic f = getMessagesController().j4.f(-j, j2);
            lr4.q(this.w.getAvatarImageView(), f, false, true, stbVar);
            this.simpleActionBar.setTitle(f.title);
        } else {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
            this.w.setChatAvatar(M0);
            this.simpleActionBar.setTitle(M0.title);
        }
        bra braVar = this.simpleActionBar;
        if (this.n) {
            braVar.setSubtitle(qf6.M0(2131747609, null));
            this.simpleActionBar.B(1, qf6.M0(2131745659, null), null, null);
        } else {
            braVar.setSubtitle(qf6.M0(2131751641, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        mc9 mc9Var = new mc9(context, null);
        this.b = mc9Var;
        mc9Var.y1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, sye.c(-1.0f, -1));
        mc9 mc9Var2 = this.b;
        i09 i09Var = new i09(this, context);
        this.c = i09Var;
        mc9Var2.setAdapter(i09Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new ms((byte) 14));
        this.b.setOnItemClickListener(new vr((as7) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.f0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final stb getResourceProvider() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        tb2 tb2Var = new tb2(this, (byte) 7);
        arrayList.add(new wub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.M6));
        arrayList.add(new wub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.N6));
        arrayList.add(new wub(this.b, 0, new Class[]{ugc.class}, new String[]{"statusColor"}, (Drawable[]) null, tb2Var, wtb.y6));
        arrayList.add(new wub(this.b, 0, new Class[]{ugc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, tb2Var, wtb.n6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0(String str) {
        this.c0 = true;
        ah7.s1(this.currentAccount).Z3.edit().putBoolean("custom_" + str, false).remove("notify2_" + str).apply();
        finishFragment();
        j09 j09Var = this.s;
        if (j09Var != null) {
            j09Var.f();
        }
    }

    public final void n0(int i, int i2, String str) {
        ah7.s1(this.currentAccount).Z3.edit().putInt("smart_max_count_" + str, i).putInt("smart_delay_" + str, i2).apply();
        i09 i09Var = this.c;
        if (i09Var != null) {
            i09Var.g(this.J);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o0(Context context, String str, View view, int i) {
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        if (view.isEnabled()) {
            int i2 = this.Y;
            stb stbVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
                String M0 = qf6.M0(2131745814, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.M0(2131745815, null);
                alertDialog$Builder.j(qf6.M0(2131745830, null), new f09(this, str));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                showDialog(qdVar);
                TextView textView = (TextView) qdVar.c(-1);
                if (textView != null) {
                    uub.X(textView, wtb.q7, null);
                    return;
                }
                return;
            }
            if (i == this.H) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new yu7(bundle, stbVar));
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
                    SharedPreferences sharedPreferences = ah7.s1(this.currentAccount).Z3;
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
                    ve4.g(e, true);
                    return;
                }
            }
            if (i == this.I) {
                Activity parentActivity = getParentActivity();
                final Object[] objArr = null == true ? 1 : 0;
                Runnable runnable = new Runnable(this) { // from class: g09
                    public final /* synthetic */ k09 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = objArr;
                        k09 k09Var = this.b;
                        switch (b2) {
                            case 0:
                                i09 i09Var = k09Var.c;
                                if (i09Var != null) {
                                    i09Var.g(k09Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                i09 i09Var2 = k09Var.c;
                                if (i09Var2 != null) {
                                    i09Var2.g(k09Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                i09 i09Var3 = k09Var.c;
                                if (i09Var3 != null) {
                                    i09Var3.g(k09Var.K);
                                    break;
                                }
                                break;
                            default:
                                i09 i09Var4 = k09Var.c;
                                if (i09Var4 != null) {
                                    i09Var4.g(k09Var.W);
                                    break;
                                }
                                break;
                        }
                    }
                };
                Pattern pattern = rj.a;
                long j = this.f;
                showDialog(rj.V(parentActivity, j, this.h, j != 0 ? x07.n(j, "vibrate_") : "vibrate_messages", runnable, this.e));
                return;
            }
            final byte b2 = 3;
            if (i == this.F) {
                uqb uqbVar = (uqb) view;
                boolean z = !uqbVar.e.h;
                this.r = z;
                uqbVar.setChecked(z);
                int childCount = this.b.getChildCount();
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < childCount; i3++) {
                    wb9 wb9Var = (wb9) this.b.U(this.b.getChildAt(i3));
                    int i4 = wb9Var.f;
                    View view2 = wb9Var.a;
                    int b3 = wb9Var.b();
                    if (b3 != this.F && b3 != this.Y) {
                        if (i4 == 0) {
                            ((hj5) view2).a(arrayList, this.r);
                        } else if (i4 == 1) {
                            ((osb) view2).a(arrayList, this.r);
                        } else if (i4 == 2) {
                            ((grb) view2).c(arrayList, this.r);
                        } else if (i4 == 3) {
                            ((wqb) view2).a(arrayList, this.r);
                        } else if (i4 == 4) {
                            ((s79) view2).b(arrayList, this.r);
                        } else if (i4 == 7 && b3 == this.G) {
                            ((uqb) view2).e(arrayList, this.r);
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
                this.d.addListener(new kb8(this, (byte) 24));
                this.d.setDuration(150L);
                this.d.start();
                return;
            }
            if (i == this.G) {
                uqb uqbVar2 = (uqb) view;
                Switch r3 = uqbVar2.e;
                ah7.s1(this.currentAccount).Z3.edit().putBoolean(a10.i("content_preview_", str), !r3.h).apply();
                uqbVar2.setChecked(!r3.h);
                return;
            }
            if (i == this.T) {
                showDialog(rj.V(getParentActivity(), this.f, this.h, a10.i("calls_vibrate_", str), new Runnable(this) { // from class: g09
                    public final /* synthetic */ k09 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b;
                        k09 k09Var = this.b;
                        switch (b22) {
                            case 0:
                                i09 i09Var = k09Var.c;
                                if (i09Var != null) {
                                    i09Var.g(k09Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                i09 i09Var2 = k09Var.c;
                                if (i09Var2 != null) {
                                    i09Var2.g(k09Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                i09 i09Var3 = k09Var.c;
                                if (i09Var3 != null) {
                                    i09Var3.g(k09Var.K);
                                    break;
                                }
                                break;
                            default:
                                i09 i09Var4 = k09Var.c;
                                if (i09Var4 != null) {
                                    i09Var4.g(k09Var.W);
                                    break;
                                }
                                break;
                        }
                    }
                }, this.e));
                return;
            }
            if (i == this.K) {
                showDialog(rj.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: g09
                    public final /* synthetic */ k09 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = r2;
                        k09 k09Var = this.b;
                        switch (b22) {
                            case 0:
                                i09 i09Var = k09Var.c;
                                if (i09Var != null) {
                                    i09Var.g(k09Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                i09 i09Var2 = k09Var.c;
                                if (i09Var2 != null) {
                                    i09Var2.g(k09Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                i09 i09Var3 = k09Var.c;
                                if (i09Var3 != null) {
                                    i09Var3.g(k09Var.K);
                                    break;
                                }
                                break;
                            default:
                                i09 i09Var4 = k09Var.c;
                                if (i09Var4 != null) {
                                    i09Var4.g(k09Var.W);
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
                        showDialog(rj.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: g09
                            public final /* synthetic */ k09 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                k09 k09Var = this.b;
                                switch (b22) {
                                    case 0:
                                        i09 i09Var = k09Var.c;
                                        if (i09Var != null) {
                                            i09Var.g(k09Var.I);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        i09 i09Var2 = k09Var.c;
                                        if (i09Var2 != null) {
                                            i09Var2.g(k09Var.T);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        i09 i09Var3 = k09Var.c;
                                        if (i09Var3 != null) {
                                            i09Var3.g(k09Var.K);
                                            break;
                                        }
                                        break;
                                    default:
                                        i09 i09Var4 = k09Var.c;
                                        if (i09Var4 != null) {
                                            i09Var4.g(k09Var.W);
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
                    ah7.s1(this.currentAccount).Z3.edit().putInt("popup_" + str, 1).apply();
                    ((s79) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((s79) findViewWithTag).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.O) {
                    ah7.s1(this.currentAccount).Z3.edit().putInt("popup_" + str, 2).apply();
                    ((s79) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((s79) findViewWithTag2).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.Q) {
                    uqb uqbVar3 = (uqb) view;
                    boolean z2 = uqbVar3.e.h;
                    boolean z3 = !z2;
                    uqbVar3.setChecked(z3);
                    SharedPreferences.Editor edit = ah7.s1(this.currentAccount).Z3.edit();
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
                SharedPreferences sharedPreferences2 = ah7.s1(this.currentAccount).Z3;
                int g = x07.g("smart_max_count_", str, sharedPreferences2, 2);
                int g2 = x07.g("smart_delay_", str, sharedPreferences2, es7.J2);
                r9 = g != 0 ? g : (byte) 2;
                Activity parentActivity2 = getParentActivity();
                f09 f09Var = new f09(this, str);
                Pattern pattern2 = rj.a;
                if (parentActivity2 != null) {
                    int i5 = wtb.j5;
                    if (stbVar != null) {
                        w0 = stbVar.g(i5);
                        w02 = stbVar.g(wtb.h5);
                        stbVar.g(wtb.Aj);
                        stbVar.g(wtb.Ej);
                        stbVar.g(wtb.E8);
                        stbVar.g(wtb.G8);
                        stbVar.g(wtb.i6);
                        w03 = stbVar.g(wtb.Ji);
                        w04 = stbVar.g(wtb.Fi);
                        w05 = stbVar.g(wtb.Hi);
                    } else {
                        w0 = wtb.w0(null, i5, false);
                        w02 = wtb.w0(null, wtb.h5, false);
                        wtb.w0(null, wtb.Aj, false);
                        wtb.w0(null, wtb.Ej, false);
                        wtb.w0(null, wtb.E8, false);
                        wtb.w0(null, wtb.G8, false);
                        wtb.w0(null, wtb.i6, false);
                        w03 = wtb.w0(null, wtb.Ji, false);
                        w04 = wtb.w0(null, wtb.Fi, false);
                        w05 = wtb.w0(null, wtb.Hi, false);
                    }
                    int i6 = w04;
                    int i7 = w05;
                    rfd rfdVar = new rfd(parentActivity2, stbVar);
                    ((ly0) rfdVar.a).u0 = false;
                    bj bjVar = new bj(parentActivity2, stbVar);
                    bjVar.setMinValue(0);
                    bjVar.setMaxValue(10);
                    bjVar.setTextColor(w0);
                    bjVar.setValue(r9 - 1);
                    bjVar.setWrapSelectorWheel(false);
                    bjVar.setFormatter(new e((byte) 28));
                    cj cjVar = new cj(parentActivity2, stbVar);
                    cjVar.setMinValue(0);
                    cjVar.setMaxValue(10);
                    cjVar.setTextColor(w0);
                    cjVar.setValue((g2 / 60) - 1);
                    cjVar.setWrapSelectorWheel(false);
                    cjVar.setFormatter(new e((byte) 29));
                    fv7 fv7Var = new fv7(parentActivity2, stbVar);
                    fv7Var.setMinValue(0);
                    fv7Var.setMaxValue(0);
                    fv7Var.setTextColor(w0);
                    fv7Var.setValue(0);
                    fv7Var.setWrapSelectorWheel(false);
                    fv7Var.setFormatter(new jg((byte) (null == true ? 1 : 0)));
                    ii iiVar = new ii(parentActivity2, bjVar, cjVar, fv7Var, (byte) 5);
                    iiVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(parentActivity2);
                    iiVar.addView(frameLayout, sye.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView2 = new TextView(parentActivity2);
                    textView2.setText(qf6.M0(2131747835, null));
                    textView2.setTextColor(w0);
                    zt2.s(textView2, 1, 20.0f);
                    frameLayout.addView(textView2, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView2.setOnTouchListener(new p8((byte) 5));
                    LinearLayout linearLayout = new LinearLayout(parentActivity2);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    iiVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    xb xbVar = new xb(parentActivity2, (byte) 5);
                    linearLayout.addView(bjVar, sye.l(0.4f, 0, es7.s4));
                    linearLayout.addView(fv7Var, sye.p(0, -2, 0.2f, 16));
                    linearLayout.addView(cjVar, sye.l(0.4f, 0, es7.s4));
                    xbVar.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                    xbVar.setGravity(17);
                    xbVar.setTextColor(w03);
                    xbVar.setTextSize(1, 14.0f);
                    xbVar.setTypeface(pl.o());
                    int M = pl.M(8.0f);
                    xbVar.setBackgroundDrawable(wtb.i0(M, M, M, M, i6, i7, i7));
                    xbVar.setText(qf6.M0(2131753851, null));
                    iiVar.addView(xbVar, sye.t(-1, 48, 83, 16, 15, 16, 16));
                    jg jgVar = new jg((byte) 18);
                    bjVar.setOnValueChangedListener(jgVar);
                    cjVar.setOnValueChangedListener(jgVar);
                    xbVar.setOnClickListener(new kg((Object) bjVar, (Object) cjVar, (Object) f09Var, (Object) rfdVar, (byte) 0));
                    ly0 ly0Var = (ly0) rfdVar.a;
                    ly0Var.N = iiVar;
                    ly0Var.show();
                    ly0Var.o0(w02);
                    ly0Var.H(w02);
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
            str = i == 13 ? uri.equals(Settings.System.DEFAULT_RINGTONE_URI) ? qf6.M0(2131751556, null) : ringtone.getTitle(getParentActivity()) : uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? qf6.M0(2131744993, null) : ringtone.getTitle(getParentActivity());
            ringtone.stop();
        }
        SharedPreferences.Editor edit = ah7.s1(this.currentAccount).Z3.edit();
        String p = fu7.p(this.f, this.h, false);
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
        i09 i09Var = this.c;
        if (i09Var != null) {
            i09Var.g(i == 13 ? this.S : this.H);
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
        if (vh3.D(j)) {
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
        if (vh3.B(j)) {
            this.G = -1;
        } else {
            int i4 = this.a0;
            this.a0 = i4 + 1;
            this.G = i4;
            if (vh3.D(j)) {
                int i5 = this.a0;
                this.a0 = i5 + 1;
                this.Q = i5;
            }
        }
        int i6 = this.a0;
        this.H = i6;
        this.a0 = i6 + 2;
        this.I = i6 + 1;
        if (vh3.y(j)) {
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
        if (vh3.y(j)) {
            TLRPC.Chat M0 = ah7.s1(this.currentAccount).M0(Long.valueOf(-j));
            if (oe2.T(M0) && !M0.megagroup) {
                z = true;
                if (!vh3.B(j) || z) {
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
                if (vh3.D(j)) {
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
                boolean x = fu7.n(this.currentAccount).x(this.f, null, false, false);
                if (z2) {
                    SharedPreferences sharedPreferences = ah7.s1(this.currentAccount).Z3;
                    String p = fu7.p(j, j2, false);
                    boolean contains = sharedPreferences.contains("notify2_" + p);
                    int g = x07.g("notify2_", p, sharedPreferences, 0);
                    if (g == 0) {
                        if (contains) {
                            this.r = true;
                        } else {
                            this.r = fu7.n(this.currentAccount).x(this.f, null, false, false);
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
                es7.f(this.currentAccount).b(this, es7.f0);
                return super.onFragmentCreate();
            }
        }
        z = false;
        if (vh3.B(j)) {
        }
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        if (vh3.D(j)) {
        }
        int i112 = this.a0;
        this.V = i112;
        this.W = i112 + 1;
        int i122 = i112 + 3;
        this.a0 = i122;
        this.X = i112 + 2;
        if (z2) {
        }
        boolean x2 = fu7.n(this.currentAccount).x(this.f, null, false, false);
        if (z2) {
        }
        es7.f(this.currentAccount).b(this, es7.f0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.c0) {
            String p = fu7.p(this.f, this.h, false);
            ah7.s1(this.currentAccount).Z3.edit().putBoolean("custom_" + p, true).apply();
        }
        es7.f(this.currentAccount).n(this, es7.f0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        pl.x3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - pl.M(42.0f)) / 2) + this.mSystemInsets.b, pl.M(6.0f), 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        pl.D2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, sye.e(42, 42, 53));
        }
        pl.x3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - pl.M(42.0f)) / 2) + this.mSystemInsets.b, pl.M(6.0f), 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
