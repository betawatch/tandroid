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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class c1a extends oa {
    public final /* synthetic */ SaveToGallerySettingsActivity d;

    public c1a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        return i == 1 || i == 2 || i == 4 || i == 6;
    }

    @Override // mf9
    public final int b() {
        return this.d.s.size();
    }

    @Override // mf9
    public final int d(int i) {
        return ((d1a) this.d.s.get(i)).a;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        String str;
        View view = ig9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((d1a) arrayList.get(i)).a == 1) {
            ((gtb) view).setNeedDivider(saveToGallerySettingsActivity.w.size() > 0);
            return;
        }
        if (((d1a) arrayList.get(i)).a == 6) {
            ktb ktbVar = (ktb) view;
            g1a c0 = saveToGallerySettingsActivity.c0();
            if (i == saveToGallerySettingsActivity.e) {
                ktbVar.f(kh6.M0(2131745584, null), c0.a, true);
                int i2 = nwb.ak;
                ktbVar.c(saveToGallerySettingsActivity.getThemedColor(i2), R.drawable.msg_filled_data_photos);
                saveToGallerySettingsActivity.b0(ktbVar, i2);
                return;
            }
            ktbVar.f(kh6.M0(2131745577, null), c0.b, false);
            int i3 = nwb.Xj;
            ktbVar.c(saveToGallerySettingsActivity.getThemedColor(i3), R.drawable.msg_filled_data_videos);
            saveToGallerySettingsActivity.b0(ktbVar, i3);
            return;
        }
        if (((d1a) arrayList.get(i)).a == 7) {
            wtb wtbVar = (wtb) view;
            if (i != saveToGallerySettingsActivity.h) {
                wtbVar.setText(((d1a) arrayList.get(i)).d);
                return;
            }
            long j = saveToGallerySettingsActivity.c0().c;
            if (saveToGallerySettingsActivity.c != null) {
                wtbVar.setText(kh6.a0("SaveToGalleryVideoHintCurrent", null, 2131745580, new Object[0]));
                return;
            }
            int i4 = saveToGallerySettingsActivity.a;
            if (i4 == 1) {
                wtbVar.setText(kh6.a0("SaveToGalleryVideoHintUser", null, 2131745578, new Object[0]));
                return;
            } else if (i4 == 4) {
                wtbVar.setText(kh6.a0("SaveToGalleryVideoHintChannels", null, 2131745581, new Object[0]));
                return;
            } else {
                if (i4 == 2) {
                    wtbVar.setText(kh6.a0("SaveToGalleryVideoHintGroup", null, 2131745579, new Object[0]));
                    return;
                }
                return;
            }
        }
        if (((d1a) arrayList.get(i)).a == 5) {
            ((zk5) view).setText(((d1a) arrayList.get(i)).d);
            return;
        }
        if (((d1a) arrayList.get(i)).a == 2) {
            kjc kjcVar = (kjc) view;
            f1a f1aVar = ((d1a) arrayList.get(i)).c;
            TLObject b2 = saveToGallerySettingsActivity.getMessagesController().b2(f1aVar.d);
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? kh6.M0(2131745565, null) : sx2.m(0, user.first_name, user.last_name);
            } else {
                str = b2 instanceof TLRPC.Chat ? ((TLRPC.Chat) b2).title : null;
            }
            kjcVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (f1aVar.a()) {
                if (f1aVar.a) {
                    sb.append(kh6.M0(2131745584, null));
                }
                if (f1aVar.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = f1aVar.c;
                    if (j2 <= 0 || j2 >= 4194304000L) {
                        sb.append(kh6.a0("SaveToGalleryVideos", null, 2131745577, new Object[0]));
                    } else {
                        sb.append(kh6.a0("SaveToGalleryVideosUpTo", null, 2131745576, bm.j0(j2, true, false)));
                    }
                }
            } else {
                sb.append(kh6.M0(2131745585, null));
            }
            kjcVar.d(b2, str, sb, i == arrayList.size() - 1 || ((d1a) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        TLObject M0;
        int i3;
        View view2;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view3 = null;
        switch (i) {
            case 1:
                gtb gtbVar = new gtb(viewGroup.getContext());
                gtbVar.o(R.drawable.msg_contact_add, kh6.M0(2131747589, null), true);
                gtbVar.g(nwb.v6, nwb.u6);
                lxb.h(nwb.d6, null, gtbVar);
                view3 = gtbVar;
                break;
            case 2:
                View kjcVar = new kjc(4, 0, null, viewGroup.getContext(), false, false);
                lxb.h(nwb.d6, null, kjcVar);
                view = kjcVar;
                view3 = view;
                break;
            case 3:
                view2 = new ska(viewGroup.getContext(), (op9) null);
                view3 = view2;
                break;
            case 4:
                gtb gtbVar2 = new gtb(viewGroup.getContext());
                gtbVar2.k(kh6.M0(2131747581, null), false);
                gtbVar2.g(-1, nwb.p7);
                lxb.h(nwb.d6, null, gtbVar2);
                view2 = gtbVar2;
                view3 = view2;
                break;
            case 5:
                View zk5Var = new zk5(viewGroup.getContext());
                lxb.h(nwb.d6, null, zk5Var);
                view2 = zk5Var;
                view3 = view2;
                break;
            case 6:
                View ktbVar = new ktb(viewGroup.getContext());
                lxb.h(nwb.d6, null, ktbVar);
                view2 = ktbVar;
                view3 = view2;
                break;
            case 7:
                view3 = new wtb(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout.setOrientation(1);
                r6a r6aVar = new r6a(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                e1a e1aVar = new e1a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                e1aVar.setTextSize(bm.M(13.0f));
                e1aVar.setText(bm.j0(524288L, true, false));
                frameLayout.addView(e1aVar, k1f.e(-2, -2, 83));
                e1a e1aVar2 = new e1a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                e1aVar2.setTextSize(bm.M(13.0f));
                frameLayout.addView(e1aVar2, k1f.e(-2, -2, 81));
                e1a e1aVar3 = new e1a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                e1aVar3.setTextSize(bm.M(13.0f));
                e1aVar3.setText(bm.j0(4194304000L, true, false));
                frameLayout.addView(e1aVar3, k1f.e(-2, -2, 85));
                linearLayout.addView(frameLayout, k1f.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout.addView(r6aVar, k1f.t(-1, 38, 0, 5, 0, 5, 4));
                long j = saveToGallerySettingsActivity.c0().c;
                if (j < 0 || j > 4194304000L) {
                    j = 4194304000L;
                }
                r6aVar.setReportChanges(true);
                r6aVar.setDelegate(new ao2(this, r6aVar, e1aVar, e1aVar2, e1aVar3));
                r6aVar.setProgress(((float) j) > 7.340032E7f ? k10.B(j - 104857600, 4.0894464E9f, 0.3f, 0.7f) : ((j - 524288) / 1.0433331E8f) * 0.7f);
                r6aVar.y.n(false, r6aVar.getProgress());
                lxb.h(nwb.d6, null, linearLayout);
                view = linearLayout;
                view3 = view;
                break;
            case 9:
                jjc jjcVar = new jjc(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (gi3.D(saveToGallerySettingsActivity.b)) {
                    i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = xi7.s1(i3).X1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = xi7.s1(i2).M0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                jjcVar.a(null, M0);
                lxb.h(nwb.d6, saveToGallerySettingsActivity.getResourceProvider(), jjcVar);
                view2 = jjcVar;
                view3 = view2;
                break;
            case 10:
                view2 = new ska(viewGroup.getContext(), (op9) null);
                view3 = view2;
                break;
        }
        return j07.h(view3, view3, -1, -2);
    }
}
