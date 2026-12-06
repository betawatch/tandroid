// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class h0a extends na {
    public final /* synthetic */ SaveToGallerySettingsActivity d;

    public h0a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        return i == 1 || i == 2 || i == 4 || i == 6;
    }

    @Override // ie9
    public final int b() {
        return this.d.s.size();
    }

    @Override // ie9
    public final int d(int i) {
        return ((i0a) this.d.s.get(i)).a;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        String str;
        View view = ef9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((i0a) arrayList.get(i)).a == 1) {
            ((ksb) view).setNeedDivider(saveToGallerySettingsActivity.w.size() > 0);
            return;
        }
        if (((i0a) arrayList.get(i)).a == 6) {
            osb osbVar = (osb) view;
            l0a c0 = saveToGallerySettingsActivity.c0();
            if (i == saveToGallerySettingsActivity.e) {
                osbVar.f(fg6.M0(2131745593, null), c0.a, true);
                int i2 = svb.ak;
                osbVar.c(saveToGallerySettingsActivity.getThemedColor(i2), R.drawable.msg_filled_data_photos);
                saveToGallerySettingsActivity.b0(osbVar, i2);
                return;
            }
            osbVar.f(fg6.M0(2131745586, null), c0.b, false);
            int i3 = svb.Xj;
            osbVar.c(saveToGallerySettingsActivity.getThemedColor(i3), R.drawable.msg_filled_data_videos);
            saveToGallerySettingsActivity.b0(osbVar, i3);
            return;
        }
        if (((i0a) arrayList.get(i)).a == 7) {
            atb atbVar = (atb) view;
            if (i != saveToGallerySettingsActivity.h) {
                atbVar.setText(((i0a) arrayList.get(i)).d);
                return;
            }
            long j = saveToGallerySettingsActivity.c0().c;
            if (saveToGallerySettingsActivity.c != null) {
                atbVar.setText(fg6.a0("SaveToGalleryVideoHintCurrent", null, 2131745589, new Object[0]));
                return;
            }
            int i4 = saveToGallerySettingsActivity.a;
            if (i4 == 1) {
                atbVar.setText(fg6.a0("SaveToGalleryVideoHintUser", null, 2131745587, new Object[0]));
                return;
            } else if (i4 == 4) {
                atbVar.setText(fg6.a0("SaveToGalleryVideoHintChannels", null, 2131745590, new Object[0]));
                return;
            } else {
                if (i4 == 2) {
                    atbVar.setText(fg6.a0("SaveToGalleryVideoHintGroup", null, 2131745588, new Object[0]));
                    return;
                }
                return;
            }
        }
        if (((i0a) arrayList.get(i)).a == 5) {
            ((vj5) view).setText(((i0a) arrayList.get(i)).d);
            return;
        }
        if (((i0a) arrayList.get(i)).a == 2) {
            ric ricVar = (ric) view;
            k0a k0aVar = ((i0a) arrayList.get(i)).c;
            TLObject b2 = saveToGallerySettingsActivity.getMessagesController().b2(k0aVar.d);
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? fg6.M0(2131745574, null) : nx2.m(0, user.first_name, user.last_name);
            } else {
                str = b2 instanceof TLRPC.Chat ? ((TLRPC.Chat) b2).title : null;
            }
            ricVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (k0aVar.a()) {
                if (k0aVar.a) {
                    sb.append(fg6.M0(2131745593, null));
                }
                if (k0aVar.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = k0aVar.c;
                    if (j2 <= 0 || j2 >= 4194304000L) {
                        sb.append(fg6.a0("SaveToGalleryVideos", null, 2131745586, new Object[0]));
                    } else {
                        sb.append(fg6.a0("SaveToGalleryVideosUpTo", null, 2131745585, ul.j0(j2, true, false)));
                    }
                }
            } else {
                sb.append(fg6.M0(2131745594, null));
            }
            ricVar.d(b2, str, sb, i == arrayList.size() - 1 || ((i0a) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        TLObject M0;
        int i3;
        View view2;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view3 = null;
        switch (i) {
            case 1:
                ksb ksbVar = new ksb(viewGroup.getContext());
                ksbVar.o(R.drawable.msg_contact_add, fg6.M0(2131747598, null), true);
                ksbVar.g(svb.v6, svb.u6);
                qwb.h(svb.d6, null, ksbVar);
                view3 = ksbVar;
                break;
            case 2:
                View ricVar = new ric(4, 0, null, viewGroup.getContext(), false, false);
                qwb.h(svb.d6, null, ricVar);
                view = ricVar;
                view3 = view;
                break;
            case 3:
                view2 = new xja(viewGroup.getContext(), (to9) null);
                view3 = view2;
                break;
            case 4:
                ksb ksbVar2 = new ksb(viewGroup.getContext());
                ksbVar2.k(fg6.M0(2131747590, null), false);
                ksbVar2.g(-1, svb.p7);
                qwb.h(svb.d6, null, ksbVar2);
                view2 = ksbVar2;
                view3 = view2;
                break;
            case 5:
                View vj5Var = new vj5(viewGroup.getContext());
                qwb.h(svb.d6, null, vj5Var);
                view2 = vj5Var;
                view3 = view2;
                break;
            case 6:
                View osbVar = new osb(viewGroup.getContext());
                qwb.h(svb.d6, null, osbVar);
                view2 = osbVar;
                view3 = view2;
                break;
            case 7:
                view3 = new atb(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout.setOrientation(1);
                x5a x5aVar = new x5a(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                j0a j0aVar = new j0a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                j0aVar.setTextSize(ul.M(13.0f));
                j0aVar.setText(ul.j0(524288L, true, false));
                frameLayout.addView(j0aVar, n0f.e(-2, -2, 83));
                j0a j0aVar2 = new j0a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                j0aVar2.setTextSize(ul.M(13.0f));
                frameLayout.addView(j0aVar2, n0f.e(-2, -2, 81));
                j0a j0aVar3 = new j0a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                j0aVar3.setTextSize(ul.M(13.0f));
                j0aVar3.setText(ul.j0(4194304000L, true, false));
                frameLayout.addView(j0aVar3, n0f.e(-2, -2, 85));
                linearLayout.addView(frameLayout, n0f.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout.addView(x5aVar, n0f.t(-1, 38, 0, 5, 0, 5, 4));
                long j = saveToGallerySettingsActivity.c0().c;
                if (j < 0 || j > 4194304000L) {
                    j = 4194304000L;
                }
                x5aVar.setReportChanges(true);
                x5aVar.setDelegate(new vn2(this, x5aVar, j0aVar, j0aVar2, j0aVar3));
                x5aVar.setProgress(((float) j) > 7.340032E7f ? f10.B(j - 104857600, 4.0894464E9f, 0.3f, 0.7f) : ((j - 524288) / 1.0433331E8f) * 0.7f);
                x5aVar.y.n(false, x5aVar.getProgress());
                qwb.h(svb.d6, null, linearLayout);
                view = linearLayout;
                view3 = view;
                break;
            case 9:
                qic qicVar = new qic(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (ai3.D(saveToGallerySettingsActivity.b)) {
                    i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = qh7.s1(i3).X1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = qh7.s1(i2).M0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                qicVar.a(null, M0);
                qwb.h(svb.d6, saveToGallerySettingsActivity.getResourceProvider(), qicVar);
                view2 = qicVar;
                view3 = view2;
                break;
            case 10:
                view2 = new xja(viewGroup.getContext(), (to9) null);
                view3 = view2;
                break;
        }
        return ez6.h(view3, view3, -1, -2);
    }
}
