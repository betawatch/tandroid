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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class t9a extends oa {
    public final /* synthetic */ SaveToGallerySettingsActivity d;

    public t9a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        return i == 1 || i == 2 || i == 4 || i == 6;
    }

    @Override // gn9
    public final int b() {
        return this.d.s.size();
    }

    @Override // gn9
    public final int d(int i) {
        return ((u9a) this.d.s.get(i)).a;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        String str;
        View view = co9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((u9a) arrayList.get(i)).a == 1) {
            ((b3c) view).setNeedDivider(saveToGallerySettingsActivity.w.size() > 0);
            return;
        }
        if (((u9a) arrayList.get(i)).a == 6) {
            f3c f3cVar = (f3c) view;
            x9a j0 = saveToGallerySettingsActivity.j0();
            if (i == saveToGallerySettingsActivity.e) {
                f3cVar.f(on6.M0(2131745524, null), j0.a, true);
                int i2 = j6c.Uj;
                f3cVar.c(saveToGallerySettingsActivity.getThemedColor(i2), R.drawable.msg_filled_data_photos);
                saveToGallerySettingsActivity.i0(f3cVar, i2);
                return;
            }
            f3cVar.f(on6.M0(2131745517, null), j0.b, false);
            int i3 = j6c.Rj;
            f3cVar.c(saveToGallerySettingsActivity.getThemedColor(i3), R.drawable.msg_filled_data_videos);
            saveToGallerySettingsActivity.i0(f3cVar, i3);
            return;
        }
        if (((u9a) arrayList.get(i)).a == 7) {
            r3c r3cVar = (r3c) view;
            if (i != saveToGallerySettingsActivity.h) {
                r3cVar.setText(((u9a) arrayList.get(i)).d);
                return;
            }
            long j = saveToGallerySettingsActivity.j0().c;
            if (saveToGallerySettingsActivity.c != null) {
                r3cVar.setText(on6.a0("SaveToGalleryVideoHintCurrent", null, 2131745520, new Object[0]));
                return;
            }
            int i4 = saveToGallerySettingsActivity.a;
            if (i4 == 1) {
                r3cVar.setText(on6.a0("SaveToGalleryVideoHintUser", null, 2131745518, new Object[0]));
                return;
            } else if (i4 == 4) {
                r3cVar.setText(on6.a0("SaveToGalleryVideoHintChannels", null, 2131745521, new Object[0]));
                return;
            } else {
                if (i4 == 2) {
                    r3cVar.setText(on6.a0("SaveToGalleryVideoHintGroup", null, 2131745519, new Object[0]));
                    return;
                }
                return;
            }
        }
        if (((u9a) arrayList.get(i)).a == 5) {
            ((qq5) view).setText(((u9a) arrayList.get(i)).d);
            return;
        }
        if (((u9a) arrayList.get(i)).a == 2) {
            wtc wtcVar = (wtc) view;
            w9a w9aVar = ((u9a) arrayList.get(i)).c;
            TLObject b2 = saveToGallerySettingsActivity.getMessagesController().b2(w9aVar.d);
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? on6.M0(2131745505, null) : gz2.m(0, user.first_name, user.last_name);
            } else {
                str = b2 instanceof TLRPC.Chat ? ((TLRPC.Chat) b2).title : null;
            }
            wtcVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (w9aVar.a()) {
                if (w9aVar.a) {
                    sb.append(on6.M0(2131745524, null));
                }
                if (w9aVar.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = w9aVar.c;
                    if (j2 <= 0 || j2 >= 4194304000L) {
                        sb.append(on6.a0("SaveToGalleryVideos", null, 2131745517, new Object[0]));
                    } else {
                        sb.append(on6.a0("SaveToGalleryVideosUpTo", null, 2131745516, cm.j0(j2, true, false)));
                    }
                }
            } else {
                sb.append(on6.M0(2131745525, null));
            }
            wtcVar.d(b2, str, sb, i == arrayList.size() - 1 || ((u9a) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        int i2;
        TLObject M0;
        int i3;
        View view;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view2 = null;
        switch (i) {
            case 1:
                b3c b3cVar = new b3c(viewGroup.getContext());
                b3cVar.o(R.drawable.msg_contact_add, on6.M0(2131747529, null), true);
                b3cVar.g(j6c.p6, j6c.o6);
                m7c.h(j6c.X5, null, b3cVar);
                view2 = b3cVar;
                break;
            case 2:
                View wtcVar = new wtc(4, 0, null, viewGroup.getContext(), false, false);
                m7c.h(j6c.X5, null, wtcVar);
                view2 = wtcVar;
                break;
            case 3:
                view = new aua(viewGroup.getContext(), (le9) null);
                view2 = view;
                break;
            case 4:
                b3c b3cVar2 = new b3c(viewGroup.getContext());
                b3cVar2.k(on6.M0(2131747521, null), false);
                b3cVar2.g(-1, j6c.j7);
                m7c.h(j6c.X5, null, b3cVar2);
                view = b3cVar2;
                view2 = view;
                break;
            case 5:
                View qq5Var = new qq5(viewGroup.getContext());
                m7c.h(j6c.X5, null, qq5Var);
                view = qq5Var;
                view2 = view;
                break;
            case 6:
                View f3cVar = new f3c(viewGroup.getContext());
                m7c.h(j6c.X5, null, f3cVar);
                view = f3cVar;
                view2 = view;
                break;
            case 7:
                view2 = new r3c(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout.setOrientation(1);
                nfa nfaVar = new nfa(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                v9a v9aVar = new v9a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                v9aVar.setTextSize(cm.M(13.0f));
                v9aVar.setText(cm.j0(524288L, true, false));
                frameLayout.addView(v9aVar, zdf.e(-2, -2, 83));
                v9a v9aVar2 = new v9a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                v9aVar2.setTextSize(cm.M(13.0f));
                frameLayout.addView(v9aVar2, zdf.e(-2, -2, 81));
                v9a v9aVar3 = new v9a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                v9aVar3.setTextSize(cm.M(13.0f));
                long j = 4194304000L;
                v9aVar3.setText(cm.j0(4194304000L, true, false));
                frameLayout.addView(v9aVar3, zdf.e(-2, -2, 85));
                linearLayout.addView(frameLayout, zdf.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout.addView(nfaVar, zdf.t(-1, 38, 0, 5, 0, 5, 4));
                long j2 = saveToGallerySettingsActivity.j0().c;
                if (j2 >= 0 && j2 <= 4194304000L) {
                    j = j2;
                }
                nfaVar.setReportChanges(true);
                nfaVar.setDelegate(new pp2((byte) 14, this, nfaVar, v9aVar, v9aVar2, v9aVar3, false));
                nfaVar.setProgress(((float) j) > 7.340032E7f ? y40.B(j - 104857600, 4.0894464E9f, 0.3f, 0.7f) : ((j - 524288) / 1.0433331E8f) * 0.7f);
                nfaVar.y.n(false, nfaVar.getProgress());
                m7c.h(j6c.X5, null, linearLayout);
                view2 = linearLayout;
                break;
            case 9:
                vtc vtcVar = new vtc(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (gl3.D(saveToGallerySettingsActivity.b)) {
                    i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = ep7.s1(i3).X1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = ep7.s1(i2).M0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                vtcVar.a(null, M0);
                m7c.h(j6c.X5, saveToGallerySettingsActivity.getResourceProvider(), vtcVar);
                view = vtcVar;
                view2 = view;
                break;
            case 10:
                view = new aua(viewGroup.getContext(), (le9) null);
                view2 = view;
                break;
        }
        return ny6.g(view2, view2, -1, -2);
    }
}
