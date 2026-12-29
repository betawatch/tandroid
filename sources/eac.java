// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class eac extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int active_subscription_count;
    public int background_seconds;
    public int cached_state_age_seconds;
    public int check_duration_ms;
    public int client_date;
    public String code_entry;
    public String correlation_id;
    public String event_id;
    public int flags;
    public String last_server_outcome;
    public int local_bound_subscription_id;
    public String network;
    public String reason;
    public String retriever_error;
    public String retriever_result;
    public hac sim;
    public boolean sim_changed;
    public boolean sim_present;
    public ArrayList<fac> subscriptions;
    public String trigger;
    public String ui_event;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputSimBindDiagnosticEvent";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.sim_present = TLObject.hasFlag(readInt32, 2048);
        this.sim_changed = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
        this.event_id = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            this.correlation_id = inputSerializedData.readString(z);
        }
        this.trigger = inputSerializedData.readString(z);
        this.network = inputSerializedData.readString(z);
        this.client_date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.subscriptions = Vector.deserialize(inputSerializedData, new xrb((byte) 11), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.active_subscription_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.background_seconds = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.check_duration_ms = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.reason = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.ui_event = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.local_bound_subscription_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.code_entry = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.retriever_result = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.retriever_error = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.cached_state_age_seconds = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.last_server_outcome = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            int readInt322 = inputSerializedData.readInt32(z);
            this.sim = (hac) TLObject.TLdeserialize("inputSimInfo", -1435250689 != readInt322 ? null : new hac(), inputSerializedData, readInt322, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-900221194);
        int flag = TLObject.setFlag(this.flags, 2048, this.sim_present);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, TLObject.FLAG_12, this.sim_changed);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, TLObject.FLAG_14, this.correlation_id != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 1, this.subscriptions != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.reason != null);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 32, this.ui_event != null);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 128, this.code_entry != null);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 256, this.retriever_result != null);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 32768, this.retriever_error != null);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 1024, this.last_server_outcome != null);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, TLObject.FLAG_13, this.sim != null);
        this.flags = flag11;
        outputSerializedData.writeInt32(flag11);
        outputSerializedData.writeString(this.event_id);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            outputSerializedData.writeString(this.correlation_id);
        }
        outputSerializedData.writeString(this.trigger);
        outputSerializedData.writeString(this.network);
        outputSerializedData.writeInt32(this.client_date);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serialize(outputSerializedData, this.subscriptions);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.active_subscription_count);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.background_seconds);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.check_duration_ms);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.reason);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeString(this.ui_event);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeInt32(this.local_bound_subscription_id);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeString(this.code_entry);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            outputSerializedData.writeString(this.retriever_result);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            outputSerializedData.writeString(this.retriever_error);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            outputSerializedData.writeInt32(this.cached_state_age_seconds);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            outputSerializedData.writeString(this.last_server_outcome);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            this.sim.serializeToStream(outputSerializedData);
        }
    }
}
