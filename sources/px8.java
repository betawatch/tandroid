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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class px8 extends e implements kp7 {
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
    public u99 b;
    public boolean b0;
    public nx8 c;
    public boolean c0;
    public AnimatorSet d;
    public final wqb e;
    public final long f;
    public final long h;
    public final boolean n;
    public boolean r;
    public ox8 s;
    public i92 w;
    public int x;
    public int y;

    public px8(Bundle bundle, wqb wqbVar) {
        super(bundle);
        this.e = wqbVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.h7));
        hashSet.add(Integer.valueOf(brb.g7));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.I6));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        long j = this.f;
        long j2 = this.h;
        String p = nr7.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new mx8(this, p));
        wqb wqbVar = this.e;
        i92 i92Var = new i92(context, null, false, wqbVar);
        this.w = i92Var;
        i92Var.setOccupyStatusBar(!hm.O1());
        if (j >= 0) {
            TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(j));
            if (Y1 != null) {
                this.w.setUserAvatar(Y1);
                this.simpleActionBar.setTitle(rw2.m(0, Y1.first_name, Y1.last_name));
            }
        } else if (j2 != 0) {
            TLRPC.TL_forumTopic f = getMessagesController().h4.f(-j, j2);
            up4.q(this.w.getAvatarImageView(), f, false, true, wqbVar);
            this.simpleActionBar.setTitle(f.title);
        } else {
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-j));
            this.w.setChatAvatar(N0);
            this.simpleActionBar.setTitle(N0.title);
        }
        eoa eoaVar = this.simpleActionBar;
        if (this.n) {
            eoaVar.setSubtitle(nd6.M0(2131747590, null));
            this.simpleActionBar.u(nd6.M0(2131745642, null));
        } else {
            eoaVar.setSubtitle(nd6.M0(2131751617, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u99 u99Var = new u99(context, null);
        this.b = u99Var;
        u99Var.t1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, dve.c(-1.0f, -1));
        u99 u99Var2 = this.b;
        nx8 nx8Var = new nx8(this, context);
        this.c = nx8Var;
        u99Var2.setAdapter(nx8Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new zs((byte) 14));
        this.b.setOnItemClickListener(new is((kp7) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.f0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final wqb getResourceProvider() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ib2 ib2Var = new ib2(this, (byte) 7);
        arrayList.add(new csb(this.b, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.M6));
        arrayList.add(new csb(this.b, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.N6));
        arrayList.add(new csb(this.b, 0, new Class[]{wdc.class}, new String[]{"statusColor"}, (Drawable[]) null, ib2Var, brb.y6));
        arrayList.add(new csb(this.b, 0, new Class[]{wdc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ib2Var, brb.n6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0(String str) {
        this.c0 = true;
        ye7.t1(this.currentAccount).X3.edit().putBoolean("custom_" + str, false).remove("notify2_" + str).apply();
        finishFragment();
        ox8 ox8Var = this.s;
        if (ox8Var != null) {
            ox8Var.j();
        }
    }

    public final void n0(int i, int i2, String str) {
        ye7.t1(this.currentAccount).X3.edit().putInt("smart_max_count_" + str, i).putInt("smart_delay_" + str, i2).apply();
        nx8 nx8Var = this.c;
        if (nx8Var != null) {
            nx8Var.g(this.J);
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
            wqb wqbVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
                String M0 = nd6.M0(2131745797, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131745798, null);
                alertDialog$Builder.j(nd6.M0(2131745813, null), new kx8(this, str));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                showDialog(ieVar);
                TextView textView = (TextView) ieVar.c(-1);
                if (textView != null) {
                    asb.X(textView, brb.q7, null);
                    return;
                }
                return;
            }
            if (i == this.H) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new gs7(bundle, wqbVar));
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
                    SharedPreferences sharedPreferences = ye7.t1(this.currentAccount).X3;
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
                    fd4.g(e, true);
                    return;
                }
            }
            if (i == this.I) {
                Activity parentActivity = getParentActivity();
                final Object[] objArr = null == true ? 1 : 0;
                Runnable runnable = new Runnable(this) { // from class: lx8
                    public final /* synthetic */ px8 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = objArr;
                        px8 px8Var = this.b;
                        switch (b2) {
                            case 0:
                                nx8 nx8Var = px8Var.c;
                                if (nx8Var != null) {
                                    nx8Var.g(px8Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                nx8 nx8Var2 = px8Var.c;
                                if (nx8Var2 != null) {
                                    nx8Var2.g(px8Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                nx8 nx8Var3 = px8Var.c;
                                if (nx8Var3 != null) {
                                    nx8Var3.g(px8Var.K);
                                    break;
                                }
                                break;
                            default:
                                nx8 nx8Var4 = px8Var.c;
                                if (nx8Var4 != null) {
                                    nx8Var4.g(px8Var.W);
                                    break;
                                }
                                break;
                        }
                    }
                };
                Pattern pattern = jk.a;
                long j = this.f;
                showDialog(jk.V(parentActivity, j, this.h, j != 0 ? ow6.n(j, "vibrate_") : "vibrate_messages", runnable, this.e));
                return;
            }
            final byte b2 = 3;
            if (i == this.F) {
                xnb xnbVar = (xnb) view;
                boolean z = !xnbVar.e.h;
                this.r = z;
                xnbVar.setChecked(z);
                int childCount = this.b.getChildCount();
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < childCount; i3++) {
                    e99 e99Var = (e99) this.b.U(this.b.getChildAt(i3));
                    int i4 = e99Var.f;
                    View view2 = e99Var.a;
                    int b3 = e99Var.b();
                    if (b3 != this.F && b3 != this.Y) {
                        if (i4 == 0) {
                            ((fh5) view2).a(arrayList, this.r);
                        } else if (i4 == 1) {
                            ((rpb) view2).a(arrayList, this.r);
                        } else if (i4 == 2) {
                            ((job) view2).c(arrayList, this.r);
                        } else if (i4 == 3) {
                            ((znb) view2).a(arrayList, this.r);
                        } else if (i4 == 4) {
                            ((x49) view2).b(arrayList, this.r);
                        } else if (i4 == 7 && b3 == this.G) {
                            ((xnb) view2).e(arrayList, this.r);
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
                this.d.addListener(new t88(this, (byte) 24));
                this.d.setDuration(150L);
                this.d.start();
                return;
            }
            if (i == this.G) {
                xnb xnbVar2 = (xnb) view;
                Switch r3 = xnbVar2.e;
                ye7.t1(this.currentAccount).X3.edit().putBoolean(b10.i("content_preview_", str), !r3.h).apply();
                xnbVar2.setChecked(!r3.h);
                return;
            }
            if (i == this.T) {
                showDialog(jk.V(getParentActivity(), this.f, this.h, b10.i("calls_vibrate_", str), new Runnable(this) { // from class: lx8
                    public final /* synthetic */ px8 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b;
                        px8 px8Var = this.b;
                        switch (b22) {
                            case 0:
                                nx8 nx8Var = px8Var.c;
                                if (nx8Var != null) {
                                    nx8Var.g(px8Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                nx8 nx8Var2 = px8Var.c;
                                if (nx8Var2 != null) {
                                    nx8Var2.g(px8Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                nx8 nx8Var3 = px8Var.c;
                                if (nx8Var3 != null) {
                                    nx8Var3.g(px8Var.K);
                                    break;
                                }
                                break;
                            default:
                                nx8 nx8Var4 = px8Var.c;
                                if (nx8Var4 != null) {
                                    nx8Var4.g(px8Var.W);
                                    break;
                                }
                                break;
                        }
                    }
                }, this.e));
                return;
            }
            if (i == this.K) {
                showDialog(jk.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: lx8
                    public final /* synthetic */ px8 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = r2;
                        px8 px8Var = this.b;
                        switch (b22) {
                            case 0:
                                nx8 nx8Var = px8Var.c;
                                if (nx8Var != null) {
                                    nx8Var.g(px8Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                nx8 nx8Var2 = px8Var.c;
                                if (nx8Var2 != null) {
                                    nx8Var2.g(px8Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                nx8 nx8Var3 = px8Var.c;
                                if (nx8Var3 != null) {
                                    nx8Var3.g(px8Var.K);
                                    break;
                                }
                                break;
                            default:
                                nx8 nx8Var4 = px8Var.c;
                                if (nx8Var4 != null) {
                                    nx8Var4.g(px8Var.W);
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
                        showDialog(jk.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: lx8
                            public final /* synthetic */ px8 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                px8 px8Var = this.b;
                                switch (b22) {
                                    case 0:
                                        nx8 nx8Var = px8Var.c;
                                        if (nx8Var != null) {
                                            nx8Var.g(px8Var.I);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        nx8 nx8Var2 = px8Var.c;
                                        if (nx8Var2 != null) {
                                            nx8Var2.g(px8Var.T);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        nx8 nx8Var3 = px8Var.c;
                                        if (nx8Var3 != null) {
                                            nx8Var3.g(px8Var.K);
                                            break;
                                        }
                                        break;
                                    default:
                                        nx8 nx8Var4 = px8Var.c;
                                        if (nx8Var4 != null) {
                                            nx8Var4.g(px8Var.W);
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
                    ye7.t1(this.currentAccount).X3.edit().putInt("popup_" + str, 1).apply();
                    ((x49) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((x49) findViewWithTag).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.O) {
                    ye7.t1(this.currentAccount).X3.edit().putInt("popup_" + str, 2).apply();
                    ((x49) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((x49) findViewWithTag2).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.Q) {
                    xnb xnbVar3 = (xnb) view;
                    boolean z2 = xnbVar3.e.h;
                    boolean z3 = !z2;
                    xnbVar3.setChecked(z3);
                    SharedPreferences.Editor edit = ye7.t1(this.currentAccount).X3.edit();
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
                SharedPreferences sharedPreferences2 = ye7.t1(this.currentAccount).X3;
                int g = ow6.g("smart_max_count_", str, sharedPreferences2, 2);
                int g2 = ow6.g("smart_delay_", str, sharedPreferences2, op7.J2);
                r9 = g != 0 ? g : (byte) 2;
                Activity parentActivity2 = getParentActivity();
                kx8 kx8Var = new kx8(this, str);
                Pattern pattern2 = jk.a;
                if (parentActivity2 != null) {
                    int i5 = brb.j5;
                    if (wqbVar != null) {
                        w0 = wqbVar.f(i5);
                        w02 = wqbVar.f(brb.h5);
                        wqbVar.f(brb.Aj);
                        wqbVar.f(brb.Ej);
                        wqbVar.f(brb.E8);
                        wqbVar.f(brb.G8);
                        wqbVar.f(brb.i6);
                        w03 = wqbVar.f(brb.Ji);
                        w04 = wqbVar.f(brb.Fi);
                        w05 = wqbVar.f(brb.Hi);
                    } else {
                        w0 = brb.w0(null, i5, false);
                        w02 = brb.w0(null, brb.h5, false);
                        brb.w0(null, brb.Aj, false);
                        brb.w0(null, brb.Ej, false);
                        brb.w0(null, brb.E8, false);
                        brb.w0(null, brb.G8, false);
                        brb.w0(null, brb.i6, false);
                        w03 = brb.w0(null, brb.Ji, false);
                        w04 = brb.w0(null, brb.Fi, false);
                        w05 = brb.w0(null, brb.Hi, false);
                    }
                    int i6 = w04;
                    int i7 = w05;
                    jcd jcdVar = new jcd(parentActivity2, wqbVar);
                    Object obj = jcdVar.b;
                    ((my0) obj).w0 = false;
                    tj tjVar = new tj(parentActivity2, wqbVar);
                    tjVar.setMinValue(0);
                    tjVar.setMaxValue(10);
                    tjVar.setTextColor(w0);
                    tjVar.setValue(r9 - 1);
                    tjVar.setWrapSelectorWheel(false);
                    tjVar.setFormatter(new e((byte) 28));
                    uj ujVar = new uj(parentActivity2, wqbVar);
                    ujVar.setMinValue(0);
                    ujVar.setMaxValue(10);
                    ujVar.setTextColor(w0);
                    ujVar.setValue((g2 / 60) - 1);
                    ujVar.setWrapSelectorWheel(false);
                    ujVar.setFormatter(new e((byte) 29));
                    ns7 ns7Var = new ns7(parentActivity2, wqbVar);
                    ns7Var.setMinValue(0);
                    ns7Var.setMaxValue(0);
                    ns7Var.setTextColor(w0);
                    ns7Var.setValue(0);
                    ns7Var.setWrapSelectorWheel(false);
                    ns7Var.setFormatter(new bh((byte) 0));
                    aj ajVar = new aj(parentActivity2, tjVar, ujVar, ns7Var, (byte) 5);
                    ajVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(parentActivity2);
                    ajVar.addView(frameLayout, dve.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView2 = new TextView(parentActivity2);
                    textView2.setText(nd6.M0(2131747816, null));
                    textView2.setTextColor(w0);
                    ht2.t(textView2, 1, 20.0f);
                    frameLayout.addView(textView2, dve.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView2.setOnTouchListener(new p8((byte) 5));
                    LinearLayout linearLayout = new LinearLayout(parentActivity2);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    ajVar.addView(linearLayout, dve.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    xb xbVar = new xb(parentActivity2, (byte) 5);
                    linearLayout.addView(tjVar, dve.l(0.4f, 0, op7.s4));
                    linearLayout.addView(ns7Var, dve.p(0, -2, 0.2f, 16));
                    linearLayout.addView(ujVar, dve.l(0.4f, 0, op7.s4));
                    xbVar.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
                    xbVar.setGravity(17);
                    xbVar.setTextColor(w03);
                    xbVar.setTextSize(1, 14.0f);
                    xbVar.setTypeface(hm.o());
                    int L = hm.L(8.0f);
                    xbVar.setBackgroundDrawable(brb.i0(L, L, L, L, i6, i7, i7));
                    xbVar.setText(nd6.M0(2131753827, null));
                    ajVar.addView(xbVar, dve.t(-1, 48, 83, 16, 15, 16, 16));
                    bh bhVar = new bh((byte) 18);
                    tjVar.setOnValueChangedListener(bhVar);
                    ujVar.setOnValueChangedListener(bhVar);
                    xbVar.setOnClickListener(new ch((Object) tjVar, (Object) ujVar, (Object) kx8Var, (Object) jcdVar, (byte) 0));
                    my0 my0Var = (my0) obj;
                    my0Var.O = ajVar;
                    my0Var.show();
                    my0Var.t0(w02);
                    my0Var.K(w02);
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
            str = i == 13 ? uri.equals(Settings.System.DEFAULT_RINGTONE_URI) ? nd6.M0(2131751532, null) : ringtone.getTitle(getParentActivity()) : uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? nd6.M0(2131744976, null) : ringtone.getTitle(getParentActivity());
            ringtone.stop();
        }
        SharedPreferences.Editor edit = ye7.t1(this.currentAccount).X3.edit();
        String p = nr7.p(this.f, this.h, false);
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
        nx8 nx8Var = this.c;
        if (nx8Var != null) {
            nx8Var.g(i == 13 ? this.S : this.H);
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
        if (fh3.D(j)) {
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
        if (fh3.B(j)) {
            this.G = -1;
        } else {
            int i4 = this.a0;
            this.a0 = i4 + 1;
            this.G = i4;
            if (fh3.D(j)) {
                int i5 = this.a0;
                this.a0 = i5 + 1;
                this.Q = i5;
            }
        }
        int i6 = this.a0;
        this.H = i6;
        this.a0 = i6 + 2;
        this.I = i6 + 1;
        if (fh3.y(j)) {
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
        if (fh3.y(j)) {
            TLRPC.Chat N0 = ye7.t1(this.currentAccount).N0(Long.valueOf(-j));
            if (de2.T(N0) && !N0.megagroup) {
                z = true;
                if (!fh3.B(j) || z) {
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
                if (fh3.D(j)) {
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
                boolean x = nr7.n(this.currentAccount).x(this.f, null, false, false);
                if (z2) {
                    SharedPreferences sharedPreferences = ye7.t1(this.currentAccount).X3;
                    String p = nr7.p(j, j2, false);
                    boolean contains = sharedPreferences.contains("notify2_" + p);
                    int g = ow6.g("notify2_", p, sharedPreferences, 0);
                    if (g == 0) {
                        if (contains) {
                            this.r = true;
                        } else {
                            this.r = nr7.n(this.currentAccount).x(this.f, null, false, false);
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
                op7.f(this.currentAccount).b(this, op7.f0);
                return super.onFragmentCreate();
            }
        }
        z = false;
        if (fh3.B(j)) {
        }
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        if (fh3.D(j)) {
        }
        int i112 = this.a0;
        this.V = i112;
        this.W = i112 + 1;
        int i122 = i112 + 3;
        this.a0 = i122;
        this.X = i112 + 2;
        if (z2) {
        }
        boolean x2 = nr7.n(this.currentAccount).x(this.f, null, false, false);
        if (z2) {
        }
        op7.f(this.currentAccount).b(this, op7.f0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.c0) {
            String p = nr7.p(this.f, this.h, false);
            ye7.t1(this.currentAccount).X3.edit().putBoolean("custom_" + p, true).apply();
        }
        op7.f(this.currentAccount).n(this, op7.f0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        hm.v3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - hm.L(42.0f)) / 2) + this.mSystemInsets.b, hm.L(6.0f), 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        hm.B2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, dve.e(42, 42, 53));
        }
        hm.v3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - hm.L(42.0f)) / 2) + this.mSystemInsets.b, hm.L(6.0f), 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
