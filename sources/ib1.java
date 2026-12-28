// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class ib1 implements z36, Serializable {
    public static final Object NO_RECEIVER = hb1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient z36 reflected;
    private final String signature;

    public ib1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // z36
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // z36
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public z36 compute() {
        z36 z36Var = this.reflected;
        if (z36Var != null) {
            return z36Var;
        }
        z36 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public z36 computeReflected() {
        xg9.a.getClass();
        return this;
    }

    @Override // y36
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public a46 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return xg9.a(cls);
        }
        xg9.a.getClass();
        return new k38(cls);
    }

    @Override // z36
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract z36 getReflected();

    @Override // z36
    public e46 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // z36
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // z36
    public f46 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // z36
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // z36
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // z36
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
