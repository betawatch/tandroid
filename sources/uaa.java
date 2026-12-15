// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class uaa implements TextWatcher {
    public final jv9 a = new jv9(this, 24);
    public final /* synthetic */ bba b;

    public uaa(bba bbaVar) {
        this.b = bbaVar;
    }

    public final void a() {
        boolean z;
        boolean z2;
        TLRPC.TL_channelParticipantsSearch tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        bba bbaVar = this.b;
        String obj = bbaVar.T1.getText().toString();
        tL_channelParticipantsSearch.q = obj;
        aba abaVar = bbaVar.X1;
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = abaVar.c;
        if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) {
            z = !TextUtils.equals(channelParticipantsFilter.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        abaVar.c = tL_channelParticipantsSearch;
        if (z) {
            if (z2) {
                abaVar.r = false;
                if (abaVar.n >= 0) {
                    ConnectionsManager.getInstance(abaVar.a).cancelRequest(abaVar.n, true);
                    abaVar.n = -1;
                }
                abaVar.f = false;
                abaVar.d.clear();
                abaVar.h = false;
            } else {
                abaVar.r = true;
                abaVar.h = false;
            }
            abaVar.b();
        }
        tjc tjcVar = bbaVar.Z1;
        if (tjcVar != null) {
            tjcVar.O(true);
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int length = editable.length();
        jv9 jv9Var = this.a;
        if (length <= 0) {
            bm.r(jv9Var);
            a();
        } else {
            bm.r(jv9Var);
            bm.g3(jv9Var, 300L);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
