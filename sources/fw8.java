// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fw8 extends e6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ProfileActivity b;

    public fw8(ProfileActivity profileActivity, Context context) {
        this.b = profileActivity;
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String, te] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // e6
    public final void b(int i) {
        long j;
        int i2;
        ?? r6;
        int i3;
        int i4;
        String str;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        eka ekaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                dv8 dv8Var = profileActivity.R;
                if (dv8Var == null || (ekaVar = dv8Var.z0) == null || !ekaVar.s0) {
                    profileActivity.finishFragment();
                    return;
                } else {
                    profileActivity.c4();
                    return;
                }
            }
            if (i == 2) {
                profileActivity.n3(false);
                return;
            }
            final byte b = 1;
            if (i == 1) {
                s8d b2 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", b2.id);
                bundle.putBoolean("addContact", true);
                nu2 nu2Var = new nu2(bundle, profileActivity.D0);
                nu2Var.S = new zu8(profileActivity, b2);
                profileActivity.presentFragment(nu2Var);
                return;
            }
            if (i == 3) {
                Bundle l = of4.l(3, "onlySelect", "dialogsType", true);
                l.putString("selectAlertString", rf6.M0(2131745153, null));
                l.putString("selectAlertStringGroup", rf6.M0(2131745154, null));
                jl3 jl3Var = new jl3(l);
                jl3Var.H2 = profileActivity;
                profileActivity.presentFragment(jl3Var);
                return;
            }
            if (i == 4) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", profileActivity.h1);
                profileActivity.presentFragment(new nu2(bundle2, profileActivity.D0));
                return;
            }
            byte b3 = 18;
            if (i == 5) {
                s8d b22 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                if (b22 == null || profileActivity.getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                String M0 = rf6.M0(2131751475, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131754056, null);
                alertDialog$Builder.j(rf6.M0(2131751521, null), new ga8(this, b22, b3));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                profileActivity.showDialog(bfVar);
                TextView textView = (TextView) bfVar.d(-1);
                if (textView != null) {
                    bwe.X(textView, ave.k7, profileActivity.D0);
                    return;
                }
                return;
            }
            if (i == 7) {
                profileActivity.h3(false);
                return;
            }
            if (i == 45) {
                profileActivity.h3(true);
                return;
            }
            if (i == 46) {
                if (!profileActivity.getUserConfig().p()) {
                    Activity parentActivity = profileActivity.getParentActivity();
                    i11 = ((e) profileActivity).currentAccount;
                    new gq8(profileActivity, parentActivity, i11, false, 41, false, null).show();
                    return;
                }
                wue wueVar = profileActivity.D0;
                nv8 nv8Var = new nv8(this, b);
                Pattern pattern = sk.a;
                Context context = this.a;
                if (context != null) {
                    boolean[] zArr = new boolean[1];
                    sy0 g = dd8.g(1, null, context, false);
                    fy0 fy0Var = g.z0;
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    linearLayout.setClipChildren(false);
                    linearLayout.setClipToPadding(false);
                    d79 d79Var = new d79(context);
                    linearLayout.addView(d79Var, g2i.t(ws7.u1, ws7.u1, 17, 0, 21, 0, 11));
                    d79Var.f(R.raw.raised_hand, ws7.u1, ws7.u1, null);
                    d79Var.setAutoRepeat(false);
                    d79Var.d();
                    TextView textView2 = new TextView(context);
                    textView2.setTypeface(pm.o());
                    textView2.setGravity(17);
                    textView2.setText(rf6.M0(2131751345, null));
                    textView2.setTextSize(1, 20.0f);
                    int i12 = ave.A6;
                    bwe.X(textView2, i12, wueVar);
                    linearLayout.addView(textView2, g2i.t(-1, -2, 17, 20, 0, 20, 14));
                    hq8 hq8Var = new hq8(context, wueVar);
                    hq8Var.a.l(rf6.M0(2131751344, null), false);
                    hq8Var.b.setText(rf6.M0(2131751341, null));
                    hq8Var.d.setVisibility(8);
                    ImageView imageView = hq8Var.c;
                    imageView.setImageResource(R.drawable.menu_photo_off_24);
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                    bwe.s(imageView, i12, wueVar, mode);
                    linearLayout.addView(hq8Var, g2i.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    hq8 hq8Var2 = new hq8(context, wueVar);
                    hq8Var2.a.l(rf6.M0(2131751343, null), false);
                    hq8Var2.b.setText(rf6.M0(2131751340, null));
                    hq8Var2.d.setVisibility(8);
                    ImageView imageView2 = hq8Var2.c;
                    imageView2.setImageResource(R.drawable.menu_share_off_24);
                    bwe.s(imageView2, i12, wueVar, mode);
                    linearLayout.addView(hq8Var2, g2i.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    hq8 hq8Var3 = new hq8(context, wueVar);
                    hq8Var3.a.l(rf6.M0(2131751342, null), false);
                    hq8Var3.b.setText(rf6.M0(2131751339, null));
                    hq8Var3.d.setVisibility(8);
                    ImageView imageView3 = hq8Var3.c;
                    imageView3.setImageResource(R.drawable.menu_download_off_24);
                    bwe.s(imageView3, i12, wueVar, mode);
                    linearLayout.addView(hq8Var3, g2i.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                    k61 k61Var = new k61(wueVar, context, true);
                    k61Var.setOnClickListener(new s(zArr, fy0Var, (byte) 16));
                    k61Var.f();
                    k61Var.i(rf6.M0(2131751346, null), false, true);
                    linearLayout.addView(k61Var, g2i.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                    g.Q = linearLayout;
                    g.show();
                    g.n(new cf2(zArr, nv8Var, (byte) 25));
                    return;
                }
                return;
            }
            if (i == 47) {
                profileActivity.getMessagesController().w5(profileActivity.h1, 0, false, new xo2(profileActivity, r9, b));
                return;
            }
            final byte b4 = 0;
            if (i == 23) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                String J0 = rf6.J0(1, "DeleteTopics");
                bf bfVar2 = alertDialog$Builder2.a;
                bfVar2.V = J0;
                i10 = ((e) profileActivity).currentAccount;
                fyb g2 = gg7.w1(i10).m4.g(profileActivity.i1, profileActivity.j1);
                bfVar2.X = rf6.a0("DeleteSelectedTopic", null, 2131751421, g2 == null ? "topic" : g2.title);
                alertDialog$Builder2.j(rf6.M0(2131751521, null), new te(this) { // from class: dw8
                    public final /* synthetic */ fw8 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                    @Override // te
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void q(bf bfVar3, int i13) {
                        fo5 fo5Var;
                        fo5 fo5Var2;
                        fo5 fo5Var3;
                        fo5 fo5Var4;
                        int i14;
                        int i15;
                        boolean z;
                        pf7 pf7Var;
                        TLRPC.Photo photo;
                        byte b5 = b4;
                        fw8 fw8Var = this.b;
                        switch (b5) {
                            case 0:
                                ArrayList arrayList = new ArrayList();
                                ProfileActivity profileActivity2 = fw8Var.b;
                                arrayList.add(Integer.valueOf((int) profileActivity2.j1));
                                profileActivity2.getMessagesController().m4.e(arrayList, profileActivity2.i1);
                                profileActivity2.M1 = (byte) 0;
                                fo5Var = ((e) profileActivity2).parentLayout;
                                if (fo5Var != null) {
                                    fo5Var2 = ((e) profileActivity2).parentLayout;
                                    if (fo5Var2.getFragmentStack() != null) {
                                        for (int i16 = 0; i16 < fo5Var3.getFragmentStack().size(); i16++) {
                                            fo5Var4 = ((e) profileActivity2).parentLayout;
                                            e eVar = (e) fo5Var4.getFragmentStack().get(i16);
                                            if ((eVar instanceof wu1) && ((wu1) eVar).b() == profileActivity2.j1) {
                                                eVar.removeSelfFromStack();
                                            }
                                        }
                                    }
                                }
                                profileActivity2.finishFragment();
                                Activity parentActivity2 = profileActivity2.getParentActivity();
                                if (parentActivity2 != null) {
                                    new j41(w21.a(parentActivity2), profileActivity2.D0).Q(R.raw.ic_delete, 36, rf6.J0(1, "TopicsDeleted")).j();
                                }
                                bfVar3.dismiss();
                                break;
                            case 1:
                                ProfileActivity profileActivity3 = fw8Var.b;
                                i14 = ((e) profileActivity3).currentAccount;
                                if (gg7.w1(i14).B2()) {
                                    i15 = ((e) profileActivity3).currentAccount;
                                    rzg.b(i15);
                                    break;
                                } else {
                                    profileActivity3.m1 = true;
                                    profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().b2(Long.valueOf(profileActivity3.h1)));
                                    break;
                                }
                            default:
                                ProfileActivity profileActivity4 = fw8Var.b;
                                int realPosition = profileActivity4.r0.getRealPosition();
                                TLRPC.Photo F = profileActivity4.r0.F(realPosition);
                                t8d t8dVar = profileActivity4.z2;
                                if (profileActivity4.M2 == null || realPosition != 0) {
                                    if (profileActivity4.E5 && F != null && t8dVar != null && (photo = t8dVar.fallback_photo) != null && photo.id == F.id) {
                                        t8dVar.fallback_photo = null;
                                        t8dVar.flags &= -4194305;
                                        profileActivity4.getMessagesStorage().r2(t8dVar, true);
                                        profileActivity4.B4(false);
                                    }
                                    if (profileActivity4.r0.getRealCount() == 1) {
                                        profileActivity4.Q3(true);
                                    }
                                    if (F == null || profileActivity4.r0.getRealPosition() == 0) {
                                        TLRPC.Photo F2 = profileActivity4.r0.F(1);
                                        if (F2 != null) {
                                            profileActivity4.getUserConfig().f().photo = new r9d();
                                            TLRPC.PhotoSize y = le4.y(F2.sizes, 90, false, null, false);
                                            TLRPC.PhotoSize y2 = le4.y(F2.sizes, 1000, false, null, false);
                                            if (y != null && y2 != null) {
                                                profileActivity4.getUserConfig().f().photo.photo_small = y.location;
                                                profileActivity4.getUserConfig().f().photo.photo_big = y2.location;
                                            }
                                        } else {
                                            profileActivity4.getUserConfig().f().photo = new s9d();
                                        }
                                        profileActivity4.getMessagesController().k0(null);
                                    } else {
                                        x4c x4cVar = new x4c((byte) 0);
                                        x4cVar.id = F.id;
                                        x4cVar.access_hash = F.access_hash;
                                        byte[] bArr = F.file_reference;
                                        x4cVar.file_reference = bArr;
                                        if (bArr == null) {
                                            x4cVar.file_reference = new byte[0];
                                        }
                                        profileActivity4.getMessagesController().k0(x4cVar);
                                        wi7 messagesStorage = profileActivity4.getMessagesStorage();
                                        messagesStorage.a.b(new zg7(messagesStorage, profileActivity4.h1, F.id, (byte) 0));
                                    }
                                    fc5 fc5Var = profileActivity4.r0;
                                    ArrayList arrayList2 = fc5Var.b1;
                                    ArrayList arrayList3 = fc5Var.Z0;
                                    if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                        z = false;
                                    } else {
                                        TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                        if (photo2 == null || (pf7Var = fc5Var.W0) == null) {
                                            arrayList3.remove(realPosition);
                                            fc5Var.Y0.remove(realPosition);
                                            fc5Var.X0.remove(realPosition);
                                            fc5Var.a1.remove(realPosition);
                                            arrayList2.remove(realPosition);
                                            fc5Var.c1.remove(realPosition);
                                            fc5Var.d1.remove(realPosition);
                                            fc5Var.e1.remove(realPosition);
                                            fc5Var.h1.delete(realPosition);
                                            fc5Var.f1.remove(realPosition);
                                            if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                fc5Var.T0 = (tq5) arrayList2.get(0);
                                                fc5Var.U0 = null;
                                                fc5Var.V0 = null;
                                            }
                                            fc5Var.H0.g();
                                            z = arrayList3.isEmpty();
                                        } else {
                                            pf7Var.e(photo2.id);
                                            z = true;
                                        }
                                    }
                                    if (z || profileActivity4.r0.getRealCount() <= 0) {
                                        profileActivity4.r0.setVisibility(8);
                                        profileActivity4.i0.setForegroundAlpha(1.0f);
                                        profileActivity4.b0.setVisibility(0);
                                        profileActivity4.L0 = true;
                                        View m = profileActivity4.c.m(0);
                                        if (m != null) {
                                            profileActivity4.a.C0(0, m.getTop() - profileActivity4.r2(), t43.h);
                                            break;
                                        }
                                    }
                                } else {
                                    profileActivity4.u0.a();
                                    if (profileActivity4.D6 != 0) {
                                        profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.D6, true);
                                    }
                                    profileActivity4.s2 = (pm.S1() || profileActivity4.r2 || !profileActivity4.i0.getImageReceiver().D() || pm.E1()) ? false : true;
                                    profileActivity4.M2 = null;
                                    profileActivity4.N2 = null;
                                    fc5 fc5Var2 = profileActivity4.r0;
                                    fc5Var2.L0 = true;
                                    fc5Var2.O0 = profileActivity4.O2;
                                    fc5Var2.u1 = null;
                                    fc5Var2.v1 = null;
                                    fc5Var2.setCreateThumbFromParent(false);
                                    profileActivity4.B4(true);
                                    profileActivity4.Z3(false, true);
                                    ws7 notificationCenter = profileActivity4.getNotificationCenter();
                                    int i17 = gg7.A5;
                                    notificationCenter.k(2, Integer.valueOf(gg7.A5));
                                    profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                    profileActivity4.getUserConfig().u(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                alertDialog$Builder2.g(rf6.M0(2131752532, null), new h58((byte) 15));
                bfVar2.show();
                TextView textView3 = (TextView) bfVar2.d(-1);
                if (textView3 != null) {
                    bwe.X(textView3, ave.k7, null);
                    return;
                }
                return;
            }
            if (i == 24) {
                bg9.A0(profileActivity.a(), profileActivity);
                return;
            }
            if (i == 12) {
                if (profileActivity.t1) {
                    profileActivity.presentFragment(y4f.m0(profileActivity.i1, profileActivity.j1));
                    return;
                }
                Bundle bundle3 = new Bundle();
                long j2 = profileActivity.i1;
                if (j2 != 0) {
                    bundle3.putLong("chat_id", j2);
                } else if (profileActivity.v2) {
                    bundle3.putLong("user_id", profileActivity.h1);
                }
                u92 u92Var = new u92(bundle3);
                lqb lqbVar = profileActivity.y2;
                if (lqbVar != null) {
                    u92Var.x0(lqbVar);
                } else {
                    u92Var.y0(profileActivity.z2);
                }
                profileActivity.presentFragment(u92Var);
                return;
            }
            if (i == 41) {
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            }
            if (i == 9) {
                s8d b23 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                if (b23 != null) {
                    Bundle l2 = of4.l(2, "onlySelect", "dialogsType", true);
                    l2.putBoolean("resetDelegate", false);
                    l2.putBoolean("closeFragment", false);
                    jl3 jl3Var2 = new jl3(l2);
                    jl3Var2.H2 = new da8((Object) this, (Object) b23, (Object) jl3Var2, (byte) 3);
                    profileActivity.presentFragment(jl3Var2);
                    return;
                }
                return;
            }
            if (i == 10) {
                profileActivity.s3();
                return;
            }
            if (i == 14) {
                try {
                    if (profileActivity.H2 != null) {
                        j = nth.E(r0.id);
                    } else {
                        j = profileActivity.h1;
                        if (j == 0) {
                            long j3 = profileActivity.i1;
                            if (j3 == 0) {
                                return;
                            } else {
                                j = -j3;
                            }
                        }
                    }
                    cw6 mediaDataController = profileActivity.getMediaDataController();
                    Pattern pattern2 = cw6.X1;
                    mediaDataController.A0(j, 0, null);
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            }
            if (i == 15) {
                i2 = 16;
            } else {
                if (i != 16) {
                    if (i == 17) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("chat_id", profileActivity.i1);
                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                        bundle4.putBoolean("open_search", true);
                        ig2 ig2Var = new ig2(bundle4);
                        ig2Var.J0(profileActivity.y2);
                        profileActivity.presentFragment(ig2Var);
                        return;
                    }
                    if (i == 18) {
                        profileActivity.v3();
                        return;
                    }
                    if (i == 19) {
                        profileActivity.presentFragment(t4b.l0(false, profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.i1))));
                        return;
                    }
                    if (i == 22) {
                        profileActivity.z3();
                        return;
                    }
                    if (i == 38) {
                        profileActivity.p3();
                        return;
                    }
                    if (i == 48) {
                        e3g e3gVar = new e3g(profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1)));
                        e3gVar.j0 = true;
                        profileActivity.presentFragment(e3gVar);
                        return;
                    }
                    if (i == 39) {
                        Bundle h = dd8.h(2, TeXSymbolParser.TYPE_ATTR);
                        h.putLong("dialog_id", -profileActivity.i1);
                        jq6 jq6Var = new jq6(h, null);
                        jq6Var.c = profileActivity.y2;
                        profileActivity.presentFragment(jq6Var);
                        return;
                    }
                    if (i == 20) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                        String M02 = rf6.M0(2131754031, null);
                        bf bfVar3 = alertDialog$Builder3.a;
                        bfVar3.V = M02;
                        bfVar3.X = rf6.M0(2131754032, null);
                        alertDialog$Builder3.j(rf6.M0(2131744333, null), new te(this) { // from class: dw8
                            public final /* synthetic */ fw8 b;

                            {
                                this.b = this;
                            }

                            /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                            @Override // te
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void q(bf bfVar32, int i13) {
                                fo5 fo5Var;
                                fo5 fo5Var2;
                                fo5 fo5Var3;
                                fo5 fo5Var4;
                                int i14;
                                int i15;
                                boolean z;
                                pf7 pf7Var;
                                TLRPC.Photo photo;
                                byte b5 = b;
                                fw8 fw8Var = this.b;
                                switch (b5) {
                                    case 0:
                                        ArrayList arrayList = new ArrayList();
                                        ProfileActivity profileActivity2 = fw8Var.b;
                                        arrayList.add(Integer.valueOf((int) profileActivity2.j1));
                                        profileActivity2.getMessagesController().m4.e(arrayList, profileActivity2.i1);
                                        profileActivity2.M1 = (byte) 0;
                                        fo5Var = ((e) profileActivity2).parentLayout;
                                        if (fo5Var != null) {
                                            fo5Var2 = ((e) profileActivity2).parentLayout;
                                            if (fo5Var2.getFragmentStack() != null) {
                                                for (int i16 = 0; i16 < fo5Var3.getFragmentStack().size(); i16++) {
                                                    fo5Var4 = ((e) profileActivity2).parentLayout;
                                                    e eVar = (e) fo5Var4.getFragmentStack().get(i16);
                                                    if ((eVar instanceof wu1) && ((wu1) eVar).b() == profileActivity2.j1) {
                                                        eVar.removeSelfFromStack();
                                                    }
                                                }
                                            }
                                        }
                                        profileActivity2.finishFragment();
                                        Activity parentActivity2 = profileActivity2.getParentActivity();
                                        if (parentActivity2 != null) {
                                            new j41(w21.a(parentActivity2), profileActivity2.D0).Q(R.raw.ic_delete, 36, rf6.J0(1, "TopicsDeleted")).j();
                                        }
                                        bfVar32.dismiss();
                                        break;
                                    case 1:
                                        ProfileActivity profileActivity3 = fw8Var.b;
                                        i14 = ((e) profileActivity3).currentAccount;
                                        if (gg7.w1(i14).B2()) {
                                            i15 = ((e) profileActivity3).currentAccount;
                                            rzg.b(i15);
                                            break;
                                        } else {
                                            profileActivity3.m1 = true;
                                            profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().b2(Long.valueOf(profileActivity3.h1)));
                                            break;
                                        }
                                    default:
                                        ProfileActivity profileActivity4 = fw8Var.b;
                                        int realPosition = profileActivity4.r0.getRealPosition();
                                        TLRPC.Photo F = profileActivity4.r0.F(realPosition);
                                        t8d t8dVar = profileActivity4.z2;
                                        if (profileActivity4.M2 == null || realPosition != 0) {
                                            if (profileActivity4.E5 && F != null && t8dVar != null && (photo = t8dVar.fallback_photo) != null && photo.id == F.id) {
                                                t8dVar.fallback_photo = null;
                                                t8dVar.flags &= -4194305;
                                                profileActivity4.getMessagesStorage().r2(t8dVar, true);
                                                profileActivity4.B4(false);
                                            }
                                            if (profileActivity4.r0.getRealCount() == 1) {
                                                profileActivity4.Q3(true);
                                            }
                                            if (F == null || profileActivity4.r0.getRealPosition() == 0) {
                                                TLRPC.Photo F2 = profileActivity4.r0.F(1);
                                                if (F2 != null) {
                                                    profileActivity4.getUserConfig().f().photo = new r9d();
                                                    TLRPC.PhotoSize y = le4.y(F2.sizes, 90, false, null, false);
                                                    TLRPC.PhotoSize y2 = le4.y(F2.sizes, 1000, false, null, false);
                                                    if (y != null && y2 != null) {
                                                        profileActivity4.getUserConfig().f().photo.photo_small = y.location;
                                                        profileActivity4.getUserConfig().f().photo.photo_big = y2.location;
                                                    }
                                                } else {
                                                    profileActivity4.getUserConfig().f().photo = new s9d();
                                                }
                                                profileActivity4.getMessagesController().k0(null);
                                            } else {
                                                x4c x4cVar = new x4c((byte) 0);
                                                x4cVar.id = F.id;
                                                x4cVar.access_hash = F.access_hash;
                                                byte[] bArr = F.file_reference;
                                                x4cVar.file_reference = bArr;
                                                if (bArr == null) {
                                                    x4cVar.file_reference = new byte[0];
                                                }
                                                profileActivity4.getMessagesController().k0(x4cVar);
                                                wi7 messagesStorage = profileActivity4.getMessagesStorage();
                                                messagesStorage.a.b(new zg7(messagesStorage, profileActivity4.h1, F.id, (byte) 0));
                                            }
                                            fc5 fc5Var = profileActivity4.r0;
                                            ArrayList arrayList2 = fc5Var.b1;
                                            ArrayList arrayList3 = fc5Var.Z0;
                                            if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                                z = false;
                                            } else {
                                                TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                                if (photo2 == null || (pf7Var = fc5Var.W0) == null) {
                                                    arrayList3.remove(realPosition);
                                                    fc5Var.Y0.remove(realPosition);
                                                    fc5Var.X0.remove(realPosition);
                                                    fc5Var.a1.remove(realPosition);
                                                    arrayList2.remove(realPosition);
                                                    fc5Var.c1.remove(realPosition);
                                                    fc5Var.d1.remove(realPosition);
                                                    fc5Var.e1.remove(realPosition);
                                                    fc5Var.h1.delete(realPosition);
                                                    fc5Var.f1.remove(realPosition);
                                                    if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                        fc5Var.T0 = (tq5) arrayList2.get(0);
                                                        fc5Var.U0 = null;
                                                        fc5Var.V0 = null;
                                                    }
                                                    fc5Var.H0.g();
                                                    z = arrayList3.isEmpty();
                                                } else {
                                                    pf7Var.e(photo2.id);
                                                    z = true;
                                                }
                                            }
                                            if (z || profileActivity4.r0.getRealCount() <= 0) {
                                                profileActivity4.r0.setVisibility(8);
                                                profileActivity4.i0.setForegroundAlpha(1.0f);
                                                profileActivity4.b0.setVisibility(0);
                                                profileActivity4.L0 = true;
                                                View m = profileActivity4.c.m(0);
                                                if (m != null) {
                                                    profileActivity4.a.C0(0, m.getTop() - profileActivity4.r2(), t43.h);
                                                    break;
                                                }
                                            }
                                        } else {
                                            profileActivity4.u0.a();
                                            if (profileActivity4.D6 != 0) {
                                                profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.D6, true);
                                            }
                                            profileActivity4.s2 = (pm.S1() || profileActivity4.r2 || !profileActivity4.i0.getImageReceiver().D() || pm.E1()) ? false : true;
                                            profileActivity4.M2 = null;
                                            profileActivity4.N2 = null;
                                            fc5 fc5Var2 = profileActivity4.r0;
                                            fc5Var2.L0 = true;
                                            fc5Var2.O0 = profileActivity4.O2;
                                            fc5Var2.u1 = null;
                                            fc5Var2.v1 = null;
                                            fc5Var2.setCreateThumbFromParent(false);
                                            profileActivity4.B4(true);
                                            profileActivity4.Z3(false, true);
                                            ws7 notificationCenter = profileActivity4.getNotificationCenter();
                                            int i17 = gg7.A5;
                                            notificationCenter.k(2, Integer.valueOf(gg7.A5));
                                            profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                            profileActivity4.getUserConfig().u(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder3.g(rf6.M0(2131752532, null), null);
                        profileActivity.showDialog(bfVar3);
                        return;
                    }
                    if (i == 44) {
                        i9 = ((e) profileActivity).currentAccount;
                        cv0.l(i9, profileActivity.h1);
                        return;
                    }
                    if (i == 21) {
                        if (profileActivity.getParentActivity() != null) {
                            if ((Build.VERSION.SDK_INT <= 28 || n21.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                return;
                            }
                            fc5 fc5Var = profileActivity.r0;
                            tq5 D = fc5Var.D(fc5Var.getRealPosition());
                            if (D != null) {
                                boolean z = D.p == 2;
                                i8 = ((e) profileActivity).currentAccount;
                                le4.I(i8);
                                File M = le4.M(D.f, z ? "mp4" : null, true, true);
                                if (z && !M.exists()) {
                                    M = new File(le4.B(0), le4.t("mp4", D.f));
                                }
                                if (M.exists()) {
                                    MediaController.b0(M.toString(), profileActivity.getParentActivity(), 0, null, null, new va(this, z, (byte) 5));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (i == 30) {
                        profileActivity.presentFragment(new UserInfoActivity());
                        return;
                    }
                    if (i == 40) {
                        w98 w98Var = new w98();
                        w98Var.L = profileActivity;
                        profileActivity.presentFragment(w98Var);
                        return;
                    }
                    if (i == 42) {
                        if (pm.g(profileActivity.getMessagesController().S2 + "/" + iif.p(profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1))))) {
                            j41.b0(profileActivity).k(false).j();
                            return;
                        }
                        return;
                    }
                    if (i == 43) {
                        profileActivity.presentFragment(new yf1(null));
                        return;
                    }
                    if (i == 31) {
                        profileActivity.presentFragment(new wl6(null));
                        return;
                    }
                    if (i != 33) {
                        if (i == 34) {
                            i3 = ((e) profileActivity).currentAccount;
                            if (gg7.w1(i3).B2()) {
                                i6 = ((e) profileActivity).currentAccount;
                                rzg.b(i6);
                                return;
                            }
                            int realPosition = profileActivity.r0.getRealPosition();
                            tq5 D2 = profileActivity.r0.D(realPosition);
                            if (D2 != null) {
                                i4 = ((e) profileActivity).currentAccount;
                                le4.I(i4);
                                Drawable[] drawableArr = PhotoViewer.m9;
                                File M2 = le4.M(D2.f, PhotoViewer.n0(D2), true, true);
                                r9 = D2.p == 2;
                                if (r9) {
                                    tq5 G = profileActivity.r0.G(realPosition);
                                    i5 = ((e) profileActivity).currentAccount;
                                    le4.I(i5);
                                    str = le4.M(G == null ? null : G.f, PhotoViewer.n0(G), true, true).getAbsolutePath();
                                } else {
                                    str = null;
                                }
                                profileActivity.u0.p(M2.getAbsolutePath(), str, r9);
                                return;
                            }
                            return;
                        }
                        if (i != 35) {
                            if (i == 36) {
                                profileActivity.u3();
                                return;
                            }
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                        fc5 fc5Var2 = profileActivity.r0;
                        tq5 D3 = fc5Var2.D(fc5Var2.getRealPosition());
                        if (D3 != null) {
                            byte b5 = D3.p;
                            bf bfVar4 = alertDialog$Builder4.a;
                            if (b5 == 2) {
                                r6 = 0;
                                bfVar4.V = rf6.M0(2131754036, null);
                                bfVar4.X = rf6.M0(2131754038, null);
                            } else {
                                r6 = 0;
                                bfVar4.V = rf6.M0(2131754047, null);
                                bfVar4.X = rf6.M0(2131754049, null);
                            }
                            final byte b6 = 2;
                            alertDialog$Builder4.j(rf6.M0(2131751521, r6), new te(this) { // from class: dw8
                                public final /* synthetic */ fw8 b;

                                {
                                    this.b = this;
                                }

                                /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                                @Override // te
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void q(bf bfVar32, int i13) {
                                    fo5 fo5Var;
                                    fo5 fo5Var2;
                                    fo5 fo5Var3;
                                    fo5 fo5Var4;
                                    int i14;
                                    int i15;
                                    boolean z2;
                                    pf7 pf7Var;
                                    TLRPC.Photo photo;
                                    byte b52 = b6;
                                    fw8 fw8Var = this.b;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList = new ArrayList();
                                            ProfileActivity profileActivity2 = fw8Var.b;
                                            arrayList.add(Integer.valueOf((int) profileActivity2.j1));
                                            profileActivity2.getMessagesController().m4.e(arrayList, profileActivity2.i1);
                                            profileActivity2.M1 = (byte) 0;
                                            fo5Var = ((e) profileActivity2).parentLayout;
                                            if (fo5Var != null) {
                                                fo5Var2 = ((e) profileActivity2).parentLayout;
                                                if (fo5Var2.getFragmentStack() != null) {
                                                    for (int i16 = 0; i16 < fo5Var3.getFragmentStack().size(); i16++) {
                                                        fo5Var4 = ((e) profileActivity2).parentLayout;
                                                        e eVar = (e) fo5Var4.getFragmentStack().get(i16);
                                                        if ((eVar instanceof wu1) && ((wu1) eVar).b() == profileActivity2.j1) {
                                                            eVar.removeSelfFromStack();
                                                        }
                                                    }
                                                }
                                            }
                                            profileActivity2.finishFragment();
                                            Activity parentActivity2 = profileActivity2.getParentActivity();
                                            if (parentActivity2 != null) {
                                                new j41(w21.a(parentActivity2), profileActivity2.D0).Q(R.raw.ic_delete, 36, rf6.J0(1, "TopicsDeleted")).j();
                                            }
                                            bfVar32.dismiss();
                                            break;
                                        case 1:
                                            ProfileActivity profileActivity3 = fw8Var.b;
                                            i14 = ((e) profileActivity3).currentAccount;
                                            if (gg7.w1(i14).B2()) {
                                                i15 = ((e) profileActivity3).currentAccount;
                                                rzg.b(i15);
                                                break;
                                            } else {
                                                profileActivity3.m1 = true;
                                                profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().b2(Long.valueOf(profileActivity3.h1)));
                                                break;
                                            }
                                        default:
                                            ProfileActivity profileActivity4 = fw8Var.b;
                                            int realPosition2 = profileActivity4.r0.getRealPosition();
                                            TLRPC.Photo F = profileActivity4.r0.F(realPosition2);
                                            t8d t8dVar = profileActivity4.z2;
                                            if (profileActivity4.M2 == null || realPosition2 != 0) {
                                                if (profileActivity4.E5 && F != null && t8dVar != null && (photo = t8dVar.fallback_photo) != null && photo.id == F.id) {
                                                    t8dVar.fallback_photo = null;
                                                    t8dVar.flags &= -4194305;
                                                    profileActivity4.getMessagesStorage().r2(t8dVar, true);
                                                    profileActivity4.B4(false);
                                                }
                                                if (profileActivity4.r0.getRealCount() == 1) {
                                                    profileActivity4.Q3(true);
                                                }
                                                if (F == null || profileActivity4.r0.getRealPosition() == 0) {
                                                    TLRPC.Photo F2 = profileActivity4.r0.F(1);
                                                    if (F2 != null) {
                                                        profileActivity4.getUserConfig().f().photo = new r9d();
                                                        TLRPC.PhotoSize y = le4.y(F2.sizes, 90, false, null, false);
                                                        TLRPC.PhotoSize y2 = le4.y(F2.sizes, 1000, false, null, false);
                                                        if (y != null && y2 != null) {
                                                            profileActivity4.getUserConfig().f().photo.photo_small = y.location;
                                                            profileActivity4.getUserConfig().f().photo.photo_big = y2.location;
                                                        }
                                                    } else {
                                                        profileActivity4.getUserConfig().f().photo = new s9d();
                                                    }
                                                    profileActivity4.getMessagesController().k0(null);
                                                } else {
                                                    x4c x4cVar = new x4c((byte) 0);
                                                    x4cVar.id = F.id;
                                                    x4cVar.access_hash = F.access_hash;
                                                    byte[] bArr = F.file_reference;
                                                    x4cVar.file_reference = bArr;
                                                    if (bArr == null) {
                                                        x4cVar.file_reference = new byte[0];
                                                    }
                                                    profileActivity4.getMessagesController().k0(x4cVar);
                                                    wi7 messagesStorage = profileActivity4.getMessagesStorage();
                                                    messagesStorage.a.b(new zg7(messagesStorage, profileActivity4.h1, F.id, (byte) 0));
                                                }
                                                fc5 fc5Var3 = profileActivity4.r0;
                                                ArrayList arrayList2 = fc5Var3.b1;
                                                ArrayList arrayList3 = fc5Var3.Z0;
                                                if (realPosition2 < 0 || realPosition2 >= arrayList3.size()) {
                                                    z2 = false;
                                                } else {
                                                    TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition2);
                                                    if (photo2 == null || (pf7Var = fc5Var3.W0) == null) {
                                                        arrayList3.remove(realPosition2);
                                                        fc5Var3.Y0.remove(realPosition2);
                                                        fc5Var3.X0.remove(realPosition2);
                                                        fc5Var3.a1.remove(realPosition2);
                                                        arrayList2.remove(realPosition2);
                                                        fc5Var3.c1.remove(realPosition2);
                                                        fc5Var3.d1.remove(realPosition2);
                                                        fc5Var3.e1.remove(realPosition2);
                                                        fc5Var3.h1.delete(realPosition2);
                                                        fc5Var3.f1.remove(realPosition2);
                                                        if (realPosition2 == 0 && !arrayList2.isEmpty()) {
                                                            fc5Var3.T0 = (tq5) arrayList2.get(0);
                                                            fc5Var3.U0 = null;
                                                            fc5Var3.V0 = null;
                                                        }
                                                        fc5Var3.H0.g();
                                                        z2 = arrayList3.isEmpty();
                                                    } else {
                                                        pf7Var.e(photo2.id);
                                                        z2 = true;
                                                    }
                                                }
                                                if (z2 || profileActivity4.r0.getRealCount() <= 0) {
                                                    profileActivity4.r0.setVisibility(8);
                                                    profileActivity4.i0.setForegroundAlpha(1.0f);
                                                    profileActivity4.b0.setVisibility(0);
                                                    profileActivity4.L0 = true;
                                                    View m = profileActivity4.c.m(0);
                                                    if (m != null) {
                                                        profileActivity4.a.C0(0, m.getTop() - profileActivity4.r2(), t43.h);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                profileActivity4.u0.a();
                                                if (profileActivity4.D6 != 0) {
                                                    profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.D6, true);
                                                }
                                                profileActivity4.s2 = (pm.S1() || profileActivity4.r2 || !profileActivity4.i0.getImageReceiver().D() || pm.E1()) ? false : true;
                                                profileActivity4.M2 = null;
                                                profileActivity4.N2 = null;
                                                fc5 fc5Var22 = profileActivity4.r0;
                                                fc5Var22.L0 = true;
                                                fc5Var22.O0 = profileActivity4.O2;
                                                fc5Var22.u1 = null;
                                                fc5Var22.v1 = null;
                                                fc5Var22.setCreateThumbFromParent(false);
                                                profileActivity4.B4(true);
                                                profileActivity4.Z3(false, true);
                                                ws7 notificationCenter = profileActivity4.getNotificationCenter();
                                                int i17 = gg7.A5;
                                                notificationCenter.k(2, Integer.valueOf(gg7.A5));
                                                profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                                profileActivity4.getUserConfig().u(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder4.g(rf6.M0(2131752532, r6), r6);
                            profileActivity.showDialog(bfVar4);
                            TextView textView4 = (TextView) bfVar4.d(-1);
                            if (textView4 != null) {
                                bwe.X(textView4, ave.k7, profileActivity.D0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int realPosition2 = profileActivity.r0.getRealPosition();
                    TLRPC.Photo F = profileActivity.r0.F(realPosition2);
                    if (F != null) {
                        fc5 fc5Var3 = profileActivity.r0;
                        ArrayList arrayList = fc5Var3.f1;
                        ArrayList arrayList2 = fc5Var3.e1;
                        ArrayList arrayList3 = fc5Var3.d1;
                        ArrayList arrayList4 = fc5Var3.c1;
                        ArrayList arrayList5 = fc5Var3.a1;
                        ArrayList arrayList6 = fc5Var3.Y0;
                        ArrayList arrayList7 = fc5Var3.b1;
                        ArrayList arrayList8 = fc5Var3.Z0;
                        pf7 pf7Var = fc5Var3.W0;
                        if (pf7Var != null) {
                            pf7Var.c(realPosition2);
                        } else if (realPosition2 > 0 && realPosition2 < arrayList8.size()) {
                            fc5Var3.g1++;
                            TLRPC.Photo photo = (TLRPC.Photo) arrayList8.get(realPosition2);
                            arrayList8.remove(realPosition2);
                            arrayList8.add(0, photo);
                            String str2 = (String) arrayList6.get(realPosition2);
                            arrayList6.remove(realPosition2);
                            arrayList6.add(0, str2);
                            ArrayList arrayList9 = fc5Var3.X0;
                            arrayList9.add(0, (String) arrayList9.remove(realPosition2));
                            tq5 tq5Var = (tq5) arrayList5.get(realPosition2);
                            arrayList5.remove(realPosition2);
                            arrayList5.add(0, tq5Var);
                            tq5 tq5Var2 = (tq5) arrayList7.get(realPosition2);
                            arrayList7.remove(realPosition2);
                            arrayList7.add(0, tq5Var2);
                            tq5 tq5Var3 = (tq5) arrayList4.get(realPosition2);
                            arrayList4.remove(realPosition2);
                            arrayList4.add(0, tq5Var3);
                            qkf qkfVar = (qkf) arrayList3.get(realPosition2);
                            arrayList3.remove(realPosition2);
                            arrayList3.add(0, qkfVar);
                            Integer num = (Integer) arrayList2.get(realPosition2);
                            arrayList2.remove(realPosition2);
                            arrayList2.add(0, num);
                            Float f = (Float) arrayList.get(realPosition2);
                            arrayList.remove(realPosition2);
                            arrayList.add(0, f);
                            fc5Var3.T0 = (tq5) arrayList7.get(0);
                        }
                        ale aleVar = new ale();
                        x4c x4cVar = new x4c((byte) 0);
                        aleVar.id = x4cVar;
                        x4cVar.id = F.id;
                        x4cVar.access_hash = F.access_hash;
                        x4cVar.file_reference = F.file_reference;
                        zhf userConfig = profileActivity.getUserConfig();
                        profileActivity.getConnectionsManager().sendRequest(aleVar, new z78((Object) this, (Object) userConfig, (Object) F, (byte) 8));
                        profileActivity.P.m(profileActivity.h1, F.video_sizes.isEmpty() ? null : 1, 22);
                        s8d b24 = profileActivity.getMessagesController().b2(Long.valueOf(userConfig.n));
                        TLRPC.PhotoSize y = le4.y(F.sizes, 800, false, null, false);
                        if (b24 != null) {
                            TLRPC.PhotoSize y2 = le4.y(F.sizes, 90, false, null, false);
                            q9d q9dVar = b24.photo;
                            q9dVar.photo_id = F.id;
                            q9dVar.photo_small = y2.location;
                            q9dVar.photo_big = y.location;
                            userConfig.v(b24);
                            userConfig.u(true);
                            i7 = ((e) profileActivity).currentAccount;
                            ws7.f(i7).k(ws7.l0, new Object[0]);
                            profileActivity.B4(true);
                        }
                        fc5 fc5Var4 = profileActivity.r0;
                        fc5Var4.H0.g();
                        fc5Var4.L();
                        return;
                    }
                    return;
                }
                i2 = 16;
            }
            profileActivity.o3(i == i2);
        }
    }
}
