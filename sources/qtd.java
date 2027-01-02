// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class qtd extends TLObject {
    public int count;
    public int flags;
    public int forwards_count;
    public int reactions_count;
    public int views_count;
    public ArrayList<x0d> views = new ArrayList<>();
    public ArrayList<jlb> chats = new ArrayList<>();
    public ArrayList<w8d> users = new ArrayList<>();
    public String next_offset = "";
}
