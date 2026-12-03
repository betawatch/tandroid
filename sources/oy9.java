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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class oy9 extends la {
    public final /* synthetic */ SaveToGallerySettingsActivity d;

    public oy9(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        return i == 1 || i == 2 || i == 4 || i == 6;
    }

    @Override // rc9
    public final int b() {
        return this.d.s.size();
    }

    @Override // rc9
    public final int d(int i) {
        return ((py9) this.d.s.get(i)).a;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        String str;
        View view = od9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((py9) arrayList.get(i)).a == 1) {
            ((pqb) view).setNeedDivider(saveToGallerySettingsActivity.w.size() > 0);
            return;
        }
        if (((py9) arrayList.get(i)).a == 6) {
            tqb tqbVar = (tqb) view;
            sy9 c0 = saveToGallerySettingsActivity.c0();
            if (i == saveToGallerySettingsActivity.e) {
                tqbVar.f(of6.M0(2131745635, null), c0.a, true);
                int i2 = wtb.ck;
                tqbVar.c(saveToGallerySettingsActivity.getThemedColor(i2), R.drawable.msg_filled_data_photos);
                saveToGallerySettingsActivity.b0(tqbVar, i2);
                return;
            }
            tqbVar.f(of6.M0(2131745628, null), c0.b, false);
            int i3 = wtb.Zj;
            tqbVar.c(saveToGallerySettingsActivity.getThemedColor(i3), R.drawable.msg_filled_data_videos);
            saveToGallerySettingsActivity.b0(tqbVar, i3);
            return;
        }
        if (((py9) arrayList.get(i)).a == 7) {
            frb frbVar = (frb) view;
            if (i != saveToGallerySettingsActivity.h) {
                frbVar.setText(((py9) arrayList.get(i)).d);
                return;
            }
            long j = saveToGallerySettingsActivity.c0().c;
            if (saveToGallerySettingsActivity.c != null) {
                frbVar.setText(of6.a0("SaveToGalleryVideoHintCurrent", null, 2131745631, new Object[0]));
                return;
            }
            int i4 = saveToGallerySettingsActivity.a;
            if (i4 == 1) {
                frbVar.setText(of6.a0("SaveToGalleryVideoHintUser", null, 2131745629, new Object[0]));
                return;
            } else if (i4 == 4) {
                frbVar.setText(of6.a0("SaveToGalleryVideoHintChannels", null, 2131745632, new Object[0]));
                return;
            } else {
                if (i4 == 2) {
                    frbVar.setText(of6.a0("SaveToGalleryVideoHintGroup", null, 2131745630, new Object[0]));
                    return;
                }
                return;
            }
        }
        if (((py9) arrayList.get(i)).a == 5) {
            ((fj5) view).setText(((py9) arrayList.get(i)).d);
            return;
        }
        if (((py9) arrayList.get(i)).a == 2) {
            ugc ugcVar = (ugc) view;
            ry9 ry9Var = ((py9) arrayList.get(i)).c;
            TLObject b2 = saveToGallerySettingsActivity.getMessagesController().b2(ry9Var.d);
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? of6.M0(2131745616, null) : ix2.m(0, user.first_name, user.last_name);
            } else {
                str = b2 instanceof TLRPC.Chat ? ((TLRPC.Chat) b2).title : null;
            }
            ugcVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (ry9Var.a()) {
                if (ry9Var.a) {
                    sb.append(of6.M0(2131745635, null));
                }
                if (ry9Var.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = ry9Var.c;
                    if (j2 <= 0 || j2 >= 4194304000L) {
                        sb.append(of6.a0("SaveToGalleryVideos", null, 2131745628, new Object[0]));
                    } else {
                        sb.append(of6.a0("SaveToGalleryVideosUpTo", null, 2131745627, ol.j0(j2, true, false)));
                    }
                }
            } else {
                sb.append(of6.M0(2131745636, null));
            }
            ugcVar.d(b2, str, sb, i == arrayList.size() - 1 || ((py9) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        TLObject M0;
        int i3;
        View view2;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view3 = null;
        switch (i) {
            case 1:
                pqb pqbVar = new pqb(viewGroup.getContext());
                pqbVar.o(R.drawable.msg_contact_add, of6.M0(2131747637, null), true);
                pqbVar.g(wtb.v6, wtb.u6);
                uub.h(wtb.d6, null, pqbVar);
                view3 = pqbVar;
                break;
            case 2:
                View ugcVar = new ugc(4, 0, null, viewGroup.getContext(), false, false);
                uub.h(wtb.d6, null, ugcVar);
                view = ugcVar;
                view3 = view;
                break;
            case 3:
                view2 = new eia(viewGroup.getContext(), (cn9) null);
                view3 = view2;
                break;
            case 4:
                pqb pqbVar2 = new pqb(viewGroup.getContext());
                pqbVar2.k(of6.M0(2131747629, null), false);
                pqbVar2.g(-1, wtb.p7);
                uub.h(wtb.d6, null, pqbVar2);
                view2 = pqbVar2;
                view3 = view2;
                break;
            case 5:
                View fj5Var = new fj5(viewGroup.getContext());
                uub.h(wtb.d6, null, fj5Var);
                view2 = fj5Var;
                view3 = view2;
                break;
            case 6:
                View tqbVar = new tqb(viewGroup.getContext());
                uub.h(wtb.d6, null, tqbVar);
                view2 = tqbVar;
                view3 = view2;
                break;
            case 7:
                view3 = new frb(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout.setOrientation(1);
                e4a e4aVar = new e4a(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                qy9 qy9Var = new qy9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                qy9Var.setTextSize(ol.M(13.0f));
                qy9Var.setText(ol.j0(524288L, true, false));
                frameLayout.addView(qy9Var, sye.e(-2, -2, 83));
                qy9 qy9Var2 = new qy9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                qy9Var2.setTextSize(ol.M(13.0f));
                frameLayout.addView(qy9Var2, sye.e(-2, -2, 81));
                qy9 qy9Var3 = new qy9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                qy9Var3.setTextSize(ol.M(13.0f));
                qy9Var3.setText(ol.j0(4194304000L, true, false));
                frameLayout.addView(qy9Var3, sye.e(-2, -2, 85));
                linearLayout.addView(frameLayout, sye.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout.addView(e4aVar, sye.t(-1, 38, 0, 5, 0, 5, 4));
                long j = saveToGallerySettingsActivity.c0().c;
                if (j < 0 || j > 4194304000L) {
                    j = 4194304000L;
                }
                e4aVar.setReportChanges(true);
                e4aVar.setDelegate(new rn2(this, e4aVar, qy9Var, qy9Var2, qy9Var3));
                e4aVar.setProgress(((float) j) > 7.340032E7f ? z00.B(j - 104857600, 4.0894464E9f, 0.3f, 0.7f) : ((j - 524288) / 1.0433331E8f) * 0.7f);
                e4aVar.y.n(false, e4aVar.getProgress());
                uub.h(wtb.d6, null, linearLayout);
                view = linearLayout;
                view3 = view;
                break;
            case 9:
                tgc tgcVar = new tgc(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (uh3.D(saveToGallerySettingsActivity.b)) {
                    i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = yg7.s1(i3).X1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = yg7.s1(i2).M0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                tgcVar.a(null, M0);
                uub.h(wtb.d6, saveToGallerySettingsActivity.getResourceProvider(), tgcVar);
                view2 = tgcVar;
                view3 = view2;
                break;
            case 10:
                view2 = new eia(viewGroup.getContext(), (cn9) null);
                view3 = view2;
                break;
        }
        return my6.h(view3, view3, -1, -2);
    }
}
