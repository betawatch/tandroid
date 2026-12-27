// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ioc extends TLObject {
    public TL_stats.StatsGraph actions_graph;
    public TL_stats.StatsGraph growth_graph;
    public TL_stats.StatsGraph languages_graph;
    public b8c members;
    public TL_stats.StatsGraph members_graph;
    public b8c messages;
    public TL_stats.StatsGraph messages_graph;
    public TL_stats.StatsGraph new_members_by_source_graph;
    public c8c period;
    public b8c posters;
    public ArrayList<TL_stats.TL_statsGroupTopAdmin> top_admins;
    public TL_stats.StatsGraph top_hours_graph;
    public ArrayList<TL_stats.TL_statsGroupTopInviter> top_inviters;
    public ArrayList<TL_stats.TL_statsGroupTopPoster> top_posters;
    public ArrayList<TLRPC.User> users;
    public b8c viewers;
    public TL_stats.StatsGraph weekdays_graph;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "stats.megagroupStats";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.period = (c8c) TLObject.TLdeserialize("statsDateRangeDays", -1237848657 != readInt32 ? null : new c8c(), inputSerializedData, readInt32, z);
        this.members = b8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.messages = b8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.viewers = b8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.posters = b8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.growth_graph = TL_stats.StatsGraph.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.members_graph = TL_stats.StatsGraph.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_members_by_source_graph = TL_stats.StatsGraph.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.languages_graph = TL_stats.StatsGraph.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.messages_graph = TL_stats.StatsGraph.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.actions_graph = TL_stats.StatsGraph.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.top_hours_graph = TL_stats.StatsGraph.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.weekdays_graph = TL_stats.StatsGraph.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.top_posters = Vector.deserialize(inputSerializedData, new foc((byte) 2), z);
        this.top_admins = Vector.deserialize(inputSerializedData, new foc((byte) 3), z);
        this.top_inviters = Vector.deserialize(inputSerializedData, new foc((byte) 4), z);
        this.users = Vector.deserialize(inputSerializedData, new qid((byte) 5), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-276825834);
        this.period.serializeToStream(outputSerializedData);
        this.members.serializeToStream(outputSerializedData);
        this.messages.serializeToStream(outputSerializedData);
        this.viewers.serializeToStream(outputSerializedData);
        this.posters.serializeToStream(outputSerializedData);
        this.growth_graph.serializeToStream(outputSerializedData);
        this.members_graph.serializeToStream(outputSerializedData);
        this.new_members_by_source_graph.serializeToStream(outputSerializedData);
        this.languages_graph.serializeToStream(outputSerializedData);
        this.messages_graph.serializeToStream(outputSerializedData);
        this.actions_graph.serializeToStream(outputSerializedData);
        this.top_hours_graph.serializeToStream(outputSerializedData);
        this.weekdays_graph.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.top_posters);
        Vector.serialize(outputSerializedData, this.top_admins);
        Vector.serialize(outputSerializedData, this.top_inviters);
        Vector.serialize(outputSerializedData, this.users);
    }
}
