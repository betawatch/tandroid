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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class j79 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ProfileActivity b;

    public j79(ProfileActivity profileActivity, Context context) {
        this.b = profileActivity;
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.String, ve] */
    /* JADX WARN: Type inference failed for: r7v6 */
    @Override // d6
    public final void b(int i) {
        long j;
        int i2;
        ?? r7;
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
        qya qyaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                b69 b69Var = profileActivity.R;
                if (b69Var == null || (qyaVar = b69Var.z0) == null || !qyaVar.s0) {
                    profileActivity.finishFragment();
                    return;
                } else {
                    profileActivity.c4();
                    return;
                }
            }
            final byte b = 2;
            if (i == 2) {
                profileActivity.n3(false);
                return;
            }
            final byte b2 = 1;
            if (i == 1) {
                TLRPC.User b22 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", b22.id);
                bundle.putBoolean("addContact", true);
                sy2 sy2Var = new sy2(bundle, profileActivity.D0);
                sy2Var.S = new w59(profileActivity, b22);
                profileActivity.presentFragment(sy2Var);
                return;
            }
            if (i == 3) {
                Bundle k = jl4.k(3, "onlySelect", "dialogsType", true);
                k.putString("selectAlertString", oo6.M0(2131745186, null));
                k.putString("selectAlertStringGroup", oo6.M0(2131745187, null));
                yp3 yp3Var = new yp3(k);
                yp3Var.H2 = profileActivity;
                profileActivity.presentFragment(yp3Var);
                return;
            }
            if (i == 4) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", profileActivity.h1);
                profileActivity.presentFragment(new sy2(bundle2, profileActivity.D0));
                return;
            }
            byte b3 = 18;
            if (i == 5) {
                TLRPC.User b23 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                if (b23 == null || profileActivity.getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                String M0 = oo6.M0(2131751475, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = oo6.M0(2131754056, null);
                alertDialog$Builder.j(oo6.M0(2131751521, null), new hk8(this, b23, b3));
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                profileActivity.showDialog(dfVar);
                TextView textView = (TextView) dfVar.d(-1);
                if (textView != null) {
                    hrd.X(textView, fqd.k7, profileActivity.D0);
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
                    new w09(profileActivity, parentActivity, i11, false, 41, false, null).show();
                    return;
                }
                bqd bqdVar = profileActivity.D0;
                vo8 vo8Var = new vo8(this, (byte) 29);
                Pattern pattern = dl.a;
                Context context = this.a;
                if (context != null) {
                    boolean[] zArr = new boolean[1];
                    d01 h = dd9.h(1, null, context, false);
                    qz0 qz0Var = h.z0;
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    linearLayout.setClipChildren(false);
                    linearLayout.setClipToPadding(false);
                    ti9 ti9Var = new ti9(context);
                    linearLayout.addView(ti9Var, hyg.t(q28.u1, q28.u1, 17, 0, 21, 0, 11));
                    ti9Var.f(R.raw.raised_hand, q28.u1, q28.u1, null);
                    ti9Var.setAutoRepeat(false);
                    ti9Var.d();
                    TextView textView2 = new TextView(context);
                    textView2.setTypeface(an.o());
                    textView2.setGravity(17);
                    textView2.setText(oo6.M0(2131751345, null));
                    textView2.setTextSize(1, 20.0f);
                    int i12 = fqd.A6;
                    hrd.X(textView2, i12, bqdVar);
                    linearLayout.addView(textView2, hyg.t(-1, -2, 17, 20, 0, 20, 14));
                    x09 x09Var = new x09(context, bqdVar);
                    x09Var.a.l(oo6.M0(2131751344, null), false);
                    x09Var.b.setText(oo6.M0(2131751341, null));
                    x09Var.d.setVisibility(8);
                    ImageView imageView = x09Var.c;
                    imageView.setImageResource(R.drawable.menu_photo_off_24);
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                    hrd.s(imageView, i12, bqdVar, mode);
                    linearLayout.addView(x09Var, hyg.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    x09 x09Var2 = new x09(context, bqdVar);
                    x09Var2.a.l(oo6.M0(2131751343, null), false);
                    x09Var2.b.setText(oo6.M0(2131751340, null));
                    x09Var2.d.setVisibility(8);
                    ImageView imageView2 = x09Var2.c;
                    imageView2.setImageResource(R.drawable.menu_share_off_24);
                    hrd.s(imageView2, i12, bqdVar, mode);
                    linearLayout.addView(x09Var2, hyg.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    x09 x09Var3 = new x09(context, bqdVar);
                    x09Var3.a.l(oo6.M0(2131751342, null), false);
                    x09Var3.b.setText(oo6.M0(2131751339, null));
                    x09Var3.d.setVisibility(8);
                    ImageView imageView3 = x09Var3.c;
                    imageView3.setImageResource(R.drawable.menu_download_off_24);
                    hrd.s(imageView3, i12, bqdVar, mode);
                    linearLayout.addView(x09Var3, hyg.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                    y71 y71Var = new y71(bqdVar, context, true);
                    y71Var.setOnClickListener(new s(zArr, qz0Var, (byte) 16));
                    y71Var.f();
                    y71Var.i(oo6.M0(2131751346, null), false, true);
                    linearLayout.addView(y71Var, hyg.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                    h.Q = linearLayout;
                    h.show();
                    h.m(new zi2(zArr, vo8Var, (byte) 25));
                    return;
                }
                return;
            }
            if (i == 47) {
                profileActivity.getMessagesController().y5(profileActivity.h1, 0, false, new zs2(profileActivity, r9, b2));
                return;
            }
            if (i == 23) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                String J0 = oo6.J0(1, "DeleteTopics");
                df dfVar2 = alertDialog$Builder2.a;
                dfVar2.V = J0;
                i10 = ((e) profileActivity).currentAccount;
                TLRPC.TL_forumTopic g = wp7.w1(i10).m4.g(profileActivity.i1, profileActivity.j1);
                final byte b4 = 0;
                dfVar2.X = oo6.a0("DeleteSelectedTopic", null, 2131751421, g == null ? "topic" : g.title);
                alertDialog$Builder2.j(oo6.M0(2131751521, null), new ve(this) { // from class: h79
                    public final /* synthetic */ j79 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                    @Override // ve
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void o(df dfVar3, int i13) {
                        ww5 ww5Var;
                        ww5 ww5Var2;
                        ww5 ww5Var3;
                        ww5 ww5Var4;
                        int i14;
                        int i15;
                        boolean z;
                        fp7 fp7Var;
                        TLRPC.Photo photo;
                        byte b5 = b4;
                        j79 j79Var = this.b;
                        switch (b5) {
                            case 0:
                                ArrayList arrayList = new ArrayList();
                                ProfileActivity profileActivity2 = j79Var.b;
                                arrayList.add(Integer.valueOf((int) profileActivity2.j1));
                                profileActivity2.getMessagesController().m4.e(arrayList, profileActivity2.i1);
                                profileActivity2.M1 = (byte) 0;
                                ww5Var = ((e) profileActivity2).parentLayout;
                                if (ww5Var != null) {
                                    ww5Var2 = ((e) profileActivity2).parentLayout;
                                    if (ww5Var2.getFragmentStack() != null) {
                                        for (int i16 = 0; i16 < ww5Var3.getFragmentStack().size(); i16++) {
                                            ww5Var4 = ((e) profileActivity2).parentLayout;
                                            e eVar = (e) ww5Var4.getFragmentStack().get(i16);
                                            if ((eVar instanceof qx1) && ((qx1) eVar).c() == profileActivity2.j1) {
                                                eVar.removeSelfFromStack();
                                            }
                                        }
                                    }
                                }
                                profileActivity2.finishFragment();
                                Activity parentActivity2 = profileActivity2.getParentActivity();
                                if (parentActivity2 != null) {
                                    new w51(i41.a(parentActivity2), profileActivity2.D0).Q(R.raw.ic_delete, 36, oo6.J0(1, "TopicsDeleted")).j();
                                }
                                dfVar3.dismiss();
                                break;
                            case 1:
                                ProfileActivity profileActivity3 = j79Var.b;
                                i14 = ((e) profileActivity3).currentAccount;
                                if (wp7.w1(i14).B2()) {
                                    i15 = ((e) profileActivity3).currentAccount;
                                    i5.b(i15);
                                    break;
                                } else {
                                    profileActivity3.m1 = true;
                                    profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().b2(Long.valueOf(profileActivity3.h1)));
                                    break;
                                }
                            default:
                                ProfileActivity profileActivity4 = j79Var.b;
                                int realPosition = profileActivity4.r0.getRealPosition();
                                TLRPC.Photo F = profileActivity4.r0.F(realPosition);
                                TLRPC.UserFull userFull = profileActivity4.z2;
                                if (profileActivity4.M2 == null || realPosition != 0) {
                                    if (profileActivity4.E5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                        userFull.fallback_photo = null;
                                        userFull.flags &= -4194305;
                                        profileActivity4.getMessagesStorage().q2(userFull, true);
                                        profileActivity4.B4(false);
                                    }
                                    if (profileActivity4.r0.getRealCount() == 1) {
                                        profileActivity4.Q3(true);
                                    }
                                    if (F == null || profileActivity4.r0.getRealPosition() == 0) {
                                        TLRPC.Photo F2 = profileActivity4.r0.F(1);
                                        if (F2 != null) {
                                            profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                            TLRPC.PhotoSize y = gk4.y(F2.sizes, 90, false, null, false);
                                            TLRPC.PhotoSize y2 = gk4.y(F2.sizes, 1000, false, null, false);
                                            if (y != null && y2 != null) {
                                                profileActivity4.getUserConfig().f().photo.photo_small = y.location;
                                                profileActivity4.getUserConfig().f().photo.photo_big = y2.location;
                                            }
                                        } else {
                                            profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhotoEmpty();
                                        }
                                        profileActivity4.getMessagesController().k0(null);
                                    } else {
                                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                        tL_inputPhoto.id = F.id;
                                        tL_inputPhoto.access_hash = F.access_hash;
                                        byte[] bArr = F.file_reference;
                                        tL_inputPhoto.file_reference = bArr;
                                        if (bArr == null) {
                                            tL_inputPhoto.file_reference = new byte[0];
                                        }
                                        profileActivity4.getMessagesController().k0(tL_inputPhoto);
                                        ms7 messagesStorage = profileActivity4.getMessagesStorage();
                                        messagesStorage.a.b(new pq7(messagesStorage, profileActivity4.h1, F.id, (byte) 0));
                                    }
                                    p69 p69Var = profileActivity4.r0;
                                    ArrayList arrayList2 = p69Var.b1;
                                    ArrayList arrayList3 = p69Var.Z0;
                                    if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                        z = false;
                                    } else {
                                        TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                        if (photo2 == null || (fp7Var = p69Var.W0) == null) {
                                            arrayList3.remove(realPosition);
                                            p69Var.Y0.remove(realPosition);
                                            p69Var.X0.remove(realPosition);
                                            p69Var.a1.remove(realPosition);
                                            arrayList2.remove(realPosition);
                                            p69Var.c1.remove(realPosition);
                                            p69Var.d1.remove(realPosition);
                                            p69Var.e1.remove(realPosition);
                                            p69Var.h1.delete(realPosition);
                                            p69Var.f1.remove(realPosition);
                                            if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                p69Var.T0 = (mz5) arrayList2.get(0);
                                                p69Var.U0 = null;
                                                p69Var.V0 = null;
                                            }
                                            p69Var.H0.g();
                                            z = arrayList3.isEmpty();
                                        } else {
                                            fp7Var.e(photo2.id);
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
                                            profileActivity4.a.C0(0, m.getTop() - profileActivity4.r2(), c93.h);
                                            break;
                                        }
                                    }
                                } else {
                                    profileActivity4.u0.a();
                                    if (profileActivity4.D6 != 0) {
                                        profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.D6, true);
                                    }
                                    profileActivity4.s2 = (an.S1() || profileActivity4.r2 || !profileActivity4.i0.getImageReceiver().D() || an.E1()) ? false : true;
                                    profileActivity4.M2 = null;
                                    profileActivity4.N2 = null;
                                    p69 p69Var2 = profileActivity4.r0;
                                    p69Var2.L0 = true;
                                    p69Var2.O0 = profileActivity4.O2;
                                    p69Var2.u1 = null;
                                    p69Var2.v1 = null;
                                    p69Var2.setCreateThumbFromParent(false);
                                    profileActivity4.B4(true);
                                    profileActivity4.Z3(false, true);
                                    q28 notificationCenter = profileActivity4.getNotificationCenter();
                                    int i17 = wp7.A5;
                                    notificationCenter.k(2, Integer.valueOf(wp7.A5));
                                    profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                    profileActivity4.getUserConfig().u(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                alertDialog$Builder2.g(oo6.M0(2131752532, null), new le8((byte) 16));
                dfVar2.show();
                TextView textView3 = (TextView) dfVar2.d(-1);
                if (textView3 != null) {
                    hrd.X(textView3, fqd.k7, null);
                    return;
                }
                return;
            }
            if (i == 24) {
                as9.B0(profileActivity.a(), profileActivity);
                return;
            }
            if (i == 12) {
                if (profileActivity.t1) {
                    profileActivity.presentFragment(n0e.n0(profileActivity.i1, profileActivity.j1));
                    return;
                }
                Bundle bundle3 = new Bundle();
                long j2 = profileActivity.i1;
                if (j2 != 0) {
                    bundle3.putLong("chat_id", j2);
                } else if (profileActivity.v2) {
                    bundle3.putLong("user_id", profileActivity.h1);
                }
                bd2 bd2Var = new bd2(bundle3);
                TLRPC.ChatFull chatFull = profileActivity.y2;
                if (chatFull != null) {
                    bd2Var.y0(chatFull);
                } else {
                    bd2Var.z0(profileActivity.z2);
                }
                profileActivity.presentFragment(bd2Var);
                return;
            }
            if (i == 41) {
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            }
            if (i == 9) {
                TLRPC.User b24 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                if (b24 != null) {
                    Bundle k2 = jl4.k(2, "onlySelect", "dialogsType", true);
                    k2.putBoolean("resetDelegate", false);
                    k2.putBoolean("closeFragment", false);
                    yp3 yp3Var2 = new yp3(k2);
                    yp3Var2.H2 = new ek8((Object) this, (Object) b24, (Object) yp3Var2, (byte) 3);
                    profileActivity.presentFragment(yp3Var2);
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
                        j = cm3.E(r0.id);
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
                    c57 mediaDataController = profileActivity.getMediaDataController();
                    Pattern pattern2 = c57.X1;
                    mediaDataController.A0(j, 0, null);
                    return;
                } catch (Exception e) {
                    lk4.g(e, true);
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
                        gk2 gk2Var = new gk2(bundle4);
                        gk2Var.J0(profileActivity.y2);
                        profileActivity.presentFragment(gk2Var);
                        return;
                    }
                    if (i == 18) {
                        profileActivity.v3();
                        return;
                    }
                    if (i == 19) {
                        profileActivity.presentFragment(fkb.m0(profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.i1)), false));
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
                        nze nzeVar = new nze(profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1)));
                        nzeVar.j0 = true;
                        profileActivity.presentFragment(nzeVar);
                        return;
                    }
                    if (i == 39) {
                        Bundle i13 = dd9.i(2, TeXSymbolParser.TYPE_ATTR);
                        i13.putLong("dialog_id", -profileActivity.i1);
                        jz6 jz6Var = new jz6(i13, null);
                        jz6Var.c = profileActivity.y2;
                        profileActivity.presentFragment(jz6Var);
                        return;
                    }
                    if (i == 20) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                        String M02 = oo6.M0(2131754031, null);
                        df dfVar3 = alertDialog$Builder3.a;
                        dfVar3.V = M02;
                        dfVar3.X = oo6.M0(2131754032, null);
                        alertDialog$Builder3.j(oo6.M0(2131744368, null), new ve(this) { // from class: h79
                            public final /* synthetic */ j79 b;

                            {
                                this.b = this;
                            }

                            /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                            @Override // ve
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void o(df dfVar32, int i132) {
                                ww5 ww5Var;
                                ww5 ww5Var2;
                                ww5 ww5Var3;
                                ww5 ww5Var4;
                                int i14;
                                int i15;
                                boolean z;
                                fp7 fp7Var;
                                TLRPC.Photo photo;
                                byte b5 = b2;
                                j79 j79Var = this.b;
                                switch (b5) {
                                    case 0:
                                        ArrayList arrayList = new ArrayList();
                                        ProfileActivity profileActivity2 = j79Var.b;
                                        arrayList.add(Integer.valueOf((int) profileActivity2.j1));
                                        profileActivity2.getMessagesController().m4.e(arrayList, profileActivity2.i1);
                                        profileActivity2.M1 = (byte) 0;
                                        ww5Var = ((e) profileActivity2).parentLayout;
                                        if (ww5Var != null) {
                                            ww5Var2 = ((e) profileActivity2).parentLayout;
                                            if (ww5Var2.getFragmentStack() != null) {
                                                for (int i16 = 0; i16 < ww5Var3.getFragmentStack().size(); i16++) {
                                                    ww5Var4 = ((e) profileActivity2).parentLayout;
                                                    e eVar = (e) ww5Var4.getFragmentStack().get(i16);
                                                    if ((eVar instanceof qx1) && ((qx1) eVar).c() == profileActivity2.j1) {
                                                        eVar.removeSelfFromStack();
                                                    }
                                                }
                                            }
                                        }
                                        profileActivity2.finishFragment();
                                        Activity parentActivity2 = profileActivity2.getParentActivity();
                                        if (parentActivity2 != null) {
                                            new w51(i41.a(parentActivity2), profileActivity2.D0).Q(R.raw.ic_delete, 36, oo6.J0(1, "TopicsDeleted")).j();
                                        }
                                        dfVar32.dismiss();
                                        break;
                                    case 1:
                                        ProfileActivity profileActivity3 = j79Var.b;
                                        i14 = ((e) profileActivity3).currentAccount;
                                        if (wp7.w1(i14).B2()) {
                                            i15 = ((e) profileActivity3).currentAccount;
                                            i5.b(i15);
                                            break;
                                        } else {
                                            profileActivity3.m1 = true;
                                            profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().b2(Long.valueOf(profileActivity3.h1)));
                                            break;
                                        }
                                    default:
                                        ProfileActivity profileActivity4 = j79Var.b;
                                        int realPosition = profileActivity4.r0.getRealPosition();
                                        TLRPC.Photo F = profileActivity4.r0.F(realPosition);
                                        TLRPC.UserFull userFull = profileActivity4.z2;
                                        if (profileActivity4.M2 == null || realPosition != 0) {
                                            if (profileActivity4.E5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                                userFull.fallback_photo = null;
                                                userFull.flags &= -4194305;
                                                profileActivity4.getMessagesStorage().q2(userFull, true);
                                                profileActivity4.B4(false);
                                            }
                                            if (profileActivity4.r0.getRealCount() == 1) {
                                                profileActivity4.Q3(true);
                                            }
                                            if (F == null || profileActivity4.r0.getRealPosition() == 0) {
                                                TLRPC.Photo F2 = profileActivity4.r0.F(1);
                                                if (F2 != null) {
                                                    profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                    TLRPC.PhotoSize y = gk4.y(F2.sizes, 90, false, null, false);
                                                    TLRPC.PhotoSize y2 = gk4.y(F2.sizes, 1000, false, null, false);
                                                    if (y != null && y2 != null) {
                                                        profileActivity4.getUserConfig().f().photo.photo_small = y.location;
                                                        profileActivity4.getUserConfig().f().photo.photo_big = y2.location;
                                                    }
                                                } else {
                                                    profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhotoEmpty();
                                                }
                                                profileActivity4.getMessagesController().k0(null);
                                            } else {
                                                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                                tL_inputPhoto.id = F.id;
                                                tL_inputPhoto.access_hash = F.access_hash;
                                                byte[] bArr = F.file_reference;
                                                tL_inputPhoto.file_reference = bArr;
                                                if (bArr == null) {
                                                    tL_inputPhoto.file_reference = new byte[0];
                                                }
                                                profileActivity4.getMessagesController().k0(tL_inputPhoto);
                                                ms7 messagesStorage = profileActivity4.getMessagesStorage();
                                                messagesStorage.a.b(new pq7(messagesStorage, profileActivity4.h1, F.id, (byte) 0));
                                            }
                                            p69 p69Var = profileActivity4.r0;
                                            ArrayList arrayList2 = p69Var.b1;
                                            ArrayList arrayList3 = p69Var.Z0;
                                            if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                                z = false;
                                            } else {
                                                TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                                if (photo2 == null || (fp7Var = p69Var.W0) == null) {
                                                    arrayList3.remove(realPosition);
                                                    p69Var.Y0.remove(realPosition);
                                                    p69Var.X0.remove(realPosition);
                                                    p69Var.a1.remove(realPosition);
                                                    arrayList2.remove(realPosition);
                                                    p69Var.c1.remove(realPosition);
                                                    p69Var.d1.remove(realPosition);
                                                    p69Var.e1.remove(realPosition);
                                                    p69Var.h1.delete(realPosition);
                                                    p69Var.f1.remove(realPosition);
                                                    if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                        p69Var.T0 = (mz5) arrayList2.get(0);
                                                        p69Var.U0 = null;
                                                        p69Var.V0 = null;
                                                    }
                                                    p69Var.H0.g();
                                                    z = arrayList3.isEmpty();
                                                } else {
                                                    fp7Var.e(photo2.id);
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
                                                    profileActivity4.a.C0(0, m.getTop() - profileActivity4.r2(), c93.h);
                                                    break;
                                                }
                                            }
                                        } else {
                                            profileActivity4.u0.a();
                                            if (profileActivity4.D6 != 0) {
                                                profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.D6, true);
                                            }
                                            profileActivity4.s2 = (an.S1() || profileActivity4.r2 || !profileActivity4.i0.getImageReceiver().D() || an.E1()) ? false : true;
                                            profileActivity4.M2 = null;
                                            profileActivity4.N2 = null;
                                            p69 p69Var2 = profileActivity4.r0;
                                            p69Var2.L0 = true;
                                            p69Var2.O0 = profileActivity4.O2;
                                            p69Var2.u1 = null;
                                            p69Var2.v1 = null;
                                            p69Var2.setCreateThumbFromParent(false);
                                            profileActivity4.B4(true);
                                            profileActivity4.Z3(false, true);
                                            q28 notificationCenter = profileActivity4.getNotificationCenter();
                                            int i17 = wp7.A5;
                                            notificationCenter.k(2, Integer.valueOf(wp7.A5));
                                            profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                            profileActivity4.getUserConfig().u(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder3.g(oo6.M0(2131752532, null), null);
                        profileActivity.showDialog(dfVar3);
                        return;
                    }
                    if (i == 44) {
                        i9 = ((e) profileActivity).currentAccount;
                        nw0.l(i9, profileActivity.h1);
                        return;
                    }
                    if (i == 21) {
                        if (profileActivity.getParentActivity() != null) {
                            if ((Build.VERSION.SDK_INT <= 28 || z31.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                return;
                            }
                            p69 p69Var = profileActivity.r0;
                            mz5 D = p69Var.D(p69Var.getRealPosition());
                            if (D != null) {
                                boolean z = D.p == 2;
                                i8 = ((e) profileActivity).currentAccount;
                                gk4.I(i8);
                                File M = gk4.M(D.f, z ? "mp4" : null, true, true);
                                if (z && !M.exists()) {
                                    M = new File(gk4.B(0), gk4.t("mp4", D.f));
                                }
                                if (M.exists()) {
                                    MediaController.b0(M.toString(), profileActivity.getParentActivity(), 0, null, null, new va((byte) 5, this, z));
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
                        xj8 xj8Var = new xj8();
                        xj8Var.L = profileActivity;
                        profileActivity.presentFragment(xj8Var);
                        return;
                    }
                    if (i == 42) {
                        if (an.g(profileActivity.getMessagesController().S2 + "/" + nee.p(profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1))))) {
                            w51.b0(profileActivity).k(false).j();
                            return;
                        }
                        return;
                    }
                    if (i == 43) {
                        profileActivity.presentFragment(new th1(null));
                        return;
                    }
                    if (i == 31) {
                        profileActivity.presentFragment(new yu6(null));
                        return;
                    }
                    if (i != 33) {
                        if (i == 34) {
                            i3 = ((e) profileActivity).currentAccount;
                            if (wp7.w1(i3).B2()) {
                                i6 = ((e) profileActivity).currentAccount;
                                i5.b(i6);
                                return;
                            }
                            int realPosition = profileActivity.r0.getRealPosition();
                            mz5 D2 = profileActivity.r0.D(realPosition);
                            if (D2 != null) {
                                i4 = ((e) profileActivity).currentAccount;
                                gk4.I(i4);
                                Drawable[] drawableArr = PhotoViewer.i9;
                                File M2 = gk4.M(D2.f, PhotoViewer.p0(D2), true, true);
                                r9 = D2.p == 2;
                                if (r9) {
                                    mz5 G = profileActivity.r0.G(realPosition);
                                    i5 = ((e) profileActivity).currentAccount;
                                    gk4.I(i5);
                                    str = gk4.M(G == null ? null : G.f, PhotoViewer.p0(G), true, true).getAbsolutePath();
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
                        p69 p69Var2 = profileActivity.r0;
                        mz5 D3 = p69Var2.D(p69Var2.getRealPosition());
                        if (D3 != null) {
                            byte b5 = D3.p;
                            df dfVar4 = alertDialog$Builder4.a;
                            if (b5 == 2) {
                                r7 = 0;
                                dfVar4.V = oo6.M0(2131754036, null);
                                dfVar4.X = oo6.M0(2131754038, null);
                            } else {
                                r7 = 0;
                                dfVar4.V = oo6.M0(2131754047, null);
                                dfVar4.X = oo6.M0(2131754049, null);
                            }
                            alertDialog$Builder4.j(oo6.M0(2131751521, r7), new ve(this) { // from class: h79
                                public final /* synthetic */ j79 b;

                                {
                                    this.b = this;
                                }

                                /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                                @Override // ve
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void o(df dfVar32, int i132) {
                                    ww5 ww5Var;
                                    ww5 ww5Var2;
                                    ww5 ww5Var3;
                                    ww5 ww5Var4;
                                    int i14;
                                    int i15;
                                    boolean z2;
                                    fp7 fp7Var;
                                    TLRPC.Photo photo;
                                    byte b52 = b;
                                    j79 j79Var = this.b;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList = new ArrayList();
                                            ProfileActivity profileActivity2 = j79Var.b;
                                            arrayList.add(Integer.valueOf((int) profileActivity2.j1));
                                            profileActivity2.getMessagesController().m4.e(arrayList, profileActivity2.i1);
                                            profileActivity2.M1 = (byte) 0;
                                            ww5Var = ((e) profileActivity2).parentLayout;
                                            if (ww5Var != null) {
                                                ww5Var2 = ((e) profileActivity2).parentLayout;
                                                if (ww5Var2.getFragmentStack() != null) {
                                                    for (int i16 = 0; i16 < ww5Var3.getFragmentStack().size(); i16++) {
                                                        ww5Var4 = ((e) profileActivity2).parentLayout;
                                                        e eVar = (e) ww5Var4.getFragmentStack().get(i16);
                                                        if ((eVar instanceof qx1) && ((qx1) eVar).c() == profileActivity2.j1) {
                                                            eVar.removeSelfFromStack();
                                                        }
                                                    }
                                                }
                                            }
                                            profileActivity2.finishFragment();
                                            Activity parentActivity2 = profileActivity2.getParentActivity();
                                            if (parentActivity2 != null) {
                                                new w51(i41.a(parentActivity2), profileActivity2.D0).Q(R.raw.ic_delete, 36, oo6.J0(1, "TopicsDeleted")).j();
                                            }
                                            dfVar32.dismiss();
                                            break;
                                        case 1:
                                            ProfileActivity profileActivity3 = j79Var.b;
                                            i14 = ((e) profileActivity3).currentAccount;
                                            if (wp7.w1(i14).B2()) {
                                                i15 = ((e) profileActivity3).currentAccount;
                                                i5.b(i15);
                                                break;
                                            } else {
                                                profileActivity3.m1 = true;
                                                profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().b2(Long.valueOf(profileActivity3.h1)));
                                                break;
                                            }
                                        default:
                                            ProfileActivity profileActivity4 = j79Var.b;
                                            int realPosition2 = profileActivity4.r0.getRealPosition();
                                            TLRPC.Photo F = profileActivity4.r0.F(realPosition2);
                                            TLRPC.UserFull userFull = profileActivity4.z2;
                                            if (profileActivity4.M2 == null || realPosition2 != 0) {
                                                if (profileActivity4.E5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                                    userFull.fallback_photo = null;
                                                    userFull.flags &= -4194305;
                                                    profileActivity4.getMessagesStorage().q2(userFull, true);
                                                    profileActivity4.B4(false);
                                                }
                                                if (profileActivity4.r0.getRealCount() == 1) {
                                                    profileActivity4.Q3(true);
                                                }
                                                if (F == null || profileActivity4.r0.getRealPosition() == 0) {
                                                    TLRPC.Photo F2 = profileActivity4.r0.F(1);
                                                    if (F2 != null) {
                                                        profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                        TLRPC.PhotoSize y = gk4.y(F2.sizes, 90, false, null, false);
                                                        TLRPC.PhotoSize y2 = gk4.y(F2.sizes, 1000, false, null, false);
                                                        if (y != null && y2 != null) {
                                                            profileActivity4.getUserConfig().f().photo.photo_small = y.location;
                                                            profileActivity4.getUserConfig().f().photo.photo_big = y2.location;
                                                        }
                                                    } else {
                                                        profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhotoEmpty();
                                                    }
                                                    profileActivity4.getMessagesController().k0(null);
                                                } else {
                                                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                                    tL_inputPhoto.id = F.id;
                                                    tL_inputPhoto.access_hash = F.access_hash;
                                                    byte[] bArr = F.file_reference;
                                                    tL_inputPhoto.file_reference = bArr;
                                                    if (bArr == null) {
                                                        tL_inputPhoto.file_reference = new byte[0];
                                                    }
                                                    profileActivity4.getMessagesController().k0(tL_inputPhoto);
                                                    ms7 messagesStorage = profileActivity4.getMessagesStorage();
                                                    messagesStorage.a.b(new pq7(messagesStorage, profileActivity4.h1, F.id, (byte) 0));
                                                }
                                                p69 p69Var3 = profileActivity4.r0;
                                                ArrayList arrayList2 = p69Var3.b1;
                                                ArrayList arrayList3 = p69Var3.Z0;
                                                if (realPosition2 < 0 || realPosition2 >= arrayList3.size()) {
                                                    z2 = false;
                                                } else {
                                                    TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition2);
                                                    if (photo2 == null || (fp7Var = p69Var3.W0) == null) {
                                                        arrayList3.remove(realPosition2);
                                                        p69Var3.Y0.remove(realPosition2);
                                                        p69Var3.X0.remove(realPosition2);
                                                        p69Var3.a1.remove(realPosition2);
                                                        arrayList2.remove(realPosition2);
                                                        p69Var3.c1.remove(realPosition2);
                                                        p69Var3.d1.remove(realPosition2);
                                                        p69Var3.e1.remove(realPosition2);
                                                        p69Var3.h1.delete(realPosition2);
                                                        p69Var3.f1.remove(realPosition2);
                                                        if (realPosition2 == 0 && !arrayList2.isEmpty()) {
                                                            p69Var3.T0 = (mz5) arrayList2.get(0);
                                                            p69Var3.U0 = null;
                                                            p69Var3.V0 = null;
                                                        }
                                                        p69Var3.H0.g();
                                                        z2 = arrayList3.isEmpty();
                                                    } else {
                                                        fp7Var.e(photo2.id);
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
                                                        profileActivity4.a.C0(0, m.getTop() - profileActivity4.r2(), c93.h);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                profileActivity4.u0.a();
                                                if (profileActivity4.D6 != 0) {
                                                    profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.D6, true);
                                                }
                                                profileActivity4.s2 = (an.S1() || profileActivity4.r2 || !profileActivity4.i0.getImageReceiver().D() || an.E1()) ? false : true;
                                                profileActivity4.M2 = null;
                                                profileActivity4.N2 = null;
                                                p69 p69Var22 = profileActivity4.r0;
                                                p69Var22.L0 = true;
                                                p69Var22.O0 = profileActivity4.O2;
                                                p69Var22.u1 = null;
                                                p69Var22.v1 = null;
                                                p69Var22.setCreateThumbFromParent(false);
                                                profileActivity4.B4(true);
                                                profileActivity4.Z3(false, true);
                                                q28 notificationCenter = profileActivity4.getNotificationCenter();
                                                int i17 = wp7.A5;
                                                notificationCenter.k(2, Integer.valueOf(wp7.A5));
                                                profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                                profileActivity4.getUserConfig().u(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder4.g(oo6.M0(2131752532, r7), r7);
                            profileActivity.showDialog(dfVar4);
                            TextView textView4 = (TextView) dfVar4.d(-1);
                            if (textView4 != null) {
                                hrd.X(textView4, fqd.k7, profileActivity.D0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int realPosition2 = profileActivity.r0.getRealPosition();
                    TLRPC.Photo F = profileActivity.r0.F(realPosition2);
                    if (F != null) {
                        p69 p69Var3 = profileActivity.r0;
                        ArrayList arrayList = p69Var3.f1;
                        ArrayList arrayList2 = p69Var3.e1;
                        ArrayList arrayList3 = p69Var3.d1;
                        ArrayList arrayList4 = p69Var3.c1;
                        ArrayList arrayList5 = p69Var3.a1;
                        ArrayList arrayList6 = p69Var3.Y0;
                        ArrayList arrayList7 = p69Var3.b1;
                        ArrayList arrayList8 = p69Var3.Z0;
                        fp7 fp7Var = p69Var3.W0;
                        if (fp7Var != null) {
                            fp7Var.c(realPosition2);
                        } else if (realPosition2 > 0 && realPosition2 < arrayList8.size()) {
                            p69Var3.g1++;
                            TLRPC.Photo photo = (TLRPC.Photo) arrayList8.get(realPosition2);
                            arrayList8.remove(realPosition2);
                            arrayList8.add(0, photo);
                            String str2 = (String) arrayList6.get(realPosition2);
                            arrayList6.remove(realPosition2);
                            arrayList6.add(0, str2);
                            ArrayList arrayList9 = p69Var3.X0;
                            arrayList9.add(0, (String) arrayList9.remove(realPosition2));
                            mz5 mz5Var = (mz5) arrayList5.get(realPosition2);
                            arrayList5.remove(realPosition2);
                            arrayList5.add(0, mz5Var);
                            mz5 mz5Var2 = (mz5) arrayList7.get(realPosition2);
                            arrayList7.remove(realPosition2);
                            arrayList7.add(0, mz5Var2);
                            mz5 mz5Var3 = (mz5) arrayList4.get(realPosition2);
                            arrayList4.remove(realPosition2);
                            arrayList4.add(0, mz5Var3);
                            xge xgeVar = (xge) arrayList3.get(realPosition2);
                            arrayList3.remove(realPosition2);
                            arrayList3.add(0, xgeVar);
                            Integer num = (Integer) arrayList2.get(realPosition2);
                            arrayList2.remove(realPosition2);
                            arrayList2.add(0, num);
                            Float f = (Float) arrayList.get(realPosition2);
                            arrayList.remove(realPosition2);
                            arrayList.add(0, f);
                            p69Var3.T0 = (mz5) arrayList7.get(0);
                        }
                        ufd ufdVar = new ufd();
                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                        ufdVar.id = tL_inputPhoto;
                        tL_inputPhoto.id = F.id;
                        tL_inputPhoto.access_hash = F.access_hash;
                        tL_inputPhoto.file_reference = F.file_reference;
                        aee userConfig = profileActivity.getUserConfig();
                        profileActivity.getConnectionsManager().sendRequest(ufdVar, new l39(this, userConfig, F, (byte) 5));
                        profileActivity.P.m(profileActivity.h1, F.video_sizes.isEmpty() ? null : 1, 22);
                        TLRPC.User b25 = profileActivity.getMessagesController().b2(Long.valueOf(userConfig.n));
                        TLRPC.PhotoSize y = gk4.y(F.sizes, 800, false, null, false);
                        if (b25 != null) {
                            TLRPC.PhotoSize y2 = gk4.y(F.sizes, 90, false, null, false);
                            TLRPC.UserProfilePhoto userProfilePhoto = b25.photo;
                            userProfilePhoto.photo_id = F.id;
                            userProfilePhoto.photo_small = y2.location;
                            userProfilePhoto.photo_big = y.location;
                            userConfig.v(b25);
                            userConfig.u(true);
                            i7 = ((e) profileActivity).currentAccount;
                            q28.f(i7).k(q28.l0, new Object[0]);
                            profileActivity.B4(true);
                        }
                        p69 p69Var4 = profileActivity.r0;
                        p69Var4.H0.g();
                        p69Var4.L();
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
