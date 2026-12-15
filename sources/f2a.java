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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class f2a extends oa {
    public final /* synthetic */ SaveToGallerySettingsActivity d;

    public f2a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        return i == 1 || i == 2 || i == 4 || i == 6;
    }

    @Override // lg9
    public final int b() {
        return this.d.s.size();
    }

    @Override // lg9
    public final int d(int i) {
        return ((g2a) this.d.s.get(i)).a;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        String str;
        View view = hh9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((g2a) arrayList.get(i)).a == 1) {
            ((avb) view).setNeedDivider(saveToGallerySettingsActivity.w.size() > 0);
            return;
        }
        if (((g2a) arrayList.get(i)).a == 6) {
            evb evbVar = (evb) view;
            j2a d0 = saveToGallerySettingsActivity.d0();
            if (i == saveToGallerySettingsActivity.e) {
                evbVar.f(ki6.M0(2131745560, null), d0.a, true);
                int i2 = gyb.Uj;
                evbVar.c(saveToGallerySettingsActivity.getThemedColor(i2), R.drawable.msg_filled_data_photos);
                saveToGallerySettingsActivity.c0(evbVar, i2);
                return;
            }
            evbVar.f(ki6.M0(2131745553, null), d0.b, false);
            int i3 = gyb.Rj;
            evbVar.c(saveToGallerySettingsActivity.getThemedColor(i3), R.drawable.msg_filled_data_videos);
            saveToGallerySettingsActivity.c0(evbVar, i3);
            return;
        }
        if (((g2a) arrayList.get(i)).a == 7) {
            qvb qvbVar = (qvb) view;
            if (i != saveToGallerySettingsActivity.h) {
                qvbVar.setText(((g2a) arrayList.get(i)).d);
                return;
            }
            long j = saveToGallerySettingsActivity.d0().c;
            if (saveToGallerySettingsActivity.c != null) {
                qvbVar.setText(ki6.a0("SaveToGalleryVideoHintCurrent", null, 2131745556, new Object[0]));
                return;
            }
            int i4 = saveToGallerySettingsActivity.a;
            if (i4 == 1) {
                qvbVar.setText(ki6.a0("SaveToGalleryVideoHintUser", null, 2131745554, new Object[0]));
                return;
            } else if (i4 == 4) {
                qvbVar.setText(ki6.a0("SaveToGalleryVideoHintChannels", null, 2131745557, new Object[0]));
                return;
            } else {
                if (i4 == 2) {
                    qvbVar.setText(ki6.a0("SaveToGalleryVideoHintGroup", null, 2131745555, new Object[0]));
                    return;
                }
                return;
            }
        }
        if (((g2a) arrayList.get(i)).a == 5) {
            ((yl5) view).setText(((g2a) arrayList.get(i)).d);
            return;
        }
        if (((g2a) arrayList.get(i)).a == 2) {
            elc elcVar = (elc) view;
            i2a i2aVar = ((g2a) arrayList.get(i)).c;
            TLObject b2 = saveToGallerySettingsActivity.getMessagesController().b2(i2aVar.d);
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? ki6.M0(2131745541, null) : by2.m(0, user.first_name, user.last_name);
            } else {
                str = b2 instanceof TLRPC.Chat ? ((TLRPC.Chat) b2).title : null;
            }
            elcVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (i2aVar.a()) {
                if (i2aVar.a) {
                    sb.append(ki6.M0(2131745560, null));
                }
                if (i2aVar.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = i2aVar.c;
                    if (j2 <= 0 || j2 >= 4194304000L) {
                        sb.append(ki6.a0("SaveToGalleryVideos", null, 2131745553, new Object[0]));
                    } else {
                        sb.append(ki6.a0("SaveToGalleryVideosUpTo", null, 2131745552, bm.j0(j2, true, false)));
                    }
                }
            } else {
                sb.append(ki6.M0(2131745561, null));
            }
            elcVar.d(b2, str, sb, i == arrayList.size() - 1 || ((g2a) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        TLObject M0;
        int i3;
        View view2;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view3 = null;
        switch (i) {
            case 1:
                avb avbVar = new avb(viewGroup.getContext());
                avbVar.o(R.drawable.msg_contact_add, ki6.M0(2131747565, null), true);
                avbVar.g(gyb.p6, gyb.o6);
                izb.h(gyb.X5, null, avbVar);
                view3 = avbVar;
                break;
            case 2:
                View elcVar = new elc(4, 0, null, viewGroup.getContext(), false, false);
                izb.h(gyb.X5, null, elcVar);
                view = elcVar;
                view3 = view;
                break;
            case 3:
                view2 = new cma(viewGroup.getContext(), (ss9) null);
                view3 = view2;
                break;
            case 4:
                avb avbVar2 = new avb(viewGroup.getContext());
                avbVar2.k(ki6.M0(2131747557, null), false);
                avbVar2.g(-1, gyb.j7);
                izb.h(gyb.X5, null, avbVar2);
                view2 = avbVar2;
                view3 = view2;
                break;
            case 5:
                View yl5Var = new yl5(viewGroup.getContext());
                izb.h(gyb.X5, null, yl5Var);
                view2 = yl5Var;
                view3 = view2;
                break;
            case 6:
                View evbVar = new evb(viewGroup.getContext());
                izb.h(gyb.X5, null, evbVar);
                view2 = evbVar;
                view3 = view2;
                break;
            case 7:
                view3 = new qvb(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout.setOrientation(1);
                v7a v7aVar = new v7a(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                h2a h2aVar = new h2a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                h2aVar.setTextSize(bm.M(13.0f));
                h2aVar.setText(bm.j0(524288L, true, false));
                frameLayout.addView(h2aVar, l3f.e(-2, -2, 83));
                h2a h2aVar2 = new h2a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                h2aVar2.setTextSize(bm.M(13.0f));
                frameLayout.addView(h2aVar2, l3f.e(-2, -2, 81));
                h2a h2aVar3 = new h2a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                h2aVar3.setTextSize(bm.M(13.0f));
                h2aVar3.setText(bm.j0(4194304000L, true, false));
                frameLayout.addView(h2aVar3, l3f.e(-2, -2, 85));
                linearLayout.addView(frameLayout, l3f.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout.addView(v7aVar, l3f.t(-1, 38, 0, 5, 0, 5, 4));
                long j = saveToGallerySettingsActivity.d0().c;
                if (j < 0 || j > 4194304000L) {
                    j = 4194304000L;
                }
                v7aVar.setReportChanges(true);
                v7aVar.setDelegate(new mo2(this, v7aVar, h2aVar, h2aVar2, h2aVar3));
                v7aVar.setProgress(((float) j) > 7.340032E7f ? o40.B(j - 104857600, 4.0894464E9f, 0.3f, 0.7f) : ((j - 524288) / 1.0433331E8f) * 0.7f);
                v7aVar.y.k(false, v7aVar.getProgress());
                izb.h(gyb.X5, null, linearLayout);
                view = linearLayout;
                view3 = view;
                break;
            case 9:
                dlc dlcVar = new dlc(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (si3.D(saveToGallerySettingsActivity.b)) {
                    i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = oj7.s1(i3).X1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = oj7.s1(i2).M0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                dlcVar.a(null, M0);
                izb.h(gyb.X5, saveToGallerySettingsActivity.getResourceProvider(), dlcVar);
                view2 = dlcVar;
                view3 = view2;
                break;
            case 10:
                view2 = new cma(viewGroup.getContext(), (ss9) null);
                view3 = view2;
                break;
        }
        return g37.h(view3, view3, -1, -2);
    }
}
